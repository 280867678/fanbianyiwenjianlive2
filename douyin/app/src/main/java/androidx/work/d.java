package androidx.work;

import android.annotation.SuppressLint;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.room.TypeConverter;
import com.alipay.sdk.util.g;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: Data.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: b  reason: collision with root package name */
    private static final String f2183b = j.a("Data");

    /* renamed from: c  reason: collision with root package name */
    public static final d f2184c = new a().a();
    @SuppressLint({"MinMaxConstant"})

    /* renamed from: d  reason: collision with root package name */
    public static final int f2185d = 10240;

    /* renamed from: a  reason: collision with root package name */
    Map<String, Object> f2186a;

    /* compiled from: Data.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private Map<String, Object> f2187a = new HashMap();

        @NonNull
        public a a(@NonNull String str, boolean z) {
            this.f2187a.put(str, Boolean.valueOf(z));
            return this;
        }

        @NonNull
        public a a(@NonNull String str, @NonNull boolean[] zArr) {
            this.f2187a.put(str, d.a(zArr));
            return this;
        }

        @NonNull
        public a a(@NonNull String str, byte b2) {
            this.f2187a.put(str, Byte.valueOf(b2));
            return this;
        }

        @NonNull
        public a a(@NonNull String str, @NonNull byte[] bArr) {
            this.f2187a.put(str, d.a(bArr));
            return this;
        }

        @NonNull
        public a a(@NonNull String str, int i) {
            this.f2187a.put(str, Integer.valueOf(i));
            return this;
        }

        @NonNull
        public a a(@NonNull String str, @NonNull int[] iArr) {
            this.f2187a.put(str, d.a(iArr));
            return this;
        }

        @NonNull
        public a a(@NonNull String str, long j) {
            this.f2187a.put(str, Long.valueOf(j));
            return this;
        }

        @NonNull
        public a a(@NonNull String str, @NonNull long[] jArr) {
            this.f2187a.put(str, d.a(jArr));
            return this;
        }

        @NonNull
        public a a(@NonNull String str, float f) {
            this.f2187a.put(str, Float.valueOf(f));
            return this;
        }

        @NonNull
        public a a(@NonNull String str, @NonNull float[] fArr) {
            this.f2187a.put(str, d.a(fArr));
            return this;
        }

        @NonNull
        public a a(@NonNull String str, double d2) {
            this.f2187a.put(str, Double.valueOf(d2));
            return this;
        }

        @NonNull
        public a a(@NonNull String str, @NonNull double[] dArr) {
            this.f2187a.put(str, d.a(dArr));
            return this;
        }

        @NonNull
        public a a(@NonNull String str, @Nullable String str2) {
            this.f2187a.put(str, str2);
            return this;
        }

        @NonNull
        public a a(@NonNull String str, @NonNull String[] strArr) {
            this.f2187a.put(str, strArr);
            return this;
        }

        @NonNull
        public a a(@NonNull d dVar) {
            a(dVar.f2186a);
            return this;
        }

        @NonNull
        public a a(@NonNull Map<String, Object> map) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                a(entry.getKey(), entry.getValue());
            }
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public a a(@NonNull String str, @Nullable Object obj) {
            if (obj == null) {
                this.f2187a.put(str, null);
            } else {
                Class<?> cls = obj.getClass();
                if (cls == Boolean.class || cls == Byte.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == String.class || cls == Boolean[].class || cls == Byte[].class || cls == Integer[].class || cls == Long[].class || cls == Float[].class || cls == Double[].class || cls == String[].class) {
                    this.f2187a.put(str, obj);
                } else if (cls == boolean[].class) {
                    this.f2187a.put(str, d.a((boolean[]) obj));
                } else if (cls == byte[].class) {
                    this.f2187a.put(str, d.a((byte[]) obj));
                } else if (cls == int[].class) {
                    this.f2187a.put(str, d.a((int[]) obj));
                } else if (cls == long[].class) {
                    this.f2187a.put(str, d.a((long[]) obj));
                } else if (cls == float[].class) {
                    this.f2187a.put(str, d.a((float[]) obj));
                } else if (cls == double[].class) {
                    this.f2187a.put(str, d.a((double[]) obj));
                } else {
                    throw new IllegalArgumentException(String.format("Key %s has invalid type %s", str, cls));
                }
            }
            return this;
        }

        @NonNull
        public d a() {
            d dVar = new d(this.f2187a);
            d.a(dVar);
            return dVar;
        }
    }

    d() {
    }

    public boolean a(@NonNull String str, boolean z) {
        Object obj = this.f2186a.get(str);
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : z;
    }

    @Nullable
    public byte[] b(@NonNull String str) {
        Object obj = this.f2186a.get(str);
        if (!(obj instanceof Byte[])) {
            return null;
        }
        Byte[] bArr = (Byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            bArr2[i] = bArr[i].byteValue();
        }
        return bArr2;
    }

    @Nullable
    public double[] c(@NonNull String str) {
        Object obj = this.f2186a.get(str);
        if (!(obj instanceof Double[])) {
            return null;
        }
        Double[] dArr = (Double[]) obj;
        double[] dArr2 = new double[dArr.length];
        for (int i = 0; i < dArr.length; i++) {
            dArr2[i] = dArr[i].doubleValue();
        }
        return dArr2;
    }

    @Nullable
    public float[] d(@NonNull String str) {
        Object obj = this.f2186a.get(str);
        if (!(obj instanceof Float[])) {
            return null;
        }
        Float[] fArr = (Float[]) obj;
        float[] fArr2 = new float[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            fArr2[i] = fArr[i].floatValue();
        }
        return fArr2;
    }

    @Nullable
    public int[] e(@NonNull String str) {
        Object obj = this.f2186a.get(str);
        if (!(obj instanceof Integer[])) {
            return null;
        }
        Integer[] numArr = (Integer[]) obj;
        int[] iArr = new int[numArr.length];
        for (int i = 0; i < numArr.length; i++) {
            iArr[i] = numArr[i].intValue();
        }
        return iArr;
    }

    public boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        Set<String> keySet = this.f2186a.keySet();
        if (!keySet.equals(dVar.f2186a.keySet())) {
            return false;
        }
        for (String str : keySet) {
            Object obj2 = this.f2186a.get(str);
            Object obj3 = dVar.f2186a.get(str);
            if (obj2 == null || obj3 == null) {
                if (obj2 == obj3) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
            } else if (!(obj2 instanceof Object[]) || !(obj3 instanceof Object[])) {
                z = obj2.equals(obj3);
                continue;
            } else {
                z = Arrays.deepEquals((Object[]) obj2, (Object[]) obj3);
                continue;
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    @Nullable
    public long[] f(@NonNull String str) {
        Object obj = this.f2186a.get(str);
        if (!(obj instanceof Long[])) {
            return null;
        }
        Long[] lArr = (Long[]) obj;
        long[] jArr = new long[lArr.length];
        for (int i = 0; i < lArr.length; i++) {
            jArr[i] = lArr[i].longValue();
        }
        return jArr;
    }

    @Nullable
    public String g(@NonNull String str) {
        Object obj = this.f2186a.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    public String[] h(@NonNull String str) {
        Object obj = this.f2186a.get(str);
        if (obj instanceof String[]) {
            return (String[]) obj;
        }
        return null;
    }

    public int hashCode() {
        return this.f2186a.hashCode() * 31;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("Data {");
        if (!this.f2186a.isEmpty()) {
            for (String str : this.f2186a.keySet()) {
                sb.append(str);
                sb.append(" : ");
                Object obj = this.f2186a.get(str);
                if (obj instanceof Object[]) {
                    sb.append(Arrays.toString((Object[]) obj));
                } else {
                    sb.append(obj);
                }
                sb.append(", ");
            }
        }
        sb.append(g.f3195d);
        return sb.toString();
    }

    public d(@NonNull d dVar) {
        this.f2186a = new HashMap(dVar.f2186a);
    }

    d(@NonNull Map<String, ?> map) {
        this.f2186a = new HashMap(map);
    }

    @Nullable
    public boolean[] a(@NonNull String str) {
        Object obj = this.f2186a.get(str);
        if (!(obj instanceof Boolean[])) {
            return null;
        }
        Boolean[] boolArr = (Boolean[]) obj;
        boolean[] zArr = new boolean[boolArr.length];
        for (int i = 0; i < boolArr.length; i++) {
            zArr[i] = boolArr[i].booleanValue();
        }
        return zArr;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @VisibleForTesting
    public int b() {
        return this.f2186a.size();
    }

    @NonNull
    public byte[] c() {
        return a(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x006b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x005d -> B:29:0x0062). Please submit an issue!!! */
    @androidx.annotation.NonNull
    @androidx.room.TypeConverter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.work.d b(@androidx.annotation.NonNull byte[] r7) {
        /*
            java.lang.String r0 = "Error in Data#fromByteArray: "
            int r1 = r7.length
            r2 = 10240(0x2800, float:1.4349E-41)
            if (r1 > r2) goto L_0x0080
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream
            r2.<init>(r7)
            r7 = 0
            java.io.ObjectInputStream r3 = new java.io.ObjectInputStream     // Catch: all -> 0x003d, ClassNotFoundException -> 0x0041, IOException -> 0x0043
            r3.<init>(r2)     // Catch: all -> 0x003d, ClassNotFoundException -> 0x0041, IOException -> 0x0043
            int r7 = r3.readInt()     // Catch: ClassNotFoundException -> 0x0039, IOException -> 0x003b, all -> 0x0068
        L_0x001b:
            if (r7 <= 0) goto L_0x002b
            java.lang.String r4 = r3.readUTF()     // Catch: ClassNotFoundException -> 0x0039, IOException -> 0x003b, all -> 0x0068
            java.lang.Object r5 = r3.readObject()     // Catch: ClassNotFoundException -> 0x0039, IOException -> 0x003b, all -> 0x0068
            r1.put(r4, r5)     // Catch: ClassNotFoundException -> 0x0039, IOException -> 0x003b, all -> 0x0068
            int r7 = r7 + (-1)
            goto L_0x001b
        L_0x002b:
            r3.close()     // Catch: IOException -> 0x002f
            goto L_0x0035
        L_0x002f:
            r7 = move-exception
            java.lang.String r3 = androidx.work.d.f2183b
            android.util.Log.e(r3, r0, r7)
        L_0x0035:
            r2.close()     // Catch: IOException -> 0x005c
            goto L_0x0062
        L_0x0039:
            r7 = move-exception
            goto L_0x0047
        L_0x003b:
            r7 = move-exception
            goto L_0x0047
        L_0x003d:
            r1 = move-exception
            r3 = r7
            r7 = r1
            goto L_0x0069
        L_0x0041:
            r3 = move-exception
            goto L_0x0044
        L_0x0043:
            r3 = move-exception
        L_0x0044:
            r6 = r3
            r3 = r7
            r7 = r6
        L_0x0047:
            java.lang.String r4 = androidx.work.d.f2183b     // Catch: all -> 0x0068
            android.util.Log.e(r4, r0, r7)     // Catch: all -> 0x0068
            if (r3 == 0) goto L_0x0058
            r3.close()     // Catch: IOException -> 0x0052
            goto L_0x0058
        L_0x0052:
            r7 = move-exception
            java.lang.String r3 = androidx.work.d.f2183b
            android.util.Log.e(r3, r0, r7)
        L_0x0058:
            r2.close()     // Catch: IOException -> 0x005c
            goto L_0x0062
        L_0x005c:
            r7 = move-exception
            java.lang.String r2 = androidx.work.d.f2183b
            android.util.Log.e(r2, r0, r7)
        L_0x0062:
            androidx.work.d r7 = new androidx.work.d
            r7.<init>(r1)
            return r7
        L_0x0068:
            r7 = move-exception
        L_0x0069:
            if (r3 == 0) goto L_0x0075
            r3.close()     // Catch: IOException -> 0x006f
            goto L_0x0075
        L_0x006f:
            r1 = move-exception
            java.lang.String r3 = androidx.work.d.f2183b
            android.util.Log.e(r3, r0, r1)
        L_0x0075:
            r2.close()     // Catch: IOException -> 0x0079
            goto L_0x007f
        L_0x0079:
            r1 = move-exception
            java.lang.String r2 = androidx.work.d.f2183b
            android.util.Log.e(r2, r0, r1)
        L_0x007f:
            throw r7
        L_0x0080:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "Data cannot occupy more than 10240 bytes when serialized"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.d.b(byte[]):androidx.work.d");
    }

    public byte a(@NonNull String str, byte b2) {
        Object obj = this.f2186a.get(str);
        return obj instanceof Byte ? ((Byte) obj).byteValue() : b2;
    }

    public int a(@NonNull String str, int i) {
        Object obj = this.f2186a.get(str);
        return obj instanceof Integer ? ((Integer) obj).intValue() : i;
    }

    public long a(@NonNull String str, long j) {
        Object obj = this.f2186a.get(str);
        return obj instanceof Long ? ((Long) obj).longValue() : j;
    }

    public float a(@NonNull String str, float f) {
        Object obj = this.f2186a.get(str);
        return obj instanceof Float ? ((Float) obj).floatValue() : f;
    }

    public double a(@NonNull String str, double d2) {
        Object obj = this.f2186a.get(str);
        return obj instanceof Double ? ((Double) obj).doubleValue() : d2;
    }

    @NonNull
    public Map<String, Object> a() {
        return Collections.unmodifiableMap(this.f2186a);
    }

    public <T> boolean a(@NonNull String str, @NonNull Class<T> cls) {
        Object obj = this.f2186a.get(str);
        return obj != null && cls.isAssignableFrom(obj.getClass());
    }

    @NonNull
    @TypeConverter
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static byte[] a(@NonNull d dVar) {
        Throwable th;
        ObjectOutputStream objectOutputStream;
        IOException e;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream2 = null;
        try {
            try {
                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            } catch (Throwable th2) {
                th = th2;
                objectOutputStream = null;
            }
        } catch (IOException e2) {
            e = e2;
        }
        try {
            objectOutputStream.writeInt(dVar.b());
            for (Map.Entry<String, Object> entry : dVar.f2186a.entrySet()) {
                objectOutputStream.writeUTF(entry.getKey());
                objectOutputStream.writeObject(entry.getValue());
            }
            try {
                objectOutputStream.close();
            } catch (IOException e3) {
                Log.e(f2183b, "Error in Data#toByteArray: ", e3);
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException e4) {
                Log.e(f2183b, "Error in Data#toByteArray: ", e4);
            }
            if (byteArrayOutputStream.size() <= 10240) {
                return byteArrayOutputStream.toByteArray();
            }
            throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
        } catch (IOException e5) {
            e = e5;
            objectOutputStream2 = objectOutputStream;
            Log.e(f2183b, "Error in Data#toByteArray: ", e);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (objectOutputStream2 != null) {
                try {
                    objectOutputStream2.close();
                } catch (IOException e6) {
                    Log.e(f2183b, "Error in Data#toByteArray: ", e6);
                }
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException e7) {
                Log.e(f2183b, "Error in Data#toByteArray: ", e7);
            }
            return byteArray;
        } catch (Throwable th3) {
            th = th3;
            if (objectOutputStream != null) {
                try {
                    objectOutputStream.close();
                } catch (IOException e8) {
                    Log.e(f2183b, "Error in Data#toByteArray: ", e8);
                }
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException e9) {
                Log.e(f2183b, "Error in Data#toByteArray: ", e9);
            }
            throw th;
        }
    }

    @NonNull
    static Boolean[] a(@NonNull boolean[] zArr) {
        Boolean[] boolArr = new Boolean[zArr.length];
        for (int i = 0; i < zArr.length; i++) {
            boolArr[i] = Boolean.valueOf(zArr[i]);
        }
        return boolArr;
    }

    @NonNull
    static Byte[] a(@NonNull byte[] bArr) {
        Byte[] bArr2 = new Byte[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            bArr2[i] = Byte.valueOf(bArr[i]);
        }
        return bArr2;
    }

    @NonNull
    static Integer[] a(@NonNull int[] iArr) {
        Integer[] numArr = new Integer[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            numArr[i] = Integer.valueOf(iArr[i]);
        }
        return numArr;
    }

    @NonNull
    static Long[] a(@NonNull long[] jArr) {
        Long[] lArr = new Long[jArr.length];
        for (int i = 0; i < jArr.length; i++) {
            lArr[i] = Long.valueOf(jArr[i]);
        }
        return lArr;
    }

    @NonNull
    static Float[] a(@NonNull float[] fArr) {
        Float[] fArr2 = new Float[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            fArr2[i] = Float.valueOf(fArr[i]);
        }
        return fArr2;
    }

    @NonNull
    static Double[] a(@NonNull double[] dArr) {
        Double[] dArr2 = new Double[dArr.length];
        for (int i = 0; i < dArr.length; i++) {
            dArr2[i] = Double.valueOf(dArr[i]);
        }
        return dArr2;
    }
}
