package com.ta.utdid2.b.a;

import com.ta.utdid2.b.a.b;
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

/* loaded from: classes12.dex */
public class d {
    private static final Object b = new Object();
    private File a;

    /* renamed from: a  reason: collision with other field name */
    private final Object f15a = new Object();

    /* renamed from: a  reason: collision with other field name */
    private HashMap<File, a> f16a = new HashMap<>();

    public d(String str) {
        if (str == null || str.length() <= 0) {
            throw new RuntimeException("Directory can not be empty");
        }
        this.a = new File(str);
    }

    private File a(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        throw new IllegalArgumentException("File " + str + " contains a path separator");
    }

    private File a() {
        File file;
        synchronized (this.f15a) {
            file = this.a;
        }
        return file;
    }

    private File b(String str) {
        File a2 = a();
        return a(a2, str + ".xml");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
        if (r0 == null) goto L_0x0083;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007b, code lost:
        if (r3 == null) goto L_0x007e;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0086 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b a(String str, int i) {
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        Throwable th2;
        FileInputStream fileInputStream3;
        File b2 = b(str);
        synchronized (b) {
            a aVar = this.f16a.get(b2);
            if (aVar != null && !aVar.d()) {
                return aVar;
            }
            File a2 = a(b2);
            if (a2.exists()) {
                b2.delete();
                a2.renameTo(b2);
            }
            HashMap hashMap = null;
            hashMap = null;
            hashMap = null;
            hashMap = null;
            hashMap = null;
            hashMap = null;
            FileInputStream fileInputStream4 = null;
            hashMap = null;
            if (b2.exists()) {
                try {
                    try {
                        if (b2.canRead()) {
                            try {
                                fileInputStream = new FileInputStream(b2);
                            } catch (XmlPullParserException unused) {
                                fileInputStream = null;
                            } catch (Exception unused2) {
                                fileInputStream = null;
                            }
                            try {
                                hashMap = e.a(fileInputStream);
                                fileInputStream.close();
                            } catch (XmlPullParserException unused3) {
                                try {
                                    fileInputStream2 = new FileInputStream(b2);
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
                                synchronized (b) {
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
            synchronized (b) {
                if (aVar != null) {
                    aVar.a(hashMap);
                } else {
                    aVar = this.f16a.get(b2);
                    if (aVar == null) {
                        aVar = new a(b2, i, hashMap);
                        this.f16a.put(b2, aVar);
                    }
                }
            }
            return aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static File a(File file) {
        return new File(file.getPath() + ".bak");
    }

    /* loaded from: classes12.dex */
    private static final class a implements b {
        private static final Object c = new Object();
        private Map a;

        /* renamed from: a  reason: collision with other field name */
        private WeakHashMap<b.AbstractC0124b, Object> f17a;
        private final File b;

        /* renamed from: c  reason: collision with other field name */
        private final int f18c;

        /* renamed from: c  reason: collision with other field name */
        private final File f19c;
        private boolean j = false;

        a(File file, int i, Map map) {
            this.b = file;
            this.f19c = d.a(file);
            this.f18c = i;
            this.a = map == null ? new HashMap() : map;
            this.f17a = new WeakHashMap<>();
        }

        @Override // com.ta.utdid2.b.a.b
        public boolean b() {
            File file = this.b;
            return file != null && new File(file.getAbsolutePath()).exists();
        }

        public void a(boolean z) {
            synchronized (this) {
                this.j = z;
            }
        }

        public boolean d() {
            boolean z;
            synchronized (this) {
                z = this.j;
            }
            return z;
        }

        public void a(Map map) {
            if (map != null) {
                synchronized (this) {
                    this.a = map;
                }
            }
        }

        @Override // com.ta.utdid2.b.a.b
        public Map<String, ?> getAll() {
            HashMap hashMap;
            synchronized (this) {
                hashMap = new HashMap(this.a);
            }
            return hashMap;
        }

        @Override // com.ta.utdid2.b.a.b
        public String getString(String str, String str2) {
            String str3;
            synchronized (this) {
                str3 = (String) this.a.get(str);
                if (str3 == null) {
                    str3 = str2;
                }
            }
            return str3;
        }

        @Override // com.ta.utdid2.b.a.b
        public long getLong(String str, long j) {
            synchronized (this) {
                Long l = (Long) this.a.get(str);
                if (l != null) {
                    j = l.longValue();
                }
            }
            return j;
        }

        /* renamed from: com.ta.utdid2.b.a.d$a$a  reason: collision with other inner class name */
        /* loaded from: classes12.dex */
        public final class C0125a implements b.a {
            private final Map<String, Object> b = new HashMap();
            private boolean k = false;

            public C0125a() {
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a a(String str, String str2) {
                synchronized (this) {
                    this.b.put(str, str2);
                }
                return this;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a a(String str, int i) {
                synchronized (this) {
                    this.b.put(str, Integer.valueOf(i));
                }
                return this;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a a(String str, long j) {
                synchronized (this) {
                    this.b.put(str, Long.valueOf(j));
                }
                return this;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a a(String str, float f) {
                synchronized (this) {
                    this.b.put(str, Float.valueOf(f));
                }
                return this;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a a(String str, boolean z) {
                synchronized (this) {
                    this.b.put(str, Boolean.valueOf(z));
                }
                return this;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a a(String str) {
                synchronized (this) {
                    this.b.put(str, this);
                }
                return this;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a b() {
                synchronized (this) {
                    this.k = true;
                }
                return this;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public boolean commit() {
                boolean z;
                ArrayList arrayList;
                HashSet<b.AbstractC0124b> hashSet;
                boolean e;
                synchronized (d.b) {
                    z = a.this.f17a.size() > 0;
                    arrayList = null;
                    if (z) {
                        arrayList = new ArrayList();
                        hashSet = new HashSet(a.this.f17a.keySet());
                    } else {
                        hashSet = null;
                    }
                    synchronized (this) {
                        if (this.k) {
                            a.this.a.clear();
                            this.k = false;
                        }
                        for (Map.Entry<String, Object> entry : this.b.entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            if (value == this) {
                                a.this.a.remove(key);
                            } else {
                                a.this.a.put(key, value);
                            }
                            if (z) {
                                arrayList.add(key);
                            }
                        }
                        this.b.clear();
                    }
                    e = a.this.e();
                    if (e) {
                        a.this.a(true);
                    }
                }
                if (z) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        String str = (String) arrayList.get(size);
                        for (b.AbstractC0124b bVar : hashSet) {
                            if (bVar != null) {
                                bVar.a(a.this, str);
                            }
                        }
                    }
                }
                return e;
            }
        }

        @Override // com.ta.utdid2.b.a.b
        public b.a a() {
            return new C0125a();
        }

        private FileOutputStream a(File file) {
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
        public boolean e() {
            if (this.b.exists()) {
                if (this.f19c.exists()) {
                    this.b.delete();
                } else if (!this.b.renameTo(this.f19c)) {
                    return false;
                }
            }
            try {
                FileOutputStream a = a(this.b);
                if (a == null) {
                    return false;
                }
                e.a(this.a, a);
                a.close();
                this.f19c.delete();
                return true;
            } catch (Exception unused) {
                if (this.b.exists()) {
                    this.b.delete();
                }
                return false;
            }
        }
    }
}
