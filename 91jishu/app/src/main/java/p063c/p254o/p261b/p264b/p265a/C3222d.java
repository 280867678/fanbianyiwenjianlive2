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
import p063c.p254o.p261b.p264b.p265a.AbstractC3218b;

/* renamed from: c.o.b.b.a.d */
/* loaded from: classes.dex */
public class C3222d {

    /* renamed from: a */
    private static final Object f13270a = new Object();

    /* renamed from: c */
    private File f13272c;

    /* renamed from: b */
    private final Object f13271b = new Object();

    /* renamed from: d */
    private HashMap<File, C3223a> f13273d = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.o.b.b.a.d$a */
    /* loaded from: classes.dex */
    public static final class C3223a implements AbstractC3218b {

        /* renamed from: a */
        private static final Object f13274a = new Object();

        /* renamed from: b */
        private final File f13275b;

        /* renamed from: c */
        private final File f13276c;

        /* renamed from: d */
        private final int f13277d;

        /* renamed from: e */
        private Map f13278e;

        /* renamed from: f */
        private boolean f13279f = false;

        /* renamed from: g */
        private WeakHashMap<AbstractC3218b.AbstractC3220b, Object> f13280g;

        /* renamed from: c.o.b.b.a.d$a$a */
        /* loaded from: classes.dex */
        public final class C3224a implements AbstractC3218b.AbstractC3219a {

            /* renamed from: a */
            private final Map<String, Object> f13281a = new HashMap();

            /* renamed from: b */
            private boolean f13282b = false;

            public C3224a() {
                C3223a.this = r1;
            }

            @Override // p063c.p254o.p261b.p264b.p265a.AbstractC3218b.AbstractC3219a
            /* renamed from: a */
            public AbstractC3218b.AbstractC3219a mo14756a(String str, long j) {
                synchronized (this) {
                    this.f13281a.put(str, Long.valueOf(j));
                }
                return this;
            }

            @Override // p063c.p254o.p261b.p264b.p265a.AbstractC3218b.AbstractC3219a
            /* renamed from: a */
            public AbstractC3218b.AbstractC3219a mo14755a(String str, String str2) {
                synchronized (this) {
                    this.f13281a.put(str, str2);
                }
                return this;
            }

            @Override // p063c.p254o.p261b.p264b.p265a.AbstractC3218b.AbstractC3219a
            /* renamed from: b */
            public AbstractC3218b.AbstractC3219a mo14754b() {
                synchronized (this) {
                    this.f13282b = true;
                }
                return this;
            }

