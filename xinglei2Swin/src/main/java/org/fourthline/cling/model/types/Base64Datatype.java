package org.fourthline.cling.model.types;

import org.seamless.util.io.Base64Coder;

public class Base64Datatype extends AbstractDatatype<byte[]> {
    public Class<byte[]> getValueType() {
        return byte[].class;
    }

    public byte[] valueOf(String str) throws InvalidValueException {
        if (str.equals("")) {
            return null;
        }
        try {
            return Base64Coder.decode(str);
        } catch (String str2) {
            throw new InvalidValueException(str2.getMessage(), str2);
        }
    }

    public String getString(byte[] bArr) throws InvalidValueException {
        if (bArr == null) {
            return "";
        }
        try {
            return new String(Base64Coder.encode(bArr), "UTF-8");
        } catch (byte[] bArr2) {
            throw new InvalidValueException(bArr2.getMessage(), bArr2);
        }
    }
}
