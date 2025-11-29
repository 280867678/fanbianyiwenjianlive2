package com.ta.utdid2.b.a;

import com.ta.utdid2.b.a.b.b;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.WeakHashMap;

public class d {
    private static final Object b = new Object();
    private File a;
    private final Object a = new Object();
    private HashMap<File, a> a = new HashMap();

    private static final class a implements b {
        private static final Object c = new Object();
        private Map a;
        private WeakHashMap<b, Object> a;
        private final File b;
        private final int c;
        private final File c;
        private boolean j = false;

        public final class a implements com.ta.utdid2.b.a.b.a {
            final /* synthetic */ a a;
            private final Map<String, Object> b = new HashMap();
            private boolean k = null;

            public a(a aVar) {
                this.a = aVar;
            }

            public com.ta.utdid2.b.a.b.a a(String str, String str2) {
                synchronized (this) {
                    this.b.put(str, str2);
                }
                return this;
            }

            public com.ta.utdid2.b.a.b.a a(String str, int i) {
                synchronized (this) {
                    this.b.put(str, Integer.valueOf(i));
                }
                return this;
            }

            public com.ta.utdid2.b.a.b.a a(String str, long j) {
                synchronized (this) {
                    this.b.put(str, Long.valueOf(j));
                }
                return this;
            }

            public com.ta.utdid2.b.a.b.a a(String str, float f) {
                synchronized (this) {
                    this.b.put(str, Float.valueOf(f));
                }
                return this;
            }

            public com.ta.utdid2.b.a.b.a a(String str, boolean z) {
                synchronized (this) {
                    this.b.put(str, Boolean.valueOf(z));
                }
                return this;
            }

            public com.ta.utdid2.b.a.b.a a(String str) {
                synchronized (this) {
                    this.b.put(str, this);
                }
                return this;
            }

            public com.ta.utdid2.b.a.b.a b() {
                synchronized (this) {
                    this.k = true;
                }
                return this;
            }

            public boolean commit() {
                boolean a;
                synchronized (d.a()) {
                    Object obj = this.a.a.size() > 0 ? 1 : null;
                    List list = null;
                    Set hashSet;
                    if (obj != null) {
                        list = new ArrayList();
                        hashSet = new HashSet(this.a.a.keySet());
                    } else {
                        hashSet = null;
                    }
                    synchronized (this) {
                        if (this.k) {
                            this.a.a.clear();
                            this.k = false;
                        }
                        for (Entry entry : this.b.entrySet()) {
                            String str = (String) entry.getKey();
                            a value = entry.getValue();
                            if (value == this) {
                                this.a.a.remove(str);
                            } else {
                                this.a.a.put(str, value);
                            }
                            if (obj != null) {
                                list.add(str);
                            }
                        }
                        this.b.clear();
                    }
                    a = this.a.a;
                    if (a) {
                        this.a.a(true);
                    }
                }
                if (obj != null) {
                    for (int size = list.size() - 1; size >= 0; size--) {
                        String str2 = (String) list.get(size);
                        for (b bVar : r5) {
                            if (bVar != null) {
                                bVar.a(this.a, str2);
                            }
                        }
                    }
                }
                return a;
            }
        }

