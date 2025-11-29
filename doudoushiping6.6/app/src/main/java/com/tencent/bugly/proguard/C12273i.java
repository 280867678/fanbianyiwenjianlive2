package com.tencent.bugly.proguard;

import com.umeng.commonsdk.proguard.C16075n;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.tencent.bugly.proguard.i */
/* loaded from: classes5.dex */
public final class C12273i {

    /* renamed from: a */
    private ByteBuffer f41848a;

    /* renamed from: b */
    private String f41849b = "GBK";

    /* renamed from: com.tencent.bugly.proguard.i$a */
    /* loaded from: classes5.dex */
    public static class C12274a {

        /* renamed from: a */
        public byte f41850a;

        /* renamed from: b */
        public int f41851b;
    }

    public C12273i() {
    }

    public C12273i(byte[] bArr) {
        this.f41848a = ByteBuffer.wrap(bArr);
    }

    public C12273i(byte[] bArr, int i) {
        this.f41848a = ByteBuffer.wrap(bArr);
        this.f41848a.position(4);
    }

    /* renamed from: a */
    public final void m30712a(byte[] bArr) {
        ByteBuffer byteBuffer = this.f41848a;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        this.f41848a = ByteBuffer.wrap(bArr);
    }

    /* renamed from: a */
    private static int m30719a(C12274a aVar, ByteBuffer byteBuffer) {
        byte b = byteBuffer.get();
        aVar.f41850a = (byte) (b & C16075n.f50006m);
        aVar.f41851b = (b & 240) >> 4;
        if (aVar.f41851b != 15) {
            return 1;
        }
        aVar.f41851b = byteBuffer.get();
        return 2;
    }

    /* renamed from: a */
    private boolean m30723a(int i) {
        C12274a aVar;
        try {
            aVar = new C12274a();
            while (true) {
                int a = m30719a(aVar, this.f41848a.duplicate());
                if (i <= aVar.f41851b || aVar.f41850a == 11) {
                    break;
                }
                this.f41848a.position(this.f41848a.position() + a);
                m30727a(aVar.f41850a);
            }
        } catch (C12271g | BufferUnderflowException unused) {
        }
        return i == aVar.f41851b;
    }

    /* renamed from: a */
    private void m30728a() {
        C12274a aVar = new C12274a();
        do {
            m30719a(aVar, this.f41848a);
            m30727a(aVar.f41850a);
        } while (aVar.f41850a != 11);
    }

    /* renamed from: a */
    private void m30727a(byte b) {
        int i = 0;
        switch (b) {
            case 0:
                ByteBuffer byteBuffer = this.f41848a;
                byteBuffer.position(byteBuffer.position() + 1);
                return;
            case 1:
                ByteBuffer byteBuffer2 = this.f41848a;
                byteBuffer2.position(byteBuffer2.position() + 2);
                return;
            case 2:
                ByteBuffer byteBuffer3 = this.f41848a;
                byteBuffer3.position(byteBuffer3.position() + 4);
                return;
            case 3:
                ByteBuffer byteBuffer4 = this.f41848a;
                byteBuffer4.position(byteBuffer4.position() + 8);
                return;
            case 4:
                ByteBuffer byteBuffer5 = this.f41848a;
                byteBuffer5.position(byteBuffer5.position() + 4);
                return;
            case 5:
                ByteBuffer byteBuffer6 = this.f41848a;
                byteBuffer6.position(byteBuffer6.position() + 8);
                return;
            case 6:
                int i2 = this.f41848a.get();
                if (i2 < 0) {
                    i2 += 256;
                }
                ByteBuffer byteBuffer7 = this.f41848a;
                byteBuffer7.position(byteBuffer7.position() + i2);
                return;
            case 7:
                int i3 = this.f41848a.getInt();
                ByteBuffer byteBuffer8 = this.f41848a;
                byteBuffer8.position(byteBuffer8.position() + i3);
                return;
            case 8:
                int a = m30722a(0, 0, true);
                while (i < (a << 1)) {
                    C12274a aVar = new C12274a();
                    m30719a(aVar, this.f41848a);
                    m30727a(aVar.f41850a);
                    i++;
                }
                return;
            case 9:
                int a2 = m30722a(0, 0, true);
                while (i < a2) {
                    C12274a aVar2 = new C12274a();
                    m30719a(aVar2, this.f41848a);
                    m30727a(aVar2.f41850a);
                    i++;
                }
                return;
            case 10:
                m30728a();
                return;
            case 11:
            case 12:
                return;
            case 13:
                C12274a aVar3 = new C12274a();
                m30719a(aVar3, this.f41848a);
                if (aVar3.f41850a == 0) {
                    int a3 = m30722a(0, 0, true);
                    ByteBuffer byteBuffer9 = this.f41848a;
                    byteBuffer9.position(byteBuffer9.position() + a3);
                    return;
                }
                throw new C12271g("skipField with invalid type, type value: " + ((int) b) + ", " + ((int) aVar3.f41850a));
            default:
                throw new C12271g("invalid type.");
        }
    }

