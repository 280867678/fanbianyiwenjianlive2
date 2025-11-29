package org.fourthline.cling.support.lastchange;

import java.util.Map.Entry;
import org.fourthline.cling.model.ModelUtil;
import org.fourthline.cling.model.types.Datatype;
import org.fourthline.cling.model.types.InvalidValueException;

public abstract class EventedValueEnumArray<E extends Enum> extends EventedValue<E[]> {
    protected abstract E[] enumValueOf(String[] strArr);

    protected Datatype getDatatype() {
        return null;
    }

    public EventedValueEnumArray(E[] eArr) {
        super((Object) eArr);
    }

    public EventedValueEnumArray(Entry<String, String>[] entryArr) {
        super((Entry[]) entryArr);
    }

    protected E[] valueOf(String str) throws InvalidValueException {
        return enumValueOf(ModelUtil.fromCommaSeparatedList(str));
    }

    public String toString() {
        return ModelUtil.toCommaSeparatedList((Object[]) getValue());
    }
}
