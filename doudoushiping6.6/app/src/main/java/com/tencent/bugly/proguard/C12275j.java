package com.tencent.bugly.proguard;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* renamed from: com.tencent.bugly.proguard.j */
/* loaded from: classes5.dex */
public final class C12275j {

    /* renamed from: a */
    private ByteBuffer f41852a;

    /* renamed from: b */
    private String f41853b;

    public C12275j(int i) {
        this.f41853b = "GBK";
        this.f41852a = ByteBuffer.allocate(i);
    }

    public C12275j() {
        this(128);
    }

    /* renamed from: a */
    public final ByteBuffer m30701a() {
        return this.f41852a;
    }

    /* renamed from: b */
    public final byte[] m30687b() {
        byte[] bArr = new byte[this.f41852a.position()];
        System.arraycopy(this.f41852a.array(), 0, bArr, 0, this.f41852a.position());
        return bArr;
    }

    /* renamed from: a */
    private void m30699a(int i) {
        if (this.f41852a.remaining() < i) {
            ByteBuffer allocate = ByteBuffer.allocate((this.f41852a.capacity() + i) << 1);
            allocate.put(this.f41852a.array(), 0, this.f41852a.position());
            this.f41852a = allocate;
        }
    }

    /* renamed from: b */
    private void m30686b(byte b, int i) {
        if (i < 15) {
            this.f41852a.put((byte) (b | (i << 4)));
        } else if (i < 256) {
            this.f41852a.put((byte) (b | 240));
            this.f41852a.put((byte) i);
        } else {
            throw new C12266b("tag is too large: " + i);
        }
    }

    /* renamed from: a */
    public final void m30689a(boolean z, int i) {
        m30700a(z ? (byte) 1 : (byte) 0, i);
    }

    /* renamed from: a */
    public final void m30700a(byte b, int i) {
        m30699a(3);
        if (b == 0) {
            m30686b((byte) 12, i);
            return;
        }
        m30686b((byte) 0, i);
        this.f41852a.put(b);
    }

    /* renamed from: a */
    public final void m30690a(short s, int i) {
        m30699a(4);
        if (s < -128 || s > 127) {
            m30686b((byte) 1, i);
            this.f41852a.putShort(s);
            return;
        }
        m30700a((byte) s, i);
    }

    /* renamed from: a */
    public final void m30698a(int i, int i2) {
        m30699a(6);
        if (i < -32768 || i > 32767) {
            m30686b((byte) 2, i2);
            this.f41852a.putInt(i);
            return;
        }
        m30690a((short) i, i2);
    }

    /* renamed from: a */
    public final void m30697a(long j, int i) {
        m30699a(10);
        if (j < -2147483648L || j > 2147483647L) {
            m30686b((byte) 3, i);
            this.f41852a.putLong(j);
            return;
        }
        m30698a((int) j, i);
    }

    /* renamed from: a */
    public final void m30693a(String str, int i) {
        byte[] bArr;
        try {
            bArr = str.getBytes(this.f41853b);
        } catch (UnsupportedEncodingException unused) {
            bArr = str.getBytes();
        }
        m30699a(bArr.length + 10);
        if (bArr.length > 255) {
            m30686b((byte) 7, i);
            this.f41852a.putInt(bArr.length);
            this.f41852a.put(bArr);
            return;
        }
        m30686b((byte) 6, i);
        this.f41852a.put((byte) bArr.length);
        this.f41852a.put(bArr);
    }

    /* renamed from: a */
    public final <K, V> void m30691a(Map<K, V> map, int i) {
        m30699a(8);
        m30686b((byte) 8, i);
        m30698a(map == null ? 0 : map.size(), 0);
        if (map != null) {
            for (Map.Entry<K, V> entry : map.entrySet()) {
                m30695a(entry.getKey(), 0);
                m30695a(entry.getValue(), 1);
            }
        }
    }

