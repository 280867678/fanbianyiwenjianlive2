package p063c.p254o.p261b.p264b.p265a;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.UnsupportedCharsetException;
import org.xmlpull.v1.XmlSerializer;

/* renamed from: c.o.b.b.a.a */
/* loaded from: classes.dex */
class C3217a implements XmlSerializer {

    /* renamed from: a */
    private static final String[] f13260a = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "&quot;", null, null, null, "&amp;", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "&lt;", null, "&gt;", null};

    /* renamed from: c */
    private int f13262c;

    /* renamed from: d */
    private Writer f13263d;

    /* renamed from: e */
    private OutputStream f13264e;

    /* renamed from: f */
    private CharsetEncoder f13265f;

    /* renamed from: h */
    private boolean f13267h;

    /* renamed from: b */
    private final char[] f13261b = new char[8192];

    /* renamed from: g */
    private ByteBuffer f13266g = ByteBuffer.allocate(8192);

    /* renamed from: a */
    private void m14789a(String str, int i, int i2) {
        if (i2 > 8192) {
            int i3 = i2 + i;
            while (i < i3) {
                int i4 = i + 8192;
                m14789a(str, i, i4 < i3 ? 8192 : i3 - i);
                i = i4;
            }
            return;
        }
        int i5 = this.f13262c;
        if (i5 + i2 > 8192) {
            flush();
            i5 = this.f13262c;
        }
        str.getChars(i, i + i2, this.f13261b, i5);
        this.f13262c = i5 + i2;
    }

    /* renamed from: b */
    private void m14788b(char[] cArr, int i, int i2) {
        String str;
        String[] strArr = f13260a;
        char length = (char) strArr.length;
        int i3 = i2 + i;
        int i4 = i;
        while (i < i3) {
            char c = cArr[i];
            if (c < length && (str = strArr[c]) != null) {
                if (i4 < i) {
                    m14785e(cArr, i4, i - i4);
                }
                i4 = i + 1;
                m14786d(str);
            }
            i++;
        }
        if (i4 < i) {
            m14785e(cArr, i4, i - i4);
        }
    }

    /* renamed from: c */
    private void m14787c(char c) {
        int i = this.f13262c;
        if (i >= 8191) {
            flush();
            i = this.f13262c;
        }
        this.f13261b[i] = c;
        this.f13262c = i + 1;
    }

    /* renamed from: d */
    private void m14786d(String str) {
        m14789a(str, 0, str.length());
    }

    /* renamed from: e */
    private void m14785e(char[] cArr, int i, int i2) {
        if (i2 > 8192) {
            int i3 = i2 + i;
            while (i < i3) {
                int i4 = i + 8192;
                m14785e(cArr, i, i4 < i3 ? 8192 : i3 - i);
                i = i4;
            }
            return;
        }
        int i5 = this.f13262c;
        if (i5 + i2 > 8192) {
            flush();
            i5 = this.f13262c;
        }
        System.arraycopy(cArr, i, this.f13261b, i5, i2);
        this.f13262c = i5 + i2;
    }

    /* renamed from: f */
    private void m14784f(String str) {
        String str2;
        int length = str.length();
        String[] strArr = f13260a;
        char length2 = (char) strArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            char charAt = str.charAt(i);
            if (charAt < length2 && (str2 = strArr[charAt]) != null) {
                if (i2 < i) {
                    m14789a(str, i2, i - i2);
                }
                i2 = i + 1;
                m14786d(str2);
            }
            i++;
        }
        if (i2 < i) {
            m14789a(str, i2, i - i2);
        }
    }

    /* renamed from: g */
    private void m14783g() {
        int position = this.f13266g.position();
        if (position > 0) {
            this.f13266g.flip();
            this.f13264e.write(this.f13266g.array(), 0, position);
            this.f13266g.clear();
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer attribute(String str, String str2, String str3) {
        m14787c(' ');
        if (str != null) {
            m14786d(str);
            m14787c(':');
        }
        m14786d(str2);
        m14786d("=\"");
        m14784f(str3);
        m14787c('\"');
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void cdsect(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void comment(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void docdecl(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void endDocument() {
        flush();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer endTag(String str, String str2) {
        String str3;
        if (this.f13267h) {
            str3 = " />\n";
        } else {
            m14786d("</");
            if (str != null) {
                m14786d(str);
                m14787c(':');
            }
            m14786d(str2);
            str3 = ">\n";
        }
        m14786d(str3);
        this.f13267h = false;
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void entityRef(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void flush() {
        int i = this.f13262c;
        if (i > 0) {
            if (this.f13264e != null) {
                CharBuffer wrap = CharBuffer.wrap(this.f13261b, 0, i);
                CharsetEncoder charsetEncoder = this.f13265f;
                ByteBuffer byteBuffer = this.f13266g;
                while (true) {
                    CoderResult encode = charsetEncoder.encode(wrap, byteBuffer, true);
                    if (encode.isError()) {
                        throw new IOException(encode.toString());
                    }
                    boolean isOverflow = encode.isOverflow();
                    m14783g();
                    if (!isOverflow) {
                        this.f13264e.flush();
                        break;
                    } else {
                        charsetEncoder = this.f13265f;
                        byteBuffer = this.f13266g;
                    }
                }
            } else {
                this.f13263d.write(this.f13261b, 0, i);
                this.f13263d.flush();
            }
            this.f13262c = 0;
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public int getDepth() {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public boolean getFeature(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public String getName() {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public String getNamespace() {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public String getPrefix(String str, boolean z) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public Object getProperty(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void ignorableWhitespace(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void processingInstruction(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setFeature(String str, boolean z) {
        if (str.equals("http://xmlpull.org/v1/doc/features.html#indent-output")) {
            return;
        }
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setOutput(OutputStream outputStream, String str) {
        if (outputStream != null) {
            try {
                this.f13265f = Charset.forName(str).newEncoder();
                this.f13264e = outputStream;
                return;
            } catch (IllegalCharsetNameException e) {
                throw ((UnsupportedEncodingException) new UnsupportedEncodingException(str).initCause(e));
            } catch (UnsupportedCharsetException e2) {
                throw ((UnsupportedEncodingException) new UnsupportedEncodingException(str).initCause(e2));
            }
        }
        throw new IllegalArgumentException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setOutput(Writer writer) {
        this.f13263d = writer;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setPrefix(String str, String str2) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setProperty(String str, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void startDocument(String str, Boolean bool) {
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version='1.0' encoding='utf-8' standalone='");
        sb.append(bool.booleanValue() ? "yes" : "no");
        sb.append("' ?>\n");
        m14786d(sb.toString());
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer startTag(String str, String str2) {
        if (this.f13267h) {
            m14786d(">\n");
        }
        m14787c('<');
        if (str != null) {
            m14786d(str);
            m14787c(':');
        }
        m14786d(str2);
        this.f13267h = true;
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer text(String str) {
        if (this.f13267h) {
            m14786d(">");
            this.f13267h = false;
        }
        m14784f(str);
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer text(char[] cArr, int i, int i2) {
        if (this.f13267h) {
            m14786d(">");
            this.f13267h = false;
        }
        m14788b(cArr, i, i2);
        return this;
    }
}
