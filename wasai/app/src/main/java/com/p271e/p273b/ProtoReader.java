package com.p271e.p273b;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import p462d.BufferedSource;
import p462d.ByteString;

/* renamed from: com.e.b.g */
/* loaded from: classes.dex */
public final class ProtoReader {

    /* renamed from: a */
    private final BufferedSource f14857a;

    /* renamed from: d */
    private int f14860d;

    /* renamed from: h */
    private FieldEncoding f14864h;

    /* renamed from: b */
    private long f14858b = 0;

    /* renamed from: c */
    private long f14859c = Long.MAX_VALUE;

    /* renamed from: e */
    private int f14861e = 2;

    /* renamed from: f */
    private int f14862f = -1;

    /* renamed from: g */
    private long f14863g = -1;

    public ProtoReader(BufferedSource eVar) {
        this.f14857a = eVar;
    }

    /* renamed from: a */
    public long m9959a() throws IOException {
        if (this.f14861e == 2) {
            int i = this.f14860d + 1;
            this.f14860d = i;
            if (i <= 65) {
                long j = this.f14863g;
                this.f14863g = -1L;
                this.f14861e = 6;
                return j;
            }
            throw new IOException("Wire recursion limit exceeded");
        }
        throw new IllegalStateException("Unexpected call to beginMessage()");
    }

    /* renamed from: a */
    public void m9957a(long j) throws IOException {
        if (this.f14861e == 6) {
            int i = this.f14860d - 1;
            this.f14860d = i;
            if (i < 0 || this.f14863g != -1) {
                throw new IllegalStateException("No corresponding call to beginMessage()");
            } else if (this.f14858b == this.f14859c || this.f14860d == 0) {
                this.f14859c = j;
            } else {
                throw new IOException("Expected to end at " + this.f14859c + " but was " + this.f14858b);
            }
        } else {
            throw new IllegalStateException("Unexpected call to endMessage()");
        }
    }

    /* renamed from: b */
    public int m9956b() throws IOException {
        int i = this.f14861e;
        if (i == 7) {
            this.f14861e = 2;
            return this.f14862f;
        } else if (i == 6) {
            while (this.f14858b < this.f14859c && !this.f14857a.mo221d()) {
                int j = m9947j();
                if (j != 0) {
                    this.f14862f = j >> 3;
                    int i2 = j & 7;
                    switch (i2) {
                        case 0:
                            this.f14864h = FieldEncoding.VARINT;
                            this.f14861e = 0;
                            return this.f14862f;
                        case 1:
                            this.f14864h = FieldEncoding.FIXED64;
                            this.f14861e = 1;
                            return this.f14862f;
                        case 2:
                            this.f14864h = FieldEncoding.LENGTH_DELIMITED;
                            this.f14861e = 2;
                            int j2 = m9947j();
                            if (j2 < 0) {
                                throw new ProtocolException("Negative length: " + j2);
                            } else if (this.f14863g == -1) {
                                this.f14863g = this.f14859c;
                                this.f14859c = this.f14858b + j2;
                                if (this.f14859c <= this.f14863g) {
                                    return this.f14862f;
                                }
                                throw new EOFException();
                            } else {
                                throw new IllegalStateException();
                            }
                        case 3:
                            m9958a(this.f14862f);
                        case 4:
                            throw new ProtocolException("Unexpected end group");
                        case 5:
                            this.f14864h = FieldEncoding.FIXED32;
                            this.f14861e = 5;
                            return this.f14862f;
                        default:
                            throw new ProtocolException("Unexpected field encoding: " + i2);
                    }
                } else {
                    throw new ProtocolException("Unexpected tag 0");
                }
            }
            return -1;
        } else {
            throw new IllegalStateException("Unexpected call to nextTag()");
        }
    }

    /* renamed from: c */
    public FieldEncoding m9954c() {
        return this.f14864h;
    }

    /* renamed from: a */
    private void m9958a(int i) throws IOException {
        while (this.f14858b < this.f14859c && !this.f14857a.mo221d()) {
            int j = m9947j();
            if (j != 0) {
                int i2 = j >> 3;
                int i3 = j & 7;
                switch (i3) {
                    case 0:
                        this.f14861e = 0;
                        m9950g();
                        break;
                    case 1:
                        this.f14861e = 1;
                        m9948i();
                        break;
                    case 2:
                        long j2 = m9947j();
                        this.f14858b += j2;
                        this.f14857a.mo213i(j2);
                        break;
                    case 3:
                        m9958a(i2);
                        break;
                    case 4:
                        if (i2 != i) {
                            throw new ProtocolException("Unexpected end group");
                        }
                        return;
                    case 5:
                        this.f14861e = 5;
                        m9949h();
                        break;
                    default:
                        throw new ProtocolException("Unexpected field encoding: " + i3);
                }
            } else {
                throw new ProtocolException("Unexpected tag 0");
            }
        }
        throw new EOFException();
    }

