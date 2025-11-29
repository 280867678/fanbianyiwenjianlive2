package org.fourthline.cling.model.types;

import org.apache.commons.cli.HelpFormatter;

public class BytesRange {
    public static final String PREFIX = "bytes=";
    private Long byteLength;
    private Long firstByte;
    private Long lastByte;

    public BytesRange(Long l, Long l2) {
        this.firstByte = l;
        this.lastByte = l2;
        this.byteLength = null;
    }

    public BytesRange(Long l, Long l2, Long l3) {
        this.firstByte = l;
        this.lastByte = l2;
        this.byteLength = l3;
    }

    public Long getFirstByte() {
        return this.firstByte;
    }

    public Long getLastByte() {
        return this.lastByte;
    }

    public Long getByteLength() {
        return this.byteLength;
    }

    public String getString() {
        return getString(false, null);
    }

    public String getString(boolean z) {
        return getString(z, null);
    }

    public String getString(boolean z, String str) {
        StringBuilder stringBuilder;
        if (str == null) {
            str = PREFIX;
        }
        if (this.firstByte != null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(this.firstByte.toString());
            str = stringBuilder.toString();
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(HelpFormatter.DEFAULT_OPT_PREFIX);
        str = stringBuilder.toString();
        if (this.lastByte != null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(this.lastByte.toString());
            str = stringBuilder.toString();
        }
        if (!z) {
            return str;
        }
        z = new StringBuilder();
        z.append(str);
        z.append("/");
        str = this.byteLength;
        z.append(str != null ? str.toString() : "*");
        return z.toString();
    }

    public static BytesRange valueOf(String str) throws InvalidValueException {
        return valueOf(str, null);
    }

    public static BytesRange valueOf(String str, String str2) throws InvalidValueException {
        String str3 = PREFIX;
        if (str.startsWith(str2 != null ? str2 : str3)) {
            Long valueOf;
            Long valueOf2;
            if (str2 == null) {
                str2 = str3;
            }
            str2 = str.substring(str2.length()).split("[-/]");
            int length = str2.length;
            Long l = null;
            if (length != 1) {
                if (length != 2) {
                    if (length == 3) {
                        if (!(str2[2].length() == 0 || str2[2].equals("*"))) {
                            valueOf = Long.valueOf(Long.parseLong(str2[2]));
                            valueOf2 = str2[1].length() == 0 ? Long.valueOf(Long.parseLong(str2[1])) : null;
                        }
                    }
                }
                valueOf = null;
                if (str2[1].length() == 0) {
                }
            } else {
                valueOf = null;
                valueOf2 = valueOf;
            }
            if (str2[0].length() != 0) {
                l = Long.valueOf(Long.parseLong(str2[0]));
            }
            if (!(l == null && valueOf2 == null)) {
                return new BytesRange(l, valueOf2, valueOf);
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Can't parse Bytes Range: ");
        stringBuilder.append(str);
        throw new InvalidValueException(stringBuilder.toString());
    }
}
