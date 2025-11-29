package org.bouncycastle.i18n.filter;

import kotlin.text.Typography;

public class HTMLFilter implements Filter {
    public String doFilter(String str) {
        StringBuffer stringBuffer = new StringBuffer(str);
        int i = 0;
        while (i < stringBuffer.length()) {
            int i2;
            String str2;
            char charAt = stringBuffer.charAt(i);
            if (charAt == Typography.quote) {
                i2 = i + 1;
                str2 = "&#34";
            } else if (charAt == '#') {
                i2 = i + 1;
                str2 = "&#35";
            } else if (charAt == '+') {
                i2 = i + 1;
                str2 = "&#43";
            } else if (charAt == '-') {
                i2 = i + 1;
                str2 = "&#45";
            } else if (charAt == Typography.greater) {
                i2 = i + 1;
                str2 = "&#62";
            } else if (charAt == ';') {
                i2 = i + 1;
                str2 = "&#59";
            } else if (charAt != Typography.less) {
                switch (charAt) {
                    case '%':
                        i2 = i + 1;
                        str2 = "&#37";
                        break;
                    case '&':
                        i2 = i + 1;
                        str2 = "&#38";
                        break;
                    case '\'':
                        i2 = i + 1;
                        str2 = "&#39";
                        break;
                    case '(':
                        i2 = i + 1;
                        str2 = "&#40";
                        break;
                    case ')':
                        i2 = i + 1;
                        str2 = "&#41";
                        break;
                    default:
                        i -= 3;
                        continue;
                }
            } else {
                i2 = i + 1;
                str2 = "&#60";
            }
            stringBuffer.replace(i, i2, str2);
            i += 4;
        }
        return stringBuffer.toString();
    }

    public String doFilterUrl(String str) {
        return doFilter(str);
    }
}
