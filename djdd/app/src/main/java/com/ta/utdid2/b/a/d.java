package com.ta.utdid2.b.a;

import com.pgl.sys.ces.out.ISdkLite;
import com.ta.utdid2.b.a.b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class d {

    /* renamed from: b  reason: collision with root package name */
    private static final Object f6077b = new Object();

    /* renamed from: a  reason: collision with root package name */
    private File f6078a;

    /* renamed from: a  reason: collision with other field name */
    private final Object f34a = new Object();

    /* renamed from: a  reason: collision with other field name */
    private HashMap<File, a> f35a = new HashMap<>();

    public d(String str) {
        if (str == null || str.length() <= 0) {
            throw new RuntimeException(m5195("ೢ瑠\uaafaﾚ\u0cc5瑽ꫧﾍ\u0cdf琩ꫫﾞೈ琩ꫦﾐ\u0cd2琩ꫪﾚಆ瑬ꫥﾏ\u0cd2瑰").intern());
        }
        this.f6078a = new File(str);
    }

    /* renamed from: ًًًًًًٌََُِِِْْْْْٖٕٜٟٖٕٝ٘ٔٚٝٛٞٞٞ٘ٞٚٙٞٛٗ  reason: not valid java name and contains not printable characters */
    private static String m5195(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 3238));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 29705));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 43656));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٌٌََُُُُُُِِّّّْْٖٕٕٖٝٓٛٙٚٙٔٙٝٝٙٓٙٞ  reason: not valid java name and contains not printable characters */
    private static int m5196(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-11951988);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    private File a(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        throw new IllegalArgumentException(m5195("ೠ瑠ꫤﾚಆ").intern() + str + m5195("ಆ瑪ꫧﾑ\u0cd2瑨ꫡﾑೕ琩ꫩ\uffdfೖ瑨\uaafcﾗಆ瑺ꫭﾏೇ瑻ꫩﾋ\u0cc9瑻").intern());
    }

    private File b(String str) {
        File a2 = a();
        return a(a2, str + m5195("ಈ瑱ꫥﾓ").intern());
    }

    /* loaded from: classes.dex */
    private static final class a implements b {

        /* renamed from: c  reason: collision with root package name */
        private static final Object f6079c = new Object();

        /* renamed from: a  reason: collision with root package name */
        private Map f6080a;

        /* renamed from: a  reason: collision with other field name */
        private WeakHashMap<b.AbstractC0151b, Object> f36a;

        /* renamed from: b  reason: collision with root package name */
        private final File f6081b;

        /* renamed from: c  reason: collision with other field name */
        private final int f37c;

        /* renamed from: c  reason: collision with other field name */
        private final File f38c;

        /* renamed from: j  reason: collision with root package name */
        private boolean f6082j = false;

        a(File file, int i2, Map map) {
            this.f6081b = file;
            this.f38c = d.a(file);
            this.f37c = i2;
            this.f6080a = map == null ? new HashMap() : map;
            this.f36a = new WeakHashMap<>();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean e() {
            if (this.f6081b.exists()) {
                if (this.f38c.exists()) {
                    this.f6081b.delete();
                } else if (!this.f6081b.renameTo(this.f38c)) {
                    return false;
                }
            }
            try {
                FileOutputStream a2 = a(this.f6081b);
                if (a2 == null) {
                    return false;
                }
                e.a(this.f6080a, a2);
                a2.close();
                this.f38c.delete();
                return true;
            } catch (Exception unused) {
                if (this.f6081b.exists()) {
                    this.f6081b.delete();
                }
                return false;
            }
        }

        /* renamed from: ًًًٌٌٌٌٌٌٍٍَََُُُِّْْْْٖٟٕٖٖٜٕٕٗٗٙٝٔٝٝٔ٘  reason: not valid java name and contains not printable characters */
        private static int m5197(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1355896203);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٍٍٍٍََََُُِِِّْٟٖٜٟٕٗٙٞ٘ٔٙٓٛٞٓٝٗٗٔٛ٘  reason: not valid java name and contains not printable characters */
        private static String m5198(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 60154));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 36352));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 62433));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.ta.utdid2.b.a.b
        public boolean b() {
            File file = this.f6081b;
            return file != null && new File(file.getAbsolutePath()).exists();
        }

        public boolean d() {
            boolean z;
            synchronized (this) {
                z = this.f6082j;
            }
            return z;
        }

        @Override // com.ta.utdid2.b.a.b
        public Map<String, ?> getAll() {
            HashMap hashMap;
            synchronized (this) {
                hashMap = new HashMap(this.f6080a);
            }
            return hashMap;
        }

        @Override // com.ta.utdid2.b.a.b
        public long getLong(String str, long j2) {
            synchronized (this) {
                Long l = (Long) this.f6080a.get(str);
                if (l != null) {
                    j2 = l.longValue();
                }
            }
            return j2;
        }

        @Override // com.ta.utdid2.b.a.b
        public String getString(String str, String str2) {
            String str3;
            synchronized (this) {
                str3 = (String) this.f6080a.get(str);
                if (str3 == null) {
                    str3 = str2;
                }
            }
            return str3;
        }

        /* renamed from: com.ta.utdid2.b.a.d$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public final class C0152a implements b.a {

            /* renamed from: b  reason: collision with root package name */
            private final Map<String, Object> f6084b = new HashMap();

            /* renamed from: k  reason: collision with root package name */
            private boolean f6085k = false;

            public C0152a() {
            }

            /* renamed from: ًٌٌٌٍٍََُُِِّّّْْْٕٕٕٟٕٛٓٝٝٗٚٙٙٙٗٛٛٓٛٗٗٝ  reason: not valid java name and contains not printable characters */
            private static int m5199(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 837138523;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٌٍََُُِّّْٜٕٟٖٜٕٜ٘ٔ٘ٙٙٙٙٛٔٚ٘ٗ٘ٗٛٚٔٙ٘ٗٙ  reason: not valid java name and contains not printable characters */
            private static String m5200(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 28704));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 50047));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 14762));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a a(String str, String str2) {
                synchronized (this) {
                    this.f6084b.put(str, str2);
                }
                return this;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a b() {
                synchronized (this) {
                    this.f6085k = true;
                }
                return this;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public boolean commit() {
                boolean z;
                ArrayList arrayList;
                HashSet<b.AbstractC0151b> hashSet;
                boolean e2;
                synchronized (d.f6077b) {
                    z = a.this.f36a.size() > 0;
                    arrayList = null;
                    if (z) {
                        arrayList = new ArrayList();
                        hashSet = new HashSet(a.this.f36a.keySet());
                    } else {
                        hashSet = null;
                    }
                    synchronized (this) {
                        if (this.f6085k) {
                            a.this.f6080a.clear();
                            this.f6085k = false;
                        }
                        for (Map.Entry<String, Object> entry : this.f6084b.entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            if (value == this) {
                                a.this.f6080a.remove(key);
                            } else {
                                a.this.f6080a.put(key, value);
                            }
                            if (z) {
                                arrayList.add(key);
                            }
                        }
                        this.f6084b.clear();
                    }
                    e2 = a.this.e();
                    if (e2) {
                        a.this.a(true);
                    }
                }
                if (z) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        String str = (String) arrayList.get(size);
                        for (b.AbstractC0151b bVar : hashSet) {
                            if (bVar != null) {
                                bVar.a(a.this, str);
                            }
                        }
                    }
                }
                return e2;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a a(String str, int i2) {
                synchronized (this) {
                    this.f6084b.put(str, Integer.valueOf(i2));
                }
                return this;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a a(String str, long j2) {
                synchronized (this) {
                    this.f6084b.put(str, Long.valueOf(j2));
                }
                return this;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a a(String str, float f2) {
                synchronized (this) {
                    this.f6084b.put(str, Float.valueOf(f2));
                }
                return this;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a a(String str, boolean z) {
                synchronized (this) {
                    this.f6084b.put(str, Boolean.valueOf(z));
                }
                return this;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a a(String str) {
                synchronized (this) {
                    this.f6084b.put(str, this);
                }
                return this;
            }
        }

        public void a(boolean z) {
            synchronized (this) {
                this.f6082j = z;
            }
        }

        public void a(Map map) {
            if (map != null) {
                synchronized (this) {
                    this.f6080a = map;
                }
            }
        }

        @Override // com.ta.utdid2.b.a.b
        public b.a a() {
            return new C0152a();
        }

        private FileOutputStream a(File file) {
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException unused) {
                if (!file.getParentFile().mkdir()) {
                    return null;
                }
                try {
                    return new FileOutputStream(file);
                } catch (FileNotFoundException unused2) {
                    return null;
                }
            }
        }
    }

    private File a() {
        File file;
        synchronized (this.f34a) {
            file = this.f6078a;
        }
        return file;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
        if (r0 == null) goto L_0x0083;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007b, code lost:
        if (r3 == null) goto L_0x007e;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0086 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.ta.utdid2.b.a.b a(java.lang.String r5, int r6) {
        /*
            r4 = this;
            java.io.File r5 = r4.b(r5)
            java.lang.Object r0 = com.ta.utdid2.b.a.d.f6077b
            monitor-enter(r0)
            java.util.HashMap<java.io.File, com.ta.utdid2.b.a.d$a> r1 = r4.f35a     // Catch: all -> 0x00a6
            java.lang.Object r1 = r1.get(r5)     // Catch: all -> 0x00a6
            com.ta.utdid2.b.a.d$a r1 = (com.ta.utdid2.b.a.d.a) r1     // Catch: all -> 0x00a6
            if (r1 == 0) goto L_0x0019
            boolean r2 = r1.d()     // Catch: all -> 0x00a6
            if (r2 != 0) goto L_0x0019
            monitor-exit(r0)     // Catch: all -> 0x00a6
            return r1
        L_0x0019:
            monitor-exit(r0)     // Catch: all -> 0x00a6
            java.io.File r0 = a(r5)
            boolean r2 = r0.exists()
            if (r2 == 0) goto L_0x002a
            r5.delete()
            r0.renameTo(r5)
        L_0x002a:
            boolean r0 = r5.exists()
            r2 = 0
            if (r0 == 0) goto L_0x0083
            boolean r0 = r5.canRead()
            if (r0 == 0) goto L_0x0083
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: all -> 0x004c, Exception -> 0x004e, XmlPullParserException -> 0x0052
            r0.<init>(r5)     // Catch: all -> 0x004c, Exception -> 0x004e, XmlPullParserException -> 0x0052
            java.util.HashMap r2 = com.ta.utdid2.b.a.e.a(r0)     // Catch: all -> 0x0047, Exception -> 0x004a, XmlPullParserException -> 0x0053
            r0.close()     // Catch: all -> 0x0047, Exception -> 0x004a, XmlPullParserException -> 0x0053
        L_0x0043:
            r0.close()     // Catch: all -> 0x0083
            goto L_0x0083
        L_0x0047:
            r5 = move-exception
            r2 = r0
            goto L_0x0074
        L_0x004a:
            goto L_0x004f
        L_0x004c:
            r5 = move-exception
            goto L_0x0074
        L_0x004e:
            r0 = r2
        L_0x004f:
            if (r0 == 0) goto L_0x0083
            goto L_0x0043
        L_0x0052:
            r0 = r2
        L_0x0053:
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: all -> 0x006c, Exception -> 0x007a
            r3.<init>(r5)     // Catch: all -> 0x006c, Exception -> 0x007a
            int r0 = r3.available()     // Catch: all -> 0x0067, Exception -> 0x006a
            byte[] r0 = new byte[r0]     // Catch: all -> 0x0067, Exception -> 0x006a
            r3.read(r0)     // Catch: all -> 0x0067, Exception -> 0x006a
        L_0x0061:
            r3.close()     // Catch: all -> 0x0065
            goto L_0x007e
        L_0x0065:
            goto L_0x007e
        L_0x0067:
            r5 = move-exception
            r2 = r3
            goto L_0x006e
        L_0x006a:
            goto L_0x007b
        L_0x006c:
            r5 = move-exception
            r2 = r0
        L_0x006e:
            if (r2 == 0) goto L_0x0073
            r2.close()     // Catch: all -> 0x0073
        L_0x0073:
            throw r5     // Catch: all -> 0x004c
        L_0x0074:
            if (r2 == 0) goto L_0x0079
            r2.close()     // Catch: all -> 0x0079
        L_0x0079:
            throw r5
        L_0x007a:
            r3 = r0
        L_0x007b:
            if (r3 == 0) goto L_0x007e
            goto L_0x0061
        L_0x007e:
            if (r3 == 0) goto L_0x0083
            r3.close()     // Catch: all -> 0x0083
        L_0x0083:
            java.lang.Object r3 = com.ta.utdid2.b.a.d.f6077b
            monitor-enter(r3)
            if (r1 == 0) goto L_0x008c
            r1.a(r2)     // Catch: all -> 0x00a3
            goto L_0x00a1
        L_0x008c:
            java.util.HashMap<java.io.File, com.ta.utdid2.b.a.d$a> r0 = r4.f35a     // Catch: all -> 0x00a3
            java.lang.Object r0 = r0.get(r5)     // Catch: all -> 0x00a3
            r1 = r0
            com.ta.utdid2.b.a.d$a r1 = (com.ta.utdid2.b.a.d.a) r1     // Catch: all -> 0x00a3
            if (r1 != 0) goto L_0x00a1
            com.ta.utdid2.b.a.d$a r1 = new com.ta.utdid2.b.a.d$a     // Catch: all -> 0x00a3
            r1.<init>(r5, r6, r2)     // Catch: all -> 0x00a3
            java.util.HashMap<java.io.File, com.ta.utdid2.b.a.d$a> r6 = r4.f35a     // Catch: all -> 0x00a3
            r6.put(r5, r1)     // Catch: all -> 0x00a3
        L_0x00a1:
            monitor-exit(r3)     // Catch: all -> 0x00a3
            return r1
        L_0x00a3:
            r5 = move-exception
            monitor-exit(r3)     // Catch: all -> 0x00a3
            throw r5
        L_0x00a6:
            r5 = move-exception
            monitor-exit(r0)     // Catch: all -> 0x00a6
            goto L_0x00aa
        L_0x00a9:
            throw r5
        L_0x00aa:
            goto L_0x00a9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.b.a.d.a(java.lang.String, int):com.ta.utdid2.b.a.b");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static File a(File file) {
        return new File(file.getPath() + m5195("ಈ瑫ꫩﾔ").intern());
    }
}
