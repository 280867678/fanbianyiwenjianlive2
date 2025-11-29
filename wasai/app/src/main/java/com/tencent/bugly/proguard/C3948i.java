package com.tencent.bugly.proguard;

import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.i */
/* loaded from: classes.dex */
public final class C3948i {

    /* renamed from: a */
    private ByteBuffer f18513a;

    /* renamed from: b */
    private String f18514b = "GBK";

    /* compiled from: BUGLY */
    /* renamed from: com.tencent.bugly.proguard.i$a */
    /* loaded from: classes.dex */
    public static class C3949a {

        /* renamed from: a */
        public byte f18515a;

        /* renamed from: b */
        public int f18516b;
    }

    public C3948i() {
    }

    public C3948i(byte[] bArr) {
        this.f18513a = ByteBuffer.wrap(bArr);
    }

    public C3948i(byte[] bArr, int i) {
        this.f18513a = ByteBuffer.wrap(bArr);
        this.f18513a.position(4);
    }

    /* renamed from: a */
    public final void m5988a(byte[] bArr) {
        ByteBuffer byteBuffer = this.f18513a;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        this.f18513a = ByteBuffer.wrap(bArr);
    }

    /* renamed from: a */
    private static int m5995a(C3949a aVar, ByteBuffer byteBuffer) {
        byte b = byteBuffer.get();
        aVar.f18515a = (byte) (b & 15);
        aVar.f18516b = (b & 240) >> 4;
        if (aVar.f18516b != 15) {
            return 1;
        }
        aVar.f18516b = byteBuffer.get();
        return 2;
    }

    /* renamed from: a */
    private boolean m5999a(int i) {
        try {
            C3949a aVar = new C3949a();
            while (true) {
                int a = m5995a(aVar, this.f18513a.duplicate());
                if (i <= aVar.f18516b || aVar.f18515a == 11) {
                    break;
                }
                this.f18513a.position(this.f18513a.position() + a);
                m6003a(aVar.f18515a);
            }
            return i == aVar.f18516b;
        } catch (C3946g | BufferUnderflowException unused) {
            return false;
        }
    }

    /* renamed from: a */
    private void m6004a() {
        C3949a aVar = new C3949a();
        do {
            m5995a(aVar, this.f18513a);
            m6003a(aVar.f18515a);
        } while (aVar.f18515a != 11);
    }

    /* renamed from: a */
    private void m6003a(byte b) {
        int i = 0;
        switch (b) {
            case 0:
                ByteBuffer byteBuffer = this.f18513a;
                byteBuffer.position(byteBuffer.position() + 1);
                return;
            case 1:
                ByteBuffer byteBuffer2 = this.f18513a;
                byteBuffer2.position(byteBuffer2.position() + 2);
                return;
            case 2:
                ByteBuffer byteBuffer3 = this.f18513a;
                byteBuffer3.position(byteBuffer3.position() + 4);
                return;
            case 3:
                ByteBuffer byteBuffer4 = this.f18513a;
                byteBuffer4.position(byteBuffer4.position() + 8);
                return;
            case 4:
                ByteBuffer byteBuffer5 = this.f18513a;
                byteBuffer5.position(byteBuffer5.position() + 4);
                return;
            case 5:
                ByteBuffer byteBuffer6 = this.f18513a;
                byteBuffer6.position(byteBuffer6.position() + 8);
                return;
            case 6:
                int i2 = this.f18513a.get();
                if (i2 < 0) {
                    i2 += 256;
                }
                ByteBuffer byteBuffer7 = this.f18513a;
                byteBuffer7.position(byteBuffer7.position() + i2);
                return;
            case 7:
                int i3 = this.f18513a.getInt();
                ByteBuffer byteBuffer8 = this.f18513a;
                byteBuffer8.position(byteBuffer8.position() + i3);
                return;
            case 8:
                int a = m5998a(0, 0, true);
                while (i < (a << 1)) {
                    C3949a aVar = new C3949a();
                    m5995a(aVar, this.f18513a);
                    m6003a(aVar.f18515a);
                    i++;
                }
                return;
            case 9:
                int a2 = m5998a(0, 0, true);
                while (i < a2) {
                    C3949a aVar2 = new C3949a();
                    m5995a(aVar2, this.f18513a);
                    m6003a(aVar2.f18515a);
                    i++;
                }
                return;
            case 10:
                m6004a();
                return;
            case 11:
            case 12:
                return;
            case 13:
                C3949a aVar3 = new C3949a();
                m5995a(aVar3, this.f18513a);
                if (aVar3.f18515a == 0) {
                    int a3 = m5998a(0, 0, true);
                    ByteBuffer byteBuffer9 = this.f18513a;
                    byteBuffer9.position(byteBuffer9.position() + a3);
                    return;
                }
                throw new C3946g("skipField with invalid type, type value: " + ((int) b) + ", " + ((int) aVar3.f18515a));
            default:
                throw new C3946g("invalid type.");
        }
    }

