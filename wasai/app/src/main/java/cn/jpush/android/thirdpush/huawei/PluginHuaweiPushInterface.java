package cn.jpush.android.thirdpush.huawei;

import android.app.Activity;
import android.content.Context;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import com.huawei.agconnect.p300a.AbstractC3177a;
import com.huawei.hms.aaid.HmsInstanceId;

/* renamed from: cn.jpush.android.thirdpush.huawei.c */
/* loaded from: classes.dex */
public class PluginHuaweiPushInterface {

    /* renamed from: a */
    protected Activity f7112a;

    /* renamed from: b */
    private boolean f7113b;

    public PluginHuaweiPushInterface(Context context) {
        if (context == null) {
            Logger.m18387ww("PluginHuaweiPushInterface", "context was null");
        } else {
            this.f7113b = HWPushHelper.m17841a(context);
        }
    }

    /* renamed from: a */
    public void m17826a(Activity activity) {
        Logger.m18392i("PluginHuaweiPushInterface", "onStart mActivity:" + this.f7112a + ",activity:" + activity);
        if (activity == null) {
            Logger.m18387ww("PluginHuaweiPushInterface", "activity was null");
            return;
        }
        try {
            if (this.f7113b) {
                this.f7112a = activity;
                m17827a();
            }
        } catch (Throwable th) {
            Logger.m18396e("PluginHuaweiPushInterface", "onStart - error:" + th);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [cn.jpush.android.thirdpush.huawei.c$2] */
    /* renamed from: a */
    private void m17827a() {
        if (this.f7112a == null) {
            Logger.m18398d("PluginHuaweiPushInterface", "[getToken] mActivity is null");
        } else if (JCoreHelper.getJCoreSDKVersionInt() < 238 || JCoreHelper.getJPushSDKVersionInt() < 366) {
            new Thread() { // from class: cn.jpush.android.thirdpush.huawei.c.2
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        String a = AbstractC3177a.m9483a(PluginHuaweiPushInterface.this.f7112a).mo9478a("client/app_id");
                        Logger.m18392i("PluginHuaweiPushInterface", "get appId:" + a);
                        String a2 = HmsInstanceId.m9328a(PluginHuaweiPushInterface.this.f7112a).m9327a(a, "HCM");
                        Logger.m18392i("PluginHuaweiPushInterface", "get token:" + a2);
                    } catch (Throwable th) {
                        Logger.m18396e("PluginHuaweiPushInterface", "get token failed, " + th);
                    }
                }
            }.start();
        } else {
            try {
                JCoreHelper.futureExecutor(this.f7112a.getApplicationContext(), new JRunnable("HW#getToken") { // from class: cn.jpush.android.thirdpush.huawei.c.1
                    @Override // cn.jpush.android.thirdpush.huawei.JRunnable
                    /* renamed from: a */
                    public void mo17824a() {
                        try {
                            String a = AbstractC3177a.m9483a(PluginHuaweiPushInterface.this.f7112a).mo9478a("client/app_id");
                            Logger.m18392i("PluginHuaweiPushInterface", "get appId:" + a);
                            String a2 = HmsInstanceId.m9328a(PluginHuaweiPushInterface.this.f7112a).m9327a(a, "HCM");
                            Logger.m18392i("PluginHuaweiPushInterface", "get token:" + a2);
                        } catch (Throwable th) {
                            Logger.m18396e("PluginHuaweiPushInterface", "get token failed, " + th);
                        }
                    }
                });
            } catch (Throwable th) {
                Logger.m18388w("PluginHuaweiPushInterface", "futureExecutor get token failed. " + th.getMessage());
            }
        }
    }

    /* renamed from: b */
    public void m17825b(Activity activity) {
        Logger.m18392i("PluginHuaweiPushInterface", "onStop mActivity:" + this.f7112a + ",activity:" + activity);
        if (activity == null) {
            Logger.m18387ww("PluginHuaweiPushInterface", "activity was null");
        }
        this.f7112a = null;
    }
}
