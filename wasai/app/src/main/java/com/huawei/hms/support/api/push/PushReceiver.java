package com.huawei.hms.support.api.push;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.p331i.ResourceLoaderUtil;
import com.huawei.hms.push.AbstractC3427e;
import com.huawei.hms.push.AbstractC3434v;
import com.huawei.hms.push.C3430k;
import com.huawei.hms.push.EnumC3426d;
import com.huawei.hms.push.ReceiverThreadPoolExecutor;
import com.huawei.hms.push.p334a.C3422a;
import com.huawei.hms.support.p344d.HMSLog;
import java.util.concurrent.RejectedExecutionException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class PushReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent != null && context != null) {
            HMSLog.m7977b("PushReceiver", "push receive broadcast message, Intent:" + intent.getAction() + " pkgName:" + context.getPackageName());
            try {
                intent.getStringExtra("TestIntent");
                String action = intent.getAction();
                if (ResourceLoaderUtil.m8242a() == null) {
                    ResourceLoaderUtil.m8241a(context.getApplicationContext());
                }
                if ("com.huawei.android.push.intent.REGISTRATION".equals(action)) {
                    m8015a(context, intent);
                } else if ("com.huawei.android.push.intent.RECEIVE".equals(action)) {
                    m8011b(context, intent);
                } else {
                    HMSLog.m7977b("PushReceiver", "message can't be recognised:" + intent.toUri(0));
                }
            } catch (Exception unused) {
                HMSLog.m7975d("PushReceiver", "intent has some error");
            }
        }
    }

    /* renamed from: a */
    private void m8015a(Context context, Intent intent) {
        try {
            if (intent.hasExtra("device_token")) {
                ReceiverThreadPoolExecutor.m8067a().execute(new RunnableC3445b(context, intent));
            } else {
                HMSLog.m7977b("PushReceiver", "This message dose not sent by hwpush.");
            }
        } catch (RuntimeException unused) {
            HMSLog.m7975d("PushReceiver", "handlePushMessageEvent execute task runtime exception.");
        } catch (Exception unused2) {
            HMSLog.m7975d("PushReceiver", "handlePushTokenEvent execute task error");
        }
    }

    /* renamed from: b */
    private void m8011b(Context context, Intent intent) {
        try {
            if (intent.hasExtra("msg_data")) {
                ReceiverThreadPoolExecutor.m8067a().execute(new RunnableC3444a(context, intent));
            } else {
                HMSLog.m7977b("PushReceiver", "This push message dose not sent by hwpush.");
            }
        } catch (RuntimeException unused) {
            HMSLog.m7975d("PushReceiver", "handlePushMessageEvent execute task runtime exception.");
        } catch (Exception unused2) {
            HMSLog.m7975d("PushReceiver", "handlePushMessageEvent execute task error");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huawei.hms.support.api.push.PushReceiver$b */
    /* loaded from: classes.dex */
    public static class RunnableC3445b implements Runnable {

        /* renamed from: a */
        private Context f16267a;

        /* renamed from: b */
        private Intent f16268b;

        private RunnableC3445b(Context context, Intent intent) {
            this.f16267a = context;
            this.f16268b = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                byte[] byteArrayExtra = this.f16268b.getByteArrayExtra("device_token");
                if (!(byteArrayExtra == null || byteArrayExtra.length == 0)) {
                    HMSLog.m7977b("PushReceiver", "receive a push token: " + this.f16267a.getPackageName());
                    Intent intent = new Intent("com.huawei.push.action.MESSAGING_EVENT");
                    intent.setPackage(this.f16268b.getPackage());
                    Bundle bundle = new Bundle();
                    bundle.putString("message_type", "new_token");
                    bundle.putString("device_token", AbstractC3427e.m8177a(byteArrayExtra));
                    bundle.putString("transaction_id", this.f16268b.getStringExtra("transaction_id"));
                    bundle.putInt("error", this.f16268b.getIntExtra("error", EnumC3426d.SUCCESS.m8181a()));
                    if (!new C3430k().m8166a(this.f16267a, bundle, intent)) {
                        HMSLog.m7975d("PushReceiver", "receive " + this.f16268b.getAction() + " and start service failed");
                        return;
                    }
                    return;
                }
                HMSLog.m7977b("PushReceiver", "get a deviceToken, but it is null or empty");
            } catch (RejectedExecutionException unused) {
                HMSLog.m7975d("PushReceiver", "execute task error");
            } catch (Exception unused2) {
                HMSLog.m7975d("PushReceiver", "handle push token error");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huawei.hms.support.api.push.PushReceiver$a */
    /* loaded from: classes.dex */
    public static class RunnableC3444a implements Runnable {

        /* renamed from: a */
        private Context f16265a;

        /* renamed from: b */
        private Intent f16266b;

        private RunnableC3444a(Context context, Intent intent) {
            this.f16265a = context;
            this.f16266b = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            Intent intent = new Intent("com.huawei.push.action.MESSAGING_EVENT");
            intent.setPackage(this.f16266b.getPackage());
            JSONObject b = PushReceiver.m8010b(this.f16266b);
            String a = C3422a.m8202a(b, "moduleName", "");
            int a2 = C3422a.m8204a(b, "msgType", 0);
            int a3 = C3422a.m8204a(b, "status", 0);
            if (EnumC3426d.SUCCESS.m8181a() != a3) {
                a3 = EnumC3426d.ERROR_APP_SERVER_NOT_ONLINE.m8181a();
            }
            Bundle bundle = new Bundle();
            if (!"Push".equals(a) || 1 != a2) {
                bundle.putString("message_type", "received_message");
                bundle.putString("message_id", this.f16266b.getStringExtra("msgIdStr"));
                bundle.putByteArray("message_body", this.f16266b.getByteArrayExtra("msg_data"));
                bundle.putString("device_token", AbstractC3427e.m8177a(this.f16266b.getByteArrayExtra("device_token")));
                bundle.putInt("inputType", 1);
                bundle.putInt("message_proxy_type", this.f16266b.getIntExtra("message_proxy_type", -1));
            } else {
                bundle.putString("message_type", "delivery");
                bundle.putString("message_id", C3422a.m8202a(b, "msgId", ""));
                bundle.putInt("error", a3);
                bundle.putString("transaction_id", C3422a.m8202a(b, "transactionId", ""));
            }
            if (new C3430k().m8166a(this.f16265a, bundle, intent)) {
                HMSLog.m7977b("PushReceiver", "receive " + this.f16266b.getAction() + " and start service success");
                return;
            }
            HMSLog.m7975d("PushReceiver", "receive " + this.f16266b.getAction() + " and start service failed");
        }
    }

    /* renamed from: a */
    private static JSONObject m8012a(byte[] bArr) {
        try {
            return new JSONObject(AbstractC3427e.m8177a(bArr));
        } catch (JSONException unused) {
            HMSLog.m7976c("PushReceiver", "JSONException:parse message body failed.");
            return null;
        }
    }

    /* renamed from: a */
    private static JSONObject m8013a(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject("psContent");
        }
        return null;
    }

    /* renamed from: b */
    private static JSONObject m8009b(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject("msgContent");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static JSONObject m8010b(Intent intent) {
        JSONObject a = m8012a(intent.getByteArrayExtra("msg_data"));
        JSONObject b = m8009b(a);
        String a2 = C3422a.m8202a(b, "data", (String) null);
        if (AbstractC3434v.m8072a(b, m8013a(b), a2)) {
            return a;
        }
        if (TextUtils.isEmpty(a2)) {
            return null;
        }
        try {
            return new JSONObject(a2);
        } catch (JSONException unused) {
            return null;
        }
    }
}
