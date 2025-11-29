package com.tencent.smtt.sdk;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* renamed from: com.tencent.smtt.sdk.g */
/* loaded from: classes4.dex */
public class C2608g {

    /* renamed from: a */
    public static int f1699a = 0;

    /* renamed from: b */
    public static boolean f1700b = false;

    /* renamed from: e */
    public static C2608g f1701e = null;

    /* renamed from: h */
    public static int f1702h = 0;

    /* renamed from: i */
    public static int f1703i = 3;

    /* renamed from: k */
    public static String f1704k;

    /* renamed from: c */
    public C2659v f1705c = null;

    /* renamed from: d */
    public C2659v f1706d = null;

    /* renamed from: f */
    public boolean f1707f = false;

    /* renamed from: g */
    public boolean f1708g = false;

    /* renamed from: j */
    public File f1709j = null;

    /* renamed from: a */
    public static C2608g m657a(boolean z) {
        if (f1701e == null && z) {
            synchronized (C2608g.class) {
                if (f1701e == null) {
                    f1701e = new C2608g();
                }
            }
        }
        return f1701e;
    }

    /* renamed from: a */
    public static void m660a(int i) {
        f1702h = i;
    }

    /* renamed from: b */
    private void m655b(int i) {
        String valueOf = String.valueOf(i);
        Properties properties = new Properties();
        properties.setProperty(f1704k, valueOf);
        try {
            properties.store(new FileOutputStream(new File(this.f1709j, "count.prop")), (String) null);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: d */
    public static int m652d() {
        return f1702h;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0054: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:23:0x0054 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int m647i() {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            java.io.File r3 = r6.f1709j     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            java.lang.String r4 = "count.prop"
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            boolean r3 = r2.exists()     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            if (r3 != 0) goto L12
            return r0
        L12:
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            java.io.BufferedInputStream r2 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            java.util.Properties r1 = new java.util.Properties     // Catch: java.lang.Exception -> L3d java.lang.Throwable -> L53
            r1.<init>()     // Catch: java.lang.Exception -> L3d java.lang.Throwable -> L53
            r1.load(r2)     // Catch: java.lang.Exception -> L3d java.lang.Throwable -> L53
            java.lang.String r3 = com.tencent.smtt.sdk.C2608g.f1704k     // Catch: java.lang.Exception -> L3d java.lang.Throwable -> L53
            java.lang.String r4 = "1"
            java.lang.String r1 = r1.getProperty(r3, r4)     // Catch: java.lang.Exception -> L3d java.lang.Throwable -> L53
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Exception -> L3d java.lang.Throwable -> L53
            int r0 = r1.intValue()     // Catch: java.lang.Exception -> L3d java.lang.Throwable -> L53
            r2.close()     // Catch: java.io.IOException -> L38
            goto L3c
        L38:
            r1 = move-exception
            r1.printStackTrace()
        L3c:
            return r0
        L3d:
            r1 = move-exception
            goto L45
        L3f:
            r0 = move-exception
            goto L55
        L41:
            r2 = move-exception
            r5 = r2
            r2 = r1
            r1 = r5
        L45:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L53
            if (r2 == 0) goto L52
            r2.close()     // Catch: java.io.IOException -> L4e
            goto L52
        L4e:
            r1 = move-exception
            r1.printStackTrace()
        L52:
            return r0
        L53:
            r0 = move-exception
            r1 = r2
        L55:
            if (r1 == 0) goto L5f
            r1.close()     // Catch: java.io.IOException -> L5b
            goto L5f
        L5b:
            r1 = move-exception
            r1.printStackTrace()
        L5f:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C2608g.m647i():int");
    }

    /* renamed from: a */
    public C2659v m661a() {
        if (this.f1707f) {
            return this.f1705c;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0117 A[Catch: all -> 0x0186, TryCatch #1 {, blocks: (B:3:0x0001, B:7:0x0038, B:16:0x0070, B:18:0x00a5, B:22:0x00ab, B:64:0x01bd, B:66:0x01f0, B:69:0x01f5, B:70:0x0207, B:23:0x00b2, B:25:0x00b8, B:27:0x00d4, B:29:0x00eb, B:32:0x00f4, B:35:0x00fd, B:37:0x010b, B:43:0x0117, B:46:0x0120, B:51:0x012b, B:52:0x0134, B:54:0x0137, B:55:0x013a, B:57:0x0140, B:58:0x0145, B:59:0x0149, B:61:0x0164, B:62:0x0173, B:63:0x0182), top: B:75:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0120 A[Catch: all -> 0x0186, TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:7:0x0038, B:16:0x0070, B:18:0x00a5, B:22:0x00ab, B:64:0x01bd, B:66:0x01f0, B:69:0x01f5, B:70:0x0207, B:23:0x00b2, B:25:0x00b8, B:27:0x00d4, B:29:0x00eb, B:32:0x00f4, B:35:0x00fd, B:37:0x010b, B:43:0x0117, B:46:0x0120, B:51:0x012b, B:52:0x0134, B:54:0x0137, B:55:0x013a, B:57:0x0140, B:58:0x0145, B:59:0x0149, B:61:0x0164, B:62:0x0173, B:63:0x0182), top: B:75:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0129  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void m659a(android.content.Context r13, boolean r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 539
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C2608g.m659a(android.content.Context, boolean, boolean):void");
    }

    /* renamed from: a */
    public void m658a(String str) {
        f1704k = str;
    }

    /* renamed from: b */
    public boolean m656b() {
        return this.f1707f;
    }

    /* renamed from: b */
    public boolean m654b(boolean z) {
        f1700b = z;
        return z;
    }

    /* renamed from: c */
    public C2659v m653c() {
        return this.f1705c;
    }

    /* renamed from: e */
    public String m651e() {
        C2659v vVar = this.f1705c;
        return (vVar == null || QbSdk.f1334a) ? "system webview get nothing..." : vVar.m366a();
    }

    /* renamed from: f */
    public boolean m650f() {
        if (f1700b) {
            if (f1704k == null) {
                return false;
            }
            int i = m647i();
            if (i == 0) {
                m655b(1);
            } else {
                int i2 = i + 1;
                if (i2 > f1703i) {
                    return false;
                }
                m655b(i2);
            }
        }
        return f1700b;
    }

    /* renamed from: g */
    public boolean m649g() {
        return this.f1708g;
    }

    /* renamed from: h */
    public boolean m648h() {
        return QbSdk.useSoftWare();
    }
}
