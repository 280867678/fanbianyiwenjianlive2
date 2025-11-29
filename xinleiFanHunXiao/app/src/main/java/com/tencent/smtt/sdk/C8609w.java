package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.nio.channels.FileLock;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.smtt.sdk.w */
/* loaded from: classes12.dex */
public class C8609w {

    /* renamed from: a */
    private static C8609w f3947a;

    /* renamed from: e */
    private static FileLock f3948e;

    /* renamed from: b */
    private C8610x f3949b;

    /* renamed from: c */
    private boolean f3950c;

    /* renamed from: d */
    private boolean f3951d;

    private C8609w() {
    }

    /* renamed from: a */
    public static C8609w m653a() {
        if (f3947a == null) {
            synchronized (C8609w.class) {
                if (f3947a == null) {
                    f3947a = new C8609w();
                }
            }
        }
        return f3947a;
    }

    /* renamed from: a */
    public C8610x m651a(boolean z) {
        return z ? this.f3949b : m648c();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x009a A[Catch: all -> 0x01c5, TRY_LEAVE, TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x0023, B:8:0x0027, B:13:0x0045, B:14:0x0060, B:16:0x0063, B:18:0x0067, B:19:0x0076, B:21:0x007e, B:23:0x009a, B:36:0x010d, B:38:0x0119, B:39:0x0139, B:40:0x013e, B:41:0x015f, B:43:0x0165, B:44:0x0181, B:45:0x0185, B:46:0x01a2, B:48:0x01be, B:49:0x01c1, B:27:0x00ab, B:29:0x00b1, B:30:0x00bd, B:32:0x00c1, B:33:0x00f0, B:35:0x00f4, B:9:0x0032, B:11:0x003e), top: B:56:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01a2 A[Catch: all -> 0x01c5, TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x0023, B:8:0x0027, B:13:0x0045, B:14:0x0060, B:16:0x0063, B:18:0x0067, B:19:0x0076, B:21:0x007e, B:23:0x009a, B:36:0x010d, B:38:0x0119, B:39:0x0139, B:40:0x013e, B:41:0x015f, B:43:0x0165, B:44:0x0181, B:45:0x0185, B:46:0x01a2, B:48:0x01be, B:49:0x01c1, B:27:0x00ab, B:29:0x00b1, B:30:0x00bd, B:32:0x00c1, B:33:0x00f0, B:35:0x00f4, B:9:0x0032, B:11:0x003e), top: B:56:0x0001 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void m652a(android.content.Context r11) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C8609w.m652a(android.content.Context):void");
    }

    /* renamed from: b */
    public FileLock m649b(Context context) {
        String str;
        String str2;
        TbsLog.m521i("X5CoreEngine", "tryTbsCoreLoadFileLock ##");
        FileLock fileLock = f3948e;
        if (fileLock != null) {
            return fileLock;
        }
        synchronized (C8609w.class) {
            if (f3948e == null) {
                f3948e = FileUtil.m531e(context);
                if (f3948e == null) {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock failed!";
                } else {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock succeeded: " + f3948e;
                }
                TbsLog.m521i(str, str2);
            }
        }
        return f3948e;
    }

    /* renamed from: b */
    public boolean m650b() {
        if (QbSdk.f3376a) {
            return false;
        }
        return this.f3950c;
    }

    /* renamed from: c */
    public C8610x m648c() {
        if (QbSdk.f3376a) {
            return null;
        }
        return this.f3949b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m647d() {
        return this.f3951d;
    }
}
