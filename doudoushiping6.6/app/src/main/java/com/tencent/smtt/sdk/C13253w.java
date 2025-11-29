package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.nio.channels.FileLock;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.smtt.sdk.w */
/* loaded from: classes3.dex */
public class C13253w {

    /* renamed from: a */
    private static C13253w f46402a;

    /* renamed from: e */
    private static FileLock f46403e;

    /* renamed from: b */
    private C13254x f46404b;

    /* renamed from: c */
    private boolean f46405c;

    /* renamed from: d */
    private boolean f46406d;

    private C13253w() {
    }

    /* renamed from: a */
    public static C13253w m26727a() {
        if (f46402a == null) {
            synchronized (C13253w.class) {
                if (f46402a == null) {
                    f46402a = new C13253w();
                }
            }
        }
        return f46402a;
    }

    /* renamed from: a */
    public C13254x m26725a(boolean z) {
        return z ? this.f46404b : m26722c();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x009a A[Catch: all -> 0x01c5, TRY_LEAVE, TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x0023, B:8:0x0027, B:9:0x0032, B:11:0x003e, B:12:0x0060, B:14:0x0063, B:16:0x0067, B:17:0x0076, B:19:0x007e, B:21:0x009a, B:34:0x010d, B:36:0x0119, B:37:0x0139, B:38:0x013e, B:39:0x015f, B:41:0x0165, B:42:0x0181, B:43:0x0185, B:44:0x01a2, B:46:0x01be, B:47:0x01c1, B:25:0x00ab, B:27:0x00b1, B:28:0x00bd, B:30:0x00c1, B:31:0x00f0, B:33:0x00f4), top: B:54:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01a2 A[Catch: all -> 0x01c5, TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x0023, B:8:0x0027, B:9:0x0032, B:11:0x003e, B:12:0x0060, B:14:0x0063, B:16:0x0067, B:17:0x0076, B:19:0x007e, B:21:0x009a, B:34:0x010d, B:36:0x0119, B:37:0x0139, B:38:0x013e, B:39:0x015f, B:41:0x0165, B:42:0x0181, B:43:0x0185, B:44:0x01a2, B:46:0x01be, B:47:0x01c1, B:25:0x00ab, B:27:0x00b1, B:28:0x00bd, B:30:0x00c1, B:31:0x00f0, B:33:0x00f4), top: B:54:0x0001 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void m26726a(android.content.Context r11) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C13253w.m26726a(android.content.Context):void");
    }

    /* renamed from: b */
    public FileLock m26723b(Context context) {
        String str;
        String str2;
        TbsLog.m26595i("X5CoreEngine", "tryTbsCoreLoadFileLock ##");
        FileLock fileLock = f46403e;
        if (fileLock != null) {
            return fileLock;
        }
        synchronized (C13253w.class) {
            if (f46403e == null) {
                f46403e = FileUtil.m26605e(context);
                if (f46403e == null) {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock failed!";
                } else {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock succeeded: " + f46403e;
                }
                TbsLog.m26595i(str, str2);
            }
        }
        return f46403e;
    }

    /* renamed from: b */
    public boolean m26724b() {
        if (QbSdk.f45831a) {
            return false;
        }
        return this.f46405c;
    }

    /* renamed from: c */
    public C13254x m26722c() {
        if (QbSdk.f45831a) {
            return null;
        }
        return this.f46404b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m26721d() {
        return this.f46406d;
    }
}
