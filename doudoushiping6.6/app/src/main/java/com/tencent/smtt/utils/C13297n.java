package com.tencent.smtt.utils;

import android.content.Context;
import com.tencent.smtt.sdk.QbSdk;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

/* renamed from: com.tencent.smtt.utils.n */
/* loaded from: classes2.dex */
public class C13297n {

    /* renamed from: e */
    private static C13297n f46579e;

    /* renamed from: b */
    private Context f46581b;

    /* renamed from: c */
    private File f46582c = null;

    /* renamed from: a */
    public boolean f46580a = false;

    /* renamed from: d */
    private boolean f46583d = false;

    /* renamed from: f */
    private File f46584f = null;

    private C13297n(Context context) {
        this.f46581b = null;
        this.f46581b = context.getApplicationContext();
        m26464b();
    }

    /* renamed from: a */
    public static synchronized C13297n m26467a() {
        C13297n nVar;
        synchronized (C13297n.class) {
            nVar = f46579e;
        }
        return nVar;
    }

    /* renamed from: a */
    public static synchronized C13297n m26466a(Context context) {
        C13297n nVar;
        synchronized (C13297n.class) {
            if (f46579e == null) {
                f46579e = new C13297n(context);
            }
            nVar = f46579e;
        }
        return nVar;
    }

    /* renamed from: d */
    private File m26462d() {
        try {
            if (this.f46582c == null) {
                this.f46582c = new File(QbSdk.getTbsFolderDir(this.f46581b), "core_private");
                if (this.f46582c == null || !this.f46582c.isDirectory()) {
                    return null;
                }
            }
            File file = new File(this.f46582c, "debug.conf");
            if (!file.exists()) {
                file.createNewFile();
            }
            return file;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public void m26465a(boolean z) {
        this.f46583d = z;
        m26463c();
    }

    /* renamed from: b */
    public synchronized void m26464b() {
        Throwable th;
        BufferedInputStream bufferedInputStream = null;
        try {
            if (this.f46584f == null) {
                this.f46584f = m26462d();
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (this.f46584f != null) {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(this.f46584f));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream2);
                String property = properties.getProperty("setting_forceUseSystemWebview", "");
                if (!"".equals(property)) {
                    this.f46580a = Boolean.parseBoolean(property);
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream = bufferedInputStream2;
                th.printStackTrace();
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                    }
                }
            }
            try {
                bufferedInputStream2.close();
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:19:0x0059
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: c */
    public void m26463c() {
        /*
            r7 = this;
            r0 = 0
            java.io.File r1 = r7.m26462d()     // Catch: java.lang.Throwable -> L6b
            if (r1 != 0) goto L18
            r0.close()     // Catch: java.lang.Exception -> Lb
            goto Lf
        Lb:
            r1 = move-exception
            r1.printStackTrace()
        Lf:
            r0.close()     // Catch: java.lang.Exception -> L13
            goto L17
        L13:
            r0 = move-exception
            r0.printStackTrace()
        L17:
            return
        L18:
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L6b
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L6b
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L6b
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L6b
            java.util.Properties r2 = new java.util.Properties     // Catch: java.lang.Throwable -> L64
            r2.<init>()     // Catch: java.lang.Throwable -> L64
            r2.load(r3)     // Catch: java.lang.Throwable -> L64
            java.lang.String r4 = "setting_forceUseSystemWebview"
            boolean r5 = r7.f46580a     // Catch: java.lang.Throwable -> L64
            java.lang.String r5 = java.lang.Boolean.toString(r5)     // Catch: java.lang.Throwable -> L64
            r2.setProperty(r4, r5)     // Catch: java.lang.Throwable -> L64
            java.lang.String r4 = "result_systemWebviewForceUsed"
            boolean r5 = r7.f46583d     // Catch: java.lang.Throwable -> L64
            java.lang.String r5 = java.lang.Boolean.toString(r5)     // Catch: java.lang.Throwable -> L64
            r2.setProperty(r4, r5)     // Catch: java.lang.Throwable -> L64
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L64
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L64
            java.io.BufferedOutputStream r1 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L64
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L64
            r2.store(r1, r0)     // Catch: java.lang.Throwable -> L5e
            r3.close()     // Catch: java.lang.Exception -> L51
            goto L55
        L51:
            r0 = move-exception
            r0.printStackTrace()
        L55:
            r1.close()     // Catch: java.lang.Exception -> L7c
            goto L80
        L59:
            r0 = move-exception
            r6 = r1
            r1 = r0
            r0 = r6
            goto L84
        L5e:
            r0 = move-exception
            r2 = r1
            r1 = r0
            goto L66
        L62:
            r1 = move-exception
            goto L84
        L64:
            r1 = move-exception
            r2 = r0
        L66:
            r0 = r3
            goto L6d
        L68:
            r1 = move-exception
            r3 = r0
            goto L84
        L6b:
            r1 = move-exception
            r2 = r0
        L6d:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L81
            r0.close()     // Catch: java.lang.Exception -> L74
            goto L78
        L74:
            r0 = move-exception
            r0.printStackTrace()
        L78:
            r2.close()     // Catch: java.lang.Exception -> L7c
            goto L80
        L7c:
            r0 = move-exception
            r0.printStackTrace()
        L80:
            return
        L81:
            r1 = move-exception
            r3 = r0
            r0 = r2
        L84:
            r3.close()     // Catch: java.lang.Exception -> L88
            goto L8c
        L88:
            r2 = move-exception
            r2.printStackTrace()
        L8c:
            r0.close()     // Catch: java.lang.Exception -> L90
            goto L94
        L90:
            r0 = move-exception
            r0.printStackTrace()
        L94:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.C13297n.m26463c():void");
    }
}
