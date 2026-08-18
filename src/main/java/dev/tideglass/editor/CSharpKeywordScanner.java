package dev.tideglass.editor;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

final class CSharpKeywordScanner {
    enum Kind { CONSTRUCTION, PATTERN, ASYNC }
    record Span(int start, int end, Kind kind) {}

    private static final Set<String> CONSTRUCTION = Set.of("new", "typeof", "sizeof", "nameof", "stackalloc");
    private static final Set<String> PATTERN = Set.of("is", "not", "and", "or", "when", "as");
    private static final Set<String> ASYNC = Set.of("async", "await");

    static List<Span> scan(CharSequence s) {
        List<Span> out = new ArrayList<>();
        int n = s.length();
        int i = 0;
        while (i < n) {
            char c = s.charAt(i);

            if (Character.isWhitespace(c)) { i++; continue; }

            if (c == '/' && i + 1 < n && s.charAt(i + 1) == '/') {
                i += 2;
                while (i < n && s.charAt(i) != '\n') i++;
                continue;
            }
            if (c == '/' && i + 1 < n && s.charAt(i + 1) == '*') {
                i += 2;
                while (i + 1 < n && !(s.charAt(i) == '*' && s.charAt(i + 1) == '/')) i++;
                i = Math.min(n, i + 2);
                continue;
            }

            if (startsString(s, i)) {
                i = skipString(s, i);
                continue;
            }
            if (c == '\'') {
                i = skipChar(s, i);
                continue;
            }

            int start = i;
            if (c == '@' && i + 1 < n && Character.isJavaIdentifierStart(s.charAt(i + 1))) i++;
            if (i < n && Character.isJavaIdentifierStart(s.charAt(i))) {
                i++;
                while (i < n && Character.isJavaIdentifierPart(s.charAt(i))) i++;
                String word = s.subSequence(start, i).toString();
                if (word.startsWith("@")) word = word.substring(1);
                Kind kind = CONSTRUCTION.contains(word) ? Kind.CONSTRUCTION
                    : PATTERN.contains(word) ? Kind.PATTERN
                    : ASYNC.contains(word) ? Kind.ASYNC : null;
                if (kind != null) out.add(new Span(start, i, kind));
                continue;
            }
            i = start + 1;
        }
        return out;
    }

    private static boolean startsString(CharSequence s, int i) {
        int n = s.length();
        if (s.charAt(i) == '"') return true;
        if ((s.charAt(i) == '$' || s.charAt(i) == '@') && i + 1 < n && s.charAt(i + 1) == '"') return true;
        return i + 2 < n && ((s.charAt(i) == '$' && s.charAt(i + 1) == '@') || (s.charAt(i) == '@' && s.charAt(i + 1) == '$')) && s.charAt(i + 2) == '"';
    }

    private static int skipString(CharSequence s, int start) {
        int n = s.length();
        int quote = start;
        boolean verbatim = false;
        while (quote < n && s.charAt(quote) != '"') {
            if (s.charAt(quote) == '@') verbatim = true;
            quote++;
        }
        if (quote >= n) return n;
        int q = 0;
        while (quote + q < n && s.charAt(quote + q) == '"') q++;
        if (q >= 3) {
            int i = quote + q;
            while (i < n) {
                int count = 0;
                while (i + count < n && s.charAt(i + count) == '"') count++;
                if (count >= q) return i + q;
                i += Math.max(1, count);
            }
            return n;
        }
        int i = quote + 1;
        while (i < n) {
            char c = s.charAt(i);
            if (verbatim) {
                if (c == '"' && i + 1 < n && s.charAt(i + 1) == '"') { i += 2; continue; }
                if (c == '"') return i + 1;
                i++;
            } else {
                if (c == '\\') { i += 2; continue; }
                if (c == '"') return i + 1;
                i++;
            }
        }
        return n;
    }

    private static int skipChar(CharSequence s, int i) {
        int n = s.length();
        i++;
        while (i < n) {
            if (s.charAt(i) == '\\') { i += 2; continue; }
            if (s.charAt(i) == '\'') return i + 1;
            i++;
        }
        return n;
    }
}
