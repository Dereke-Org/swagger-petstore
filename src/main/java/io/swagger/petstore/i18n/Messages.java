/**
 * Copyright 2018 SmartBear Software
 * <p>
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * <p>
 * http://www.apache.org/licenses/LICENSE-2.0
 * <p>
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package io.swagger.petstore.i18n;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

/**
 * Utility class for internationalization (i18n) support.
 * Provides methods to retrieve localized messages from resource bundles.
 */
public class Messages {
    
    private static final String BUNDLE_NAME = "Messages";
    private static final Locale DEFAULT_LOCALE = Locale.ENGLISH;
    
    /**
     * Gets a localized message for the given key using the default locale (English).
     * 
     * @param key the message key
     * @return the localized message, or the key itself if not found
     */
    public static String get(String key) {
        return get(key, DEFAULT_LOCALE);
    }
    
    /**
     * Gets a localized message for the given key and locale.
     * 
     * @param key the message key
     * @param locale the locale to use
     * @return the localized message, or the key itself if not found
     */
    public static String get(String key, Locale locale) {
        try {
            ResourceBundle bundle = ResourceBundle.getBundle(BUNDLE_NAME, locale);
            return bundle.getString(key);
        } catch (MissingResourceException e) {
            // Return the key itself if the message is not found
            return '!' + key + '!';
        }
    }
    
    /**
     * Gets a localized message for the given key using the default locale (English)
     * and formats it with the provided arguments.
     * 
     * @param key the message key
     * @param args the arguments to format the message with
     * @return the formatted localized message
     */
    public static String get(String key, Object... args) {
        return get(key, DEFAULT_LOCALE, args);
    }
    
    /**
     * Gets a localized message for the given key and locale, and formats it with
     * the provided arguments.
     * 
     * @param key the message key
     * @param locale the locale to use
     * @param args the arguments to format the message with
     * @return the formatted localized message
     */
    public static String get(String key, Locale locale, Object... args) {
        String message = get(key, locale);
        if (args != null && args.length > 0) {
            return MessageFormat.format(message, args);
        }
        return message;
    }
    
    /**
     * Private constructor to prevent instantiation.
     */
    private Messages() {
        // Utility class, no instantiation allowed
    }
}
