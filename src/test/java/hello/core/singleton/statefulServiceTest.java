package hello.core.singleton;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;

import static org.junit.jupiter.api.Assertions.*;

class statefulServiceTest {

    @Test
    void statefulServiceSingleton () {
        ApplicationContext ac = new AnnotationConfigApplicationContext(TestConfig.class);
        statefulService statefulService1 = ac.getBean(statefulService.class);
        statefulService statefulService2 = ac.getBean(statefulService.class);

        //thread a: a사용자 10000원 주문
        statefulService1.order("nameA", 10000);
        //thread b: b사용자 20000원 주문
        statefulService2.order("nameB", 20000);

        int price = statefulService1.getPrice();
        System.out.println("price = " + price);

        Assertions.assertThat(statefulService1.getPrice()).isEqualTo(20000);
    }

    static class TestConfig {
        @Bean
        public statefulService statefulservice() {
            return new statefulService();
        }
    }
}