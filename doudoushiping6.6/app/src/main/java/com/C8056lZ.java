package com;

import com.fasterxml.jackson.core.C4781d;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: ۖۖۖۖۖۖۖۖۖۖۖۢۢۢۢۢۖۖۖۖۢۖۖۖۖۖۢۖۢۢ */
/* renamed from: com.lZ */
/* loaded from: classes6.dex */
public class C8056lZ {

    /* renamed from: a */
    public final int f26201a;

    /* renamed from: b */
    public final int f26202b;

    /* renamed from: c */
    public final byte[] f26203c;

    public C8056lZ(int i, int i2, byte[] bArr) {
        this.f26201a = i;
        this.f26202b = i2;
        this.f26203c = bArr;
    }

    /* renamed from: a */
    public static C8056lZ m43540a(long j, ByteOrder byteOrder) {
        long[] jArr = {j};
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C8112mc.f26379t[4] * 1]);
        wrap.order(byteOrder);
        for (int i = 0; i < 1; i++) {
            wrap.putInt((int) jArr[i]);
        }
        return new C8056lZ(4, 1, wrap.array());
    }

    /* renamed from: a */
    public static C8056lZ m43538a(String str) {
        byte[] bytes = (str + (char) 0).getBytes(C8112mc.f26370L);
        return new C8056lZ(2, bytes.length, bytes);
    }

    /* renamed from: b */
    public int m43536b(ByteOrder byteOrder) {
        Object d = m43534d(byteOrder);
        if (d == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        } else if (d instanceof String) {
            return Integer.parseInt((String) d);
        } else {
            if (d instanceof long[]) {
                long[] jArr = (long[]) d;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            } else if (d instanceof int[]) {
                int[] iArr = (int[]) d;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            } else {
                throw new NumberFormatException("Couldn't find a integer value");
            }
        }
    }

    /* renamed from: c */
    public String m43535c(ByteOrder byteOrder) {
        Object d = m43534d(byteOrder);
        if (d == null) {
            return null;
        }
        if (d instanceof String) {
            return (String) d;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (d instanceof long[]) {
            long[] jArr = (long[]) d;
            while (i < jArr.length) {
                sb.append(jArr[i]);
                i++;
                if (i != jArr.length) {
                    sb.append(C16737c.f52602r);
                }
            }
            return sb.toString();
        } else if (d instanceof int[]) {
            int[] iArr = (int[]) d;
            while (i < iArr.length) {
                sb.append(iArr[i]);
                i++;
                if (i != iArr.length) {
                    sb.append(C16737c.f52602r);
                }
            }
            return sb.toString();
        } else if (d instanceof double[]) {
            double[] dArr = (double[]) d;
            while (i < dArr.length) {
                sb.append(dArr[i]);
                i++;
                if (i != dArr.length) {
                    sb.append(C16737c.f52602r);
                }
            }
            return sb.toString();
        } else if (!(d instanceof C8111mb[])) {
            return null;
        } else {
            C8111mb[] mbVarArr = (C8111mb[]) d;
            while (i < mbVarArr.length) {
                sb.append(mbVarArr[i].f26357a);
                sb.append(C4781d.f14060a);
                sb.append(mbVarArr[i].f26358b);
                i++;
                if (i != mbVarArr.length) {
                    sb.append(C16737c.f52602r);
                }
            }
            return sb.toString();
        }
    }

    /* renamed from: d */
    public Object m43534d(ByteOrder byteOrder) {
        C8055lY lYVar;
        Throwable th;
        byte b;
        C8055lY lYVar2 = null;
        try {
            lYVar = new C8055lY(this.f26203c);
        } catch (IOException unused) {
            lYVar = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            lYVar.f26198b = byteOrder;
            boolean z = true;
            int i = 0;
            switch (this.f26201a) {
                case 1:
                case 6:
                    if (this.f26203c.length != 1 || this.f26203c[0] < 0 || this.f26203c[0] > 1) {
                        String str = new String(this.f26203c, C8112mc.f26370L);
                        try {
                            lYVar.close();
                        } catch (IOException unused2) {
                        }
                        return str;
                    }
                    String str2 = new String(new char[]{(char) (this.f26203c[0] + 48)});
                    try {
                        lYVar.close();
                    } catch (IOException unused3) {
                    }
                    return str2;
                case 2:
                case 7:
                    if (this.f26202b >= C8112mc.f26380u.length) {
                        int i2 = 0;
                        while (true) {
                            if (i2 < C8112mc.f26380u.length) {
                                if (this.f26203c[i2] != C8112mc.f26380u[i2]) {
                                    z = false;
                                } else {
                                    i2++;
                                }
                            }
                        }
                        if (z) {
                            i = C8112mc.f26380u.length;
                        }
                    }
                    StringBuilder sb = new StringBuilder();
                    while (i < this.f26202b && (b = this.f26203c[i]) != 0) {
                        if (b >= 32) {
                            sb.append((char) b);
                        } else {
                            sb.append('?');
                        }
                        i++;
                    }
                    String sb2 = sb.toString();
                    try {
                        lYVar.close();
                    } catch (IOException unused4) {
                    }
                    return sb2;
                case 3:
                    int[] iArr = new int[this.f26202b];
                    while (i < this.f26202b) {
                        iArr[i] = lYVar.readUnsignedShort();
                        i++;
                    }
                    try {
                        lYVar.close();
                    } catch (IOException unused5) {
                    }
                    return iArr;
                case 4:
                    long[] jArr = new long[this.f26202b];
                    while (i < this.f26202b) {
                        jArr[i] = lYVar.m43542j();
                        i++;
                    }
                    try {
                        lYVar.close();
                    } catch (IOException unused6) {
                    }
                    return jArr;
                case 5:
                    C8111mb[] mbVarArr = new C8111mb[this.f26202b];
                    while (i < this.f26202b) {
                        mbVarArr[i] = new C8111mb(lYVar.m43542j(), lYVar.m43542j());
                        i++;
                    }
                    try {
                        lYVar.close();
                    } catch (IOException unused7) {
                    }
                    return mbVarArr;
                case 8:
                    int[] iArr2 = new int[this.f26202b];
                    while (i < this.f26202b) {
                        iArr2[i] = lYVar.readShort();
                        i++;
                    }
                    try {
                        lYVar.close();
                    } catch (IOException unused8) {
                    }
                    return iArr2;
                case 9:
                    int[] iArr3 = new int[this.f26202b];
                    while (i < this.f26202b) {
                        iArr3[i] = lYVar.readInt();
                        i++;
                    }
                    try {
                        lYVar.close();
                    } catch (IOException unused9) {
                    }
                    return iArr3;
                case 10:
                    C8111mb[] mbVarArr2 = new C8111mb[this.f26202b];
                    while (i < this.f26202b) {
                        mbVarArr2[i] = new C8111mb(lYVar.readInt(), lYVar.readInt());
                        i++;
                    }
                    try {
                        lYVar.close();
                    } catch (IOException unused10) {
                    }
                    return mbVarArr2;
                case 11:
                    double[] dArr = new double[this.f26202b];
                    while (i < this.f26202b) {
                        dArr[i] = lYVar.readFloat();
                        i++;
                    }
                    try {
                        lYVar.close();
                    } catch (IOException unused11) {
                    }
                    return dArr;
                case 12:
                    double[] dArr2 = new double[this.f26202b];
                    while (i < this.f26202b) {
                        dArr2[i] = lYVar.readDouble();
                        i++;
                    }
                    try {
                        lYVar.close();
                    } catch (IOException unused12) {
                    }
                    return dArr2;
                default:
                    try {
                        lYVar.close();
                    } catch (IOException unused13) {
                    }
                    return null;
            }
        } catch (IOException unused14) {
            if (lYVar != null) {
                try {
                    lYVar.close();
                } catch (IOException unused15) {
                }
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            lYVar2 = lYVar;
            if (lYVar2 != null) {
                try {
                    lYVar2.close();
                } catch (IOException unused16) {
                }
            }
            throw th;
        }
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("(");
        a.append(C8112mc.f26378s[this.f26201a]);
        a.append(", data length:");
        a.append(this.f26203c.length);
        a.append(")");
        return a.toString();
    }

    /* renamed from: a */
    public static C8056lZ m43539a(C8111mb mbVar, ByteOrder byteOrder) {
        C8111mb[] mbVarArr = {mbVar};
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C8112mc.f26379t[5] * 1]);
        wrap.order(byteOrder);
        for (int i = 0; i < 1; i++) {
            C8111mb mbVar2 = mbVarArr[i];
            wrap.putInt((int) mbVar2.f26357a);
            wrap.putInt((int) mbVar2.f26358b);
        }
        return new C8056lZ(5, 1, wrap.array());
    }

    /* renamed from: a */
    public static C8056lZ m43541a(int i, ByteOrder byteOrder) {
        int[] iArr = {i};
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C8112mc.f26379t[3] * 1]);
        wrap.order(byteOrder);
        for (int i2 = 0; i2 < 1; i2++) {
            wrap.putShort((short) iArr[i2]);
        }
        return new C8056lZ(3, 1, wrap.array());
    }

    /* renamed from: a */
    public double m43537a(ByteOrder byteOrder) {
        int[] iArr;
        long[] jArr;
        Object d = m43534d(byteOrder);
        if (d == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        } else if (d instanceof String) {
            return Double.parseDouble((String) d);
        } else {
            if (d instanceof long[]) {
                if (((long[]) d).length == 1) {
                    return jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            } else if (d instanceof int[]) {
                if (((int[]) d).length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            } else if (d instanceof double[]) {
                double[] dArr = (double[]) d;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            } else if (d instanceof C8111mb[]) {
                C8111mb[] mbVarArr = (C8111mb[]) d;
                if (mbVarArr.length == 1) {
                    C8111mb mbVar = mbVarArr[0];
                    double d2 = mbVar.f26357a;
                    double d3 = mbVar.f26358b;
                    Double.isNaN(d2);
                    Double.isNaN(d3);
                    Double.isNaN(d2);
                    Double.isNaN(d3);
                    return d2 / d3;
                }
                throw new NumberFormatException("There are more than one component");
            } else {
                throw new NumberFormatException("Couldn't find a double value");
            }
        }
    }
}
