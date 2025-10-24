# i18n Quick Start Guide

## For Developers Using the i18n System

### Basic Usage

```java
import io.swagger.petstore.i18n.Messages;

// Get a message in the default locale (English)
String message = Messages.get("pet.not.found");
// Result: "Pet not found"
```

### Using Parameters

```java
import io.swagger.petstore.i18n.Messages;

// For messages with parameters (uses MessageFormat syntax)
String message = Messages.get("user.logged.in.session", sessionId);
// Result: "Logged in user session: 123456"
```

### Using Custom Locale

```java
import io.swagger.petstore.i18n.Messages;
import java.util.Locale;

// Get a message in Spanish
String message = Messages.get("pet.not.found", new Locale("es"));
// Result: "Mascota no encontrada"
```

### In Controllers

Example from PetController:

```java
public ResponseContext getPetById(final RequestContext request, final Long petId) {
    if (petId == null) {
        return new ResponseContext()
                .status(Response.Status.BAD_REQUEST)
                .entity(Messages.get("error.no.petid.provided"));
    }
    
    final Pet pet = petData.getPetById(petId);
    
    if (pet == null) {
        return new ResponseContext()
                .status(Response.Status.NOT_FOUND)
                .entity(Messages.get("pet.not.found"));
    }
    
    return new ResponseContext()
            .contentType(Util.getMediaType(request))
            .entity(pet);
}
```

## For Translators Adding New Languages

### Step 1: Create Properties File

Create a new file in `src/main/resources/` with the locale suffix:
- French: `Messages_fr.properties`
- German: `Messages_de.properties`
- Japanese: `Messages_ja.properties`
- Chinese: `Messages_zh.properties`

### Step 2: Copy Keys from English

Copy all keys from `Messages.properties`:

```properties
# English (Messages.properties)
error.no.pet.provided=No Pet provided. Try again?
pet.not.found=Pet not found
pet.deleted=Pet deleted
```

### Step 3: Translate Values

Keep the keys the same, translate only the values:

```properties
# French (Messages_fr.properties)
error.no.pet.provided=Aucun animal fourni. Réessayer?
pet.not.found=Animal non trouvé
pet.deleted=Animal supprimé
```

### Step 4: Handle Parameters

For messages with parameters, keep the `{0}`, `{1}` placeholders:

```properties
# English
user.logged.in.session=Logged in user session: {0}

# French
user.logged.in.session=Session utilisateur connectée: {0}
```

### Step 5: Test Your Translation

1. Build the project: `mvn clean install`
2. Use the locale in code: `Messages.get("pet.not.found", new Locale("fr"))`
3. Verify all keys are translated and formatted correctly

## Available Message Keys

### Error Messages
- `error.no.name.provided` - No name parameter
- `error.no.order.provided` - No order object
- `error.no.pet.provided` - No pet object
- `error.no.user.provided` - No user object
- `error.no.username.provided` - No username parameter
- `error.no.file.uploaded` - No file provided
- `error.no.orderid.provided` - No order ID parameter
- `error.no.petid.provided` - No pet ID parameter
- `error.no.status.provided` - No status parameter
- `error.no.tags.provided` - No tags parameter

### Pet Messages
- `pet.not.found` - Single pet not found
- `pets.not.found` - Multiple pets not found
- `pet.deleted` - Pet deletion success
- `pet.could.not.delete` - Pet deletion failure
- `pet.could.not.update` - Pet update failure

### Order Messages
- `order.not.found` - Order not found
- `order.could.not.delete` - Order deletion failure

### User Messages
- `user.not.found` - User not found
- `user.could.not.delete` - User deletion failure
- `user.logged.out` - Logout success message
- `user.logged.in.session` - Login success with session ID (parameter: {0})

## Best Practices

### ✅ DO

- Always use message keys, never hardcode strings
- Use descriptive key names
- Group related keys with prefixes (error., pet., user.)
- Test messages with parameters
- Keep translations consistent with the English meaning
- Document any context-specific translations

### ❌ DON'T

- Don't hardcode user-facing strings in Java code
- Don't change key names without updating all translations
- Don't forget to translate parameterized messages
- Don't remove or reorder parameters in translations
- Don't use special characters without proper escaping

## Testing

Run the i18n unit tests:

```bash
mvn test -Dtest=MessagesTest
```

## Troubleshooting

### Message not found (shows `!key!`)

Check that:
1. The key exists in `Messages.properties`
2. The key is spelled correctly
3. The properties file is in the classpath

### Wrong language displayed

Check that:
1. The locale-specific properties file exists
2. The file is named correctly: `Messages_<locale>.properties`
3. The locale code is correct (e.g., "es" for Spanish, not "sp")

### Parameters not replaced

Check that:
1. The message uses MessageFormat syntax: `{0}`, `{1}`, etc.
2. You're calling `Messages.get(key, param1, param2, ...)`
3. The number of parameters matches the placeholders

## Getting Help

- See `I18N.md` for comprehensive documentation
- Check existing translations in `Messages*.properties` files
- Review controller implementations for examples
- Run unit tests to validate your changes

## Summary

The i18n system is simple:
1. **Developers**: Use `Messages.get("key")` instead of hardcoded strings
2. **Translators**: Create `Messages_<locale>.properties` and translate values
3. **Users**: Benefit from localized messages in their language

No code changes needed to add new languages - just add property files!
