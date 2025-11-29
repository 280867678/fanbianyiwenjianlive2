package com.tencent.bugly.proguard;

import com.amazonaws.services.p092s3.internal.Constants;
import java.util.List;
import java.util.Map;

/* renamed from: com.tencent.bugly.proguard.h */
/* loaded from: classes5.dex */
public final class C12272h {

    /* renamed from: a */
    private StringBuilder f41846a;

    /* renamed from: b */
    private int f41847b;

    /* renamed from: a */
    private void m30735a(String str) {
        for (int i = 0; i < this.f41847b; i++) {
            this.f41846a.append('\t');
        }
        if (str != null) {
            StringBuilder sb = this.f41846a;
            sb.append(str);
            sb.append(": ");
        }
    }

    public C12272h(StringBuilder sb, int i) {
        this.f41847b = 0;
        this.f41846a = sb;
        this.f41847b = i;
    }

    /* renamed from: a */
    public final C12272h m30731a(boolean z, String str) {
        m30735a(str);
        StringBuilder sb = this.f41846a;
        sb.append(z ? 'T' : 'F');
        sb.append('\n');
        return this;
    }

    /* renamed from: a */
    public final C12272h m30740a(byte b, String str) {
        m30735a(str);
        StringBuilder sb = this.f41846a;
        sb.append((int) b);
        sb.append('\n');
        return this;
    }

    /* renamed from: a */
    public final C12272h m30732a(short s, String str) {
        m30735a(str);
        StringBuilder sb = this.f41846a;
        sb.append((int) s);
        sb.append('\n');
        return this;
    }

    /* renamed from: a */
    public final C12272h m30739a(int i, String str) {
        m30735a(str);
        StringBuilder sb = this.f41846a;
        sb.append(i);
        sb.append('\n');
        return this;
    }

    /* renamed from: a */
    public final C12272h m30738a(long j, String str) {
        m30735a(str);
        StringBuilder sb = this.f41846a;
        sb.append(j);
        sb.append('\n');
        return this;
    }

    /* renamed from: a */
    public final C12272h m30734a(String str, String str2) {
        m30735a(str2);
        if (str == null) {
            this.f41846a.append("null\n");
        } else {
            StringBuilder sb = this.f41846a;
            sb.append(str);
            sb.append('\n');
        }
        return this;
    }

    /* renamed from: a */
    public final C12272h m30730a(byte[] bArr, String str) {
        m30735a(str);
        if (bArr == null) {
            this.f41846a.append("null\n");
            return this;
        } else if (bArr.length == 0) {
            StringBuilder sb = this.f41846a;
            sb.append(bArr.length);
            sb.append(", []\n");
            return this;
        } else {
            StringBuilder sb2 = this.f41846a;
            sb2.append(bArr.length);
            sb2.append(", [\n");
            C12272h hVar = new C12272h(this.f41846a, this.f41847b + 1);
            for (byte b : bArr) {
                hVar.m30735a(null);
                StringBuilder sb3 = hVar.f41846a;
                sb3.append((int) b);
                sb3.append('\n');
            }
            m30735a(null);
            StringBuilder sb4 = this.f41846a;
            sb4.append(']');
            sb4.append('\n');
            return this;
        }
    }

    /* renamed from: a */
    public final <K, V> C12272h m30733a(Map<K, V> map, String str) {
        m30735a(str);
        if (map == null) {
            this.f41846a.append("null\n");
            return this;
        } else if (map.isEmpty()) {
            StringBuilder sb = this.f41846a;
            sb.append(map.size());
            sb.append(", {}\n");
            return this;
        } else {
            StringBuilder sb2 = this.f41846a;
            sb2.append(map.size());
            sb2.append(", {\n");
            C12272h hVar = new C12272h(this.f41846a, this.f41847b + 1);
            C12272h hVar2 = new C12272h(this.f41846a, this.f41847b + 2);
            for (Map.Entry<K, V> entry : map.entrySet()) {
                hVar.m30735a(null);
                StringBuilder sb3 = hVar.f41846a;
                sb3.append('(');
                sb3.append('\n');
                hVar2.m30736a((C12272h) entry.getKey(), (String) null);
                hVar2.m30736a((C12272h) entry.getValue(), (String) null);
                hVar.m30735a(null);
                StringBuilder sb4 = hVar.f41846a;
                sb4.append(')');
                sb4.append('\n');
            }
            m30735a(null);
            StringBuilder sb5 = this.f41846a;
            sb5.append('}');
            sb5.append('\n');
            return this;
        }
    }

