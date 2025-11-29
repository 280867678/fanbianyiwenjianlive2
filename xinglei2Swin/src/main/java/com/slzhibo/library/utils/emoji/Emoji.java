package com.slzhibo.library.utils.emoji;

import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;

public class Emoji {
    private final List<String> aliases;
    private final String description;
    private final String htmlDec;
    private final String htmlHex;
    private final boolean supportsFitzpatrick;
    private final List<String> tags;
    private final String unicode;

    protected Emoji(String str, boolean z, List<String> list, List<String> list2, byte... bArr) {
        this.description = str;
        this.supportsFitzpatrick = z;
        this.aliases = Collections.unmodifiableList(list);
        this.tags = Collections.unmodifiableList(list2);
        this.unicode = new String(bArr, StandardCharsets.UTF_8);
        str = getUnicode().length();
        z = new String[str];
        list = new String[str];
        bArr = null;
        int i = 0;
        while (bArr < str) {
            z[i] = String.format("&#%d;", new Object[]{Integer.valueOf(getUnicode().codePointAt(bArr))});
            int i2 = i + 1;
            list[i] = String.format("&#x%x;", new Object[]{Integer.valueOf(r1)});
            bArr += Character.charCount(r1);
            i = i2;
        }
        this.htmlDec = stringJoin(z, i);
        this.htmlHex = stringJoin(list, i);
    }

    private String stringJoin(String[] strArr, int i) {
        String str = "";
        for (int i2 = 0; i2 < i; i2++) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(strArr[i2]);
            str = stringBuilder.toString();
        }
        return str;
    }

    public String getDescription() {
        return this.description;
    }

    public boolean supportsFitzpatrick() {
        return this.supportsFitzpatrick;
    }

    public List<String> getAliases() {
        return this.aliases;
    }

    public List<String> getTags() {
        return this.tags;
    }

    public String getUnicode() {
        return this.unicode;
    }

    public String getUnicode(Fitzpatrick fitzpatrick) {
        if (!supportsFitzpatrick()) {
            throw new UnsupportedOperationException("Cannot get the unicode with a fitzpatrick modifier, the emoji doesn't support fitzpatrick.");
        } else if (fitzpatrick == null) {
            return getUnicode();
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(getUnicode());
            stringBuilder.append(fitzpatrick.unicode);
            return stringBuilder.toString();
        }
    }

    public String getHtmlDecimal() {
        return this.htmlDec;
    }

    public String getHtmlHexidecimal() {
        return getHtmlHexadecimal();
    }

    public String getHtmlHexadecimal() {
        return this.htmlHex;
    }

    public boolean equals(Object obj) {
        return (obj == null || !(obj instanceof Emoji) || ((Emoji) obj).getUnicode().equals(getUnicode()) == null) ? null : true;
    }

    public int hashCode() {
        return this.unicode.hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Emoji{description='");
        stringBuilder.append(this.description);
        stringBuilder.append('\'');
        stringBuilder.append(", supportsFitzpatrick=");
        stringBuilder.append(this.supportsFitzpatrick);
        stringBuilder.append(", aliases=");
        stringBuilder.append(this.aliases);
        stringBuilder.append(", tags=");
        stringBuilder.append(this.tags);
        stringBuilder.append(", unicode='");
        stringBuilder.append(this.unicode);
        stringBuilder.append('\'');
        stringBuilder.append(", htmlDec='");
        stringBuilder.append(this.htmlDec);
        stringBuilder.append('\'');
        stringBuilder.append(", htmlHex='");
        stringBuilder.append(this.htmlHex);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
