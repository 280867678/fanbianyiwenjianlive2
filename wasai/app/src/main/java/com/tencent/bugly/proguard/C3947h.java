package com.tencent.bugly.proguard;

import java.util.List;
import java.util.Map;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.h */
/* loaded from: classes.dex */
public final class C3947h {

    /* renamed from: a */
    private StringBuilder f18511a;

    /* renamed from: b */
    private int f18512b;

    /* renamed from: a */
    private void m6011a(String str) {
        for (int i = 0; i < this.f18512b; i++) {
            this.f18511a.append('\t');
        }
        if (str != null) {
            StringBuilder sb = this.f18511a;
            sb.append(str);
            sb.append(": ");
        }
    }

    public C3947h(StringBuilder sb, int i) {
        this.f18512b = 0;
        this.f18511a = sb;
        this.f18512b = i;
    }

    /* renamed from: a */
    public final C3947h m6007a(boolean z, String str) {
        m6011a(str);
        StringBuilder sb = this.f18511a;
        sb.append(z ? 'T' : 'F');
        sb.append('\n');
        return this;
    }

    /* renamed from: a */
    public final C3947h m6016a(byte b, String str) {
        m6011a(str);
        StringBuilder sb = this.f18511a;
        sb.append((int) b);
        sb.append('\n');
        return this;
    }

    /* renamed from: a */
    public final C3947h m6008a(short s, String str) {
        m6011a(str);
        StringBuilder sb = this.f18511a;
        sb.append((int) s);
        sb.append('\n');
        return this;
    }

    /* renamed from: a */
    public final C3947h m6015a(int i, String str) {
        m6011a(str);
        StringBuilder sb = this.f18511a;
        sb.append(i);
        sb.append('\n');
        return this;
    }

    /* renamed from: a */
    public final C3947h m6014a(long j, String str) {
        m6011a(str);
        StringBuilder sb = this.f18511a;
        sb.append(j);
        sb.append('\n');
        return this;
    }

    /* renamed from: a */
    public final C3947h m6010a(String str, String str2) {
        m6011a(str2);
        if (str == null) {
            this.f18511a.append("null\n");
        } else {
            StringBuilder sb = this.f18511a;
            sb.append(str);
            sb.append('\n');
        }
        return this;
    }

    /* renamed from: a */
    public final C3947h m6006a(byte[] bArr, String str) {
        m6011a(str);
        if (bArr == null) {
            this.f18511a.append("null\n");
            return this;
        } else if (bArr.length == 0) {
            StringBuilder sb = this.f18511a;
            sb.append(bArr.length);
            sb.append(", []\n");
            return this;
        } else {
            StringBuilder sb2 = this.f18511a;
            sb2.append(bArr.length);
            sb2.append(", [\n");
            C3947h hVar = new C3947h(this.f18511a, this.f18512b + 1);
            for (byte b : bArr) {
                hVar.m6011a(null);
                StringBuilder sb3 = hVar.f18511a;
                sb3.append((int) b);
                sb3.append('\n');
            }
            m6011a(null);
            StringBuilder sb4 = this.f18511a;
            sb4.append(']');
            sb4.append('\n');
            return this;
        }
    }

    /* renamed from: a */
    public final <K, V> C3947h m6009a(Map<K, V> map, String str) {
        m6011a(str);
        if (map == null) {
            this.f18511a.append("null\n");
            return this;
        } else if (map.isEmpty()) {
            StringBuilder sb = this.f18511a;
            sb.append(map.size());
            sb.append(", {}\n");
            return this;
        } else {
            StringBuilder sb2 = this.f18511a;
            sb2.append(map.size());
            sb2.append(", {\n");
            C3947h hVar = new C3947h(this.f18511a, this.f18512b + 1);
            C3947h hVar2 = new C3947h(this.f18511a, this.f18512b + 2);
            for (Map.Entry<K, V> entry : map.entrySet()) {
                hVar.m6011a(null);
                StringBuilder sb3 = hVar.f18511a;
                sb3.append('(');
                sb3.append('\n');
                hVar2.m6012a((C3947h) entry.getKey(), (String) null);
                hVar2.m6012a((C3947h) entry.getValue(), (String) null);
                hVar.m6011a(null);
                StringBuilder sb4 = hVar.f18511a;
                sb4.append(')');
                sb4.append('\n');
            }
            m6011a(null);
            StringBuilder sb5 = this.f18511a;
            sb5.append('}');
            sb5.append('\n');
            return this;
        }
    }

