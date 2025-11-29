package com.tencent.bugly.proguard;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.j */
/* loaded from: classes.dex */
public final class C3950j {

    /* renamed from: a */
    private ByteBuffer f18517a;

    /* renamed from: b */
    private String f18518b;

    public C3950j(int i) {
        this.f18518b = "GBK";
        this.f18517a = ByteBuffer.allocate(i);
    }

    public C3950j() {
        this(128);
    }

    /* renamed from: a */
    public final ByteBuffer m5977a() {
        return this.f18517a;
    }

    /* renamed from: b */
    public final byte[] m5963b() {
        byte[] bArr = new byte[this.f18517a.position()];
        System.arraycopy(this.f18517a.array(), 0, bArr, 0, this.f18517a.position());
        return bArr;
    }

    /* renamed from: a */
    private void m5975a(int i) {
        if (this.f18517a.remaining() < i) {
            ByteBuffer allocate = ByteBuffer.allocate((this.f18517a.capacity() + i) << 1);
            allocate.put(this.f18517a.array(), 0, this.f18517a.position());
            this.f18517a = allocate;
        }
    }

    /* renamed from: b */
    private void m5962b(byte b, int i) {
        if (i < 15) {
            this.f18517a.put((byte) (b | (i << 4)));
        } else if (i < 256) {
            this.f18517a.put((byte) (b | 240));
            this.f18517a.put((byte) i);
        } else {
            throw new C3941b("tag is too large: " + i);
        }
    }

    /* renamed from: a */
    public final void m5965a(boolean z, int i) {
        m5976a(z ? (byte) 1 : (byte) 0, i);
    }

    /* renamed from: a */
    public final void m5976a(byte b, int i) {
        m5975a(3);
        if (b == 0) {
            m5962b((byte) 12, i);
            return;
        }
        m5962b((byte) 0, i);
        this.f18517a.put(b);
    }

    /* renamed from: a */
    public final void m5966a(short s, int i) {
        m5975a(4);
        if (s < -128 || s > 127) {
            m5962b((byte) 1, i);
            this.f18517a.putShort(s);
            return;
        }
        m5976a((byte) s, i);
    }

    /* renamed from: a */
    public final void m5974a(int i, int i2) {
        m5975a(6);
        if (i < -32768 || i > 32767) {
            m5962b((byte) 2, i2);
            this.f18517a.putInt(i);
            return;
        }
        m5966a((short) i, i2);
    }

    /* renamed from: a */
    public final void m5973a(long j, int i) {
        m5975a(10);
        if (j < -2147483648L || j > 2147483647L) {
            m5962b((byte) 3, i);
            this.f18517a.putLong(j);
            return;
        }
        m5974a((int) j, i);
    }

    /* renamed from: a */
    public final void m5969a(String str, int i) {
        byte[] bArr;
        try {
            bArr = str.getBytes(this.f18518b);
        } catch (UnsupportedEncodingException unused) {
            bArr = str.getBytes();
        }
        m5975a(bArr.length + 10);
        if (bArr.length > 255) {
            m5962b((byte) 7, i);
            this.f18517a.putInt(bArr.length);
            this.f18517a.put(bArr);
            return;
        }
        m5962b((byte) 6, i);
        this.f18517a.put((byte) bArr.length);
        this.f18517a.put(bArr);
    }

    /* renamed from: a */
    public final <K, V> void m5967a(Map<K, V> map, int i) {
        m5975a(8);
        m5962b((byte) 8, i);
        m5974a(map == null ? 0 : map.size(), 0);
        if (map != null) {
            for (Map.Entry<K, V> entry : map.entrySet()) {
                m5971a(entry.getKey(), 0);
                m5971a(entry.getValue(), 1);
            }
        }
    }

    /* renamed from: a */
    public final void m5964a(byte[] bArr, int i) {
        m5975a(bArr.length + 8);
        m5962b((byte) 13, i);
        m5962b((byte) 0, 0);
        m5974a(bArr.length, 0);
        this.f18517a.put(bArr);
    }

