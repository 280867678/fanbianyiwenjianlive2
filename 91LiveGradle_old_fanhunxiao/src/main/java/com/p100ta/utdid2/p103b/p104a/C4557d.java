package com.p100ta.utdid2.p103b.p104a;

import com.p100ta.utdid2.p103b.p104a.AbstractC4553b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: com.ta.utdid2.b.a.d */
public class C4557d {

    /* renamed from: b */
    private static final Object f2042b = new Object();

    /* renamed from: a */
    private File f2043a;

    /* renamed from: a */
    private final Object f2044a = new Object();

    /* renamed from: a */
    private HashMap<File, C4558a> f2045a = new HashMap<>();

    public C4557d(String str) {
        if (str == null || str.length() <= 0) {
            throw new RuntimeException("Directory can not be empty");
        }
        this.f2043a = new File(str);
    }

    /* renamed from: a */
    private File m2229a(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        throw new IllegalArgumentException("File " + str + " contains a path separator");
    }

    /* renamed from: a */
    private File m2227a() {
        File file;
        synchronized (this.f2044a) {
            file = this.f2043a;
        }
        return file;
    }

    /* renamed from: b */
    private File m2232b(String str) {
        File a = m2227a();
        return m2229a(a, str + ".xml");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001a, code lost:
        r0 = m2228a(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0022, code lost:
        if (r0.exists() == false) goto L_0x002a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0024, code lost:
        r5.delete();
        r0.renameTo(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002a, code lost:
        r2 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002f, code lost:
        if (r5.exists() == false) goto L_0x0083;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0035, code lost:
        if (r5.canRead() == false) goto L_0x0083;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r0 = new java.io.FileInputStream(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
        r2 = com.p100ta.utdid2.p103b.p104a.C4560e.m2253a(r0);
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0047, code lost:
        r5 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0048, code lost:
        r2 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x004c, code lost:
        r5 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x004e, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x004f, code lost:
        if (r0 != null) goto L_0x0043;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0052, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        r3 = new java.io.FileInputStream(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
        r3.read(new byte[r3.available()]);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:?, code lost:
        r3.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0067, code lost:
        r5 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0068, code lost:
        r2 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x006c, code lost:
        r5 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x006d, code lost:
        r2 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x006e, code lost:
        if (r2 != null) goto L_0x0070;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:?, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:?, code lost:
        throw r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0074, code lost:
        if (r2 != null) goto L_0x0076;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:?, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0079, code lost:
        throw r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x007a, code lost:
        r3 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x007b, code lost:
        if (r3 != null) goto L_0x0061;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x007e, code lost:
        if (r3 != null) goto L_0x0080;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0080, code lost:
        r3.close();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:32:0x0053 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x0073 */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0070 A[SYNTHETIC, Splitter:B:45:0x0070] */
    /* renamed from: a */
    public AbstractC4553b mo50710a(String str, int i) {
        C4558a aVar;
        HashMap hashMap;
        File b = m2232b(str);
        synchronized (f2042b) {
            aVar = this.f2045a.get(b);
            if (aVar != null && !aVar.mo50713d()) {
                return aVar;
            }
        }
        synchronized (f2042b) {
            if (aVar != null) {
                aVar.mo50711a(hashMap);
            } else {
                aVar = this.f2045a.get(b);
                if (aVar == null) {
                    aVar = new C4558a(b, i, hashMap);
                    this.f2045a.put(b, aVar);
                }
            }
        }
        return aVar;
    }

    /* access modifiers changed from: private */
    /* renamed from: a */
    public static File m2228a(File file) {
        return new File(file.getPath() + ".bak");
    }

    /* renamed from: com.ta.utdid2.b.a.d$a */
    private static final class C4558a implements AbstractC4553b {

        /* renamed from: c */
        private static final Object f2046c = new Object();

        /* renamed from: a */
        private Map f2047a;

        /* renamed from: a */
        private WeakHashMap<AbstractC4553b.AbstractC4555b, Object> f2048a;

        /* renamed from: b */
        private final File f2049b;

        /* renamed from: c */
        private final int f2050c;

        /* renamed from: c */
        private final File f2051c;

        /* renamed from: j */
        private boolean f2052j = false;

        C4558a(File file, int i, Map map) {
            this.f2049b = file;
            this.f2051c = C4557d.m2228a(file);
            this.f2050c = i;
            this.f2047a = map == null ? new HashMap() : map;
            this.f2048a = new WeakHashMap<>();
        }

        @Override // com.p100ta.utdid2.p103b.p104a.AbstractC4553b
        /* renamed from: b */
        public boolean mo50693b() {
            File file = this.f2049b;
            return file != null && new File(file.getAbsolutePath()).exists();
        }

        /* renamed from: a */
        public void mo50712a(boolean z) {
            synchronized (this) {
                this.f2052j = z;
            }
        }

        /* renamed from: d */
        public boolean mo50713d() {
            boolean z;
            synchronized (this) {
                z = this.f2052j;
            }
            return z;
        }

        /* renamed from: a */
        public void mo50711a(Map map) {
            if (map != null) {
                synchronized (this) {
                    this.f2047a = map;
                }
            }
        }

        @Override // com.p100ta.utdid2.p103b.p104a.AbstractC4553b
        public Map<String, ?> getAll() {
            HashMap hashMap;
            synchronized (this) {
                hashMap = new HashMap(this.f2047a);
            }
            return hashMap;
        }

        @Override // com.p100ta.utdid2.p103b.p104a.AbstractC4553b
        public String getString(String str, String str2) {
            String str3;
            synchronized (this) {
                str3 = (String) this.f2047a.get(str);
                if (str3 == null) {
                    str3 = str2;
                }
            }
            return str3;
        }

        @Override // com.p100ta.utdid2.p103b.p104a.AbstractC4553b
        public long getLong(String str, long j) {
            synchronized (this) {
                Long l = (Long) this.f2047a.get(str);
                if (l != null) {
                    j = l.longValue();
                }
            }
            return j;
        }

        /* renamed from: com.ta.utdid2.b.a.d$a$a */
        public final class C4559a implements AbstractC4553b.AbstractC4554a {

            /* renamed from: b */
            private final Map<String, Object> f2054b = new HashMap();

            /* renamed from: k */
            private boolean f2055k = false;

            public C4559a() {
            }

            @Override // com.p100ta.utdid2.p103b.p104a.AbstractC4553b.AbstractC4554a
            /* renamed from: a */
            public AbstractC4553b.AbstractC4554a mo50701a(String str, String str2) {
                synchronized (this) {
                    this.f2054b.put(str, str2);
                }
                return this;
            }

            @Override // com.p100ta.utdid2.p103b.p104a.AbstractC4553b.AbstractC4554a
            /* renamed from: a */
            public AbstractC4553b.AbstractC4554a mo50699a(String str, int i) {
                synchronized (this) {
                    this.f2054b.put(str, Integer.valueOf(i));
                }
                return this;
            }

            @Override // com.p100ta.utdid2.p103b.p104a.AbstractC4553b.AbstractC4554a
            /* renamed from: a */
            public AbstractC4553b.AbstractC4554a mo50700a(String str, long j) {
                synchronized (this) {
                    this.f2054b.put(str, Long.valueOf(j));
                }
                return this;
            }

            @Override // com.p100ta.utdid2.p103b.p104a.AbstractC4553b.AbstractC4554a
            /* renamed from: a */
            public AbstractC4553b.AbstractC4554a mo50698a(String str, float f) {
                synchronized (this) {
                    this.f2054b.put(str, Float.valueOf(f));
                }
                return this;
            }

            @Override // com.p100ta.utdid2.p103b.p104a.AbstractC4553b.AbstractC4554a
            /* renamed from: a */
            public AbstractC4553b.AbstractC4554a mo50702a(String str, boolean z) {
                synchronized (this) {
                    this.f2054b.put(str, Boolean.valueOf(z));
                }
                return this;
            }

            @Override // com.p100ta.utdid2.p103b.p104a.AbstractC4553b.AbstractC4554a
            /* renamed from: a */
            public AbstractC4553b.AbstractC4554a mo50697a(String str) {
                synchronized (this) {
                    this.f2054b.put(str, this);
                }
                return this;
            }

            @Override // com.p100ta.utdid2.p103b.p104a.AbstractC4553b.AbstractC4554a
            /* renamed from: b */
            public AbstractC4553b.AbstractC4554a mo50703b() {
                synchronized (this) {
                    this.f2055k = true;
                }
                return this;
            }

            @Override // com.p100ta.utdid2.p103b.p104a.AbstractC4553b.AbstractC4554a
            public boolean commit() {
                boolean z;
                ArrayList arrayList;
                HashSet<AbstractC4553b.AbstractC4555b> hashSet;
                boolean e;
                synchronized (C4557d.f2042b) {
                    z = C4558a.this.f2048a.size() > 0;
                    arrayList = null;
                    if (z) {
                        arrayList = new ArrayList();
                        hashSet = new HashSet(C4558a.this.f2048a.keySet());
                    } else {
                        hashSet = null;
                    }
                    synchronized (this) {
                        if (this.f2055k) {
                            C4558a.this.f2047a.clear();
                            this.f2055k = false;
                        }
                        for (Map.Entry<String, Object> entry : this.f2054b.entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            if (value == this) {
                                C4558a.this.f2047a.remove(key);
                            } else {
                                C4558a.this.f2047a.put(key, value);
                            }
                            if (z) {
                                arrayList.add(key);
                            }
                        }
                        this.f2054b.clear();
                    }
                    e = C4558a.this.m2238e();
                    if (e) {
                        C4558a.this.mo50712a(true);
                    }
                }
                if (z) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        String str = (String) arrayList.get(size);
                        for (AbstractC4553b.AbstractC4555b bVar : hashSet) {
                            if (bVar != null) {
                                bVar.mo50705a(C4558a.this, str);
                            }
                        }
                    }
                }
                return e;
            }
        }

        @Override // com.p100ta.utdid2.p103b.p104a.AbstractC4553b
        /* renamed from: a */
        public AbstractC4553b.AbstractC4554a mo50692a() {
            return new C4559a();
        }

        /* renamed from: a */
        private FileOutputStream m2234a(File file) {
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

        /* access modifiers changed from: private */
        /* access modifiers changed from: public */
        /* renamed from: e */
        private boolean m2238e() {
            if (this.f2049b.exists()) {
                if (this.f2051c.exists()) {
                    this.f2049b.delete();
                } else if (!this.f2049b.renameTo(this.f2051c)) {
                    return false;
                }
            }
            try {
                FileOutputStream a = m2234a(this.f2049b);
                if (a == null) {
                    return false;
                }
                C4560e.m2257a(this.f2047a, a);
                a.close();
                this.f2051c.delete();
                return true;
            } catch (Exception unused) {
                if (this.f2049b.exists()) {
                    this.f2049b.delete();
                }
                return false;
            }
        }
    }
}
