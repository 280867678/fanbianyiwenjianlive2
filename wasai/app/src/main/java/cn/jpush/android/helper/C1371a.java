package cn.jpush.android.helper;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import cn.jpush.android.api.CmdMessage;
import cn.jpush.android.api.CustomMessage;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JPushMessage;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p139ab.C1311c;
import cn.jpush.android.p141ad.AbstractRunnableC1327e;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p144d.C1354b;
import cn.jpush.android.p144d.C1356d;
import cn.jpush.android.p156p.C1406b;
import cn.jpush.android.p157q.C1408b;
import cn.jpush.android.p161u.C1482a;
import cn.jpush.android.p161u.C1489d;
import cn.jpush.android.p166y.C1526c;
import cn.jpush.android.service.JPushMessageReceiver;
import com.tencent.open.SocialConstants;
import com.wasai.apk.socket.ConnectManager;
import java.util.Locale;

/* renamed from: cn.jpush.android.helper.a */
/* loaded from: classes.dex */
public class C1371a {

    /* renamed from: a */
    private static C1371a f6778a;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cn.jpush.android.helper.a$a */
    /* loaded from: classes.dex */
    public class C1372a extends AbstractRunnableC1327e {

        /* renamed from: b */
        private Context f6780b;

        /* renamed from: c */
        private JPushMessageReceiver f6781c;

        /* renamed from: d */
        private Intent f6782d;

        public C1372a(Context context, JPushMessageReceiver jPushMessageReceiver, Intent intent) {
            this.f6780b = context;
            this.f6781c = jPushMessageReceiver;
            this.f6782d = intent;
            this.f6526f = "JMessageReceiverHelper#MessageReceiverRunable";
        }

