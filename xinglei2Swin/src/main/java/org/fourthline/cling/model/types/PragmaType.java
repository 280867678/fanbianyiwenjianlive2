package org.fourthline.cling.model.types;

public class PragmaType {
    private boolean quote;
    private String token;
    private String value;

    public PragmaType(String str, String str2, boolean z) {
        this.token = str;
        this.value = str2;
        this.quote = z;
    }

    public PragmaType(String str, String str2) {
        this.token = str;
        this.value = str2;
    }

    public PragmaType(String str) {
        this.token = null;
        this.value = str;
    }

    public String getToken() {
        return this.token;
    }

    public String getValue() {
        return this.value;
    }

    public String getString() {
        StringBuilder stringBuilder;
        String str = "";
        if (this.token != null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(this.token);
            stringBuilder.append("=");
            str = stringBuilder.toString();
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        if (this.quote) {
            StringBuilder stringBuilder2 = new StringBuilder();
            String str2 = "\"";
            stringBuilder2.append(str2);
            stringBuilder2.append(this.value);
            stringBuilder2.append(str2);
            str = stringBuilder2.toString();
        } else {
            str = this.value;
        }
        stringBuilder.append(str);
        return stringBuilder.toString();
    }

    public static PragmaType valueOf(String str) throws InvalidValueException {
        if (str.length() != 0) {
            String str2 = null;
            String[] split = str.split("=");
            boolean z = false;
            if (split.length > 1) {
                str2 = split[0];
                str = split[1];
                String str3 = "\"";
                if (str.startsWith(str3) && str.endsWith(str3)) {
                    str = str.substring(1, str.length() - 1);
                    z = true;
                }
            }
            return new PragmaType(str2, str, z);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Can't parse Bytes Range: ");
        stringBuilder.append(str);
        throw new InvalidValueException(stringBuilder.toString());
    }
}
