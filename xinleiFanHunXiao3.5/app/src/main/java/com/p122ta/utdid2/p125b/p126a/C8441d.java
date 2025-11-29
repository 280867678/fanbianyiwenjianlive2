package com.p122ta.utdid2.p125b.p126a;

import com.p122ta.utdid2.p125b.p126a.AbstractC8437b;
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

/* renamed from: com.ta.utdid2.b.a.d */
/* loaded from: classes9.dex */
public class C8441d {

    /* renamed from: b */
    private static final Object f3291b = new Object();

    /* renamed from: a */
    private File f3292a;

    /* renamed from: a */
    private final Object f3293a = new Object();

    /* renamed from: a */
    private HashMap<File, C8442a> f3294a = new HashMap<>();

    public C8441d(String str) {
        if (str == null || str.length() <= 0) {
            throw new RuntimeException("Directory can not be empty");
        }
        this.f3292a = new File(str);
    }

    /* renamed from: a */
    private File m1140a(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        throw new IllegalArgumentException("File " + str + " contains a path separator");
    }

    /* renamed from: a */
    private File m1143a() {
        File file;
        synchronized (this.f3293a) {
            file = this.f3292a;
        }
        return file;
    }

    /* renamed from: b */
    private File m1137b(String str) {
        File a = m1143a();
        return m1140a(a, str + ".xml");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
        if (r0 == null) goto L_0x0083;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007b, code lost:
        if (r3 == null) goto L_0x007e;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0086 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC8437b m1139a(String str, int i) {
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        Throwable th2;
        FileInputStream fileInputStream3;
        File b = m1137b(str);
        synchronized (f3291b) {
            C8442a aVar = this.f3294a.get(b);
            if (aVar != null && !aVar.m1128d()) {
                return aVar;
            }
            File a = m1141a(b);
            if (a.exists()) {
                b.delete();
                a.renameTo(b);
            }
            HashMap hashMap = null;
            hashMap = null;
            hashMap = null;
            hashMap = null;
            hashMap = null;
            hashMap = null;
            FileInputStream fileInputStream4 = null;
            hashMap = null;
            if (b.exists()) {
                try {
                    try {
                        if (b.canRead()) {
                            try {
                                fileInputStream = new FileInputStream(b);
                            } catch (XmlPullParserException unused) {
                                fileInputStream = null;
                            } catch (Exception unused2) {
                                fileInputStream = null;
                            }
                            try {
                                hashMap = C8444e.m1119a(fileInputStream);
                                fileInputStream.close();
                            } catch (XmlPullParserException unused3) {
                                try {
                                    fileInputStream2 = new FileInputStream(b);
                                    try {
                                        fileInputStream2.read(new byte[fileInputStream2.available()]);
                                    } catch (Exception unused4) {
                                    } catch (Throwable th3) {
                                        th2 = th3;
                                        fileInputStream3 = fileInputStream2;
                                        if (fileInputStream3 != null) {
                                            try {
                                                fileInputStream3.close();
                                            } catch (Throwable unused5) {
                                            }
                                        }
                                        throw th2;
                                    }
                                } catch (Exception unused6) {
                                    fileInputStream2 = fileInputStream;
                                } catch (Throwable th4) {
                                    th2 = th4;
                                    fileInputStream3 = fileInputStream;
                                }
                                try {
                                    fileInputStream2.close();
                                } catch (Throwable unused7) {
                                }
                                if (fileInputStream2 != null) {
                                    fileInputStream2.close();
                                }
                                synchronized (f3291b) {
                                }
                            } catch (Exception unused8) {
                            } catch (Throwable th5) {
                                th = th5;
                                fileInputStream4 = fileInputStream;
                                if (fileInputStream4 != null) {
                                    try {
                                        fileInputStream4.close();
                                    } catch (Throwable unused9) {
                                    }
                                }
                                throw th;
                            }
                            fileInputStream.close();
                        }
                    } catch (Throwable unused10) {
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            }
            synchronized (f3291b) {
                if (aVar != null) {
                    aVar.m1131a(hashMap);
                } else {
                    aVar = this.f3294a.get(b);
                    if (aVar == null) {
                        aVar = new C8442a(b, i, hashMap);
                        this.f3294a.put(b, aVar);
                    }
                }
            }
            return aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static File m1141a(File file) {
        return new File(file.getPath() + ".bak");
    }

    /* renamed from: com.ta.utdid2.b.a.d$a */
    /* loaded from: classes9.dex */
    private static final class C8442a implements AbstractC8437b {

        /* renamed from: c */
        private static final Object f3295c = new Object();

        /* renamed from: a */
        private Map f3296a;

        /* renamed from: a */
        private WeakHashMap<AbstractC8437b.AbstractC8439b, Object> f3297a;

        /* renamed from: b */
        private final File f3298b;

        /* renamed from: c */
        private final int f3299c;

        /* renamed from: c */
        private final File f3300c;

        /* renamed from: j */
        private boolean f3301j = false;

        C8442a(File file, int i, Map map) {
            this.f3298b = file;
            this.f3300c = C8441d.m1141a(file);
            this.f3299c = i;
            this.f3296a = map == null ? new HashMap() : map;
            this.f3297a = new WeakHashMap<>();
        }

        @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8437b
        /* renamed from: b */
        public boolean mo1129b() {
            File file = this.f3298b;
            return file != null && new File(file.getAbsolutePath()).exists();
        }

        /* renamed from: a */
        public void m1130a(boolean z) {
            synchronized (this) {
                this.f3301j = z;
            }
        }

        /* renamed from: d */
        public boolean m1128d() {
            boolean z;
            synchronized (this) {
                z = this.f3301j;
            }
            return z;
        }

        /* renamed from: a */
        public void m1131a(Map map) {
            if (map != null) {
                synchronized (this) {
                    this.f3296a = map;
                }
            }
        }

        @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8437b
        public Map<String, ?> getAll() {
            HashMap hashMap;
            synchronized (this) {
                hashMap = new HashMap(this.f3296a);
            }
            return hashMap;
        }

        @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8437b
        public String getString(String str, String str2) {
            String str3;
            synchronized (this) {
                str3 = (String) this.f3296a.get(str);
                if (str3 == null) {
                    str3 = str2;
                }
            }
            return str3;
        }

        @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8437b
        public long getLong(String str, long j) {
            synchronized (this) {
                Long l = (Long) this.f3296a.get(str);
                if (l != null) {
                    j = l.longValue();
                }
            }
            return j;
        }

        /* renamed from: com.ta.utdid2.b.a.d$a$a */
        /* loaded from: classes9.dex */
        public final class C8443a implements AbstractC8437b.AbstractC8438a {

            /* renamed from: b */
            private final Map<String, Object> f3303b = new HashMap();

            /* renamed from: k */
            private boolean f3304k = false;

            public C8443a() {
            }

            @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8437b.AbstractC8438a
            /* renamed from: a */
            public AbstractC8437b.AbstractC8438a mo1122a(String str, String str2) {
                synchronized (this) {
                    this.f3303b.put(str, str2);
                }
                return this;
            }

            @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8437b.AbstractC8438a
            /* renamed from: a */
            public AbstractC8437b.AbstractC8438a mo1124a(String str, int i) {
                synchronized (this) {
                    this.f3303b.put(str, Integer.valueOf(i));
                }
                return this;
            }

            @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8437b.AbstractC8438a
            /* renamed from: a */
            public AbstractC8437b.AbstractC8438a mo1123a(String str, long j) {
                synchronized (this) {
                    this.f3303b.put(str, Long.valueOf(j));
                }
                return this;
            }

            @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8437b.AbstractC8438a
            /* renamed from: a */
            public AbstractC8437b.AbstractC8438a mo1125a(String str, float f) {
                synchronized (this) {
                    this.f3303b.put(str, Float.valueOf(f));
                }
                return this;
            }

            @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8437b.AbstractC8438a
            /* renamed from: a */
            public AbstractC8437b.AbstractC8438a mo1121a(String str, boolean z) {
                synchronized (this) {
                    this.f3303b.put(str, Boolean.valueOf(z));
                }
                return this;
            }

            @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8437b.AbstractC8438a
            /* renamed from: a */
            public AbstractC8437b.AbstractC8438a mo1126a(String str) {
                synchronized (this) {
                    this.f3303b.put(str, this);
                }
                return this;
            }

            @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8437b.AbstractC8438a
            /* renamed from: b */
            public AbstractC8437b.AbstractC8438a mo1120b() {
                synchronized (this) {
                    this.f3304k = true;
                }
                return this;
            }

            @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8437b.AbstractC8438a
            public boolean commit() {
                boolean z;
                ArrayList arrayList;
                HashSet<AbstractC8437b.AbstractC8439b> hashSet;
                boolean e;
                synchronized (C8441d.f3291b) {
                    z = C8442a.this.f3297a.size() > 0;
                    arrayList = null;
                    if (z) {
                        arrayList = new ArrayList();
                        hashSet = new HashSet(C8442a.this.f3297a.keySet());
                    } else {
                        hashSet = null;
                    }
                    synchronized (this) {
                        if (this.f3304k) {
                            C8442a.this.f3296a.clear();
                            this.f3304k = false;
                        }
                        for (Map.Entry<String, Object> entry : this.f3303b.entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            if (value == this) {
                                C8442a.this.f3296a.remove(key);
                            } else {
                                C8442a.this.f3296a.put(key, value);
                            }
                            if (z) {
                                arrayList.add(key);
                            }
                        }
                        this.f3303b.clear();
                    }
                    e = C8442a.this.m1127e();
                    if (e) {
                        C8442a.this.m1130a(true);
                    }
                }
                if (z) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        String str = (String) arrayList.get(size);
                        for (AbstractC8437b.AbstractC8439b bVar : hashSet) {
                            if (bVar != null) {
                                bVar.m1150a(C8442a.this, str);
                            }
                        }
                    }
                }
                return e;
            }
        }

        @Override // com.p122ta.utdid2.p125b.p126a.AbstractC8437b
        /* renamed from: a */
        public AbstractC8437b.AbstractC8438a mo1136a() {
            return new C8443a();
        }

        /* renamed from: a */
        private FileOutputStream m1132a(File file) {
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
        public boolean m1127e() {
            if (this.f3298b.exists()) {
                if (this.f3300c.exists()) {
                    this.f3298b.delete();
                } else if (!this.f3298b.renameTo(this.f3300c)) {
                    return false;
                }
            }
            try {
                FileOutputStream a = m1132a(this.f3298b);
                if (a == null) {
                    return false;
                }
                C8444e.m1116a(this.f3296a, a);
                a.close();
                this.f3300c.delete();
                return true;
            } catch (Exception unused) {
                if (this.f3298b.exists()) {
                    this.f3298b.delete();
                }
                return false;
            }
        }
    }
}
