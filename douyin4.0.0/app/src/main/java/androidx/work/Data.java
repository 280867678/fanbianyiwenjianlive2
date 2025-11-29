package androidx.work;

import android.annotation.SuppressLint;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.room.TypeConverter;
import com.alipay.sdk.util.C1705g;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: androidx.work.d */
/* loaded from: classes.dex */
public final class Data {
    @SuppressLint({"MinMaxConstant"})

    /* renamed from: b */
    public static final int f9484b = 10240;

    /* renamed from: c */
    Map<String, Object> f9486c;

    /* renamed from: d */
    private static final String f9485d = Logger.m34417a("Data");

    /* renamed from: a */
    public static final Data f9483a = new C1300a().m34885a();

    Data() {
    }

    public Data(@NonNull Data dVar) {
        this.f9486c = new HashMap(dVar.f9486c);
    }

    Data(@NonNull Map<String, ?> map) {
        this.f9486c = new HashMap(map);
    }

    /* renamed from: a */
    public boolean m34902a(@NonNull String str, boolean z) {
        Object obj = this.f9486c.get(str);
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : z;
    }

    @Nullable
    /* renamed from: a */
    public boolean[] m34909a(@NonNull String str) {
        Object obj = this.f9486c.get(str);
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

    /* renamed from: a */
    public byte m34908a(@NonNull String str, byte b) {
        Object obj = this.f9486c.get(str);
        return obj instanceof Byte ? ((Byte) obj).byteValue() : b;
    }

    @Nullable
    /* renamed from: b */
    public byte[] m34894b(@NonNull String str) {
        Object obj = this.f9486c.get(str);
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

    /* renamed from: a */
    public int m34905a(@NonNull String str, int i) {
        Object obj = this.f9486c.get(str);
        return obj instanceof Integer ? ((Integer) obj).intValue() : i;
    }

    @Nullable
    /* renamed from: c */
    public int[] m34891c(@NonNull String str) {
        Object obj = this.f9486c.get(str);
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

    /* renamed from: a */
    public long m34904a(@NonNull String str, long j) {
        Object obj = this.f9486c.get(str);
        return obj instanceof Long ? ((Long) obj).longValue() : j;
    }

    @Nullable
    /* renamed from: d */
    public long[] m34890d(@NonNull String str) {
        Object obj = this.f9486c.get(str);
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

    /* renamed from: a */
    public float m34906a(@NonNull String str, float f) {
        Object obj = this.f9486c.get(str);
        return obj instanceof Float ? ((Float) obj).floatValue() : f;
    }

    @Nullable
    /* renamed from: e */
    public float[] m34889e(@NonNull String str) {
        Object obj = this.f9486c.get(str);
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

    /* renamed from: a */
    public double m34907a(@NonNull String str, double d) {
        Object obj = this.f9486c.get(str);
        return obj instanceof Double ? ((Double) obj).doubleValue() : d;
    }

    @Nullable
    /* renamed from: f */
    public double[] m34888f(@NonNull String str) {
        Object obj = this.f9486c.get(str);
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
    /* renamed from: g */
    public String m34887g(@NonNull String str) {
        Object obj = this.f9486c.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    /* renamed from: h */
    public String[] m34886h(@NonNull String str) {
        Object obj = this.f9486c.get(str);
        if (obj instanceof String[]) {
            return (String[]) obj;
        }
        return null;
    }

    @NonNull
    /* renamed from: a */
    public Map<String, Object> m34911a() {
        return Collections.unmodifiableMap(this.f9486c);
    }

    @NonNull
    /* renamed from: b */
    public byte[] m34895b() {
        return m34910a(this);
    }

    /* renamed from: a */
    public <T> boolean m34903a(@NonNull String str, @NonNull Class<T> cls) {
        Object obj = this.f9486c.get(str);
        return obj != null && cls.isAssignableFrom(obj.getClass());
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @VisibleForTesting
    /* renamed from: c */
    public int m34892c() {
        return this.f9486c.size();
    }

    @NonNull
    @TypeConverter
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public static byte[] m34910a(@NonNull Data dVar) {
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
            objectOutputStream.writeInt(dVar.m34892c());
            for (Map.Entry<String, Object> entry : dVar.f9486c.entrySet()) {
                objectOutputStream.writeUTF(entry.getKey());
                objectOutputStream.writeObject(entry.getValue());
            }
            try {
                objectOutputStream.close();
            } catch (IOException e3) {
                Log.e(f9485d, "Error in Data#toByteArray: ", e3);
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException e4) {
                Log.e(f9485d, "Error in Data#toByteArray: ", e4);
            }
            if (byteArrayOutputStream.size() <= 10240) {
                return byteArrayOutputStream.toByteArray();
            }
            throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
        } catch (IOException e5) {
            e = e5;
            objectOutputStream2 = objectOutputStream;
            Log.e(f9485d, "Error in Data#toByteArray: ", e);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (objectOutputStream2 != null) {
                try {
                    objectOutputStream2.close();
                } catch (IOException e6) {
                    Log.e(f9485d, "Error in Data#toByteArray: ", e6);
                }
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException e7) {
                Log.e(f9485d, "Error in Data#toByteArray: ", e7);
            }
            return byteArray;
        } catch (Throwable th3) {
            th = th3;
            if (objectOutputStream != null) {
                try {
                    objectOutputStream.close();
                } catch (IOException e8) {
                    Log.e(f9485d, "Error in Data#toByteArray: ", e8);
                }
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException e9) {
                Log.e(f9485d, "Error in Data#toByteArray: ", e9);
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0061 -> B:29:0x0068). Please submit an issue!!! */
    @androidx.annotation.NonNull
    @androidx.room.TypeConverter
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.work.Data m34901a(@androidx.annotation.NonNull byte[] r6) {
        /*
            int r0 = r6.length
            r1 = 10240(0x2800, float:1.4349E-41)
            if (r0 > r1) goto L_0x008a
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream
            r1.<init>(r6)
            r6 = 0
            java.io.ObjectInputStream r2 = new java.io.ObjectInputStream     // Catch: all -> 0x003d, ClassNotFoundException -> 0x0041, IOException -> 0x0043
            r2.<init>(r1)     // Catch: all -> 0x003d, ClassNotFoundException -> 0x0041, IOException -> 0x0043
            int r6 = r2.readInt()     // Catch: ClassNotFoundException -> 0x0039, IOException -> 0x003b, all -> 0x006e
        L_0x0019:
            if (r6 <= 0) goto L_0x0029
            java.lang.String r3 = r2.readUTF()     // Catch: ClassNotFoundException -> 0x0039, IOException -> 0x003b, all -> 0x006e
            java.lang.Object r4 = r2.readObject()     // Catch: ClassNotFoundException -> 0x0039, IOException -> 0x003b, all -> 0x006e
            r0.put(r3, r4)     // Catch: ClassNotFoundException -> 0x0039, IOException -> 0x003b, all -> 0x006e
            int r6 = r6 + (-1)
            goto L_0x0019
        L_0x0029:
            r2.close()     // Catch: IOException -> 0x002d
            goto L_0x0035
        L_0x002d:
            r6 = move-exception
            java.lang.String r2 = androidx.work.Data.f9485d
            java.lang.String r3 = "Error in Data#fromByteArray: "
            android.util.Log.e(r2, r3, r6)
        L_0x0035:
            r1.close()     // Catch: IOException -> 0x0060
            goto L_0x0068
        L_0x0039:
            r6 = move-exception
            goto L_0x0047
        L_0x003b:
            r6 = move-exception
            goto L_0x0047
        L_0x003d:
            r0 = move-exception
            r2 = r6
            r6 = r0
            goto L_0x006f
        L_0x0041:
            r2 = move-exception
            goto L_0x0044
        L_0x0043:
            r2 = move-exception
        L_0x0044:
            r5 = r2
            r2 = r6
            r6 = r5
        L_0x0047:
            java.lang.String r3 = androidx.work.Data.f9485d     // Catch: all -> 0x006e
            java.lang.String r4 = "Error in Data#fromByteArray: "
            android.util.Log.e(r3, r4, r6)     // Catch: all -> 0x006e
            if (r2 == 0) goto L_0x005c
            r2.close()     // Catch: IOException -> 0x0054
            goto L_0x005c
        L_0x0054:
            r6 = move-exception
            java.lang.String r2 = androidx.work.Data.f9485d
            java.lang.String r3 = "Error in Data#fromByteArray: "
            android.util.Log.e(r2, r3, r6)
        L_0x005c:
            r1.close()     // Catch: IOException -> 0x0060
            goto L_0x0068
        L_0x0060:
            r6 = move-exception
            java.lang.String r1 = androidx.work.Data.f9485d
            java.lang.String r2 = "Error in Data#fromByteArray: "
            android.util.Log.e(r1, r2, r6)
        L_0x0068:
            androidx.work.d r6 = new androidx.work.d
            r6.<init>(r0)
            return r6
        L_0x006e:
            r6 = move-exception
        L_0x006f:
            if (r2 == 0) goto L_0x007d
            r2.close()     // Catch: IOException -> 0x0075
            goto L_0x007d
        L_0x0075:
            r0 = move-exception
            java.lang.String r2 = androidx.work.Data.f9485d
            java.lang.String r3 = "Error in Data#fromByteArray: "
            android.util.Log.e(r2, r3, r0)
        L_0x007d:
            r1.close()     // Catch: IOException -> 0x0081
            goto L_0x0089
        L_0x0081:
            r0 = move-exception
            java.lang.String r1 = androidx.work.Data.f9485d
            java.lang.String r2 = "Error in Data#fromByteArray: "
            android.util.Log.e(r1, r2, r0)
        L_0x0089:
            throw r6
        L_0x008a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "Data cannot occupy more than 10240 bytes when serialized"
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.Data.m34901a(byte[]):androidx.work.d");
    }

    public boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Data dVar = (Data) obj;
        Set<String> keySet = this.f9486c.keySet();
        if (!keySet.equals(dVar.f9486c.keySet())) {
            return false;
        }
        for (String str : keySet) {
            Object obj2 = this.f9486c.get(str);
            Object obj3 = dVar.f9486c.get(str);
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

    public int hashCode() {
        return this.f9486c.hashCode() * 31;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("Data {");
        if (!this.f9486c.isEmpty()) {
            for (String str : this.f9486c.keySet()) {
                sb.append(str);
                sb.append(" : ");
                Object obj = this.f9486c.get(str);
                if (obj instanceof Object[]) {
                    sb.append(Arrays.toString((Object[]) obj));
                } else {
                    sb.append(obj);
                }
                sb.append(", ");
            }
        }
        sb.append(C1705g.f11538d);
        return sb.toString();
    }

    @NonNull
    /* renamed from: a */
    static Boolean[] m34896a(@NonNull boolean[] zArr) {
        Boolean[] boolArr = new Boolean[zArr.length];
        for (int i = 0; i < zArr.length; i++) {
            boolArr[i] = Boolean.valueOf(zArr[i]);
        }
        return boolArr;
    }

    @NonNull
    /* renamed from: b */
    static Byte[] m34893b(@NonNull byte[] bArr) {
        Byte[] bArr2 = new Byte[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            bArr2[i] = Byte.valueOf(bArr[i]);
        }
        return bArr2;
    }

    @NonNull
    /* renamed from: a */
    static Integer[] m34898a(@NonNull int[] iArr) {
        Integer[] numArr = new Integer[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            numArr[i] = Integer.valueOf(iArr[i]);
        }
        return numArr;
    }

    @NonNull
    /* renamed from: a */
    static Long[] m34897a(@NonNull long[] jArr) {
        Long[] lArr = new Long[jArr.length];
        for (int i = 0; i < jArr.length; i++) {
            lArr[i] = Long.valueOf(jArr[i]);
        }
        return lArr;
    }

    @NonNull
    /* renamed from: a */
    static Float[] m34899a(@NonNull float[] fArr) {
        Float[] fArr2 = new Float[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            fArr2[i] = Float.valueOf(fArr[i]);
        }
        return fArr2;
    }

    @NonNull
    /* renamed from: a */
    static Double[] m34900a(@NonNull double[] dArr) {
        Double[] dArr2 = new Double[dArr.length];
        for (int i = 0; i < dArr.length; i++) {
            dArr2[i] = Double.valueOf(dArr[i]);
        }
        return dArr2;
    }

    /* compiled from: Data.java */
    /* renamed from: androidx.work.d$a */
    /* loaded from: classes.dex */
    public static final class C1300a {

        /* renamed from: a */
        private Map<String, Object> f9487a = new HashMap();

        @NonNull
        /* renamed from: a */
        public C1300a m34876a(@NonNull String str, boolean z) {
            this.f9487a.put(str, Boolean.valueOf(z));
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1300a m34869a(@NonNull String str, @NonNull boolean[] zArr) {
            this.f9487a.put(str, Data.m34896a(zArr));
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1300a m34883a(@NonNull String str, byte b) {
            this.f9487a.put(str, Byte.valueOf(b));
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1300a m34875a(@NonNull String str, @NonNull byte[] bArr) {
            this.f9487a.put(str, Data.m34893b(bArr));
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1300a m34880a(@NonNull String str, int i) {
            this.f9487a.put(str, Integer.valueOf(i));
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1300a m34872a(@NonNull String str, @NonNull int[] iArr) {
            this.f9487a.put(str, Data.m34898a(iArr));
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1300a m34879a(@NonNull String str, long j) {
            this.f9487a.put(str, Long.valueOf(j));
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1300a m34871a(@NonNull String str, @NonNull long[] jArr) {
            this.f9487a.put(str, Data.m34897a(jArr));
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1300a m34881a(@NonNull String str, float f) {
            this.f9487a.put(str, Float.valueOf(f));
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1300a m34873a(@NonNull String str, @NonNull float[] fArr) {
            this.f9487a.put(str, Data.m34899a(fArr));
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1300a m34882a(@NonNull String str, double d) {
            this.f9487a.put(str, Double.valueOf(d));
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1300a m34874a(@NonNull String str, @NonNull double[] dArr) {
            this.f9487a.put(str, Data.m34900a(dArr));
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1300a m34877a(@NonNull String str, @Nullable String str2) {
            this.f9487a.put(str, str2);
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1300a m34870a(@NonNull String str, @NonNull String[] strArr) {
            this.f9487a.put(str, strArr);
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1300a m34884a(@NonNull Data dVar) {
            m34868a(dVar.f9486c);
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1300a m34868a(@NonNull Map<String, Object> map) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                m34878a(entry.getKey(), entry.getValue());
            }
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: a */
        public C1300a m34878a(@NonNull String str, @Nullable Object obj) {
            if (obj == null) {
                this.f9487a.put(str, null);
            } else {
                Class<?> cls = obj.getClass();
                if (cls == Boolean.class || cls == Byte.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == String.class || cls == Boolean[].class || cls == Byte[].class || cls == Integer[].class || cls == Long[].class || cls == Float[].class || cls == Double[].class || cls == String[].class) {
                    this.f9487a.put(str, obj);
                } else if (cls == boolean[].class) {
                    this.f9487a.put(str, Data.m34896a((boolean[]) obj));
                } else if (cls == byte[].class) {
                    this.f9487a.put(str, Data.m34893b((byte[]) obj));
                } else if (cls == int[].class) {
                    this.f9487a.put(str, Data.m34898a((int[]) obj));
                } else if (cls == long[].class) {
                    this.f9487a.put(str, Data.m34897a((long[]) obj));
                } else if (cls == float[].class) {
                    this.f9487a.put(str, Data.m34899a((float[]) obj));
                } else if (cls == double[].class) {
                    this.f9487a.put(str, Data.m34900a((double[]) obj));
                } else {
                    throw new IllegalArgumentException(String.format("Key %s has invalid type %s", str, cls));
                }
            }
            return this;
        }

        @NonNull
        /* renamed from: a */
        public Data m34885a() {
            Data dVar = new Data(this.f9487a);
            Data.m34910a(dVar);
            return dVar;
        }
    }
}
