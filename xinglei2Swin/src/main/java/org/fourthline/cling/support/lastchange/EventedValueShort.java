package org.fourthline.cling.support.lastchange;

import java.util.Map.Entry;
import org.fourthline.cling.model.types.Datatype;
import org.fourthline.cling.model.types.Datatype.Builtin;

public class EventedValueShort extends EventedValue<Short> {
    public EventedValueShort(Short sh) {
        super((Object) sh);
    }

    public EventedValueShort(Entry<String, String>[] entryArr) {
        super((Entry[]) entryArr);
    }

    protected Datatype getDatatype() {
        return Builtin.I2_SHORT.getDatatype();
    }
}
