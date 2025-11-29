package org.bouncycastle.i18n.filter;

import com.seven.movie.common.utils.IOUtils;
import kotlin.text.Typography;

public class SQLFilter implements Filter {
    public String doFilter(String str) {
        StringBuffer stringBuffer = new StringBuffer(str);
        int i = 0;
        while (i < stringBuffer.length()) {
            int i2;
            String str2;
            char charAt = stringBuffer.charAt(i);
            if (charAt == '\n') {
                i2 = i + 1;
                str2 = "\\n";
            } else if (charAt == '\r') {
                i2 = i + 1;
                str2 = "\\r";
            } else if (charAt == Typography.quote) {
                i2 = i + 1;
                str2 = "\\\"";
            } else if (charAt == '\'') {
                i2 = i + 1;
                str2 = "\\'";
            } else if (charAt == '-') {
                i2 = i + 1;
                str2 = "\\-";
            } else if (charAt == IOUtils.DIR_SEPARATOR_UNIX) {
                i2 = i + 1;
                str2 = "\\/";
            } else if (charAt == ';') {
                i2 = i + 1;
                str2 = "\\;";
            } else if (charAt == '=') {
                i2 = i + 1;
                str2 = "\\=";
            } else if (charAt != IOUtils.DIR_SEPARATOR_WINDOWS) {
                i2 = i;
                i = i2 + 1;
            } else {
                i2 = i + 1;
                str2 = "\\\\";
            }
            stringBuffer.replace(i, i2, str2);
            i = i2 + 1;
        }
        return stringBuffer.toString();
    }

    public String doFilterUrl(String str) {
        return doFilter(str);
    }
}
