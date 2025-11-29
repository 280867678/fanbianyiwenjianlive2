package com.ta.utdid2.b.a;

import com.pgl.sys.ces.out.ISdkLite;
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

/* loaded from: classes.dex */
class a implements XmlSerializer {

    /* renamed from: a  reason: collision with root package name */
    private static String f6068a = "xmlpull.org/v1/doc/features.html#indent-output";

    /* renamed from: a  reason: collision with other field name */
    private static final String[] f24a = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, m5184("뼨䤱囙ﾐ뽺䥻").intern(), null, null, null, m5184("뼨䤡囁ﾏ뼵").intern(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, m5184("뼨䤬囘ￄ").intern(), null, m5184("뼨䤧囘ￄ").intern(), null};

    /* renamed from: a  reason: collision with other field name */
    private OutputStream f25a;

    /* renamed from: a  reason: collision with other field name */
    private Writer f26a;

    /* renamed from: a  reason: collision with other field name */
    private CharsetEncoder f28a;

    /* renamed from: e  reason: collision with root package name */
    private boolean f6069e;
    private int mPos;

    /* renamed from: a  reason: collision with other field name */
    private final char[] f29a = new char[d.g.a.a.a.DEFAULT_SOCKET_BUFFER_SIZE];

    /* renamed from: a  reason: collision with other field name */
    private ByteBuffer f27a = ByteBuffer.allocate(d.g.a.a.a.DEFAULT_SOCKET_BUFFER_SIZE);

    private void a(String str, int i2, int i3) throws IOException {
        if (i3 > 8192) {
            int i4 = i3 + i2;
            while (i2 < i4) {
                int i5 = i2 + d.g.a.a.a.DEFAULT_SOCKET_BUFFER_SIZE;
                a(str, i2, i5 < i4 ? d.g.a.a.a.DEFAULT_SOCKET_BUFFER_SIZE : i4 - i2);
                i2 = i5;
            }
            return;
        }
        int i6 = this.mPos;
        if (i6 + i3 > 8192) {
            flush();
            i6 = this.mPos;
        }
        str.getChars(i2, i2 + i3, this.f29a, i6);
        this.mPos = i6 + i3;
    }