    /* renamed from: a */
    public final boolean m5997a(int i, boolean z) {
        return m6002a((byte) 0, i, z) != 0;
    }

    /* renamed from: a */
    public final byte m6002a(byte b, int i, boolean z) {
        if (m5999a(i)) {
            C3949a aVar = new C3949a();
            m5995a(aVar, this.f18513a);
            byte b2 = aVar.f18515a;
            if (b2 == 0) {
                return this.f18513a.get();
            }
            if (b2 == 12) {
                return (byte) 0;
            }
            throw new C3946g("type mismatch.");
        } else if (!z) {
            return b;
        } else {
            throw new C3946g("require field not exist.");
        }
    }

    /* renamed from: a */
    public final short m5989a(short s, int i, boolean z) {
        if (m5999a(i)) {
            C3949a aVar = new C3949a();
            m5995a(aVar, this.f18513a);
            byte b = aVar.f18515a;
            if (b == 12) {
                return (short) 0;
            }
            switch (b) {
                case 0:
                    return this.f18513a.get();
                case 1:
                    return this.f18513a.getShort();
                default:
                    throw new C3946g("type mismatch.");
            }
        } else if (!z) {
            return s;
        } else {
            throw new C3946g("require field not exist.");
        }
    }

    /* renamed from: a */
    public final int m5998a(int i, int i2, boolean z) {
        if (m5999a(i2)) {
            C3949a aVar = new C3949a();
            m5995a(aVar, this.f18513a);
            byte b = aVar.f18515a;
            if (b == 12) {
                return 0;
            }
            switch (b) {
                case 0:
                    return this.f18513a.get();
                case 1:
                    return this.f18513a.getShort();
                case 2:
                    return this.f18513a.getInt();
                default:
                    throw new C3946g("type mismatch.");
            }
        } else if (!z) {
            return i;
        } else {
            throw new C3946g("require field not exist.");
        }
    }

    /* renamed from: a */
    public final long m5996a(long j, int i, boolean z) {
        if (m5999a(i)) {
            C3949a aVar = new C3949a();
            m5995a(aVar, this.f18513a);
            byte b = aVar.f18515a;
            if (b == 12) {
                return 0L;
            }
            switch (b) {
                case 0:
                    return this.f18513a.get();
                case 1:
                    return this.f18513a.getShort();
                case 2:
                    return this.f18513a.getInt();
                case 3:
                    return this.f18513a.getLong();
                default:
                    throw new C3946g("type mismatch.");
            }
        } else if (!z) {
            return j;
        } else {
            throw new C3946g("require field not exist.");
        }
    }

    /* renamed from: a */
    private float m6000a(float f, int i, boolean z) {
        if (m5999a(i)) {
            C3949a aVar = new C3949a();
            m5995a(aVar, this.f18513a);
            byte b = aVar.f18515a;
            if (b == 4) {
                return this.f18513a.getFloat();
            }
            if (b == 12) {
                return 0.0f;
            }
            throw new C3946g("type mismatch.");
        } else if (!z) {
            return f;
        } else {
            throw new C3946g("require field not exist.");
        }
    }

