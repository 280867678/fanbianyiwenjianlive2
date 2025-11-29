package org.fourthline.cling.model.message.header;

import java.net.URI;
import org.fourthline.cling.model.types.SoapActionType;

public class SoapActionHeader extends UpnpHeader<SoapActionType> {
    public SoapActionHeader(URI uri) {
        setValue(SoapActionType.valueOf(uri.toString()));
    }

    public SoapActionHeader(SoapActionType soapActionType) {
        setValue(soapActionType);
    }

    public SoapActionHeader(String str) throws InvalidHeaderException {
        setString(str);
    }

    public void setString(String str) throws InvalidHeaderException {
        StringBuilder stringBuilder;
        String str2 = "\"";
        try {
            if (!str.startsWith(str2)) {
                if (str.endsWith(str2)) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Invalid SOAP action header, must be enclosed in doublequotes:");
                    stringBuilder.append(str);
                    throw new InvalidHeaderException(stringBuilder.toString());
                }
            }
            setValue(SoapActionType.valueOf(str.substring(1, str.length() - 1)));
        } catch (String str3) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid SOAP action header value, ");
            stringBuilder.append(str3.getMessage());
            throw new InvalidHeaderException(stringBuilder.toString());
        }
    }

    public String getString() {
        StringBuilder stringBuilder = new StringBuilder();
        String str = "\"";
        stringBuilder.append(str);
        stringBuilder.append(((SoapActionType) getValue()).toString());
        stringBuilder.append(str);
        return stringBuilder.toString();
    }
}
