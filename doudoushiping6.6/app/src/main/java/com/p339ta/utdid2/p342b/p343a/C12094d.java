package com.p339ta.utdid2.p342b.p343a;

import com.p339ta.utdid2.p342b.p343a.AbstractC12090b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: com.ta.utdid2.b.a.d */
/* loaded from: classes5.dex */
public class C12094d {

    /* renamed from: b */
    private static final Object f41030b = new Object();

    /* renamed from: a */
    private File f41031a;

    /* renamed from: a */
    private final Object f41032a = new Object();

    /* renamed from: a */
    private HashMap<File, C12095a> f41033a = new HashMap<>();

    public C12094d(String str) {
        if (str == null || str.length() <= 0) {
            throw new RuntimeException("Directory can not be empty");
        }
        this.f41031a = new File(str);
    }

    /* renamed from: a */
    private File m31437a(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        throw new IllegalArgumentException("File " + str + " contains a path separator");
    }

    /* renamed from: a */
    private File m31440a() {
        File file;
        synchronized (this.f41032a) {
            file = this.f41031a;
        }
        return file;
    }

    /* renamed from: b */
    private File m31434b(String str) {
        File a = m31440a();
        return m31437a(a, str + ".xml");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
        if (r0 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0070, code lost:
        if (r3 == null) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0086 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.p339ta.utdid2.p342b.p343a.AbstractC12090b m31436a(java.lang.String r5, int r6) {
        /*
            r4 = this;
            java.io.File r5 = r4.m31434b(r5)
            java.lang.Object r0 = com.p339ta.utdid2.p342b.p343a.C12094d.f41030b
            monitor-enter(r0)
            java.util.HashMap<java.io.File, com.ta.utdid2.b.a.d$a> r1 = r4.f41033a     // Catch: java.lang.Throwable -> La6
            java.lang.Object r1 = r1.get(r5)     // Catch: java.lang.Throwable -> La6
            com.ta.utdid2.b.a.d$a r1 = (com.p339ta.utdid2.p342b.p343a.C12094d.C12095a) r1     // Catch: java.lang.Throwable -> La6
            if (r1 == 0) goto L19
            boolean r2 = r1.m31425d()     // Catch: java.lang.Throwable -> La6
            if (r2 != 0) goto L19
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La6
            return r1
        L19:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La6
            java.io.File r0 = m31438a(r5)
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
            java.util.HashMap r2 = com.p339ta.utdid2.p342b.p343a.C12097e.m31416a(r0)     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L4a org.xmlpull.v1.XmlPullParserException -> L53
            r0.close()     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L4a org.xmlpull.v1.XmlPullParserException -> L53
        L43:
            r0.close()     // Catch: java.lang.Throwable -> L83
            goto L83
        L47:
            r5 = move-exception
            r2 = r0
            goto L78
        L4a:
            goto L4f
        L4c:
            r5 = move-exception
            goto L78
        L4e:
            r0 = r2
        L4f:
            if (r0 == 0) goto L83
            goto L43
        L52:
            r0 = r2
        L53:
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L6f
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L6f
            int r0 = r3.available()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L65
            byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L65
            r3.read(r0)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L65
            goto L72
        L62:
            r5 = move-exception
            r2 = r3
            goto L69
        L65:
            goto L70
        L67:
            r5 = move-exception
            r2 = r0
        L69:
            if (r2 == 0) goto L6e
            r2.close()     // Catch: java.lang.Throwable -> L6e
        L6e:
            throw r5     // Catch: java.lang.Throwable -> L4c
        L6f:
            r3 = r0
        L70:
            if (r3 == 0) goto L7e
        L72:
            r3.close()     // Catch: java.lang.Throwable -> L7e
            goto L7e
        L76:
            r5 = move-exception
            r2 = r3
        L78:
            if (r2 == 0) goto L7d
            r2.close()     // Catch: java.lang.Throwable -> L7d
        L7d:
            throw r5
        L7e:
            if (r3 == 0) goto L83
            r3.close()     // Catch: java.lang.Throwable -> L83
        L83:
            java.lang.Object r3 = com.p339ta.utdid2.p342b.p343a.C12094d.f41030b
            monitor-enter(r3)
            if (r1 == 0) goto L8c
            r1.m31428a(r2)     // Catch: java.lang.Throwable -> La3
            goto La1
        L8c:
            java.util.HashMap<java.io.File, com.ta.utdid2.b.a.d$a> r0 = r4.f41033a     // Catch: java.lang.Throwable -> La3
            java.lang.Object r0 = r0.get(r5)     // Catch: java.lang.Throwable -> La3
            r1 = r0
            com.ta.utdid2.b.a.d$a r1 = (com.p339ta.utdid2.p342b.p343a.C12094d.C12095a) r1     // Catch: java.lang.Throwable -> La3
            if (r1 != 0) goto La1
            com.ta.utdid2.b.a.d$a r1 = new com.ta.utdid2.b.a.d$a     // Catch: java.lang.Throwable -> La3
            r1.<init>(r5, r6, r2)     // Catch: java.lang.Throwable -> La3
            java.util.HashMap<java.io.File, com.ta.utdid2.b.a.d$a> r6 = r4.f41033a     // Catch: java.lang.Throwable -> La3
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
        throw new UnsupportedOperationException("Method not decompiled: com.p339ta.utdid2.p342b.p343a.C12094d.m31436a(java.lang.String, int):com.ta.utdid2.b.a.b");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static File m31438a(File file) {
        return new File(file.getPath() + ".bak");
    }

    /* renamed from: com.ta.utdid2.b.a.d$a */
    /* loaded from: classes5.dex */
    private static final class C12095a implements AbstractC12090b {

        /* renamed from: c */
        private static final Object f41034c = new Object();

        /* renamed from: a */
        private Map f41035a;

        /* renamed from: a */
        private WeakHashMap<AbstractC12090b.AbstractC12092b, Object> f41036a;

        /* renamed from: b */
        private final File f41037b;

        /* renamed from: c */
        private final int f41038c;

        /* renamed from: c */
        private final File f41039c;

        /* renamed from: j */
        private boolean f41040j = false;

        C12095a(File file, int i, Map map) {
            this.f41037b = file;
            this.f41039c = C12094d.m31438a(file);
            this.f41038c = i;
            this.f41035a = map == null ? new HashMap() : map;
            this.f41036a = new WeakHashMap<>();
        }

        @Override // com.p339ta.utdid2.p342b.p343a.AbstractC12090b
        /* renamed from: b */
        public boolean mo31426b() {
            File file = this.f41037b;
            return file != null && new File(file.getAbsolutePath()).exists();
        }

        /* renamed from: a */
        public void m31427a(boolean z) {
            synchronized (this) {
                this.f41040j = z;
            }
        }

        /* renamed from: d */
        public boolean m31425d() {
            boolean z;
            synchronized (this) {
                z = this.f41040j;
            }
            return z;
        }

        /* renamed from: a */
        public void m31428a(Map map) {
            if (map != null) {
                synchronized (this) {
                    this.f41035a = map;
                }
            }
        }

        @Override // com.p339ta.utdid2.p342b.p343a.AbstractC12090b
        public Map<String, ?> getAll() {
            HashMap hashMap;
            synchronized (this) {
                hashMap = new HashMap(this.f41035a);
            }
            return hashMap;
        }

        @Override // com.p339ta.utdid2.p342b.p343a.AbstractC12090b
        public String getString(String str, String str2) {
            String str3;
            synchronized (this) {
                str3 = (String) this.f41035a.get(str);
                if (str3 == null) {
                    str3 = str2;
                }
            }
            return str3;
        }

        @Override // com.p339ta.utdid2.p342b.p343a.AbstractC12090b
        public long getLong(String str, long j) {
            synchronized (this) {
                Long l = (Long) this.f41035a.get(str);
                if (l != null) {
                    j = l.longValue();
                }
            }
            return j;
        }

        /* renamed from: com.ta.utdid2.b.a.d$a$a */
        /* loaded from: classes5.dex */
        public final class C12096a implements AbstractC12090b.AbstractC12091a {

            /* renamed from: b */
            private final Map<String, Object> f41042b = new HashMap();

            /* renamed from: k */
            private boolean f41043k = false;

            public C12096a() {
            }

            @Override // com.p339ta.utdid2.p342b.p343a.AbstractC12090b.AbstractC12091a
            /* renamed from: a */
            public AbstractC12090b.AbstractC12091a mo31419a(String str, String str2) {
                synchronized (this) {
                    this.f41042b.put(str, str2);
                }
                return this;
            }

            @Override // com.p339ta.utdid2.p342b.p343a.AbstractC12090b.AbstractC12091a
            /* renamed from: a */
            public AbstractC12090b.AbstractC12091a mo31421a(String str, int i) {
                synchronized (this) {
                    this.f41042b.put(str, Integer.valueOf(i));
                }
                return this;
            }

            @Override // com.p339ta.utdid2.p342b.p343a.AbstractC12090b.AbstractC12091a
            /* renamed from: a */
            public AbstractC12090b.AbstractC12091a mo31420a(String str, long j) {
                synchronized (this) {
                    this.f41042b.put(str, Long.valueOf(j));
                }
                return this;
            }

            @Override // com.p339ta.utdid2.p342b.p343a.AbstractC12090b.AbstractC12091a
            /* renamed from: a */
            public AbstractC12090b.AbstractC12091a mo31422a(String str, float f) {
                synchronized (this) {
                    this.f41042b.put(str, Float.valueOf(f));
                }
                return this;
            }

            @Override // com.p339ta.utdid2.p342b.p343a.AbstractC12090b.AbstractC12091a
            /* renamed from: a */
            public AbstractC12090b.AbstractC12091a mo31418a(String str, boolean z) {
                synchronized (this) {
                    this.f41042b.put(str, Boolean.valueOf(z));
                }
                return this;
            }

            @Override // com.p339ta.utdid2.p342b.p343a.AbstractC12090b.AbstractC12091a
            /* renamed from: a */
            public AbstractC12090b.AbstractC12091a mo31423a(String str) {
                synchronized (this) {
                    this.f41042b.put(str, this);
                }
                return this;
            }

            @Override // com.p339ta.utdid2.p342b.p343a.AbstractC12090b.AbstractC12091a
            /* renamed from: b */
            public AbstractC12090b.AbstractC12091a mo31417b() {
                synchronized (this) {
                    this.f41043k = true;
                }
                return this;
            }

            @Override // com.p339ta.utdid2.p342b.p343a.AbstractC12090b.AbstractC12091a
            public boolean commit() {
                boolean z;
                ArrayList arrayList;
                HashSet<AbstractC12090b.AbstractC12092b> hashSet;
                boolean e;
                synchronized (C12094d.f41030b) {
                    z = C12095a.this.f41036a.size() > 0;
                    arrayList = null;
                    if (z) {
                        arrayList = new ArrayList();
                        hashSet = new HashSet(C12095a.this.f41036a.keySet());
                    } else {
                        hashSet = null;
                    }
                    synchronized (this) {
                        if (this.f41043k) {
                            C12095a.this.f41035a.clear();
                            this.f41043k = false;
                        }
                        for (Map.Entry<String, Object> entry : this.f41042b.entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            if (value == this) {
                                C12095a.this.f41035a.remove(key);
                            } else {
                                C12095a.this.f41035a.put(key, value);
                            }
                            if (z) {
                                arrayList.add(key);
                            }
                        }
                        this.f41042b.clear();
                    }
                    e = C12095a.this.m31424e();
                    if (e) {
                        C12095a.this.m31427a(true);
                    }
                }
                if (z) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        String str = (String) arrayList.get(size);
                        for (AbstractC12090b.AbstractC12092b bVar : hashSet) {
                            if (bVar != null) {
                                bVar.m31447a(C12095a.this, str);
                            }
                        }
                    }
                }
                return e;
            }
        }

        @Override // com.p339ta.utdid2.p342b.p343a.AbstractC12090b
        /* renamed from: a */
        public AbstractC12090b.AbstractC12091a mo31433a() {
            return new C12096a();
        }

        /* renamed from: a */
        private FileOutputStream m31429a(File file) {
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
        public boolean m31424e() {
            if (this.f41037b.exists()) {
                if (this.f41039c.exists()) {
                    this.f41037b.delete();
                } else if (!this.f41037b.renameTo(this.f41039c)) {
                    return false;
                }
            }
            try {
                FileOutputStream a = m31429a(this.f41037b);
                if (a == null) {
                    return false;
                }
                C12097e.m31413a(this.f41035a, a);
                a.close();
                this.f41039c.delete();
                return true;
            } catch (Exception unused) {
                if (this.f41037b.exists()) {
                    this.f41037b.delete();
                }
                return false;
            }
        }
    }
}
