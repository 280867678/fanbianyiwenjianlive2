package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.nio.channels.FileLock;

/* loaded from: classes2.dex */
public class w {

    /* renamed from: a  reason: collision with root package name */
    public static w f7222a;

    /* renamed from: e  reason: collision with root package name */
    public static FileLock f7223e;

    /* renamed from: b  reason: collision with root package name */
    public x f7224b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f7225c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f7226d;

    public static w a() {
        if (f7222a == null) {
            synchronized (w.class) {
                if (f7222a == null) {
                    f7222a = new w();
                }
            }
        }
        return f7222a;
    }

    public x a(boolean z) {
        return z ? this.f7224b : c();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x009a A[Catch: all -> 0x01c5, TRY_LEAVE, TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x0023, B:8:0x0027, B:13:0x0045, B:14:0x0060, B:16:0x0063, B:18:0x0067, B:19:0x0076, B:21:0x007e, B:23:0x009a, B:36:0x010d, B:38:0x0119, B:39:0x0139, B:40:0x013e, B:41:0x015f, B:43:0x0165, B:44:0x0181, B:45:0x0185, B:46:0x01a2, B:48:0x01be, B:49:0x01c1, B:27:0x00ab, B:29:0x00b1, B:30:0x00bd, B:32:0x00c1, B:33:0x00f0, B:35:0x00f4, B:9:0x0032, B:11:0x003e), top: B:56:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01a2 A[Catch: all -> 0x01c5, TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x0023, B:8:0x0027, B:13:0x0045, B:14:0x0060, B:16:0x0063, B:18:0x0067, B:19:0x0076, B:21:0x007e, B:23:0x009a, B:36:0x010d, B:38:0x0119, B:39:0x0139, B:40:0x013e, B:41:0x015f, B:43:0x0165, B:44:0x0181, B:45:0x0185, B:46:0x01a2, B:48:0x01be, B:49:0x01c1, B:27:0x00ab, B:29:0x00b1, B:30:0x00bd, B:32:0x00c1, B:33:0x00f0, B:35:0x00f4, B:9:0x0032, B:11:0x003e), top: B:56:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void a(android.content.Context r11) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.w.a(android.content.Context):void");
    }

    public FileLock b(Context context) {
        String str;
        String str2;
        TbsLog.i("X5CoreEngine", "tryTbsCoreLoadFileLock ##");
        FileLock fileLock = f7223e;
        if (fileLock != null) {
            return fileLock;
        }
        synchronized (w.class) {
            if (f7223e == null) {
                f7223e = FileUtil.e(context);
                if (f7223e == null) {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock failed!";
                } else {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock succeeded: " + f7223e;
                }
                TbsLog.i(str, str2);
            }
        }
        return f7223e;
    }

    public boolean b() {
        if (QbSdk.f6754a) {
            return false;
        }
        return this.f7225c;
    }

    public x c() {
        if (QbSdk.f6754a) {
            return null;
        }
        return this.f7224b;
    }

    public boolean d() {
        return this.f7226d;
    }
}