    /* renamed from: a */
    private <T> C3947h m6005a(T[] tArr, String str) {
        m6011a(str);
        if (tArr == null) {
            this.f18511a.append("null\n");
            return this;
        } else if (tArr.length == 0) {
            StringBuilder sb = this.f18511a;
            sb.append(tArr.length);
            sb.append(", []\n");
            return this;
        } else {
            StringBuilder sb2 = this.f18511a;
            sb2.append(tArr.length);
            sb2.append(", [\n");
            C3947h hVar = new C3947h(this.f18511a, this.f18512b + 1);
            for (T t : tArr) {
                hVar.m6012a((C3947h) t, (String) null);
            }
            m6011a(null);
            StringBuilder sb3 = this.f18511a;
            sb3.append(']');
            sb3.append('\n');
            return this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private <T> C3947h m6012a(T t, String str) {
        if (t == null) {
            this.f18511a.append("null\n");
        } else if (t instanceof Byte) {
            byte byteValue = ((Byte) t).byteValue();
            m6011a(str);
            StringBuilder sb = this.f18511a;
            sb.append((int) byteValue);
            sb.append('\n');
        } else if (t instanceof Boolean) {
            boolean booleanValue = ((Boolean) t).booleanValue();
            m6011a(str);
            StringBuilder sb2 = this.f18511a;
            sb2.append(booleanValue ? 'T' : 'F');
            sb2.append('\n');
        } else if (t instanceof Short) {
            short shortValue = ((Short) t).shortValue();
            m6011a(str);
            StringBuilder sb3 = this.f18511a;
            sb3.append((int) shortValue);
            sb3.append('\n');
        } else if (t instanceof Integer) {
            int intValue = ((Integer) t).intValue();
            m6011a(str);
            StringBuilder sb4 = this.f18511a;
            sb4.append(intValue);
            sb4.append('\n');
        } else if (t instanceof Long) {
            long longValue = ((Long) t).longValue();
            m6011a(str);
            StringBuilder sb5 = this.f18511a;
            sb5.append(longValue);
            sb5.append('\n');
        } else if (t instanceof Float) {
            float floatValue = ((Float) t).floatValue();
            m6011a(str);
            StringBuilder sb6 = this.f18511a;
            sb6.append(floatValue);
            sb6.append('\n');
        } else if (t instanceof Double) {
            double doubleValue = ((Double) t).doubleValue();
            m6011a(str);
            StringBuilder sb7 = this.f18511a;
            sb7.append(doubleValue);
            sb7.append('\n');
        } else if (t instanceof String) {
            m6010a((String) t, str);
        } else if (t instanceof Map) {
            m6009a((Map) t, str);
        } else if (t instanceof List) {
            List list = (List) t;
            if (list == null) {
                m6011a(str);
                this.f18511a.append("null\t");
            } else {
                m6005a(list.toArray(), str);
            }
        } else if (t instanceof AbstractC3951k) {
            m6013a((AbstractC3951k) t, str);
        } else if (t instanceof byte[]) {
            m6006a((byte[]) t, str);
        } else if (t instanceof boolean[]) {
            m6012a((C3947h) ((boolean[]) t), str);
        } else {
            int i = 0;
            if (t instanceof short[]) {
                short[] sArr = (short[]) t;
                m6011a(str);
                if (sArr == null) {
                    this.f18511a.append("null\n");
                } else if (sArr.length == 0) {
                    StringBuilder sb8 = this.f18511a;
                    sb8.append(sArr.length);
                    sb8.append(", []\n");
                } else {
                    StringBuilder sb9 = this.f18511a;
                    sb9.append(sArr.length);
                    sb9.append(", [\n");
                    C3947h hVar = new C3947h(this.f18511a, this.f18512b + 1);
                    int length = sArr.length;
                    while (i < length) {
                        short s = sArr[i];
                        hVar.m6011a(null);
                        StringBuilder sb10 = hVar.f18511a;
                        sb10.append((int) s);
                        sb10.append('\n');
                        i++;
                    }
                    m6011a(null);
                    StringBuilder sb11 = this.f18511a;
                    sb11.append(']');
                    sb11.append('\n');
                }
            } else if (t instanceof int[]) {
                int[] iArr = (int[]) t;
                m6011a(str);
                if (iArr == null) {
                    this.f18511a.append("null\n");
                } else if (iArr.length == 0) {
                    StringBuilder sb12 = this.f18511a;
                    sb12.append(iArr.length);
                    sb12.append(", []\n");
                } else {
                    StringBuilder sb13 = this.f18511a;
                    sb13.append(iArr.length);
                    sb13.append(", [\n");
                    C3947h hVar2 = new C3947h(this.f18511a, this.f18512b + 1);
                    int length2 = iArr.length;
                    while (i < length2) {
                        int i2 = iArr[i];
                        hVar2.m6011a(null);
                        StringBuilder sb14 = hVar2.f18511a;
                        sb14.append(i2);
                        sb14.append('\n');
                        i++;
                    }
                    m6011a(null);
                    StringBuilder sb15 = this.f18511a;
                    sb15.append(']');
                    sb15.append('\n');
                }
            } else if (t instanceof long[]) {
                long[] jArr = (long[]) t;
                m6011a(str);
                if (jArr == null) {
                    this.f18511a.append("null\n");
                } else if (jArr.length == 0) {
                    StringBuilder sb16 = this.f18511a;
                    sb16.append(jArr.length);
                    sb16.append(", []\n");
                } else {
                    StringBuilder sb17 = this.f18511a;
                    sb17.append(jArr.length);
                    sb17.append(", [\n");
                    C3947h hVar3 = new C3947h(this.f18511a, this.f18512b + 1);
                    int length3 = jArr.length;
                    while (i < length3) {
                        long j = jArr[i];
                        hVar3.m6011a(null);
                        StringBuilder sb18 = hVar3.f18511a;
                        sb18.append(j);
                        sb18.append('\n');
                        i++;
                    }
                    m6011a(null);
                    StringBuilder sb19 = this.f18511a;
                    sb19.append(']');
                    sb19.append('\n');
                }
            } else if (t instanceof float[]) {
                float[] fArr = (float[]) t;
                m6011a(str);
                if (fArr == null) {
                    this.f18511a.append("null\n");
                } else if (fArr.length == 0) {
                    StringBuilder sb20 = this.f18511a;
                    sb20.append(fArr.length);
                    sb20.append(", []\n");
                } else {
                    StringBuilder sb21 = this.f18511a;
                    sb21.append(fArr.length);
                    sb21.append(", [\n");
                    C3947h hVar4 = new C3947h(this.f18511a, this.f18512b + 1);
                    int length4 = fArr.length;
                    while (i < length4) {
                        float f = fArr[i];
                        hVar4.m6011a(null);
                        StringBuilder sb22 = hVar4.f18511a;
                        sb22.append(f);
                        sb22.append('\n');
                        i++;
                    }
                    m6011a(null);
                    StringBuilder sb23 = this.f18511a;
                    sb23.append(']');
                    sb23.append('\n');
                }
            } else if (t instanceof double[]) {
                double[] dArr = (double[]) t;
                m6011a(str);
                if (dArr == null) {
                    this.f18511a.append("null\n");
                } else if (dArr.length == 0) {
                    StringBuilder sb24 = this.f18511a;
                    sb24.append(dArr.length);
                    sb24.append(", []\n");
                } else {
                    StringBuilder sb25 = this.f18511a;
                    sb25.append(dArr.length);
                    sb25.append(", [\n");
                    C3947h hVar5 = new C3947h(this.f18511a, this.f18512b + 1);
                    int length5 = dArr.length;
                    while (i < length5) {
                        double d = dArr[i];
                        hVar5.m6011a(null);
                        StringBuilder sb26 = hVar5.f18511a;
                        sb26.append(d);
                        sb26.append('\n');
                        i++;
                    }
                    m6011a(null);
                    StringBuilder sb27 = this.f18511a;
                    sb27.append(']');
                    sb27.append('\n');
                }
            } else if (t.getClass().isArray()) {
                m6005a((Object[]) t, str);
            } else {
                throw new C3941b("write object error: unsupport type.");
            }
        }
        return this;
    }

    /* renamed from: a */
    public final C3947h m6013a(AbstractC3951k kVar, String str) {
        m6011a(str);
        StringBuilder sb = this.f18511a;
        sb.append('{');
        sb.append('\n');
        if (kVar == null) {
            StringBuilder sb2 = this.f18511a;
            sb2.append('\t');
            sb2.append("null");
        } else {
            kVar.mo5959a(this.f18511a, this.f18512b + 1);
        }
        m6011a(null);
        StringBuilder sb3 = this.f18511a;
        sb3.append('}');
        sb3.append('\n');
        return this;
    }
}
