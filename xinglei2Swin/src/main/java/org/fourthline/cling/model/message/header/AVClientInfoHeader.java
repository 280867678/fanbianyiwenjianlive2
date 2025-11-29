package org.fourthline.cling.model.message.header;

public class AVClientInfoHeader extends UpnpHeader<String> {
    public AVClientInfoHeader(String str) {
        setValue(str);
    }

    public void setString(String str) throws InvalidHeaderException {
        setValue(str);
    }

    public String getString() {
        return (String) getValue();
    }
}
