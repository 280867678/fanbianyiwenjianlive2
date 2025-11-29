package com.tencent.beacon.pack;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* renamed from: com.tencent.beacon.pack.b */
/* loaded from: classes2.dex */
public class JceOutputStream {

    /* renamed from: a */
    public static final char[] f10180a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: b */
    public static final byte[] f10181b = new byte[0];

    /* renamed from: c */
    public ByteBuffer f10182c;

    /* renamed from: d */
    public String f10183d;

    public JceOutputStream(int i) {
        this.f10183d = "GBK";
        this.f10182c = ByteBuffer.allocate(i);
    }

    /* renamed from: a */
    public ByteBuffer m12572a() {
        return this.f10182c;
    }

    /* renamed from: b */
    public byte[] m12549b() {
        byte[] bArr = new byte[this.f10182c.position()];
        System.arraycopy(this.f10182c.array(), 0, bArr, 0, this.f10182c.position());
        return bArr;
    }

    /* renamed from: a */
    public void m12568a(int i) {
        if (this.f10182c.remaining() < i) {
            try {
                ByteBuffer allocate = ByteBuffer.allocate((this.f10182c.capacity() + i) * 2);
                allocate.put(this.f10182c.array(), 0, this.f10182c.position());
                this.f10182c = allocate;
            } catch (IllegalArgumentException e) {
                throw e;
            }
        }
    }

    /* renamed from: b */
    public void m12548b(byte b, int i) {
        if (i < 15) {
            this.f10182c.put((byte) (b | (i << 4)));
        } else if (i < 256) {
            this.f10182c.put((byte) (b | 240));
            this.f10182c.put((byte) i);
        } else {
            throw new RuntimeException("tag is too large: " + i);
        }
    }

    public JceOutputStream() {
        this(128);
    }

    /* renamed from: a */
    public void m12558a(boolean z, int i) {
        m12571a(z ? (byte) 1 : (byte) 0, i);
    }

    /* renamed from: a */
    public void m12571a(byte b, int i) {
        m12568a(3);
        if (b == 0) {
            m12548b((byte) 12, i);
            return;
        }
        m12548b((byte) 0, i);
        this.f10182c.put(b);
    }

    /* renamed from: a */
    public void m12559a(short s, int i) {
        m12568a(4);
        if (s < -128 || s > 127) {
            m12548b((byte) 1, i);
            this.f10182c.putShort(s);
            return;
        }
        m12571a((byte) s, i);
    }

    /* renamed from: a */
    public void m12567a(int i, int i2) {
        m12568a(6);
        if (i < -32768 || i > 32767) {
            m12548b((byte) 2, i2);
            this.f10182c.putInt(i);
            return;
        }
        m12559a((short) i, i2);
    }

    /* renamed from: a */
    public void m12566a(long j, int i) {
        m12568a(10);
        if (j < -2147483648L || j > 2147483647L) {
            m12548b((byte) 3, i);
            this.f10182c.putLong(j);
            return;
        }
        m12567a((int) j, i);
    }

    /* renamed from: a */
    public void m12569a(float f, int i) {
        m12568a(6);
        m12548b((byte) 4, i);
        this.f10182c.putFloat(f);
    }

    /* renamed from: a */
    public void m12570a(double d, int i) {
        m12568a(10);
        m12548b((byte) 5, i);
        this.f10182c.putDouble(d);
    }

    /* renamed from: a */
    public void m12562a(String str, int i) {
        byte[] bArr;
        try {
            bArr = str.getBytes(this.f10183d);
        } catch (UnsupportedEncodingException unused) {
            bArr = str.getBytes(Charset.forName("UTF-8"));
        }
        m12568a(bArr.length + 10);
        if (bArr.length > 255) {
            m12548b((byte) 7, i);
            this.f10182c.putInt(bArr.length);
            this.f10182c.put(bArr);
            return;
        }
        m12548b((byte) 6, i);
        this.f10182c.put((byte) bArr.length);
        this.f10182c.put(bArr);
    }

    /* renamed from: a */
    public <K, V> void m12560a(Map<K, V> map, int i) {
        m12568a(8);
        m12548b((byte) 8, i);
        m12567a(map == null ? 0 : map.size(), 0);
        if (map != null) {
            for (Map.Entry<K, V> entry : map.entrySet()) {
                m12564a(entry.getKey(), 0);
                m12564a(entry.getValue(), 1);
            }
        }
    }

    /* renamed from: a */
    public void m12550a(boolean[] zArr, int i) {
        m12568a(8);
        m12548b((byte) 9, i);
        m12567a(zArr.length, 0);
        for (boolean z : zArr) {
            m12558a(z, 0);
        }
    }

