package com.umeng.commonsdk.proguard;

import com.umeng.commonsdk.proguard.TCompactProtocol;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* renamed from: com.umeng.commonsdk.proguard.l */
/* loaded from: classes.dex */
public class TDeserializer {

    /* renamed from: a */
    private final TProtocol f4449a;

    /* renamed from: b */
    private final TMemoryInputTransport f4450b;

    public TDeserializer() {
        this(new TCompactProtocol.C0690a());
    }

    /* renamed from: j */
    private TField m10534j(byte[] bArr, TFieldIdEnum pVar, TFieldIdEnum... pVarArr) {
        this.f4450b.m10696a(bArr);
        int length = pVarArr.length + 1;
        TFieldIdEnum[] pVarArr2 = new TFieldIdEnum[length];
        int i = 0;
        pVarArr2[0] = pVar;
        int i2 = 0;
        while (i2 < pVarArr.length) {
            int i3 = i2 + 1;
            pVarArr2[i3] = pVarArr[i2];
            i2 = i3;
        }
        this.f4449a.mo10724j();
        TField acVar = null;
        while (i < length) {
            acVar = this.f4449a.mo10722l();
            if (acVar.f4246b == 0 || acVar.f4247c > pVarArr2[i].mo10014a()) {
                return null;
            }
            if (acVar.f4247c != pVarArr2[i].mo10014a()) {
                TProtocolUtil.m10705a(this.f4449a, acVar.f4246b);
                this.f4449a.mo10721m();
            } else {
                i++;
                if (i < length) {
                    this.f4449a.mo10724j();
                }
            }
        }
        return acVar;
    }

    /* renamed from: a */
    public void m10545a(TBase iVar, byte[] bArr) {
        try {
            this.f4450b.m10696a(bArr);
            iVar.read(this.f4449a);
        } finally {
            this.f4450b.m10694e();
            this.f4449a.mo10749B();
        }
    }

    /* renamed from: b */
    public Byte m10542b(byte[] bArr, TFieldIdEnum pVar, TFieldIdEnum... pVarArr) {
        return (Byte) m10548a((byte) 3, bArr, pVar, pVarArr);
    }

    /* renamed from: c */
    public Double m10541c(byte[] bArr, TFieldIdEnum pVar, TFieldIdEnum... pVarArr) {
        return (Double) m10548a((byte) 4, bArr, pVar, pVarArr);
    }

    /* renamed from: d */
    public Short m10540d(byte[] bArr, TFieldIdEnum pVar, TFieldIdEnum... pVarArr) {
        return (Short) m10548a((byte) 6, bArr, pVar, pVarArr);
    }

    /* renamed from: e */
    public Integer m10539e(byte[] bArr, TFieldIdEnum pVar, TFieldIdEnum... pVarArr) {
        return (Integer) m10548a((byte) 8, bArr, pVar, pVarArr);
    }

    /* renamed from: f */
    public Long m10538f(byte[] bArr, TFieldIdEnum pVar, TFieldIdEnum... pVarArr) {
        return (Long) m10548a((byte) 10, bArr, pVar, pVarArr);
    }

    /* renamed from: g */
    public String m10537g(byte[] bArr, TFieldIdEnum pVar, TFieldIdEnum... pVarArr) {
        return (String) m10548a((byte) 11, bArr, pVar, pVarArr);
    }

    /* renamed from: h */
    public ByteBuffer m10536h(byte[] bArr, TFieldIdEnum pVar, TFieldIdEnum... pVarArr) {
        return (ByteBuffer) m10548a((byte) 100, bArr, pVar, pVarArr);
    }

    /* renamed from: i */
    public Short m10535i(byte[] bArr, TFieldIdEnum pVar, TFieldIdEnum... pVarArr) {
        Short sh;
        try {
            try {
                if (m10534j(bArr, pVar, pVarArr) != null) {
                    this.f4449a.mo10724j();
                    sh = Short.valueOf(this.f4449a.mo10722l().f4247c);
                } else {
                    sh = null;
                }
                return sh;
            } catch (Exception e) {
                throw new TException(e);
            }
        } finally {
            this.f4450b.m10694e();
            this.f4449a.mo10749B();
        }
    }

    public TDeserializer(TProtocolFactory ajVar) {
        TMemoryInputTransport auVar = new TMemoryInputTransport();
        this.f4450b = auVar;
        this.f4449a = ajVar.mo10697a(auVar);
    }

    /* renamed from: a */
    public void m10546a(TBase iVar, String str, String str2) {
        try {
            try {
                m10545a(iVar, str.getBytes(str2));
            } catch (UnsupportedEncodingException unused) {
                throw new TException("JVM DOES NOT SUPPORT ENCODING: " + str2);
            }
        } finally {
            this.f4449a.mo10749B();
        }
    }

    /* renamed from: a */
    public void m10544a(TBase iVar, byte[] bArr, TFieldIdEnum pVar, TFieldIdEnum... pVarArr) {
        try {
            try {
                if (m10534j(bArr, pVar, pVarArr) != null) {
                    iVar.read(this.f4449a);
                }
            } catch (Exception e) {
                throw new TException(e);
            }
        } finally {
            this.f4450b.m10694e();
            this.f4449a.mo10749B();
        }
    }

    /* renamed from: a */
    public Boolean m10543a(byte[] bArr, TFieldIdEnum pVar, TFieldIdEnum... pVarArr) {
        return (Boolean) m10548a((byte) 2, bArr, pVar, pVarArr);
    }

    /* renamed from: a */
    private Object m10548a(byte b, byte[] bArr, TFieldIdEnum pVar, TFieldIdEnum... pVarArr) {
        Object obj;
        try {
            try {
                TField j = m10534j(bArr, pVar, pVarArr);
                if (j != null) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b != 4) {
                                if (b != 6) {
                                    if (b != 8) {
                                        if (b != 100) {
                                            if (b != 10) {
                                                if (b == 11 && j.f4246b == 11) {
                                                    obj = this.f4449a.mo10708z();
                                                }
                                            } else if (j.f4246b == 10) {
                                                obj = Long.valueOf(this.f4449a.mo10710x());
                                            }
                                        } else if (j.f4246b == 11) {
                                            obj = this.f4449a.mo10750A();
                                        }
                                    } else if (j.f4246b == 8) {
                                        obj = Integer.valueOf(this.f4449a.mo10711w());
                                    }
                                } else if (j.f4246b == 6) {
                                    obj = Short.valueOf(this.f4449a.mo10712v());
                                }
                            } else if (j.f4246b == 4) {
                                obj = Double.valueOf(this.f4449a.mo10709y());
                            }
                        } else if (j.f4246b == 3) {
                            obj = Byte.valueOf(this.f4449a.mo10713u());
                        }
                    } else if (j.f4246b == 2) {
                        obj = Boolean.valueOf(this.f4449a.mo10714t());
                    }
                    return obj;
                }
                obj = null;
                return obj;
            } catch (Exception e) {
                throw new TException(e);
            }
        } finally {
            this.f4450b.m10694e();
            this.f4449a.mo10749B();
        }
    }

    /* renamed from: a */
    public void m10547a(TBase iVar, String str) {
        m10545a(iVar, str.getBytes());
    }
}
