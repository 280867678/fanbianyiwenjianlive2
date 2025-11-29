package com.amap.api.p213a.p214a;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.p213a.p214a.DexFileManager;
import com.amap.api.p213a.p214a.DynamicPlugin;
import com.amap.api.p213a.p214a.LoaderFactory;
import dalvik.system.DexFile;
import java.io.File;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.util.Date;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.amap.api.a.a.ht */
/* loaded from: classes.dex */
public class DynamicLoader extends BaseLoader {

    /* renamed from: i */
    private PublicKey f10098i = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DynamicLoader(Context context, SDKInfo glVar, boolean z) throws Exception {
        super(context, glVar, z);
        String b = DexFileManager.m14681b(context, glVar.m14913a(), glVar.m14909b());
        String a = DexFileManager.m14694a(context);
        m14658b(b, a);
        File file = new File(b);
        if (LoaderFactory.m14633b().m14634a(this.f10085e).f10122b) {
            throw new Exception("file is downloading");
        } else if (z) {
            m14662a(b, a + File.separator + DexFileManager.m14684a(file.getName()));
            m14660b(context, b, a);
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0018 -> B:13:0x0019). Please submit an issue!!! */
    @Override // java.lang.ClassLoader
    protected Class<?> findClass(String str) throws ClassNotFoundException {
        Throwable th;
        try {
            try {
                if (this.f10083c != null) {
                    Class<?> cls = null;
                    try {
                    } catch (Throwable th2) {
                        C2127hw.m14617a(th2, "dLoader", "findCl");
                    }
                    synchronized (this.f10082b) {
                        try {
                            cls = this.f10082b.get(str);
                            try {
                                if (cls != null) {
                                    return cls;
                                }
                                if (!this.f10087g) {
                                    this.f10088h = true;
                                    Class<?> loadClass = this.f10083c.loadClass(str, this);
                                    synchronized (this.f10083c) {
                                        this.f10083c.notify();
                                    }
                                    this.f10088h = false;
                                    if (loadClass != null) {
                                        try {
                                            synchronized (this.f10082b) {
                                                this.f10082b.put(str, loadClass);
                                            }
                                        } catch (Throwable th3) {
                                            C2127hw.m14617a(th3, "dLoader", "findCl");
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
            this.f10088h = false;
        }
    }

    /* renamed from: a */
    void m14662a(String str, String str2) throws Exception {
        LoaderFactory.C2126a aVar = null;
        try {
            if (this.f10083c == null) {
                LoaderFactory.C2126a a = LoaderFactory.m14633b().m14634a(this.f10085e);
                if (a != null) {
                    a.f10121a = true;
                }
                m14695b();
                if (!a.f10122b) {
                    this.f10083c = DexFile.loadDex(str, str2, 0);
                    if (a != null) {
                        try {
                            a.f10121a = false;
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
                C2127hw.m14617a(th, "dLoader", "loadFile");
                throw new Exception("load file fail");
            } catch (Throwable th2) {
                if (0 != 0) {
                    try {
                        aVar.f10121a = false;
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
    private void m14657c() {
        if (this.f10098i == null) {
            this.f10098i = C2127hw.m14631a();
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:7:0x0014
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    private void m14661a(java.util.jar.JarFile r3, java.util.jar.JarEntry r4) throws java.io.IOException {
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
            com.amap.api.p213a.p214a.C2127hw.m14619a(r0)     // Catch: Throwable -> 0x0022
            goto L_0x0026
        L_0x0014:
            r3 = move-exception
            goto L_0x0027
        L_0x0016:
            r3 = move-exception
            java.lang.String r4 = "DyLoader"
            java.lang.String r1 = "loadJa"
            com.amap.api.p213a.p214a.C2127hw.m14617a(r3, r4, r1)     // Catch: all -> 0x0014
            com.amap.api.p213a.p214a.C2127hw.m14619a(r0)     // Catch: Throwable -> 0x0022
            goto L_0x0026
        L_0x0022:
            r3 = move-exception
            r3.printStackTrace()
        L_0x0026:
            return
        L_0x0027:
            com.amap.api.p213a.p214a.C2127hw.m14619a(r0)     // Catch: Throwable -> 0x002b
            goto L_0x002f
        L_0x002b:
            r4 = move-exception
            r4.printStackTrace()
        L_0x002f:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.DynamicLoader.m14661a(java.util.jar.JarFile, java.util.jar.JarEntry):void");
    }

    /* renamed from: a */
    private boolean m14663a(File file, Certificate[] certificateArr) {
        int length;
        try {
            if (certificateArr.length <= 0 || (length = certificateArr.length - 1) < 0) {
                return false;
            }
            certificateArr[length].verify(this.f10098i);
            return true;
        } catch (Exception e) {
            C2127hw.m14617a(e, "DyLoader", "check");
            return false;
        }
    }

    /* renamed from: a */
    private boolean m14664a(File file) {
        Throwable th;
        JarFile jarFile = null;
        try {
            m14657c();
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
                m14661a(jarFile2, jarEntry);
                Certificate[] certificates = jarEntry.getCertificates();
                if (certificates == null) {
                    try {
                        jarFile2.close();
                    } catch (Throwable unused2) {
                    }
                    return false;
                }
                boolean a = m14663a(file, certificates);
                try {
                    jarFile2.close();
                } catch (Throwable unused3) {
                }
                return a;
            } catch (Throwable th2) {
                th = th2;
                jarFile = jarFile2;
                try {
                    C2127hw.m14617a(th, "DyLoader", "verify");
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
    private boolean m14667a(DBOperation heVar, SDKInfo glVar, String str) {
        if (m14664a(new File(str))) {
            return C2127hw.m14621a(heVar, DexFileManager.m14686a(this.f10081a, glVar.m14913a(), glVar.m14909b()), str, glVar);
        }
        return false;
    }

    /* renamed from: a */
    private boolean m14665a(DBOperation heVar, String str, String str2) {
        String a = DexFileManager.m14687a(this.f10081a, str);
        if (C2127hw.m14621a(heVar, str, a, this.f10085e)) {
            return true;
        }
        if (DexFileManager.C2122a.m14677a(heVar, str) != null) {
            return false;
        }
        if (!TextUtils.isEmpty(this.f10086f)) {
            DexFileManager.C2122a.m14678a(heVar, new DynamicPlugin.C2124a(str, MD5.m14934a(a), this.f10085e.m14913a(), this.f10085e.m14909b(), str2).m14642a("useod").m14644a(), DynamicPlugin.m14651b(str));
        }
        return true;
    }

    /* renamed from: b */
    private void m14658b(String str, String str2) throws Exception {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            throw new Exception("dexPath or dexOutputDir is null.");
        }
    }

    /* renamed from: b */
    private void m14660b(final Context context, final String str, final String str2) {
        try {
            LoaderFactory.m14633b().m14636a().submit(new Runnable() { // from class: com.amap.api.a.a.ht.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        DynamicLoader.this.m14668a(context, str, str2);
                    } catch (Throwable th) {
                        C2127hw.m14617a(th, "dLoader", "run()");
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private void m14666a(DBOperation heVar, File file) {
        DynamicPlugin a = DexFileManager.C2122a.m14677a(heVar, file.getName());
        if (a != null) {
            this.f10086f = a.m14646e();
        }
    }

    /* renamed from: b */
    private void m14659b(DBOperation heVar, File file) {
        this.f10084d = false;
        DexFileManager.m14690a(this.f10081a, heVar, file.getName());
        String a = DexFileManager.m14692a(this.f10081a, heVar, this.f10085e);
        if (!TextUtils.isEmpty(a)) {
            this.f10086f = a;
            DexFileManager.m14693a(this.f10081a, this.f10085e);
        }
    }

    /* renamed from: a */
    void m14668a(Context context, String str, String str2) throws Exception {
        DBOperation heVar;
        File file;
        new Date().getTime();
        try {
            heVar = new DBOperation(context, DynamicFileDBCreator.m14673a());
            file = new File(str);
            m14666a(heVar, file);
            if (!m14667a(heVar, this.f10085e, file.getAbsolutePath())) {
                m14659b(heVar, file);
            }
        } catch (Throwable th) {
            C2127hw.m14617a(th, "dLoader", "verifyD()");
        }
        if (file.exists()) {
            if (new File(str2 + File.separator + DexFileManager.m14684a(file.getName())).exists() && !m14665a(heVar, DexFileManager.m14684a(file.getName()), this.f10086f)) {
                DexFileManager.m14693a(this.f10081a, this.f10085e);
            }
            new Date().getTime();
        }
    }
}
