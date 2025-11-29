package org.fourthline.cling.model.message.header;

import java.util.Locale;

public class RootDeviceHeader extends UpnpHeader<String> {
    public RootDeviceHeader() {
        setValue("upnp:rootdevice");
    }

    public void setString(String str) throws InvalidHeaderException {
        if (!str.toLowerCase(Locale.ROOT).equals(getValue())) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid root device NT header value: ");
            stringBuilder.append(str);
            throw new InvalidHeaderException(stringBuilder.toString());
        }
    }

    public String getString() {
        return (String) getValue();
    }
}
