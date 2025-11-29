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

/* compiled from: JceInputStream.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public ByteBuffer f6223a;

    /* renamed from: b  reason: collision with root package name */
    public String f6224b = "GBK";

    /* compiled from: JceInputStream.java */
    /* renamed from: com.tencent.beacon.pack.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0043a {

        /* renamed from: a  reason: collision with root package name */
        public byte f6225a;

        /* renamed from: b  reason: collision with root package name */
        public int f6226b;
    }

    public a() {
    }

    private int b(C0043a aVar) {
        return a(aVar, this.f6223a.duplicate());
    }

    public void a(byte[] bArr) {
        this.f6223a = ByteBuffer.wrap(bArr);
    }

    public static int a(C0043a aVar, ByteBuffer byteBuffer) {
        byte b2 = byteBuffer.get();
        aVar.f6225a = (byte) (b2 & 15);
        aVar.f6226b = (b2 & 240) >> 4;
        if (aVar.f6226b != 15) {
            return 1;
        }
        aVar.f6226b = byteBuffer.get() & Constants.UNKNOWN;
        return 2;
    }

    private void b(int i2) {
        ByteBuffer byteBuffer = this.f6223a;
        byteBuffer.position(byteBuffer.position() + i2);
    }

    public a(byte[] bArr) {
        this.f6223a = ByteBuffer.wrap(bArr);
    }

    private void b() {
        C0043a aVar = new C0043a();
        a(aVar);
        a(aVar.f6225a);
    }

    public a(byte[] bArr, int i2) {
        this.f6223a = ByteBuffer.wrap(bArr);
        this.f6223a.position(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> T[] b(T t, int i2, boolean z) {
        if (a(i2)) {
            C0043a aVar = new C0043a();
            a(aVar);
            if (aVar.f6225a == 9) {
                int a2 = a(0, 0, true);
                if (a2 >= 0) {
                    T[] tArr = (T[]) ((Object[]) Array.newInstance(t.getClass(), a2));
                    for (int i3 = 0; i3 < a2; i3++) {
                        tArr[i3] = a((a) t, 0, true);
                    }
                    return tArr;
                }
                throw new RuntimeException("size invalid: " + a2);
            }
            throw new RuntimeException("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    public void a(C0043a aVar) {
        a(aVar, this.f6223a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
        if (r6 != r1.f6226b) goto L_?;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0019, code lost:
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(int r6) {
        /*
            r5 = this;
            r0 = 0
            com.tencent.beacon.pack.a$a r1 = new com.tencent.beacon.pack.a$a     // Catch: BufferUnderflowException | RuntimeException -> 0x0024
            r1.<init>()     // Catch: BufferUnderflowException | RuntimeException -> 0x0024
        L_0x0006:
            int r2 = r5.b(r1)     // Catch: BufferUnderflowException | RuntimeException -> 0x0024
            byte r3 = r1.f6225a     // Catch: BufferUnderflowException | RuntimeException -> 0x0024
            r4 = 11
            if (r3 != r4) goto L_0x0011
            return r0
        L_0x0011:
            int r3 = r1.f6226b     // Catch: BufferUnderflowException | RuntimeException -> 0x0024
            if (r6 > r3) goto L_0x001b
            int r1 = r1.f6226b     // Catch: BufferUnderflowException | RuntimeException -> 0x0024
            if (r6 != r1) goto L_0x001a
            r0 = 1
        L_0x001a:
            return r0
        L_0x001b:
            r5.b(r2)     // Catch: BufferUnderflowException | RuntimeException -> 0x0024
            byte r2 = r1.f6225a     // Catch: BufferUnderflowException | RuntimeException -> 0x0024
            r5.a(r2)     // Catch: BufferUnderflowException | RuntimeException -> 0x0024
            goto L_0x0006
        L_0x0024:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.beacon.pack.a.a(int):boolean");
    }

    public void a() {
        C0043a aVar = new C0043a();
        do {
            a(aVar);
            a(aVar.f6225a);
        } while (aVar.f6225a != 11);
    }

    private void a(byte b2) {
        int i2 = 0;
        switch (b2) {
            case 0:
                b(1);
                return;
            case 1:
                b(2);
                return;
            case 2:
                b(4);
                return;
            case 3:
                b(8);
                return;
            case 4:
                b(4);
                return;
            case 5:
                b(8);
                return;
            case 6:
                int i3 = this.f6223a.get();
                if (i3 < 0) {
                    i3 += 256;
                }
                b(i3);
                return;
            case 7:
                b(this.f6223a.getInt());
                return;
            case 8:
                int a2 = a(0, 0, true);
                while (i2 < a2 * 2) {
                    b();
                    i2++;
                }
                return;
            case 9:
                int a3 = a(0, 0, true);
                while (i2 < a3) {
                    b();
                    i2++;
                }
                return;
            case 10:
                a();
                return;
            case 11:
            case 12:
                return;
            case 13:
                C0043a aVar = new C0043a();
                a(aVar);
                if (aVar.f6225a == 0) {
                    b(a(0, 0, true));
                    return;
                }
                throw new RuntimeException("skipField with invalid type, type value: " + ((int) b2) + ", " + ((int) aVar.f6225a));
            default:
                throw new RuntimeException("invalid type.");
        }
    }

    public boolean a(boolean z, int i2, boolean z2) {
        return a((byte) 0, i2, z2) != 0;
    }

    public byte a(byte b2, int i2, boolean z) {
        if (a(i2)) {
            C0043a aVar = new C0043a();
            a(aVar);
            byte b3 = aVar.f6225a;
            if (b3 == 0) {
                return this.f6223a.get();
            }
            if (b3 == 12) {
                return (byte) 0;
            }
            throw new RuntimeException("type mismatch.");
        } else if (!z) {
            return b2;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    public short a(short s, int i2, boolean z) {
        if (a(i2)) {
            C0043a aVar = new C0043a();
            a(aVar);
            byte b2 = aVar.f6225a;
            if (b2 == 0) {
                return this.f6223a.get();
            }
            if (b2 == 1) {
                return this.f6223a.getShort();
            }
            if (b2 == 12) {
                return (short) 0;
            }
            throw new RuntimeException("type mismatch.");
        } else if (!z) {
            return s;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    public int a(int i2, int i3, boolean z) {
        if (a(i3)) {
            C0043a aVar = new C0043a();
            a(aVar);
            byte b2 = aVar.f6225a;
            if (b2 == 0) {
                return this.f6223a.get();
            }
            if (b2 == 1) {
                return this.f6223a.getShort();
            }
            if (b2 == 2) {
                return this.f6223a.getInt();
            }
            if (b2 == 12) {
                return 0;
            }
            throw new RuntimeException("type mismatch.");
        } else if (!z) {
            return i2;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    public long a(long j, int i2, boolean z) {
        int i3;
        if (a(i2)) {
            C0043a aVar = new C0043a();
            a(aVar);
            byte b2 = aVar.f6225a;
            if (b2 == 12) {
                return 0L;
            }
            if (b2 == 0) {
                i3 = this.f6223a.get();
            } else if (b2 == 1) {
                i3 = this.f6223a.getShort();
            } else if (b2 == 2) {
                i3 = this.f6223a.getInt();
            } else if (b2 == 3) {
                return this.f6223a.getLong();
            } else {
                throw new RuntimeException("type mismatch.");
            }
            return i3;
        } else if (!z) {
            return j;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    public float a(float f2, int i2, boolean z) {
        if (a(i2)) {
            C0043a aVar = new C0043a();
            a(aVar);
            byte b2 = aVar.f6225a;
            if (b2 == 4) {
                return this.f6223a.getFloat();
            }
            if (b2 == 12) {
                return 0.0f;
            }
            throw new RuntimeException("type mismatch.");
        } else if (!z) {
            return f2;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    public double a(double d2, int i2, boolean z) {
        if (a(i2)) {
            C0043a aVar = new C0043a();
            a(aVar);
            byte b2 = aVar.f6225a;
            if (b2 == 4) {
                return this.f6223a.getFloat();
            }
            if (b2 == 5) {
                return this.f6223a.getDouble();
            }
            if (b2 == 12) {
                return 0.0d;
            }
            throw new RuntimeException("type mismatch.");
        } else if (!z) {
            return d2;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    public String a(int i2, boolean z) {
        if (a(i2)) {
            C0043a aVar = new C0043a();
            a(aVar);
            byte b2 = aVar.f6225a;
            if (b2 == 6) {
                int i3 = this.f6223a.get();
                if (i3 < 0) {
                    i3 += 256;
                }
                byte[] bArr = new byte[i3];
                this.f6223a.get(bArr);
                try {
                    return new String(bArr, this.f6224b);
                } catch (UnsupportedEncodingException unused) {
                    return new String(bArr, Charset.forName("UTF-8"));
                }
            } else if (b2 == 7) {
                int i4 = this.f6223a.getInt();
                if (i4 > 104857600 || i4 < 0 || i4 > this.f6223a.capacity()) {
                    throw new RuntimeException("String too long: " + i4);
                }
                byte[] bArr2 = new byte[i4];
                this.f6223a.get(bArr2);
                try {
                    return new String(bArr2, this.f6224b);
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

    public <K, V> HashMap<K, V> a(Map<K, V> map, int i2, boolean z) {
        return (HashMap) a(new HashMap(), map, i2, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> Map<K, V> a(Map<K, V> map, Map<K, V> map2, int i2, boolean z) {
        if (map2 == null || map2.isEmpty()) {
            return new HashMap();
        }
        Map.Entry<K, V> next = map2.entrySet().iterator().next();
        K key = next.getKey();
        V value = next.getValue();
        if (a(i2)) {
            C0043a aVar = new C0043a();
            a(aVar);
            if (aVar.f6225a == 8) {
                int a2 = a(0, 0, true);
                if (a2 >= 0) {
                    for (int i3 = 0; i3 < a2; i3++) {
                        map.put(a((a) key, 0, true), a((a) value, 1, true));
                    }
                } else {
                    throw new RuntimeException("size invalid: " + a2);
                }
            } else {
                throw new RuntimeException("type mismatch.");
            }
        } else if (z) {
            throw new RuntimeException("require field not exist.");
        }
        return map;
    }

    public boolean[] a(boolean[] zArr, int i2, boolean z) {
        if (a(i2)) {
            C0043a aVar = new C0043a();
            a(aVar);
            if (aVar.f6225a == 9) {
                int a2 = a(0, 0, true);
                if (a2 >= 0) {
                    boolean[] zArr2 = new boolean[a2];
                    for (int i3 = 0; i3 < a2; i3++) {
                        zArr2[i3] = a(zArr2[0], 0, true);
                    }
                    return zArr2;
                }
                throw new RuntimeException("size invalid: " + a2);
            }
            throw new RuntimeException("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    public byte[] a(byte[] bArr, int i2, boolean z) {
        if (a(i2)) {
            C0043a aVar = new C0043a();
            a(aVar);
            byte b2 = aVar.f6225a;
            if (b2 == 9) {
                int a2 = a(0, 0, true);
                if (a2 < 0 || a2 > this.f6223a.capacity()) {
                    throw new RuntimeException("size invalid: " + a2);
                }
                byte[] bArr2 = new byte[a2];
                for (int i3 = 0; i3 < a2; i3++) {
                    bArr2[i3] = a(bArr2[0], 0, true);
                }
                return bArr2;
            } else if (b2 == 13) {
                C0043a aVar2 = new C0043a();
                a(aVar2);
                if (aVar2.f6225a == 0) {
                    int a3 = a(0, 0, true);
                    if (a3 < 0 || a3 > this.f6223a.capacity()) {
                        throw new RuntimeException("invalid size, tag: " + i2 + ", type: " + ((int) aVar.f6225a) + ", " + ((int) aVar2.f6225a) + ", size: " + a3);
                    }
                    byte[] bArr3 = new byte[a3];
                    this.f6223a.get(bArr3);
                    return bArr3;
                }
                throw new RuntimeException("type mismatch, tag: " + i2 + ", type: " + ((int) aVar.f6225a) + ", " + ((int) aVar2.f6225a));
            } else {
                throw new RuntimeException("type mismatch.");
            }
        } else if (!z) {
            return null;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    public short[] a(short[] sArr, int i2, boolean z) {
        if (a(i2)) {
            C0043a aVar = new C0043a();
            a(aVar);
            if (aVar.f6225a == 9) {
                int a2 = a(0, 0, true);
                if (a2 >= 0) {
                    short[] sArr2 = new short[a2];
                    for (int i3 = 0; i3 < a2; i3++) {
                        sArr2[i3] = a(sArr2[0], 0, true);
                    }
                    return sArr2;
                }
                throw new RuntimeException("size invalid: " + a2);
            }
            throw new RuntimeException("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    public int[] a(int[] iArr, int i2, boolean z) {
        if (a(i2)) {
            C0043a aVar = new C0043a();
            a(aVar);
            if (aVar.f6225a == 9) {
                int a2 = a(0, 0, true);
                if (a2 >= 0) {
                    int[] iArr2 = new int[a2];
                    for (int i3 = 0; i3 < a2; i3++) {
                        iArr2[i3] = a(iArr2[0], 0, true);
                    }
                    return iArr2;
                }
                throw new RuntimeException("size invalid: " + a2);
            }
            throw new RuntimeException("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    public long[] a(long[] jArr, int i2, boolean z) {
        if (a(i2)) {
            C0043a aVar = new C0043a();
            a(aVar);
            if (aVar.f6225a == 9) {
                int a2 = a(0, 0, true);
                if (a2 >= 0) {
                    long[] jArr2 = new long[a2];
                    for (int i3 = 0; i3 < a2; i3++) {
                        jArr2[i3] = a(jArr2[0], 0, true);
                    }
                    return jArr2;
                }
                throw new RuntimeException("size invalid: " + a2);
            }
            throw new RuntimeException("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    public float[] a(float[] fArr, int i2, boolean z) {
        if (a(i2)) {
            C0043a aVar = new C0043a();
            a(aVar);
            if (aVar.f6225a == 9) {
                int a2 = a(0, 0, true);
                if (a2 >= 0) {
                    float[] fArr2 = new float[a2];
                    for (int i3 = 0; i3 < a2; i3++) {
                        fArr2[i3] = a(fArr2[0], 0, true);
                    }
                    return fArr2;
                }
                throw new RuntimeException("size invalid: " + a2);
            }
            throw new RuntimeException("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    public double[] a(double[] dArr, int i2, boolean z) {
        if (a(i2)) {
            C0043a aVar = new C0043a();
            a(aVar);
            if (aVar.f6225a == 9) {
                int a2 = a(0, 0, true);
                if (a2 >= 0) {
                    double[] dArr2 = new double[a2];
                    for (int i3 = 0; i3 < a2; i3++) {
                        dArr2[i3] = a(dArr2[0], 0, true);
                    }
                    return dArr2;
                }
                throw new RuntimeException("size invalid: " + a2);
            }
            throw new RuntimeException("type mismatch.");
        } else if (!z) {
            return null;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    public <T> T[] a(T[] tArr, int i2, boolean z) {
        if (tArr != null && tArr.length != 0) {
            return (T[]) b(tArr[0], i2, z);
        }
        throw new RuntimeException("unable to get type of key and value.");
    }

    public <T> List<T> a(List<T> list, int i2, boolean z) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        Object[] b2 = b(list.get(0), i2, z);
        if (b2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : b2) {
            arrayList.add(obj);
        }
        return arrayList;
    }

    public JceStruct a(JceStruct jceStruct, int i2, boolean z) {
        if (a(i2)) {
            try {
                JceStruct jceStruct2 = (JceStruct) jceStruct.getClass().newInstance();
                C0043a aVar = new C0043a();
                a(aVar);
                if (aVar.f6225a == 10) {
                    jceStruct2.readFrom(this);
                    a();
                    return jceStruct2;
                }
                throw new RuntimeException("type mismatch.");
            } catch (Exception e2) {
                throw new RuntimeException(e2.getMessage());
            }
        } else if (!z) {
            return null;
        } else {
            throw new RuntimeException("require field not exist.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> Object a(T t, int i2, boolean z) {
        if (t instanceof Byte) {
            return Byte.valueOf(a((byte) 0, i2, z));
        }
        if (t instanceof Boolean) {
            return Boolean.valueOf(a(false, i2, z));
        }
        if (t instanceof Short) {
            return Short.valueOf(a((short) 0, i2, z));
        }
        if (t instanceof Integer) {
            return Integer.valueOf(a(0, i2, z));
        }
        if (t instanceof Long) {
            return Long.valueOf(a(0L, i2, z));
        }
        if (t instanceof Float) {
            return Float.valueOf(a(0.0f, i2, z));
        }
        if (t instanceof Double) {
            return Double.valueOf(a(0.0d, i2, z));
        }
        if (t instanceof String) {
            return a(i2, z);
        }
        if (t instanceof Map) {
            return a((Map) t, i2, z);
        }
        if (t instanceof List) {
            return a((List) t, i2, z);
        }
        if (t instanceof JceStruct) {
            return a((JceStruct) t, i2, z);
        }
        if (!t.getClass().isArray()) {
            throw new RuntimeException("read object error: unsupport type.");
        } else if ((t instanceof byte[]) || (t instanceof Byte[])) {
            return a((byte[]) null, i2, z);
        } else {
            if (t instanceof boolean[]) {
                return a((boolean[]) null, i2, z);
            }
            if (t instanceof short[]) {
                return a((short[]) null, i2, z);
            }
            if (t instanceof int[]) {
                return a((int[]) null, i2, z);
            }
            if (t instanceof long[]) {
                return a((long[]) null, i2, z);
            }
            if (t instanceof float[]) {
                return a((float[]) null, i2, z);
            }
            if (t instanceof double[]) {
                return a((double[]) null, i2, z);
            }
            return a((Object[]) t, i2, z);
        }
    }

    public int a(String str) {
        this.f6224b = str;
        return 0;
    }
}
