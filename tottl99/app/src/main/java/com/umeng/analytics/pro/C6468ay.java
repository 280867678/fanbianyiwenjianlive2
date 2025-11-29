package com.umeng.analytics.pro;

import com.umeng.analytics.pro.C6493bo;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* renamed from: com.umeng.analytics.pro.ay */
/* loaded from: classes.dex */
public class C6468ay {

    /* renamed from: a */
    private final AbstractC6501bu f24149a;

    /* renamed from: b */
    private final C6516ch f24150b;

    public C6468ay() {
        this(new C6493bo.C6494a());
    }

    public C6468ay(AbstractC6503bw abstractC6503bw) {
        C6516ch c6516ch = new C6516ch();
        this.f24150b = c6516ch;
        this.f24149a = abstractC6503bw.mo23723a(c6516ch);
    }

    /* renamed from: a */
    private Object m28286a(byte b, byte[] bArr, AbstractC6475bc abstractC6475bc, AbstractC6475bc... abstractC6475bcArr) {
        Object obj;
        try {
            try {
                C6496bp m28287j = m28287j(bArr, abstractC6475bc, abstractC6475bcArr);
                if (m28287j != null) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b != 4) {
                                if (b != 6) {
                                    if (b != 8) {
                                        if (b != 100) {
                                            if (b != 10) {
                                                if (b == 11 && m28287j.f24229b == 11) {
                                                    obj = this.f24149a.mo23722z();
                                                }
                                            } else if (m28287j.f24229b == 10) {
                                                obj = Long.valueOf(this.f24149a.mo23720x());
                                            }
                                        } else if (m28287j.f24229b == 11) {
                                            obj = this.f24149a.mo23679A();
                                        }
                                    } else if (m28287j.f24229b == 8) {
                                        obj = Integer.valueOf(this.f24149a.mo23719w());
                                    }
                                } else if (m28287j.f24229b == 6) {
                                    obj = Short.valueOf(this.f24149a.mo23718v());
                                }
                            } else if (m28287j.f24229b == 4) {
                                obj = Double.valueOf(this.f24149a.mo23721y());
                            }
                        } else if (m28287j.f24229b == 3) {
                            obj = Byte.valueOf(this.f24149a.mo23717u());
                        }
                    } else if (m28287j.f24229b == 2) {
                        obj = Boolean.valueOf(this.f24149a.mo23716t());
                    }
                    return obj;
                }
                obj = null;
                return obj;
            } catch (Exception e) {
                throw new C6474bb(e);
            }
        } finally {
            this.f24150b.mo23748e();
            this.f24149a.mo23724B();
        }
    }

    /* renamed from: j */
    private C6496bp m28287j(byte[] bArr, AbstractC6475bc abstractC6475bc, AbstractC6475bc... abstractC6475bcArr) {
        this.f24150b.mo23746a(bArr);
        int length = abstractC6475bcArr.length + 1;
        AbstractC6475bc[] abstractC6475bcArr2 = new AbstractC6475bc[length];
        int i = 0;
        abstractC6475bcArr2[0] = abstractC6475bc;
        int i2 = 0;
        while (i2 < abstractC6475bcArr.length) {
            int i3 = i2 + 1;
            abstractC6475bcArr2[i3] = abstractC6475bcArr[i2];
            i2 = i3;
        }
        this.f24149a.mo23706j();
        C6496bp c6496bp = null;
        while (i < length) {
            c6496bp = this.f24149a.mo23708l();
            if (c6496bp.f24229b == 0 || c6496bp.f24230c > abstractC6475bcArr2[i].mo23594a()) {
                return null;
            }
            if (c6496bp.f24230c != abstractC6475bcArr2[i].mo23594a()) {
                C6504bx.m28514a(this.f24149a, c6496bp.f24229b);
                this.f24149a.mo23709m();
            } else {
                i++;
                if (i < length) {
                    this.f24149a.mo23706j();
                }
            }
        }
        return c6496bp;
    }

    /* renamed from: a */
    public Boolean mo23626a(byte[] bArr, AbstractC6475bc abstractC6475bc, AbstractC6475bc... abstractC6475bcArr) {
        return (Boolean) m28286a((byte) 2, bArr, abstractC6475bc, abstractC6475bcArr);
    }

    /* renamed from: a */
    public void mo23627a(AbstractC6463av abstractC6463av, String str) {
        mo23629a(abstractC6463av, str.getBytes());
    }

    /* renamed from: a */
    public void mo23628a(AbstractC6463av abstractC6463av, String str, String str2) {
        try {
            try {
                mo23629a(abstractC6463av, str.getBytes(str2));
            } catch (UnsupportedEncodingException unused) {
                throw new C6474bb("JVM DOES NOT SUPPORT ENCODING: " + str2);
            }
        } finally {
            this.f24149a.mo23724B();
        }
    }

    /* renamed from: a */
    public void mo23629a(AbstractC6463av abstractC6463av, byte[] bArr) {
        try {
            this.f24150b.mo23746a(bArr);
            abstractC6463av.read(this.f24149a);
        } finally {
            this.f24150b.mo23748e();
            this.f24149a.mo23724B();
        }
    }

    /* renamed from: a */
    public void mo23630a(AbstractC6463av abstractC6463av, byte[] bArr, AbstractC6475bc abstractC6475bc, AbstractC6475bc... abstractC6475bcArr) {
        try {
            try {
                if (m28287j(bArr, abstractC6475bc, abstractC6475bcArr) != null) {
                    abstractC6463av.read(this.f24149a);
                }
            } catch (Exception e) {
                throw new C6474bb(e);
            }
        } finally {
            this.f24150b.mo23748e();
            this.f24149a.mo23724B();
        }
    }

    /* renamed from: b */
    public Byte mo23631b(byte[] bArr, AbstractC6475bc abstractC6475bc, AbstractC6475bc... abstractC6475bcArr) {
        return (Byte) m28286a((byte) 3, bArr, abstractC6475bc, abstractC6475bcArr);
    }

    /* renamed from: c */
    public Double mo23632c(byte[] bArr, AbstractC6475bc abstractC6475bc, AbstractC6475bc... abstractC6475bcArr) {
        return (Double) m28286a((byte) 4, bArr, abstractC6475bc, abstractC6475bcArr);
    }

    /* renamed from: d */
    public Short mo23633d(byte[] bArr, AbstractC6475bc abstractC6475bc, AbstractC6475bc... abstractC6475bcArr) {
        return (Short) m28286a((byte) 6, bArr, abstractC6475bc, abstractC6475bcArr);
    }

    /* renamed from: e */
    public Integer mo23634e(byte[] bArr, AbstractC6475bc abstractC6475bc, AbstractC6475bc... abstractC6475bcArr) {
        return (Integer) m28286a((byte) 8, bArr, abstractC6475bc, abstractC6475bcArr);
    }

    /* renamed from: f */
    public Long mo23635f(byte[] bArr, AbstractC6475bc abstractC6475bc, AbstractC6475bc... abstractC6475bcArr) {
        return (Long) m28286a((byte) 10, bArr, abstractC6475bc, abstractC6475bcArr);
    }

    /* renamed from: g */
    public String mo23636g(byte[] bArr, AbstractC6475bc abstractC6475bc, AbstractC6475bc... abstractC6475bcArr) {
        return (String) m28286a((byte) 11, bArr, abstractC6475bc, abstractC6475bcArr);
    }

    /* renamed from: h */
    public ByteBuffer mo23637h(byte[] bArr, AbstractC6475bc abstractC6475bc, AbstractC6475bc... abstractC6475bcArr) {
        return (ByteBuffer) m28286a((byte) 100, bArr, abstractC6475bc, abstractC6475bcArr);
    }

    /* renamed from: i */
    public Short mo23638i(byte[] bArr, AbstractC6475bc abstractC6475bc, AbstractC6475bc... abstractC6475bcArr) {
        Short sh;
        try {
            try {
                if (m28287j(bArr, abstractC6475bc, abstractC6475bcArr) != null) {
                    this.f24149a.mo23706j();
                    sh = Short.valueOf(this.f24149a.mo23708l().f24230c);
                } else {
                    sh = null;
                }
                return sh;
            } catch (Exception e) {
                throw new C6474bb(e);
            }
        } finally {
            this.f24150b.mo23748e();
            this.f24149a.mo23724B();
        }
    }
}