        @Override // cn.jpush.android.p141ad.AbstractRunnableC1327e
        /* renamed from: a */
        public void mo17533a() {
            String str;
            String str2;
            try {
                if (!(this.f6782d == null || this.f6781c == null)) {
                    String action = this.f6782d.getAction();
                    Logger.m18398d("JMessageReceiverHelper", "do receiver action :" + action);
                    if (action == null) {
                        Logger.m18388w("JMessageReceiverHelper", "unsupport action type");
                        return;
                    }
                    if (action.equals("cn.jpush.android.intent.RECEIVE_MESSAGE")) {
                        int intExtra = this.f6782d.getIntExtra("message_type", -1);
                        JPushMessage jPushMessage = null;
                        if (1 == intExtra || 2 == intExtra) {
                            jPushMessage = C1311c.m18728a().m18722a(this.f6780b, this.f6782d);
                        }
                        Logger.m18398d("JMessageReceiverHelper", "messageType:" + intExtra + ",jPushMessage:" + jPushMessage);
                        if (jPushMessage == null) {
                            Logger.m18388w("JMessageReceiverHelper", "parse tagalias message failed");
                            return;
                        } else if (intExtra == 1) {
                            if (jPushMessage.isTagCheckOperator()) {
                                this.f6781c.onCheckTagOperatorResult(this.f6780b, jPushMessage);
                                return;
                            } else {
                                this.f6781c.onTagOperatorResult(this.f6780b, jPushMessage);
                                return;
                            }
                        } else if (intExtra == 2) {
                            this.f6781c.onAliasOperatorResult(this.f6780b, jPushMessage);
                            return;
                        } else {
                            str = "JMessageReceiverHelper";
                            str2 = "unsupport message type";
                        }
                    } else if (action.equals("mobile_result")) {
                        this.f6781c.onMobileNumberOperatorResult(this.f6780b, C1375d.m18373a().m18368a(this.f6780b, this.f6782d));
                        return;
                    } else if (action.equals(C1320a.m18641f(this.f6780b, "custom_msg"))) {
                        this.f6781c.onMessage(this.f6780b, C1354b.m18439a(this.f6782d));
                        return;
                    } else if (action.equals(C1320a.m18641f(this.f6780b, "cmd_msg"))) {
                        C1371a.m18380a(this.f6781c, this.f6780b, this.f6782d);
                        return;
                    } else if (action.equals("cn.jpush.android.intent.NOTIFICATION_ARRIVED")) {
                        this.f6781c.onNotifyMessageArrived(this.f6780b, C1526c.m17574b(this.f6780b, this.f6782d));
                        return;
                    } else if (action.equals("cn.jpush.android.intent.NOTIFICATION_UN_SHOW")) {
                        try {
                            this.f6781c.onNotifyMessageUnShow(this.f6780b, C1526c.m17574b(this.f6780b, this.f6782d));
                            return;
                        } catch (Throwable unused) {
                            return;
                        }
                    } else if (action.equals(JPushInterface.ACTION_NOTIFICATION_OPENED)) {
                        this.f6781c.onNotifyMessageOpened(this.f6780b, C1526c.m17574b(this.f6780b, this.f6782d));
                        return;
                    } else if (action.equals("cn.jpush.android.intent.NOTIFICATION_DISMISS")) {
                        this.f6781c.onNotifyMessageDismiss(this.f6780b, C1526c.m17574b(this.f6780b, this.f6782d));
                        return;
                    } else if (JPushInterface.ACTION_NOTIFICATION_CLICK_ACTION_PROXY.equals(this.f6782d.getAction())) {
                        Intent intent = new Intent(JPushInterface.ACTION_NOTIFICATION_CLICK_ACTION);
                        if (this.f6782d.getExtras() != null) {
                            intent.putExtras(this.f6782d.getExtras());
                        }
                        this.f6781c.onMultiActionClicked(this.f6780b, intent);
                        return;
                    } else if ("on_noti_settings_check".equals(action)) {
                        this.f6781c.onNotificationSettingsCheck(this.f6780b, this.f6782d.getBooleanExtra("isOn", false), this.f6782d.getIntExtra(SocialConstants.PARAM_SOURCE, 0));
                        return;
                    } else if ("cn.jpush.android.intent.INAPP_MESSAGE_ARRIVED".equals(action)) {
                        C1356d a = C1526c.m17594a(this.f6780b, this.f6782d);
                        if (a != null) {
                            String str3 = "entityContent - " + a.toString();
                        }
                        Logger.m18398d("JMessageReceiverHelper", "[MessageReceiverRunable] in-app message onInAppMessageArrived");
                        C1408b.m18203a().m18182b(this.f6780b, a);
                        C1406b.m18209c(this.f6780b);
                        return;
                    } else if ("cn.jpush.android.intent.NOTIFY_INAPP_CANCEL".equals(action)) {
                        C1408b.m18203a().m18177c(this.f6780b, C1526c.m17594a(this.f6780b, this.f6782d));
                        return;
                    } else if (action.equals("cn.jpush.android.intent.IN_APP_MSG_ARRIVED_INTERVAL")) {
                        this.f6781c.onInAppMessageArrived(this.f6780b, C1526c.m17574b(this.f6780b, this.f6782d));
                        return;
                    } else if (action.equals("cn.jpush.android.intent.IN_APP_MSG_CLICK_INTERVAL")) {
                        this.f6781c.onInAppMessageClick(this.f6780b, C1526c.m17574b(this.f6780b, this.f6782d));
                        return;
                    } else if (action.equals("cn.jpush.android.intent.IN_APP_MSG_DISMISS_INTERVAL")) {
                        this.f6781c.onInAppMessageDismiss(this.f6780b, C1526c.m17574b(this.f6780b, this.f6782d));
                        return;
                    } else if (action.equals("cn.jpush.android.intent.IN_APP_MSG_UN_SHOW_INTERVAL")) {
                        this.f6781c.onInAppMessageUnShow(this.f6780b, C1526c.m17574b(this.f6780b, this.f6782d));
                        return;
                    } else if (action.equals("in_app_pull_result")) {
                        this.f6781c.onPullInAppResult(this.f6780b, C1489d.m17761a().m17757a(this.f6780b, this.f6782d));
                        return;
                    } else if (!"cn.jpush.android.intent.ACTION_SYNC_ACTIVITY_TASK_CNT".equals(action)) {
                        if ("cn.jpush.android.intent.SYNC_BLACK_LIST".equals(action)) {
                            C1356d a2 = C1526c.m17594a(this.f6780b, this.f6782d);
                            if (a2 != null) {
                                C1482a.m17806a(this.f6780b, a2.f6710bn);
                                return;
                            }
                            return;
                        }
                        str = "JMessageReceiverHelper";
                        str2 = "unsupport action type";
                    } else {
                        return;
                    }
                    Logger.m18388w(str, str2);
                    return;
                }
                Logger.m18388w("JMessageReceiverHelper", "intent or jPushMessageReceiver was null");
            } catch (Throwable th) {
                Logger.m18387ww("JMessageReceiverHelper", "MessageReceiver run failed:" + th.getMessage());
            }
        }
    }

