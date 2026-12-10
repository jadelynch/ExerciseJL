package uk.gov.ch.training;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EasterComputusTests {

    @ParameterizedTest(name = "Easter {0} is on {2}/{1}")
    @CsvSource({

            "2017, 4, 16",
            "1973, 4, 22",
            "2023, 4, 9",
            "1978, 4, 9",
            "2019, 4, 21",
            "1789, 4, 19",
            "2040, 4, 1",
            "1861, 3, 31"
    })

    void computesEasterCorrect(int year, int month, int day) {
        assertEquals(new int[]{year, month, day}, EasterComputus.computeEasterDay(year));

    }

    //takes years from 1583 to 4099, inclusive, and returns the month and day of Easter Sunday in that year.

}
