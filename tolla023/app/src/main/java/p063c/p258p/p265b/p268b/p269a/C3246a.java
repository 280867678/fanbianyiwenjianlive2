package p063c.p258p.p265b.p268b.p269a;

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

/* renamed from: c.p.b.b.a.a */
/* loaded from: classes.dex */
class C3246a implements XmlSerializer {

    /* renamed from: a */
    private static final String[] f13315a = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "&quot;", null, null, null, "&amp;", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "&lt;", null, "&gt;", null};

    /* renamed from: c */
    private int f13317c;

    /* renamed from: d */
    private Writer f13318d;

    /* renamed from: e */
    private OutputStream f13319e;

    /* renamed from: f */
    private CharsetEncoder f13320f;

    /* renamed from: h */
    private boolean f13322h;

    /* renamed from: b */
    private final char[] f13316b = new char[8192];

    /* renamed from: g */
    private ByteBuffer f13321g = ByteBuffer.allocate(8192);

    /* renamed from: a */
    private void m15776a(String str, int i, int i2) {
        if (i2 > 8192) {
            int i3 = i2 + i;
            while (i < i3) {
                int i4 = i + 8192;
                m15776a(str, i, i4 < i3 ? 8192 : i3 - i);
                i = i4;
            }
            return;
        }
        int i5 = this.f13317c;
        if (i5 + i2 > 8192) {
            flush();
            i5 = this.f13317c;
        }
        str.getChars(i, i + i2, this.f13316b, i5);
        this.f13317c = i5 + i2;
    }

    /* renamed from: b */
    private void m15775b(char[] cArr, int i, int i2) {
        String str;
        String[] strArr = f13315a;
        char length = (char) strArr.length;
        int i3 = i2 + i;
        int i4 = i;
        while (i < i3) {
            char c = cArr[i];
            if (c < length && (str = strArr[c]) != null) {
                if (i4 < i) {
                    m15772e(cArr, i4, i - i4);
                }
                i4 = i + 1;
                m15773d(str);
            }
            i++;
        }
        if (i4 < i) {
            m15772e(cArr, i4, i - i4);
        }
    }

    /* renamed from: c */
    private void m15774c(char c) {
        int i = this.f13317c;
        if (i >= 8191) {
            flush();
            i = this.f13317c;
        }
        this.f13316b[i] = c;
        this.f13317c = i + 1;
    }

    /* renamed from: d */
    private void m15773d(String str) {
        m15776a(str, 0, str.length());
    }

    /* renamed from: e */
    private void m15772e(char[] cArr, int i, int i2) {
        if (i2 > 8192) {
            int i3 = i2 + i;
            while (i < i3) {
                int i4 = i + 8192;
                m15772e(cArr, i, i4 < i3 ? 8192 : i3 - i);
                i = i4;
            }
            return;
        }
        int i5 = this.f13317c;
        if (i5 + i2 > 8192) {
            flush();
            i5 = this.f13317c;
        }
        System.arraycopy(cArr, i, this.f13316b, i5, i2);
        this.f13317c = i5 + i2;
    }

    /* renamed from: f */
    private void m15771f(String str) {
        String str2;
        int length = str.length();
        String[] strArr = f13315a;
        char length2 = (char) strArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            char charAt = str.charAt(i);
            if (charAt < length2 && (str2 = strArr[charAt]) != null) {
                if (i2 < i) {
                    m15776a(str, i2, i - i2);
                }
                i2 = i + 1;
                m15773d(str2);
            }
            i++;
        }
        if (i2 < i) {
            m15776a(str, i2, i - i2);
        }
    }

    /* renamed from: g */
    private void m15770g() {
        int position = this.f13321g.position();
        if (position > 0) {
            this.f13321g.flip();
            this.f13319e.write(this.f13321g.array(), 0, position);
            this.f13321g.clear();
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer attribute(String str, String str2, String str3) {
        m15774c(' ');
        if (str != null) {
            m15773d(str);
            m15774c(':');
        }
        m15773d(str2);
        m15773d("=\"");
        m15771f(str3);
        m15774c('\"');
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
        if (this.f13322h) {
            str3 = " />\n";
        } else {
            m15773d("</");
            if (str != null) {
                m15773d(str);
                m15774c(':');
            }
            m15773d(str2);
            str3 = ">\n";
        }
        m15773d(str3);
        this.f13322h = false;
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void entityRef(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void flush() {
        int i = this.f13317c;
        if (i > 0) {
            if (this.f13319e != null) {
                CharBuffer wrap = CharBuffer.wrap(this.f13316b, 0, i);
                CharsetEncoder charsetEncoder = this.f13320f;
                ByteBuffer byteBuffer = this.f13321g;
                while (true) {
                    CoderResult encode = charsetEncoder.encode(wrap, byteBuffer, true);
                    if (encode.isError()) {
                        throw new IOException(encode.toString());
                    }
                    boolean isOverflow = encode.isOverflow();
                    m15770g();
                    if (!isOverflow) {
                        this.f13319e.flush();
                        break;
                    } else {
                        charsetEncoder = this.f13320f;
                        byteBuffer = this.f13321g;
                    }
                }
            } else {
                this.f13318d.write(this.f13316b, 0, i);
                this.f13318d.flush();
            }
            this.f13317c = 0;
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
                this.f13320f = Charset.forName(str).newEncoder();
                this.f13319e = outputStream;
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
        this.f13318d = writer;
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
        m15773d(sb.toString());
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer startTag(String str, String str2) {
        if (this.f13322h) {
            m15773d(">\n");
        }
        m15774c('<');
        if (str != null) {
            m15773d(str);
            m15774c(':');
        }
        m15773d(str2);
        this.f13322h = true;
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer text(String str) {
        if (this.f13322h) {
            m15773d(">");
            this.f13322h = false;
        }
        m15771f(str);
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer text(char[] cArr, int i, int i2) {
        if (this.f13322h) {
            m15773d(">");
            this.f13322h = false;
        }
        m15775b(cArr, i, i2);
        return this;
    }
}
