package com.test.repro.util;

import java.util.Comparator;
import java.util.Objects;

public class ObjectIdUtils {

    public static Comparator<ObjectId> idComparator() {
        return (o1, o2) -> {
            if (objectIdsEquals(o1, o2)) {
                return 0;
            }
            return o1.getUuidObjectId().compareTo(o2.getUuidObjectId());
        };
    }

    public static boolean objectIdsEquals(ObjectId o1, ObjectId o2) {
        return Objects.equals(o1.getModuleName(), o2.getModuleName()) &&
               Objects.equals(o1.getObjectType(), o2.getObjectType()) &&
               Objects.equals(o1.getObjectId(), o2.getObjectId());
    }
}
