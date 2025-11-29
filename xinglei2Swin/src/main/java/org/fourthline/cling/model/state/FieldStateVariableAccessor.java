package org.fourthline.cling.model.state;

import java.lang.reflect.Field;
import org.seamless.util.Reflections;

public class FieldStateVariableAccessor extends StateVariableAccessor {
    protected Field field;

    public FieldStateVariableAccessor(Field field) {
        this.field = field;
    }

    public Field getField() {
        return this.field;
    }

    public Class<?> getReturnType() {
        return getField().getType();
    }

    public Object read(Object obj) throws Exception {
        return Reflections.get(this.field, obj);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" Field: ");
        stringBuilder.append(getField());
        return stringBuilder.toString();
    }
}
