package org.fourthline.cling.model.types;

public class DoubleDatatype extends AbstractDatatype<Double> {
    public boolean isHandlingJavaType(Class cls) {
        if (cls != Double.TYPE) {
            if (Double.class.isAssignableFrom(cls) == null) {
                return null;
            }
        }
        return true;
    }

    public Double valueOf(String str) throws InvalidValueException {
        if (str.equals("")) {
            return null;
        }
        try {
            str = Double.valueOf(Double.parseDouble(str));
            return str;
        } catch (Throwable e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Can't convert string to number: ");
            stringBuilder.append(str);
            throw new InvalidValueException(stringBuilder.toString(), e);
        }
    }
}
