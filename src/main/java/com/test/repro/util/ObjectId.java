package com.test.repro.util;

import java.util.Objects;
import java.util.UUID;

public class ObjectId {
    private final String moduleName;
    private final String objectType;
    private final String objectId;
    private final UUID uuidObjectId;

    public ObjectId(String moduleName, String objectType, String objectId) {
        this.moduleName = moduleName;
        this.objectType = objectType;
        this.objectId = objectId;
        this.uuidObjectId = UUID.randomUUID();
    }

    public String getModuleName() {
        return moduleName;
    }

    public String getObjectType() {
        return objectType;
    }

    public String getObjectId() {
        return objectId;
    }

    public UUID getUuidObjectId() {
        return uuidObjectId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ObjectId objectId1 = (ObjectId) o;
        return Objects.equals(moduleName, objectId1.moduleName) &&
               Objects.equals(objectType, objectId1.objectType) &&
               Objects.equals(objectId, objectId1.objectId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(moduleName, objectType, objectId);
    }
}
