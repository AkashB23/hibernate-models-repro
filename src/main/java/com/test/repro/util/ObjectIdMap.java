package com.test.repro.util;

import java.util.TreeMap;

public class ObjectIdMap<V> extends TreeMap<ObjectId, V> {
    private static final long serialVersionUID = 1L;

    public ObjectIdMap() {
        super(ObjectIdUtils.idComparator());
    }
}
