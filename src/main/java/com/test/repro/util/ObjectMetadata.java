package com.test.repro.util;

public class ObjectMetadata {
    private final ObjectId objectId;
    private final String metadata;

    public ObjectMetadata(ObjectId objectId, String metadata) {
        this.objectId = objectId;
        this.metadata = metadata;
    }

    public ObjectId getObjectId() {
        return objectId;
    }

    public String getMetadata() {
        return metadata;
    }
}
