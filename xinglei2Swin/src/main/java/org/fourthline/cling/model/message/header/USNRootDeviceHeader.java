package org.fourthline.cling.model.message.header;

import org.fourthline.cling.model.types.UDN;

public class USNRootDeviceHeader extends UpnpHeader<UDN> {
    public static final String ROOT_DEVICE_SUFFIX = "::upnp:rootdevice";

    public USNRootDeviceHeader(UDN udn) {
        setValue(udn);
    }

    public void setString(String str) throws InvalidHeaderException {
        if (str.startsWith("uuid:") && str.endsWith(ROOT_DEVICE_SUFFIX)) {
            setValue(new UDN(str.substring(5, str.length() - 17)));
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid root device USN header value, must start with 'uuid:' and end with '::upnp:rootdevice' but is '");
        stringBuilder.append(str);
        stringBuilder.append("'");
        throw new InvalidHeaderException(stringBuilder.toString());
    }

    public String getString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(((UDN) getValue()).toString());
        stringBuilder.append(ROOT_DEVICE_SUFFIX);
        return stringBuilder.toString();
    }
}
