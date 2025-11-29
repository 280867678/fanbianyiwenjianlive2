package com.huawei.hms.push;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import com.huawei.hms.aaid.p311e.ReportAaidToken;
import com.huawei.hms.support.p344d.HMSLog;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class HmsMessageService extends Service {

    /* renamed from: a */
    private final Messenger f16045a = new Messenger(new HandlerC3421a());

    public void onDeletedMessages() {
    }

    public void onMessageDelivered(String str, Exception exc) {
    }

    public void onMessageReceived(RemoteMessage bVar) {
    }

    public void onMessageSent(String str) {
    }

    public void onNewToken(String str) {
    }

    public void onSendError(String str, Exception exc) {
    }

    public void onTokenError(Exception exc) {
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        HMSLog.m7977b("HmsMessageService", "start to bind");
        return this.f16045a.getBinder();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        HMSLog.m7977b("HmsMessageService", "start to command , startId = " + i2);
        m8214a(intent);
        return 2;
    }

    @Override // android.app.Service
    public void onDestroy() {
        HMSLog.m7977b("HmsMessageService", "start to destroy");
        super.onDestroy();
    }

    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.huawei.hms.push.HmsMessageService$a */
    /* loaded from: classes.dex */
    class HandlerC3421a extends Handler {
        private HandlerC3421a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message == null) {
                HMSLog.m7975d("HmsMessageService", "receive message is null");
                return;
            }
            HMSLog.m7977b("HmsMessageService", "handle message start ");
            Bundle data = message.getData();
            if (data != null) {
                Intent intent = new Intent();
                intent.putExtra("message_id", data.getString("message_id"));
                intent.putExtra("message_type", data.getString("message_type"));
                intent.putExtra("message_body", data.getByteArray("message_body"));
                intent.putExtra("device_token", data.getString("device_token"));
                intent.putExtra("error", data.getInt("error"));
                intent.putExtra("transaction_id", data.getString("transaction_id"));
                intent.putExtra("inputType", data.getInt("inputType", -1));
                HmsMessageService.this.m8214a(intent);
            }
            super.handleMessage(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8214a(Intent intent) {
        if (intent == null) {
            HMSLog.m7975d("HmsMessageService", "receive message is null");
            return;
        }
        String stringExtra = intent.getStringExtra("message_id");
        String stringExtra2 = intent.getStringExtra("message_type");
        String stringExtra3 = intent.getStringExtra("transaction_id");
        if ("new_token".equals(stringExtra2)) {
            HMSLog.m7977b("HmsMessageService", "onNewToken");
            m8213a(intent, stringExtra3);
        } else if ("received_message".equals(stringExtra2)) {
            HMSLog.m7977b("HmsMessageService", "onMessageReceived, message id:" + stringExtra);
            m8209a("push.receiveMessage", stringExtra, EnumC3426d.SUCCESS.m8181a());
            onMessageReceived(new RemoteMessage(m8208b(intent)));
        } else if ("sent_message".equals(stringExtra2)) {
            m8210a(stringExtra3, stringExtra);
        } else if ("send_error".equals(stringExtra2)) {
            m8207b(stringExtra3, stringExtra, intent.getIntExtra("error", EnumC3426d.ERROR_UNKNOWN.m8181a()));
        } else if ("delivery".equals(stringExtra2)) {
            int intExtra = intent.getIntExtra("error", EnumC3426d.ERROR_APP_SERVER_NOT_ONLINE.m8181a());
            HMSLog.m7977b("HmsMessageService", "onMessageDelivery, message id:" + stringExtra + ", status:" + intExtra + ", transactionId: " + stringExtra3);
            m8209a("push.deliveryMessage", stringExtra3, intExtra);
            onMessageDelivered(stringExtra, new SendException(intExtra));
        } else if ("server_deleted_message".equals(stringExtra2)) {
            HMSLog.m7977b("HmsMessageService", "delete message, message id:" + stringExtra);
            onDeletedMessages();
        } else if ("batchSent".equals(stringExtra2)) {
            m8206c(intent);
        } else {
            HMSLog.m7975d("HmsMessageService", "Receive unknown message: " + stringExtra2);
        }
    }

    /* renamed from: a */
    private void m8211a(String str) {
        if (!TextUtils.isEmpty(str)) {
            Context applicationContext = getApplicationContext();
            C3428g gVar = new C3428g(applicationContext, "push_client_self_info");
            gVar.m8175a("reqTokenTime", Long.valueOf(System.currentTimeMillis()));
            if (!str.equals(AbstractC3435x.m8069a(applicationContext, "push_client_self_info"))) {
                HMSLog.m7977b("HmsMessageService", "receive a token, refresh the local token");
                gVar.m8172c("token_info");
            }
            AbstractC3435x.m8068a(applicationContext, "push_client_self_info", str);
            ReportAaidToken.m9301a(applicationContext, str);
        }
    }

    /* renamed from: b */
    private Bundle m8208b(Intent intent) {
        Bundle bundle = new Bundle();
        bundle.putString("message_id", intent.getStringExtra("message_id"));
        bundle.putByteArray("message_body", intent.getByteArrayExtra("message_body"));
        bundle.putString("device_token", intent.getStringExtra("device_token"));
        if (1 == intent.getIntExtra("inputType", -1)) {
            bundle.putInt("inputType", 1);
        }
        return bundle;
    }

    /* renamed from: a */
    private void m8213a(Intent intent, String str) {
        int intExtra = intent.getIntExtra("error", EnumC3426d.SUCCESS.m8181a());
        HMSLog.m7977b("HmsMessageService", "doOnNewToken:transactionId = " + str + " , internalCode = " + intExtra);
        m8209a("push.onNewToken", str, intExtra);
        if (intExtra == EnumC3426d.SUCCESS.m8181a()) {
            m8211a(intent.getStringExtra("device_token"));
            onNewToken(intent.getStringExtra("device_token"));
            return;
        }
        onTokenError(new BaseException(intExtra));
    }

    /* renamed from: a */
    private void m8209a(String str, String str2, int i) {
        if (TextUtils.isEmpty(str2)) {
            str2 = "null";
        }
        C3429i.m8168a(getApplicationContext(), str, str2, i);
    }

    /* renamed from: c */
    private void m8206c(Intent intent) {
        HMSLog.m7977b("HmsMessageService", "parse batch response.");
        String stringExtra = intent.getStringExtra("batchMsgbody");
        if (!TextUtils.isEmpty(stringExtra)) {
            try {
                JSONArray jSONArray = new JSONArray(stringExtra);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    String optString = jSONObject.optString("transactionId");
                    String optString2 = jSONObject.optString("msgId");
                    int optInt = jSONObject.optInt("ret", EnumC3426d.ERROR_UNKNOWN.m8181a());
                    if (EnumC3426d.SUCCESS.m8181a() == optInt) {
                        m8210a(optString, optString2);
                    } else {
                        m8207b(optString, optString2, optInt);
                    }
                }
            } catch (JSONException unused) {
                HMSLog.m7976c("HmsMessageService", "parse batch response failed.");
            }
        }
    }

    /* renamed from: a */
    private void m8210a(String str, String str2) {
        HMSLog.m7977b("HmsMessageService", "onMessageSent, message id:" + str2 + ", transactionId: " + str);
        m8209a("push.sendMessageRet", str, EnumC3426d.SUCCESS.m8181a());
        onMessageSent(str2);
    }

    /* renamed from: b */
    private void m8207b(String str, String str2, int i) {
        HMSLog.m7977b("HmsMessageService", "onSendError, message id:" + str2 + " error:" + i + ", transactionId: " + str);
        m8209a("push.sendMessageRet", str, i);
        onSendError(str2, new SendException(i));
    }
}
