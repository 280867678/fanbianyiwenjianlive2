package org.fourthline.cling.model.message.header;

import java.util.Locale;

public class NTEventHeader extends UpnpHeader<String> {
    public NTEventHeader() {
        setValue("upnp:event");
    }

    public void setString(String str) throws InvalidHeaderException {
        if (!str.toLowerCase(Locale.ROOT).equals(getValue())) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid event NT header value: ");
            stringBuilder.append(str);
            throw new InvalidHeaderException(stringBuilder.toString());
        }
    }

    public String getString() {
        return (String) getValue();
    }
}
