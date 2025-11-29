package com.umeng.commonsdk;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMModuleRegister;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.UMInternalConfig;
import com.umeng.commonsdk.internal.UMInternalData;
import com.umeng.commonsdk.statistics.common.ULog;

/* renamed from: com.umeng.commonsdk.a */
/* loaded from: classes.dex */
public class UMConfigureInternation {

    /* renamed from: a */
    private static boolean f3906a = false;

    /* renamed from: a */
    public static synchronized void m11013a(final Context context) {
        synchronized (UMConfigureInternation.class) {
            if (context != null) {
                try {
                    if (!f3906a) {
                        new Thread(new Runnable() { // from class: com.umeng.commonsdk.a.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    String currentProcessName = UMFrUtils.getCurrentProcessName(context);
                                    String packageName = context.getPackageName();
                                    if (!TextUtils.isEmpty(currentProcessName) && !TextUtils.isEmpty(packageName) && currentProcessName.equals(packageName) && UMEnvelopeBuild.isReadyBuild(context, UMLogDataProtocol.UMBusinessType.U_INTERNAL)) {
                                        Context context2 = context;
                                        UMWorkDispatch.sendEvent(context2, UMInternalConfig.f4074m, UMInternalData.m10932a(context2).m10933a(), null);
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                        }).start();
                        f3906a = true;
                    }
                } catch (Throwable th) {
                    ULog.m10331e(UMModuleRegister.INNER, "e is " + th.getMessage());
                }
            }
        }
    }
}
