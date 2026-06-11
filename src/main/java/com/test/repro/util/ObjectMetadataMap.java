package com.test.repro.util;

import java.util.Collection;

public final class ObjectMetadataMap extends ObjectIdMap<ObjectMetadata> {
    private static final long serialVersionUID = 1L;

    public ObjectMetadataMap() {
        super();
    }

    public ObjectMetadataMap add(ObjectMetadata objectMetadata) {
        this.put(objectMetadata.getObjectId(), objectMetadata);
        return this;
    }

    public static ObjectMetadataMap of(Collection<ObjectMetadata> objectMetadataCollection) {
        var objectMetadataMap = new ObjectMetadataMap();
        objectMetadataCollection.forEach(objectMetadataMap::add);
        return objectMetadataMap;
    }
}