    private C1371a() {
    }

    /* renamed from: a */
    public static C1371a m18385a() {
        if (f6778a == null) {
            synchronized (C1371a.class) {
                if (f6778a == null) {
                    f6778a = new C1371a();
                }
            }
        }
        return f6778a;
    }

    /* renamed from: a */
    public static void m18384a(Context context, Intent intent) {
        try {
            Logger.m18392i("JMessageReceiverHelper", "Click notification action with extra: " + intent.getExtras().getString(JPushInterface.EXTRA_NOTIFICATION_ACTION_EXTRA));
            Intent intent2 = new Intent(JPushInterface.ACTION_NOTIFICATION_CLICK_ACTION);
            intent2.putExtras(intent.getExtras());
            intent2.addCategory(context.getPackageName());
            intent2.setPackage(context.getPackageName());
            context.sendBroadcast(intent2, context.getPackageName() + JPushInterface.PUSH_MESSAGE_PERMISSION_POSTFIX);
        } catch (Throwable th) {
            Logger.m18387ww("JMessageReceiverHelper", "Click notification sendBroadcast :" + th.getMessage());
        }
    }

    /* renamed from: a */
    public static void m18383a(Context context, CustomMessage customMessage) {
        if (context == null || customMessage == null) {
            Logger.m18397dd("JMessageReceiverHelper", "Send custom message to app failed, param is invalid!");
            return;
        }
        Logger.m18397dd("JMessageReceiverHelper", "not found user push message,use old action to user");
        Intent intent = new Intent(JPushInterface.ACTION_MESSAGE_RECEIVED);
        intent.putExtra(JPushInterface.EXTRA_APP_KEY, customMessage.senderId);
        intent.putExtra(JPushInterface.EXTRA_MESSAGE, customMessage.message);
        intent.putExtra(JPushInterface.EXTRA_CONTENT_TYPE, customMessage.contentType);
        intent.putExtra(JPushInterface.EXTRA_TITLE, customMessage.title);
        intent.putExtra(JPushInterface.EXTRA_EXTRA, customMessage.extra);
        intent.putExtra(JPushInterface.EXTRA_MSG_ID, customMessage.messageId);
        if (JPushConstants.SDK_VERSION_CODE >= 387) {
            intent.putExtra(JPushInterface.EXTRA_TYPE_PLATFORM, customMessage.platform);
        }
        intent.addCategory(customMessage.appId);
        intent.setPackage(context.getPackageName());
        context.sendBroadcast(intent, String.format(Locale.ENGLISH, "%s.permission.JPUSH_MESSAGE", customMessage.appId));
        Logger.m18392i("JMessageReceiverHelper", "Send broadcast to app: " + String.format(Locale.ENGLISH, "%s.permission.JPUSH_MESSAGE", customMessage.appId));
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00d7 A[Catch: Throwable -> 0x01d7, TryCatch #1 {Throwable -> 0x01d7, blocks: (B:15:0x0043, B:17:0x0084, B:18:0x008b, B:20:0x0093, B:21:0x009a, B:23:0x009f, B:25:0x00a7, B:26:0x00ab, B:27:0x00af, B:29:0x00b4, B:31:0x00bc, B:32:0x00c1, B:34:0x00c6, B:36:0x00ce, B:37:0x00d3, B:39:0x00d7, B:40:0x00ef, B:42:0x00f7, B:43:0x00fe, B:45:0x0106, B:46:0x010d, B:48:0x0115, B:49:0x011c, B:51:0x0124, B:52:0x012b, B:54:0x012f, B:56:0x0133, B:58:0x0138, B:60:0x013c, B:62:0x0146, B:63:0x0159, B:65:0x015d, B:67:0x0165, B:68:0x0176, B:70:0x017c, B:72:0x018a, B:73:0x018e, B:75:0x0198, B:76:0x019b, B:77:0x019f, B:78:0x01a8, B:79:0x01b1), top: B:88:0x0043 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f7 A[Catch: Throwable -> 0x01d7, TryCatch #1 {Throwable -> 0x01d7, blocks: (B:15:0x0043, B:17:0x0084, B:18:0x008b, B:20:0x0093, B:21:0x009a, B:23:0x009f, B:25:0x00a7, B:26:0x00ab, B:27:0x00af, B:29:0x00b4, B:31:0x00bc, B:32:0x00c1, B:34:0x00c6, B:36:0x00ce, B:37:0x00d3, B:39:0x00d7, B:40:0x00ef, B:42:0x00f7, B:43:0x00fe, B:45:0x0106, B:46:0x010d, B:48:0x0115, B:49:0x011c, B:51:0x0124, B:52:0x012b, B:54:0x012f, B:56:0x0133, B:58:0x0138, B:60:0x013c, B:62:0x0146, B:63:0x0159, B:65:0x015d, B:67:0x0165, B:68:0x0176, B:70:0x017c, B:72:0x018a, B:73:0x018e, B:75:0x0198, B:76:0x019b, B:77:0x019f, B:78:0x01a8, B:79:0x01b1), top: B:88:0x0043 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0106 A[Catch: Throwable -> 0x01d7, TryCatch #1 {Throwable -> 0x01d7, blocks: (B:15:0x0043, B:17:0x0084, B:18:0x008b, B:20:0x0093, B:21:0x009a, B:23:0x009f, B:25:0x00a7, B:26:0x00ab, B:27:0x00af, B:29:0x00b4, B:31:0x00bc, B:32:0x00c1, B:34:0x00c6, B:36:0x00ce, B:37:0x00d3, B:39:0x00d7, B:40:0x00ef, B:42:0x00f7, B:43:0x00fe, B:45:0x0106, B:46:0x010d, B:48:0x0115, B:49:0x011c, B:51:0x0124, B:52:0x012b, B:54:0x012f, B:56:0x0133, B:58:0x0138, B:60:0x013c, B:62:0x0146, B:63:0x0159, B:65:0x015d, B:67:0x0165, B:68:0x0176, B:70:0x017c, B:72:0x018a, B:73:0x018e, B:75:0x0198, B:76:0x019b, B:77:0x019f, B:78:0x01a8, B:79:0x01b1), top: B:88:0x0043 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0115 A[Catch: Throwable -> 0x01d7, TryCatch #1 {Throwable -> 0x01d7, blocks: (B:15:0x0043, B:17:0x0084, B:18:0x008b, B:20:0x0093, B:21:0x009a, B:23:0x009f, B:25:0x00a7, B:26:0x00ab, B:27:0x00af, B:29:0x00b4, B:31:0x00bc, B:32:0x00c1, B:34:0x00c6, B:36:0x00ce, B:37:0x00d3, B:39:0x00d7, B:40:0x00ef, B:42:0x00f7, B:43:0x00fe, B:45:0x0106, B:46:0x010d, B:48:0x0115, B:49:0x011c, B:51:0x0124, B:52:0x012b, B:54:0x012f, B:56:0x0133, B:58:0x0138, B:60:0x013c, B:62:0x0146, B:63:0x0159, B:65:0x015d, B:67:0x0165, B:68:0x0176, B:70:0x017c, B:72:0x018a, B:73:0x018e, B:75:0x0198, B:76:0x019b, B:77:0x019f, B:78:0x01a8, B:79:0x01b1), top: B:88:0x0043 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0124 A[Catch: Throwable -> 0x01d7, TryCatch #1 {Throwable -> 0x01d7, blocks: (B:15:0x0043, B:17:0x0084, B:18:0x008b, B:20:0x0093, B:21:0x009a, B:23:0x009f, B:25:0x00a7, B:26:0x00ab, B:27:0x00af, B:29:0x00b4, B:31:0x00bc, B:32:0x00c1, B:34:0x00c6, B:36:0x00ce, B:37:0x00d3, B:39:0x00d7, B:40:0x00ef, B:42:0x00f7, B:43:0x00fe, B:45:0x0106, B:46:0x010d, B:48:0x0115, B:49:0x011c, B:51:0x0124, B:52:0x012b, B:54:0x012f, B:56:0x0133, B:58:0x0138, B:60:0x013c, B:62:0x0146, B:63:0x0159, B:65:0x015d, B:67:0x0165, B:68:0x0176, B:70:0x017c, B:72:0x018a, B:73:0x018e, B:75:0x0198, B:76:0x019b, B:77:0x019f, B:78:0x01a8, B:79:0x01b1), top: B:88:0x0043 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012f A[Catch: Throwable -> 0x01d7, TryCatch #1 {Throwable -> 0x01d7, blocks: (B:15:0x0043, B:17:0x0084, B:18:0x008b, B:20:0x0093, B:21:0x009a, B:23:0x009f, B:25:0x00a7, B:26:0x00ab, B:27:0x00af, B:29:0x00b4, B:31:0x00bc, B:32:0x00c1, B:34:0x00c6, B:36:0x00ce, B:37:0x00d3, B:39:0x00d7, B:40:0x00ef, B:42:0x00f7, B:43:0x00fe, B:45:0x0106, B:46:0x010d, B:48:0x0115, B:49:0x011c, B:51:0x0124, B:52:0x012b, B:54:0x012f, B:56:0x0133, B:58:0x0138, B:60:0x013c, B:62:0x0146, B:63:0x0159, B:65:0x015d, B:67:0x0165, B:68:0x0176, B:70:0x017c, B:72:0x018a, B:73:0x018e, B:75:0x0198, B:76:0x019b, B:77:0x019f, B:78:0x01a8, B:79:0x01b1), top: B:88:0x0043 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m18382a(android.content.Context r6, cn.jpush.android.api.NotificationMessage r7, java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.helper.C1371a.m18382a(android.content.Context, cn.jpush.android.api.NotificationMessage, java.lang.String):void");
    }

    /* renamed from: a */
    public static void m18380a(JPushMessageReceiver jPushMessageReceiver, Context context, Intent intent) {
        CmdMessage cmdMessage;
        try {
            int intExtra = intent.getIntExtra(JThirdPlatFormInterface.KEY_CODE, -2);
            int intExtra2 = intent.getIntExtra("cmd", -2);
            String stringExtra = intent.getStringExtra(ConnectManager.MESSAGE);
            Logger.m18398d("JMessageReceiverHelper", "[callCmdMessage] code:" + intExtra + ",cmd:" + intExtra2 + ",message:" + stringExtra);
            Bundle extras = intent.getExtras();
            if (intExtra2 == -1) {
                jPushMessageReceiver.onConnected(context, false);
                return;
            }
            if (intExtra2 == 0) {
                if (intExtra == 0) {
                    jPushMessageReceiver.onRegister(context, stringExtra);
                    return;
                }
                cmdMessage = new CmdMessage(intExtra2, intExtra, stringExtra, extras);
            } else if (intExtra2 == 1) {
                jPushMessageReceiver.onConnected(context, true);
                return;
            } else if (intExtra2 != 2001) {
                if (intExtra2 != 10000) {
                    switch (intExtra2) {
                        case 2003:
                        case 2004:
                        case 2005:
                        case 2006:
                        case 2007:
                            break;
                        default:
                            switch (intExtra2) {
                                case 100001:
                                case 100002:
                                case 100003:
                                case 100004:
                                case 100005:
                                    break;
                                default:
                                    Logger.m18397dd("JMessageReceiverHelper", "unkown cmd:" + intExtra2);
                                    return;
                            }
                    }
                }
                cmdMessage = new CmdMessage(intExtra2, intExtra, stringExtra, extras);
            } else {
                return;
            }
            jPushMessageReceiver.onCommandResult(context, cmdMessage);
        } catch (Throwable th) {
            Logger.m18396e("JMessageReceiverHelper", "callCmdMessage failed:" + th.getMessage());
        }
    }

    /* renamed from: a */
    public void m18381a(Context context, JPushMessageReceiver jPushMessageReceiver, Intent intent) {
        JCoreHelper.majorExecutor(context, "JMessageReceiverHelper", new C1372a(context, jPushMessageReceiver, intent));
    }
}