    private void append(char c2) throws IOException {
        int i2 = this.mPos;
        if (i2 >= 8191) {
            flush();
            i2 = this.mPos;
        }
        this.f29a[i2] = c2;
        this.mPos = i2 + 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String d() {
        return m5184("뽦䤴囘ﾏ뼴䥯嚃").intern() + f6068a;
    }

    /* renamed from: ًًًٌٌٍٍََََُِّّّْٜٜٕٜٟٚٞٔٞٔٙٔٞٗ٘٘ٙ٘ٛٗٗٚٔ  reason: not valid java name and contains not printable characters */
    private static String m5184(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 48910));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 18752));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 22188));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًًٌٍٍٍٍَِِِِّّّّٟٕٖٜٜٕٜٙٝٛ٘ٓٔٛ٘ٙٝٙٝ٘  reason: not valid java name and contains not printable characters */
    private static int m5185(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 40068145;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer attribute(String str, String str2, String str3) throws IOException, IllegalArgumentException, IllegalStateException {
        append(' ');
        if (str != null) {
            append(str);
            append(':');
        }
        append(str2);
        append(m5184("뼳䥢").intern());
        a(str3);
        append('\"');
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void cdsect(String str) throws IOException, IllegalArgumentException, IllegalStateException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void comment(String str) throws IOException, IllegalArgumentException, IllegalStateException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void docdecl(String str) throws IOException, IllegalArgumentException, IllegalStateException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void endDocument() throws IOException, IllegalArgumentException, IllegalStateException {
        flush();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer endTag(String str, String str2) throws IOException, IllegalArgumentException, IllegalStateException {
        if (this.f6069e) {
            append(m5184("뼮䥯嚒\ufff5").intern());
        } else {
            append(m5184("뼲䥯").intern());
            if (str != null) {
                append(str);
                append(':');
            }
            append(str2);
            append(m5184("뼰䥊").intern());
        }
        this.f6069e = false;
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void entityRef(String str) throws IOException, IllegalArgumentException, IllegalStateException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void flush() throws IOException {
        int i2 = this.mPos;
        if (i2 > 0) {
            if (this.f25a != null) {
                CharBuffer wrap = CharBuffer.wrap(this.f29a, 0, i2);
                CoderResult encode = this.f28a.encode(wrap, this.f27a, true);
                while (!encode.isError()) {
                    if (encode.isOverflow()) {
                        a();
                        encode = this.f28a.encode(wrap, this.f27a, true);
                    } else {
                        a();
                        this.f25a.flush();
                    }
                }
                throw new IOException(encode.toString());
            }
            this.f26a.write(this.f29a, 0, i2);
            this.f26a.flush();
            this.mPos = 0;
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
    public String getPrefix(String str, boolean z) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public Object getProperty(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void ignorableWhitespace(String str) throws IOException, IllegalArgumentException, IllegalStateException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void processingInstruction(String str) throws IOException, IllegalArgumentException, IllegalStateException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setFeature(String str, boolean z) throws IllegalArgumentException, IllegalStateException {
        if (!str.equals(d())) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setOutput(OutputStream outputStream, String str) throws IOException, IllegalArgumentException, IllegalStateException {
        if (outputStream != null) {
            try {
                this.f28a = Charset.forName(str).newEncoder();
                this.f25a = outputStream;
            } catch (IllegalCharsetNameException e2) {
                throw ((UnsupportedEncodingException) new UnsupportedEncodingException(str).initCause(e2));
            } catch (UnsupportedCharsetException e3) {
                throw ((UnsupportedEncodingException) new UnsupportedEncodingException(str).initCause(e3));
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setPrefix(String str, String str2) throws IOException, IllegalArgumentException, IllegalStateException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setProperty(String str, Object obj) throws IllegalArgumentException, IllegalStateException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void startDocument(String str, Boolean bool) throws IOException, IllegalArgumentException, IllegalStateException {
        StringBuilder sb = new StringBuilder();
        sb.append(m5184("뼲䥿囔ﾒ뽢䥠囚ﾚ뽼䤳囅ﾐ뽠䥽嚋ￎ뼠䥰嚋\uffdf뽫䤮囏ﾐ뽪䤩囂ﾘ뼳䥧囙ﾋ뽨䥭嚔\uffd8뼮䤳囘ﾞ뽠䤤囍ﾓ뽡䤮囉ￂ뼩").intern());
        sb.append(bool.booleanValue() ? m5184("뽷䤥囟").intern() : m5184("뽠䤯").intern());
        sb.append(m5184("뼩䥠嚓\uffc1뼄").intern());
        append(sb.toString());
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer startTag(String str, String str2) throws IOException, IllegalArgumentException, IllegalStateException {
        if (this.f6069e) {
            append(m5184("뼰䥊").intern());
        }
        append('<');
        if (str != null) {
            append(str);
            append(':');
        }
        append(str2);
        this.f6069e = true;
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer text(char[] cArr, int i2, int i3) throws IOException, IllegalArgumentException, IllegalStateException {
        if (this.f6069e) {
            append(m5184("뼰").intern());
            this.f6069e = false;
        }
        a(cArr, i2, i3);
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer text(String str) throws IOException, IllegalArgumentException, IllegalStateException {
        if (this.f6069e) {
            append(m5184("뼰").intern());
            this.f6069e = false;
        }
        a(str);
        return this;
    }

    private void append(char[] cArr, int i2, int i3) throws IOException {
        if (i3 > 8192) {
            int i4 = i3 + i2;
            while (i2 < i4) {
                int i5 = i2 + d.g.a.a.a.DEFAULT_SOCKET_BUFFER_SIZE;
                append(cArr, i2, i5 < i4 ? d.g.a.a.a.DEFAULT_SOCKET_BUFFER_SIZE : i4 - i2);
                i2 = i5;
            }
            return;
        }
        int i6 = this.mPos;
        if (i6 + i3 > 8192) {
            flush();
            i6 = this.mPos;
        }
        System.arraycopy(cArr, i2, this.f29a, i6, i3);
        this.mPos = i6 + i3;
    }

    private void a(String str) throws IOException {
        String str2;
        int length = str.length();
        String[] strArr = f24a;
        char length2 = (char) strArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            char charAt = str.charAt(i2);
            if (charAt < length2 && (str2 = strArr[charAt]) != null) {
                if (i3 < i2) {
                    a(str, i3, i2 - i3);
                }
                i3 = i2 + 1;
                append(str2);
            }
            i2++;
        }
        if (i3 < i2) {
            a(str, i3, i2 - i3);
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setOutput(Writer writer) throws IOException, IllegalArgumentException, IllegalStateException {
        this.f26a = writer;
    }

    private void append(String str) throws IOException {
        a(str, 0, str.length());
    }

    private void a(char[] cArr, int i2, int i3) throws IOException {
        String str;
        String[] strArr = f24a;
        char length = (char) strArr.length;
        int i4 = i3 + i2;
        int i5 = i2;
        while (i2 < i4) {
            char c2 = cArr[i2];
            if (c2 < length && (str = strArr[c2]) != null) {
                if (i5 < i2) {
                    append(cArr, i5, i2 - i5);
                }
                i5 = i2 + 1;
                append(str);
            }
            i2++;
        }
        if (i5 < i2) {
            append(cArr, i5, i2 - i5);
        }
    }

    private void a() throws IOException {
        int position = this.f27a.position();
        if (position > 0) {
            this.f27a.flip();
            this.f25a.write(this.f27a.array(), 0, position);
            this.f27a.clear();
        }
    }
}
