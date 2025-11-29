package org.fourthline.cling.model.message.header;

import org.fourthline.cling.model.types.UDN;

public class UDNHeader extends UpnpHeader<UDN> {
    public UDNHeader(UDN udn) {
        setValue(udn);
    }

    public void setString(String str) throws InvalidHeaderException {
        StringBuilder stringBuilder;
        if (!str.startsWith("uuid:")) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid UDA header value, must start with 'uuid:': ");
            stringBuilder.append(str);
            throw new InvalidHeaderException(stringBuilder.toString());
        } else if (str.contains("::urn")) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid UDA header value, must not contain '::urn': ");
            stringBuilder.append(str);
            throw new InvalidHeaderException(stringBuilder.toString());
        } else {
            setValue(new UDN(str.substring(5)));
        }
    }

    public String getString() {
        return ((UDN) getValue()).toString();
    }
}
