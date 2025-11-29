package org.fourthline.cling.model.types;

public class UnsignedIntegerTwoBytesDatatype extends AbstractDatatype<UnsignedIntegerTwoBytes> {
    public UnsignedIntegerTwoBytes valueOf(String str) throws InvalidValueException {
        if (str.equals("")) {
            return null;
        }
        try {
            return new UnsignedIntegerTwoBytes(str);
        } catch (Throwable e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Can't convert string to number or not in range: ");
            stringBuilder.append(str);
            throw new InvalidValueException(stringBuilder.toString(), e);
        }
    }
}
