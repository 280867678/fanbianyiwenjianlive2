package org.fourthline.cling.model.types;

import org.seamless.util.io.HexBin;

public class BinHexDatatype extends AbstractDatatype<byte[]> {
    public Class<byte[]> getValueType() {
        return byte[].class;
    }

    public byte[] valueOf(String str) throws InvalidValueException {
        if (str.equals("")) {
            return null;
        }
        try {
            return HexBin.stringToBytes(str);
        } catch (String str2) {
            throw new InvalidValueException(str2.getMessage(), str2);
        }
    }

    public String getString(byte[] bArr) throws InvalidValueException {
        if (bArr == null) {
            return "";
        }
        try {
            return HexBin.bytesToString(bArr);
        } catch (byte[] bArr2) {
            throw new InvalidValueException(bArr2.getMessage(), bArr2);
        }
    }
}
