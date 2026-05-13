package com.acme.locale;

import java.util.Locale;
import java.util.PropertyResourceBundle;
import java.util.ResourceBundle;

/**
 * This class shows how to use ResourceBundle to load properties files according to the locale.
 * Where locale represents a specific geographical, and cultural region and is composed by
 * language and country. For example:
 * <ul>
 *     <li>Language and Country -> Locale usEnglish = Locale.of("en", "US");</li>
 *     <li>Language and Country -> Locale deGermany = Locale.of("de", "DE");</li>
 *     <li>Language and Country -> Locale ukEnglish = Locale.UK</li>
 *     <li>Language -> Locale french = Locale.FRENCH;</li>
 *
 * </ul>
 * So Java can read the properties files according to specific locale you will have to create
 * the properties file in the same package where the class is or if you are using Maven you will have
 * to create it into resources folder. The properties files must follow next file name:
 * <br/>
 * <ul>
 *     <li>MyResources.properties which is the default properties file.</li>
 *     <li>MyResources_{locale_language}_{locale_country}.properties</li>
 *     <li>MyResources_{locale_language}.properties</li>
 * </ul>
 * <br/>
 * <br/>
 *
 * @author luisrojas17
 */
public class ResourceBundleTest {

    public static void main(String[] args) {

        // If you use this locale, you will get the message from next files:
        // 1.- _en_US.properties
        // 2.- _en.properties
        // 3.- the default properties file
        //Locale locale = Locale.US;

        // If you use this locale, you will get the message from next files:
        // 1.- _en_GB.properties
        // 2.- _en.properties
        // 3.- the default properties file
        //Locale locale = Locale.UK;

        // If you use this locale, you will get the message from next files:
        // 1.- _fr_CANADA.properties
        // 2.- _fr.properties
        // 3.- _en.properties
        // 4.- the default properties file
        //Locale locale = Locale.CANADA_FRENCH;

        // If you use this locale, you will get the message from next files:
        // 1.- _de_DE.properties
        // 2.- _de.properties
        // 3.- the default properties file
        Locale locale = Locale.GERMANY;

        Locale.setDefault(locale);

        System.out.println("For Locale: " + locale + "---------------------------");

        // You can use internationalization.MyResources or internationalization/MyResources
        ResourceBundle rb = PropertyResourceBundle.getBundle("internationalization.MyResources");

        System.out.println("car-engine-cover: " + rb.getString("car-engine-cover"));
        System.out.println("cake: " + rb.getString("cake"));
        System.out.println("baked-item: " + rb.getString("baked-item"));
        System.out.println("affirmation: " + rb.getString("affirmation"));

        try {
            ResourceBundle rb2 = ResourceBundle.getBundle("MyResources");

        } catch (Exception e) {
            System.err.println("Getting of resource bundle failed." + e);
        }

        try {
            rb = ResourceBundle.getBundle("internationalization/MyResources");
            System.out.println("non-existent: " + rb.getString("missing-key"));

        } catch (Exception e) {
            System.err.println("Getting of missing key from resource bundle failed." + e);
        }

    }
}
