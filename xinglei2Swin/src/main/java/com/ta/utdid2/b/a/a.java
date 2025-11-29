package com.ta.utdid2.b.a;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import kotlin.text.Typography;
import org.xmlpull.v1.XmlSerializer;

class a implements XmlSerializer {
    private static String a = "xmlpull.org/v1/doc/features.html#indent-output";
    private static final String[] a = new String[]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "&quot;", null, null, null, "&amp;", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "&lt;", null, "&gt;", null};
    private OutputStream a;
    private Writer a;
    private ByteBuffer a = ByteBuffer.allocate(8192);
    private CharsetEncoder a;
    private final char[] a = new char[8192];
    private boolean e;
    private int mPos;

    a() {
    }

    private void append(char c) throws IOException {
        int i = this.mPos;
        if (i >= 8191) {
            flush();
            i = this.mPos;
        }
        this.a[i] = c;
        this.mPos = i + 1;
    }

    private void a(String str, int i, int i2) throws IOException {
        if (i2 > 8192) {
            i2 += i;
            while (i < i2) {
                int i3 = i + 8192;
                a(str, i, i3 < i2 ? 8192 : i2 - i);
                i = i3;
            }
            return;
        }
        i3 = this.mPos;
        if (i3 + i2 > 8192) {
            flush();
            i3 = this.mPos;
        }
        str.getChars(i, i + i2, this.a, i3);
        this.mPos = i3 + i2;
    }

    private void append(char[] cArr, int i, int i2) throws IOException {
        if (i2 > 8192) {
            i2 += i;
            while (i < i2) {
                int i3 = i + 8192;
                append(cArr, i, i3 < i2 ? 8192 : i2 - i);
                i = i3;
            }
            return;
        }
        i3 = this.mPos;
        if (i3 + i2 > 8192) {
            flush();
            i3 = this.mPos;
        }
        System.arraycopy(cArr, i, this.a, i3, i2);
        this.mPos = i3 + i2;
    }

    private void append(String str) throws IOException {
        a(str, 0, str.length());
    }

    private void a(String str) throws IOException {
        int length = str.length();
        String[] strArr = a;
        char length2 = (char) strArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            char charAt = str.charAt(i);
            if (charAt < length2) {
                String str2 = strArr[charAt];
                if (str2 != null) {
                    if (i2 < i) {
                        a(str, i2, i - i2);
                    }
                    i2 = i + 1;
                    append(str2);
                }
            }
            i++;
        }
        if (i2 < i) {
            a(str, i2, i - i2);
        }
    }

    private void a(char[] cArr, int i, int i2) throws IOException {
        String[] strArr = a;
        char length = (char) strArr.length;
        i2 += i;
        int i3 = i;
        while (i < i2) {
            char c = cArr[i];
            if (c < length) {
                String str = strArr[c];
                if (str != null) {
                    if (i3 < i) {
                        append(cArr, i3, i - i3);
                    }
                    i3 = i + 1;
                    append(str);
                }
            }
            i++;
        }
        if (i3 < i) {
            append(cArr, i3, i - i3);
        }
    }

    public XmlSerializer attribute(String str, String str2, String str3) throws IOException, IllegalArgumentException, IllegalStateException {
        append(' ');
        if (str != null) {
            append(str);
            append(':');
        }
        append(str2);
        append("=\"");
        a(str3);
        append((char) Typography.quote);
        return this;
    }

    public void cdsect(String str) throws IOException, IllegalArgumentException, IllegalStateException {
        throw new UnsupportedOperationException();
    }

    public void comment(String str) throws IOException, IllegalArgumentException, IllegalStateException {
        throw new UnsupportedOperationException();
    }

    public void docdecl(String str) throws IOException, IllegalArgumentException, IllegalStateException {
        throw new UnsupportedOperationException();
    }

    public void endDocument() throws IOException, IllegalArgumentException, IllegalStateException {
        flush();
    }

    public XmlSerializer endTag(String str, String str2) throws IOException, IllegalArgumentException, IllegalStateException {
        if (this.e) {
            append(" />\n");
        } else {
            append("</");
            if (str != null) {
                append(str);
                append(':');
            }
            append(str2);
            append(">\n");
        }
        this.e = null;
        return this;
    }

    public void entityRef(String str) throws IOException, IllegalArgumentException, IllegalStateException {
        throw new UnsupportedOperationException();
    }

    private void a() throws IOException {
        int position = this.a.position();
        if (position > 0) {
            this.a.flip();
            this.a.write(this.a.array(), 0, position);
            this.a.clear();
        }
    }

    public void flush() throws IOException {
        int i = this.mPos;
        if (i > 0) {
            if (this.a != null) {
                CharBuffer wrap = CharBuffer.wrap(this.a, 0, i);
                CoderResult encode = this.a.encode(wrap, this.a, true);
                while (!encode.isError()) {
                    if (encode.isOverflow()) {
                        a();
                        encode = this.a.encode(wrap, this.a, true);
                    } else {
                        a();
                        this.a.flush();
                    }
                }
                throw new IOException(encode.toString());
            }
            this.a.write(this.a, 0, i);
            this.a.flush();
            this.mPos = 0;
        }
    }

    public int getDepth() {
        throw new UnsupportedOperationException();
    }

    public boolean getFeature(String str) {
        throw new UnsupportedOperationException();
    }

    public String getName() {
        throw new UnsupportedOperationException();
    }

    public String getNamespace() {
        throw new UnsupportedOperationException();
    }

    public String getPrefix(String str, boolean z) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    public Object getProperty(String str) {
        throw new UnsupportedOperationException();
    }

    public void ignorableWhitespace(String str) throws IOException, IllegalArgumentException, IllegalStateException {
        throw new UnsupportedOperationException();
    }

    public void processingInstruction(String str) throws IOException, IllegalArgumentException, IllegalStateException {
        throw new UnsupportedOperationException();
    }

    static String d() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("http://");
        stringBuilder.append(a);
        return stringBuilder.toString();
    }

    public void setFeature(String str, boolean z) throws IllegalArgumentException, IllegalStateException {
        if (str.equals(d()) == null) {
            throw new UnsupportedOperationException();
        }
    }

    public void setOutput(OutputStream outputStream, String str) throws IOException, IllegalArgumentException, IllegalStateException {
        if (outputStream != null) {
            try {
                this.a = Charset.forName(str).newEncoder();
                this.a = outputStream;
                return;
            } catch (OutputStream outputStream2) {
                throw ((UnsupportedEncodingException) new UnsupportedEncodingException(str).initCause(outputStream2));
            } catch (OutputStream outputStream22) {
                throw ((UnsupportedEncodingException) new UnsupportedEncodingException(str).initCause(outputStream22));
            }
        }
        throw new IllegalArgumentException();
    }

    public void setOutput(Writer writer) throws IOException, IllegalArgumentException, IllegalStateException {
        this.a = writer;
    }

    public void setPrefix(String str, String str2) throws IOException, IllegalArgumentException, IllegalStateException {
        throw new UnsupportedOperationException();
    }

    public void setProperty(String str, Object obj) throws IllegalArgumentException, IllegalStateException {
        throw new UnsupportedOperationException();
    }

    public void startDocument(String str, Boolean bool) throws IOException, IllegalArgumentException, IllegalStateException {
        str = new StringBuilder();
        str.append("<?xml version='1.0' encoding='utf-8' standalone='");
        str.append(bool.booleanValue() != null ? "yes" : "no");
        str.append("' ?>\n");
        append(str.toString());
    }

    public XmlSerializer startTag(String str, String str2) throws IOException, IllegalArgumentException, IllegalStateException {
        if (this.e) {
            append(">\n");
        }
        append((char) Typography.less);
        if (str != null) {
            append(str);
            append(':');
        }
        append(str2);
        this.e = true;
        return this;
    }

    public XmlSerializer text(char[] cArr, int i, int i2) throws IOException, IllegalArgumentException, IllegalStateException {
        if (this.e) {
            append(">");
            this.e = false;
        }
        a(cArr, i, i2);
        return this;
    }

    public XmlSerializer text(String str) throws IOException, IllegalArgumentException, IllegalStateException {
        if (this.e) {
            append(">");
            this.e = false;
        }
        a(str);
        return this;
    }
}