    /* renamed from: a */
    private double m6001a(double d, int i, boolean z) {
        if (m5999a(i)) {
            C3949a aVar = new C3949a();
            m5995a(aVar, this.f18513a);
            byte b = aVar.f18515a;
            if (b == 12) {
                return 0.0d;
            }
            switch (b) {
                case 4:
                    return this.f18513a.getFloat();
                case 5:
                    return this.f18513a.getDouble();
                default:
                    throw new C3946g("type mismatch.");
            }
        } else if (!z) {
            return d;
        } else {
            throw new C3946g("require field not exist.");
        }
    }

    /* renamed from: b */
    public final String m5986b(int i, boolean z) {
        if (m5999a(i)) {
            C3949a aVar = new C3949a();
            m5995a(aVar, this.f18513a);
            switch (aVar.f18515a) {
                case 6:
                    int i2 = this.f18513a.get();
                    if (i2 < 0) {
                        i2 += 256;
                    }
                    byte[] bArr = new byte[i2];
                    this.f18513a.get(bArr);
                    try {
                        return new String(bArr, this.f18514b);
                    } catch (UnsupportedEncodingException unused) {
                        return new String(bArr);
                    }
                case 7:
                    int i3 = this.f18513a.getInt();
                    if (i3 > 104857600 || i3 < 0) {
                        throw new C3946g("String too long: " + i3);
                    }
                    byte[] bArr2 = new byte[i3];
                    this.f18513a.get(bArr2);
                    try {
                        return new String(bArr2, this.f18514b);
                    } catch (UnsupportedEncodingException unused2) {
                        return new String(bArr2);
                    }
                default:
                    throw new C3946g("type mismatch.");
            }
        } else if (!z) {
            return null;
        } else {
            throw new C3946g("require field not exist.");
        }
    }

