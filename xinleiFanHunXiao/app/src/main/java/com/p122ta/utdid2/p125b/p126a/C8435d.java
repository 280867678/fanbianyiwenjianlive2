package com.p122ta.utdid2.p125b.p126a;

import com.p122ta.utdid2.p125b.p126a.AbstractC8431b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: com.ta.utdid2.b.a.d */
/* loaded from: classes12.dex */
public class C8435d {

    /* renamed from: b */
    private static final Object f3293b = new Object();

    /* renamed from: a */
    private File f3294a;

    /* renamed from: a */
    private final Object f3295a = new Object();

    /* renamed from: a */
    private HashMap<File, C8436a> f3296a = new HashMap<>();

    public C8435d(String str) {
        if (str == null || str.length() <= 0) {
            throw new RuntimeException("Directory can not be empty");
        }
        this.f3294a = new File(str);
    }

    /* renamed from: a */
    private File m1267a(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        throw new IllegalArgumentException("File " + str + " contains a path separator");
    }

    /* renamed from: a */
    private File m1270a() {
        File file;
        synchronized (this.f3295a) {
            file = this.f3294a;
        }
        return file;
    }

    /* renamed from: b */
    private File m1264b(String str) {
        File a = m1270a();
        return m1267a(a, str + ".xml");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
        if (r0 == null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007b, code lost:
        if (r3 == null) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0086 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.p122ta.utdid2.p125b.p126a.AbstractC8431b m1266a(java.lang.String r5, int r6) {
        /*
            r4 = this;
            java.io.File r5 = r4.m1264b(r5)
            java.lang.Object r0 = com.p122ta.utdid2.p125b.p126a.C8435d.f3293b
            monitor-enter(r0)
            java.util.HashMap<java.io.File, com.ta.utdid2.b.a.d$a> r1 = r4.f3296a     // Catch: java.lang.Throwable -> La6
            java.lang.Object r1 = r1.get(r5)     // Catch: java.lang.Throwable -> La6
            com.ta.utdid2.b.a.d$a r1 = (com.p122ta.utdid2.p125b.p126a.C8435d.C8436a) r1     // Catch: java.lang.Throwable -> La6
            if (r1 == 0) goto L19
            boolean r2 = r1.m1255d()     // Catch: java.lang.Throwable -> La6
            if (r2 != 0) goto L19
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La6
            return r1
        L19:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La6
            java.io.File r0 = m1268a(r5)
            boolean r2 = r0.exists()
            if (r2 == 0) goto L2a
            r5.delete()
            r0.renameTo(r5)
        L2a:
            boolean r0 = r5.exists()
            r2 = 0
            if (r0 == 0) goto L83
            boolean r0 = r5.canRead()
            if (r0 == 0) goto L83
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e org.xmlpull.v1.XmlPullParserException -> L52
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e org.xmlpull.v1.XmlPullParserException -> L52
            java.util.HashMap r2 = com.p122ta.utdid2.p125b.p126a.C8438e.m1246a(r0)     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L4a org.xmlpull.v1.XmlPullParserException -> L53
            r0.close()     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L4a org.xmlpull.v1.XmlPullParserException -> L53
        L43:
            r0.close()     // Catch: java.lang.Throwable -> L83
            goto L83
        L47:
            r5 = move-exception
            r2 = r0
            goto L74
        L4a:
            goto L4f
        L4c:
            r5 = move-exception
            goto L74
        L4e:
            r0 = r2
        L4f:
            if (r0 == 0) goto L83
            goto L43
        L52:
            r0 = r2
        L53:
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L7a
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L7a
            int r0 = r3.available()     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L6a
            byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L6a
            r3.read(r0)     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L6a
        L61:
            r3.close()     // Catch: java.lang.Throwable -> L65
            goto L7e
        L65:
            goto L7e
        L67:
            r5 = move-exception
            r2 = r3
            goto L6e
        L6a:
            goto L7b
        L6c:
            r5 = move-exception
            r2 = r0
        L6e:
            if (r2 == 0) goto L73
            r2.close()     // Catch: java.lang.Throwable -> L73
        L73:
            throw r5     // Catch: java.lang.Throwable -> L4c
        L74:
            if (r2 == 0) goto L79
            r2.close()     // Catch: java.lang.Throwable -> L79
        L79:
            throw r5
        L7a:
            r3 = r0
        L7b:
            if (r3 == 0) goto L7e
            goto L61
        L7e:
            if (r3 == 0) goto L83
            r3.close()     // Catch: java.lang.Throwable -> L83
        L83:
            java.lang.Object r3 = com.p122ta.utdid2.p125b.p126a.C8435d.f3293b
            monitor-enter(r3)
            if (r1 == 0) goto L8c
            r1.m1258a(r2)     // Catch: java.lang.Throwable -> La3
            goto La1
        L8c:
            java.util.HashMap<java.io.File, com.ta.utdid2.b.a.d$a> r0 = r4.f3296a     // Catch: java.lang.Throwable -> La3
            java.lang.Object r0 = r0.get(r5)     // Catch: java.lang.Throwable -> La3
            r1 = r0
            com.ta.utdid2.b.a.d$a r1 = (com.p122ta.utdid2.p125b.p126a.C8435d.C8436a) r1     // Catch: java.lang.Throwable -> La3
            if (r1 != 0) goto La1
            com.ta.utdid2.b.a.d$a r1 = new com.ta.utdid2.b.a.d$a     // Catch: java.lang.Throwable -> La3
            r1.<init>(r5, r6, r2)     // Catch: java.lang.Throwable -> La3
            java.util.HashMap<java.io.File, com.ta.utdid2.b.a.d$a> r6 = r4.f3296a     // Catch: java.lang.Throwable -> La3
            r6.put(r5, r1)     // Catch: java.lang.Throwable -> La3
        La1:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> La3
            return r1
        La3:
            r5 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> La3
            throw r5
        La6:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La6
            goto Laa
        La9:
            throw r5
        Laa:
            goto La9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p122ta.utdid2.p125b.p126a.C8435d.m1266a(java.lang.String, int):com.ta.utdid2.b.a.b");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static File m1268a(File file) {
        return new File(file.getPath() + ".bak");
    }

    /* renamed from: com.ta.utdid2.b.a.d$a */
    /* loaded from: classes12.dex */
    private static final class C8436a implements AbstractC8431b {

        /* renamed from: c */
        private static final Object f3297c = new Object();

        /* renamed from: a */
        private Map f3298a;

        /* renamed from: a */
        private WeakHashMap<AbstractC8431b.AbstractC8433b, Object> f3299a;

        /* renamed from: b */
        private final File f3300b;

        /* renamed from: c */
        private final int f3301c;

        /* renamed from: c */
        private final File f3302c;

        /* renamed from: j */
        private boolean f3303j = false;

        C8436a(File file, int i, Map map) {
            this.f3300b = file;
            this.f3302c = C8435d.m1268a(file);
            this.f3301c = i;
            this.f3298a = map == null ? new HashMap() : map;
            this.f3299a = new WeakHashMap<>();
        }

        @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8431b
        /* renamed from: b */
        public boolean mo1256b() {
            File file = this.f3300b;
            return file != null && new File(file.getAbsolutePath()).exists();
        }

        /* renamed from: a */
        public void m1257a(boolean z) {
            synchronized (this) {
                this.f3303j = z;
            }
        }

        /* renamed from: d */
        public boolean m1255d() {
            boolean z;
            synchronized (this) {
                z = this.f3303j;
            }
            return z;
        }

        /* renamed from: a */
        public void m1258a(Map map) {
            if (map != null) {
                synchronized (this) {
                    this.f3298a = map;
                }
            }
        }

        @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8431b
        public Map<String, ?> getAll() {
            HashMap hashMap;
            synchronized (this) {
                hashMap = new HashMap(this.f3298a);
            }
            return hashMap;
        }

        @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8431b
        public String getString(String str, String str2) {
            String str3;
            synchronized (this) {
                str3 = (String) this.f3298a.get(str);
                if (str3 == null) {
                    str3 = str2;
                }
            }
            return str3;
        }

        @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8431b
        public long getLong(String str, long j) {
            synchronized (this) {
                Long l = (Long) this.f3298a.get(str);
                if (l != null) {
                    j = l.longValue();
                }
            }
            return j;
        }

        /* renamed from: com.ta.utdid2.b.a.d$a$a */
        /* loaded from: classes12.dex */
        public final class C8437a implements AbstractC8431b.AbstractC8432a {

            /* renamed from: b */
            private final Map<String, Object> f3305b = new HashMap();

            /* renamed from: k */
            private boolean f3306k = false;

            public C8437a() {
            }

            @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8431b.AbstractC8432a
            /* renamed from: a */
            public AbstractC8431b.AbstractC8432a mo1249a(String str, String str2) {
                synchronized (this) {
                    this.f3305b.put(str, str2);
                }
                return this;
            }

            @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8431b.AbstractC8432a
            /* renamed from: a */
            public AbstractC8431b.AbstractC8432a mo1251a(String str, int i) {
                synchronized (this) {
                    this.f3305b.put(str, Integer.valueOf(i));
                }
                return this;
            }

            @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8431b.AbstractC8432a
            /* renamed from: a */
            public AbstractC8431b.AbstractC8432a mo1250a(String str, long j) {
                synchronized (this) {
                    this.f3305b.put(str, Long.valueOf(j));
                }
                return this;
            }

            @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8431b.AbstractC8432a
            /* renamed from: a */
            public AbstractC8431b.AbstractC8432a mo1252a(String str, float f) {
                synchronized (this) {
                    this.f3305b.put(str, Float.valueOf(f));
                }
                return this;
            }

            @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8431b.AbstractC8432a
            /* renamed from: a */
            public AbstractC8431b.AbstractC8432a mo1248a(String str, boolean z) {
                synchronized (this) {
                    this.f3305b.put(str, Boolean.valueOf(z));
                }
                return this;
            }

            @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8431b.AbstractC8432a
            /* renamed from: a */
            public AbstractC8431b.AbstractC8432a mo1253a(String str) {
                synchronized (this) {
                    this.f3305b.put(str, this);
                }
                return this;
            }

            @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8431b.AbstractC8432a
            /* renamed from: b */
            public AbstractC8431b.AbstractC8432a mo1247b() {
                synchronized (this) {
                    this.f3306k = true;
                }
                return this;
            }

            @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8431b.AbstractC8432a
            public boolean commit() {
                boolean z;
                ArrayList arrayList;
                HashSet<AbstractC8431b.AbstractC8433b> hashSet;
                boolean e;
                synchronized (C8435d.f3293b) {
                    z = C8436a.this.f3299a.size() > 0;
                    arrayList = null;
                    if (z) {
                        arrayList = new ArrayList();
                        hashSet = new HashSet(C8436a.this.f3299a.keySet());
                    } else {
                        hashSet = null;
                    }
                    synchronized (this) {
                        if (this.f3306k) {
                            C8436a.this.f3298a.clear();
                            this.f3306k = false;
                        }
                        for (Map.Entry<String, Object> entry : this.f3305b.entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            if (value == this) {
                                C8436a.this.f3298a.remove(key);
                            } else {
                                C8436a.this.f3298a.put(key, value);
                            }
                            if (z) {
                                arrayList.add(key);
                            }
                        }
                        this.f3305b.clear();
                    }
                    e = C8436a.this.m1254e();
                    if (e) {
                        C8436a.this.m1257a(true);
                    }
                }
                if (z) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        String str = (String) arrayList.get(size);
                        for (AbstractC8431b.AbstractC8433b bVar : hashSet) {
                            if (bVar != null) {
                                bVar.m1277a(C8436a.this, str);
                            }
                        }
                    }
                }
                return e;
            }
        }

        @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8431b
        /* renamed from: a */
        public AbstractC8431b.AbstractC8432a mo1263a() {
            return new C8437a();
        }

        /* renamed from: a */
        private FileOutputStream m1259a(File file) {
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

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public boolean m1254e() {
            if (this.f3300b.exists()) {
                if (this.f3302c.exists()) {
                    this.f3300b.delete();
                } else if (!this.f3300b.renameTo(this.f3302c)) {
                    return false;
                }
            }
            try {
                FileOutputStream a = m1259a(this.f3300b);
                if (a == null) {
                    return false;
                }
                C8438e.m1243a(this.f3298a, a);
                a.close();
                this.f3302c.delete();
                return true;
            } catch (Exception unused) {
                if (this.f3300b.exists()) {
                    this.f3300b.delete();
                }
                return false;
            }
        }
    }
}
