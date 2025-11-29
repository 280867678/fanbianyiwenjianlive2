package p063c.p254o.p261b.p264b.p265a;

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
import p063c.p254o.p261b.p264b.p265a.AbstractC3200b;

/* renamed from: c.o.b.b.a.d */
/* loaded from: classes.dex */
public class C3204d {

    /* renamed from: a */
    private static final Object f13264a = new Object();

    /* renamed from: c */
    private File f13266c;

    /* renamed from: b */
    private final Object f13265b = new Object();

    /* renamed from: d */
    private HashMap<File, C3205a> f13267d = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.o.b.b.a.d$a */
    /* loaded from: classes.dex */
    public static final class C3205a implements AbstractC3200b {

        /* renamed from: a */
        private static final Object f13268a = new Object();

        /* renamed from: b */
        private final File f13269b;

        /* renamed from: c */
        private final File f13270c;

        /* renamed from: d */
        private final int f13271d;

        /* renamed from: e */
        private Map f13272e;

        /* renamed from: f */
        private boolean f13273f = false;

        /* renamed from: g */
        private WeakHashMap<AbstractC3200b.AbstractC3202b, Object> f13274g;

        /* renamed from: c.o.b.b.a.d$a$a */
        /* loaded from: classes.dex */
        public final class C3206a implements AbstractC3200b.AbstractC3201a {

            /* renamed from: a */
            private final Map<String, Object> f13275a = new HashMap();

            /* renamed from: b */
            private boolean f13276b = false;

            public C3206a() {
                C3205a.this = r1;
            }

            @Override // p063c.p254o.p261b.p264b.p265a.AbstractC3200b.AbstractC3201a
            /* renamed from: a */
            public AbstractC3200b.AbstractC3201a mo10701a(String str, long j) {
                synchronized (this) {
                    this.f13275a.put(str, Long.valueOf(j));
                }
                return this;
            }

            @Override // p063c.p254o.p261b.p264b.p265a.AbstractC3200b.AbstractC3201a
            /* renamed from: a */
            public AbstractC3200b.AbstractC3201a mo10702a(String str, String str2) {
                synchronized (this) {
                    this.f13275a.put(str, str2);
                }
                return this;
            }

            @Override // p063c.p254o.p261b.p264b.p265a.AbstractC3200b.AbstractC3201a
            /* renamed from: b */
            public AbstractC3200b.AbstractC3201a mo10703b() {
                synchronized (this) {
                    this.f13276b = true;
                }
                return this;
            }

