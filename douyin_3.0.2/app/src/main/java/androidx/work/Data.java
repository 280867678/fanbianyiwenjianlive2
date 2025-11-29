package androidx.work;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.room.TypeConverter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: androidx.work.d */
/* loaded from: classes.dex */
public final class Data {

    /* renamed from: b */
    public static final int f8086b = 10240;

    /* renamed from: c */
    Map<String, Object> f8088c;

    /* renamed from: d */
    private static final String f8087d = Logger.m30898a("Data");

    /* renamed from: a */
    public static final Data f8085a = new C1116a().m30918a();

    Data() {
    }

    public Data(@NonNull Data dVar) {
        this.f8088c = new HashMap(dVar.f8088c);
    }

    Data(@NonNull Map<String, ?> map) {
        this.f8088c = new HashMap(map);
    }

    /* renamed from: a */
    public boolean m30932a(@NonNull String str, boolean z) {
        Object obj = this.f8088c.get(str);
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : z;
    }

    @Nullable
    /* renamed from: a */
    public boolean[] m30937a(@NonNull String str) {
        Object obj = this.f8088c.get(str);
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
    public int m30934a(@NonNull String str, int i) {
        Object obj = this.f8088c.get(str);
        return obj instanceof Integer ? ((Integer) obj).intValue() : i;
    }

    @Nullable
    /* renamed from: b */
    public int[] m30924b(@NonNull String str) {
        Object obj = this.f8088c.get(str);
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
    public long m30933a(@NonNull String str, long j) {
        Object obj = this.f8088c.get(str);
        return obj instanceof Long ? ((Long) obj).longValue() : j;
    }

    @Nullable
    /* renamed from: c */
    public long[] m30923c(@NonNull String str) {
        Object obj = this.f8088c.get(str);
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
    public float m30935a(@NonNull String str, float f) {
        Object obj = this.f8088c.get(str);
        return obj instanceof Float ? ((Float) obj).floatValue() : f;
    }

    @Nullable
    /* renamed from: d */
    public float[] m30922d(@NonNull String str) {
        Object obj = this.f8088c.get(str);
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
    public double m30936a(@NonNull String str, double d) {
        Object obj = this.f8088c.get(str);
        return obj instanceof Double ? ((Double) obj).doubleValue() : d;
    }

    @Nullable
    /* renamed from: e */
    public double[] m30921e(@NonNull String str) {
        Object obj = this.f8088c.get(str);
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
    /* renamed from: f */
    public String m30920f(@NonNull String str) {
        Object obj = this.f8088c.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    /* renamed from: g */
    public String[] m30919g(@NonNull String str) {
        Object obj = this.f8088c.get(str);
        if (obj instanceof String[]) {
            return (String[]) obj;
        }
        return null;
    }

    @NonNull
    /* renamed from: a */
    public Map<String, Object> m30939a() {
        return Collections.unmodifiableMap(this.f8088c);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @VisibleForTesting
    /* renamed from: b */
    public int m30925b() {
        return this.f8088c.size();
    }

    @NonNull
    @TypeConverter
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public static byte[] m30938a(@NonNull Data dVar) throws IllegalStateException {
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
            objectOutputStream.writeInt(dVar.m30925b());
            for (Map.Entry<String, Object> entry : dVar.f8088c.entrySet()) {
                objectOutputStream.writeUTF(entry.getKey());
                objectOutputStream.writeObject(entry.getValue());
            }
            try {
                objectOutputStream.close();
            } catch (IOException e3) {
                Log.e(f8087d, "Error in Data#toByteArray: ", e3);
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException e4) {
                Log.e(f8087d, "Error in Data#toByteArray: ", e4);
            }
            if (byteArrayOutputStream.size() <= 10240) {
                return byteArrayOutputStream.toByteArray();
            }
            throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
        } catch (IOException e5) {
            e = e5;
            objectOutputStream2 = objectOutputStream;
            Log.e(f8087d, "Error in Data#toByteArray: ", e);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (objectOutputStream2 != null) {
                try {
                    objectOutputStream2.close();
                } catch (IOException e6) {
                    Log.e(f8087d, "Error in Data#toByteArray: ", e6);
                }
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException e7) {
                Log.e(f8087d, "Error in Data#toByteArray: ", e7);
            }
            return byteArray;
        } catch (Throwable th3) {
            th = th3;
            if (objectOutputStream != null) {
                try {
                    objectOutputStream.close();
                } catch (IOException e8) {
                    Log.e(f8087d, "Error in Data#toByteArray: ", e8);
                }
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException e9) {
                Log.e(f8087d, "Error in Data#toByteArray: ", e9);
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0061 -> B:29:0x0068). Please submit an issue!!! */
    @androidx.annotation.NonNull
    @androidx.room.TypeConverter
    @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.work.Data m30931a(@androidx.annotation.NonNull byte[] r6) throws java.lang.IllegalStateException {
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
            java.lang.String r2 = androidx.work.Data.f8087d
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
            java.lang.String r3 = androidx.work.Data.f8087d     // Catch: all -> 0x006e
            java.lang.String r4 = "Error in Data#fromByteArray: "
            android.util.Log.e(r3, r4, r6)     // Catch: all -> 0x006e
            if (r2 == 0) goto L_0x005c
            r2.close()     // Catch: IOException -> 0x0054
            goto L_0x005c
        L_0x0054:
            r6 = move-exception
            java.lang.String r2 = androidx.work.Data.f8087d
            java.lang.String r3 = "Error in Data#fromByteArray: "
            android.util.Log.e(r2, r3, r6)
        L_0x005c:
            r1.close()     // Catch: IOException -> 0x0060
            goto L_0x0068
        L_0x0060:
            r6 = move-exception
            java.lang.String r1 = androidx.work.Data.f8087d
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
            java.lang.String r2 = androidx.work.Data.f8087d
            java.lang.String r3 = "Error in Data#fromByteArray: "
            android.util.Log.e(r2, r3, r0)
        L_0x007d:
            r1.close()     // Catch: IOException -> 0x0081
            goto L_0x0089
        L_0x0081:
            r0 = move-exception
            java.lang.String r1 = androidx.work.Data.f8087d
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.Data.m30931a(byte[]):androidx.work.d");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f8088c.equals(((Data) obj).f8088c);
    }

    public int hashCode() {
        return this.f8088c.hashCode() * 31;
    }

    @NonNull
    /* renamed from: a */
    static Boolean[] m30926a(@NonNull boolean[] zArr) {
        Boolean[] boolArr = new Boolean[zArr.length];
        for (int i = 0; i < zArr.length; i++) {
            boolArr[i] = Boolean.valueOf(zArr[i]);
        }
        return boolArr;
    }

    @NonNull
    /* renamed from: a */
    static Integer[] m30928a(@NonNull int[] iArr) {
        Integer[] numArr = new Integer[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            numArr[i] = Integer.valueOf(iArr[i]);
        }
        return numArr;
    }

    @NonNull
    /* renamed from: a */
    static Long[] m30927a(@NonNull long[] jArr) {
        Long[] lArr = new Long[jArr.length];
        for (int i = 0; i < jArr.length; i++) {
            lArr[i] = Long.valueOf(jArr[i]);
        }
        return lArr;
    }

    @NonNull
    /* renamed from: a */
    static Float[] m30929a(@NonNull float[] fArr) {
        Float[] fArr2 = new Float[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            fArr2[i] = Float.valueOf(fArr[i]);
        }
        return fArr2;
    }

    @NonNull
    /* renamed from: a */
    static Double[] m30930a(@NonNull double[] dArr) {
        Double[] dArr2 = new Double[dArr.length];
        for (int i = 0; i < dArr.length; i++) {
            dArr2[i] = Double.valueOf(dArr[i]);
        }
        return dArr2;
    }

    /* compiled from: Data.java */
    /* renamed from: androidx.work.d$a */
    /* loaded from: classes.dex */
    public static final class C1116a {

        /* renamed from: a */
        private Map<String, Object> f8089a = new HashMap();

        @NonNull
        /* renamed from: a */
        public C1116a m30910a(@NonNull String str, boolean z) {
            this.f8089a.put(str, Boolean.valueOf(z));
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1116a m30904a(@NonNull String str, @NonNull boolean[] zArr) {
            this.f8089a.put(str, Data.m30926a(zArr));
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1116a m30914a(@NonNull String str, int i) {
            this.f8089a.put(str, Integer.valueOf(i));
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1116a m30907a(@NonNull String str, @NonNull int[] iArr) {
            this.f8089a.put(str, Data.m30928a(iArr));
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1116a m30913a(@NonNull String str, long j) {
            this.f8089a.put(str, Long.valueOf(j));
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1116a m30906a(@NonNull String str, @NonNull long[] jArr) {
            this.f8089a.put(str, Data.m30927a(jArr));
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1116a m30915a(@NonNull String str, float f) {
            this.f8089a.put(str, Float.valueOf(f));
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1116a m30908a(@NonNull String str, @NonNull float[] fArr) {
            this.f8089a.put(str, Data.m30929a(fArr));
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1116a m30916a(@NonNull String str, double d) {
            this.f8089a.put(str, Double.valueOf(d));
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1116a m30909a(@NonNull String str, @NonNull double[] dArr) {
            this.f8089a.put(str, Data.m30930a(dArr));
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1116a m30911a(@NonNull String str, @Nullable String str2) {
            this.f8089a.put(str, str2);
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1116a m30905a(@NonNull String str, @NonNull String[] strArr) {
            this.f8089a.put(str, strArr);
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1116a m30917a(@NonNull Data dVar) {
            m30903a(dVar.f8088c);
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1116a m30903a(@NonNull Map<String, Object> map) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                m30912a(entry.getKey(), entry.getValue());
            }
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: a */
        public C1116a m30912a(@NonNull String str, @Nullable Object obj) {
            if (obj == null) {
                this.f8089a.put(str, null);
            } else {
                Class<?> cls = obj.getClass();
                if (cls == Boolean.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == String.class || cls == Boolean[].class || cls == Integer[].class || cls == Long[].class || cls == Float[].class || cls == Double[].class || cls == String[].class) {
                    this.f8089a.put(str, obj);
                } else if (cls == boolean[].class) {
                    this.f8089a.put(str, Data.m30926a((boolean[]) obj));
                } else if (cls == int[].class) {
                    this.f8089a.put(str, Data.m30928a((int[]) obj));
                } else if (cls == long[].class) {
                    this.f8089a.put(str, Data.m30927a((long[]) obj));
                } else if (cls == float[].class) {
                    this.f8089a.put(str, Data.m30929a((float[]) obj));
                } else if (cls == double[].class) {
                    this.f8089a.put(str, Data.m30930a((double[]) obj));
                } else {
                    throw new IllegalArgumentException(String.format("Key %s has invalid type %s", str, cls));
                }
            }
            return this;
        }

        @NonNull
        /* renamed from: a */
        public Data m30918a() {
            Data dVar = new Data(this.f8089a);
            Data.m30938a(dVar);
            return dVar;
        }
    }
}
