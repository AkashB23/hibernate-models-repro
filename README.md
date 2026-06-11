# Hibernate Models IndexOutOfBoundsException Reproduction

This project reproduces the `IndexOutOfBoundsException: Index 1 out of bounds for length 1` bug that occurs in `org.hibernate.models.internal.MapValueSwitch.caseParameterizedType()` when processing JPA entities with custom generic Map types.

## Issue Details

- **Bug Location**: `org.hibernate.models.internal.MapValueSwitch.java:71`
- **Affected Version**: hibernate-models 1.0.1
- **Error**: `IndexOutOfBoundsException: Index 1 out of bounds for length 1`
- **Root Cause**: The method attempts to access `parameterizedType.getArguments().get(1)` without checking if the arguments list contains at least 2 elements

## Entity Pattern That Triggers the Bug

The bug is triggered by a specific generic type hierarchy pattern:

### 1. Custom Complex Key Type
```java
public class ObjectId {
    private final String moduleName;
    private final String objectType;
    private final String objectId;
    private final UUID uuidObjectId;
    // ...
}
```

### 2. Generic Map with Custom Key Type and Comparator
```java
public class ObjectIdMap<V> extends TreeMap<ObjectId, V> {
    public ObjectIdMap() {
        super(ObjectIdUtils.idComparator());
    }
}
```

### 3. Concrete Implementation Extending Generic Map
```java
public final class ObjectMetadataMap extends ObjectIdMap<ObjectMetadata> {
    // ...
}
```

### 4. Entity Using Custom Map Type with Converter
```java
@Entity
public class MigrationEntity extends AbstractUUIDPersistable {
    @Convert(converter = ObjectMetadataMapConverter.class)
    private ObjectMetadataMap objectInfo;
}
```

## Running the Test Case

### Prerequisites
- Java 17
- Maven 3.x

### Test Execution
```bash
cd hibernate-models-repro
mvn clean test
```

### Expected Result
The test will fail with:
```
java.lang.IndexOutOfBoundsException: Index 1 out of bounds for length 1
	at org.hibernate.models.internal.MapValueSwitch.caseParameterizedType(MapValueSwitch.java:71)
```

## Project Configuration

- **Spring Boot**: 4.0.6
- **Java**: 17
- **Hibernate ORM**: 7.2.5.Final
- **hibernate-models**: 1.0.1
- **Database**: H2 (in-memory)

## Key Files

- `src/main/java/com/test/repro/util/ObjectId.java` - Custom complex key type
- `src/main/java/com/test/repro/util/ObjectIdMap.java` - Generic map with custom key
- `src/main/java/com/test/repro/util/ObjectMetadataMap.java` - Concrete map implementation
- `src/main/java/com/test/repro/domain/MigrationEntity.java` - Entity triggering the bug
- `src/test/java/com/test/repro/ReproApplicationTest.java` - Test case
