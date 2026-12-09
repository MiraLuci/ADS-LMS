package by.it.group551051.akulenko.lesson06;

import by.it.a_khmelev.lesson06.A_LIS;
import by.it.a_khmelev.lesson06.B_LongDivComSubSeq;
import by.it.a_khmelev.lesson06.C_LongNotUpSubSeq;
import org.junit.Test;

import java.io.InputStream;

import static org.junit.Assert.assertTrue;

public class Lesson06Test {
    @Test
    public void checkA() throws Exception {
        InputStream inputStream = by.it.a_khmelev.lesson06.A_LIS.class.getResourceAsStream("dataA.txt");
        by.it.a_khmelev.lesson06.A_LIS instance = new A_LIS();
        int result = instance.getSeqSize(inputStream);
        boolean ok = (result == 3);
        assertTrue("A failed", ok);
    }


    @Test
    public void checkB() throws Exception {
        InputStream inputStream = B_LongDivComSubSeq.class.getResourceAsStream("dataB.txt");
        B_LongDivComSubSeq instance = new B_LongDivComSubSeq();
        int result = instance.getDivSeqSize(inputStream);
        boolean ok = (result == 3);
        assertTrue("B failed", ok);
    }

    @Test(timeout = 1000)
    public void checkC() throws Exception {
        InputStream inputStream = C_LongNotUpSubSeq.class.getResourceAsStream("dataC.txt");
        C_LongNotUpSubSeq instance = new C_LongNotUpSubSeq();
        int result = instance.getNotUpSeqSize(inputStream);
        boolean ok = (result == 4);
        assertTrue("C failed", ok);
    }

}
