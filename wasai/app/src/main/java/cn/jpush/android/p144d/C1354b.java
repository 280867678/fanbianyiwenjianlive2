package cn.jpush.android.p144d;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import cn.jpush.android.api.CustomMessage;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.cache.C1352a;
import cn.jpush.android.helper.C1374c;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p138aa.C1304c;
import cn.jpush.android.p138aa.C1305d;
import cn.jpush.android.p139ab.C1308a;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p142b.C1344b;
import cn.jpush.android.p142b.C1348d;
import cn.jpush.android.p157q.C1408b;
import cn.jpush.android.p166y.C1526c;
import cn.jpush.android.p166y.C1530e;
import com.wasai.apk.socket.ConnectManager;
import io.agora.rtc.internal.RtcEngineEvent;
import java.io.LineNumberReader;
import java.io.StringReader;
import java.util.Locale;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.d.b */
/* loaded from: classes.dex */
public class C1354b {
    /* renamed from: a */
    public static CustomMessage m18439a(Intent intent) {
        Throwable th;
        CustomMessage customMessage = null;
        try {
            String stringExtra = intent.getStringExtra("msgid");
            customMessage = new CustomMessage();
            try {
                customMessage.messageId = stringExtra;
                customMessage.appId = intent.getStringExtra("appId");
                customMessage.senderId = intent.getStringExtra("senderId");
                String stringExtra2 = intent.getStringExtra("data");
                if (stringExtra2 != null) {
                    JSONObject jSONObject = new JSONObject(stringExtra2);
                    customMessage.message = jSONObject.optString(ConnectManager.MESSAGE, "");
                    customMessage.contentType = jSONObject.optString("content_type", "");
                    customMessage.title = jSONObject.optString("title", "");
                    customMessage.extra = jSONObject.optString("extras", "");
                }
                if (JPushConstants.SDK_VERSION_CODE >= 387) {
                    customMessage.platform = intent.getByteExtra("platform", (byte) 0);
                }
                C1356d.m18427a(stringExtra, intent.getStringExtra("_j_data_"));
            } catch (Throwable th2) {
                th = th2;
                Logger.m18388w("MessageHelper", "processMessage failed:" + th.getMessage());
                return customMessage;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        return customMessage;
    }

    /* renamed from: a */
    private static C1344b m18438a(C1356d dVar) {
        try {
            C1344b a = C1344b.m18522a(new JSONObject(dVar.f6716h).optJSONObject("geofence"));
            if (a == null) {
                return null;
            }
            a.f6596t = dVar;
            return a;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static void m18444a(Context context, int i, long j, long j2, String str) {
        JCoreHelper.sendData(context, JPushConstants.SDK_TYPE, 4, 3, j2, C1304c.m18779a(0, (byte) i, j, str));
    }

    /* renamed from: a */
    public static void m18443a(Context context, int i, String str, String str2, String str3, long j, byte b) {
        if (!str2.equals(context.getPackageName())) {
            Logger.m18396e("MessageHelper", "msg appId is not mine pkgname,appid:" + str2 + ",pkgname:" + context.getPackageName());
            return;
        }
        Logger.m18398d("MessageHelper", "action:receivedPushMessage msgId = " + j);
        C1356d b2 = C1356d.m18421b(str, str2, str3, j);
        if (b2 != null && !C1355c.m18436a(context, b2.m18432a()) && !C1530e.m17519a(context, b2.f6711c, b2.f6715g)) {
            b2.f6673ad = b;
            C1344b a = m18438a(b2);
            C1356d a2 = C1356d.m18430a(context, b2);
            if (a != null && !TextUtils.isEmpty(a.f6577a)) {
                C1348d.m18508a(context).m18507a(a);
            } else if (a2 != null) {
                a2.f6706bj = 201;
                a2.f6690au = i;
                C1408b.m18203a().m18198a(context, a2);
            } else {
                m18441a(context, b2);
            }
        }
    }

    /* renamed from: a */
    public static void m18442a(Context context, C1305d dVar) {
        String c = C1356d.m18419c(dVar.m18770c());
        m18444a(context, dVar.m18772a(), dVar.m18771b(), dVar.getRid(), c);
        long b = dVar.m18771b();
        int a = dVar.m18772a();
        String c2 = dVar.m18770c();
        Logger.m18398d("MessageHelper", "msgType = " + a + ", msgId = " + b + ", jdata = " + c);
        StringBuilder sb = new StringBuilder();
        sb.append("msgContent: \n");
        sb.append(c2);
        Logger.m18390v("MessageHelper", sb.toString());
        Logger.m18398d("MessageHelper", "msgContent size:" + c2.getBytes().length);
        LineNumberReader lineNumberReader = new LineNumberReader(new StringReader(c2));
        try {
            String readLine = lineNumberReader.readLine();
            String readLine2 = lineNumberReader.readLine();
            if (readLine == null) {
                Logger.m18396e("MessageHelper", "NO appId");
            } else if (readLine2 == null) {
                Logger.m18396e("MessageHelper", "NO senderId");
            } else {
                int length = readLine.length() + readLine2.length() + 2;
                if (c2.length() > length + 1) {
                    String substring = c2.substring(length);
                    if (!readLine2.equals(JCoreHelper.getAppKey(context))) {
                        Logger.m18396e("MessageHelper", "msg senderId is not mine appkey,senderId:" + readLine2 + ",appkey:" + JCoreHelper.getAppKey(context));
                        return;
                    }
                    Logger.m18390v("MessageHelper", "Message Fields - appId:" + readLine + ", senderId:" + readLine2 + ", msgContent:" + substring + ", contentLen: " + substring.length());
                    if (!(a == 0 || a == 2)) {
                        if (a != 20) {
                            switch (a) {
                                case 100:
                                case 101:
                                case 103:
                                case 104:
                                    break;
                                case 102:
                                    m18440a(context, substring, readLine, readLine2, b, (byte) 0);
                                    return;
                                default:
                                    Logger.m18387ww("MessageHelper", "unkown msg type");
                                    return;
                            }
                        } else {
                            C1308a.m18751a(context, substring, 0, -1L);
                            return;
                        }
                    }
                    m18443a(context, a, substring, readLine, readLine2, b, (byte) 0);
                    return;
                }
                Logger.m18398d("MessageHelper", "No msgContent");
            }
        } catch (Throwable th) {
            Logger.m18395e("MessageHelper", "Parse msgContent failed", th);
        }
    }

    /* renamed from: a */
    public static void m18441a(Context context, C1356d dVar) {
        Logger.m18398d("MessageHelper", "processBasicEntity type:" + dVar.f6713e);
        dVar.f6713e = dVar.f6718j ? dVar.f6717i == 4 ? 3 : 1 : 2;
        if ((dVar.f6713e & 2) != 0) {
            Logger.m18398d("MessageHelper", "processBasicEntity user-defined message.");
            if (!TextUtils.isEmpty(dVar.f6721m) || !TextUtils.isEmpty(dVar.f6724p)) {
                m18437b(context, dVar);
            } else {
                Logger.m18387ww("MessageHelper", "no message or extra send to user");
            }
        }
        if ((dVar.f6713e & 1) != 0) {
            Logger.m18398d("MessageHelper", "processBasicEntity notification");
            if (C1352a.m18471d(context)) {
                Logger.m18392i("MessageHelper", "Service is stoped, give up all the message");
                return;
            }
            dVar.m18431a(context);
            if (!C1526c.m17577b(context)) {
                C1374c.m18377a(dVar.f6711c, 986, context);
                Logger.m18391ii("MessageHelper", "push is invalidPushTime，Intercept the message");
                return;
            }
            C1530e.m17516b(context, dVar.f6711c);
            C1526c.m17592a(context, dVar);
        }
    }

    /* renamed from: a */
    private static void m18440a(Context context, String str, String str2, String str3, long j, byte b) {
        try {
            Logger.m18398d("MessageHelper", "[processInAppMessage] received in-app message, msgId = " + j + ", appId: " + str2 + ", appKey: " + str3);
            C1356d a = C1356d.m18426a(str, str2, str3, j);
            if (a != null) {
                if (!str2.equals(context.getPackageName())) {
                    Logger.m18396e("MessageHelper", "[processInAppMessage] msg appId is not mine pkgname,appid:" + str2 + ",pkgname:" + context.getPackageName());
                    C1374c.m18377a(a.f6711c, 1282, context);
                } else if (C1355c.m18436a(context, a.m18432a())) {
                    C1374c.m18377a(a.f6711c, 1309, context);
                } else if (C1352a.m18471d(context)) {
                    Logger.m18392i("MessageHelper", "Service is stopped, give up all the message");
                    C1374c.m18377a(a.f6711c, 1265, context);
                } else {
                    a.f6706bj = 200;
                    C1408b.m18203a().m18198a(context, a);
                }
            }
        } catch (Throwable th) {
            Logger.m18387ww("MessageHelper", "[processInAppMessage] process in app message failed, error: " + th.getMessage());
        }
    }

    /* renamed from: b */
    public static void m18437b(Context context, C1356d dVar) {
        try {
            String messageReceiverClass = JPushConstants.getMessageReceiverClass(context);
            if (!TextUtils.isEmpty(messageReceiverClass)) {
                Intent intent = new Intent(context, Class.forName(messageReceiverClass));
                intent.setAction(C1320a.m18641f(context, "custom_msg"));
                intent.putExtra("data", dVar.f6716h);
                intent.putExtra("msgid", dVar.f6711c);
                intent.putExtra("appId", dVar.f6643a);
                intent.putExtra("senderId", dVar.f6696b);
                intent.putExtra("platform", dVar.f6673ad);
                intent.putExtra("_j_data_", dVar.f6714f);
                if (JPushConstants.getPushMessageReceiver(context) != null) {
                    JPushConstants.getPushMessageReceiver(context).onMessage(context, m18439a(intent));
                } else {
                    context.sendBroadcast(intent);
                }
            } else {
                Logger.m18397dd("MessageHelper", "not found user push message,use old action to user");
                Intent intent2 = new Intent(JPushInterface.ACTION_MESSAGE_RECEIVED);
                intent2.putExtra(JPushInterface.EXTRA_APP_KEY, dVar.f6696b);
                intent2.putExtra(JPushInterface.EXTRA_MESSAGE, dVar.f6721m);
                intent2.putExtra(JPushInterface.EXTRA_CONTENT_TYPE, dVar.f6722n);
                intent2.putExtra(JPushInterface.EXTRA_TITLE, dVar.f6723o);
                intent2.putExtra(JPushInterface.EXTRA_EXTRA, dVar.f6724p);
                intent2.putExtra(JPushInterface.EXTRA_MSG_ID, dVar.f6711c);
                if (JPushConstants.SDK_VERSION_CODE >= 387) {
                    intent2.putExtra(JPushInterface.EXTRA_TYPE_PLATFORM, dVar.f6673ad);
                }
                intent2.addCategory(dVar.f6643a);
                intent2.setPackage(context.getPackageName());
                context.sendBroadcast(intent2, String.format(Locale.ENGLISH, "%s.permission.JPUSH_MESSAGE", dVar.f6643a));
                Logger.m18392i("MessageHelper", "Send broadcast to app: " + String.format(Locale.ENGLISH, "%s.permission.JPUSH_MESSAGE", dVar.f6643a));
            }
            if (dVar.f6673ad != 0) {
                C1374c.m18375a(dVar.f6711c, "", dVar.f6673ad, RtcEngineEvent.EvtType.EVT_API_CALL_EXECUTED, context);
            } else {
                C1374c.m18377a(dVar.f6711c, RtcEngineEvent.EvtType.EVT_API_CALL_EXECUTED, context);
            }
        } catch (Throwable th) {
            Logger.m18396e("MessageHelper", "sendBroadcastToApp error:" + th.getMessage());
        }
    }
}
