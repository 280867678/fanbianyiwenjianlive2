package com.p401ta.utdid2.p404b.p405a;

import com.p401ta.utdid2.p404b.p405a.AbstractC3829b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: com.ta.utdid2.b.a.d */
/* loaded from: classes.dex */
public class C3833d {

    /* renamed from: b */
    private static final Object f17929b = new Object();

    /* renamed from: a */
    private File f17930a;

    /* renamed from: a */
    private final Object f17931a = new Object();

    /* renamed from: a */
    private HashMap<File, C3834a> f17932a = new HashMap<>();

    public C3833d(String str) {
        if (str == null || str.length() <= 0) {
            throw new RuntimeException("Directory can not be empty");
        }
        this.f17930a = new File(str);
    }

    /* renamed from: a */
    private File m6383a(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        throw new IllegalArgumentException("File " + str + " contains a path separator");
    }

    /* renamed from: a */
    private File m6386a() {
        File file;
        synchronized (this.f17931a) {
            file = this.f17930a;
        }
        return file;
    }

    /* renamed from: b */
    private File m6380b(String str) {
        File a = m6386a();
        return m6383a(a, str + ".xml");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
        if (r0 == null) goto L_0x0086;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0083, code lost:
        if (r0 != null) goto L_0x0043;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.p401ta.utdid2.p404b.p405a.AbstractC3829b m6382a(java.lang.String r5, int r6) {
        /*
            r4 = this;
            java.io.File r5 = r4.m6380b(r5)
            java.lang.Object r0 = com.p401ta.utdid2.p404b.p405a.C3833d.f17929b
            monitor-enter(r0)
            java.util.HashMap<java.io.File, com.ta.utdid2.b.a.d$a> r1 = r4.f17932a     // Catch: all -> 0x00a9
            java.lang.Object r1 = r1.get(r5)     // Catch: all -> 0x00a9
            com.ta.utdid2.b.a.d$a r1 = (com.p401ta.utdid2.p404b.p405a.C3833d.C3834a) r1     // Catch: all -> 0x00a9
            if (r1 == 0) goto L_0x0019
            boolean r2 = r1.m6372c()     // Catch: all -> 0x00a9
            if (r2 != 0) goto L_0x0019
            monitor-exit(r0)     // Catch: all -> 0x00a9
            return r1
        L_0x0019:
            monitor-exit(r0)     // Catch: all -> 0x00a9
            java.io.File r0 = m6384a(r5)
            boolean r2 = r0.exists()
            if (r2 == 0) goto L_0x002a
            r5.delete()
            r0.renameTo(r5)
        L_0x002a:
            boolean r0 = r5.exists()
            r2 = 0
            if (r0 == 0) goto L_0x0086
            boolean r0 = r5.canRead()
            if (r0 == 0) goto L_0x0086
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: all -> 0x004c, Exception -> 0x004e, XmlPullParserException -> 0x0052
            r0.<init>(r5)     // Catch: all -> 0x004c, Exception -> 0x004e, XmlPullParserException -> 0x0052
            java.util.HashMap r2 = com.p401ta.utdid2.p404b.p405a.C3836e.m6363a(r0)     // Catch: all -> 0x0047, Exception -> 0x004a, XmlPullParserException -> 0x0053
            r0.close()     // Catch: all -> 0x0047, Exception -> 0x004a, XmlPullParserException -> 0x0053
        L_0x0043:
            r0.close()     // Catch: Throwable -> 0x0086
            goto L_0x0086
        L_0x0047:
            r5 = move-exception
            r2 = r0
            goto L_0x007d
        L_0x004a:
            goto L_0x004f
        L_0x004c:
            r5 = move-exception
            goto L_0x007d
        L_0x004e:
            r0 = r2
        L_0x004f:
            if (r0 == 0) goto L_0x0086
            goto L_0x0043
        L_0x0052:
            r0 = r2
        L_0x0053:
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: all -> 0x006f, Exception -> 0x0077
            r3.<init>(r5)     // Catch: all -> 0x006f, Exception -> 0x0077
            int r0 = r3.available()     // Catch: all -> 0x006a, Exception -> 0x006d
            byte[] r0 = new byte[r0]     // Catch: all -> 0x006a, Exception -> 0x006d
            r3.read(r0)     // Catch: all -> 0x006a, Exception -> 0x006d
            r3.close()     // Catch: Throwable -> 0x0068
            goto L_0x0068
        L_0x0065:
            r5 = move-exception
            r2 = r3
            goto L_0x007d
        L_0x0068:
            r0 = r3
            goto L_0x0083
        L_0x006a:
            r5 = move-exception
            r2 = r3
            goto L_0x0071
        L_0x006d:
            r0 = r3
            goto L_0x0077
        L_0x006f:
            r5 = move-exception
            r2 = r0
        L_0x0071:
            if (r2 == 0) goto L_0x0076
            r2.close()     // Catch: Throwable -> 0x0076
        L_0x0076:
            throw r5     // Catch: all -> 0x004c
        L_0x0077:
            if (r0 == 0) goto L_0x0083
            r0.close()     // Catch: Throwable -> 0x0083
            goto L_0x0083
        L_0x007d:
            if (r2 == 0) goto L_0x0082
            r2.close()     // Catch: Throwable -> 0x0082
        L_0x0082:
            throw r5
        L_0x0083:
            if (r0 == 0) goto L_0x0086
            goto L_0x0043
        L_0x0086:
            java.lang.Object r3 = com.p401ta.utdid2.p404b.p405a.C3833d.f17929b
            monitor-enter(r3)
            if (r1 == 0) goto L_0x008f
            r1.m6374a(r2)     // Catch: all -> 0x00a6
            goto L_0x00a4
        L_0x008f:
            java.util.HashMap<java.io.File, com.ta.utdid2.b.a.d$a> r0 = r4.f17932a     // Catch: all -> 0x00a6
            java.lang.Object r0 = r0.get(r5)     // Catch: all -> 0x00a6
            r1 = r0
            com.ta.utdid2.b.a.d$a r1 = (com.p401ta.utdid2.p404b.p405a.C3833d.C3834a) r1     // Catch: all -> 0x00a6
            if (r1 != 0) goto L_0x00a4
            com.ta.utdid2.b.a.d$a r1 = new com.ta.utdid2.b.a.d$a     // Catch: all -> 0x00a6
            r1.<init>(r5, r6, r2)     // Catch: all -> 0x00a6
            java.util.HashMap<java.io.File, com.ta.utdid2.b.a.d$a> r6 = r4.f17932a     // Catch: all -> 0x00a6
            r6.put(r5, r1)     // Catch: all -> 0x00a6
        L_0x00a4:
            monitor-exit(r3)     // Catch: all -> 0x00a6
            return r1
        L_0x00a6:
            r5 = move-exception
            monitor-exit(r3)     // Catch: all -> 0x00a6
            throw r5
        L_0x00a9:
            r5 = move-exception
            monitor-exit(r0)     // Catch: all -> 0x00a9
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p401ta.utdid2.p404b.p405a.C3833d.m6382a(java.lang.String, int):com.ta.utdid2.b.a.b");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static File m6384a(File file) {
        return new File(file.getPath() + ".bak");
    }

    /* renamed from: com.ta.utdid2.b.a.d$a */
    /* loaded from: classes.dex */
    private static final class C3834a implements AbstractC3829b {

        /* renamed from: c */
        private static final Object f17933c = new Object();

        /* renamed from: a */
        private Map f17934a;

        /* renamed from: a */
        private WeakHashMap<AbstractC3829b.AbstractC3831b, Object> f17935a;

        /* renamed from: b */
        private final int f17936b;

        /* renamed from: b */
        private final File f17937b;

        /* renamed from: c */
        private final File f17938c;

        /* renamed from: g */
        private boolean f17939g = false;

        C3834a(File file, int i, Map map) {
            this.f17937b = file;
            this.f17938c = C3833d.m6384a(file);
            this.f17936b = i;
            this.f17934a = map == null ? new HashMap() : map;
            this.f17935a = new WeakHashMap<>();
        }

        @Override // com.p401ta.utdid2.p404b.p405a.AbstractC3829b
        /* renamed from: a  reason: collision with other method in class */
        public final boolean mo26288a() {
            File file = this.f17937b;
            return file != null && new File(file.getAbsolutePath()).exists();
        }

        /* renamed from: a */
        public final void m6373a(boolean z) {
            synchronized (this) {
                this.f17939g = z;
            }
        }

        /* renamed from: c */
        public final boolean m6372c() {
            boolean z;
            synchronized (this) {
                z = this.f17939g;
            }
            return z;
        }

        /* renamed from: a */
        public final void m6374a(Map map) {
            if (map != null) {
                synchronized (this) {
                    this.f17934a = map;
                }
            }
        }

        @Override // com.p401ta.utdid2.p404b.p405a.AbstractC3829b
        public final Map<String, ?> getAll() {
            HashMap hashMap;
            synchronized (this) {
                hashMap = new HashMap(this.f17934a);
            }
            return hashMap;
        }

        @Override // com.p401ta.utdid2.p404b.p405a.AbstractC3829b
        public final String getString(String str, String str2) {
            String str3;
            synchronized (this) {
                str3 = (String) this.f17934a.get(str);
                if (str3 == null) {
                    str3 = str2;
                }
            }
            return str3;
        }

        @Override // com.p401ta.utdid2.p404b.p405a.AbstractC3829b
        public final long getLong(String str, long j) {
            synchronized (this) {
                Long l = (Long) this.f17934a.get(str);
                if (l != null) {
                    j = l.longValue();
                }
            }
            return j;
        }

        /* renamed from: com.ta.utdid2.b.a.d$a$a */
        /* loaded from: classes.dex */
        public final class C3835a implements AbstractC3829b.AbstractC3830a {

            /* renamed from: b */
            private final Map<String, Object> f17941b = new HashMap();

            /* renamed from: h */
            private boolean f17942h = false;

            public C3835a() {
            }

            @Override // com.p401ta.utdid2.p404b.p405a.AbstractC3829b.AbstractC3830a
            /* renamed from: a */
            public final AbstractC3829b.AbstractC3830a mo6366a(String str, String str2) {
                synchronized (this) {
                    this.f17941b.put(str, str2);
                }
                return this;
            }

            @Override // com.p401ta.utdid2.p404b.p405a.AbstractC3829b.AbstractC3830a
            /* renamed from: a */
            public final AbstractC3829b.AbstractC3830a mo6368a(String str, int i) {
                synchronized (this) {
                    this.f17941b.put(str, Integer.valueOf(i));
                }
                return this;
            }

            @Override // com.p401ta.utdid2.p404b.p405a.AbstractC3829b.AbstractC3830a
            /* renamed from: a */
            public final AbstractC3829b.AbstractC3830a mo6367a(String str, long j) {
                synchronized (this) {
                    this.f17941b.put(str, Long.valueOf(j));
                }
                return this;
            }

            @Override // com.p401ta.utdid2.p404b.p405a.AbstractC3829b.AbstractC3830a
            /* renamed from: a */
            public final AbstractC3829b.AbstractC3830a mo6369a(String str, float f) {
                synchronized (this) {
                    this.f17941b.put(str, Float.valueOf(f));
                }
                return this;
            }

            @Override // com.p401ta.utdid2.p404b.p405a.AbstractC3829b.AbstractC3830a
            /* renamed from: a */
            public final AbstractC3829b.AbstractC3830a mo6365a(String str, boolean z) {
                synchronized (this) {
                    this.f17941b.put(str, Boolean.valueOf(z));
                }
                return this;
            }

            @Override // com.p401ta.utdid2.p404b.p405a.AbstractC3829b.AbstractC3830a
            /* renamed from: a */
            public final AbstractC3829b.AbstractC3830a mo6370a(String str) {
                synchronized (this) {
                    this.f17941b.put(str, this);
                }
                return this;
            }

            @Override // com.p401ta.utdid2.p404b.p405a.AbstractC3829b.AbstractC3830a
            /* renamed from: b */
            public final AbstractC3829b.AbstractC3830a mo6364b() {
                synchronized (this) {
                    this.f17942h = true;
                }
                return this;
            }

            @Override // com.p401ta.utdid2.p404b.p405a.AbstractC3829b.AbstractC3830a
            public final boolean commit() {
                boolean z;
                ArrayList arrayList;
                HashSet<AbstractC3829b.AbstractC3831b> hashSet;
                boolean d;
                synchronized (C3833d.f17929b) {
                    z = C3834a.this.f17935a.size() > 0;
                    arrayList = null;
                    if (z) {
                        arrayList = new ArrayList();
                        hashSet = new HashSet(C3834a.this.f17935a.keySet());
                    } else {
                        hashSet = null;
                    }
                    synchronized (this) {
                        if (this.f17942h) {
                            C3834a.this.f17934a.clear();
                            this.f17942h = false;
                        }
                        for (Map.Entry<String, Object> entry : this.f17941b.entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            if (value == this) {
                                C3834a.this.f17934a.remove(key);
                            } else {
                                C3834a.this.f17934a.put(key, value);
                            }
                            if (z) {
                                arrayList.add(key);
                            }
                        }
                        this.f17941b.clear();
                    }
                    d = C3834a.this.m6371d();
                    if (d) {
                        C3834a.this.m6373a(true);
                    }
                }
                if (z) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        String str = (String) arrayList.get(size);
                        for (AbstractC3829b.AbstractC3831b bVar : hashSet) {
                            if (bVar != null) {
                                bVar.m6393a(C3834a.this, str);
                            }
                        }
                    }
                }
                return d;
            }
        }

        @Override // com.p401ta.utdid2.p404b.p405a.AbstractC3829b
        /* renamed from: a */
        public final AbstractC3829b.AbstractC3830a mo26288a() {
            return new C3835a();
        }

        /* renamed from: a */
        private FileOutputStream m6375a(File file) {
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
        /* renamed from: d */
        public boolean m6371d() {
            if (this.f17937b.exists()) {
                if (this.f17938c.exists()) {
                    this.f17937b.delete();
                } else if (!this.f17937b.renameTo(this.f17938c)) {
                    return false;
                }
            }
            try {
                FileOutputStream a = m6375a(this.f17937b);
                if (a == null) {
                    return false;
                }
                C3836e.m6360a(this.f17934a, a);
                a.close();
                this.f17938c.delete();
                return true;
            } catch (Exception unused) {
                if (this.f17937b.exists()) {
                    this.f17937b.delete();
                }
                return false;
            }
        }
    }
}