    /* renamed from: a */
    public final void m30688a(byte[] bArr, int i) {
        m30699a(bArr.length + 8);
        m30686b((byte) 13, i);
        m30686b((byte) 0, 0);
        m30698a(bArr.length, 0);
        this.f41852a.put(bArr);
    }

    /* renamed from: a */
    public final <T> void m30692a(Collection<T> collection, int i) {
        m30699a(8);
        m30686b((byte) 9, i);
        m30698a(collection == null ? 0 : collection.size(), 0);
        if (collection != null) {
            for (T t : collection) {
                m30695a(t, 0);
            }
        }
    }

    /* renamed from: a */
    public final void m30696a(AbstractC12276k kVar, int i) {
        m30699a(2);
        m30686b((byte) 10, i);
        kVar.mo30684a(this);
        m30699a(2);
        m30686b((byte) 11, 0);
    }

    /* renamed from: a */
    public final void m30695a(Object obj, int i) {
        if (obj instanceof Byte) {
            m30700a(((Byte) obj).byteValue(), i);
        } else if (obj instanceof Boolean) {
            m30700a(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0, i);
        } else if (obj instanceof Short) {
            m30690a(((Short) obj).shortValue(), i);
        } else if (obj instanceof Integer) {
            m30698a(((Integer) obj).intValue(), i);
        } else if (obj instanceof Long) {
            m30697a(((Long) obj).longValue(), i);
        } else if (obj instanceof Float) {
            float floatValue = ((Float) obj).floatValue();
            m30699a(6);
            m30686b((byte) 4, i);
            this.f41852a.putFloat(floatValue);
        } else if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            m30699a(10);
            m30686b((byte) 5, i);
            this.f41852a.putDouble(doubleValue);
        } else if (obj instanceof String) {
            m30693a((String) obj, i);
        } else if (obj instanceof Map) {
            m30691a((Map) obj, i);
        } else if (obj instanceof List) {
            m30692a((Collection) ((List) obj), i);
        } else if (obj instanceof AbstractC12276k) {
            m30699a(2);
            m30686b((byte) 10, i);
            ((AbstractC12276k) obj).mo30684a(this);
            m30699a(2);
            m30686b((byte) 11, 0);
        } else if (obj instanceof byte[]) {
            m30688a((byte[]) obj, i);
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            m30699a(8);
            m30686b((byte) 9, i);
            m30698a(zArr.length, 0);
            for (boolean z : zArr) {
                m30700a(z ? (byte) 1 : (byte) 0, 0);
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            m30699a(8);
            m30686b((byte) 9, i);
            m30698a(sArr.length, 0);
            for (short s : sArr) {
                m30690a(s, 0);
            }
        } else if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            m30699a(8);
            m30686b((byte) 9, i);
            m30698a(iArr.length, 0);
            for (int i2 : iArr) {
                m30698a(i2, 0);
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            m30699a(8);
            m30686b((byte) 9, i);
            m30698a(jArr.length, 0);
            for (long j : jArr) {
                m30697a(j, 0);
            }
        } else if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            m30699a(8);
            m30686b((byte) 9, i);
            m30698a(fArr.length, 0);
            for (float f : fArr) {
                m30699a(6);
                m30686b((byte) 4, 0);
                this.f41852a.putFloat(f);
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            m30699a(8);
            m30686b((byte) 9, i);
            m30698a(dArr.length, 0);
            for (double d : dArr) {
                m30699a(10);
                m30686b((byte) 5, 0);
                this.f41852a.putDouble(d);
            }
        } else if (obj.getClass().isArray()) {
            Object[] objArr = (Object[]) obj;
            m30699a(8);
            m30686b((byte) 9, i);
            m30698a(objArr.length, 0);
            for (Object obj2 : objArr) {
                m30695a(obj2, 0);
            }
        } else if (obj instanceof Collection) {
            m30692a((Collection) obj, i);
        } else {
            throw new C12266b("write object error: unsupport type. " + obj.getClass());
        }
    }

    /* renamed from: a */
    public final int m30694a(String str) {
        this.f41853b = str;
        return 0;
    }
}