    /* renamed from: a */
    private <T> C12272h m30729a(T[] tArr, String str) {
        m30735a(str);
        if (tArr == null) {
            this.f41846a.append("null\n");
            return this;
        } else if (tArr.length == 0) {
            StringBuilder sb = this.f41846a;
            sb.append(tArr.length);
            sb.append(", []\n");
            return this;
        } else {
            StringBuilder sb2 = this.f41846a;
            sb2.append(tArr.length);
            sb2.append(", [\n");
            C12272h hVar = new C12272h(this.f41846a, this.f41847b + 1);
            for (T t : tArr) {
                hVar.m30736a((C12272h) t, (String) null);
            }
            m30735a(null);
            StringBuilder sb3 = this.f41846a;
            sb3.append(']');
            sb3.append('\n');
            return this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private <T> C12272h m30736a(T t, String str) {
        if (t == null) {
            this.f41846a.append("null\n");
        } else if (t instanceof Byte) {
            byte byteValue = ((Byte) t).byteValue();
            m30735a(str);
            StringBuilder sb = this.f41846a;
            sb.append((int) byteValue);
            sb.append('\n');
        } else if (t instanceof Boolean) {
            boolean booleanValue = ((Boolean) t).booleanValue();
            m30735a(str);
            StringBuilder sb2 = this.f41846a;
            sb2.append(booleanValue ? 'T' : 'F');
            sb2.append('\n');
        } else if (t instanceof Short) {
            short shortValue = ((Short) t).shortValue();
            m30735a(str);
            StringBuilder sb3 = this.f41846a;
            sb3.append((int) shortValue);
            sb3.append('\n');
        } else if (t instanceof Integer) {
            int intValue = ((Integer) t).intValue();
            m30735a(str);
            StringBuilder sb4 = this.f41846a;
            sb4.append(intValue);
            sb4.append('\n');
        } else if (t instanceof Long) {
            long longValue = ((Long) t).longValue();
            m30735a(str);
            StringBuilder sb5 = this.f41846a;
            sb5.append(longValue);
            sb5.append('\n');
        } else if (t instanceof Float) {
            float floatValue = ((Float) t).floatValue();
            m30735a(str);
            StringBuilder sb6 = this.f41846a;
            sb6.append(floatValue);
            sb6.append('\n');
        } else if (t instanceof Double) {
            double doubleValue = ((Double) t).doubleValue();
            m30735a(str);
            StringBuilder sb7 = this.f41846a;
            sb7.append(doubleValue);
            sb7.append('\n');
        } else if (t instanceof String) {
            m30734a((String) t, str);
        } else if (t instanceof Map) {
            m30733a((Map) t, str);
        } else if (t instanceof List) {
            List list = (List) t;
            if (list == null) {
                m30735a(str);
                this.f41846a.append("null\t");
            } else {
                m30729a(list.toArray(), str);
            }
        } else if (t instanceof AbstractC12276k) {
            m30737a((AbstractC12276k) t, str);
        } else if (t instanceof byte[]) {
            m30730a((byte[]) t, str);
        } else if (t instanceof boolean[]) {
            m30736a((C12272h) ((boolean[]) t), str);
        } else {
            int i = 0;
            if (t instanceof short[]) {
                short[] sArr = (short[]) t;
                m30735a(str);
                if (sArr == null) {
                    this.f41846a.append("null\n");
                } else if (sArr.length == 0) {
                    StringBuilder sb8 = this.f41846a;
                    sb8.append(sArr.length);
                    sb8.append(", []\n");
                } else {
                    StringBuilder sb9 = this.f41846a;
                    sb9.append(sArr.length);
                    sb9.append(", [\n");
                    C12272h hVar = new C12272h(this.f41846a, this.f41847b + 1);
                    int length = sArr.length;
                    while (i < length) {
                        short s = sArr[i];
                        hVar.m30735a(null);
                        StringBuilder sb10 = hVar.f41846a;
                        sb10.append((int) s);
                        sb10.append('\n');
                        i++;
                    }
                    m30735a(null);
                    StringBuilder sb11 = this.f41846a;
                    sb11.append(']');
                    sb11.append('\n');
                }
            } else if (t instanceof int[]) {
                int[] iArr = (int[]) t;
                m30735a(str);
                if (iArr == null) {
                    this.f41846a.append("null\n");
                } else if (iArr.length == 0) {
                    StringBuilder sb12 = this.f41846a;
                    sb12.append(iArr.length);
                    sb12.append(", []\n");
                } else {
                    StringBuilder sb13 = this.f41846a;
                    sb13.append(iArr.length);
                    sb13.append(", [\n");
                    C12272h hVar2 = new C12272h(this.f41846a, this.f41847b + 1);
                    int length2 = iArr.length;
                    while (i < length2) {
                        int i2 = iArr[i];
                        hVar2.m30735a(null);
                        StringBuilder sb14 = hVar2.f41846a;
                        sb14.append(i2);
                        sb14.append('\n');
                        i++;
                    }
                    m30735a(null);
                    StringBuilder sb15 = this.f41846a;
                    sb15.append(']');
                    sb15.append('\n');
                }
            } else if (t instanceof long[]) {
                long[] jArr = (long[]) t;
                m30735a(str);
                if (jArr == null) {
                    this.f41846a.append("null\n");
                } else if (jArr.length == 0) {
                    StringBuilder sb16 = this.f41846a;
                    sb16.append(jArr.length);
                    sb16.append(", []\n");
                } else {
                    StringBuilder sb17 = this.f41846a;
                    sb17.append(jArr.length);
                    sb17.append(", [\n");
                    C12272h hVar3 = new C12272h(this.f41846a, this.f41847b + 1);
                    int length3 = jArr.length;
                    while (i < length3) {
                        long j = jArr[i];
                        hVar3.m30735a(null);
                        StringBuilder sb18 = hVar3.f41846a;
                        sb18.append(j);
                        sb18.append('\n');
                        i++;
                    }
                    m30735a(null);
                    StringBuilder sb19 = this.f41846a;
                    sb19.append(']');
                    sb19.append('\n');
                }
            } else if (t instanceof float[]) {
                float[] fArr = (float[]) t;
                m30735a(str);
                if (fArr == null) {
                    this.f41846a.append("null\n");
                } else if (fArr.length == 0) {
                    StringBuilder sb20 = this.f41846a;
                    sb20.append(fArr.length);
                    sb20.append(", []\n");
                } else {
                    StringBuilder sb21 = this.f41846a;
                    sb21.append(fArr.length);
                    sb21.append(", [\n");
                    C12272h hVar4 = new C12272h(this.f41846a, this.f41847b + 1);
                    int length4 = fArr.length;
                    while (i < length4) {
                        float f = fArr[i];
                        hVar4.m30735a(null);
                        StringBuilder sb22 = hVar4.f41846a;
                        sb22.append(f);
                        sb22.append('\n');
                        i++;
                    }
                    m30735a(null);
                    StringBuilder sb23 = this.f41846a;
                    sb23.append(']');
                    sb23.append('\n');
                }
            } else if (t instanceof double[]) {
                double[] dArr = (double[]) t;
                m30735a(str);
                if (dArr == null) {
                    this.f41846a.append("null\n");
                } else if (dArr.length == 0) {
                    StringBuilder sb24 = this.f41846a;
                    sb24.append(dArr.length);
                    sb24.append(", []\n");
                } else {
                    StringBuilder sb25 = this.f41846a;
                    sb25.append(dArr.length);
                    sb25.append(", [\n");
                    C12272h hVar5 = new C12272h(this.f41846a, this.f41847b + 1);
                    int length5 = dArr.length;
                    while (i < length5) {
                        double d = dArr[i];
                        hVar5.m30735a(null);
                        StringBuilder sb26 = hVar5.f41846a;
                        sb26.append(d);
                        sb26.append('\n');
                        i++;
                    }
                    m30735a(null);
                    StringBuilder sb27 = this.f41846a;
                    sb27.append(']');
                    sb27.append('\n');
                }
            } else if (t.getClass().isArray()) {
                m30729a((Object[]) t, str);
            } else {
                throw new C12266b("write object error: unsupport type.");
            }
        }
        return this;
    }

    /* renamed from: a */
    public final C12272h m30737a(AbstractC12276k kVar, String str) {
        m30735a(str);
        StringBuilder sb = this.f41846a;
        sb.append('{');
        sb.append('\n');
        if (kVar == null) {
            StringBuilder sb2 = this.f41846a;
            sb2.append('\t');
            sb2.append(Constants.f8361n);
        } else {
            kVar.mo30683a(this.f41846a, this.f41847b + 1);
        }
        m30735a(null);
        StringBuilder sb3 = this.f41846a;
        sb3.append('}');
        sb3.append('\n');
        return this;
    }
}
