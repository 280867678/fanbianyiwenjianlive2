package org.fourthline.cling.model.message.header;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MANHeader extends UpnpHeader<String> {
    public static final Pattern NAMESPACE_PATTERN = Pattern.compile(";\\s?ns\\s?=\\s?([0-9]{2})");
    public static final Pattern PATTERN = Pattern.compile("\"(.+?)\"(;.+?)??");
    public String namespace;

    public MANHeader(String str) {
        setValue(str);
    }

    public MANHeader(String str, String str2) {
        this(str);
        this.namespace = str2;
    }

    public void setString(String str) throws InvalidHeaderException {
        Matcher matcher = PATTERN.matcher(str);
        if (matcher.matches()) {
            setValue(matcher.group(1));
            if (matcher.group(2) != null) {
                matcher = NAMESPACE_PATTERN.matcher(matcher.group(2));
                if (matcher.matches()) {
                    setNamespace(matcher.group(1));
                    return;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Invalid namespace in MAN header value: ");
                stringBuilder.append(str);
                throw new InvalidHeaderException(stringBuilder.toString());
            }
            return;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid MAN header value: ");
        stringBuilder.append(str);
        throw new InvalidHeaderException(stringBuilder.toString());
    }

    public String getString() {
        if (getValue() == null) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String str = "\"";
        stringBuilder.append(str);
        stringBuilder.append((String) getValue());
        stringBuilder.append(str);
        if (getNamespace() != null) {
            stringBuilder.append("; ns=");
            stringBuilder.append(getNamespace());
        }
        return stringBuilder.toString();
    }

    public String getNamespace() {
        return this.namespace;
    }

    public void setNamespace(String str) {
        this.namespace = str;
    }
}
