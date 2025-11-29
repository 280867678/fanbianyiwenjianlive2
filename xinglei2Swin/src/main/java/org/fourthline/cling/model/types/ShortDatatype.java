package org.fourthline.cling.model.types;

public class ShortDatatype extends AbstractDatatype<Short> {
    public boolean isHandlingJavaType(Class cls) {
        if (cls != Short.TYPE) {
            if (Short.class.isAssignableFrom(cls) == null) {
                return null;
            }
        }
        return true;
    }

    public Short valueOf(String str) throws InvalidValueException {
        if (str.equals("")) {
            return null;
        }
        try {
            Short valueOf = Short.valueOf(Short.parseShort(str.trim()));
            if (isValid(valueOf)) {
                return valueOf;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Not a valid short: ");
            stringBuilder.append(str);
            throw new InvalidValueException(stringBuilder.toString());
        } catch (Throwable e) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Can't convert string to number: ");
            stringBuilder2.append(str);
            throw new InvalidValueException(stringBuilder2.toString(), e);
        }
    }
}
