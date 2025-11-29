package com.tencent.beacon.pack;

import com.flurry.android.Constants;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.tencent.beacon.pack.a */
/* loaded from: classes2.dex */
public final class JceInputStream {

    /* renamed from: a */
    public ByteBuffer f10176a;

    /* renamed from: b */
    public String f10177b = "GBK";

    /* compiled from: JceInputStream.java */
    /* renamed from: com.tencent.beacon.pack.a$a */
    /* loaded from: classes2.dex */
    public static class C3307a {

        /* renamed from: a */
        public byte f10178a;

        /* renamed from: b */
        public int f10179b;
    }

    public JceInputStream() {
    }

    /* renamed from: b */
    private int m12574b(C3307a aVar) {
        return m12593a(aVar, this.f10176a.duplicate());
    }

    /* renamed from: a */
    public void m12585a(byte[] bArr) {
        this.f10176a = ByteBuffer.wrap(bArr);
    }

    /* renamed from: a */
    public static int m12593a(C3307a aVar, ByteBuffer byteBuffer) {
        byte b = byteBuffer.get();
        aVar.f10178a = (byte) (b & 15);
        aVar.f10179b = (b & 240) >> 4;
        if (aVar.f10179b != 15) {
            return 1;
        }
        aVar.f10179b = byteBuffer.get() & Constants.UNKNOWN;
        return 2;
    }

    /* renamed from: b */
    private void m12575b(int i) {
        ByteBuffer byteBuffer = this.f10176a;
        byteBuffer.position(byteBuffer.position() + i);
    }

    public JceInputStream(byte[] bArr) {
        this.f10176a = ByteBuffer.wrap(bArr);
    }

    /* renamed from: b */
    private void m12576b() {
        C3307a aVar = new C3307a();
        m12594a(aVar);
        m12603a(aVar.f10178a);
    }