    /* renamed from: a */
    public final <K, V> HashMap<K, V> m5991a(Map<K, V> map, int i, boolean z) {
        return (HashMap) m5990a(new HashMap(), map, i, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private <K, V> Map<K, V> m5990a(Map<K, V> map, Map<K, V> map2, int i, boolean z) {
        if (map2 == null || map2.isEmpty()) {
            return new HashMap();
        }
        Map.Entry<K, V> next = map2.entrySet().iterator().next();
        K key = next.getKey();
        V value = next.getValue();
        if (m5999a(i)) {
            C3949a aVar = new C3949a();
            m5995a(aVar, this.f18513a);
            if (aVar.f18515a == 8) {
                int a = m5998a(0, 0, true);
                if (a >= 0) {
                    for (int i2 = 0; i2 < a; i2++) {
                        map.put(m5993a((C3948i) key, 0, true), m5993a((C3948i) value, 1, true));
                    }
                } else {
                    throw new C3946g("size invalid: " + a);
                }
            } else {
                throw new C3946g("type mismatch.");
            }
        } else if (z) {
            throw new C3946g("require field not exist.");
        }
        return map;
    }

    /* renamed from: d */
    private boolean[] m5983d(int i, boolean z) {
        if (m5999a(i)) {
            C3949a aVar = new C3949a();
            m5995a(aVar, this.f18513a);
            if (aVar.f18515a == 9) {
                int a = m5998a(0, 0, true);
                if (a >= 0) {
                    boolean[] zArr = new boolean[a];
                    for (int i2 = 0; i2 < a; i2++) {
                        zArr[i2] = m6002a((byte) 0, 0, true) != 0;
                    }
                    return zArr;
                }
                throw new C3946g("size invalid: " + a);
            }
            throw new C3946g("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new C3946g("require field not exist.");
        }
    }

    /* renamed from: c */
    public final byte[] m5984c(int i, boolean z) {
        if (m5999a(i)) {
            C3949a aVar = new C3949a();
            m5995a(aVar, this.f18513a);
            byte b = aVar.f18515a;
            if (b == 9) {
                int a = m5998a(0, 0, true);
                if (a >= 0) {
                    byte[] bArr = new byte[a];
                    for (int i2 = 0; i2 < a; i2++) {
                        bArr[i2] = m6002a(bArr[0], 0, true);
                    }
                    return bArr;
                }
                throw new C3946g("size invalid: " + a);
            } else if (b == 13) {
                C3949a aVar2 = new C3949a();
                m5995a(aVar2, this.f18513a);
                if (aVar2.f18515a == 0) {
                    int a2 = m5998a(0, 0, true);
                    if (a2 >= 0) {
                        byte[] bArr2 = new byte[a2];
                        this.f18513a.get(bArr2);
                        return bArr2;
                    }
                    throw new C3946g("invalid size, tag: " + i + ", type: " + ((int) aVar.f18515a) + ", " + ((int) aVar2.f18515a) + ", size: " + a2);
                }
                throw new C3946g("type mismatch, tag: " + i + ", type: " + ((int) aVar.f18515a) + ", " + ((int) aVar2.f18515a));
            } else {
                throw new C3946g("type mismatch.");
            }
        } else if (!z) {
            return null;
        } else {
            throw new C3946g("require field not exist.");
        }
    }

    /* renamed from: e */
    private short[] m5982e(int i, boolean z) {
        if (m5999a(i)) {
            C3949a aVar = new C3949a();
            m5995a(aVar, this.f18513a);
            if (aVar.f18515a == 9) {
                int a = m5998a(0, 0, true);
                if (a >= 0) {
                    short[] sArr = new short[a];
                    for (int i2 = 0; i2 < a; i2++) {
                        sArr[i2] = m5989a(sArr[0], 0, true);
                    }
                    return sArr;
                }
                throw new C3946g("size invalid: " + a);
            }
            throw new C3946g("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new C3946g("require field not exist.");
        }
    }

    /* renamed from: f */
    private int[] m5981f(int i, boolean z) {
        if (m5999a(i)) {
            C3949a aVar = new C3949a();
            m5995a(aVar, this.f18513a);
            if (aVar.f18515a == 9) {
                int a = m5998a(0, 0, true);
                if (a >= 0) {
                    int[] iArr = new int[a];
                    for (int i2 = 0; i2 < a; i2++) {
                        iArr[i2] = m5998a(iArr[0], 0, true);
                    }
                    return iArr;
                }
                throw new C3946g("size invalid: " + a);
            }
            throw new C3946g("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new C3946g("require field not exist.");
        }
    }

    /* renamed from: g */
    private long[] m5980g(int i, boolean z) {
        if (m5999a(i)) {
            C3949a aVar = new C3949a();
            m5995a(aVar, this.f18513a);
            if (aVar.f18515a == 9) {
                int a = m5998a(0, 0, true);
                if (a >= 0) {
                    long[] jArr = new long[a];
                    for (int i2 = 0; i2 < a; i2++) {
                        jArr[i2] = m5996a(jArr[0], 0, true);
                    }
                    return jArr;
                }
                throw new C3946g("size invalid: " + a);
            }
            throw new C3946g("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new C3946g("require field not exist.");
        }
    }

    /* renamed from: h */
    private float[] m5979h(int i, boolean z) {
        if (m5999a(i)) {
            C3949a aVar = new C3949a();
            m5995a(aVar, this.f18513a);
            if (aVar.f18515a == 9) {
                int a = m5998a(0, 0, true);
                if (a >= 0) {
                    float[] fArr = new float[a];
                    for (int i2 = 0; i2 < a; i2++) {
                        fArr[i2] = m6000a(fArr[0], 0, true);
                    }
                    return fArr;
                }
                throw new C3946g("size invalid: " + a);
            }
            throw new C3946g("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new C3946g("require field not exist.");
        }
    }

    /* renamed from: i */
    private double[] m5978i(int i, boolean z) {
        if (m5999a(i)) {
            C3949a aVar = new C3949a();
            m5995a(aVar, this.f18513a);
            if (aVar.f18515a == 9) {
                int a = m5998a(0, 0, true);
                if (a >= 0) {
                    double[] dArr = new double[a];
                    for (int i2 = 0; i2 < a; i2++) {
                        dArr[i2] = m6001a(dArr[0], 0, true);
                    }
                    return dArr;
                }
                throw new C3946g("size invalid: " + a);
            }
            throw new C3946g("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new C3946g("require field not exist.");
        }
    }

    /* renamed from: a */
    private <T> T[] m5987a(T[] tArr, int i, boolean z) {
        if (tArr != null && tArr.length != 0) {
            return (T[]) m5985b(tArr[0], i, z);
        }
        throw new C3946g("unable to get type of key and value.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private <T> T[] m5985b(T t, int i, boolean z) {
        if (m5999a(i)) {
            C3949a aVar = new C3949a();
            m5995a(aVar, this.f18513a);
            if (aVar.f18515a == 9) {
                int a = m5998a(0, 0, true);
                if (a >= 0) {
                    T[] tArr = (T[]) ((Object[]) Array.newInstance(t.getClass(), a));
                    for (int i2 = 0; i2 < a; i2++) {
                        tArr[i2] = m5993a((C3948i) t, 0, true);
                    }
                    return tArr;
                }
                throw new C3946g("size invalid: " + a);
            }
            throw new C3946g("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new C3946g("require field not exist.");
        }
    }

    /* renamed from: a */
    public final AbstractC3951k m5994a(AbstractC3951k kVar, int i, boolean z) {
        if (m5999a(i)) {
            try {
                AbstractC3951k kVar2 = (AbstractC3951k) kVar.getClass().newInstance();
                C3949a aVar = new C3949a();
                m5995a(aVar, this.f18513a);
                if (aVar.f18515a == 10) {
                    kVar2.mo5961a(this);
                    m6004a();
                    return kVar2;
                }
                throw new C3946g("type mismatch.");
            } catch (Exception e) {
                throw new C3946g(e.getMessage());
            }
        } else if (!z) {
            return null;
        } else {
            throw new C3946g("require field not exist.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final <T> Object m5993a(T t, int i, boolean z) {
        boolean z2 = false;
        if (t instanceof Byte) {
            return Byte.valueOf(m6002a((byte) 0, i, z));
        }
        if (t instanceof Boolean) {
            if (m6002a((byte) 0, i, z) != 0) {
                z2 = true;
            }
            return Boolean.valueOf(z2);
        } else if (t instanceof Short) {
            return Short.valueOf(m5989a((short) 0, i, z));
        } else {
            if (t instanceof Integer) {
                return Integer.valueOf(m5998a(0, i, z));
            }
            if (t instanceof Long) {
                return Long.valueOf(m5996a(0L, i, z));
            }
            if (t instanceof Float) {
                return Float.valueOf(m6000a(0.0f, i, z));
            }
            if (t instanceof Double) {
                return Double.valueOf(m6001a(0.0d, i, z));
            }
            if (t instanceof String) {
                return String.valueOf(m5986b(i, z));
            }
            if (t instanceof Map) {
                return (HashMap) m5990a(new HashMap(), (Map) t, i, z);
            } else if (t instanceof List) {
                List list = (List) t;
                if (list == null || list.isEmpty()) {
                    return new ArrayList();
                }
                Object[] b = m5985b(list.get(0), i, z);
                if (b == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : b) {
                    arrayList.add(obj);
                }
                return arrayList;
            } else if (t instanceof AbstractC3951k) {
                return m5994a((AbstractC3951k) t, i, z);
            } else {
                if (!t.getClass().isArray()) {
                    throw new C3946g("read object error: unsupport type.");
                } else if ((t instanceof byte[]) || (t instanceof Byte[])) {
                    return m5984c(i, z);
                } else {
                    if (t instanceof boolean[]) {
                        return m5983d(i, z);
                    }
                    if (t instanceof short[]) {
                        return m5982e(i, z);
                    }
                    if (t instanceof int[]) {
                        return m5981f(i, z);
                    }
                    if (t instanceof long[]) {
                        return m5980g(i, z);
                    }
                    if (t instanceof float[]) {
                        return m5979h(i, z);
                    }
                    if (t instanceof double[]) {
                        return m5978i(i, z);
                    }
                    return m5987a((Object[]) t, i, z);
                }
            }
        }
    }

    /* renamed from: a */
    public final int m5992a(String str) {
        this.f18514b = str;
        return 0;
    }
}
