package org.fourthline.cling.model.message.header;

import java.net.URI;
import org.fourthline.cling.model.types.ServiceType;
import org.fourthline.cling.model.types.UDAServiceType;

public class UDAServiceTypeHeader extends ServiceTypeHeader {
    public UDAServiceTypeHeader(URI uri) {
        super(uri);
    }

    public UDAServiceTypeHeader(UDAServiceType uDAServiceType) {
        super((ServiceType) uDAServiceType);
    }

    public void setString(String str) throws InvalidHeaderException {
        try {
            setValue(UDAServiceType.valueOf(str));
        } catch (String str2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid UDA service type header value, ");
            stringBuilder.append(str2.getMessage());
            throw new InvalidHeaderException(stringBuilder.toString());
        }
    }
}
