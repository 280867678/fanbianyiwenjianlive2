package org.fourthline.cling.model.message.header;

import org.seamless.util.io.HexBin;

public class InterfaceMacHeader extends UpnpHeader<byte[]> {
    public InterfaceMacHeader(byte[] bArr) {
        setValue(bArr);
    }

    public InterfaceMacHeader(String str) {
        setString(str);
    }

    public void setString(String str) throws InvalidHeaderException {
        Object stringToBytes = HexBin.stringToBytes(str, ":");
        setValue(stringToBytes);
        if (stringToBytes.length != 6) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid MAC address: ");
            stringBuilder.append(str);
            throw new InvalidHeaderException(stringBuilder.toString());
        }
    }

    public String getString() {
        return HexBin.bytesToString((byte[]) getValue(), ":");
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(");
        stringBuilder.append(InterfaceMacHeader.class.getSimpleName());
        stringBuilder.append(") '");
        stringBuilder.append(getString());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}
