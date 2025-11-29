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
class C3199a implements XmlSerializer {

    /* renamed from: a */
    private static final String[] f13254a = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "&quot;", null, null, null, "&amp;", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "&lt;", null, "&gt;", null};

    /* renamed from: c */
    private int f13256c;

    /* renamed from: d */
    private Writer f13257d;

    /* renamed from: e */
    private OutputStream f13258e;

    /* renamed from: f */
    private CharsetEncoder f13259f;

    /* renamed from: h */
    private boolean f13261h;

    /* renamed from: b */
    private final char[] f13255b = new char[8192];

    /* renamed from: g */
    private ByteBuffer f13260g = ByteBuffer.allocate(8192);

    /* renamed from: a */
    private void m14991a(String str, int i, int i2) {
        if (i2 > 8192) {
            int i3 = i2 + i;
            while (i < i3) {
                int i4 = i + 8192;
                m14991a(str, i, i4 < i3 ? 8192 : i3 - i);
                i = i4;
            }
            return;
        }
        int i5 = this.f13256c;
        if (i5 + i2 > 8192) {
            flush();
            i5 = this.f13256c;
        }
        str.getChars(i, i + i2, this.f13255b, i5);
        this.f13256c = i5 + i2;
    }

    /* renamed from: b */
    private void m14992b(char[] cArr, int i, int i2) {
        String str;
        String[] strArr = f13254a;
        char length = (char) strArr.length;
        int i3 = i2 + i;
        int i4 = i;
        while (i < i3) {
            char c = cArr[i];
            if (c < length && (str = strArr[c]) != null) {
                if (i4 < i) {
                    m14995e(cArr, i4, i - i4);
                }
                i4 = i + 1;
                m14994d(str);
            }
            i++;
        }
        if (i4 < i) {
            m14995e(cArr, i4, i - i4);
        }
    }

    /* renamed from: c */
    private void m14993c(char c) {
        int i = this.f13256c;
        if (i >= 8191) {
            flush();
            i = this.f13256c;
        }
        this.f13255b[i] = c;
        this.f13256c = i + 1;
    }

    /* renamed from: d */
    private void m14994d(String str) {
        m14991a(str, 0, str.length());
    }

    /* renamed from: e */
    private void m14995e(char[] cArr, int i, int i2) {
        if (i2 > 8192) {
            int i3 = i2 + i;
            while (i < i3) {
                int i4 = i + 8192;
                m14995e(cArr, i, i4 < i3 ? 8192 : i3 - i);
                i = i4;
            }
            return;
        }
        int i5 = this.f13256c;
        if (i5 + i2 > 8192) {
            flush();
            i5 = this.f13256c;
        }
        System.arraycopy(cArr, i, this.f13255b, i5, i2);
        this.f13256c = i5 + i2;
    }

    /* renamed from: f */
    private void m14996f(String str) {
        String str2;
        int length = str.length();
        String[] strArr = f13254a;
        char length2 = (char) strArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            char charAt = str.charAt(i);
            if (charAt < length2 && (str2 = strArr[charAt]) != null) {
                if (i2 < i) {
                    m14991a(str, i2, i - i2);
                }
                i2 = i + 1;
                m14994d(str2);
            }
            i++;
        }
        if (i2 < i) {
            m14991a(str, i2, i - i2);
        }
    }

    /* renamed from: g */
    private void m14997g() {
        int position = this.f13260g.position();
        if (position > 0) {
            this.f13260g.flip();
            this.f13258e.write(this.f13260g.array(), 0, position);
            this.f13260g.clear();
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer attribute(String str, String str2, String str3) {
        m14993c(' ');
        if (str != null) {
            m14994d(str);
            m14993c(':');
        }
        m14994d(str2);
        m14994d("=\"");
        m14996f(str3);
        m14993c('\"');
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
        if (this.f13261h) {
            str3 = " />\n";
        } else {
            m14994d("</");
            if (str != null) {
                m14994d(str);
                m14993c(':');
            }
            m14994d(str2);
            str3 = ">\n";
        }
        m14994d(str3);
        this.f13261h = false;
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void entityRef(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void flush() {
        int i = this.f13256c;
        if (i > 0) {
            if (this.f13258e != null) {
                CharBuffer wrap = CharBuffer.wrap(this.f13255b, 0, i);
                CharsetEncoder charsetEncoder = this.f13259f;
                ByteBuffer byteBuffer = this.f13260g;
                while (true) {
                    CoderResult encode = charsetEncoder.encode(wrap, byteBuffer, true);
                    if (encode.isError()) {
                        throw new IOException(encode.toString());
                    }
                    boolean isOverflow = encode.isOverflow();
                    m14997g();
                    if (!isOverflow) {
                        this.f13258e.flush();
                        break;
                    } else {
                        charsetEncoder = this.f13259f;
                        byteBuffer = this.f13260g;
                    }
                }
            } else {
                this.f13257d.write(this.f13255b, 0, i);
                this.f13257d.flush();
            }
            this.f13256c = 0;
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
                this.f13259f = Charset.forName(str).newEncoder();
                this.f13258e = outputStream;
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
        this.f13257d = writer;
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
        m14994d(sb.toString());
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer startTag(String str, String str2) {
        if (this.f13261h) {
            m14994d(">\n");
        }
        m14993c('<');
        if (str != null) {
            m14994d(str);
            m14993c(':');
        }
        m14994d(str2);
        this.f13261h = true;
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer text(String str) {
        if (this.f13261h) {
            m14994d(">");
            this.f13261h = false;
        }
        m14996f(str);
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer text(char[] cArr, int i, int i2) {
        if (this.f13261h) {
            m14994d(">");
            this.f13261h = false;
        }
        m14992b(cArr, i, i2);
        return this;
    }
}
