package com.alipay.share.sdk.openapi.channel;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.alipay.share.sdk.Constant;
import com.android.dingtalk.share.ddsharemodule.ShareConstant;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class APMessage {
    private static final String TAG = "APSDK.APMessage";

    /* loaded from: classes2.dex */
    public interface CallBack {
        void handleMessage(Intent intent);
    }

    public static boolean send(Context context, String str, String str2, String str3, Bundle bundle) {
        String str4 = String.valueOf(str) + ".permission.MM_MESSAGE";
        Intent intent = new Intent(str2);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        String packageName = context.getPackageName();
        intent.putExtra(Constant.EXTRA_MESSAGE_SDK_VERSION, Constant.SDK_VERSION);
        intent.putExtra(Constant.EXTRA_MESSAGE_APP_PACKAGE_NAME, packageName);
        intent.putExtra(Constant.EXTRA_MESSAGE_CONTENT, str3);
        intent.putExtra(Constant.EXTRA_MESSAGE_CHECK_SUM, MMessageUtil.checkSum(str3, packageName));
        context.sendBroadcast(intent, str4);
        Log.d(TAG, "send ap message, intent=" + intent + ", perm=" + str4);
        return true;
    }

    public static void send(Context context, String str, String str2) {
        send(context, str, ShareConstant.ACTION_MESSAGE, str2);
    }

    public static void send(Context context, String str, String str2, String str3) {
        send(context, str, str2, str3, null);
    }

    /* loaded from: classes2.dex */
    public static final class Receiver extends BroadcastReceiver {
        public static final Map<String, CallBack> callbacks = new HashMap();
        private final CallBack callBack;

        public Receiver() {
            this(null);
        }

        public Receiver(CallBack callBack) {
            this.callBack = callBack;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Log.d(APMessage.TAG, "receive intent=" + intent);
            CallBack callBack = this.callBack;
            if (callBack != null) {
                callBack.handleMessage(intent);
                Log.d(APMessage.TAG, "mm message self-handled");
                return;
            }
            CallBack callBack2 = callbacks.get(intent.getAction());
            if (callBack2 != null) {
                callBack2.handleMessage(intent);
                Log.d(APMessage.TAG, "mm message handled");
            }
        }

        public static void registerCallBack(String str, CallBack callBack) {
            callbacks.put(str, callBack);
        }

        public static void unregisterCallBack(String str) {
            callbacks.remove(str);
        }
    }
}
