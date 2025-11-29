package org.fourthline.cling.model.message.header;

public class SubscriptionIdHeader extends UpnpHeader<String> {
    public static final String PREFIX = "uuid:";

    public SubscriptionIdHeader(String str) {
        setValue(str);
    }

    public void setString(String str) throws InvalidHeaderException {
        if (str.startsWith("uuid:")) {
            setValue(str);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid subscription ID header value, must start with 'uuid:': ");
        stringBuilder.append(str);
        throw new InvalidHeaderException(stringBuilder.toString());
    }

    public String getString() {
        return (String) getValue();
    }
}
