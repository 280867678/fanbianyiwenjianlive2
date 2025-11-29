package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.nio.channels.FileLock;

/* renamed from: com.tencent.smtt.sdk.w */
/* loaded from: classes2.dex */
public class C3777w {

    /* renamed from: a */
    public static C3777w f11350a;

    /* renamed from: e */
    public static FileLock f11351e;

    /* renamed from: b */
    public C3778x f11352b;

    /* renamed from: c */
    public boolean f11353c;

    /* renamed from: d */
    public boolean f11354d;

    /* renamed from: a */
    public static C3777w m11466a() {
        if (f11350a == null) {
            synchronized (C3777w.class) {
                if (f11350a == null) {
                    f11350a = new C3777w();
                }
            }
        }
        return f11350a;
    }

    /* renamed from: a */
    public C3778x m11464a(boolean z) {
        return z ? this.f11352b : m11461c();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x009a A[Catch: all -> 0x01c5, TRY_LEAVE, TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x0023, B:8:0x0027, B:13:0x0045, B:14:0x0060, B:16:0x0063, B:18:0x0067, B:19:0x0076, B:21:0x007e, B:23:0x009a, B:36:0x010d, B:38:0x0119, B:39:0x0139, B:40:0x013e, B:41:0x015f, B:43:0x0165, B:44:0x0181, B:45:0x0185, B:46:0x01a2, B:48:0x01be, B:49:0x01c1, B:27:0x00ab, B:29:0x00b1, B:30:0x00bd, B:32:0x00c1, B:33:0x00f0, B:35:0x00f4, B:9:0x0032, B:11:0x003e), top: B:56:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01a2 A[Catch: all -> 0x01c5, TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x0023, B:8:0x0027, B:13:0x0045, B:14:0x0060, B:16:0x0063, B:18:0x0067, B:19:0x0076, B:21:0x007e, B:23:0x009a, B:36:0x010d, B:38:0x0119, B:39:0x0139, B:40:0x013e, B:41:0x015f, B:43:0x0165, B:44:0x0181, B:45:0x0185, B:46:0x01a2, B:48:0x01be, B:49:0x01c1, B:27:0x00ab, B:29:0x00b1, B:30:0x00bd, B:32:0x00c1, B:33:0x00f0, B:35:0x00f4, B:9:0x0032, B:11:0x003e), top: B:56:0x0001 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void m11465a(android.content.Context r11) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C3777w.m11465a(android.content.Context):void");
    }

    /* renamed from: b */
    public FileLock m11462b(Context context) {
        String str;
        String str2;
        TbsLog.m11334i("X5CoreEngine", "tryTbsCoreLoadFileLock ##");
        FileLock fileLock = f11351e;
        if (fileLock != null) {
            return fileLock;
        }
        synchronized (C3777w.class) {
            if (f11351e == null) {
                f11351e = FileUtil.m11344e(context);
                if (f11351e == null) {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock failed!";
                } else {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock succeeded: " + f11351e;
                }
                TbsLog.m11334i(str, str2);
            }
        }
        return f11351e;
    }

    /* renamed from: b */
    public boolean m11463b() {
        if (QbSdk.f10779a) {
            return false;
        }
        return this.f11353c;
    }

    /* renamed from: c */
    public C3778x m11461c() {
        if (QbSdk.f10779a) {
            return null;
        }
        return this.f11352b;
    }

    /* renamed from: d */
    public boolean m11460d() {
        return this.f11354d;
    }
}
