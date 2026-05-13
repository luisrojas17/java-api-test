package com.acme.locale;

import java.time.Month;
import java.util.Locale;

public class PrintFormatting {

    public static void main (String... args) {

        String template = "In the month of %1$tB, the %2$s meteor shower can be seen.\n" +
                "If you are patient you can expect to see %3$,12.1f meteors per hour.";

        Month month = Month.JANUARY;
        String meteorShower = "Quadrantid";

        System.out.printf(Locale.US, template, month, meteorShower, 4_000.0);
        //System.out.printf(Locale.CANADA, template, month, meteorShower, 4_000.0);
        //System.out.printf(Locale.FRENCH, template, month, meteorShower, 4_000.0);

    }
}
