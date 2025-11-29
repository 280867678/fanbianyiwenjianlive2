package com.p302ta.utdid2.p305b.p306a;

import com.p302ta.utdid2.p305b.p306a.AbstractC5729b;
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
public class C5733d {

    /* renamed from: b */
    private static final Object f30737b = new Object();

    /* renamed from: a */
    private File f30738a;

    /* renamed from: a */
    private final Object f30739a = new Object();

    /* renamed from: a */
    private HashMap<File, C5734a> f30740a = new HashMap<>();

    public C5733d(String str) {
        if (str == null || str.length() <= 0) {
            throw new RuntimeException("Directory can not be empty");
        }
        this.f30738a = new File(str);
    }

    /* renamed from: a */
    private File m4925a(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        throw new IllegalArgumentException("File " + str + " contains a path separator");
    }

    /* renamed from: a */
    private File m4928a() {
        File file;
        synchronized (this.f30739a) {
            file = this.f30738a;
        }
        return file;
    }

    /* renamed from: b */
    private File m4922b(String str) {
        File a = m4928a();
        return m4925a(a, str + ".xml");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
        if (r0 == null) goto L_0x0083;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0070, code lost:
        if (r3 == null) goto L_0x007e;
     */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0086 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.p302ta.utdid2.p305b.p306a.AbstractC5729b m4924a(java.lang.String r5, int r6) {
        /*
            r4 = this;
            java.io.File r5 = r4.m4922b(r5)
            java.lang.Object r0 = com.p302ta.utdid2.p305b.p306a.C5733d.f30737b
            monitor-enter(r0)
            java.util.HashMap<java.io.File, com.ta.utdid2.b.a.d$a> r1 = r4.f30740a     // Catch: all -> 0x00a6
            java.lang.Object r1 = r1.get(r5)     // Catch: all -> 0x00a6
            com.ta.utdid2.b.a.d$a r1 = (com.p302ta.utdid2.p305b.p306a.C5733d.C5734a) r1     // Catch: all -> 0x00a6
            if (r1 == 0) goto L_0x0019
            boolean r2 = r1.m4913d()     // Catch: all -> 0x00a6
            if (r2 != 0) goto L_0x0019
            monitor-exit(r0)     // Catch: all -> 0x00a6
            return r1
        L_0x0019:
            monitor-exit(r0)     // Catch: all -> 0x00a6
            java.io.File r0 = m4926a(r5)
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
            java.util.HashMap r2 = com.p302ta.utdid2.p305b.p306a.C5736e.m4904a(r0)     // Catch: all -> 0x0047, Exception -> 0x004a, XmlPullParserException -> 0x0053
            r0.close()     // Catch: all -> 0x0047, Exception -> 0x004a, XmlPullParserException -> 0x0053
        L_0x0043:
            r0.close()     // Catch: Throwable -> 0x0083
            goto L_0x0083
        L_0x0047:
            r5 = move-exception
            r2 = r0
            goto L_0x0078
        L_0x004a:
            goto L_0x004f
        L_0x004c:
            r5 = move-exception
            goto L_0x0078
        L_0x004e:
            r0 = r2
        L_0x004f:
            if (r0 == 0) goto L_0x0083
            goto L_0x0043
        L_0x0052:
            r0 = r2
        L_0x0053:
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: all -> 0x0067, Exception -> 0x006f
            r3.<init>(r5)     // Catch: all -> 0x0067, Exception -> 0x006f
            int r0 = r3.available()     // Catch: all -> 0x0062, Exception -> 0x0065
            byte[] r0 = new byte[r0]     // Catch: all -> 0x0062, Exception -> 0x0065
            r3.read(r0)     // Catch: all -> 0x0062, Exception -> 0x0065
            goto L_0x0072
        L_0x0062:
            r5 = move-exception
            r2 = r3
            goto L_0x0069
        L_0x0065:
            goto L_0x0070
        L_0x0067:
            r5 = move-exception
            r2 = r0
        L_0x0069:
            if (r2 == 0) goto L_0x006e
            r2.close()     // Catch: Throwable -> 0x006e
        L_0x006e:
            throw r5     // Catch: all -> 0x004c
        L_0x006f:
            r3 = r0
        L_0x0070:
            if (r3 == 0) goto L_0x007e
        L_0x0072:
            r3.close()     // Catch: Throwable -> 0x007e
            goto L_0x007e
        L_0x0076:
            r5 = move-exception
            r2 = r3
        L_0x0078:
            if (r2 == 0) goto L_0x007d
            r2.close()     // Catch: Throwable -> 0x007d
        L_0x007d:
            throw r5
        L_0x007e:
            if (r3 == 0) goto L_0x0083
            r3.close()     // Catch: Throwable -> 0x0083
        L_0x0083:
            java.lang.Object r3 = com.p302ta.utdid2.p305b.p306a.C5733d.f30737b
            monitor-enter(r3)
            if (r1 == 0) goto L_0x008c
            r1.m4916a(r2)     // Catch: all -> 0x00a3
            goto L_0x00a1
        L_0x008c:
            java.util.HashMap<java.io.File, com.ta.utdid2.b.a.d$a> r0 = r4.f30740a     // Catch: all -> 0x00a3
            java.lang.Object r0 = r0.get(r5)     // Catch: all -> 0x00a3
            r1 = r0
            com.ta.utdid2.b.a.d$a r1 = (com.p302ta.utdid2.p305b.p306a.C5733d.C5734a) r1     // Catch: all -> 0x00a3
            if (r1 != 0) goto L_0x00a1
            com.ta.utdid2.b.a.d$a r1 = new com.ta.utdid2.b.a.d$a     // Catch: all -> 0x00a3
            r1.<init>(r5, r6, r2)     // Catch: all -> 0x00a3
            java.util.HashMap<java.io.File, com.ta.utdid2.b.a.d$a> r6 = r4.f30740a     // Catch: all -> 0x00a3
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
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p302ta.utdid2.p305b.p306a.C5733d.m4924a(java.lang.String, int):com.ta.utdid2.b.a.b");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static File m4926a(File file) {
        return new File(file.getPath() + ".bak");
    }

    /* renamed from: com.ta.utdid2.b.a.d$a */
    /* loaded from: classes2.dex */
    private static final class C5734a implements AbstractC5729b {

        /* renamed from: c */
        private static final Object f30741c = new Object();

        /* renamed from: a */
        private Map f30742a;

        /* renamed from: a */
        private WeakHashMap<AbstractC5729b.AbstractC5731b, Object> f30743a;

        /* renamed from: b */
        private final File f30744b;

        /* renamed from: c */
        private final int f30745c;

        /* renamed from: c */
        private final File f30746c;

        /* renamed from: j */
        private boolean f30747j = false;

        C5734a(File file, int i, Map map) {
            this.f30744b = file;
            this.f30746c = C5733d.m4926a(file);
            this.f30745c = i;
            this.f30742a = map == null ? new HashMap() : map;
            this.f30743a = new WeakHashMap<>();
        }

        @Override // com.p302ta.utdid2.p305b.p306a.AbstractC5729b
        /* renamed from: b */
        public boolean mo4914b() {
            File file = this.f30744b;
            return file != null && new File(file.getAbsolutePath()).exists();
        }

        /* renamed from: a */
        public void m4915a(boolean z) {
            synchronized (this) {
                this.f30747j = z;
            }
        }

        /* renamed from: d */
        public boolean m4913d() {
            boolean z;
            synchronized (this) {
                z = this.f30747j;
            }
            return z;
        }

        /* renamed from: a */
        public void m4916a(Map map) {
            if (map != null) {
                synchronized (this) {
                    this.f30742a = map;
                }
            }
        }

        @Override // com.p302ta.utdid2.p305b.p306a.AbstractC5729b
        public Map<String, ?> getAll() {
            HashMap hashMap;
            synchronized (this) {
                hashMap = new HashMap(this.f30742a);
            }
            return hashMap;
        }

        @Override // com.p302ta.utdid2.p305b.p306a.AbstractC5729b
        public String getString(String str, String str2) {
            String str3;
            synchronized (this) {
                str3 = (String) this.f30742a.get(str);
                if (str3 == null) {
                    str3 = str2;
                }
            }
            return str3;
        }

        @Override // com.p302ta.utdid2.p305b.p306a.AbstractC5729b
        public long getLong(String str, long j) {
            synchronized (this) {
                Long l = (Long) this.f30742a.get(str);
                if (l != null) {
                    j = l.longValue();
                }
            }
            return j;
        }

        /* renamed from: com.ta.utdid2.b.a.d$a$a */
        /* loaded from: classes2.dex */
        public final class C5735a implements AbstractC5729b.AbstractC5730a {

            /* renamed from: b */
            private final Map<String, Object> f30749b = new HashMap();

            /* renamed from: k */
            private boolean f30750k = false;

            public C5735a() {
            }

            @Override // com.p302ta.utdid2.p305b.p306a.AbstractC5729b.AbstractC5730a
            /* renamed from: a */
            public AbstractC5729b.AbstractC5730a mo4907a(String str, String str2) {
                synchronized (this) {
                    this.f30749b.put(str, str2);
                }
                return this;
            }

            @Override // com.p302ta.utdid2.p305b.p306a.AbstractC5729b.AbstractC5730a
            /* renamed from: a */
            public AbstractC5729b.AbstractC5730a mo4909a(String str, int i) {
                synchronized (this) {
                    this.f30749b.put(str, Integer.valueOf(i));
                }
                return this;
            }

            @Override // com.p302ta.utdid2.p305b.p306a.AbstractC5729b.AbstractC5730a
            /* renamed from: a */
            public AbstractC5729b.AbstractC5730a mo4908a(String str, long j) {
                synchronized (this) {
                    this.f30749b.put(str, Long.valueOf(j));
                }
                return this;
            }

            @Override // com.p302ta.utdid2.p305b.p306a.AbstractC5729b.AbstractC5730a
            /* renamed from: a */
            public AbstractC5729b.AbstractC5730a mo4910a(String str, float f) {
                synchronized (this) {
                    this.f30749b.put(str, Float.valueOf(f));
                }
                return this;
            }

            @Override // com.p302ta.utdid2.p305b.p306a.AbstractC5729b.AbstractC5730a
            /* renamed from: a */
            public AbstractC5729b.AbstractC5730a mo4906a(String str, boolean z) {
                synchronized (this) {
                    this.f30749b.put(str, Boolean.valueOf(z));
                }
                return this;
            }

            @Override // com.p302ta.utdid2.p305b.p306a.AbstractC5729b.AbstractC5730a
            /* renamed from: a */
            public AbstractC5729b.AbstractC5730a mo4911a(String str) {
                synchronized (this) {
                    this.f30749b.put(str, this);
                }
                return this;
            }

            @Override // com.p302ta.utdid2.p305b.p306a.AbstractC5729b.AbstractC5730a
            /* renamed from: b */
            public AbstractC5729b.AbstractC5730a mo4905b() {
                synchronized (this) {
                    this.f30750k = true;
                }
                return this;
            }

            @Override // com.p302ta.utdid2.p305b.p306a.AbstractC5729b.AbstractC5730a
            public boolean commit() {
                boolean z;
                ArrayList arrayList;
                HashSet<AbstractC5729b.AbstractC5731b> hashSet;
                boolean e;
                synchronized (C5733d.f30737b) {
                    z = C5734a.this.f30743a.size() > 0;
                    arrayList = null;
                    if (z) {
                        arrayList = new ArrayList();
                        hashSet = new HashSet(C5734a.this.f30743a.keySet());
                    } else {
                        hashSet = null;
                    }
                    synchronized (this) {
                        if (this.f30750k) {
                            C5734a.this.f30742a.clear();
                            this.f30750k = false;
                        }
                        for (Map.Entry<String, Object> entry : this.f30749b.entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            if (value == this) {
                                C5734a.this.f30742a.remove(key);
                            } else {
                                C5734a.this.f30742a.put(key, value);
                            }
                            if (z) {
                                arrayList.add(key);
                            }
                        }
                        this.f30749b.clear();
                    }
                    e = C5734a.this.m4912e();
                    if (e) {
                        C5734a.this.m4915a(true);
                    }
                }
                if (z) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        String str = (String) arrayList.get(size);
                        for (AbstractC5729b.AbstractC5731b bVar : hashSet) {
                            if (bVar != null) {
                                bVar.m4935a(C5734a.this, str);
                            }
                        }
                    }
                }
                return e;
            }
        }

        @Override // com.p302ta.utdid2.p305b.p306a.AbstractC5729b
        /* renamed from: a */
        public AbstractC5729b.AbstractC5730a mo4921a() {
            return new C5735a();
        }

        /* renamed from: a */
        private FileOutputStream m4917a(File file) {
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
        public boolean m4912e() {
            if (this.f30744b.exists()) {
                if (this.f30746c.exists()) {
                    this.f30744b.delete();
                } else if (!this.f30744b.renameTo(this.f30746c)) {
                    return false;
                }
            }
            try {
                FileOutputStream a = m4917a(this.f30744b);
                if (a == null) {
                    return false;
                }
                C5736e.m4901a(this.f30742a, a);
                a.close();
                this.f30746c.delete();
                return true;
            } catch (Exception unused) {
                if (this.f30744b.exists()) {
                    this.f30744b.delete();
                }
                return false;
            }
        }
    }
}