    /* renamed from: d */
    public ByteString m9953d() throws IOException {
        long k = m9946k();
        this.f14857a.mo230a(k);
        return this.f14857a.mo220d(k);
    }

    /* renamed from: e */
    public String m9952e() throws IOException {
        long k = m9946k();
        this.f14857a.mo230a(k);
        return this.f14857a.mo218e(k);
    }

    /* renamed from: f */
    public int m9951f() throws IOException {
        int i = this.f14861e;
        if (i == 0 || i == 2) {
            int j = m9947j();
            m9955b(0);
            return j;
        }
        throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.f14861e);
    }

    /* renamed from: j */
    private int m9947j() throws IOException {
        this.f14857a.mo230a(1L);
        this.f14858b++;
        byte g = this.f14857a.mo217g();
        if (g >= 0) {
            return g;
        }
        int i = g & Byte.MAX_VALUE;
        this.f14857a.mo230a(1L);
        this.f14858b++;
        byte g2 = this.f14857a.mo217g();
        if (g2 >= 0) {
            return i | (g2 << 7);
        }
        int i2 = i | ((g2 & Byte.MAX_VALUE) << 7);
        this.f14857a.mo230a(1L);
        this.f14858b++;
        byte g3 = this.f14857a.mo217g();
        if (g3 >= 0) {
            return i2 | (g3 << 14);
        }
        int i3 = i2 | ((g3 & Byte.MAX_VALUE) << 14);
        this.f14857a.mo230a(1L);
        this.f14858b++;
        byte g4 = this.f14857a.mo217g();
        if (g4 >= 0) {
            return i3 | (g4 << 21);
        }
        int i4 = i3 | ((g4 & Byte.MAX_VALUE) << 21);
        this.f14857a.mo230a(1L);
        this.f14858b++;
        byte g5 = this.f14857a.mo217g();
        int i5 = i4 | (g5 << 28);
        if (g5 >= 0) {
            return i5;
        }
        for (int i6 = 0; i6 < 5; i6++) {
            this.f14857a.mo230a(1L);
            this.f14858b++;
            if (this.f14857a.mo217g() >= 0) {
                return i5;
            }
        }
        throw new ProtocolException("Malformed VARINT");
    }

    /* renamed from: g */
    public long m9950g() throws IOException {
        byte g;
        int i = this.f14861e;
        if (i == 0 || i == 2) {
            long j = 0;
            for (int i2 = 0; i2 < 64; i2 += 7) {
                this.f14857a.mo230a(1L);
                this.f14858b++;
                j |= (g & Byte.MAX_VALUE) << i2;
                if ((this.f14857a.mo217g() & 128) == 0) {
                    m9955b(0);
                    return j;
                }
            }
            throw new ProtocolException("WireInput encountered a malformed varint");
        }
        throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.f14861e);
    }

    /* renamed from: h */
    public int m9949h() throws IOException {
        int i = this.f14861e;
        if (i == 5 || i == 2) {
            this.f14857a.mo230a(4L);
            this.f14858b += 4;
            int l = this.f14857a.mo211l();
            m9955b(5);
            return l;
        }
        throw new ProtocolException("Expected FIXED32 or LENGTH_DELIMITED but was " + this.f14861e);
    }

    /* renamed from: i */
    public long m9948i() throws IOException {
        int i = this.f14861e;
        if (i == 1 || i == 2) {
            this.f14857a.mo230a(8L);
            this.f14858b += 8;
            long m = this.f14857a.mo210m();
            m9955b(1);
            return m;
        }
        throw new ProtocolException("Expected FIXED64 or LENGTH_DELIMITED but was " + this.f14861e);
    }

    /* renamed from: b */
    private void m9955b(int i) throws IOException {
        if (this.f14861e == i) {
            this.f14861e = 6;
            return;
        }
        long j = this.f14858b;
        long j2 = this.f14859c;
        if (j > j2) {
            throw new IOException("Expected to end at " + this.f14859c + " but was " + this.f14858b);
        } else if (j == j2) {
            this.f14859c = this.f14863g;
            this.f14863g = -1L;
            this.f14861e = 6;
        } else {
            this.f14861e = 7;
        }
    }

    /* renamed from: k */
    private long m9946k() throws IOException {
        if (this.f14861e == 2) {
            long j = this.f14859c - this.f14858b;
            this.f14857a.mo230a(j);
            this.f14861e = 6;
            this.f14858b = this.f14859c;
            this.f14859c = this.f14863g;
            this.f14863g = -1L;
            return j;
        }
        throw new ProtocolException("Expected LENGTH_DELIMITED but was " + this.f14861e);
    }
}
