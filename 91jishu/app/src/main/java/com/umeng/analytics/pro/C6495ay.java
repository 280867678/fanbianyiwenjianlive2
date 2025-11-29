package com.umeng.analytics.pro;

import com.umeng.analytics.pro.C6520bo;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* renamed from: com.umeng.analytics.pro.ay */
/* loaded from: classes.dex */
public class C6495ay {

    /* renamed from: a */
    private final AbstractC6528bu f26310a;

    /* renamed from: b */
    private final C6543ch f26311b;

    public C6495ay() {
        this(new C6520bo.C6521a());
    }

    public C6495ay(AbstractC6530bw abstractC6530bw) {
        C6543ch c6543ch = new C6543ch();
        this.f26311b = c6543ch;
        this.f26310a = abstractC6530bw.mo3717a(c6543ch);
    }

    /* renamed from: a */
    private Object m3854a(byte b, byte[] bArr, AbstractC6502bc abstractC6502bc, AbstractC6502bc... abstractC6502bcArr) {
        Object obj;
        try {
            try {
                C6523bp m3840j = m3840j(bArr, abstractC6502bc, abstractC6502bcArr);
                if (m3840j != null) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b != 4) {
                                if (b != 6) {
                                    if (b != 8) {
                                        if (b != 100) {
                                            if (b != 10) {
                                                if (b == 11 && m3840j.f26390b == 11) {
                                                    obj = this.f26310a.mo3728z();
                                                }
                                            } else if (m3840j.f26390b == 10) {
                                                obj = Long.valueOf(this.f26310a.mo3730x());
                                            }
                                        } else if (m3840j.f26390b == 11) {
                                            obj = this.f26310a.mo3770A();
                                        }
                                    } else if (m3840j.f26390b == 8) {
                                        obj = Integer.valueOf(this.f26310a.mo3731w());
                                    }
                                } else if (m3840j.f26390b == 6) {
                                    obj = Short.valueOf(this.f26310a.mo3732v());
                                }
                            } else if (m3840j.f26390b == 4) {
                                obj = Double.valueOf(this.f26310a.mo3729y());
                            }
                        } else if (m3840j.f26390b == 3) {
                            obj = Byte.valueOf(this.f26310a.mo3733u());
                        }
                    } else if (m3840j.f26390b == 2) {
                        obj = Boolean.valueOf(this.f26310a.mo3734t());
                    }
                    return obj;
                }
                obj = null;
                return obj;
            } catch (Exception e) {
                throw new C6501bb(e);
            }
        } finally {
            this.f26311b.m3714e();
            this.f26310a.mo3769B();
        }
    }

    /* renamed from: j */
    private C6523bp m3840j(byte[] bArr, AbstractC6502bc abstractC6502bc, AbstractC6502bc... abstractC6502bcArr) {
        this.f26311b.m3716a(bArr);
        int length = abstractC6502bcArr.length + 1;
        AbstractC6502bc[] abstractC6502bcArr2 = new AbstractC6502bc[length];
        int i = 0;
        abstractC6502bcArr2[0] = abstractC6502bc;
        int i2 = 0;
        while (i2 < abstractC6502bcArr.length) {
            int i3 = i2 + 1;
            abstractC6502bcArr2[i3] = abstractC6502bcArr[i2];
            i2 = i3;
        }
        this.f26310a.mo3744j();
        C6523bp c6523bp = null;
        while (i < length) {
            c6523bp = this.f26310a.mo3742l();
            if (c6523bp.f26390b == 0 || c6523bp.f26391c > abstractC6502bcArr2[i].mo2819a()) {
                return null;
            }
            if (c6523bp.f26391c != abstractC6502bcArr2[i].mo2819a()) {
                C6531bx.m3725a(this.f26310a, c6523bp.f26390b);
                this.f26310a.mo3741m();
            } else {
                i++;
                if (i < length) {
                    this.f26310a.mo3744j();
                }
            }
        }
        return c6523bp;
    }

    /* renamed from: a */
    public Boolean m3849a(byte[] bArr, AbstractC6502bc abstractC6502bc, AbstractC6502bc... abstractC6502bcArr) {
        return (Boolean) m3854a((byte) 2, bArr, abstractC6502bc, abstractC6502bcArr);
    }

    /* renamed from: a */
    public void m3853a(AbstractC6490av abstractC6490av, String str) {
        m3851a(abstractC6490av, str.getBytes());
    }

    /* renamed from: a */
    public void m3852a(AbstractC6490av abstractC6490av, String str, String str2) {
        try {
            try {
                m3851a(abstractC6490av, str.getBytes(str2));
            } catch (UnsupportedEncodingException unused) {
                throw new C6501bb("JVM DOES NOT SUPPORT ENCODING: " + str2);
            }
        } finally {
            this.f26310a.mo3769B();
        }
    }

    /* renamed from: a */
    public void m3851a(AbstractC6490av abstractC6490av, byte[] bArr) {
        try {
            this.f26311b.m3716a(bArr);
            abstractC6490av.read(this.f26310a);
        } finally {
            this.f26311b.m3714e();
            this.f26310a.mo3769B();
        }
    }

    /* renamed from: a */
    public void m3850a(AbstractC6490av abstractC6490av, byte[] bArr, AbstractC6502bc abstractC6502bc, AbstractC6502bc... abstractC6502bcArr) {
        try {
            try {
                if (m3840j(bArr, abstractC6502bc, abstractC6502bcArr) != null) {
                    abstractC6490av.read(this.f26310a);
                }
            } catch (Exception e) {
                throw new C6501bb(e);
            }
        } finally {
            this.f26311b.m3714e();
            this.f26310a.mo3769B();
        }
    }

    /* renamed from: b */
    public Byte m3848b(byte[] bArr, AbstractC6502bc abstractC6502bc, AbstractC6502bc... abstractC6502bcArr) {
        return (Byte) m3854a((byte) 3, bArr, abstractC6502bc, abstractC6502bcArr);
    }

    /* renamed from: c */
    public Double m3847c(byte[] bArr, AbstractC6502bc abstractC6502bc, AbstractC6502bc... abstractC6502bcArr) {
        return (Double) m3854a((byte) 4, bArr, abstractC6502bc, abstractC6502bcArr);
    }

    /* renamed from: d */
    public Short m3846d(byte[] bArr, AbstractC6502bc abstractC6502bc, AbstractC6502bc... abstractC6502bcArr) {
        return (Short) m3854a((byte) 6, bArr, abstractC6502bc, abstractC6502bcArr);
    }

    /* renamed from: e */
    public Integer m3845e(byte[] bArr, AbstractC6502bc abstractC6502bc, AbstractC6502bc... abstractC6502bcArr) {
        return (Integer) m3854a((byte) 8, bArr, abstractC6502bc, abstractC6502bcArr);
    }

    /* renamed from: f */
    public Long m3844f(byte[] bArr, AbstractC6502bc abstractC6502bc, AbstractC6502bc... abstractC6502bcArr) {
        return (Long) m3854a((byte) 10, bArr, abstractC6502bc, abstractC6502bcArr);
    }

    /* renamed from: g */
    public String m3843g(byte[] bArr, AbstractC6502bc abstractC6502bc, AbstractC6502bc... abstractC6502bcArr) {
        return (String) m3854a((byte) 11, bArr, abstractC6502bc, abstractC6502bcArr);
    }

    /* renamed from: h */
    public ByteBuffer m3842h(byte[] bArr, AbstractC6502bc abstractC6502bc, AbstractC6502bc... abstractC6502bcArr) {
        return (ByteBuffer) m3854a((byte) 100, bArr, abstractC6502bc, abstractC6502bcArr);
    }

    /* renamed from: i */
    public Short m3841i(byte[] bArr, AbstractC6502bc abstractC6502bc, AbstractC6502bc... abstractC6502bcArr) {
        Short sh;
        try {
            try {
                if (m3840j(bArr, abstractC6502bc, abstractC6502bcArr) != null) {
                    this.f26310a.mo3744j();
                    sh = Short.valueOf(this.f26310a.mo3742l().f26391c);
                } else {
                    sh = null;
                }
                return sh;
            } catch (Exception e) {
                throw new C6501bb(e);
            }
        } finally {
            this.f26311b.m3714e();
            this.f26310a.mo3769B();
        }
    }
}
