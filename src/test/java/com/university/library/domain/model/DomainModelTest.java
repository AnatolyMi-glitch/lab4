package com.university.library.domain.model;
import org.junit.jupiter.api.*;
import static org.assertj.core.api.Assertions.*;
class DomainModelTest {
    @Test void testMoney() {
        Money m = Money.ofRubles(100.0).add(Money.ofRubles(50.5));
        assertThat(m.getAmount()).isEqualByComparingTo("150.50");
        assertThatThrownBy(() -> Money.ofRubles(-5)).isInstanceOf(IllegalArgumentException.class);
    }
    @Test void testReader() {
        Reader r = Reader.register("12345", new FullName("Ivanov", "Ivan", "Ivanovich"), ReaderCategory.STUDENT);
        assertThat(r.getDomainEvents()).hasSize(1);
        r.issueBook();
        assertThat(r.getActiveLoansCount()).isEqualTo(1);
        assertThatThrownBy(() -> r.deactivate("test")).isInstanceOf(IllegalStateException.class);
    }
    @Test void testBook() {
        Book b = new Book("978-5-4461", "DDD", "Eric Evans");
        b.borrow();
        assertThat(b.isAvailable()).isFalse();
        assertThatThrownBy(b::borrow).isInstanceOf(IllegalStateException.class);
        b.returnBack();
        assertThat(b.isAvailable()).isTrue();
    }
}
