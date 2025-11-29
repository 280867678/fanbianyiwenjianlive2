package org.bouncycastle.asn1.x500.style;

import com.seven.movie.common.utils.IOUtils;
import kotlin.text.Typography;

public class X500NameTokenizer {
    private StringBuffer buf;
    private int index;
    private char separator;
    private String value;

    public X500NameTokenizer(String str) {
        this(str, ',');
    }

    public X500NameTokenizer(String str, char c) {
        this.buf = new StringBuffer();
        this.value = str;
        this.index = -1;
        this.separator = c;
    }

    public boolean hasMoreTokens() {
        return this.index != this.value.length();
    }

    public String nextToken() {
        if (this.index == this.value.length()) {
            return null;
        }
        int i = this.index + 1;
        this.buf.setLength(0);
        Object obj = null;
        int i2 = 0;
        while (i != this.value.length()) {
            char charAt = this.value.charAt(i);
            if (charAt == Typography.quote) {
                if (obj == null) {
                    i2 ^= 1;
                }
            } else if (obj == null) {
                if (i2 == 0) {
                    if (charAt == IOUtils.DIR_SEPARATOR_WINDOWS) {
                        this.buf.append(charAt);
                        obj = 1;
                    } else if (charAt == this.separator) {
                        break;
                    } else {
                        this.buf.append(charAt);
                    }
                    i++;
                }
            }
            this.buf.append(charAt);
            obj = null;
            i++;
        }
        this.index = i;
        return this.buf.toString();
    }
}
