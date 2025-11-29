package org.fourthline.cling.support.lastchange;

import java.util.Map.Entry;
import org.fourthline.cling.model.types.Datatype;
import org.fourthline.cling.model.types.Datatype.Builtin;
import org.fourthline.cling.model.types.UnsignedIntegerTwoBytes;

public class EventedValueUnsignedIntegerTwoBytes extends EventedValue<UnsignedIntegerTwoBytes> {
    public EventedValueUnsignedIntegerTwoBytes(UnsignedIntegerTwoBytes unsignedIntegerTwoBytes) {
        super((Object) unsignedIntegerTwoBytes);
    }

    public EventedValueUnsignedIntegerTwoBytes(Entry<String, String>[] entryArr) {
        super((Entry[]) entryArr);
    }

    protected Datatype getDatatype() {
        return Builtin.UI2.getDatatype();
    }
}
