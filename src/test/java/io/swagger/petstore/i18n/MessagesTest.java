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

import org.junit.Test;
import static org.junit.Assert.*;

import java.util.Locale;

/**
 * Unit tests for the Messages i18n utility class.
 */
public class MessagesTest {
    
    @Test
    public void testGetMessageWithDefaultLocale() {
        String message = Messages.get("error.no.pet.provided");
        assertEquals("No Pet provided. Try again?", message);
    }
    
    @Test
    public void testGetMessageWithEnglishLocale() {
        String message = Messages.get("pet.not.found", Locale.ENGLISH);
        assertEquals("Pet not found", message);
    }
    
    @Test
    public void testGetMessageWithFormatting() {
        String message = Messages.get("user.logged.in.session", 123456L);
        assertTrue(message.startsWith("Logged in user session: "));
        assertTrue(message.contains("123456"));
    }
    
    @Test
    public void testGetMissingKey() {
        String message = Messages.get("non.existent.key");
        assertEquals("!non.existent.key!", message);
    }
    
    @Test
    public void testAllErrorMessages() {
        // Test that all error message keys exist
        assertNotNull(Messages.get("error.no.name.provided"));
        assertNotNull(Messages.get("error.no.order.provided"));
        assertNotNull(Messages.get("error.no.pet.provided"));
        assertNotNull(Messages.get("error.no.user.provided"));
        assertNotNull(Messages.get("error.no.username.provided"));
        assertNotNull(Messages.get("error.no.file.uploaded"));
        assertNotNull(Messages.get("error.no.orderid.provided"));
        assertNotNull(Messages.get("error.no.petid.provided"));
        assertNotNull(Messages.get("error.no.status.provided"));
        assertNotNull(Messages.get("error.no.tags.provided"));
    }
    
    @Test
    public void testAllPetMessages() {
        // Test that all pet message keys exist
        assertNotNull(Messages.get("pet.not.found"));
        assertNotNull(Messages.get("pets.not.found"));
        assertNotNull(Messages.get("pet.deleted"));
        assertNotNull(Messages.get("pet.could.not.delete"));
        assertNotNull(Messages.get("pet.could.not.update"));
    }
    
    @Test
    public void testAllOrderMessages() {
        // Test that all order message keys exist
        assertNotNull(Messages.get("order.not.found"));
        assertNotNull(Messages.get("order.could.not.delete"));
    }
    
    @Test
    public void testAllUserMessages() {
        // Test that all user message keys exist
        assertNotNull(Messages.get("user.not.found"));
        assertNotNull(Messages.get("user.could.not.delete"));
        assertNotNull(Messages.get("user.logged.out"));
        assertNotNull(Messages.get("user.logged.in.session"));
    }
}
