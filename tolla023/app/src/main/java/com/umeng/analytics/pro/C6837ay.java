package com.umeng.analytics.pro;

import com.umeng.analytics.pro.C6862bo;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* renamed from: com.umeng.analytics.pro.ay */
/* loaded from: classes2.dex */
public class C6837ay {

    /* renamed from: a */
    private final AbstractC6870bu f27068a;

    /* renamed from: b */
    private final C6885ch f27069b;

    public C6837ay() {
        this(new C6862bo.C6863a());
    }

    public C6837ay(AbstractC6872bw abstractC6872bw) {
        C6885ch c6885ch = new C6885ch();
        this.f27069b = c6885ch;
        this.f27068a = abstractC6872bw.mo3846a(c6885ch);
    }

    /* renamed from: a */
    private Object m3983a(byte b, byte[] bArr, AbstractC6844bc abstractC6844bc, AbstractC6844bc... abstractC6844bcArr) {
        Object obj;
        try {
            try {
                C6865bp m3969j = m3969j(bArr, abstractC6844bc, abstractC6844bcArr);
                if (m3969j != null) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b != 4) {
                                if (b != 6) {
                                    if (b != 8) {
                                        if (b != 100) {
                                            if (b != 10) {
                                                if (b == 11 && m3969j.f27148b == 11) {
                                                    obj = this.f27068a.mo3857z();
                                                }
                                            } else if (m3969j.f27148b == 10) {
                                                obj = Long.valueOf(this.f27068a.mo3859x());
                                            }
                                        } else if (m3969j.f27148b == 11) {
                                            obj = this.f27068a.mo3899A();
                                        }
                                    } else if (m3969j.f27148b == 8) {
                                        obj = Integer.valueOf(this.f27068a.mo3860w());
                                    }
                                } else if (m3969j.f27148b == 6) {
                                    obj = Short.valueOf(this.f27068a.mo3861v());
                                }
                            } else if (m3969j.f27148b == 4) {
                                obj = Double.valueOf(this.f27068a.mo3858y());
                            }
                        } else if (m3969j.f27148b == 3) {
                            obj = Byte.valueOf(this.f27068a.mo3862u());
                        }
                    } else if (m3969j.f27148b == 2) {
                        obj = Boolean.valueOf(this.f27068a.mo3863t());
                    }
                    return obj;
                }
                obj = null;
                return obj;
            } catch (Exception e) {
                throw new C6843bb(e);
            }
        } finally {
            this.f27069b.m3843e();
            this.f27068a.mo3898B();
        }
    }

    /* renamed from: j */
    private C6865bp m3969j(byte[] bArr, AbstractC6844bc abstractC6844bc, AbstractC6844bc... abstractC6844bcArr) {
        this.f27069b.m3845a(bArr);
        int length = abstractC6844bcArr.length + 1;
        AbstractC6844bc[] abstractC6844bcArr2 = new AbstractC6844bc[length];
        int i = 0;
        abstractC6844bcArr2[0] = abstractC6844bc;
        int i2 = 0;
        while (i2 < abstractC6844bcArr.length) {
            int i3 = i2 + 1;
            abstractC6844bcArr2[i3] = abstractC6844bcArr[i2];
            i2 = i3;
        }
        this.f27068a.mo3873j();
        C6865bp c6865bp = null;
        while (i < length) {
            c6865bp = this.f27068a.mo3871l();
            if (c6865bp.f27148b == 0 || c6865bp.f27149c > abstractC6844bcArr2[i].mo2948a()) {
                return null;
            }
            if (c6865bp.f27149c != abstractC6844bcArr2[i].mo2948a()) {
                C6873bx.m3854a(this.f27068a, c6865bp.f27148b);
                this.f27068a.mo3870m();
            } else {
                i++;
                if (i < length) {
                    this.f27068a.mo3873j();
                }
            }
        }
        return c6865bp;
    }

    /* renamed from: a */
    public Boolean m3978a(byte[] bArr, AbstractC6844bc abstractC6844bc, AbstractC6844bc... abstractC6844bcArr) {
        return (Boolean) m3983a((byte) 2, bArr, abstractC6844bc, abstractC6844bcArr);
    }

    /* renamed from: a */
    public void m3982a(AbstractC6832av abstractC6832av, String str) {
        m3980a(abstractC6832av, str.getBytes());
    }

    /* renamed from: a */
    public void m3981a(AbstractC6832av abstractC6832av, String str, String str2) {
        try {
            try {
                m3980a(abstractC6832av, str.getBytes(str2));
            } catch (UnsupportedEncodingException unused) {
                throw new C6843bb("JVM DOES NOT SUPPORT ENCODING: " + str2);
            }
        } finally {
            this.f27068a.mo3898B();
        }
    }

    /* renamed from: a */
    public void m3980a(AbstractC6832av abstractC6832av, byte[] bArr) {
        try {
            this.f27069b.m3845a(bArr);
            abstractC6832av.read(this.f27068a);
        } finally {
            this.f27069b.m3843e();
            this.f27068a.mo3898B();
        }
    }

    /* renamed from: a */
    public void m3979a(AbstractC6832av abstractC6832av, byte[] bArr, AbstractC6844bc abstractC6844bc, AbstractC6844bc... abstractC6844bcArr) {
        try {
            try {
                if (m3969j(bArr, abstractC6844bc, abstractC6844bcArr) != null) {
                    abstractC6832av.read(this.f27068a);
                }
            } catch (Exception e) {
                throw new C6843bb(e);
            }
        } finally {
            this.f27069b.m3843e();
            this.f27068a.mo3898B();
        }
    }

    /* renamed from: b */
    public Byte m3977b(byte[] bArr, AbstractC6844bc abstractC6844bc, AbstractC6844bc... abstractC6844bcArr) {
        return (Byte) m3983a((byte) 3, bArr, abstractC6844bc, abstractC6844bcArr);
    }

    /* renamed from: c */
    public Double m3976c(byte[] bArr, AbstractC6844bc abstractC6844bc, AbstractC6844bc... abstractC6844bcArr) {
        return (Double) m3983a((byte) 4, bArr, abstractC6844bc, abstractC6844bcArr);
    }

    /* renamed from: d */
    public Short m3975d(byte[] bArr, AbstractC6844bc abstractC6844bc, AbstractC6844bc... abstractC6844bcArr) {
        return (Short) m3983a((byte) 6, bArr, abstractC6844bc, abstractC6844bcArr);
    }

    /* renamed from: e */
    public Integer m3974e(byte[] bArr, AbstractC6844bc abstractC6844bc, AbstractC6844bc... abstractC6844bcArr) {
        return (Integer) m3983a((byte) 8, bArr, abstractC6844bc, abstractC6844bcArr);
    }

    /* renamed from: f */
    public Long m3973f(byte[] bArr, AbstractC6844bc abstractC6844bc, AbstractC6844bc... abstractC6844bcArr) {
        return (Long) m3983a((byte) 10, bArr, abstractC6844bc, abstractC6844bcArr);
    }

    /* renamed from: g */
    public String m3972g(byte[] bArr, AbstractC6844bc abstractC6844bc, AbstractC6844bc... abstractC6844bcArr) {
        return (String) m3983a((byte) 11, bArr, abstractC6844bc, abstractC6844bcArr);
    }

    /* renamed from: h */
    public ByteBuffer m3971h(byte[] bArr, AbstractC6844bc abstractC6844bc, AbstractC6844bc... abstractC6844bcArr) {
        return (ByteBuffer) m3983a((byte) 100, bArr, abstractC6844bc, abstractC6844bcArr);
    }

    /* renamed from: i */
    public Short m3970i(byte[] bArr, AbstractC6844bc abstractC6844bc, AbstractC6844bc... abstractC6844bcArr) {
        Short sh;
        try {
            try {
                if (m3969j(bArr, abstractC6844bc, abstractC6844bcArr) != null) {
                    this.f27068a.mo3873j();
                    sh = Short.valueOf(this.f27068a.mo3871l().f27149c);
                } else {
                    sh = null;
                }
                return sh;
            } catch (Exception e) {
                throw new C6843bb(e);
            }
        } finally {
            this.f27069b.m3843e();
            this.f27068a.mo3898B();
        }
    }
}
