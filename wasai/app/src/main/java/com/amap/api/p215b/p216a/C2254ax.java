package com.amap.api.p215b.p216a;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.p215b.p216a.C2249au;
import com.amap.api.p215b.p216a.C2256ay;
import com.amap.api.p215b.p216a.C2258az;
import dalvik.system.DexFile;
import java.io.File;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.util.Date;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DynamicLoader.java */
/* renamed from: com.amap.api.b.a.ax */
/* loaded from: classes.dex */
public class C2254ax extends AbstractC2247as {

    /* renamed from: i */
    private PublicKey f11054i = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2254ax(Context context, C2366r rVar, boolean z) throws Exception {
        super(context, rVar, z);
        String b = C2249au.m13558b(context, rVar.m13116a(), rVar.m13112b());
        String a = C2249au.m13571a(context);
        m13535b(b, a);
        File file = new File(b);
        if (C2258az.m13510b().m13511a(this.f11041e).f11078b) {
            throw new Exception("file is downloading");
        } else if (z) {
            m13539a(b, a + File.separator + C2249au.m13561a(file.getName()));
            m13537b(context, b, a);
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0018 -> B:13:0x0019). Please submit an issue!!! */
    @Override // java.lang.ClassLoader
    protected Class<?> findClass(String str) throws ClassNotFoundException {
        Throwable th;
        try {
            try {
                if (this.f11039c != null) {
                    Class<?> cls = null;
                    try {
                    } catch (Throwable th2) {
                        C2261ba.m13494a(th2, "dLoader", "findCl");
                    }
                    synchronized (this.f11038b) {
                        try {
                            cls = this.f11038b.get(str);
                            try {
                                if (cls != null) {
                                    return cls;
                                }
                                if (!this.f11043g) {
                                    this.f11044h = true;
                                    Class<?> loadClass = this.f11039c.loadClass(str, this);
                                    synchronized (this.f11039c) {
                                        this.f11039c.notify();
                                    }
                                    this.f11044h = false;
                                    if (loadClass != null) {
                                        try {
                                            synchronized (this.f11038b) {
                                                this.f11038b.put(str, loadClass);
                                            }
                                        } catch (Throwable th3) {
                                            C2261ba.m13494a(th3, "dLoader", "findCl");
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
            this.f11044h = false;
        }
    }

    /* renamed from: a */
    void m13539a(String str, String str2) throws Exception {
        C2258az.C2260a aVar = null;
        try {
            if (this.f11039c == null) {
                C2258az.C2260a a = C2258az.m13510b().m13511a(this.f11041e);
                if (a != null) {
                    a.f11077a = true;
                }
                m13572b();
                if (!a.f11078b) {
                    this.f11039c = DexFile.loadDex(str, str2, 0);
                    if (a != null) {
                        try {
                            a.f11077a = false;
                            synchronized (a) {
                                a.notify();
                            }
                        } catch (Throwable unused) {
                        }
                    }
                } else {
                    throw new Exception("file is downloading");
                }
            }
        } catch (Throwable th) {
            try {
                C2261ba.m13494a(th, "dLoader", "loadFile");
                throw new Exception("load file fail");
            } catch (Throwable th2) {
                if (0 != 0) {
                    try {
                        aVar.f11077a = false;
                        synchronized (aVar) {
                            aVar.notify();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                throw th2;
            }
        }
    }

    /* renamed from: c */
    private void m13534c() {
        if (this.f11054i == null) {
            this.f11054i = C2261ba.m13508a();
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:7:0x0014
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    private void m13538a(java.util.jar.JarFile r3, java.util.jar.JarEntry r4) throws java.io.IOException {
        /*
            r2 = this;
            r0 = 0
            java.io.InputStream r0 = r3.getInputStream(r4)     // Catch: Throwable -> 0x0016
            r3 = 8192(0x2000, float:1.14794E-41)
            byte[] r3 = new byte[r3]     // Catch: Throwable -> 0x0016
        L_0x0009:
            int r4 = r0.read(r3)     // Catch: Throwable -> 0x0016
            if (r4 <= 0) goto L_0x0010
            goto L_0x0009
        L_0x0010:
            com.amap.api.p215b.p216a.C2261ba.m13496a(r0)     // Catch: Throwable -> 0x0022
            goto L_0x0026
        L_0x0014:
            r3 = move-exception
            goto L_0x0027
        L_0x0016:
            r3 = move-exception
            java.lang.String r4 = "DyLoader"
            java.lang.String r1 = "loadJa"
            com.amap.api.p215b.p216a.C2261ba.m13494a(r3, r4, r1)     // Catch: all -> 0x0014
            com.amap.api.p215b.p216a.C2261ba.m13496a(r0)     // Catch: Throwable -> 0x0022
            goto L_0x0026
        L_0x0022:
            r3 = move-exception
            r3.printStackTrace()
        L_0x0026:
            return
        L_0x0027:
            com.amap.api.p215b.p216a.C2261ba.m13496a(r0)     // Catch: Throwable -> 0x002b
            goto L_0x002f
        L_0x002b:
            r4 = move-exception
            r4.printStackTrace()
        L_0x002f:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p215b.p216a.C2254ax.m13538a(java.util.jar.JarFile, java.util.jar.JarEntry):void");
    }

    /* renamed from: a */
    private boolean m13540a(File file, Certificate[] certificateArr) {
        int length;
        try {
            if (certificateArr.length <= 0 || (length = certificateArr.length - 1) < 0) {
                return false;
            }
            certificateArr[length].verify(this.f11054i);
            return true;
        } catch (Exception e) {
            C2261ba.m13494a(e, "DyLoader", "check");
            return false;
        }
    }

    /* renamed from: a */
    private boolean m13541a(File file) {
        Throwable th;
        JarFile jarFile = null;
        try {
            m13534c();
            JarFile jarFile2 = new JarFile(file);
            try {
                JarEntry jarEntry = jarFile2.getJarEntry("classes.dex");
                if (jarEntry == null) {
                    try {
                        jarFile2.close();
                    } catch (Throwable unused) {
                    }
                    return false;
                }
                m13538a(jarFile2, jarEntry);
                Certificate[] certificates = jarEntry.getCertificates();
                if (certificates == null) {
                    try {
                        jarFile2.close();
                    } catch (Throwable unused2) {
                    }
                    return false;
                }
                boolean a = m13540a(file, certificates);
                try {
                    jarFile2.close();
                } catch (Throwable unused3) {
                }
                return a;
            } catch (Throwable th2) {
                th = th2;
                jarFile = jarFile2;
                try {
                    C2261ba.m13494a(th, "DyLoader", "verify");
                    return false;
                } finally {
                    if (jarFile != null) {
                        try {
                            jarFile.close();
                        } catch (Throwable unused4) {
                        }
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    private boolean m13544a(C2236aj ajVar, C2366r rVar, String str) {
        if (m13541a(new File(str))) {
            return C2261ba.m13499a(ajVar, C2249au.m13563a(this.f11037a, rVar.m13116a(), rVar.m13112b()), str, rVar);
        }
        return false;
    }

    /* renamed from: a */
    private boolean m13542a(C2236aj ajVar, String str, String str2) {
        String a = C2249au.m13564a(this.f11037a, str);
        if (C2261ba.m13499a(ajVar, str, a, this.f11041e)) {
            return true;
        }
        if (C2249au.C2251a.m13554a(ajVar, str) != null) {
            return false;
        }
        if (!TextUtils.isEmpty(this.f11042f)) {
            C2249au.C2251a.m13555a(ajVar, new C2256ay.C2257a(str, C2364p.m13133a(a), this.f11041e.m13116a(), this.f11041e.m13112b(), str2).m13519a("useod").m13521a(), C2256ay.m13528b(str));
        }
        return true;
    }

    /* renamed from: b */
    private void m13535b(String str, String str2) throws Exception {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            throw new Exception("dexPath or dexOutputDir is null.");
        }
    }

    /* renamed from: b */
    private void m13537b(final Context context, final String str, final String str2) {
        try {
            C2258az.m13510b().m13513a().submit(new Runnable() { // from class: com.amap.api.b.a.ax.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C2254ax.this.m13545a(context, str, str2);
                    } catch (Throwable th) {
                        C2261ba.m13494a(th, "dLoader", "run()");
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private void m13543a(C2236aj ajVar, File file) {
        C2256ay a = C2249au.C2251a.m13554a(ajVar, file.getName());
        if (a != null) {
            this.f11042f = a.m13523e();
        }
    }

    /* renamed from: b */
    private void m13536b(C2236aj ajVar, File file) {
        this.f11040d = false;
        C2249au.m13568a(this.f11037a, ajVar, file.getName());
        String a = C2249au.m13570a(this.f11037a, ajVar, this.f11041e);
        if (!TextUtils.isEmpty(a)) {
            this.f11042f = a;
            C2249au.m13567a(this.f11037a, this.f11041e);
        }
    }

    /* renamed from: a */
    void m13545a(Context context, String str, String str2) throws Exception {
        C2236aj ajVar;
        File file;
        new Date().getTime();
        try {
            ajVar = new C2236aj(context, C2253aw.m13546c());
            file = new File(str);
            m13543a(ajVar, file);
            if (!m13544a(ajVar, this.f11041e, file.getAbsolutePath())) {
                m13536b(ajVar, file);
            }
        } catch (Throwable th) {
            C2261ba.m13494a(th, "dLoader", "verifyD()");
        }
        if (file.exists()) {
            if (new File(str2 + File.separator + C2249au.m13561a(file.getName())).exists() && !m13542a(ajVar, C2249au.m13561a(file.getName()), this.f11042f)) {
                C2249au.m13567a(this.f11037a, this.f11041e);
            }
            new Date().getTime();
        }
    }
}
