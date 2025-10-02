package es.unileon.prg1.basics;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

public class PersonTest {

    Person person;

    @Before
    public void setUp() throws Exception {
        this.person = new Person("Jane","Jane's address");
    }

    @Test
    public void testGetSetAddress(){
        assertEquals("Jane's address", this.person.getAddress());
        this.person.set("John's address");
        assertEquals("John's address", this.person.getAddress());
    }

    @Test
    public void testToString() {
        assertEquals("Jane - Jane's address", this.person.toString());
    }
}
