package org.fourthline.cling.model.message.header;

import org.fourthline.cling.model.types.PragmaType;

public class PragmaHeader extends UpnpHeader<PragmaType> {
    public PragmaHeader(PragmaType pragmaType) {
        setValue(pragmaType);
    }

    public PragmaHeader(String str) {
        setString(str);
    }

    public void setString(String str) throws InvalidHeaderException {
        try {
            setValue(PragmaType.valueOf(str));
        } catch (String str2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid Range Header: ");
            stringBuilder.append(str2.getMessage());
            throw new InvalidHeaderException(stringBuilder.toString());
        }
    }

    public String getString() {
        return ((PragmaType) getValue()).getString();
    }
}
