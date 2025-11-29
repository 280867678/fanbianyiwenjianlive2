package com.fasterxml.jackson.databind.ser;

public abstract class FilterProvider {
    @Deprecated
    public abstract BeanPropertyFilter findFilter(Object obj);

    public abstract PropertyFilter findPropertyFilter(Object obj, Object obj2);
}
