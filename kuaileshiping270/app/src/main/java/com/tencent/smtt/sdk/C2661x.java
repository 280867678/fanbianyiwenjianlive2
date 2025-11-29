package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.nio.channels.FileLock;

/* renamed from: com.tencent.smtt.sdk.x */
/* loaded from: classes4.dex */
public class C2661x {

    /* renamed from: a */
    public static C2661x f1923a;

    /* renamed from: e */
    public static FileLock f1924e;

    /* renamed from: b */
    public C2662y f1925b;

    /* renamed from: c */
    public boolean f1926c;

    /* renamed from: d */
    public boolean f1927d;

    /* renamed from: a */
    public static C2661x m354a() {
        if (f1923a == null) {
            synchronized (C2661x.class) {
                if (f1923a == null) {
                    f1923a = new C2661x();
                }
            }
        }
        return f1923a;
    }

    /* renamed from: a */
    public C2662y m352a(boolean z) {
        return z ? this.f1925b : m349c();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00be A[Catch: all -> 0x0284, TRY_LEAVE, TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x002c, B:8:0x0030, B:13:0x0051, B:14:0x006c, B:16:0x006f, B:18:0x0073, B:19:0x0082, B:21:0x008c, B:23:0x00be, B:36:0x0137, B:38:0x0143, B:39:0x0183, B:40:0x01c2, B:42:0x01c8, B:43:0x0207, B:44:0x0218, B:46:0x023b, B:47:0x0241, B:49:0x025d, B:50:0x0260, B:52:0x0266, B:53:0x0280, B:27:0x00cf, B:29:0x00d5, B:30:0x00e1, B:32:0x00e5, B:33:0x0114, B:35:0x0118, B:9:0x0042, B:11:0x004a), top: B:60:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0241 A[Catch: all -> 0x0284, TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x002c, B:8:0x0030, B:13:0x0051, B:14:0x006c, B:16:0x006f, B:18:0x0073, B:19:0x0082, B:21:0x008c, B:23:0x00be, B:36:0x0137, B:38:0x0143, B:39:0x0183, B:40:0x01c2, B:42:0x01c8, B:43:0x0207, B:44:0x0218, B:46:0x023b, B:47:0x0241, B:49:0x025d, B:50:0x0260, B:52:0x0266, B:53:0x0280, B:27:0x00cf, B:29:0x00d5, B:30:0x00e1, B:32:0x00e5, B:33:0x0114, B:35:0x0118, B:9:0x0042, B:11:0x004a), top: B:60:0x0001 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void m353a(android.content.Context r12) {
        /*
            Method dump skipped, instructions count: 647
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C2661x.m353a(android.content.Context):void");
    }

    /* renamed from: b */
    public FileLock m350b(Context context) {
        String str;
        String str2;
        TbsLog.m215i("X5CoreEngine", "tryTbsCoreLoadFileLock ##");
        FileLock fileLock = f1924e;
        if (fileLock != null) {
            return fileLock;
        }
        synchronized (C2661x.class) {
            if (f1924e == null) {
                FileLock e = FileUtil.m227e(context);
                f1924e = e;
                if (e == null) {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock failed!";
                } else {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock succeeded: " + f1924e;
                }
                TbsLog.m215i(str, str2);
            }
        }
        return f1924e;
    }

    /* renamed from: b */
    public boolean m351b() {
        if (QbSdk.f1334a) {
            return false;
        }
        return this.f1926c;
    }

    /* renamed from: c */
    public C2662y m349c() {
        if (QbSdk.f1334a) {
            return null;
        }
        return this.f1925b;
    }

    /* renamed from: d */
    public boolean m348d() {
        return this.f1927d;
    }
}
