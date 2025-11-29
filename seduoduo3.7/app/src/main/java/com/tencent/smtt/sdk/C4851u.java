package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.nio.channels.FileLock;

/* renamed from: com.tencent.smtt.sdk.u */
/* loaded from: classes2.dex */
public class C4851u {

    /* renamed from: a */
    public static C4851u f33627a;

    /* renamed from: e */
    public static FileLock f33628e;

    /* renamed from: b */
    public C4865v f33629b;

    /* renamed from: c */
    public boolean f33630c;

    /* renamed from: d */
    public boolean f33631d;

    /* renamed from: a */
    public static C4851u m7803a() {
        if (f33627a == null) {
            synchronized (C4851u.class) {
                if (f33627a == null) {
                    f33627a = new C4851u();
                }
            }
        }
        return f33627a;
    }

    /* renamed from: a */
    public C4865v m7801a(boolean z) {
        return z ? this.f33629b : m7798c();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x009a A[Catch: all -> 0x01c5, TRY_LEAVE, TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x0023, B:8:0x0027, B:9:0x0032, B:11:0x003e, B:12:0x0060, B:14:0x0063, B:16:0x0067, B:17:0x0076, B:19:0x007e, B:21:0x009a, B:34:0x010d, B:36:0x0119, B:37:0x0139, B:38:0x013e, B:39:0x015f, B:41:0x0165, B:42:0x0181, B:43:0x0185, B:44:0x01a2, B:46:0x01be, B:47:0x01c1, B:25:0x00ab, B:27:0x00b1, B:28:0x00bd, B:30:0x00c1, B:31:0x00f0, B:33:0x00f4), top: B:54:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01a2 A[Catch: all -> 0x01c5, TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x0023, B:8:0x0027, B:9:0x0032, B:11:0x003e, B:12:0x0060, B:14:0x0063, B:16:0x0067, B:17:0x0076, B:19:0x007e, B:21:0x009a, B:34:0x010d, B:36:0x0119, B:37:0x0139, B:38:0x013e, B:39:0x015f, B:41:0x0165, B:42:0x0181, B:43:0x0185, B:44:0x01a2, B:46:0x01be, B:47:0x01c1, B:25:0x00ab, B:27:0x00b1, B:28:0x00bd, B:30:0x00c1, B:31:0x00f0, B:33:0x00f4), top: B:54:0x0001 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void m7802a(android.content.Context r11) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C4851u.m7802a(android.content.Context):void");
    }

    /* renamed from: b */
    public FileLock m7799b(Context context) {
        String str;
        String str2;
        TbsLog.m7612i("X5CoreEngine", "tryTbsCoreLoadFileLock ##");
        FileLock fileLock = f33628e;
        if (fileLock != null) {
            return fileLock;
        }
        synchronized (C4851u.class) {
            if (f33628e == null) {
                f33628e = FileUtil.m7622e(context);
                if (f33628e == null) {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock failed!";
                } else {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock succeeded: " + f33628e;
                }
                TbsLog.m7612i(str, str2);
            }
        }
        return f33628e;
    }

    /* renamed from: b */
    public boolean m7800b() {
        if (QbSdk.f33194a) {
            return false;
        }
        return this.f33630c;
    }

    /* renamed from: c */
    public C4865v m7798c() {
        if (QbSdk.f33194a) {
            return null;
        }
        return this.f33629b;
    }

    /* renamed from: d */
    public boolean m7797d() {
        return this.f33631d;
    }
}
