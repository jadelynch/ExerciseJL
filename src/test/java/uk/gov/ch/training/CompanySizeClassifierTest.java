package uk.gov.ch.training;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import uk.gov.ch.training.companies.CompanySizeClassifier;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CompanySizeClassifierTest {


   // @ParameterizedTest
    // runs through test cases for the CompanySizeClassifier

    // A company that meets micro criteria

                /*
                For accounting periods behin on or after 6 April 2025
                A micro-entity must meet at least two of the following criteria:
                - turnover < £1,000,000
                - balance sheet total < £500,000
                - average number of employees < 10

    // A company that meets small criteria

               /*
                For accounting periods that begin on or after 6 April 2025
                A small company must meet at least 2 of the following conditions:
                - turnover < £15,000,000
                - balance sheet total < £7,500,000
                - average number of employees < 50

                 */
 //   @Test
   // public void testCompanySizeClassifier() {
        //   int microCompany = 0;
        // The right-hand side would throw ArithmeticException, but it is never evaluated

        // given turnover X, balance sheet Y, employees Z, the method should return MICRO
    }


    // A company that meets medium criteria

                /*
                For accounting periods that begin on or after 6 April 2025
                To be a medium-sized company, you must meet at least 2 of the following conditions:
                - turnover < £54,000,000
                - balance sheet total < £27,000,000
                - average number of employees < 250


                 */

// given turnover X, balance sheet Y, employees Z, the method should return MEDIUM



    // A company that meets large criteria

// given turnover X, balance sheet Y, employees Z, the method should return LARGE



    // Boundary values (above and below thresholds)

    // cases where only 2 / 3 criteria determine the size

    // any special cases apply after april 2025
