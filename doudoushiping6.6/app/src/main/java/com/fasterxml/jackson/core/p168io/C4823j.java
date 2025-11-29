package com.fasterxml.jackson.core.p168io;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;

/* renamed from: com.fasterxml.jackson.core.io.j */
/* loaded from: classes3.dex */
public final class C4823j extends Writer {

    /* renamed from: a */
    static final int f14422a = 55296;

    /* renamed from: b */
    static final int f14423b = 56319;

    /* renamed from: c */
    static final int f14424c = 56320;

    /* renamed from: d */
    static final int f14425d = 57343;

    /* renamed from: e */
    private final C4816c f14426e;

    /* renamed from: f */
    private OutputStream f14427f;

    /* renamed from: g */
    private byte[] f14428g;

    /* renamed from: h */
    private final int f14429h;

    /* renamed from: i */
    private int f14430i = 0;

    /* renamed from: j */
    private int f14431j;

    public C4823j(C4816c cVar, OutputStream outputStream) {
        this.f14426e = cVar;
        this.f14427f = outputStream;
        this.f14428g = cVar.m54098f();
        this.f14429h = this.f14428g.length - 4;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c) throws IOException {
        write(c);
        return this;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        OutputStream outputStream = this.f14427f;
        if (outputStream != null) {
            int i = this.f14430i;
            if (i > 0) {
                outputStream.write(this.f14428g, 0, i);
                this.f14430i = 0;
            }
            OutputStream outputStream2 = this.f14427f;
            this.f14427f = null;
            byte[] bArr = this.f14428g;
            if (bArr != null) {
                this.f14428g = null;
                this.f14426e.m54108b(bArr);
            }
            outputStream2.close();
            int i2 = this.f14431j;
            this.f14431j = 0;
            if (i2 > 0) {
                m54038b(i2);
            }
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        OutputStream outputStream = this.f14427f;
        if (outputStream != null) {
            int i = this.f14430i;
            if (i > 0) {
                outputStream.write(this.f14428g, 0, i);
                this.f14430i = 0;
            }
            this.f14427f.flush();
        }
    }

    @Override // java.io.Writer
    public void write(char[] cArr) throws IOException {
        write(cArr, 0, cArr.length);
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0025, code lost:
        continue;
     */
    @Override // java.io.Writer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void write(char[] r8, int r9, int r10) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p168io.C4823j.write(char[], int, int):void");
    }

    @Override // java.io.Writer
    public void write(int i) throws IOException {
        int i2;
        if (this.f14431j > 0) {
            i = m54039a(i);
        } else if (i >= 55296 && i <= 57343) {
            if (i > 56319) {
                m54038b(i);
            }
            this.f14431j = i;
            return;
        }
        int i3 = this.f14430i;
        if (i3 >= this.f14429h) {
            this.f14427f.write(this.f14428g, 0, i3);
            this.f14430i = 0;
        }
        if (i < 128) {
            byte[] bArr = this.f14428g;
            int i4 = this.f14430i;
            this.f14430i = i4 + 1;
            bArr[i4] = (byte) i;
            return;
        }
        int i5 = this.f14430i;
        if (i < 2048) {
            byte[] bArr2 = this.f14428g;
            int i6 = i5 + 1;
            bArr2[i5] = (byte) ((i >> 6) | 192);
            i2 = i6 + 1;
            bArr2[i6] = (byte) ((i & 63) | 128);
        } else if (i <= 65535) {
            byte[] bArr3 = this.f14428g;
            int i7 = i5 + 1;
            bArr3[i5] = (byte) ((i >> 12) | 224);
            int i8 = i7 + 1;
            bArr3[i7] = (byte) (((i >> 6) & 63) | 128);
            i2 = i8 + 1;
            bArr3[i8] = (byte) ((i & 63) | 128);
        } else {
            if (i > 1114111) {
                m54038b(i);
            }
            byte[] bArr4 = this.f14428g;
            int i9 = i5 + 1;
            bArr4[i5] = (byte) ((i >> 18) | 240);
            int i10 = i9 + 1;
            bArr4[i9] = (byte) (((i >> 12) & 63) | 128);
            int i11 = i10 + 1;
            bArr4[i10] = (byte) (((i >> 6) & 63) | 128);
            i2 = i11 + 1;
            bArr4[i11] = (byte) ((i & 63) | 128);
        }
        this.f14430i = i2;
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        write(str, 0, str.length());
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0029, code lost:
        continue;
     */
    @Override // java.io.Writer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void write(java.lang.String r8, int r9, int r10) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p168io.C4823j.write(java.lang.String, int, int):void");
    }

    /* renamed from: a */
    protected int m54039a(int i) throws IOException {
        int i2 = this.f14431j;
        this.f14431j = 0;
        if (i >= 56320 && i <= 57343) {
            return ((i2 - 55296) << 10) + 65536 + (i - 56320);
        }
        throw new IOException("Broken surrogate pair: first char 0x" + Integer.toHexString(i2) + ", second 0x" + Integer.toHexString(i) + "; illegal combination");
    }

    /* renamed from: b */
    protected static void m54038b(int i) throws IOException {
        throw new IOException(m54037c(i));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public static String m54037c(int i) {
        if (i > 1114111) {
            return "Illegal character point (0x" + Integer.toHexString(i) + ") to output; max is 0x10FFFF as per RFC 4627";
        } else if (i < 55296) {
            return "Illegal character point (0x" + Integer.toHexString(i) + ") to output";
        } else if (i <= 56319) {
            return "Unmatched first part of surrogate pair (0x" + Integer.toHexString(i) + ")";
        } else {
            return "Unmatched second part of surrogate pair (0x" + Integer.toHexString(i) + ")";
        }
    }
}
