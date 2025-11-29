package com.p373ta.utdid2.p376b.p377a;

import com.p373ta.utdid2.p376b.p377a.AbstractC4716b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: com.ta.utdid2.b.a.d */
/* loaded from: classes2.dex */
public class C4720d {

    /* renamed from: b */
    public static final Object f33114b = new Object();

    /* renamed from: a */
    public File f33115a;

    /* renamed from: a */
    public final Object f33116a = new Object();

    /* renamed from: a */
    public HashMap<File, C4721a> f33117a = new HashMap<>();

    public C4720d(String str) {
        if (str == null || str.length() <= 0) {
            throw new RuntimeException("Directory can not be empty");
        }
        this.f33115a = new File(str);
    }

    /* renamed from: a */
    private File m8285a(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        throw new IllegalArgumentException("File " + str + " contains a path separator");
    }

    /* renamed from: b */
    private File m8282b(String str) {
        File a = m8288a();
        return m8285a(a, str + ".xml");
    }

    /* renamed from: com.ta.utdid2.b.a.d$a */
    /* loaded from: classes2.dex */
    private static final class C4721a implements AbstractC4716b {

        /* renamed from: c */
        public static final Object f33118c = new Object();

        /* renamed from: a */
        public Map f33119a;

        /* renamed from: a */
        public WeakHashMap<AbstractC4716b.AbstractC4718b, Object> f33120a;

        /* renamed from: b */
        public final File f33121b;

        /* renamed from: c */
        public final int f33122c;

        /* renamed from: c */
        public final File f33123c;

        /* renamed from: j */
        public boolean f33124j = false;

        public C4721a(File file, int i, Map map) {
            this.f33121b = file;
            this.f33123c = C4720d.m8286a(file);
            this.f33122c = i;
            this.f33119a = map == null ? new HashMap() : map;
            this.f33120a = new WeakHashMap<>();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public boolean m8272e() {
            if (this.f33121b.exists()) {
                if (this.f33123c.exists()) {
                    this.f33121b.delete();
                } else if (!this.f33121b.renameTo(this.f33123c)) {
                    return false;
                }
            }
            try {
                FileOutputStream a = m8277a(this.f33121b);
                if (a == null) {
                    return false;
                }
                C4723e.m8261a(this.f33119a, a);
                a.close();
                this.f33123c.delete();
                return true;
            } catch (Exception unused) {
                if (this.f33121b.exists()) {
                    this.f33121b.delete();
                }
                return false;
            }
        }

        @Override // com.p373ta.utdid2.p376b.p377a.AbstractC4716b
        /* renamed from: b */
        public boolean mo8274b() {
            File file = this.f33121b;
            return file != null && new File(file.getAbsolutePath()).exists();
        }

        /* renamed from: d */
        public boolean m8273d() {
            boolean z;
            synchronized (this) {
                z = this.f33124j;
            }
            return z;
        }

        @Override // com.p373ta.utdid2.p376b.p377a.AbstractC4716b
        public Map<String, ?> getAll() {
            HashMap hashMap;
            synchronized (this) {
                hashMap = new HashMap(this.f33119a);
            }
            return hashMap;
        }

        @Override // com.p373ta.utdid2.p376b.p377a.AbstractC4716b
        public long getLong(String str, long j) {
            synchronized (this) {
                Long l = (Long) this.f33119a.get(str);
                if (l != null) {
                    j = l.longValue();
                }
            }
            return j;
        }

        @Override // com.p373ta.utdid2.p376b.p377a.AbstractC4716b
        public String getString(String str, String str2) {
            String str3;
            synchronized (this) {
                str3 = (String) this.f33119a.get(str);
                if (str3 == null) {
                    str3 = str2;
                }
            }
            return str3;
        }

        /* renamed from: com.ta.utdid2.b.a.d$a$a */
        /* loaded from: classes2.dex */
        public final class C4722a implements AbstractC4716b.AbstractC4717a {

            /* renamed from: b */
            public final Map<String, Object> f33126b = new HashMap();

            /* renamed from: k */
            public boolean f33127k = false;

            public C4722a() {
            }

            @Override // com.p373ta.utdid2.p376b.p377a.AbstractC4716b.AbstractC4717a
            /* renamed from: a */
            public AbstractC4716b.AbstractC4717a mo8267a(String str, String str2) {
                synchronized (this) {
                    this.f33126b.put(str, str2);
                }
                return this;
            }

            @Override // com.p373ta.utdid2.p376b.p377a.AbstractC4716b.AbstractC4717a
            /* renamed from: b */
            public AbstractC4716b.AbstractC4717a mo8265b() {
                synchronized (this) {
                    this.f33127k = true;
                }
                return this;
            }

            @Override // com.p373ta.utdid2.p376b.p377a.AbstractC4716b.AbstractC4717a
            public boolean commit() {
                boolean z;
                ArrayList arrayList;
                HashSet<AbstractC4716b.AbstractC4718b> hashSet;
                boolean e;
                synchronized (C4720d.f33114b) {
                    z = C4721a.this.f33120a.size() > 0;
                    arrayList = null;
                    if (z) {
                        arrayList = new ArrayList();
                        hashSet = new HashSet(C4721a.this.f33120a.keySet());
                    } else {
                        hashSet = null;
                    }
                    synchronized (this) {
                        if (this.f33127k) {
                            C4721a.this.f33119a.clear();
                            this.f33127k = false;
                        }
                        for (Map.Entry<String, Object> entry : this.f33126b.entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            if (value == this) {
                                C4721a.this.f33119a.remove(key);
                            } else {
                                C4721a.this.f33119a.put(key, value);
                            }
                            if (z) {
                                arrayList.add(key);
                            }
                        }
                        this.f33126b.clear();
                    }
                    e = C4721a.this.m8272e();
                    if (e) {
                        C4721a.this.m8275a(true);
                    }
                }
                if (z) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        String str = (String) arrayList.get(size);
                        for (AbstractC4716b.AbstractC4718b bVar : hashSet) {
                            if (bVar != null) {
                                bVar.m8295a(C4721a.this, str);
                            }
                        }
                    }
                }
                return e;
            }