            @Override // p063c.p254o.p261b.p264b.p265a.AbstractC3218b.AbstractC3219a
            public boolean commit() {
                boolean z;
                ArrayList arrayList;
                HashSet<AbstractC3218b.AbstractC3220b> hashSet;
                boolean m14757i;
                synchronized (C3222d.f13270a) {
                    z = C3223a.this.f13280g.size() > 0;
                    arrayList = null;
                    if (z) {
                        arrayList = new ArrayList();
                        hashSet = new HashSet(C3223a.this.f13280g.keySet());
                    } else {
                        hashSet = null;
                    }
                    synchronized (this) {
                        if (this.f13282b) {
                            C3223a.this.f13278e.clear();
                            this.f13282b = false;
                        }
                        for (Map.Entry<String, Object> entry : this.f13281a.entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            if (value == this) {
                                C3223a.this.f13278e.remove(key);
                            } else {
                                C3223a.this.f13278e.put(key, value);
                            }
                            if (z) {
                                arrayList.add(key);
                            }
                        }
                        this.f13281a.clear();
                    }
                    m14757i = C3223a.this.m14757i();
                    if (m14757i) {
                        C3223a.this.m14759g(true);
                    }
                }
                if (z) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        String str = (String) arrayList.get(size);
                        for (AbstractC3218b.AbstractC3220b abstractC3220b : hashSet) {
                            if (abstractC3220b != null) {
                                abstractC3220b.m14782a(C3223a.this, str);
                            }
                        }
                    }
                }
                return m14757i;
            }
        }

        C3223a(File file, int i, Map map) {
            this.f13275b = file;
            this.f13276c = C3222d.m14770c(file);
            this.f13277d = i;
            this.f13278e = map == null ? new HashMap() : map;
            this.f13280g = new WeakHashMap<>();
        }

        /* renamed from: b */
        private FileOutputStream m14764b(File file) {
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
        public boolean m14757i() {
            if (this.f13275b.exists()) {
                if (this.f13276c.exists()) {
                    this.f13275b.delete();
                } else if (!this.f13275b.renameTo(this.f13276c)) {
                    return false;
                }
            }
            try {
                FileOutputStream m14764b = m14764b(this.f13275b);
                if (m14764b == null) {
                    return false;
                }
                C3225e.m14747g(this.f13278e, m14764b);
                m14764b.close();
                this.f13276c.delete();
                return true;
            } catch (Exception unused) {
                if (this.f13275b.exists()) {
                    this.f13275b.delete();
                }
                return false;
            }
        }

        @Override // p063c.p254o.p261b.p264b.p265a.AbstractC3218b
        /* renamed from: a */
        public AbstractC3218b.AbstractC3219a mo14765a() {
            return new C3224a();
        }

        /* renamed from: e */
        public void m14761e(Map map) {
            if (map != null) {
                synchronized (this) {
                    this.f13278e = map;
                }
            }
        }

        /* renamed from: g */
        public void m14759g(boolean z) {
            synchronized (this) {
                this.f13279f = z;
            }
        }

        @Override // p063c.p254o.p261b.p264b.p265a.AbstractC3218b
        public long getLong(String str, long j) {
            synchronized (this) {
                Long l = (Long) this.f13278e.get(str);
                if (l != null) {
                    j = l.longValue();
                }
            }
            return j;
        }

        @Override // p063c.p254o.p261b.p264b.p265a.AbstractC3218b
        public String getString(String str, String str2) {
            synchronized (this) {
                String str3 = (String) this.f13278e.get(str);
                if (str3 != null) {
                    str2 = str3;
                }
            }
            return str2;
        }

        /* renamed from: h */
        public boolean m14758h() {
            boolean z;
            synchronized (this) {
                z = this.f13279f;
            }
            return z;
        }
    }

    public C3222d(String str) {
        if (str == null || str.length() <= 0) {
            throw new RuntimeException("Directory can not be empty");
        }
        this.f13272c = new File(str);
    }

    /* renamed from: b */
    private File m14771b() {
        File file;
        synchronized (this.f13271b) {
            file = this.f13272c;
        }
        return file;
    }

    /* renamed from: c */
    public static File m14770c(File file) {
        return new File(file.getPath() + ".bak");
    }

    /* renamed from: d */
    private File m14769d(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        throw new IllegalArgumentException("File " + str + " contains a path separator");
    }

    /* renamed from: g */
    private File m14766g(String str) {
        File m14771b = m14771b();
        return m14769d(m14771b, str + ".xml");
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
    public AbstractC3218b m14772a(String str, int i) {
        FileInputStream fileInputStream;
        File m14766g = m14766g(str);
        synchronized (f13270a) {
            C3223a c3223a = this.f13273d.get(m14766g);
            if (c3223a == null || c3223a.m14758h()) {
                File m14770c = m14770c(m14766g);
                if (m14770c.exists()) {
                    m14766g.delete();
                    m14770c.renameTo(m14766g);
                }
                HashMap hashMap = null;
                hashMap = null;
                hashMap = null;
                FileInputStream fileInputStream2 = null;
                FileInputStream fileInputStream3 = null;
                hashMap = null;
                FileInputStream fileInputStream4 = null;
                if (m14766g.exists()) {
                    HashMap canRead = m14766g.canRead();
                    try {
                        try {
                            if (canRead != 0) {
                                try {
                                    FileInputStream fileInputStream5 = new FileInputStream(m14766g);
                                    try {
                                        hashMap = C3225e.m14751c(fileInputStream5);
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
                                            fileInputStream = new FileInputStream(m14766g);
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
                                                synchronized (f13270a) {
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
                                        synchronized (f13270a) {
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
                                        synchronized (f13270a) {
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
                synchronized (f13270a) {
                    if (c3223a != null) {
                        c3223a.m14761e(hashMap);
                    } else {
                        c3223a = this.f13273d.get(m14766g);
                        if (c3223a == null) {
                            c3223a = new C3223a(m14766g, i, hashMap);
                            this.f13273d.put(m14766g, c3223a);
                        }
                    }
                }
                return c3223a;
            }
            return c3223a;
        }
    }
}
