package cn.jpush.android.service;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.thirdpush.huawei.HWPushHelper;
import cn.jpush.android.thirdpush.huawei.HWPushManager;
import com.huawei.hms.push.HmsMessageService;
import com.huawei.hms.push.RemoteMessage;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes.dex */
public class PluginHuaweiPlatformsService extends HmsMessageService {
    private static final String TAG = "PluginHuaweiPlatformsService";
    private static WeakReference<Context> gContext;

    public void setContext(Context context) {
        if (gContext == null) {
            gContext = new WeakReference<>(context);
        }
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onNewToken(String str) {
        super.onNewToken(str);
        Logger.m18391ii(TAG, "onNewToken:" + str);
        WeakReference<Context> weakReference = gContext;
        HWPushHelper.m17839a((weakReference == null || weakReference.get() == null) ? this : gContext.get(), str);
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onMessageReceived(RemoteMessage bVar) {
        super.onMessageReceived(bVar);
        try {
            Logger.m18397dd(TAG, "onMessageReceived:" + bVar);
            if (bVar == null) {
                Logger.m18397dd(TAG, "remoteMessage was null");
                return;
            }
            Context context = (gContext == null || gContext.get() == null) ? this : gContext.get();
            if (bVar.m8194a() != null) {
                Map<String, String> a = bVar.m8194a();
                if (a == null || a.isEmpty()) {
                    Logger.m18398d(TAG, "data is null");
                }
                Bundle bundle = new Bundle();
                for (Map.Entry<String, String> entry : a.entrySet()) {
                    bundle.putString(entry.getKey(), entry.getValue());
                }
                bundle.putByte("platform", (byte) 2);
                HWPushManager.sendActionByJCore(context, bundle, JThirdPlatFormInterface.ACTION_PLUGIN_PALTFORM_ON_MESSAGING);
            }
            RemoteMessage.C3425a b = bVar.m8190b();
            if (b == null) {
                Logger.m18397dd(TAG, "remoteMessage notification was null");
            } else if (TextUtils.isEmpty(b.m8183a())) {
                Logger.m18397dd(TAG, "notification intentUri is empty");
            } else {
                HWPushHelper.m17840a(context, b, JThirdPlatFormInterface.ACTION_NOTIFICATION_UN_SHOW);
            }
        } catch (Throwable th) {
            Logger.m18388w(TAG, "[onMessageReceived] error." + th.getMessage());
        }
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onMessageSent(String str) {
        super.onMessageSent(str);
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onSendError(String str, Exception exc) {
        super.onSendError(str, exc);
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onDeletedMessages() {
        super.onDeletedMessages();
    }
}
