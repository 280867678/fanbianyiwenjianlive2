package cn.jpush.android.inappmessaging.download.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p158r.C1418e;

/* loaded from: classes.dex */
public class InAppApkInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Logger.m18398d("ApkInstallReceiver", "action: " + intent.getAction());
        if ("android.intent.action.PACKAGE_ADDED".equals(intent.getAction())) {
            String dataString = intent.getDataString();
            if (!TextUtils.isEmpty(dataString)) {
                String[] split = dataString.split(":");
                if (split.length > 1) {
                    dataString = split[1];
                }
                Logger.m18398d("ApkInstallReceiver", "package: " + dataString + " installed completed");
                C1418e.m18141a(context).m18131a(dataString);
            }
        }
    }
}
