package com.umeng.commonsdk.proguard;

import com.umeng.commonsdk.proguard.C16026ae;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* renamed from: com.umeng.commonsdk.proguard.au */
/* loaded from: classes3.dex */
public class C16050au {

    /* renamed from: a */
    private final AbstractC16062g f49902a;

    /* renamed from: b */
    private final C16082u f49903b;

    public C16050au() {
        this(new C16026ae.C16027a());
    }

    public C16050au(AbstractC16039am amVar) {
        this.f49903b = new C16082u();
        this.f49902a = amVar.mo24389a(this.f49903b);
    }

    /* renamed from: a */
    public void m24357a(AbstractC16073l lVar, byte[] bArr) throws C16079r {
        try {
            this.f49903b.m24207a(bArr);
            lVar.read(this.f49902a);
        } finally {
            this.f49903b.m24201e();
            this.f49902a.mo24337B();
        }
    }

    /* renamed from: a */
    public void m24358a(AbstractC16073l lVar, String str, String str2) throws C16079r {
        try {
            try {
                m24357a(lVar, str.getBytes(str2));
            } catch (UnsupportedEncodingException unused) {
                throw new C16079r("JVM DOES NOT SUPPORT ENCODING: " + str2);
            }
        } finally {
            this.f49902a.mo24337B();
        }
    }

    /* renamed from: a */
    public void m24356a(AbstractC16073l lVar, byte[] bArr, AbstractC16053ax axVar, AbstractC16053ax... axVarArr) throws C16079r {
        try {
            try {
                if (m24346j(bArr, axVar, axVarArr) != null) {
                    lVar.read(this.f49902a);
                }
            } catch (Exception e) {
                throw new C16079r(e);
            }
        } finally {
            this.f49903b.m24201e();
            this.f49902a.mo24337B();
        }
    }

    /* renamed from: a */
    public Boolean m24355a(byte[] bArr, AbstractC16053ax axVar, AbstractC16053ax... axVarArr) throws C16079r {
        return (Boolean) m24360a((byte) 2, bArr, axVar, axVarArr);
    }

    /* renamed from: b */
    public Byte m24354b(byte[] bArr, AbstractC16053ax axVar, AbstractC16053ax... axVarArr) throws C16079r {
        return (Byte) m24360a((byte) 3, bArr, axVar, axVarArr);
    }

    /* renamed from: c */
    public Double m24353c(byte[] bArr, AbstractC16053ax axVar, AbstractC16053ax... axVarArr) throws C16079r {
        return (Double) m24360a((byte) 4, bArr, axVar, axVarArr);
    }

    /* renamed from: d */
    public Short m24352d(byte[] bArr, AbstractC16053ax axVar, AbstractC16053ax... axVarArr) throws C16079r {
        return (Short) m24360a((byte) 6, bArr, axVar, axVarArr);
    }

    /* renamed from: e */
    public Integer m24351e(byte[] bArr, AbstractC16053ax axVar, AbstractC16053ax... axVarArr) throws C16079r {
        return (Integer) m24360a((byte) 8, bArr, axVar, axVarArr);
    }

    /* renamed from: f */
    public Long m24350f(byte[] bArr, AbstractC16053ax axVar, AbstractC16053ax... axVarArr) throws C16079r {
        return (Long) m24360a((byte) 10, bArr, axVar, axVarArr);
    }

    /* renamed from: g */
    public String m24349g(byte[] bArr, AbstractC16053ax axVar, AbstractC16053ax... axVarArr) throws C16079r {
        return (String) m24360a((byte) 11, bArr, axVar, axVarArr);
    }

    /* renamed from: h */
    public ByteBuffer m24348h(byte[] bArr, AbstractC16053ax axVar, AbstractC16053ax... axVarArr) throws C16079r {
        return (ByteBuffer) m24360a((byte) 100, bArr, axVar, axVarArr);
    }

    /* renamed from: i */
    public Short m24347i(byte[] bArr, AbstractC16053ax axVar, AbstractC16053ax... axVarArr) throws C16079r {
        Short sh;
        try {
            try {
                if (m24346j(bArr, axVar, axVarArr) != null) {
                    this.f49902a.mo24311j();
                    sh = Short.valueOf(this.f49902a.mo24309l().f49916c);
                } else {
                    sh = null;
                }
                return sh;
            } catch (Exception e) {
                throw new C16079r(e);
            }
        } finally {
            this.f49903b.m24201e();
            this.f49902a.mo24337B();
        }
    }

    /* renamed from: a */
    private Object m24360a(byte b, byte[] bArr, AbstractC16053ax axVar, AbstractC16053ax... axVarArr) throws C16079r {
        Object obj;
        try {
            try {
                C16056b j = m24346j(bArr, axVar, axVarArr);
                if (j != null) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b != 4) {
                                if (b != 6) {
                                    if (b != 8) {
                                        if (b != 100) {
                                            if (b != 10) {
                                                if (b == 11 && j.f49915b == 11) {
                                                    obj = this.f49902a.mo24295z();
                                                }
                                            } else if (j.f49915b == 10) {
                                                obj = Long.valueOf(this.f49902a.mo24297x());
                                            }
                                        } else if (j.f49915b == 11) {
                                            obj = this.f49902a.mo24338A();
                                        }
                                    } else if (j.f49915b == 8) {
                                        obj = Integer.valueOf(this.f49902a.mo24298w());
                                    }
                                } else if (j.f49915b == 6) {
                                    obj = Short.valueOf(this.f49902a.mo24299v());
                                }
                            } else if (j.f49915b == 4) {
                                obj = Double.valueOf(this.f49902a.mo24296y());
                            }
                        } else if (j.f49915b == 3) {
                            obj = Byte.valueOf(this.f49902a.mo24300u());
                        }
                    } else if (j.f49915b == 2) {
                        obj = Boolean.valueOf(this.f49902a.mo24301t());
                    }
                    return obj;
                }
                obj = null;
                return obj;
            } catch (Exception e) {
                throw new C16079r(e);
            }
        } finally {
            this.f49903b.m24201e();
            this.f49902a.mo24337B();
        }
    }

    /* renamed from: j */
    private C16056b m24346j(byte[] bArr, AbstractC16053ax axVar, AbstractC16053ax... axVarArr) throws C16079r {
        this.f49903b.m24207a(bArr);
        AbstractC16053ax[] axVarArr2 = new AbstractC16053ax[axVarArr.length + 1];
        int i = 0;
        axVarArr2[0] = axVar;
        int i2 = 0;
        while (i2 < axVarArr.length) {
            int i3 = i2 + 1;
            axVarArr2[i3] = axVarArr[i2];
            i2 = i3;
        }
        this.f49902a.mo24311j();
        C16056b bVar = null;
        while (i < axVarArr2.length) {
            bVar = this.f49902a.mo24309l();
            if (bVar.f49915b == 0 || bVar.f49916c > axVarArr2[i].mo23537a()) {
                return null;
            }
            if (bVar.f49916c != axVarArr2[i].mo23537a()) {
                C16070i.m24216a(this.f49902a, bVar.f49915b);
                this.f49902a.mo24308m();
            } else {
                i++;
                if (i < axVarArr2.length) {
                    this.f49902a.mo24311j();
                }
            }
        }
        return bVar;
    }

    /* renamed from: a */
    public void m24359a(AbstractC16073l lVar, String str) throws C16079r {
        m24357a(lVar, str.getBytes());
    }
}
