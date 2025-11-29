package org.fourthline.cling.support.lastchange;

import java.util.Map.Entry;
import org.fourthline.cling.model.types.Datatype;
import org.fourthline.cling.model.types.InvalidValueException;
import org.fourthline.cling.support.shared.AbstractMap.SimpleEntry;

public abstract class EventedValue<V> {
    protected final V value;

    protected abstract Datatype getDatatype();

    public EventedValue(V v) {
        this.value = v;
    }

    public EventedValue(Entry<String, String>[] entryArr) {
        try {
            this.value = valueOf((Entry[]) entryArr);
        } catch (Entry<String, String>[] entryArr2) {
            throw new RuntimeException(entryArr2);
        }
    }

    public String getName() {
        return getClass().getSimpleName();
    }

    public V getValue() {
        return this.value;
    }

    public Entry<String, String>[] getAttributes() {
        Entry<String, String>[] entryArr = new Entry[1];
        entryArr[0] = new SimpleEntry("val", toString());
        return entryArr;
    }

    protected V valueOf(Entry<String, String>[] entryArr) throws InvalidValueException {
        V v = null;
        for (Entry entry : entryArr) {
            if (((String) entry.getKey()).equals("val")) {
                v = valueOf((String) entry.getValue());
            }
        }
        return v;
    }

    protected V valueOf(String str) throws InvalidValueException {
        return getDatatype().valueOf(str);
    }

    public String toString() {
        return getDatatype().getString(getValue());
    }
}
