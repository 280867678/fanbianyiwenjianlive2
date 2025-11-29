package com.p232b;

import android.content.Context;
import android.text.TextUtils;
import com.p232b.C2519ag;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DynamicLoader.java */
/* renamed from: com.b.ae */
/* loaded from: classes.dex */
public final class C2515ae extends AbstractC2686y {

    /* renamed from: i */
    private PublicKey f12407i = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2515ae(final Context context, C2651dn dnVar) throws Exception {
        super(context, dnVar);
        C2519ag.C2521a aVar = null;
        final String b = C2510aa.m12581b(context, dnVar.m11754a(), dnVar.m11750b());
        final String a = C2510aa.m12593a(context);
        if (TextUtils.isEmpty(b) || TextUtils.isEmpty(a)) {
            throw new Exception("dexPath or dexOutputDir is null.");
        }
        File file = new File(b);
        if (!C2519ag.m12542b().m12543a(this.f13358e).f12431b) {
            String str = a + File.separator + C2510aa.m12584a(file.getName());
            try {
                if (this.f13356c == null) {
                    C2519ag.C2521a a2 = C2519ag.m12542b().m12543a(this.f13358e);
                    if (a2 != null) {
                        a2.f12430a = true;
                    }
                    m11582b();
                    if (!a2.f12431b) {
                        this.f13356c = DexFile.loadDex(b, str, 0);
                        if (a2 != null) {
                            try {
                                a2.f12430a = false;
                                synchronized (a2) {
                                    a2.notify();
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    } else {
                        throw new Exception("file is downloading");
                    }
                }
                try {
                    C2519ag.m12542b().m12545a().submit(new Runnable() { // from class: com.b.ae.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                C2515ae.this.m12569a(context, b, a);
                            } catch (Throwable th) {
                                C2660h.m11693a(th, "dLoader", "run()");
                            }
                        }
                    });
                } catch (Throwable unused2) {
                }
            } catch (Throwable th) {
                try {
                    C2660h.m11693a(th, "dLoader", "loadFile");
                    throw new Exception("load file fail");
                } catch (Throwable th2) {
                    if (0 != 0) {
                        try {
                            aVar.f12430a = false;
                            synchronized (aVar) {
                                aVar.notify();
                            }
                        } catch (Throwable unused3) {
                        }
                    }
                    throw th2;
                }
            }
        } else {
            throw new Exception("file is downloading");
        }
    }

    /* renamed from: a */
    private static void m12567a(JarFile jarFile, JarEntry jarEntry) throws IOException {
        InputStream inputStream = null;
        try {
            inputStream = jarFile.getInputStream(jarEntry);
            do {
            } while (inputStream.read(new byte[8192]) > 0);
        } catch (Throwable th) {
            try {
                C2660h.m11693a(th, "DyLoader", "loadJa");
                try {
                    C2522ah.m12532a(inputStream);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            } finally {
                try {
                    C2522ah.m12532a(inputStream);
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m12568a(File file) {
        Throwable th;
        JarFile jarFile;
        JarFile jarFile2 = null;
        try {
            if (this.f12407i == null) {
                this.f12407i = C2522ah.m12540a();
            }
            jarFile = new JarFile(file);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            JarEntry jarEntry = jarFile.getJarEntry("classes.dex");
            if (jarEntry == null) {
                try {
                    jarFile.close();
                } catch (Throwable unused) {
                }
                return false;
            }
            m12567a(jarFile, jarEntry);
            Certificate[] certificates = jarEntry.getCertificates();
            if (certificates == null) {
                try {
                    jarFile.close();
                } catch (Throwable unused2) {
                }
                return false;
            }
            boolean a = m12566a(certificates);
            try {
                jarFile.close();
            } catch (Throwable unused3) {
            }
            return a;
        } catch (Throwable th3) {
            th = th3;
            jarFile2 = jarFile;
            try {
                C2660h.m11693a(th, "DyLoader", "verify");
                return false;
            } finally {
                if (jarFile2 != null) {
                    try {
                        jarFile2.close();
                    } catch (Throwable unused4) {
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m12566a(Certificate[] certificateArr) {
        int length;
        try {
            if (certificateArr.length <= 0 || (length = certificateArr.length - 1) < 0) {
                return false;
            }
            certificateArr[length].verify(this.f12407i);
            return true;
        } catch (Exception e) {
            C2660h.m11693a(e, "DyLoader", "check");
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00f0 A[Catch: Throwable -> 0x00f8, TRY_LEAVE, TryCatch #0 {Throwable -> 0x00f8, blocks: (B:3:0x0008, B:5:0x0020, B:6:0x0026, B:8:0x0038, B:11:0x004e, B:13:0x0067, B:14:0x0070, B:17:0x0077, B:19:0x009e, B:21:0x00b6, B:24:0x00bd, B:26:0x00c5, B:29:0x00f0), top: B:34:0x0008 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void m12569a(android.content.Context r11, java.lang.String r12, java.lang.String r13) throws java.lang.Exception {
        /*
            r10 = this;
            java.util.Date r0 = new java.util.Date
            r0.<init>()
            r0.getTime()
            com.b.p r0 = new com.b.p     // Catch: Throwable -> 0x00f8
            com.b.ad r1 = com.p232b.C2514ad.m12570b()     // Catch: Throwable -> 0x00f8
            r0.<init>(r11, r1)     // Catch: Throwable -> 0x00f8
            java.io.File r11 = new java.io.File     // Catch: Throwable -> 0x00f8
            r11.<init>(r12)     // Catch: Throwable -> 0x00f8
            java.lang.String r12 = r11.getName()     // Catch: Throwable -> 0x00f8
            com.b.af r12 = com.p232b.C2510aa.C2512a.m12578a(r0, r12)     // Catch: Throwable -> 0x00f8
            if (r12 == 0) goto L_0x0026
            java.lang.String r12 = r12.m12555e()     // Catch: Throwable -> 0x00f8
            r10.f13359f = r12     // Catch: Throwable -> 0x00f8
        L_0x0026:
            com.b.dn r12 = r10.f13358e     // Catch: Throwable -> 0x00f8
            java.lang.String r1 = r11.getAbsolutePath()     // Catch: Throwable -> 0x00f8
            java.io.File r2 = new java.io.File     // Catch: Throwable -> 0x00f8
            r2.<init>(r1)     // Catch: Throwable -> 0x00f8
            boolean r2 = r10.m12568a(r2)     // Catch: Throwable -> 0x00f8
            r3 = 0
            if (r2 == 0) goto L_0x004b
            android.content.Context r2 = r10.f13354a     // Catch: Throwable -> 0x00f8
            java.lang.String r4 = r12.m11754a()     // Catch: Throwable -> 0x00f8
            java.lang.String r5 = r12.m11750b()     // Catch: Throwable -> 0x00f8
            java.lang.String r2 = com.p232b.C2510aa.m12586a(r2, r4, r5)     // Catch: Throwable -> 0x00f8
            boolean r12 = com.p232b.C2522ah.m12534a(r0, r2, r1, r12)     // Catch: Throwable -> 0x00f8
            goto L_0x004c
        L_0x004b:
            r12 = 0
        L_0x004c:
            if (r12 != 0) goto L_0x0070
            r10.f13357d = r3     // Catch: Throwable -> 0x00f8
            android.content.Context r12 = r10.f13354a     // Catch: Throwable -> 0x00f8
            java.lang.String r1 = r11.getName()     // Catch: Throwable -> 0x00f8
            com.p232b.C2510aa.m12589a(r12, r0, r1)     // Catch: Throwable -> 0x00f8
            android.content.Context r12 = r10.f13354a     // Catch: Throwable -> 0x00f8
            com.b.dn r1 = r10.f13358e     // Catch: Throwable -> 0x00f8
            java.lang.String r12 = com.p232b.C2510aa.m12591a(r12, r0, r1)     // Catch: Throwable -> 0x00f8
            boolean r1 = android.text.TextUtils.isEmpty(r12)     // Catch: Throwable -> 0x00f8
            if (r1 != 0) goto L_0x0070
            r10.f13359f = r12     // Catch: Throwable -> 0x00f8
            android.content.Context r12 = r10.f13354a     // Catch: Throwable -> 0x00f8
            com.b.dn r1 = r10.f13358e     // Catch: Throwable -> 0x00f8
            com.p232b.C2510aa.m12592a(r12, r1)     // Catch: Throwable -> 0x00f8
        L_0x0070:
            boolean r12 = r11.exists()     // Catch: Throwable -> 0x00f8
            if (r12 != 0) goto L_0x0077
            return
        L_0x0077:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: Throwable -> 0x00f8
            r12.<init>()     // Catch: Throwable -> 0x00f8
            r12.append(r13)     // Catch: Throwable -> 0x00f8
            java.lang.String r13 = java.io.File.separator     // Catch: Throwable -> 0x00f8
            r12.append(r13)     // Catch: Throwable -> 0x00f8
            java.lang.String r13 = r11.getName()     // Catch: Throwable -> 0x00f8
            java.lang.String r13 = com.p232b.C2510aa.m12584a(r13)     // Catch: Throwable -> 0x00f8
            r12.append(r13)     // Catch: Throwable -> 0x00f8
            java.lang.String r12 = r12.toString()     // Catch: Throwable -> 0x00f8
            java.io.File r13 = new java.io.File     // Catch: Throwable -> 0x00f8
            r13.<init>(r12)     // Catch: Throwable -> 0x00f8
            boolean r12 = r13.exists()     // Catch: Throwable -> 0x00f8
            if (r12 == 0) goto L_0x0100
            java.lang.String r11 = r11.getName()     // Catch: Throwable -> 0x00f8
            java.lang.String r11 = com.p232b.C2510aa.m12584a(r11)     // Catch: Throwable -> 0x00f8
            java.lang.String r9 = r10.f13359f     // Catch: Throwable -> 0x00f8
            android.content.Context r12 = r10.f13354a     // Catch: Throwable -> 0x00f8
            java.lang.String r12 = com.p232b.C2510aa.m12587a(r12, r11)     // Catch: Throwable -> 0x00f8
            com.b.dn r13 = r10.f13358e     // Catch: Throwable -> 0x00f8
            boolean r13 = com.p232b.C2522ah.m12534a(r0, r11, r12, r13)     // Catch: Throwable -> 0x00f8
            if (r13 != 0) goto L_0x00ed
            com.b.af r13 = com.p232b.C2510aa.C2512a.m12578a(r0, r11)     // Catch: Throwable -> 0x00f8
            if (r13 == 0) goto L_0x00bd
            goto L_0x00ee
        L_0x00bd:
            java.lang.String r13 = r10.f13359f     // Catch: Throwable -> 0x00f8
            boolean r13 = android.text.TextUtils.isEmpty(r13)     // Catch: Throwable -> 0x00f8
            if (r13 != 0) goto L_0x00ed
            com.b.af$a r13 = new com.b.af$a     // Catch: Throwable -> 0x00f8
            java.lang.String r6 = com.p232b.C2647dk.m11771a(r12)     // Catch: Throwable -> 0x00f8
            com.b.dn r12 = r10.f13358e     // Catch: Throwable -> 0x00f8
            java.lang.String r7 = r12.m11754a()     // Catch: Throwable -> 0x00f8
            com.b.dn r12 = r10.f13358e     // Catch: Throwable -> 0x00f8
            java.lang.String r8 = r12.m11750b()     // Catch: Throwable -> 0x00f8
            r4 = r13
            r5 = r11
            r4.<init>(r5, r6, r7, r8, r9)     // Catch: Throwable -> 0x00f8
            java.lang.String r12 = "useod"
            com.b.af$a r12 = r13.m12551a(r12)     // Catch: Throwable -> 0x00f8
            com.b.af r12 = r12.m12553a()     // Catch: Throwable -> 0x00f8
            java.lang.String r11 = com.p232b.C2517af.m12560b(r11)     // Catch: Throwable -> 0x00f8
            r0.m11631a(r12, r11)     // Catch: Throwable -> 0x00f8
        L_0x00ed:
            r3 = 1
        L_0x00ee:
            if (r3 != 0) goto L_0x0100
            android.content.Context r11 = r10.f13354a     // Catch: Throwable -> 0x00f8
            com.b.dn r12 = r10.f13358e     // Catch: Throwable -> 0x00f8
            com.p232b.C2510aa.m12592a(r11, r12)     // Catch: Throwable -> 0x00f8
            goto L_0x0100
        L_0x00f8:
            r11 = move-exception
            java.lang.String r12 = "dLoader"
            java.lang.String r13 = "verifyD()"
            com.p232b.C2660h.m11693a(r11, r12, r13)
        L_0x0100:
            java.util.Date r11 = new java.util.Date
            r11.<init>()
            r11.getTime()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2515ae.m12569a(android.content.Context, java.lang.String, java.lang.String):void");
    }

    @Override // java.lang.ClassLoader
    protected final Class<?> findClass(String str) throws ClassNotFoundException {
        Throwable th;
        try {
            try {
                if (this.f13356c != null) {
                    Class<?> cls = null;
                    try {
                    } catch (Throwable th2) {
                        C2660h.m11693a(th2, "dLoader", "findCl");
                    }
                    synchronized (this.f13355b) {
                        try {
                            cls = this.f13355b.get(str);
                            try {
                                if (cls != null) {
                                    return cls;
                                }
                                if (!this.f13360g) {
                                    this.f13361h = true;
                                    Class<?> loadClass = this.f13356c.loadClass(str, this);
                                    synchronized (this.f13356c) {
                                        this.f13356c.notify();
                                    }
                                    this.f13361h = false;
                                    if (loadClass != null) {
                                        try {
                                            synchronized (this.f13355b) {
                                                this.f13355b.put(str, loadClass);
                                            }
                                        } catch (Throwable th3) {
                                            C2660h.m11693a(th3, "dLoader", "findCl");
                                        }
                                        return loadClass;
                                    }
                                    throw new ClassNotFoundException(str);
                                }
                                throw new ClassNotFoundException(str);
                            } catch (Throwable th4) {
                                th = th4;
                                cls = cls;
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    }
                } else {
                    throw new ClassNotFoundException(str);
                }
            } catch (ClassNotFoundException e) {
                throw e;
            }
        } finally {
            this.f13361h = false;
        }
    }
}
