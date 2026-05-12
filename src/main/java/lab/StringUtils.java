package lab;

/**
 * String-тэй ажиллах туслах утга.
 *
 * Lab15 — Даалгавар 2: `reverse` функц нэмсэн.
 */
public final class StringUtils {

    private StringUtils() {
        // util class
    }

    /**
     * Хоосон болон null-ийг шалгах.
     */
    public static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    /**
     * Үгийн эхний үсгийг том болгох (бусад нь хэвээр).
     */
    public static String capitalize(String s) {
        if (isBlank(s)) {
            return s;
        }
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }

    /**
     * Мөрийг урвуулах.
     * null оруулбал null буцаана.
     */
    public static String reverse(String s) {
        if (s == null) {
            return null;
        }
        return new StringBuilder(s).reverse().toString();
    }
}
