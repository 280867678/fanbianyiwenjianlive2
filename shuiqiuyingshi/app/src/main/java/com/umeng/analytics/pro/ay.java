package com.umeng.analytics.pro;

import com.umeng.analytics.pro.bo;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* compiled from: TDeserializer.java */
/* loaded from: classes6.dex */
public class ay {

    /* renamed from: a */
    private final bu f4983a;

    /* renamed from: b */
    private final ch f4984b;

    public ay() {
        this(new bo.a());
    }

    public ay(bw bwVar) {
        ch chVar = new ch();
        this.f4984b = chVar;
        this.f4983a = bwVar.a(chVar);
    }

    public void a(av avVar, byte[] bArr) throws bb {
        try {
            this.f4984b.a(bArr);
            avVar.read(this.f4983a);
        } finally {
            this.f4984b.e();
            this.f4983a.B();
        }
    }

    public void a(av avVar, String str, String str2) throws bb {
        try {
            try {
                a(avVar, str.getBytes(str2));
            } catch (UnsupportedEncodingException unused) {
                throw new bb("JVM DOES NOT SUPPORT ENCODING: " + str2);
            }
        } finally {
            this.f4983a.B();
        }
    }

    public void a(av avVar, byte[] bArr, bc bcVar, bc... bcVarArr) throws bb {
        try {
            try {
                if (j(bArr, bcVar, bcVarArr) != null) {
                    avVar.read(this.f4983a);
                }
            } catch (Exception e) {
                throw new bb(e);
            }
        } finally {
            this.f4984b.e();
            this.f4983a.B();
        }
    }

    public Boolean a(byte[] bArr, bc bcVar, bc... bcVarArr) throws bb {
        return (Boolean) a((byte) 2, bArr, bcVar, bcVarArr);
    }

    public Byte b(byte[] bArr, bc bcVar, bc... bcVarArr) throws bb {
        return (Byte) a((byte) 3, bArr, bcVar, bcVarArr);
    }

    public Double c(byte[] bArr, bc bcVar, bc... bcVarArr) throws bb {
        return (Double) a((byte) 4, bArr, bcVar, bcVarArr);
    }

    public Short d(byte[] bArr, bc bcVar, bc... bcVarArr) throws bb {
        return (Short) a((byte) 6, bArr, bcVar, bcVarArr);
    }

    public Integer e(byte[] bArr, bc bcVar, bc... bcVarArr) throws bb {
        return (Integer) a((byte) 8, bArr, bcVar, bcVarArr);
    }

    public Long f(byte[] bArr, bc bcVar, bc... bcVarArr) throws bb {
        return (Long) a((byte) 10, bArr, bcVar, bcVarArr);
    }

    public String g(byte[] bArr, bc bcVar, bc... bcVarArr) throws bb {
        return (String) a((byte) 11, bArr, bcVar, bcVarArr);
    }

    public ByteBuffer h(byte[] bArr, bc bcVar, bc... bcVarArr) throws bb {
        return (ByteBuffer) a((byte) 100, bArr, bcVar, bcVarArr);
    }

    public Short i(byte[] bArr, bc bcVar, bc... bcVarArr) throws bb {
        Short sh;
        try {
            try {
                if (j(bArr, bcVar, bcVarArr) != null) {
                    this.f4983a.j();
                    sh = Short.valueOf(this.f4983a.l().c);
                } else {
                    sh = null;
                }
                return sh;
            } catch (Exception e) {
                throw new bb(e);
            }
        } finally {
            this.f4984b.e();
            this.f4983a.B();
        }
    }

    private Object a(byte b2, byte[] bArr, bc bcVar, bc... bcVarArr) throws bb {
        Object obj;
        try {
            try {
                bp j = j(bArr, bcVar, bcVarArr);
                if (j != null) {
                    if (b2 != 2) {
                        if (b2 != 3) {
                            if (b2 != 4) {
                                if (b2 != 6) {
                                    if (b2 != 8) {
                                        if (b2 != 100) {
                                            if (b2 == 10) {
                                                if (j.f5014b == 10) {
                                                    obj = Long.valueOf(this.f4983a.x());
                                                }
                                            } else if (b2 == 11 && j.f5014b == 11) {
                                                obj = this.f4983a.z();
                                            }
                                        } else if (j.f5014b == 11) {
                                            obj = this.f4983a.A();
                                        }
                                    } else if (j.f5014b == 8) {
                                        obj = Integer.valueOf(this.f4983a.w());
                                    }
                                } else if (j.f5014b == 6) {
                                    obj = Short.valueOf(this.f4983a.v());
                                }
                            } else if (j.f5014b == 4) {
                                obj = Double.valueOf(this.f4983a.y());
                            }
                        } else if (j.f5014b == 3) {
                            obj = Byte.valueOf(this.f4983a.u());
                        }
                    } else if (j.f5014b == 2) {
                        obj = Boolean.valueOf(this.f4983a.t());
                    }
                    return obj;
                }
                obj = null;
                return obj;
            } catch (Exception e) {
                throw new bb(e);
            }
        } finally {
            this.f4984b.e();
            this.f4983a.B();
        }
    }

    private bp j(byte[] bArr, bc bcVar, bc... bcVarArr) throws bb {
        this.f4984b.a(bArr);
        int length = bcVarArr.length + 1;
        bc[] bcVarArr2 = new bc[length];
        int i = 0;
        bcVarArr2[0] = bcVar;
        int i2 = 0;
        while (i2 < bcVarArr.length) {
            int i3 = i2 + 1;
            bcVarArr2[i3] = bcVarArr[i2];
            i2 = i3;
        }
        this.f4983a.j();
        bp bpVar = null;
        while (i < length) {
            bpVar = this.f4983a.l();
            if (bpVar.f5014b == 0 || bpVar.c > bcVarArr2[i].a()) {
                return null;
            }
            if (bpVar.c != bcVarArr2[i].a()) {
                bx.a(this.f4983a, bpVar.f5014b);
                this.f4983a.m();
            } else {
                i++;
                if (i < length) {
                    this.f4983a.j();
                }
            }
        }
        return bpVar;
    }

    public void a(av avVar, String str) throws bb {
        a(avVar, str.getBytes());
    }
}
