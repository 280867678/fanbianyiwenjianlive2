package com.google.common.p339io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.math.RoundingMode;
import java.util.Arrays;

/* renamed from: com.google.common.io.BaseEncoding */
/* loaded from: classes2.dex */
public abstract class BaseEncoding {

    /* renamed from: a */
    public static final BaseEncoding f25940a = new Base64Encoding("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');

    /* renamed from: b */
    public static final BaseEncoding f25941b = new Base64Encoding("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');

    /* renamed from: c */
    public static final BaseEncoding f25942c = new StandardBaseEncoding("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');

    /* renamed from: d */
    public static final BaseEncoding f25943d = new StandardBaseEncoding("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');

    /* renamed from: e */
    public static final BaseEncoding f25944e = new Base16Encoding("base16()", "0123456789ABCDEF");

    /* renamed from: com.google.common.io.BaseEncoding$1 */
    /* loaded from: classes2.dex */
    public class C38111 extends ByteSink {
    }

    /* renamed from: com.google.common.io.BaseEncoding$2 */
    /* loaded from: classes2.dex */
    public class C38122 extends ByteSource {

        /* renamed from: a */
        public final /* synthetic */ CharSource f25945a;
        public final /* synthetic */ BaseEncoding this$0;

        @Override // com.google.common.p339io.ByteSource
        /* renamed from: a */
        public InputStream mo17246a() throws IOException {
            return this.this$0.mo17289a(this.f25945a.mo17274a());
        }
    }

    /* renamed from: com.google.common.io.BaseEncoding$5 */
    /* loaded from: classes2.dex */
    public final class C38155 extends Writer {

        /* renamed from: a */
        public final /* synthetic */ Appendable f25952a;

        /* renamed from: b */
        public final /* synthetic */ Writer f25953b;

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f25953b.close();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            this.f25953b.flush();
        }

        @Override // java.io.Writer
        public void write(int i) throws IOException {
            this.f25952a.append((char) i);
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) throws IOException {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.common.io.BaseEncoding$Alphabet */
    /* loaded from: classes2.dex */
    public static final class Alphabet {

        /* renamed from: a */
        public final String f25954a;

        /* renamed from: b */
        public final char[] f25955b;

        /* renamed from: c */
        public final int f25956c;

        /* renamed from: d */
        public final int f25957d;

        /* renamed from: e */
        public final int f25958e;

        /* renamed from: f */
        public final int f25959f;

        /* renamed from: g */
        public final byte[] f25960g;

        /* renamed from: h */
        public final boolean[] f25961h;

        public Alphabet(String str, char[] cArr) {
            Preconditions.m19035a(str);
            this.f25954a = str;
            Preconditions.m19035a(cArr);
            this.f25955b = cArr;
            try {
                this.f25957d = IntMath.m17240a(cArr.length, RoundingMode.UNNECESSARY);
                int min = Math.min(8, Integer.lowestOneBit(this.f25957d));
                try {
                    this.f25958e = 8 / min;
                    this.f25959f = this.f25957d / min;
                    this.f25956c = cArr.length - 1;
                    byte[] bArr = new byte[128];
                    Arrays.fill(bArr, (byte) -1);
                    for (int i = 0; i < cArr.length; i++) {
                        char c = cArr[i];
                        Preconditions.m19030a(c < bArr.length, "Non-ASCII character: %s", c);
                        Preconditions.m19030a(bArr[c] == -1, "Duplicate character: %s", c);
                        bArr[c] = (byte) i;
                    }
                    this.f25960g = bArr;
                    boolean[] zArr = new boolean[this.f25958e];
                    for (int i2 = 0; i2 < this.f25959f; i2++) {
                        zArr[IntMath.m17241a(i2 * 8, this.f25957d, RoundingMode.CEILING)] = true;
                    }
                    this.f25961h = zArr;
                } catch (ArithmeticException e) {
                    throw new IllegalArgumentException("Illegal alphabet " + new String(cArr), e);
                }
            } catch (ArithmeticException e2) {
                throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e2);
            }
        }

        /* renamed from: b */
        public boolean m17291b(int i) {
            return this.f25961h[i % this.f25958e];
        }

        public boolean equals(Object obj) {
            if (obj instanceof Alphabet) {
                return Arrays.equals(this.f25955b, ((Alphabet) obj).f25955b);
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(this.f25955b);
        }

        public String toString() {
            return this.f25954a;
        }

        /* renamed from: a */
        public char m17294a(int i) {
            return this.f25955b[i];
        }

        /* renamed from: b */
        public boolean m17292b(char c) {
            byte[] bArr = this.f25960g;
            return c < bArr.length && bArr[c] != -1;
        }

        /* renamed from: a */
        public int m17295a(char c) throws DecodingException {
            if (c <= 127) {
                byte b = this.f25960g[c];
                if (b != -1) {
                    return b;
                }
                if (c <= ' ' || c == 127) {
                    throw new DecodingException("Unrecognized character: 0x" + Integer.toHexString(c));
                }
                throw new DecodingException("Unrecognized character: " + c);
            }
            throw new DecodingException("Unrecognized character: 0x" + Integer.toHexString(c));
        }
    }

    /* renamed from: com.google.common.io.BaseEncoding$Base16Encoding */
    /* loaded from: classes2.dex */
    static final class Base16Encoding extends StandardBaseEncoding {

        /* renamed from: h */
        public final char[] f25962h;

        public Base16Encoding(String str, String str2) {
            this(new Alphabet(str, str2.toCharArray()));
        }

        @Override // com.google.common.p339io.BaseEncoding.StandardBaseEncoding, com.google.common.p339io.BaseEncoding
        /* renamed from: a */
        public void mo17288a(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
            Preconditions.m19035a(appendable);
            Preconditions.m19021b(i, i + i2, bArr.length);
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = bArr[i + i3] & 255;
                appendable.append(this.f25962h[i4]);
                appendable.append(this.f25962h[i4 | 256]);
            }
        }

        public Base16Encoding(Alphabet alphabet) {
            super(alphabet, null);
            this.f25962h = new char[512];
            Preconditions.m19032a(alphabet.f25955b.length == 16);
            for (int i = 0; i < 256; i++) {
                this.f25962h[i] = alphabet.m17294a(i >>> 4);
                this.f25962h[i | 256] = alphabet.m17294a(i & 15);
            }
        }
    }

    /* renamed from: com.google.common.io.BaseEncoding$Base64Encoding */
    /* loaded from: classes2.dex */
    static final class Base64Encoding extends StandardBaseEncoding {
        public Base64Encoding(String str, String str2, Character ch) {
            this(new Alphabet(str, str2.toCharArray()), ch);
        }

        @Override // com.google.common.p339io.BaseEncoding.StandardBaseEncoding, com.google.common.p339io.BaseEncoding
        /* renamed from: a */
        public void mo17288a(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
            Preconditions.m19035a(appendable);
            int i3 = i + i2;
            Preconditions.m19021b(i, i3, bArr.length);
            while (i2 >= 3) {
                int i4 = i + 1;
                int i5 = i4 + 1;
                int i6 = ((bArr[i] & 255) << 16) | ((bArr[i4] & 255) << 8);
                i = i5 + 1;
                int i7 = i6 | (bArr[i5] & 255);
                appendable.append(this.f25966f.m17294a(i7 >>> 18));
                appendable.append(this.f25966f.m17294a((i7 >>> 12) & 63));
                appendable.append(this.f25966f.m17294a((i7 >>> 6) & 63));
                appendable.append(this.f25966f.m17294a(i7 & 63));
                i2 -= 3;
            }
            if (i < i3) {
                m17287b(appendable, bArr, i, i3 - i);
            }
        }

        public Base64Encoding(Alphabet alphabet, Character ch) {
            super(alphabet, ch);
            Preconditions.m19032a(alphabet.f25955b.length == 64);
        }
    }

    /* renamed from: com.google.common.io.BaseEncoding$DecodingException */
    /* loaded from: classes2.dex */
    public static final class DecodingException extends IOException {
        public DecodingException(String str) {
            super(str);
        }
    }

    /* renamed from: com.google.common.io.BaseEncoding$StandardBaseEncoding */
    /* loaded from: classes2.dex */
    static class StandardBaseEncoding extends BaseEncoding {

        /* renamed from: f */
        public final Alphabet f25966f;

        /* renamed from: g */
        public final Character f25967g;

        /* renamed from: com.google.common.io.BaseEncoding$StandardBaseEncoding$1 */
        /* loaded from: classes2.dex */
        public class C38161 extends OutputStream {

            /* renamed from: a */
            public int f25968a;

            /* renamed from: b */
            public int f25969b;

            /* renamed from: c */
            public int f25970c;

            /* renamed from: d */
            public final /* synthetic */ Writer f25971d;
            public final /* synthetic */ StandardBaseEncoding this$0;

            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                int i = this.f25969b;
                if (i > 0) {
                    int i2 = this.f25968a;
                    Alphabet alphabet = this.this$0.f25966f;
                    this.f25971d.write(alphabet.m17294a((i2 << (alphabet.f25957d - i)) & alphabet.f25956c));
                    this.f25970c++;
                    if (this.this$0.f25967g != null) {
                        while (true) {
                            int i3 = this.f25970c;
                            StandardBaseEncoding standardBaseEncoding = this.this$0;
                            if (i3 % standardBaseEncoding.f25966f.f25958e == 0) {
                                break;
                            }
                            this.f25971d.write(standardBaseEncoding.f25967g.charValue());
                            this.f25970c++;
                        }
                    }
                }
                this.f25971d.close();
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() throws IOException {
                this.f25971d.flush();
            }

            @Override // java.io.OutputStream
            public void write(int i) throws IOException {
                this.f25968a <<= 8;
                this.f25968a = (i & 255) | this.f25968a;
                this.f25969b += 8;
                while (true) {
                    int i2 = this.f25969b;
                    Alphabet alphabet = this.this$0.f25966f;
                    int i3 = alphabet.f25957d;
                    if (i2 >= i3) {
                        this.f25971d.write(alphabet.m17294a((this.f25968a >> (i2 - i3)) & alphabet.f25956c));
                        this.f25970c++;
                        this.f25969b -= this.this$0.f25966f.f25957d;
                    } else {
                        return;
                    }
                }
            }
        }

        public StandardBaseEncoding(String str, String str2, Character ch) {
            this(new Alphabet(str, str2.toCharArray()), ch);
        }

        @Override // com.google.common.p339io.BaseEncoding
        /* renamed from: a */
        public int mo17290a(int i) {
            Alphabet alphabet = this.f25966f;
            return alphabet.f25958e * IntMath.m17241a(i, alphabet.f25959f, RoundingMode.CEILING);
        }

        /* renamed from: b */
        public void m17287b(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
            Preconditions.m19035a(appendable);
            Preconditions.m19021b(i, i + i2, bArr.length);
            int i3 = 0;
            Preconditions.m19032a(i2 <= this.f25966f.f25959f);
            long j = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                j = (j | (bArr[i + i4] & 255)) << 8;
            }
            int i5 = ((i2 + 1) * 8) - this.f25966f.f25957d;
            while (i3 < i2 * 8) {
                Alphabet alphabet = this.f25966f;
                appendable.append(alphabet.m17294a(((int) (j >>> (i5 - i3))) & alphabet.f25956c));
                i3 += this.f25966f.f25957d;
            }
            if (this.f25967g != null) {
                while (i3 < this.f25966f.f25959f * 8) {
                    appendable.append(this.f25967g.charValue());
                    i3 += this.f25966f.f25957d;
                }
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof StandardBaseEncoding)) {
                return false;
            }
            StandardBaseEncoding standardBaseEncoding = (StandardBaseEncoding) obj;
            return this.f25966f.equals(standardBaseEncoding.f25966f) && Objects.m19052a(this.f25967g, standardBaseEncoding.f25967g);
        }

        public int hashCode() {
            return this.f25966f.hashCode() ^ Objects.m19051a(this.f25967g);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("BaseEncoding.");
            sb.append(this.f25966f.toString());
            if (8 % this.f25966f.f25957d != 0) {
                if (this.f25967g == null) {
                    sb.append(".omitPadding()");
                } else {
                    sb.append(".withPadChar('");
                    sb.append(this.f25967g);
                    sb.append("')");
                }
            }
            return sb.toString();
        }

        public StandardBaseEncoding(Alphabet alphabet, Character ch) {
            Preconditions.m19035a(alphabet);
            this.f25966f = alphabet;
            Preconditions.m19026a(ch == null || !alphabet.m17292b(ch.charValue()), "Padding character %s was already in alphabet", ch);
            this.f25967g = ch;
        }

        @Override // com.google.common.p339io.BaseEncoding
        /* renamed from: a */
        public void mo17288a(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
            Preconditions.m19035a(appendable);
            Preconditions.m19021b(i, i + i2, bArr.length);
            int i3 = 0;
            while (i3 < i2) {
                m17287b(appendable, bArr, i + i3, Math.min(this.f25966f.f25959f, i2 - i3));
                i3 += this.f25966f.f25959f;
            }
        }

        @Override // com.google.common.p339io.BaseEncoding
        @GwtIncompatible
        /* renamed from: a */
        public InputStream mo17289a(final Reader reader) {
            Preconditions.m19035a(reader);
            return new InputStream() { // from class: com.google.common.io.BaseEncoding.StandardBaseEncoding.2

                /* renamed from: a */
                public int f25972a = 0;

                /* renamed from: b */
                public int f25973b = 0;

                /* renamed from: c */
                public int f25974c = 0;

                /* renamed from: d */
                public boolean f25975d = false;

                @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    reader.close();
                }

                /* JADX WARN: Code restructure failed: missing block: B:22:0x0074, code lost:
                    throw new com.google.common.p339io.BaseEncoding.DecodingException("Padding cannot start at index " + r4.f25974c);
                 */
                @Override // java.io.InputStream
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public int read() throws java.io.IOException {
                    /*
                        r4 = this;
                    L0:
                        java.io.Reader r0 = r2
                        int r0 = r0.read()
                        r1 = -1
                        if (r0 != r1) goto L34
                        boolean r0 = r4.f25975d
                        if (r0 != 0) goto L33
                        com.google.common.io.BaseEncoding$StandardBaseEncoding r0 = com.google.common.p339io.BaseEncoding.StandardBaseEncoding.this
                        com.google.common.io.BaseEncoding$Alphabet r0 = r0.f25966f
                        int r2 = r4.f25974c
                        boolean r0 = r0.m17291b(r2)
                        if (r0 == 0) goto L1a
                        goto L33
                    L1a:
                        com.google.common.io.BaseEncoding$DecodingException r0 = new com.google.common.io.BaseEncoding$DecodingException
                        java.lang.StringBuilder r1 = new java.lang.StringBuilder
                        r1.<init>()
                        java.lang.String r2 = "Invalid input length "
                        r1.append(r2)
                        int r2 = r4.f25974c
                        r1.append(r2)
                        java.lang.String r1 = r1.toString()
                        r0.<init>(r1)
                        throw r0
                    L33:
                        return r1
                    L34:
                        int r1 = r4.f25974c
                        r2 = 1
                        int r1 = r1 + r2
                        r4.f25974c = r1
                        char r0 = (char) r0
                        com.google.common.io.BaseEncoding$StandardBaseEncoding r1 = com.google.common.p339io.BaseEncoding.StandardBaseEncoding.this
                        java.lang.Character r1 = r1.f25967g
                        if (r1 == 0) goto L78
                        char r1 = r1.charValue()
                        if (r1 != r0) goto L78
                        boolean r0 = r4.f25975d
                        if (r0 != 0) goto L75
                        int r0 = r4.f25974c
                        if (r0 == r2) goto L5c
                        com.google.common.io.BaseEncoding$StandardBaseEncoding r1 = com.google.common.p339io.BaseEncoding.StandardBaseEncoding.this
                        com.google.common.io.BaseEncoding$Alphabet r1 = r1.f25966f
                        int r0 = r0 + (-1)
                        boolean r0 = r1.m17291b(r0)
                        if (r0 == 0) goto L5c
                        goto L75
                    L5c:
                        com.google.common.io.BaseEncoding$DecodingException r0 = new com.google.common.io.BaseEncoding$DecodingException
                        java.lang.StringBuilder r1 = new java.lang.StringBuilder
                        r1.<init>()
                        java.lang.String r2 = "Padding cannot start at index "
                        r1.append(r2)
                        int r2 = r4.f25974c
                        r1.append(r2)
                        java.lang.String r1 = r1.toString()
                        r0.<init>(r1)
                        throw r0
                    L75:
                        r4.f25975d = r2
                        goto L0
                    L78:
                        boolean r1 = r4.f25975d
                        if (r1 != 0) goto Lac
                        int r1 = r4.f25972a
                        com.google.common.io.BaseEncoding$StandardBaseEncoding r2 = com.google.common.p339io.BaseEncoding.StandardBaseEncoding.this
                        com.google.common.io.BaseEncoding$Alphabet r2 = r2.f25966f
                        int r3 = r2.f25957d
                        int r1 = r1 << r3
                        r4.f25972a = r1
                        int r1 = r4.f25972a
                        int r0 = r2.m17295a(r0)
                        r0 = r0 | r1
                        r4.f25972a = r0
                        int r0 = r4.f25973b
                        com.google.common.io.BaseEncoding$StandardBaseEncoding r1 = com.google.common.p339io.BaseEncoding.StandardBaseEncoding.this
                        com.google.common.io.BaseEncoding$Alphabet r1 = r1.f25966f
                        int r1 = r1.f25957d
                        int r0 = r0 + r1
                        r4.f25973b = r0
                        int r0 = r4.f25973b
                        r1 = 8
                        if (r0 < r1) goto L0
                        int r0 = r0 - r1
                        r4.f25973b = r0
                        int r0 = r4.f25972a
                        int r1 = r4.f25973b
                        int r0 = r0 >> r1
                        r0 = r0 & 255(0xff, float:3.57E-43)
                        return r0
                    Lac:
                        com.google.common.io.BaseEncoding$DecodingException r1 = new com.google.common.io.BaseEncoding$DecodingException
                        java.lang.StringBuilder r2 = new java.lang.StringBuilder
                        r2.<init>()
                        java.lang.String r3 = "Expected padding character but found '"
                        r2.append(r3)
                        r2.append(r0)
                        java.lang.String r0 = "' at index "
                        r2.append(r0)
                        int r0 = r4.f25974c
                        r2.append(r0)
                        java.lang.String r0 = r2.toString()
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.google.common.p339io.BaseEncoding.StandardBaseEncoding.C38172.read():int");
                }
            };
        }
    }

    /* renamed from: a */
    public abstract int mo17290a(int i);

    @GwtIncompatible
    /* renamed from: a */
    public abstract InputStream mo17289a(Reader reader);

    /* renamed from: a */
    public final String m17296a(byte[] bArr, int i, int i2) {
        Preconditions.m19021b(i, i + i2, bArr.length);
        StringBuilder sb = new StringBuilder(mo17290a(i2));
        try {
            mo17288a(sb, bArr, i, i2);
            return sb.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: a */
    public abstract void mo17288a(Appendable appendable, byte[] bArr, int i, int i2) throws IOException;

    /* renamed from: com.google.common.io.BaseEncoding$SeparatedBaseEncoding */
    /* loaded from: classes2.dex */
    static final class SeparatedBaseEncoding extends BaseEncoding {

        /* renamed from: f */
        public final BaseEncoding f25963f;

        /* renamed from: g */
        public final String f25964g;

        /* renamed from: h */
        public final int f25965h;

        @Override // com.google.common.p339io.BaseEncoding
        /* renamed from: a */
        public int mo17290a(int i) {
            int a = this.f25963f.mo17290a(i);
            return a + (this.f25964g.length() * IntMath.m17241a(Math.max(0, a - 1), this.f25965h, RoundingMode.FLOOR));
        }

        public String toString() {
            return this.f25963f + ".withSeparator(\"" + this.f25964g + "\", " + this.f25965h + ")";
        }

        @Override // com.google.common.p339io.BaseEncoding
        /* renamed from: a */
        public void mo17288a(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
            this.f25963f.mo17288a(BaseEncoding.m17297a(appendable, this.f25964g, this.f25965h), bArr, i, i2);
        }

        @Override // com.google.common.p339io.BaseEncoding
        @GwtIncompatible
        /* renamed from: a */
        public InputStream mo17289a(Reader reader) {
            return this.f25963f.mo17289a(BaseEncoding.m17298a(reader, this.f25964g));
        }
    }

    /* renamed from: a */
    public static BaseEncoding m17299a() {
        return f25944e;
    }

    @GwtIncompatible
    /* renamed from: a */
    public static Reader m17298a(final Reader reader, final String str) {
        Preconditions.m19035a(reader);
        Preconditions.m19035a(str);
        return new Reader() { // from class: com.google.common.io.BaseEncoding.3
            @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                reader.close();
            }

            @Override // java.io.Reader
            public int read() throws IOException {
                int read;
                do {
                    read = reader.read();
                    if (read == -1) {
                        break;
                    }
                } while (str.indexOf((char) read) >= 0);
                return read;
            }

            @Override // java.io.Reader
            public int read(char[] cArr, int i, int i2) throws IOException {
                throw new UnsupportedOperationException();
            }
        };
    }

    /* renamed from: a */
    public static Appendable m17297a(final Appendable appendable, final String str, final int i) {
        Preconditions.m19035a(appendable);
        Preconditions.m19035a(str);
        Preconditions.m19032a(i > 0);
        return new Appendable() { // from class: com.google.common.io.BaseEncoding.4

            /* renamed from: a */
            public int f25948a;

            {
                this.f25948a = i;
            }

            @Override // java.lang.Appendable
            public Appendable append(char c) throws IOException {
                if (this.f25948a == 0) {
                    appendable.append(str);
                    this.f25948a = i;
                }
                appendable.append(c);
                this.f25948a--;
                return this;
            }

            @Override // java.lang.Appendable
            public Appendable append(CharSequence charSequence, int i2, int i3) throws IOException {
                throw new UnsupportedOperationException();
            }

            @Override // java.lang.Appendable
            public Appendable append(CharSequence charSequence) throws IOException {
                throw new UnsupportedOperationException();
            }
        };
    }
}
