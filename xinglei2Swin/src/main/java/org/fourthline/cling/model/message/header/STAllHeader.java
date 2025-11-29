package org.fourthline.cling.model.message.header;

import org.fourthline.cling.model.types.NotificationSubtype;

public class STAllHeader extends UpnpHeader<NotificationSubtype> {
    public STAllHeader() {
        setValue(NotificationSubtype.ALL);
    }

    public void setString(String str) throws InvalidHeaderException {
        if (!str.equals(NotificationSubtype.ALL.getHeaderString())) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid ST header value (not ");
            stringBuilder.append(NotificationSubtype.ALL);
            stringBuilder.append("): ");
            stringBuilder.append(str);
            throw new InvalidHeaderException(stringBuilder.toString());
        }
    }

    public String getString() {
        return ((NotificationSubtype) getValue()).getHeaderString();
    }
}
