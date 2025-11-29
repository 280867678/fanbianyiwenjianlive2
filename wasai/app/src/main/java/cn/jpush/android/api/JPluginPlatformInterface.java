package cn.jpush.android.api;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.thirdpush.huawei.HWPushHelper;
import cn.jpush.android.thirdpush.huawei.PluginHuaweiPushInterface;

/* loaded from: classes.dex */
public class JPluginPlatformInterface {
    public static final int JPLUGIN_REQUEST_CODE = 10001;
    private static final String TAG = "JPluginPlatformInterface";
    private PluginHuaweiPushInterface pHuaweiPushInterface;

    public void onActivityResult(Activity activity, int i, int i2, Intent intent) {
    }

    public JPluginPlatformInterface(Context context) {
        try {
            if (HWPushHelper.m17841a(context)) {
                this.pHuaweiPushInterface = new PluginHuaweiPushInterface(context);
            }
        } catch (Throwable th) {
            Logger.m18387ww(TAG, "new JPluginPlatformInterface failed:" + th);
        }
    }

    public void onStart(Activity activity) {
        PluginHuaweiPushInterface cVar = this.pHuaweiPushInterface;
        if (cVar != null) {
            cVar.m17826a(activity);
        }
    }

    public void onStop(Activity activity) {
        PluginHuaweiPushInterface cVar = this.pHuaweiPushInterface;
        if (cVar != null) {
            cVar.m17825b(activity);
        }
    }
}
