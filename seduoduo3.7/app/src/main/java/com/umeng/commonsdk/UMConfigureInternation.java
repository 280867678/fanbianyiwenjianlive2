package com.umeng.commonsdk;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.UMInternalData;
import com.umeng.commonsdk.statistics.common.ULog;

/* renamed from: com.umeng.commonsdk.a */
/* loaded from: classes2.dex */
public class UMConfigureInternation {

    /* renamed from: a */
    public static boolean f34301a;

    /* renamed from: a */
    public static synchronized void m7132a(final Context context) {
        synchronized (UMConfigureInternation.class) {
            if (context != null) {
                try {
                    if (!f34301a) {
                        new Thread(new Runnable() { // from class: com.umeng.commonsdk.a.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    String b = UMFrUtils.m7088b(context);
                                    String packageName = context.getPackageName();
                                    if (!TextUtils.isEmpty(b) && !TextUtils.isEmpty(packageName) && b.equals(packageName) && UMEnvelopeBuild.m7101a(context, UMLogDataProtocol.UMBusinessType.U_INTERNAL)) {
                                        UMWorkDispatch.m7065a(context, 32777, UMInternalData.m7021a(context).m7022a(), null);
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                        }).start();
                        f34301a = true;
                    }
                } catch (Throwable th) {
                    ULog.m6605a("internal", "e is " + th.getMessage());
                }
            }
        }
    }
}
