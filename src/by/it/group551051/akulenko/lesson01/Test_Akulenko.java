package by.it.group551051.akulenko.lesson01;

import org.junit.Test;
import java.math.BigInteger;
import static org.junit.Assert.assertTrue;

public class Test_Akulenko {

    @Test(timeout = 2000)
    public void checkA_slow() {
        FiboA fibo = new FiboA();
        BigInteger res = fibo.slowA(33);
        assertTrue("slowA failed", res.toString().equals("3524578"));
    }

    @Test(timeout = 2000)
    public void checkB_fast() {
        FiboB fibo = new FiboB();
        BigInteger res = fibo.fastB(55555);
        // Проверяем первые 10 символов огромного числа (так надежнее)
        assertTrue("fastB failed", res.toString().startsWith("9096390278"));
    }

    @Test(timeout = 2000)
    public void checkC_faster() {
        FiboC fibo = new FiboC();
        assertTrue("fasterC failed 1", fibo.fasterC(10, 2) == 1L);
        assertTrue("fasterC failed 2", fibo.fasterC(1, 2) == 1L);
        assertTrue("fasterC failed 3", fibo.fasterC(999999999, 321) == 34L);
    }
}
