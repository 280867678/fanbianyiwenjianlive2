package cn.jpush.android.service;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.thirdpush.xiaomi.XMPushHelper;
import cn.jpush.android.thirdpush.xiaomi.XMPushManager;
import com.xiaomi.mipush.sdk.AbstractC6266g;
import com.xiaomi.mipush.sdk.C6278n;
import com.xiaomi.mipush.sdk.C6279o;
import com.xiaomi.mipush.sdk.PushMessageReceiver;
import java.net.URLDecoder;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class PluginXiaomiPlatformsReceiver extends PushMessageReceiver {
    private static final String TAG = "XMPlatformsReceiver";

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public void onReceivePassThroughMessage(Context context, C6279o oVar) {
        Logger.m18397dd(TAG, "onReceivePassThroughMessage is called. " + oVar);
        if (oVar == null) {
            Logger.m18390v(TAG, "message is null");
            return;
        }
        String c = oVar.m2771c();
        if (c == null || c.isEmpty()) {
            Logger.m18398d(TAG, "data is null");
            return;
        }
        try {
            Bundle bundle = new Bundle();
            String decode = URLDecoder.decode(oVar.m2771c(), "UTF-8");
            JSONObject jSONObject = new JSONObject(decode);
            String optString = jSONObject.optString("JMessageExtra", "");
            Logger.m18398d(TAG, "content: " + decode + ", msgData: " + optString);
            if (!TextUtils.isEmpty(optString)) {
                bundle.putByte("platform", (byte) 1);
                bundle.putString("JMessageExtra", optString);
                bundle.putString("appId", jSONObject.optString("appId", ""));
                bundle.putString("senderId", jSONObject.optString("senderId", ""));
                XMPushManager.sendActionByJCore(context, bundle, JThirdPlatFormInterface.ACTION_PLUGIN_PALTFORM_ON_MESSAGING);
            }
        } catch (Throwable th) {
            Logger.m18388w(TAG, "parse content error: " + th.getMessage());
        }
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public void onNotificationMessageClicked(Context context, C6279o oVar) {
        Logger.m18397dd(TAG, "onNotificationMessageClicked is called. " + oVar);
        if (oVar == null) {
            Logger.m18390v(TAG, "message was null");
        } else {
            XMPushHelper.m17821a(context, oVar, JThirdPlatFormInterface.ACTION_NOTIFICATION_CLCKED);
        }
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public void onNotificationMessageArrived(Context context, C6279o oVar) {
        Logger.m18397dd(TAG, "onNotificationMessageArrived is called. " + oVar);
        if (oVar == null) {
            Logger.m18390v(TAG, "message was null");
        } else {
            XMPushHelper.m17821a(context, oVar, JThirdPlatFormInterface.ACTION_NOTIFICATION_ARRIVED);
        }
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public void onCommandResult(Context context, C6278n nVar) {
        Logger.m18397dd(TAG, "onCommandResult is called. " + nVar);
        if (nVar == null) {
            Logger.m18390v(TAG, "message was null");
            return;
        }
        try {
            if ("register".equals(nVar.m2790a())) {
                String str = null;
                if (nVar.m2784c() == 0) {
                    str = AbstractC6266g.m2816o(context);
                }
                Bundle bundle = new Bundle();
                bundle.putString(JThirdPlatFormInterface.KEY_TOKEN, str);
                bundle.putByte("platform", (byte) 1);
                XMPushManager.doAction(context, JThirdPlatFormInterface.ACTION_REGISTER_TOKEN, bundle);
            }
        } catch (Throwable th) {
            Logger.m18388w(TAG, "#unexcepted - action onCommandResult error:" + th);
        }
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public void onReceiveRegisterResult(Context context, C6278n nVar) {
        if (nVar == null) {
            return;
        }
        if (nVar.m2784c() == 0) {
            Logger.m18397dd(TAG, "xiao mi push register success");
            return;
        }
        Logger.m18394ee(TAG, "xiao mi push register failed - errorCode:" + nVar.m2784c() + ",reason:" + nVar.m2782d());
    }
}
