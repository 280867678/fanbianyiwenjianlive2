package org.fourthline.cling.model.message.header;

public class EXTHeader extends UpnpHeader<String> {
    public static final String DEFAULT_VALUE = "";

    public EXTHeader() {
        setValue("");
    }

    public void setString(String str) throws InvalidHeaderException {
        if (str == null) {
            return;
        }
        if (str.length() > 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid EXT header, it has no value: ");
            stringBuilder.append(str);
            throw new InvalidHeaderException(stringBuilder.toString());
        }
    }

    public String getString() {
        return (String) getValue();
    }
}
