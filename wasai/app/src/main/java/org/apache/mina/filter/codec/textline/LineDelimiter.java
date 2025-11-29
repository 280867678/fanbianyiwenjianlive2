package org.apache.mina.filter.codec.textline;

import com.tencent.qcloud.core.util.IOUtils;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.io.PrintWriter;

/* loaded from: classes2.dex */
public class LineDelimiter {
    public static final LineDelimiter DEFAULT;
    private final String value;
    public static final LineDelimiter AUTO = new LineDelimiter("");
    public static final LineDelimiter CRLF = new LineDelimiter("\r\n");
    public static final LineDelimiter UNIX = new LineDelimiter(IOUtils.LINE_SEPARATOR_UNIX);
    public static final LineDelimiter WINDOWS = CRLF;
    public static final LineDelimiter MAC = new LineDelimiter("\r");
    public static final LineDelimiter NUL = new LineDelimiter("\u0000");

    static {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        new PrintWriter((OutputStream) byteArrayOutputStream, true).println();
        DEFAULT = new LineDelimiter(new String(byteArrayOutputStream.toByteArray()));
    }

    public LineDelimiter(String str) {
        if (str != null) {
            this.value = str;
            return;
        }
        throw new IllegalArgumentException("delimiter");
    }

    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LineDelimiter)) {
            return false;
        }
        return this.value.equals(((LineDelimiter) obj).value);
    }

    public String toString() {
        if (this.value.length() == 0) {
            return "delimiter: auto";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("delimiter:");
        for (int i = 0; i < this.value.length(); i++) {
            sb.append(" 0x");
            sb.append(Integer.toHexString(this.value.charAt(i)));
        }
        return sb.toString();
    }
}