    /* renamed from: a */
    public void m12557a(byte[] bArr, int i) {
        m12568a(bArr.length + 8);
        m12548b((byte) 13, i);
        m12548b((byte) 0, 0);
        m12567a(bArr.length, 0);
        this.f10182c.put(bArr);
    }

    /* renamed from: a */
    public void m12551a(short[] sArr, int i) {
        m12568a(8);
        m12548b((byte) 9, i);
        m12567a(sArr.length, 0);
        for (short s : sArr) {
            m12559a(s, 0);
        }
    }

    /* renamed from: a */
    public void m12554a(int[] iArr, int i) {
        m12568a(8);
        m12548b((byte) 9, i);
        m12567a(iArr.length, 0);
        for (int i2 : iArr) {
            m12567a(i2, 0);
        }
    }

    /* renamed from: a */
    public void m12553a(long[] jArr, int i) {
        m12568a(8);
        m12548b((byte) 9, i);
        m12567a(jArr.length, 0);
        for (long j : jArr) {
            m12566a(j, 0);
        }
    }

    /* renamed from: a */
    public void m12555a(float[] fArr, int i) {
        m12568a(8);
        m12548b((byte) 9, i);
        m12567a(fArr.length, 0);
        for (float f : fArr) {
            m12569a(f, 0);
        }
    }

    /* renamed from: a */
    public void m12556a(double[] dArr, int i) {
        m12568a(8);
        m12548b((byte) 9, i);
        m12567a(dArr.length, 0);
        for (double d : dArr) {
            m12570a(d, 0);
        }
    }

    /* renamed from: a */
    private void m12552a(Object[] objArr, int i) {
        m12568a(8);
        m12548b((byte) 9, i);
        m12567a(objArr.length, 0);
        for (Object obj : objArr) {
            m12564a(obj, 0);
        }
    }

    /* renamed from: a */
    public <T> void m12561a(Collection<T> collection, int i) {
        m12568a(8);
        m12548b((byte) 9, i);
        m12567a(collection == null ? 0 : collection.size(), 0);
        if (collection != null) {
            for (T t : collection) {
                m12564a(t, 0);
            }
        }
    }

    /* renamed from: a */
    public void m12565a(JceStruct jceStruct, int i) {
        m12568a(2);
        m12548b((byte) 10, i);
        jceStruct.writeTo(this);
        m12568a(2);
        m12548b(JceStruct.STRUCT_END, 0);
    }

    /* renamed from: a */
    public void m12564a(Object obj, int i) {
        if (obj == null) {
            obj = "";
        }
        if (obj instanceof Byte) {
            m12571a(((Byte) obj).byteValue(), i);
        } else if (obj instanceof Boolean) {
            m12558a(((Boolean) obj).booleanValue(), i);
        } else if (obj instanceof Short) {
            m12559a(((Short) obj).shortValue(), i);
        } else if (obj instanceof Integer) {
            m12567a(((Integer) obj).intValue(), i);
        } else if (obj instanceof Long) {
            m12566a(((Long) obj).longValue(), i);
        } else if (obj instanceof Float) {
            m12569a(((Float) obj).floatValue(), i);
        } else if (obj instanceof Double) {
            m12570a(((Double) obj).doubleValue(), i);
        } else if (obj instanceof String) {
            m12562a((String) obj, i);
        } else if (obj instanceof Map) {
            m12560a((Map) obj, i);
        } else if (obj instanceof List) {
            m12561a((Collection) ((List) obj), i);
        } else if (obj instanceof JceStruct) {
            m12565a((JceStruct) obj, i);
        } else if (obj instanceof byte[]) {
            m12557a((byte[]) obj, i);
        } else if (obj instanceof boolean[]) {
            m12550a((boolean[]) obj, i);
        } else if (obj instanceof short[]) {
            m12551a((short[]) obj, i);
        } else if (obj instanceof int[]) {
            m12554a((int[]) obj, i);
        } else if (obj instanceof long[]) {
            m12553a((long[]) obj, i);
        } else if (obj instanceof float[]) {
            m12555a((float[]) obj, i);
        } else if (obj instanceof double[]) {
            m12556a((double[]) obj, i);
        } else if (obj.getClass().isArray()) {
            m12552a((Object[]) obj, i);
        } else if (obj instanceof Collection) {
            m12561a((Collection) obj, i);
        } else {
            throw new RuntimeException("write object error: unsupport type. " + obj.getClass());
        }
    }

    /* renamed from: a */
    public int m12563a(String str) {
        this.f10183d = str;
        return 0;
    }
}
