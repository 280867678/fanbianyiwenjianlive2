package p063c.p258p.p265b.p268b.p269a;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;
import p063c.p258p.p265b.p268b.p269a.AbstractC3247b;

/* renamed from: c.p.b.b.a.d */
/* loaded from: classes.dex */
public class C3251d {

    /* renamed from: a */
    private static final Object f13325a = new Object();

    /* renamed from: c */
    private File f13327c;

    /* renamed from: b */
    private final Object f13326b = new Object();

    /* renamed from: d */
    private HashMap<File, C3252a> f13328d = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.p.b.b.a.d$a */
    /* loaded from: classes.dex */
    public static final class C3252a implements AbstractC3247b {

        /* renamed from: a */
        private static final Object f13329a = new Object();

        /* renamed from: b */
        private final File f13330b;

        /* renamed from: c */
        private final File f13331c;

        /* renamed from: d */
        private final int f13332d;

        /* renamed from: e */
        private Map f13333e;

        /* renamed from: f */
        private boolean f13334f = false;

        /* renamed from: g */
        private WeakHashMap<AbstractC3247b.AbstractC3249b, Object> f13335g;

        /* renamed from: c.p.b.b.a.d$a$a */
        /* loaded from: classes.dex */
        public final class C3253a implements AbstractC3247b.AbstractC3248a {

            /* renamed from: a */
            private final Map<String, Object> f13336a = new HashMap();

            /* renamed from: b */
            private boolean f13337b = false;

            public C3253a() {
                C3252a.this = r1;
            }

            @Override // p063c.p258p.p265b.p268b.p269a.AbstractC3247b.AbstractC3248a
            /* renamed from: a */
            public AbstractC3247b.AbstractC3248a mo15743a(String str, long j) {
                synchronized (this) {
                    this.f13336a.put(str, Long.valueOf(j));
                }
                return this;
            }

            @Override // p063c.p258p.p265b.p268b.p269a.AbstractC3247b.AbstractC3248a
            /* renamed from: a */
            public AbstractC3247b.AbstractC3248a mo15742a(String str, String str2) {
                synchronized (this) {
                    this.f13336a.put(str, str2);
                }
                return this;
            }

            @Override // p063c.p258p.p265b.p268b.p269a.AbstractC3247b.AbstractC3248a
            /* renamed from: b */
            public AbstractC3247b.AbstractC3248a mo15741b() {
                synchronized (this) {
                    this.f13337b = true;
                }
                return this;
            }

