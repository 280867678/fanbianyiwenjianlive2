package org.fourthline.cling.support.lastchange;

import java.util.Map.Entry;
import org.fourthline.cling.model.types.Datatype;
import org.fourthline.cling.model.types.InvalidValueException;

public abstract class EventedValueEnum<E extends Enum> extends EventedValue<E> {
    protected abstract E enumValueOf(String str);

    protected Datatype getDatatype() {
        return null;
    }

    public EventedValueEnum(E e) {
        super((Object) e);
    }

    public EventedValueEnum(Entry<String, String>[] entryArr) {
        super((Entry[]) entryArr);
    }

    protected E valueOf(String str) throws InvalidValueException {
        return enumValueOf(str);
    }

    public String toString() {
        return ((Enum) getValue()).name();
    }
}
