package org.fourthline.cling.model.types;

public class IntegerDatatype extends AbstractDatatype<Integer> {
    private int byteSize;

    public IntegerDatatype(int i) {
        this.byteSize = i;
    }

    public boolean isHandlingJavaType(Class cls) {
        if (cls != Integer.TYPE) {
            if (Integer.class.isAssignableFrom(cls) == null) {
                return null;
            }
        }
        return true;
    }

    public Integer valueOf(String str) throws InvalidValueException {
        if (str.equals("")) {
            return null;
        }
        try {
            Integer valueOf = Integer.valueOf(Integer.parseInt(str.trim()));
            if (isValid(valueOf)) {
                return valueOf;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Not a ");
            stringBuilder.append(getByteSize());
            stringBuilder.append(" byte(s) integer: ");
            stringBuilder.append(str);
            throw new InvalidValueException(stringBuilder.toString());
        } catch (Throwable e) {
            if (str.equals("NOT_IMPLEMENTED")) {
                return Integer.valueOf(getMaxValue());
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Can't convert string to number: ");
            stringBuilder2.append(str);
            throw new InvalidValueException(stringBuilder2.toString(), e);
        }
    }

    public boolean isValid(Integer num) {
        if (num != null) {
            if (num.intValue() < getMinValue() || num.intValue() > getMaxValue()) {
                return null;
            }
        }
        return true;
    }

    public int getMinValue() {
        int byteSize = getByteSize();
        if (byteSize == 1) {
            return -128;
        }
        if (byteSize == 2) {
            return -32768;
        }
        if (byteSize == 4) {
            return Integer.MIN_VALUE;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid integer byte size: ");
        stringBuilder.append(getByteSize());
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public int getMaxValue() {
        int byteSize = getByteSize();
        if (byteSize == 1) {
            return 127;
        }
        if (byteSize == 2) {
            return 32767;
        }
        if (byteSize == 4) {
            return Integer.MAX_VALUE;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid integer byte size: ");
        stringBuilder.append(getByteSize());
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public int getByteSize() {
        return this.byteSize;
    }
}
