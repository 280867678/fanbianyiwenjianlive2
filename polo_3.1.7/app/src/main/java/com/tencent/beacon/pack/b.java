package com.tencent.beacon.pack;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* compiled from: JceOutputStream.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static final char[] f6227a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f6228b = new byte[0];

    /* renamed from: c  reason: collision with root package name */
    public ByteBuffer f6229c;

    /* renamed from: d  reason: collision with root package name */
    public String f6230d;

    public b(int i2) {
        this.f6230d = "GBK";
        this.f6229c = ByteBuffer.allocate(i2);
    }

    public ByteBuffer a() {
        return this.f6229c;
    }

    public byte[] b() {
        byte[] bArr = new byte[this.f6229c.position()];
        System.arraycopy(this.f6229c.array(), 0, bArr, 0, this.f6229c.position());
        return bArr;
    }

    public void a(int i2) {
        if (this.f6229c.remaining() < i2) {
            try {
                ByteBuffer allocate = ByteBuffer.allocate((this.f6229c.capacity() + i2) * 2);
                allocate.put(this.f6229c.array(), 0, this.f6229c.position());
                this.f6229c = allocate;
            } catch (IllegalArgumentException e2) {
                throw e2;
            }
        }
    }

    public void b(byte b2, int i2) {
        if (i2 < 15) {
            this.f6229c.put((byte) (b2 | (i2 << 4)));
        } else if (i2 < 256) {
            this.f6229c.put((byte) (b2 | 240));
            this.f6229c.put((byte) i2);
        } else {
            throw new RuntimeException("tag is too large: " + i2);
        }
    }

    public b() {
        this(128);
    }

    public void a(boolean z, int i2) {
        a(z ? (byte) 1 : (byte) 0, i2);
    }

    public void a(byte b2, int i2) {
        a(3);
        if (b2 == 0) {
            b((byte) 12, i2);
            return;
        }
        b((byte) 0, i2);
        this.f6229c.put(b2);
    }

    public void a(short s, int i2) {
        a(4);
        if (s < -128 || s > 127) {
            b((byte) 1, i2);
            this.f6229c.putShort(s);
            return;
        }
        a((byte) s, i2);
    }

    public void a(int i2, int i3) {
        a(6);
        if (i2 < -32768 || i2 > 32767) {
            b((byte) 2, i3);
            this.f6229c.putInt(i2);
            return;
        }
        a((short) i2, i3);
    }

    public void a(long j, int i2) {
        a(10);
        if (j < -2147483648L || j > 2147483647L) {
            b((byte) 3, i2);
            this.f6229c.putLong(j);
            return;
        }
        a((int) j, i2);
    }

    public void a(float f2, int i2) {
        a(6);
        b((byte) 4, i2);
        this.f6229c.putFloat(f2);
    }

    public void a(double d2, int i2) {
        a(10);
        b((byte) 5, i2);
        this.f6229c.putDouble(d2);
    }

    public void a(String str, int i2) {
        byte[] bArr;
        try {
            bArr = str.getBytes(this.f6230d);
        } catch (UnsupportedEncodingException unused) {
            bArr = str.getBytes(Charset.forName("UTF-8"));
        }
        a(bArr.length + 10);
        if (bArr.length > 255) {
            b((byte) 7, i2);
            this.f6229c.putInt(bArr.length);
            this.f6229c.put(bArr);
            return;
        }
        b((byte) 6, i2);
        this.f6229c.put((byte) bArr.length);
        this.f6229c.put(bArr);
    }

    public <K, V> void a(Map<K, V> map, int i2) {
        a(8);
        b((byte) 8, i2);
        a(map == null ? 0 : map.size(), 0);
        if (map != null) {
            for (Map.Entry<K, V> entry : map.entrySet()) {
                a(entry.getKey(), 0);
                a(entry.getValue(), 1);
            }
        }
    }

    public void a(boolean[] zArr, int i2) {
        a(8);
        b((byte) 9, i2);
        a(zArr.length, 0);
        for (boolean z : zArr) {
            a(z, 0);
        }
    }

    public void a(byte[] bArr, int i2) {
        a(bArr.length + 8);
        b((byte) 13, i2);
        b((byte) 0, 0);
        a(bArr.length, 0);
        this.f6229c.put(bArr);
    }

    public void a(short[] sArr, int i2) {
        a(8);
        b((byte) 9, i2);
        a(sArr.length, 0);
        for (short s : sArr) {
            a(s, 0);
        }
    }

    public void a(int[] iArr, int i2) {
        a(8);
        b((byte) 9, i2);
        a(iArr.length, 0);
        for (int i3 : iArr) {
            a(i3, 0);
        }
    }

    public void a(long[] jArr, int i2) {
        a(8);
        b((byte) 9, i2);
        a(jArr.length, 0);
        for (long j : jArr) {
            a(j, 0);
        }
    }

    public void a(float[] fArr, int i2) {
        a(8);
        b((byte) 9, i2);
        a(fArr.length, 0);
        for (float f2 : fArr) {
            a(f2, 0);
        }
    }

    public void a(double[] dArr, int i2) {
        a(8);
        b((byte) 9, i2);
        a(dArr.length, 0);
        for (double d2 : dArr) {
            a(d2, 0);
        }
    }

    private void a(Object[] objArr, int i2) {
        a(8);
        b((byte) 9, i2);
        a(objArr.length, 0);
        for (Object obj : objArr) {
            a(obj, 0);
        }
    }

    public <T> void a(Collection<T> collection, int i2) {
        a(8);
        b((byte) 9, i2);
        a(collection == null ? 0 : collection.size(), 0);
        if (collection != null) {
            for (T t : collection) {
                a(t, 0);
            }
        }
    }

    public void a(JceStruct jceStruct, int i2) {
        a(2);
        b((byte) 10, i2);
        jceStruct.writeTo(this);
        a(2);
        b(JceStruct.STRUCT_END, 0);
    }

    public void a(Object obj, int i2) {
        if (obj == null) {
            obj = "";
        }
        if (obj instanceof Byte) {
            a(((Byte) obj).byteValue(), i2);
        } else if (obj instanceof Boolean) {
            a(((Boolean) obj).booleanValue(), i2);
        } else if (obj instanceof Short) {
            a(((Short) obj).shortValue(), i2);
        } else if (obj instanceof Integer) {
            a(((Integer) obj).intValue(), i2);
        } else if (obj instanceof Long) {
            a(((Long) obj).longValue(), i2);
        } else if (obj instanceof Float) {
            a(((Float) obj).floatValue(), i2);
        } else if (obj instanceof Double) {
            a(((Double) obj).doubleValue(), i2);
        } else if (obj instanceof String) {
            a((String) obj, i2);
        } else if (obj instanceof Map) {
            a((Map) obj, i2);
        } else if (obj instanceof List) {
            a((Collection) ((List) obj), i2);
        } else if (obj instanceof JceStruct) {
            a((JceStruct) obj, i2);
        } else if (obj instanceof byte[]) {
            a((byte[]) obj, i2);
        } else if (obj instanceof boolean[]) {
            a((boolean[]) obj, i2);
        } else if (obj instanceof short[]) {
            a((short[]) obj, i2);
        } else if (obj instanceof int[]) {
            a((int[]) obj, i2);
        } else if (obj instanceof long[]) {
            a((long[]) obj, i2);
        } else if (obj instanceof float[]) {
            a((float[]) obj, i2);
        } else if (obj instanceof double[]) {
            a((double[]) obj, i2);
        } else if (obj.getClass().isArray()) {
            a((Object[]) obj, i2);
        } else if (obj instanceof Collection) {
            a((Collection) obj, i2);
        } else {
            throw new RuntimeException("write object error: unsupport type. " + obj.getClass());
        }
    }

    public int a(String str) {
        this.f6230d = str;
        return 0;
    }
}
