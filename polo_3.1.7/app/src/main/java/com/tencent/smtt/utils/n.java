package com.tencent.smtt.utils;

import android.content.Context;
import com.tencent.smtt.sdk.QbSdk;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

/* loaded from: classes2.dex */
public class n {

    /* renamed from: e  reason: collision with root package name */
    public static n f7385e;

    /* renamed from: b  reason: collision with root package name */
    public Context f7387b;

    /* renamed from: c  reason: collision with root package name */
    public File f7388c = null;

    /* renamed from: a  reason: collision with root package name */
    public boolean f7386a = false;

    /* renamed from: d  reason: collision with root package name */
    public boolean f7389d = false;

    /* renamed from: f  reason: collision with root package name */
    public File f7390f = null;

    public n(Context context) {
        this.f7387b = null;
        this.f7387b = context.getApplicationContext();
        b();
    }

    public static synchronized n a() {
        n nVar;
        synchronized (n.class) {
            nVar = f7385e;
        }
        return nVar;
    }

    public static synchronized n a(Context context) {
        n nVar;
        synchronized (n.class) {
            if (f7385e == null) {
                f7385e = new n(context);
            }
            nVar = f7385e;
        }
        return nVar;
    }

    private File d() {
        try {
            if (this.f7388c == null) {
                this.f7388c = new File(QbSdk.getTbsFolderDir(this.f7387b), "core_private");
                if (this.f7388c == null || !this.f7388c.isDirectory()) {
                    return null;
                }
            }
            File file = new File(this.f7388c, "debug.conf");
            if (!file.exists()) {
                file.createNewFile();
            }
            return file;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public void a(boolean z) {
        this.f7389d = z;
        c();
    }

    public synchronized void b() {
        Throwable th;
        BufferedInputStream bufferedInputStream = null;
        try {
            if (this.f7390f == null) {
                this.f7390f = d();
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (this.f7390f != null) {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(this.f7390f));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                String property = properties.getProperty("setting_forceUseSystemWebview", "");
                if (!"".equals(property)) {
                    this.f7386a = Boolean.parseBoolean(property);
                }
            } catch (Throwable th3) {
                th = th3;
                th.printStackTrace();
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                    }
                }
            }
            try {
                bufferedInputStream.close();
            } catch (Exception e3) {
                e = e3;
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.BufferedInputStream, java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Properties] */
    /* JADX WARN: Unknown variable types count: 2 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0072 -> B:31:0x0075). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c() {
        /*
            r7 = this;
            r0 = 0
            java.io.File r1 = r7.d()     // Catch: all -> 0x0060
            if (r1 != 0) goto L_0x0018
            r0.close()     // Catch: Exception -> 0x000b
            goto L_0x000f
        L_0x000b:
            r1 = move-exception
            r1.printStackTrace()
        L_0x000f:
            r0.close()     // Catch: Exception -> 0x0013
            goto L_0x0017
        L_0x0013:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0017:
            return
        L_0x0018:
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: all -> 0x0060
            r2.<init>(r1)     // Catch: all -> 0x0060
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: all -> 0x0060
            r3.<init>(r2)     // Catch: all -> 0x0060
            java.util.Properties r2 = new java.util.Properties     // Catch: all -> 0x005e
            r2.<init>()     // Catch: all -> 0x005e
            r2.load(r3)     // Catch: all -> 0x005e
            java.lang.String r4 = "setting_forceUseSystemWebview"
            boolean r5 = r7.f7386a     // Catch: all -> 0x005e
            java.lang.String r5 = java.lang.Boolean.toString(r5)     // Catch: all -> 0x005e
            r2.setProperty(r4, r5)     // Catch: all -> 0x005e
            java.lang.String r4 = "result_systemWebviewForceUsed"
            boolean r5 = r7.f7389d     // Catch: all -> 0x005e
            java.lang.String r5 = java.lang.Boolean.toString(r5)     // Catch: all -> 0x005e
            r2.setProperty(r4, r5)     // Catch: all -> 0x005e
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: all -> 0x005e
            r4.<init>(r1)     // Catch: all -> 0x005e
            java.io.BufferedOutputStream r1 = new java.io.BufferedOutputStream     // Catch: all -> 0x005e
            r1.<init>(r4)     // Catch: all -> 0x005e
            r2.store(r1, r0)     // Catch: all -> 0x0059
            r3.close()     // Catch: Exception -> 0x0051
            goto L_0x0055
        L_0x0051:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0055:
            r1.close()     // Catch: Exception -> 0x0071
            goto L_0x0075
        L_0x0059:
            r0 = move-exception
            r6 = r1
            r1 = r0
            r0 = r6
            goto L_0x0062
        L_0x005e:
            r1 = move-exception
            goto L_0x0062
        L_0x0060:
            r1 = move-exception
            r3 = r0
        L_0x0062:
            r1.printStackTrace()     // Catch: all -> 0x0076
            r3.close()     // Catch: Exception -> 0x0069
            goto L_0x006d
        L_0x0069:
            r1 = move-exception
            r1.printStackTrace()
        L_0x006d:
            r0.close()     // Catch: Exception -> 0x0071
            goto L_0x0075
        L_0x0071:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0075:
            return
        L_0x0076:
            r1 = move-exception
            r3.close()     // Catch: Exception -> 0x007b
            goto L_0x007f
        L_0x007b:
            r2 = move-exception
            r2.printStackTrace()
        L_0x007f:
            r0.close()     // Catch: Exception -> 0x0083
            goto L_0x0087
        L_0x0083:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0087:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.n.c():void");
    }
}
