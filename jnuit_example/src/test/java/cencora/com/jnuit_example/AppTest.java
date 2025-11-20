package cencora.com.jnuit_example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class AppTest {
	@Test
	public void testGreeting() {
		App app=new App();
		String actual=app.greeting();
		String expected="Hello";
		assertEquals(expected, actual);
	}
}