            @Override // p063c.p254o.p261b.p264b.p265a.AbstractC3200b.AbstractC3201a
            public boolean commit() {
                boolean z;
                ArrayList arrayList;
                HashSet<AbstractC3200b.AbstractC3202b> hashSet;
                boolean m15023i;
                synchronized (C3204d.f13264a) {
                    z = C3205a.this.f13274g.size() > 0;
                    arrayList = null;
                    if (z) {
                        arrayList = new ArrayList();
                        hashSet = new HashSet(C3205a.this.f13274g.keySet());
                    } else {
                        hashSet = null;
                    }
                    synchronized (this) {
                        if (this.f13276b) {
                            C3205a.this.f13272e.clear();
                            this.f13276b = false;
                        }
                        for (Map.Entry<String, Object> entry : this.f13275a.entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            if (value == this) {
                                C3205a.this.f13272e.remove(key);
                            } else {
                                C3205a.this.f13272e.put(key, value);
                            }
                            if (z) {
                                arrayList.add(key);
                            }
                        }
                        this.f13275a.clear();
                    }
                    m15023i = C3205a.this.m15023i();
                    if (m15023i) {
                        C3205a.this.mo10715g(true);
                    }
                }
                if (z) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        String str = (String) arrayList.get(size);
                        for (AbstractC3200b.AbstractC3202b abstractC3202b : hashSet) {
                            if (abstractC3202b != null) {
                                abstractC3202b.mo10705a(C3205a.this, str);
                            }
                        }
                    }
                }
                return m15023i;
            }
        }

        C3205a(File file, int i, Map map) {
            this.f13269b = file;
            this.f13270c = C3204d.m15013c(file);
            this.f13271d = i;
            this.f13272e = map == null ? new HashMap() : map;
            this.f13274g = new WeakHashMap<>();
        }

        /* renamed from: b */
        private FileOutputStream m15019b(File file) {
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
        public boolean m15023i() {
            if (this.f13269b.exists()) {
                if (this.f13270c.exists()) {
                    this.f13269b.delete();
                } else if (!this.f13269b.renameTo(this.f13270c)) {
                    return false;
                }
            }
            try {
                FileOutputStream m15019b = m15019b(this.f13269b);
                if (m15019b == null) {
                    return false;
                }
                C3207e.m15037g(this.f13272e, m15019b);
                m15019b.close();
                this.f13270c.delete();
                return true;
            } catch (Exception unused) {
                if (this.f13269b.exists()) {
                    this.f13269b.delete();
                }
                return false;
            }
        }

        @Override // p063c.p254o.p261b.p264b.p265a.AbstractC3200b
        /* renamed from: a */
        public AbstractC3200b.AbstractC3201a mo10698a() {
            return new C3206a();
        }

        /* renamed from: e */
        public void mo10714e(Map map) {
            if (map != null) {
                synchronized (this) {
                    this.f13272e = map;
                }
            }
        }

        /* renamed from: g */
        public void mo10715g(boolean z) {
            synchronized (this) {
                this.f13273f = z;
            }
        }

        @Override // p063c.p254o.p261b.p264b.p265a.AbstractC3200b
        public long getLong(String str, long j) {
            synchronized (this) {
                Long l = (Long) this.f13272e.get(str);
                if (l != null) {
                    j = l.longValue();
                }
            }
            return j;
        }

        @Override // p063c.p254o.p261b.p264b.p265a.AbstractC3200b
        public String getString(String str, String str2) {
            synchronized (this) {
                String str3 = (String) this.f13272e.get(str);
                if (str3 != null) {
                    str2 = str3;
                }
            }
            return str2;
        }

        /* renamed from: h */
        public boolean mo10716h() {
            boolean z;
            synchronized (this) {
                z = this.f13273f;
            }
            return z;
        }
    }

    public C3204d(String str) {
        if (str == null || str.length() <= 0) {
            throw new RuntimeException("Directory can not be empty");
        }
        this.f13266c = new File(str);
    }

    /* renamed from: b */
    private File m15012b() {
        File file;
        synchronized (this.f13265b) {
            file = this.f13266c;
        }
        return file;
    }

    /* renamed from: c */
    public static File m15013c(File file) {
        return new File(file.getPath() + ".bak");
    }

    /* renamed from: d */
    private File m15014d(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        throw new IllegalArgumentException("File " + str + " contains a path separator");
    }

    /* renamed from: g */
    private File m15017g(String str) {
        File m15012b = m15012b();
        return m15014d(m15012b, str + ".xml");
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
    public AbstractC3200b mo10713a(String str, int i) {
        FileInputStream fileInputStream;
        File m15017g = m15017g(str);
        synchronized (f13264a) {
            C3205a c3205a = this.f13267d.get(m15017g);
            if (c3205a == null || c3205a.mo10716h()) {
                File m15013c = m15013c(m15017g);
                if (m15013c.exists()) {
                    m15017g.delete();
                    m15013c.renameTo(m15017g);
                }
                HashMap hashMap = null;
                hashMap = null;
                hashMap = null;
                FileInputStream fileInputStream2 = null;
                FileInputStream fileInputStream3 = null;
                hashMap = null;
                FileInputStream fileInputStream4 = null;
                if (m15017g.exists()) {
                    HashMap canRead = m15017g.canRead();
                    try {
                        try {
                            if (canRead != 0) {
                                try {
                                    FileInputStream fileInputStream5 = new FileInputStream(m15017g);
                                    try {
                                        hashMap = C3207e.m15033c(fileInputStream5);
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
                                            fileInputStream = new FileInputStream(m15017g);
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
                                                synchronized (f13264a) {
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
                                        synchronized (f13264a) {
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
                                        synchronized (f13264a) {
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
                synchronized (f13264a) {
                    if (c3205a != null) {
                        c3205a.mo10714e(hashMap);
                    } else {
                        c3205a = this.f13267d.get(m15017g);
                        if (c3205a == null) {
                            c3205a = new C3205a(m15017g, i, hashMap);
                            this.f13267d.put(m15017g, c3205a);
                        }
                    }
                }
                return c3205a;
            }
            return c3205a;
        }
    }
}
