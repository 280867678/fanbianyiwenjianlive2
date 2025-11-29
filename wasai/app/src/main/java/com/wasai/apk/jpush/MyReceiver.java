package com.wasai.apk.jpush;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jpush.android.api.JPushInterface;
import com.wasai.apk.activity.SystemMessageActivity;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.socket.ConnectHelper;
import com.wasai.apk.socket.ConnectManager;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class MyReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                C6047k.m3851a("[MyReceiver] onReceive - " + intent.getAction() + ", extras: " + m3794a(extras));
                if (JPushInterface.ACTION_NOTIFICATION_RECEIVED.equals(intent.getAction())) {
                    m3793a(extras, context);
                } else if (JPushInterface.ACTION_MESSAGE_RECEIVED.equals(intent.getAction())) {
                    m3792b(extras, context);
                } else if (JPushInterface.ACTION_NOTIFICATION_OPENED.equals(intent.getAction())) {
                    C6047k.m3851a("用户点击打开了通知");
                    Intent intent2 = new Intent(context, SystemMessageActivity.class);
                    intent2.putExtras(extras);
                    intent2.setFlags(335544320);
                    context.startActivity(intent2);
                } else if (JPushInterface.ACTION_RICHPUSH_CALLBACK.equals(intent.getAction())) {
                    C6047k.m3851a("[MyReceiver] 用户收到到RICH PUSH CALLBACK: " + extras.getString(JPushInterface.EXTRA_EXTRA));
                } else if (JPushInterface.ACTION_CONNECTION_CHANGE.equals(intent.getAction())) {
                    boolean booleanExtra = intent.getBooleanExtra(JPushInterface.EXTRA_CONNECTION_CHANGE, false);
                    C6047k.m3851a("[MyReceiver]" + intent.getAction() + " connected state change to " + booleanExtra);
                } else {
                    C6047k.m3851a("[MyReceiver] Unhandled intent - " + intent.getAction());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        ConnectHelper.get().checkConnect();
    }

    /* renamed from: a */
    private void m3793a(Bundle bundle, Context context) {
        String string = bundle.getString(JPushInterface.EXTRA_ALERT);
        C6047k.m3851a("接收到推送下来的自定义公告: " + string);
        if (string != null) {
            try {
                if (string.startsWith("30022")) {
                    Intent intent = new Intent(ConnectManager.BROADCAST_ACTION);
                    intent.putExtra(ConnectManager.MESSAGE, "{\"mid\":30022,\"content\":\"" + string.replace("30022", "") + "\"}");
                    context.sendBroadcast(intent);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    private void m3792b(Bundle bundle, Context context) {
        String string = bundle.getString(JPushInterface.EXTRA_MESSAGE);
        C6047k.m3851a("接收到推送下来的自定义消息: " + string);
        for (String str : bundle.keySet()) {
            if (str.equals(JPushInterface.EXTRA_EXTRA)) {
                String string2 = bundle.getString(JPushInterface.EXTRA_EXTRA);
                if (!TextUtils.isEmpty(string2)) {
                    try {
                        JSONObject jSONObject = new JSONObject(string2);
                        Iterator<String> keys = jSONObject.keys();
                        while (keys.hasNext()) {
                            if (keys.next().equals("noticeType") && jSONObject.getInt("noticeType") == 1) {
                                Intent intent = new Intent(ConnectManager.BROADCAST_ACTION);
                                intent.putExtra(ConnectManager.MESSAGE, "{\"mid\":30006}");
                                context.sendBroadcast(intent);
                                AppManager.m4489h().m4501a(string, true);
                            }
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private static String m3794a(Bundle bundle) {
        StringBuilder sb = new StringBuilder();
        for (String str : bundle.keySet()) {
            if (str.equals(JPushInterface.EXTRA_NOTIFICATION_ID)) {
                sb.append("\nkey:" + str + ", value:" + bundle.getInt(str));
            } else if (str.equals(JPushInterface.EXTRA_CONNECTION_CHANGE)) {
                sb.append("\nkey:" + str + ", value:" + bundle.getBoolean(str));
            } else if (!str.equals(JPushInterface.EXTRA_EXTRA)) {
                sb.append("\nkey:" + str + ", value:" + bundle.get(str));
            } else if (TextUtils.isEmpty(bundle.getString(JPushInterface.EXTRA_EXTRA))) {
                C6047k.m3851a("This message has no Extra data");
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(bundle.getString(JPushInterface.EXTRA_EXTRA));
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        sb.append("\nkey:" + str + ", value: [" + next + " - " + jSONObject.optString(next) + "]");
                    }
                } catch (JSONException unused) {
                    C6047k.m3851a("Get message extra JSON error!");
                }
            }
        }
        return sb.toString();
    }
}
