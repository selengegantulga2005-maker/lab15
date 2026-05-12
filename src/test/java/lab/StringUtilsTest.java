package lab;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

class StringUtilsTest {

    @Test
    @DisplayName("Хоосон мөр урвуулбал хоосон буцна")
    void reverse_emptyString() {
        assertEquals("", StringUtils.reverse(""));
    }

    @Test
    @DisplayName("null урвуулбал null буцна")
    void reverse_null() {
        assertNull(StringUtils.reverse(null));
    }

    @Test
    @DisplayName("Нэг тэмдэгт хэвээр буцна")
    void reverse_singleChar() {
        assertEquals("a", StringUtils.reverse("a"));
    }

    @Test
    @DisplayName("Энгийн ASCII мөр урвуулах")
    void reverse_ascii() {
        assertEquals("olleh", StringUtils.reverse("hello"));
    }

    @Test
    @DisplayName("Юникод тэмдэгттэй мөр урвуулах")
    void reverse_unicode() {
        assertEquals("абвгд", StringUtils.reverse("дгвба"));
    }

    @Test
    @DisplayName("Тоо агуулсан мөр урвуулах")
    void reverse_withNumbers() {
        assertEquals("321abc", StringUtils.reverse("cba123"));
    }

    // isBlank тестүүд
    @Test
    @DisplayName("null мөр хоосон гэж тооцно")
    void isBlank_null() {
        assertTrue(StringUtils.isBlank(null));
    }

    @Test
    @DisplayName("Хоосон мөр хоосон гэж тооцно")
    void isBlank_empty() {
        assertTrue(StringUtils.isBlank(""));
    }

    @Test
    @DisplayName("Зөвхөн зай — хоосон")
    void isBlank_whitespace() {
        assertTrue(StringUtils.isBlank("   "));
    }

    @Test
    @DisplayName("Тэмдэгттэй мөр — хоосон биш")
    void isBlank_notBlank() {
        assertFalse(StringUtils.isBlank("hello"));
    }

    // capitalize тестүүд
    @Test
    @DisplayName("Эхний үсгийг том болгох")
    void capitalize_simple() {
        assertEquals("Hello", StringUtils.capitalize("hello"));
    }

    @Test
    @DisplayName("null capitalize хийхэд null буцна")
    void capitalize_null() {
        assertNull(StringUtils.capitalize(null));
    }
}