    /* renamed from: a */
    public final boolean m30721a(int i, boolean z) {
        return m30726a((byte) 0, i, z) != 0;
    }

    /* renamed from: a */
    public final byte m30726a(byte b, int i, boolean z) {
        if (m30723a(i)) {
            C12274a aVar = new C12274a();
            m30719a(aVar, this.f41848a);
            byte b2 = aVar.f41850a;
            if (b2 == 0) {
                return this.f41848a.get();
            }
            if (b2 == 12) {
                return (byte) 0;
            }
            throw new C12271g("type mismatch.");
        } else if (!z) {
            return b;
        } else {
            throw new C12271g("require field not exist.");
        }
    }

    /* renamed from: a */
    public final short m30713a(short s, int i, boolean z) {
        if (m30723a(i)) {
            C12274a aVar = new C12274a();
            m30719a(aVar, this.f41848a);
            byte b = aVar.f41850a;
            if (b == 0) {
                return this.f41848a.get();
            }
            if (b == 1) {
                return this.f41848a.getShort();
            }
            if (b == 12) {
                return (short) 0;
            }
            throw new C12271g("type mismatch.");
        } else if (!z) {
            return s;
        } else {
            throw new C12271g("require field not exist.");
        }
    }

    /* renamed from: a */
    public final int m30722a(int i, int i2, boolean z) {
        if (m30723a(i2)) {
            C12274a aVar = new C12274a();
            m30719a(aVar, this.f41848a);
            byte b = aVar.f41850a;
            if (b == 0) {
                return this.f41848a.get();
            }
            if (b == 1) {
                return this.f41848a.getShort();
            }
            if (b == 2) {
                return this.f41848a.getInt();
            }
            if (b == 12) {
                return 0;
            }
            throw new C12271g("type mismatch.");
        } else if (!z) {
            return i;
        } else {
            throw new C12271g("require field not exist.");
        }
    }

    /* renamed from: a */
    public final long m30720a(long j, int i, boolean z) {
        int i2;
        if (m30723a(i)) {
            C12274a aVar = new C12274a();
            m30719a(aVar, this.f41848a);
            byte b = aVar.f41850a;
            if (b == 0) {
                i2 = this.f41848a.get();
            } else if (b == 1) {
                i2 = this.f41848a.getShort();
            } else if (b == 2) {
                i2 = this.f41848a.getInt();
            } else if (b == 3) {
                return this.f41848a.getLong();
            } else {
                if (b == 12) {
                    return 0L;
                }
                throw new C12271g("type mismatch.");
            }
            return i2;
        } else if (!z) {
            return j;
        } else {
            throw new C12271g("require field not exist.");
        }
    }

    /* renamed from: a */
    private float m30724a(float f, int i, boolean z) {
        if (m30723a(i)) {
            C12274a aVar = new C12274a();
            m30719a(aVar, this.f41848a);
            byte b = aVar.f41850a;
            if (b == 4) {
                return this.f41848a.getFloat();
            }
            if (b == 12) {
                return 0.0f;
            }
            throw new C12271g("type mismatch.");
        } else if (!z) {
            return f;
        } else {
            throw new C12271g("require field not exist.");
        }
    }