    public JceInputStream(byte[] bArr, int i) {
        this.f10176a = ByteBuffer.wrap(bArr);
        this.f10176a.position(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private <T> T[] m12573b(T t, int i, boolean z) {
        if (m12599a(i)) {
            C3307a aVar = new C3307a();
            m12594a(aVar);
            if (aVar.f10178a == 9) {
                int a = m12598a(0, 0, true);
                if (a >= 0) {
                    T[] tArr = (T[]) ((Object[]) Array.newInstance(t.getClass(), a));
                    for (int i2 = 0; i2 < a; i2++) {
                        tArr[i2] = m12592a((JceInputStream) t, 0, true);
                    }
                    return tArr;
                }
                throw new RuntimeException("size invalid: " + a);
            }
            throw new RuntimeException("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    /* renamed from: a */
    public void m12594a(C3307a aVar) {
        m12593a(aVar, this.f10176a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
        if (r6 != r1.f10179b) goto L_?;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0019, code lost:
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
        return false;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m12599a(int r6) {
        /*
            r5 = this;
            r0 = 0
            com.tencent.beacon.pack.a$a r1 = new com.tencent.beacon.pack.a$a     // Catch: BufferUnderflowException | RuntimeException -> 0x0024
            r1.<init>()     // Catch: BufferUnderflowException | RuntimeException -> 0x0024
        L_0x0006:
            int r2 = r5.m12574b(r1)     // Catch: BufferUnderflowException | RuntimeException -> 0x0024
            byte r3 = r1.f10178a     // Catch: BufferUnderflowException | RuntimeException -> 0x0024
            r4 = 11
            if (r3 != r4) goto L_0x0011
            return r0
        L_0x0011:
            int r3 = r1.f10179b     // Catch: BufferUnderflowException | RuntimeException -> 0x0024
            if (r6 > r3) goto L_0x001b
            int r1 = r1.f10179b     // Catch: BufferUnderflowException | RuntimeException -> 0x0024
            if (r6 != r1) goto L_0x001a
            r0 = 1
        L_0x001a:
            return r0
        L_0x001b:
            r5.m12575b(r2)     // Catch: BufferUnderflowException | RuntimeException -> 0x0024
            byte r2 = r1.f10178a     // Catch: BufferUnderflowException | RuntimeException -> 0x0024
            r5.m12603a(r2)     // Catch: BufferUnderflowException | RuntimeException -> 0x0024
            goto L_0x0006
        L_0x0024:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.beacon.pack.JceInputStream.m12599a(int):boolean");
    }

    /* renamed from: a */
    public void m12604a() {
        C3307a aVar = new C3307a();
        do {
            m12594a(aVar);
            m12603a(aVar.f10178a);
        } while (aVar.f10178a != 11);
    }

    /* renamed from: a */
    private void m12603a(byte b) {
        int i = 0;
        switch (b) {
            case 0:
                m12575b(1);
                return;
            case 1:
                m12575b(2);
                return;
            case 2:
                m12575b(4);
                return;
            case 3:
                m12575b(8);
                return;
            case 4:
                m12575b(4);
                return;
            case 5:
                m12575b(8);
                return;
            case 6:
                int i2 = this.f10176a.get();
                if (i2 < 0) {
                    i2 += 256;
                }
                m12575b(i2);
                return;
            case 7:
                m12575b(this.f10176a.getInt());
                return;
            case 8:
                int a = m12598a(0, 0, true);
                while (i < a * 2) {
                    m12576b();
                    i++;
                }
                return;
            case 9:
                int a2 = m12598a(0, 0, true);
                while (i < a2) {
                    m12576b();
                    i++;
                }
                return;
            case 10:
                m12604a();
                return;
            case 11:
            case 12:
                return;
            case 13:
                C3307a aVar = new C3307a();
                m12594a(aVar);
                if (aVar.f10178a == 0) {
                    m12575b(m12598a(0, 0, true));
                    return;
                }
                throw new RuntimeException("skipField with invalid type, type value: " + ((int) b) + ", " + ((int) aVar.f10178a));
            default:
                throw new RuntimeException("invalid type.");
        }
    }

    /* renamed from: a */
    public boolean m12586a(boolean z, int i, boolean z2) {
        return m12602a((byte) 0, i, z2) != 0;
    }

    /* renamed from: a */
    public byte m12602a(byte b, int i, boolean z) {
        if (m12599a(i)) {
            C3307a aVar = new C3307a();
            m12594a(aVar);
            byte b2 = aVar.f10178a;
            if (b2 == 0) {
                return this.f10176a.get();
            }
            if (b2 == 12) {
                return (byte) 0;
            }
            throw new RuntimeException("type mismatch.");
        } else if (!z) {
            return b;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    /* renamed from: a */
    public short m12587a(short s, int i, boolean z) {
        if (m12599a(i)) {
            C3307a aVar = new C3307a();
            m12594a(aVar);
            byte b = aVar.f10178a;
            if (b == 0) {
                return this.f10176a.get();
            }
            if (b == 1) {
                return this.f10176a.getShort();
            }
            if (b == 12) {
                return (short) 0;
            }
            throw new RuntimeException("type mismatch.");
        } else if (!z) {
            return s;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    /* renamed from: a */
    public int m12598a(int i, int i2, boolean z) {
        if (m12599a(i2)) {
            C3307a aVar = new C3307a();
            m12594a(aVar);
            byte b = aVar.f10178a;
            if (b == 0) {
                return this.f10176a.get();
            }
            if (b == 1) {
                return this.f10176a.getShort();
            }
            if (b == 2) {
                return this.f10176a.getInt();
            }
            if (b == 12) {
                return 0;
            }
            throw new RuntimeException("type mismatch.");
        } else if (!z) {
            return i;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    /* renamed from: a */
    public long m12596a(long j, int i, boolean z) {
        int i2;
        if (m12599a(i)) {
            C3307a aVar = new C3307a();
            m12594a(aVar);
            byte b = aVar.f10178a;
            if (b == 12) {
                return 0L;
            }
            if (b == 0) {
                i2 = this.f10176a.get();
            } else if (b == 1) {
                i2 = this.f10176a.getShort();
            } else if (b == 2) {
                i2 = this.f10176a.getInt();
            } else if (b == 3) {
                return this.f10176a.getLong();
            } else {
                throw new RuntimeException("type mismatch.");
            }
            return i2;
        } else if (!z) {
            return j;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    /* renamed from: a */
    public float m12600a(float f, int i, boolean z) {
        if (m12599a(i)) {
            C3307a aVar = new C3307a();
            m12594a(aVar);
            byte b = aVar.f10178a;
            if (b == 4) {
                return this.f10176a.getFloat();
            }
            if (b == 12) {
                return 0.0f;
            }
            throw new RuntimeException("type mismatch.");
        } else if (!z) {
            return f;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    /* renamed from: a */
    public double m12601a(double d, int i, boolean z) {
        if (m12599a(i)) {
            C3307a aVar = new C3307a();
            m12594a(aVar);
            byte b = aVar.f10178a;
            if (b == 4) {
                return this.f10176a.getFloat();
            }
            if (b == 5) {
                return this.f10176a.getDouble();
            }
            if (b == 12) {
                return 0.0d;
            }
            throw new RuntimeException("type mismatch.");
        } else if (!z) {
            return d;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    /* renamed from: a */
    public String m12597a(int i, boolean z) {
        if (m12599a(i)) {
            C3307a aVar = new C3307a();
            m12594a(aVar);
            byte b = aVar.f10178a;
            if (b == 6) {
                int i2 = this.f10176a.get();
                if (i2 < 0) {
                    i2 += 256;
                }
                byte[] bArr = new byte[i2];
                this.f10176a.get(bArr);
                try {
                    return new String(bArr, this.f10177b);
                } catch (UnsupportedEncodingException unused) {
                    return new String(bArr, Charset.forName("UTF-8"));
                }
            } else if (b == 7) {
                int i3 = this.f10176a.getInt();
                if (i3 > 104857600 || i3 < 0 || i3 > this.f10176a.capacity()) {
                    throw new RuntimeException("String too long: " + i3);
                }
                byte[] bArr2 = new byte[i3];
                this.f10176a.get(bArr2);
                try {
                    return new String(bArr2, this.f10177b);
                } catch (UnsupportedEncodingException unused2) {
                    return new String(bArr2, Charset.forName("UTF-8"));
                }
            } else {
                throw new RuntimeException("type mismatch.");
            }
        } else if (!z) {
            return null;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    /* renamed from: a */
    public <K, V> HashMap<K, V> m12589a(Map<K, V> map, int i, boolean z) {
        return (HashMap) m12588a(new HashMap(), map, i, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private <K, V> Map<K, V> m12588a(Map<K, V> map, Map<K, V> map2, int i, boolean z) {
        if (map2 == null || map2.isEmpty()) {
            return new HashMap();
        }
        Map.Entry<K, V> next = map2.entrySet().iterator().next();
        K key = next.getKey();
        V value = next.getValue();
        if (m12599a(i)) {
            C3307a aVar = new C3307a();
            m12594a(aVar);
            if (aVar.f10178a == 8) {
                int a = m12598a(0, 0, true);
                if (a >= 0) {
                    for (int i2 = 0; i2 < a; i2++) {
                        map.put(m12592a((JceInputStream) key, 0, true), m12592a((JceInputStream) value, 1, true));
                    }
                } else {
                    throw new RuntimeException("size invalid: " + a);
                }
            } else {
                throw new RuntimeException("type mismatch.");
            }
        } else if (z) {
            throw new RuntimeException("require field not exist.");
        }
        return map;
    }

    /* renamed from: a */
    public boolean[] m12577a(boolean[] zArr, int i, boolean z) {
        if (m12599a(i)) {
            C3307a aVar = new C3307a();
            m12594a(aVar);
            if (aVar.f10178a == 9) {
                int a = m12598a(0, 0, true);
                if (a >= 0) {
                    boolean[] zArr2 = new boolean[a];
                    for (int i2 = 0; i2 < a; i2++) {
                        zArr2[i2] = m12586a(zArr2[0], 0, true);
                    }
                    return zArr2;
                }
                throw new RuntimeException("size invalid: " + a);
            }
            throw new RuntimeException("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    /* renamed from: a */
    public byte[] m12584a(byte[] bArr, int i, boolean z) {
        if (m12599a(i)) {
            C3307a aVar = new C3307a();
            m12594a(aVar);
            byte b = aVar.f10178a;
            if (b == 9) {
                int a = m12598a(0, 0, true);
                if (a < 0 || a > this.f10176a.capacity()) {
                    throw new RuntimeException("size invalid: " + a);
                }
                byte[] bArr2 = new byte[a];
                for (int i2 = 0; i2 < a; i2++) {
                    bArr2[i2] = m12602a(bArr2[0], 0, true);
                }
                return bArr2;
            } else if (b == 13) {
                C3307a aVar2 = new C3307a();
                m12594a(aVar2);
                if (aVar2.f10178a == 0) {
                    int a2 = m12598a(0, 0, true);
                    if (a2 < 0 || a2 > this.f10176a.capacity()) {
                        throw new RuntimeException("invalid size, tag: " + i + ", type: " + ((int) aVar.f10178a) + ", " + ((int) aVar2.f10178a) + ", size: " + a2);
                    }
                    byte[] bArr3 = new byte[a2];
                    this.f10176a.get(bArr3);
                    return bArr3;
                }
                throw new RuntimeException("type mismatch, tag: " + i + ", type: " + ((int) aVar.f10178a) + ", " + ((int) aVar2.f10178a));
            } else {
                throw new RuntimeException("type mismatch.");
            }
        } else if (!z) {
            return null;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    /* renamed from: a */
    public short[] m12578a(short[] sArr, int i, boolean z) {
        if (m12599a(i)) {
            C3307a aVar = new C3307a();
            m12594a(aVar);
            if (aVar.f10178a == 9) {
                int a = m12598a(0, 0, true);
                if (a >= 0) {
                    short[] sArr2 = new short[a];
                    for (int i2 = 0; i2 < a; i2++) {
                        sArr2[i2] = m12587a(sArr2[0], 0, true);
                    }
                    return sArr2;
                }
                throw new RuntimeException("size invalid: " + a);
            }
            throw new RuntimeException("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    /* renamed from: a */
    public int[] m12581a(int[] iArr, int i, boolean z) {
        if (m12599a(i)) {
            C3307a aVar = new C3307a();
            m12594a(aVar);
            if (aVar.f10178a == 9) {
                int a = m12598a(0, 0, true);
                if (a >= 0) {
                    int[] iArr2 = new int[a];
                    for (int i2 = 0; i2 < a; i2++) {
                        iArr2[i2] = m12598a(iArr2[0], 0, true);
                    }
                    return iArr2;
                }
                throw new RuntimeException("size invalid: " + a);
            }
            throw new RuntimeException("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    /* renamed from: a */
    public long[] m12580a(long[] jArr, int i, boolean z) {
        if (m12599a(i)) {
            C3307a aVar = new C3307a();
            m12594a(aVar);
            if (aVar.f10178a == 9) {
                int a = m12598a(0, 0, true);
                if (a >= 0) {
                    long[] jArr2 = new long[a];
                    for (int i2 = 0; i2 < a; i2++) {
                        jArr2[i2] = m12596a(jArr2[0], 0, true);
                    }
                    return jArr2;
                }
                throw new RuntimeException("size invalid: " + a);
            }
            throw new RuntimeException("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    /* renamed from: a */
    public float[] m12582a(float[] fArr, int i, boolean z) {
        if (m12599a(i)) {
            C3307a aVar = new C3307a();
            m12594a(aVar);
            if (aVar.f10178a == 9) {
                int a = m12598a(0, 0, true);
                if (a >= 0) {
                    float[] fArr2 = new float[a];
                    for (int i2 = 0; i2 < a; i2++) {
                        fArr2[i2] = m12600a(fArr2[0], 0, true);
                    }
                    return fArr2;
                }
                throw new RuntimeException("size invalid: " + a);
            }
            throw new RuntimeException("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    /* renamed from: a */
    public double[] m12583a(double[] dArr, int i, boolean z) {
        if (m12599a(i)) {
            C3307a aVar = new C3307a();
            m12594a(aVar);
            if (aVar.f10178a == 9) {
                int a = m12598a(0, 0, true);
                if (a >= 0) {
                    double[] dArr2 = new double[a];
                    for (int i2 = 0; i2 < a; i2++) {
                        dArr2[i2] = m12601a(dArr2[0], 0, true);
                    }
                    return dArr2;
                }
                throw new RuntimeException("size invalid: " + a);
            }
            throw new RuntimeException("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    /* renamed from: a */
    public <T> T[] m12579a(T[] tArr, int i, boolean z) {
        if (tArr != null && tArr.length != 0) {
            return (T[]) m12573b(tArr[0], i, z);
        }
        throw new RuntimeException("unable to get type of key and value.");
    }

    /* renamed from: a */
    public <T> List<T> m12590a(List<T> list, int i, boolean z) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        Object[] b = m12573b(list.get(0), i, z);
        if (b == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : b) {
            arrayList.add(obj);
        }
        return arrayList;
    }

    /* renamed from: a */
    public JceStruct m12595a(JceStruct jceStruct, int i, boolean z) {
        if (m12599a(i)) {
            try {
                JceStruct jceStruct2 = (JceStruct) jceStruct.getClass().newInstance();
                C3307a aVar = new C3307a();
                m12594a(aVar);
                if (aVar.f10178a == 10) {
                    jceStruct2.readFrom(this);
                    m12604a();
                    return jceStruct2;
                }
                throw new RuntimeException("type mismatch.");
            } catch (Exception e) {
                throw new RuntimeException(e.getMessage());
            }
        } else if (!z) {
            return null;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public <T> Object m12592a(T t, int i, boolean z) {
        if (t instanceof Byte) {
            return Byte.valueOf(m12602a((byte) 0, i, z));
        }
        if (t instanceof Boolean) {
            return Boolean.valueOf(m12586a(false, i, z));
        }
        if (t instanceof Short) {
            return Short.valueOf(m12587a((short) 0, i, z));
        }
        if (t instanceof Integer) {
            return Integer.valueOf(m12598a(0, i, z));
        }
        if (t instanceof Long) {
            return Long.valueOf(m12596a(0L, i, z));
        }
        if (t instanceof Float) {
            return Float.valueOf(m12600a(0.0f, i, z));
        }
        if (t instanceof Double) {
            return Double.valueOf(m12601a(0.0d, i, z));
        }
        if (t instanceof String) {
            return m12597a(i, z);
        }
        if (t instanceof Map) {
            return m12589a((Map) t, i, z);
        }
        if (t instanceof List) {
            return m12590a((List) t, i, z);
        }
        if (t instanceof JceStruct) {
            return m12595a((JceStruct) t, i, z);
        }
        if (!t.getClass().isArray()) {
            throw new RuntimeException("read object error: unsupport type.");
        } else if ((t instanceof byte[]) || (t instanceof Byte[])) {
            return m12584a((byte[]) null, i, z);
        } else {
            if (t instanceof boolean[]) {
                return m12577a((boolean[]) null, i, z);
            }
            if (t instanceof short[]) {
                return m12578a((short[]) null, i, z);
            }
            if (t instanceof int[]) {
                return m12581a((int[]) null, i, z);
            }
            if (t instanceof long[]) {
                return m12580a((long[]) null, i, z);
            }
            if (t instanceof float[]) {
                return m12582a((float[]) null, i, z);
            }
            if (t instanceof double[]) {
                return m12583a((double[]) null, i, z);
            }
            return m12579a((Object[]) t, i, z);
        }
    }

    /* renamed from: a */
    public int m12591a(String str) {
        this.f10177b = str;
        return 0;
    }
}