            @Override // com.p373ta.utdid2.p376b.p377a.AbstractC4716b.AbstractC4717a
            /* renamed from: a */
            public AbstractC4716b.AbstractC4717a mo8269a(String str, int i) {
                synchronized (this) {
                    this.f33126b.put(str, Integer.valueOf(i));
                }
                return this;
            }

            @Override // com.p373ta.utdid2.p376b.p377a.AbstractC4716b.AbstractC4717a
            /* renamed from: a */
            public AbstractC4716b.AbstractC4717a mo8268a(String str, long j) {
                synchronized (this) {
                    this.f33126b.put(str, Long.valueOf(j));
                }
                return this;
            }

            @Override // com.p373ta.utdid2.p376b.p377a.AbstractC4716b.AbstractC4717a
            /* renamed from: a */
            public AbstractC4716b.AbstractC4717a mo8270a(String str, float f) {
                synchronized (this) {
                    this.f33126b.put(str, Float.valueOf(f));
                }
                return this;
            }

            @Override // com.p373ta.utdid2.p376b.p377a.AbstractC4716b.AbstractC4717a
            /* renamed from: a */
            public AbstractC4716b.AbstractC4717a mo8266a(String str, boolean z) {
                synchronized (this) {
                    this.f33126b.put(str, Boolean.valueOf(z));
                }
                return this;
            }

            @Override // com.p373ta.utdid2.p376b.p377a.AbstractC4716b.AbstractC4717a
            /* renamed from: a */
            public AbstractC4716b.AbstractC4717a mo8271a(String str) {
                synchronized (this) {
                    this.f33126b.put(str, this);
                }
                return this;
            }
        }

        /* renamed from: a */
        public void m8275a(boolean z) {
            synchronized (this) {
                this.f33124j = z;
            }
        }

        /* renamed from: a */
        public void m8276a(Map map) {
            if (map != null) {
                synchronized (this) {
                    this.f33119a = map;
                }
            }
        }

        @Override // com.p373ta.utdid2.p376b.p377a.AbstractC4716b
        /* renamed from: a */
        public AbstractC4716b.AbstractC4717a mo8281a() {
            return new C4722a();
        }

        /* renamed from: a */
        private FileOutputStream m8277a(File file) {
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

    /* renamed from: a */
    private File m8288a() {
        File file;
        synchronized (this.f33116a) {
            file = this.f33115a;
        }
        return file;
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
    public com.p373ta.utdid2.p376b.p377a.AbstractC4716b m8284a(java.lang.String r5, int r6) {
        /*
            r4 = this;
            java.io.File r5 = r4.m8282b(r5)
            java.lang.Object r0 = com.p373ta.utdid2.p376b.p377a.C4720d.f33114b
            monitor-enter(r0)
            java.util.HashMap<java.io.File, com.ta.utdid2.b.a.d$a> r1 = r4.f33117a     // Catch: java.lang.Throwable -> La6
            java.lang.Object r1 = r1.get(r5)     // Catch: java.lang.Throwable -> La6
            com.ta.utdid2.b.a.d$a r1 = (com.p373ta.utdid2.p376b.p377a.C4720d.C4721a) r1     // Catch: java.lang.Throwable -> La6
            if (r1 == 0) goto L19
            boolean r2 = r1.m8273d()     // Catch: java.lang.Throwable -> La6
            if (r2 != 0) goto L19
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La6
            return r1
        L19:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La6
            java.io.File r0 = m8286a(r5)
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
            java.util.HashMap r2 = com.p373ta.utdid2.p376b.p377a.C4723e.m8264a(r0)     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L4a org.xmlpull.v1.XmlPullParserException -> L53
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
            java.lang.Object r3 = com.p373ta.utdid2.p376b.p377a.C4720d.f33114b
            monitor-enter(r3)
            if (r1 == 0) goto L8c
            r1.m8276a(r2)     // Catch: java.lang.Throwable -> La3
            goto La1
        L8c:
            java.util.HashMap<java.io.File, com.ta.utdid2.b.a.d$a> r0 = r4.f33117a     // Catch: java.lang.Throwable -> La3
            java.lang.Object r0 = r0.get(r5)     // Catch: java.lang.Throwable -> La3
            r1 = r0
            com.ta.utdid2.b.a.d$a r1 = (com.p373ta.utdid2.p376b.p377a.C4720d.C4721a) r1     // Catch: java.lang.Throwable -> La3
            if (r1 != 0) goto La1
            com.ta.utdid2.b.a.d$a r1 = new com.ta.utdid2.b.a.d$a     // Catch: java.lang.Throwable -> La3
            r1.<init>(r5, r6, r2)     // Catch: java.lang.Throwable -> La3
            java.util.HashMap<java.io.File, com.ta.utdid2.b.a.d$a> r6 = r4.f33117a     // Catch: java.lang.Throwable -> La3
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
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p373ta.utdid2.p376b.p377a.C4720d.m8284a(java.lang.String, int):com.ta.utdid2.b.a.b");
    }

    /* renamed from: a */
    public static File m8286a(File file) {
        return new File(file.getPath() + ".bak");
    }
}