    /* renamed from: a */
    private double m30725a(double d, int i, boolean z) {
        if (m30723a(i)) {
            C12274a aVar = new C12274a();
            m30719a(aVar, this.f41848a);
            byte b = aVar.f41850a;
            if (b == 4) {
                return this.f41848a.getFloat();
            }
            if (b == 5) {
                return this.f41848a.getDouble();
            }
            if (b == 12) {
                return 0.0d;
            }
            throw new C12271g("type mismatch.");
        } else if (!z) {
            return d;
        } else {
            throw new C12271g("require field not exist.");
        }
    }

    /* renamed from: b */
    public final String m30710b(int i, boolean z) {
        if (m30723a(i)) {
            C12274a aVar = new C12274a();
            m30719a(aVar, this.f41848a);
            byte b = aVar.f41850a;
            if (b == 6) {
                int i2 = this.f41848a.get();
                if (i2 < 0) {
                    i2 += 256;
                }
                byte[] bArr = new byte[i2];
                this.f41848a.get(bArr);
                try {
                    return new String(bArr, this.f41849b);
                } catch (UnsupportedEncodingException unused) {
                    return new String(bArr);
                }
            } else if (b == 7) {
                int i3 = this.f41848a.getInt();
                if (i3 > 104857600 || i3 < 0) {
                    throw new C12271g("String too long: " + i3);
                }
                byte[] bArr2 = new byte[i3];
                this.f41848a.get(bArr2);
                try {
                    return new String(bArr2, this.f41849b);
                } catch (UnsupportedEncodingException unused2) {
                    return new String(bArr2);
                }
            } else {
                throw new C12271g("type mismatch.");
            }
        } else if (!z) {
            return null;
        } else {
            throw new C12271g("require field not exist.");
        }
    }

