package com.acme.locale;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.Locale;

public class DateTimeFormatTest {

    public static void main(String[] args) {

        LocalDate ld = LocalDate.of(1981, 6, 12);

        DateTimeFormatter dtf1 = DateTimeFormatter.ISO_LOCAL_DATE;
        System.out.println(dtf1.format(ld));

        //DateTimeFormatter dtf2 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        // To avoid the error: java.time.format.DateTimeParseException: Text '25 September 2018' could not be parsed at index 3
        // Locale is required
        //DateTimeFormatter dtf2 = DateTimeFormatter.ofPattern("dd MMMM yyyy").withLocale(Locale.US);
        DateTimeFormatter dtf2 = DateTimeFormatter.ofPattern("dd MMMM yyyy").withLocale(Locale.CANADA);
        System.out.println(dtf2.format(ld));

        String date = "25 August 1988";
        TemporalAccessor ta = dtf2.parse(date);

        System.out.println(dtf1.format(ta));
    }
}