        private java.io.FileOutputStream a(java.io.File r1) {
            /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.ta.utdid2.b.a.d.a.a(java.io.File):java.io.FileOutputStream
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:256)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
            /*
            r0 = this;
            r0 = 0;
            r1 = new java.io.FileOutputStream;
            r1.<init>(r3);
            goto L_0x001a;
            r1 = r3.getParentFile();
            r1 = r1.mkdir();
            if (r1 != 0) goto L_0x0013;
            return r0;
            r1 = new java.io.FileOutputStream;
            r1.<init>(r3);
            goto L_0x001a;
            r1 = r0;
            return r1;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.b.a.d.a.a(java.io.File):java.io.FileOutputStream");
        }

        private boolean e() {
            /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.ta.utdid2.b.a.d.a.e():boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:256)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
            /*
            r0 = this;
            r0 = r3.b;
            r0 = r0.exists();
            r1 = 0;
            if (r0 == 0) goto L_0x0021;
            r0 = r3.c;
            r0 = r0.exists();
            if (r0 != 0) goto L_0x001c;
            r0 = r3.b;
            r2 = r3.c;
            r0 = r0.renameTo(r2);
            if (r0 != 0) goto L_0x0021;
            return r1;
            r0 = r3.b;
            r0.delete();
            r0 = r3.b;
            r0 = r3.a(r0);
            if (r0 != 0) goto L_0x002a;
            return r1;
            r2 = r3.a;
            com.ta.utdid2.b.a.e.a(r2, r0);
            r0.close();
            r0 = r3.c;
            r0.delete();
            r0 = 1;
            return r0;
            r0 = r3.b;
            r0 = r0.exists();
            if (r0 == 0) goto L_0x0047;
            r0 = r3.b;
            r0.delete();
            return r1;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.b.a.d.a.e():boolean");
        }

        a(File file, int i, Map map) {
            this.b = file;
            this.c = d.a(file);
            this.c = i;
            if (map == null) {
                map = new HashMap();
            }
            this.a = map;
            this.a = new WeakHashMap();
        }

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

        public Map<String, ?> getAll() {
            Map hashMap;
            synchronized (this) {
                hashMap = new HashMap(this.a);
            }
            return hashMap;
        }

        public String getString(String str, String str2) {
            synchronized (this) {
                str = (String) this.a.get(str);
                if (str == null) {
                    str = str2;
                }
            }
            return str;
        }

        public long getLong(String str, long j) {
            synchronized (this) {
                Long l = (Long) this.a.get(str);
                if (l != null) {
                    j = l.longValue();
                }
            }
            return j;
        }

        public com.ta.utdid2.b.a.b.a a() {
            return new a(this);
        }
    }

    public com.ta.utdid2.b.a.b a(java.lang.String r1, int r2) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.ta.utdid2.b.a.d.a(java.lang.String, int):com.ta.utdid2.b.a.b
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r5 = r4.b(r5);
        r0 = b;
        monitor-enter(r0);
        r1 = r4.a;
        r1 = r1.get(r5);
        r1 = (com.ta.utdid2.b.a.d.a) r1;
        if (r1 == 0) goto L_0x0019;
        r2 = r1.d();
        if (r2 != 0) goto L_0x0019;
        monitor-exit(r0);
        return r1;
        monitor-exit(r0);
        r0 = a(r5);
        r2 = r0.exists();
        if (r2 == 0) goto L_0x002a;
        r5.delete();
        r0.renameTo(r5);
        r0 = r5.exists();
        r2 = 0;
        if (r0 == 0) goto L_0x0083;
        r0 = r5.canRead();
        if (r0 == 0) goto L_0x0083;
        r0 = new java.io.FileInputStream;
        r0.<init>(r5);
        r2 = com.ta.utdid2.b.a.e.a(r0);
        r0.close();
        r0.close();
        goto L_0x0083;
        r5 = move-exception;
        r2 = r0;
        goto L_0x0074;
        goto L_0x004f;
        r5 = move-exception;
        goto L_0x0074;
    L_0x004e:
        r0 = r2;
        if (r0 == 0) goto L_0x0083;
        goto L_0x0043;
    L_0x0052:
        r0 = r2;
    L_0x0053:
        r3 = new java.io.FileInputStream;
        r3.<init>(r5);
        r0 = r3.available();
        r0 = new byte[r0];
        r3.read(r0);
        r3.close();
        goto L_0x007e;
        goto L_0x007e;
        r5 = move-exception;
        r2 = r3;
        goto L_0x006e;
        goto L_0x007b;
        r5 = move-exception;
        r2 = r0;
        if (r2 == 0) goto L_0x0073;
        r2.close();
        throw r5;
        if (r2 == 0) goto L_0x0079;
        r2.close();
        throw r5;
        r3 = r0;
        if (r3 == 0) goto L_0x007e;
        goto L_0x0061;
        if (r3 == 0) goto L_0x0083;
        r3.close();
        r3 = b;
        monitor-enter(r3);
        if (r1 == 0) goto L_0x008c;
        r1.a(r2);
        goto L_0x00a1;
        r0 = r4.a;
        r0 = r0.get(r5);
        r1 = r0;
        r1 = (com.ta.utdid2.b.a.d.a) r1;
        if (r1 != 0) goto L_0x00a1;
        r1 = new com.ta.utdid2.b.a.d$a;
        r1.<init>(r5, r6, r2);
        r6 = r4.a;
        r6.put(r5, r1);
        monitor-exit(r3);
        return r1;
        r5 = move-exception;
        monitor-exit(r3);
        throw r5;
    L_0x00a6:
        r5 = move-exception;
        monitor-exit(r0);
        goto L_0x00aa;
        throw r5;
        goto L_0x00a9;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.b.a.d.a(java.lang.String, int):com.ta.utdid2.b.a.b");
    }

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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("File ");
        stringBuilder.append(str);
        stringBuilder.append(" contains a path separator");
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    private File a() {
        File file;
        synchronized (this.a) {
            file = this.a;
        }
        return file;
    }

    private File b(String str) {
        File a = a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(".xml");
        return a(a, stringBuilder.toString());
    }

    private static File a(File file) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(file.getPath());
        stringBuilder.append(".bak");
        return new File(stringBuilder.toString());
    }
}
