package org.fourthline.cling.model.types;

import java.lang.reflect.ParameterizedType;
import org.fourthline.cling.model.types.Datatype.Builtin;

public abstract class AbstractDatatype<V> implements Datatype<V> {
    private Builtin builtin;

    public V valueOf(String str) throws InvalidValueException {
        return null;
    }

    protected Class<V> getValueType() {
        return (Class) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
    }

    public boolean isHandlingJavaType(Class cls) {
        return getValueType().isAssignableFrom(cls);
    }

    public Builtin getBuiltin() {
        return this.builtin;
    }

    public void setBuiltin(Builtin builtin) {
        this.builtin = builtin;
    }

    public String getString(V v) throws InvalidValueException {
        if (v == null) {
            return "";
        }
        if (isValid(v)) {
            return v.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Value is not valid: ");
        stringBuilder.append(v);
        throw new InvalidValueException(stringBuilder.toString());
    }

    public boolean isValid(V v) {
        if (v != null) {
            if (getValueType().isAssignableFrom(v.getClass()) == null) {
                return null;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(");
        stringBuilder.append(getClass().getSimpleName());
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public String getDisplayString() {
        if (this instanceof CustomDatatype) {
            return ((CustomDatatype) this).getName();
        }
        if (getBuiltin() != null) {
            return getBuiltin().getDescriptorName();
        }
        return getValueType().getSimpleName();
    }
}
