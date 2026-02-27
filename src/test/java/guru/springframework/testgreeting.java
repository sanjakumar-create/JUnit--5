package guru.springframework;

import org.junit.jupiter.api.*;

public class testgreeting {
    private  Greating greating;
    @BeforeAll
   static void beforeAll(){
        System.out.println("Before All");
    }
    @BeforeEach
    void setUp() {
        System.out.println("setUp");
      greating = new Greating();
    }

    @Test
    public void testGreeting() {
        //Greating greating = new Greating();
        System.out.println(greating.helloWorld());
    }
    @Test
    public void testGreeting2() {
        //Greating greating = new Greating();
        System.out.println(greating.helloWorld("Sanjay Kumar"));
    }
    @AfterEach
    void tearDown() {
        System.out.println("AfterEach");
    }
    @AfterAll
    static void afterAll() {
        System.out.println("AfterAll");
    }
}
