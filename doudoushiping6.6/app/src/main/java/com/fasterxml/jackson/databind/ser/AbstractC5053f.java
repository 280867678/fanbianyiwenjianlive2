package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter;

/* renamed from: com.fasterxml.jackson.databind.ser.f */
/* loaded from: classes3.dex */
public abstract class AbstractC5053f {
    @Deprecated
    public abstract AbstractC5049b findFilter(Object obj);

    public AbstractC5056h findPropertyFilter(Object obj, Object obj2) {
        AbstractC5049b findFilter = findFilter(obj);
        if (findFilter == null) {
            return null;
        }
        return SimpleBeanPropertyFilter.from(findFilter);
    }
}