    /* renamed from: a */
    public final <K, V> HashMap<K, V> m30715a(Map<K, V> map, int i, boolean z) {
        return (HashMap) m30714a(new HashMap(), map, i, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private <K, V> Map<K, V> m30714a(Map<K, V> map, Map<K, V> map2, int i, boolean z) {
        if (map2 == null || map2.isEmpty()) {
            return new HashMap();
        }
        Map.Entry<K, V> next = map2.entrySet().iterator().next();
        K key = next.getKey();
        V value = next.getValue();
        if (m30723a(i)) {
            C12274a aVar = new C12274a();
            m30719a(aVar, this.f41848a);
            if (aVar.f41850a == 8) {
                int a = m30722a(0, 0, true);
                if (a >= 0) {
                    for (int i2 = 0; i2 < a; i2++) {
                        map.put(m30717a((C12273i) key, 0, true), m30717a((C12273i) value, 1, true));
                    }
                } else {
                    throw new C12271g("size invalid: " + a);
                }
            } else {
                throw new C12271g("type mismatch.");
            }
        } else if (z) {
            throw new C12271g("require field not exist.");
        }
        return map;
    }

    /* renamed from: d */
    private boolean[] m30707d(int i, boolean z) {
        if (m30723a(i)) {
            C12274a aVar = new C12274a();
            m30719a(aVar, this.f41848a);
            if (aVar.f41850a == 9) {
                int a = m30722a(0, 0, true);
                if (a >= 0) {
                    boolean[] zArr = new boolean[a];
                    for (int i2 = 0; i2 < a; i2++) {
                        zArr[i2] = m30726a((byte) 0, 0, true) != 0;
                    }
                    return zArr;
                }
                throw new C12271g("size invalid: " + a);
            }
            throw new C12271g("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new C12271g("require field not exist.");
        }
    }

    /* renamed from: c */
    public final byte[] m30708c(int i, boolean z) {
        if (m30723a(i)) {
            C12274a aVar = new C12274a();
            m30719a(aVar, this.f41848a);
            byte b = aVar.f41850a;
            if (b == 9) {
                int a = m30722a(0, 0, true);
                if (a >= 0) {
                    byte[] bArr = new byte[a];
                    for (int i2 = 0; i2 < a; i2++) {
                        bArr[i2] = m30726a(bArr[0], 0, true);
                    }
                    return bArr;
                }
                throw new C12271g("size invalid: " + a);
            } else if (b == 13) {
                C12274a aVar2 = new C12274a();
                m30719a(aVar2, this.f41848a);
                if (aVar2.f41850a == 0) {
                    int a2 = m30722a(0, 0, true);
                    if (a2 >= 0) {
                        byte[] bArr2 = new byte[a2];
                        this.f41848a.get(bArr2);
                        return bArr2;
                    }
                    throw new C12271g("invalid size, tag: " + i + ", type: " + ((int) aVar.f41850a) + ", " + ((int) aVar2.f41850a) + ", size: " + a2);
                }
                throw new C12271g("type mismatch, tag: " + i + ", type: " + ((int) aVar.f41850a) + ", " + ((int) aVar2.f41850a));
            } else {
                throw new C12271g("type mismatch.");
            }
        } else if (!z) {
            return null;
        } else {
            throw new C12271g("require field not exist.");
        }
    }

    /* renamed from: e */
    private short[] m30706e(int i, boolean z) {
        if (m30723a(i)) {
            C12274a aVar = new C12274a();
            m30719a(aVar, this.f41848a);
            if (aVar.f41850a == 9) {
                int a = m30722a(0, 0, true);
                if (a >= 0) {
                    short[] sArr = new short[a];
                    for (int i2 = 0; i2 < a; i2++) {
                        sArr[i2] = m30713a(sArr[0], 0, true);
                    }
                    return sArr;
                }
                throw new C12271g("size invalid: " + a);
            }
            throw new C12271g("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new C12271g("require field not exist.");
        }
    }

    /* renamed from: f */
    private int[] m30705f(int i, boolean z) {
        if (m30723a(i)) {
            C12274a aVar = new C12274a();
            m30719a(aVar, this.f41848a);
            if (aVar.f41850a == 9) {
                int a = m30722a(0, 0, true);
                if (a >= 0) {
                    int[] iArr = new int[a];
                    for (int i2 = 0; i2 < a; i2++) {
                        iArr[i2] = m30722a(iArr[0], 0, true);
                    }
                    return iArr;
                }
                throw new C12271g("size invalid: " + a);
            }
            throw new C12271g("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new C12271g("require field not exist.");
        }
    }

    /* renamed from: g */
    private long[] m30704g(int i, boolean z) {
        if (m30723a(i)) {
            C12274a aVar = new C12274a();
            m30719a(aVar, this.f41848a);
            if (aVar.f41850a == 9) {
                int a = m30722a(0, 0, true);
                if (a >= 0) {
                    long[] jArr = new long[a];
                    for (int i2 = 0; i2 < a; i2++) {
                        jArr[i2] = m30720a(jArr[0], 0, true);
                    }
                    return jArr;
                }
                throw new C12271g("size invalid: " + a);
            }
            throw new C12271g("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new C12271g("require field not exist.");
        }
    }

    /* renamed from: h */
    private float[] m30703h(int i, boolean z) {
        if (m30723a(i)) {
            C12274a aVar = new C12274a();
            m30719a(aVar, this.f41848a);
            if (aVar.f41850a == 9) {
                int a = m30722a(0, 0, true);
                if (a >= 0) {
                    float[] fArr = new float[a];
                    for (int i2 = 0; i2 < a; i2++) {
                        fArr[i2] = m30724a(fArr[0], 0, true);
                    }
                    return fArr;
                }
                throw new C12271g("size invalid: " + a);
            }
            throw new C12271g("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new C12271g("require field not exist.");
        }
    }

    /* renamed from: i */
    private double[] m30702i(int i, boolean z) {
        if (m30723a(i)) {
            C12274a aVar = new C12274a();
            m30719a(aVar, this.f41848a);
            if (aVar.f41850a == 9) {
                int a = m30722a(0, 0, true);
                if (a >= 0) {
                    double[] dArr = new double[a];
                    for (int i2 = 0; i2 < a; i2++) {
                        dArr[i2] = m30725a(dArr[0], 0, true);
                    }
                    return dArr;
                }
                throw new C12271g("size invalid: " + a);
            }
            throw new C12271g("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new C12271g("require field not exist.");
        }
    }

    /* renamed from: a */
    private <T> T[] m30711a(T[] tArr, int i, boolean z) {
        if (tArr != null && tArr.length != 0) {
            return (T[]) m30709b(tArr[0], i, z);
        }
        throw new C12271g("unable to get type of key and value.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private <T> T[] m30709b(T t, int i, boolean z) {
        if (m30723a(i)) {
            C12274a aVar = new C12274a();
            m30719a(aVar, this.f41848a);
            if (aVar.f41850a == 9) {
                int a = m30722a(0, 0, true);
                if (a >= 0) {
                    T[] tArr = (T[]) ((Object[]) Array.newInstance(t.getClass(), a));
                    for (int i2 = 0; i2 < a; i2++) {
                        tArr[i2] = m30717a((C12273i) t, 0, true);
                    }
                    return tArr;
                }
                throw new C12271g("size invalid: " + a);
            }
            throw new C12271g("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new C12271g("require field not exist.");
        }
    }

    /* renamed from: a */
    public final AbstractC12276k m30718a(AbstractC12276k kVar, int i, boolean z) {
        if (m30723a(i)) {
            try {
                AbstractC12276k kVar2 = (AbstractC12276k) kVar.getClass().newInstance();
                C12274a aVar = new C12274a();
                m30719a(aVar, this.f41848a);
                if (aVar.f41850a == 10) {
                    kVar2.mo30685a(this);
                    m30728a();
                    return kVar2;
                }
                throw new C12271g("type mismatch.");
            } catch (Exception e) {
                throw new C12271g(e.getMessage());
            }
        } else if (!z) {
            return null;
        } else {
            throw new C12271g("require field not exist.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final <T> Object m30717a(T t, int i, boolean z) {
        boolean z2 = false;
        if (t instanceof Byte) {
            return Byte.valueOf(m30726a((byte) 0, i, z));
        }
        if (t instanceof Boolean) {
            if (m30726a((byte) 0, i, z) != 0) {
                z2 = true;
            }
            return Boolean.valueOf(z2);
        } else if (t instanceof Short) {
            return Short.valueOf(m30713a((short) 0, i, z));
        } else {
            if (t instanceof Integer) {
                return Integer.valueOf(m30722a(0, i, z));
            }
            if (t instanceof Long) {
                return Long.valueOf(m30720a(0L, i, z));
            }
            if (t instanceof Float) {
                return Float.valueOf(m30724a(0.0f, i, z));
            }
            if (t instanceof Double) {
                return Double.valueOf(m30725a(0.0d, i, z));
            }
            if (t instanceof String) {
                return String.valueOf(m30710b(i, z));
            }
            if (t instanceof Map) {
                return (HashMap) m30714a(new HashMap(), (Map) t, i, z);
            } else if (t instanceof List) {
                List list = (List) t;
                if (list == null || list.isEmpty()) {
                    return new ArrayList();
                }
                Object[] b = m30709b(list.get(0), i, z);
                if (b == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : b) {
                    arrayList.add(obj);
                }
                return arrayList;
            } else if (t instanceof AbstractC12276k) {
                return m30718a((AbstractC12276k) t, i, z);
            } else {
                if (!t.getClass().isArray()) {
                    throw new C12271g("read object error: unsupport type.");
                } else if ((t instanceof byte[]) || (t instanceof Byte[])) {
                    return m30708c(i, z);
                } else {
                    if (t instanceof boolean[]) {
                        return m30707d(i, z);
                    }
                    if (t instanceof short[]) {
                        return m30706e(i, z);
                    }
                    if (t instanceof int[]) {
                        return m30705f(i, z);
                    }
                    if (t instanceof long[]) {
                        return m30704g(i, z);
                    }
                    if (t instanceof float[]) {
                        return m30703h(i, z);
                    }
                    if (t instanceof double[]) {
                        return m30702i(i, z);
                    }
                    return m30711a((Object[]) t, i, z);
                }
            }
        }
    }

    /* renamed from: a */
    public final int m30716a(String str) {
        this.f41849b = str;
        return 0;
    }
}
