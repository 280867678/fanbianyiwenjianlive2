package org.fourthline.cling.model.types;

public class FloatDatatype extends AbstractDatatype<Float> {
    public boolean isHandlingJavaType(Class cls) {
        if (cls != Float.TYPE) {
            if (Float.class.isAssignableFrom(cls) == null) {
                return null;
            }
        }
        return true;
    }

    public Float valueOf(String str) throws InvalidValueException {
        if (str.equals("")) {
            return null;
        }
        try {
            str = Float.valueOf(Float.parseFloat(str.trim()));
            return str;
        } catch (Throwable e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Can't convert string to number: ");
            stringBuilder.append(str);
            throw new InvalidValueException(stringBuilder.toString(), e);
        }
    }
}