            @Override // p063c.p258p.p265b.p268b.p269a.AbstractC3247b.AbstractC3248a
            public boolean commit() {
                boolean z;
                ArrayList arrayList;
                HashSet<AbstractC3247b.AbstractC3249b> hashSet;
                boolean m15744i;
                synchronized (C3251d.f13325a) {
                    z = C3252a.this.f13335g.size() > 0;
                    arrayList = null;
                    if (z) {
                        arrayList = new ArrayList();
                        hashSet = new HashSet(C3252a.this.f13335g.keySet());
                    } else {
                        hashSet = null;
                    }
                    synchronized (this) {
                        if (this.f13337b) {
                            C3252a.this.f13333e.clear();
                            this.f13337b = false;
                        }
                        for (Map.Entry<String, Object> entry : this.f13336a.entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            if (value == this) {
                                C3252a.this.f13333e.remove(key);
                            } else {
                                C3252a.this.f13333e.put(key, value);
                            }
                            if (z) {
                                arrayList.add(key);
                            }
                        }
                        this.f13336a.clear();
                    }
                    m15744i = C3252a.this.m15744i();
                    if (m15744i) {
                        C3252a.this.m15746g(true);
                    }
                }
                if (z) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        String str = (String) arrayList.get(size);
                        for (AbstractC3247b.AbstractC3249b abstractC3249b : hashSet) {
                            if (abstractC3249b != null) {
                                abstractC3249b.m15769a(C3252a.this, str);
                            }
                        }
                    }
                }
                return m15744i;
            }
        }

        C3252a(File file, int i, Map map) {
            this.f13330b = file;
            this.f13331c = C3251d.m15757c(file);
            this.f13332d = i;
            this.f13333e = map == null ? new HashMap() : map;
            this.f13335g = new WeakHashMap<>();
        }

        /* renamed from: b */
        private FileOutputStream m15751b(File file) {
            FileOutputStream fileOutputStream;
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (FileNotFoundException unused) {
                if (!file.getParentFile().mkdir()) {
                    return null;
                }
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (FileNotFoundException unused2) {
                    return null;
                }
            }
            return fileOutputStream;
        }

        /* renamed from: i */
        public boolean m15744i() {
            if (this.f13330b.exists()) {
                if (this.f13331c.exists()) {
                    this.f13330b.delete();
                } else if (!this.f13330b.renameTo(this.f13331c)) {
                    return false;
                }
            }
            try {
                FileOutputStream m15751b = m15751b(this.f13330b);
                if (m15751b == null) {
                    return false;
                }
                C3254e.m15734g(this.f13333e, m15751b);
                m15751b.close();
                this.f13331c.delete();
                return true;
            } catch (Exception unused) {
                if (this.f13330b.exists()) {
                    this.f13330b.delete();
                }
                return false;
            }
        }

        @Override // p063c.p258p.p265b.p268b.p269a.AbstractC3247b
        /* renamed from: a */
        public AbstractC3247b.AbstractC3248a mo15752a() {
            return new C3253a();
        }

        /* renamed from: e */
        public void m15748e(Map map) {
            if (map != null) {
                synchronized (this) {
                    this.f13333e = map;
                }
            }
        }

        /* renamed from: g */
        public void m15746g(boolean z) {
            synchronized (this) {
                this.f13334f = z;
            }
        }

        @Override // p063c.p258p.p265b.p268b.p269a.AbstractC3247b
        public long getLong(String str, long j) {
            synchronized (this) {
                Long l = (Long) this.f13333e.get(str);
                if (l != null) {
                    j = l.longValue();
                }
            }
            return j;
        }

        @Override // p063c.p258p.p265b.p268b.p269a.AbstractC3247b
        public String getString(String str, String str2) {
            synchronized (this) {
                String str3 = (String) this.f13333e.get(str);
                if (str3 != null) {
                    str2 = str3;
                }
            }
            return str2;
        }

        /* renamed from: h */
        public boolean m15745h() {
            boolean z;
            synchronized (this) {
                z = this.f13334f;
            }
            return z;
        }
    }

    public C3251d(String str) {
        if (str == null || str.length() <= 0) {
            throw new RuntimeException("Directory can not be empty");
        }
        this.f13327c = new File(str);
    }

    /* renamed from: b */
    private File m15758b() {
        File file;
        synchronized (this.f13326b) {
            file = this.f13327c;
        }
        return file;
    }

    /* renamed from: c */
    public static File m15757c(File file) {
        return new File(file.getPath() + ".bak");
    }

    /* renamed from: d */
    private File m15756d(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        throw new IllegalArgumentException("File " + str + " contains a path separator");
    }

    /* renamed from: g */
    private File m15753g(String str) {
        File m15758b = m15758b();
        return m15756d(m15758b, str + ".xml");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008c A[Catch: all -> 0x005a, TRY_ENTER, TRY_LEAVE, TryCatch #15 {all -> 0x005a, blocks: (B:64:0x0057, B:37:0x008c), top: B:18:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC3247b m15759a(String str, int i) {
        FileInputStream fileInputStream;
        File m15753g = m15753g(str);
        synchronized (f13325a) {
            C3252a c3252a = this.f13328d.get(m15753g);
            if (c3252a == null || c3252a.m15745h()) {
                File m15757c = m15757c(m15753g);
                if (m15757c.exists()) {
                    m15753g.delete();
                    m15757c.renameTo(m15753g);
                }
                HashMap hashMap = null;
                hashMap = null;
                hashMap = null;
                FileInputStream fileInputStream2 = null;
                FileInputStream fileInputStream3 = null;
                hashMap = null;
                FileInputStream fileInputStream4 = null;
                if (m15753g.exists()) {
                    HashMap canRead = m15753g.canRead();
                    try {
                        try {
                            if (canRead != 0) {
                                try {
                                    FileInputStream fileInputStream5 = new FileInputStream(m15753g);
                                    try {
                                        hashMap = C3254e.m15738c(fileInputStream5);
                                        fileInputStream5.close();
                                        try {
                                            fileInputStream5.close();
                                        } catch (Throwable unused) {
                                        }
                                    } catch (XmlPullParserException unused2) {
                                        HashMap hashMap2 = hashMap;
                                        fileInputStream2 = fileInputStream5;
                                        canRead = hashMap2;
                                        try {
                                            fileInputStream = new FileInputStream(m15753g);
                                            try {
                                                fileInputStream.read(new byte[fileInputStream.available()]);
                                                try {
                                                    fileInputStream.close();
                                                } catch (Throwable unused3) {
                                                }
                                            } catch (Exception unused4) {
                                                fileInputStream2 = fileInputStream;
                                                if (fileInputStream2 != null) {
                                                    try {
                                                        fileInputStream2.close();
                                                    } catch (Throwable unused5) {
                                                    }
                                                }
                                                fileInputStream = fileInputStream2;
                                                if (fileInputStream != null) {
                                                }
                                                hashMap = canRead;
                                                synchronized (f13325a) {
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                fileInputStream2 = fileInputStream;
                                                if (fileInputStream2 != null) {
                                                    try {
                                                        fileInputStream2.close();
                                                    } catch (Throwable unused6) {
                                                    }
                                                }
                                                throw th;
                                            }
                                        } catch (Exception unused7) {
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (fileInputStream != null) {
                                            fileInputStream.close();
                                            canRead = canRead;
                                        }
                                        hashMap = canRead;
                                        synchronized (f13325a) {
                                        }
                                    } catch (Exception unused8) {
                                        HashMap hashMap3 = hashMap;
                                        fileInputStream3 = fileInputStream5;
                                        canRead = hashMap3;
                                        if (fileInputStream3 != null) {
                                            fileInputStream3.close();
                                            canRead = canRead;
                                        }
                                        hashMap = canRead;
                                        synchronized (f13325a) {
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        fileInputStream4 = fileInputStream5;
                                        if (fileInputStream4 != null) {
                                            try {
                                                fileInputStream4.close();
                                            } catch (Throwable unused9) {
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (XmlPullParserException unused10) {
                                    canRead = 0;
                                } catch (Exception unused11) {
                                    canRead = null;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Throwable unused12) {
                    }
                }
                synchronized (f13325a) {
                    if (c3252a != null) {
                        c3252a.m15748e(hashMap);
                    } else {
                        c3252a = this.f13328d.get(m15753g);
                        if (c3252a == null) {
                            c3252a = new C3252a(m15753g, i, hashMap);
                            this.f13328d.put(m15753g, c3252a);
                        }
                    }
                }
                return c3252a;
            }
            return c3252a;
        }
    }
}
