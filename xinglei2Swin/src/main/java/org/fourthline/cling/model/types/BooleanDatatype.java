package org.fourthline.cling.model.types;

import java.util.Locale;

public class BooleanDatatype extends AbstractDatatype<Boolean> {
    public boolean isHandlingJavaType(Class cls) {
        if (cls != Boolean.TYPE) {
            if (Boolean.class.isAssignableFrom(cls) == null) {
                return null;
            }
        }
        return true;
    }

    public Boolean valueOf(String str) throws InvalidValueException {
        if (str.equals("")) {
            return null;
        }
        if (!(str.equals("1") || str.toUpperCase(Locale.ROOT).equals("YES"))) {
            if (!str.toUpperCase(Locale.ROOT).equals("TRUE")) {
                if (!(str.equals("0") || str.toUpperCase(Locale.ROOT).equals("NO"))) {
                    if (!str.toUpperCase(Locale.ROOT).equals("FALSE")) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Invalid boolean value string: ");
                        stringBuilder.append(str);
                        throw new InvalidValueException(stringBuilder.toString());
                    }
                }
                return Boolean.valueOf(null);
            }
        }
        return Boolean.valueOf(true);
    }

    public String getString(Boolean bool) throws InvalidValueException {
        if (bool == null) {
            return "";
        }
        return bool.booleanValue() != null ? "1" : "0";
    }
}