    /* renamed from: a */
    public final <T> void m5968a(Collection<T> collection, int i) {
        m5975a(8);
        m5962b((byte) 9, i);
        m5974a(collection == null ? 0 : collection.size(), 0);
        if (collection != null) {
            for (T t : collection) {
                m5971a(t, 0);
            }
        }
    }

    /* renamed from: a */
    public final void m5972a(AbstractC3951k kVar, int i) {
        m5975a(2);
        m5962b((byte) 10, i);
        kVar.mo5960a(this);
        m5975a(2);
        m5962b((byte) 11, 0);
    }

    /* renamed from: a */
    public final void m5971a(Object obj, int i) {
        if (obj instanceof Byte) {
            m5976a(((Byte) obj).byteValue(), i);
        } else if (obj instanceof Boolean) {
            m5976a(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0, i);
        } else if (obj instanceof Short) {
            m5966a(((Short) obj).shortValue(), i);
        } else if (obj instanceof Integer) {
            m5974a(((Integer) obj).intValue(), i);
        } else if (obj instanceof Long) {
            m5973a(((Long) obj).longValue(), i);
        } else if (obj instanceof Float) {
            float floatValue = ((Float) obj).floatValue();
            m5975a(6);
            m5962b((byte) 4, i);
            this.f18517a.putFloat(floatValue);
        } else if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            m5975a(10);
            m5962b((byte) 5, i);
            this.f18517a.putDouble(doubleValue);
        } else if (obj instanceof String) {
            m5969a((String) obj, i);
        } else if (obj instanceof Map) {
            m5967a((Map) obj, i);
        } else if (obj instanceof List) {
            m5968a((Collection) ((List) obj), i);
        } else if (obj instanceof AbstractC3951k) {
            m5975a(2);
            m5962b((byte) 10, i);
            ((AbstractC3951k) obj).mo5960a(this);
            m5975a(2);
            m5962b((byte) 11, 0);
        } else if (obj instanceof byte[]) {
            m5964a((byte[]) obj, i);
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            m5975a(8);
            m5962b((byte) 9, i);
            m5974a(zArr.length, 0);
            for (boolean z : zArr) {
                m5976a(z ? (byte) 1 : (byte) 0, 0);
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            m5975a(8);
            m5962b((byte) 9, i);
            m5974a(sArr.length, 0);
            for (short s : sArr) {
                m5966a(s, 0);
            }
        } else if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            m5975a(8);
            m5962b((byte) 9, i);
            m5974a(iArr.length, 0);
            for (int i2 : iArr) {
                m5974a(i2, 0);
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            m5975a(8);
            m5962b((byte) 9, i);
            m5974a(jArr.length, 0);
            for (long j : jArr) {
                m5973a(j, 0);
            }
        } else if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            m5975a(8);
            m5962b((byte) 9, i);
            m5974a(fArr.length, 0);
            for (float f : fArr) {
                m5975a(6);
                m5962b((byte) 4, 0);
                this.f18517a.putFloat(f);
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            m5975a(8);
            m5962b((byte) 9, i);
            m5974a(dArr.length, 0);
            for (double d : dArr) {
                m5975a(10);
                m5962b((byte) 5, 0);
                this.f18517a.putDouble(d);
            }
        } else if (obj.getClass().isArray()) {
            Object[] objArr = (Object[]) obj;
            m5975a(8);
            m5962b((byte) 9, i);
            m5974a(objArr.length, 0);
            for (Object obj2 : objArr) {
                m5971a(obj2, 0);
            }
        } else if (obj instanceof Collection) {
            m5968a((Collection) obj, i);
        } else {
            throw new C3941b("write object error: unsupport type. " + obj.getClass());
        }
    }

    /* renamed from: a */
    public final int m5970a(String str) {
        this.f18518b = str;
        return 0;
    }
}
