package cn.jpush.android.p152l;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.api.CallBackParams;
import cn.jpush.android.api.CustomMessage;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.NotificationMessage;
import cn.jpush.android.cache.C1352a;
import cn.jpush.android.helper.C1371a;
import cn.jpush.android.helper.C1374c;
import cn.jpush.android.helper.C1375d;
import cn.jpush.android.helper.C1384i;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.inappmessaging.download.service.InAppApkInstallReceiver;
import cn.jpush.android.local.JPushAction;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.local.JPushResponse;
import cn.jpush.android.local.ProxyActivityAction;
import cn.jpush.android.p138aa.C1302a;
import cn.jpush.android.p138aa.C1303b;
import cn.jpush.android.p138aa.C1305d;
import cn.jpush.android.p138aa.C1307f;
import cn.jpush.android.p139ab.C1308a;
import cn.jpush.android.p139ab.C1309b;
import cn.jpush.android.p139ab.C1311c;
import cn.jpush.android.p140ac.C1312a;
import cn.jpush.android.p140ac.C1315c;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p142b.C1348d;
import cn.jpush.android.p144d.C1354b;
import cn.jpush.android.p144d.C1356d;
import cn.jpush.android.p151k.C1388a;
import cn.jpush.android.p153m.C1392a;
import cn.jpush.android.p154n.C1394b;
import cn.jpush.android.p155o.C1395a;
import cn.jpush.android.p155o.C1397c;
import cn.jpush.android.p156p.C1406b;
import cn.jpush.android.p157q.C1408b;
import cn.jpush.android.p159s.C1427c;
import cn.jpush.android.p161u.C1482a;
import cn.jpush.android.p161u.C1484b;
import cn.jpush.android.p161u.C1489d;
import cn.jpush.android.p162ui.C1496b;
import cn.jpush.android.p162ui.C1497c;
import cn.jpush.android.p166y.C1526c;
import cn.jpush.android.p166y.C1530e;
import cn.jpush.android.p166y.C1531f;
import cn.jpush.android.p166y.C1534g;
import cn.jpush.android.service.JPushMessageReceiver;
import com.p416ut.device.AidConstants;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.l.a */
/* loaded from: classes.dex */
public class C1389a extends JPushAction {

    /* renamed from: a */
    private Boolean f6818a;

    /* renamed from: b */
    private Boolean f6819b;

    /* renamed from: c */
    private Context f6820c;

    /* renamed from: d */
    private C1427c f6821d;

    /* renamed from: e */
    private InAppApkInstallReceiver f6822e;

    /* renamed from: a */
    private static JSONObject m18295a(ByteBuffer byteBuffer) {
        try {
            byteBuffer.getLong();
            byte[] bArr = new byte[byteBuffer.getShort()];
            byteBuffer.get(bArr);
            String str = new String(bArr, "UTF-8");
            Logger.m18398d("JPushActionImpl", "parseBundle2Json content: " + str);
            return new JSONObject(str);
        } catch (Exception e) {
            Logger.m18388w("JPushActionImpl", "parseBundle2Json exception:" + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    private static void m18299a(Context context, int i, long j) {
        if (i != 10) {
            if (i == 34) {
                C1489d.m17761a().m17758a(context, j, JPushInterface.ErrorCode.TIMEOUT, 1, 30L);
                return;
            } else if (i != 37) {
                switch (i) {
                    case 26:
                        C1375d.m18373a().m18369a(context, j, JPushInterface.ErrorCode.TIMEOUT);
                        return;
                    case 27:
                        C1312a.m18714a().m18707b(context, j);
                        return;
                    case 28:
                    case 29:
                        break;
                    default:
                        return;
                }
            } else {
                C1348d.m18508a(context).m18509a(j, JPushInterface.ErrorCode.TIMEOUT, null);
                return;
            }
        }
        C1308a.m18756a(context, C1309b.m18739a().m18735a(j), JPushInterface.ErrorCode.TIMEOUT, j);
    }

    /* renamed from: a */
    private static void m18298a(Context context, Bundle bundle) {
        if (bundle == null) {
            Logger.m18388w("JPushActionImpl", "[setMaxNotificationNum] bundle is bull");
            return;
        }
        int i = bundle.getInt("num");
        Logger.m18397dd("JPushActionImpl", "action:setMaxNotificationNum :" + i);
        int b = C1534g.m17501b();
        Logger.m18390v("JPushActionImpl", "number in queue: " + b);
        if (i < b) {
            int i2 = b - i;
            Logger.m18390v("JPushActionImpl", "decreaseNotification:" + i2);
            C1526c.m17567c(context, i2);
        }
        C1352a.m18475c(context, i);
    }

    /* renamed from: a */
    private static void m18297a(Context context, JPushResponse jPushResponse) {
        Logger.m18397dd("JPushActionImpl", "action:handleMsg:" + jPushResponse);
        if (jPushResponse != null) {
            int cmd = jPushResponse.getCmd();
            if (cmd != 3) {
                int i = 1;
                if (cmd != 10) {
                    if (cmd != 34) {
                        switch (cmd) {
                            case 25:
                                JSONObject a = m18295a(jPushResponse.getBody());
                                if (a != null) {
                                    switch (a.optInt("cmd")) {
                                        case 56:
                                            C1348d.m18508a(context).m18504a(a);
                                            return;
                                        case 57:
                                            C1394b.m18284a().m18282a(context, a);
                                            return;
                                        case 59:
                                            m18296a(context, a);
                                            C1408b.m18203a().m18190a(context, a);
                                            return;
                                        case 60:
                                            C1526c.m17598a(context, 2, true);
                                            return;
                                        case 77:
                                            C1484b.m17793a().m17782b(context, a);
                                            return;
                                        case 78:
                                            C1484b.m17793a().m17788a(context, a);
                                            return;
                                        default:
                                            Logger.m18398d("JPushActionImpl", "Unknown command for ctrl");
                                            return;
                                    }
                                } else {
                                    return;
                                }
                            case 26:
                                C1302a aVar = new C1302a(jPushResponse);
                                C1375d.m18373a().m18369a(context, aVar.getRquestId(), aVar.m18784a());
                                return;
                            case 27:
                                C1302a aVar2 = new C1302a(jPushResponse);
                                if (aVar2.m18784a() == 0) {
                                    C1312a.m18714a().m18711a(context, jPushResponse.getRquestId());
                                    return;
                                } else {
                                    C1312a.m18714a().m18710a(context, jPushResponse.getRquestId(), aVar2.m18784a());
                                    return;
                                }
                            case 28:
                            case 29:
                                break;
                            default:
                                switch (cmd) {
                                    case 36:
                                        C1348d.m18508a(context).m18506a(new C1395a(jPushResponse));
                                        return;
                                    case 37:
                                        C1348d.m18508a(context).m18509a(jPushResponse.getRquestId(), 0, new C1397c(jPushResponse));
                                        return;
                                    default:
                                        Logger.m18388w("JPushActionImpl", "Unknown command for parsing inbound.");
                                        return;
                                }
                        }
                    } else {
                        C1303b bVar = new C1303b(jPushResponse);
                        C1489d.m17761a().m17758a(context, bVar.getRquestId(), bVar.m18783a(), bVar.m18781c(), bVar.m18782b());
                        return;
                    }
                }
                String a2 = new C1307f(jPushResponse).m18760a();
                if (jPushResponse.getCmd() != 28) {
                    i = 2;
                }
                C1308a.m18751a(context, a2, i, jPushResponse.getRquestId());
                return;
            }
            C1305d dVar = new C1305d(jPushResponse);
            if (C1352a.m18471d(context)) {
                Logger.m18398d("JPushActionImpl", "JPush was stoped");
                if (dVar.m18772a() != 20) {
                    return;
                }
            }
            C1354b.m18442a(context, dVar);
        }
    }

    /* renamed from: a */
    private static void m18296a(Context context, JSONObject jSONObject) {
        try {
            String optString = jSONObject.getJSONObject("content").optString("ids");
            if (!TextUtils.isEmpty(optString)) {
                Logger.m18398d("JPushActionImpl", "dealCancelNotification ids=" + optString);
                String[] split = optString.split(",");
                LinkedList linkedList = new LinkedList();
                for (String str : split) {
                    if (!TextUtils.isEmpty(str)) {
                        if (C1530e.m17520a(context, str)) {
                            int a = C1526c.m17578a(str, 0);
                            Logger.m18398d("JPushActionImpl", "message id:" + str + " is in local history ,try cancel notificationID : " + a);
                            if (C1526c.m17601a(context, a)) {
                                C1526c.m17559d(context, a);
                                C1374c.m18377a(split.length == 2 ? split[1] : str, 1068, context);
                            }
                        } else if (!C1530e.m17519a(context, str, null)) {
                            byte a2 = C1315c.m18700a().m18693a(context, str);
                            Logger.m18398d("JPushActionImpl", "message id:" + str + " may be ospush channel,try cancel by sdkType: " + ((int) a2));
                            if (a2 != -1) {
                                C1374c.m18375a(str, "", a2, 1069, context);
                            }
                        } else {
                            Logger.m18398d("JPushActionImpl", "dealCancelNotification , do nothing ");
                        }
                        linkedList.add(str);
                    }
                }
                C1530e.m17518a(context, linkedList);
            }
        } catch (Throwable th) {
            Logger.m18388w("JPushActionImpl", "dealCancelNotification e:" + th);
        }
    }

    /* renamed from: a */
    private boolean m18300a(Context context) {
        Boolean bool = this.f6818a;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            Logger.m18387ww("JPushActionImpl", "context is null");
            return false;
        }
        this.f6820c = context.getApplicationContext();
        this.f6818a = Boolean.valueOf(C1320a.m18638h(context));
        if (this.f6818a.booleanValue()) {
            C1406b.m18217a(context);
        }
        return this.f6818a.booleanValue();
    }

    /* renamed from: b */
    private void m18294b(Context context) {
        Logger.m18398d("JPushActionImpl", "serviceInit...");
        try {
            if (this.f6819b == null) {
                int i = 1;
                this.f6819b = true;
                if (JPushConstants.SUPPORT_DY && JConstants.SDK_VERSION_INT >= 220) {
                    JCoreHelper.updateDy(context, 2);
                }
                C1526c.m17598a(context, 0, true);
                m18289e(context);
                Logger.m18398d("JPushActionImpl", "google:false");
                int i2 = !TextUtils.isEmpty(JPushConstants.SDK_NAME) ? 2 : 0;
                if (JConstants.SDK_VERSION_INT < 220) {
                    i = 0;
                }
                if (C1392a.f6834a != JPushConstants.SDK_VERSION_CODE) {
                    i = 2;
                }
                Logger.m18398d("JPushActionImpl", "custom:" + i2 + ",dynamic:" + i);
                C1531f.m17515a().m17513a(context, null);
                JCoreHelper.reportSdkType(context, "push", i2, i, C1392a.f6834a);
                if (JPushConstants.canGetLbsInBackGround(context)) {
                    C1348d.m18508a(context).m18512a();
                }
                m18290d(context);
                m18292c(context);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    private static void m18293b(Context context, Bundle bundle) {
        if (bundle == null) {
            Logger.m18388w("JPushActionImpl", "[setSilenceTime] bundle is bull");
            return;
        }
        String string = bundle.getString("time");
        Logger.m18397dd("JPushActionImpl", "action:setSilenceTime pushTime:" + string);
        C1352a.m18473c(context, string);
    }

    /* renamed from: c */
    private void m18292c(Context context) {
        new C1482a().m17807a(context);
    }

    /* renamed from: c */
    private static void m18291c(Context context, Bundle bundle) {
        if (bundle == null) {
            Logger.m18388w("JPushActionImpl", "[setPushTime] bundle is bull");
            return;
        }
        C1352a.m18477b(context, true);
        String string = bundle.getString("time");
        if (Pattern.compile("([0-6]{0,7})_((([0-9]|1[0-9]|2[0-3])\\^([0-9]|1[0-9]|2[0-3]))|(([0-9]|1[0-9]|2[0-3])\\^([0-9]|1[0-9]|2[0-3])-)+(([0-9]|1[0-9]|2[0-3])\\^([0-9]|1[0-9]|2[0-3])))").matcher(string).matches()) {
            String g = C1352a.m18462g(context);
            if (string.equals(g)) {
                Logger.m18397dd("JPushActionImpl", "Already SetPushTime, give up - " + g);
                return;
            }
            Logger.m18397dd("JPushActionImpl", "action:setPushTime pushTime:" + string);
            C1352a.m18478b(context, string);
            return;
        }
        Logger.m18394ee("JPushActionImpl", "Invalid time format - " + string);
    }

    /* renamed from: d */
    private void m18290d(Context context) {
        if (context != null) {
            try {
                Logger.m18398d("JPushActionImpl", "start register apk install receiver");
                this.f6822e = new InAppApkInstallReceiver();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                intentFilter.addDataScheme("package");
                context.registerReceiver(this.f6822e, intentFilter, context.getPackageName() + JPushInterface.PUSH_MESSAGE_PERMISSION_POSTFIX, null);
            } catch (Throwable th) {
                Logger.m18388w("JPushActionImpl", "register apk install receiver failed, " + th.getMessage());
            }
        }
    }

    /* renamed from: e */
    private void m18289e(Context context) {
        try {
            Class.forName("cn.jpush.android.dy.JPushThirdDyManager").getDeclaredMethod("update", Context.class).invoke(null, context);
        } catch (Throwable unused) {
        }
    }

    @Override // cn.jpush.android.local.JPushAction
    public Object beforLogin(Context context, String str, int i, String str2) {
        String str3;
        String str4;
        m18300a(context);
        if (context == null) {
            str3 = "JPushActionImpl";
            str4 = "context was null";
        } else if (TextUtils.isEmpty(str2)) {
            str3 = "JPushActionImpl";
            str4 = " filed name was empty";
        } else {
            if ("platformtype".equals(str2)) {
                if (i >= 16) {
                    return Byte.valueOf(C1315c.m18700a().m18683e(context));
                }
            } else if ("platformregid".equals(str2)) {
                return C1315c.m18700a().m18682f(context);
            }
            return null;
        }
        Logger.m18396e(str3, str4);
        return null;
    }

    @Override // cn.jpush.android.local.JPushAction
    public ProxyActivityAction getPopWinActivity(Context context) {
        return new C1496b();
    }

    @Override // cn.jpush.android.local.JPushAction
    public ProxyActivityAction getPushActivity(Context context) {
        return new C1497c();
    }

    @Override // cn.jpush.android.local.JPushAction
    public String getSdkVersion(String str) {
        return C1392a.f6835b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:199:0x04b0, code lost:
        if (r12 == 2001) goto L_0x04b6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x04b2, code lost:
        if (r12 == 0) goto L_0x04b6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x04b4, code lost:
        if (r12 != 2002) goto L_0x04f7;
     */
    @Override // cn.jpush.android.local.JPushAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object handleAction(android.content.Context r11, java.lang.String r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 2169
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p152l.C1389a.handleAction(android.content.Context, java.lang.String, java.lang.Object):java.lang.Object");
    }

    @Override // cn.jpush.android.local.JPushAction
    public void handleNotificationIntent(Context context, Intent intent) {
        C1356d a = C1526c.m17594a(context, intent);
        Logger.m18392i("JPushActionImpl", "handleNotificationIntent:" + a);
        if (JPushInterface.ACTION_NOTIFICATION_OPENED.equals(intent.getAction()) && a.f6720l != 1) {
            if (a.f6673ad == 0) {
                C1374c.m18377a(a.f6711c, AidConstants.EVENT_REQUEST_STARTED, context);
            } else {
                JPushInterface.reportNotificationOpened(context, a.f6711c, a.f6673ad);
            }
            int f = C1526c.m17550f(context, a);
            Logger.m18398d("JPushActionImpl", "is deep link:" + f);
            if (f == 2) {
                if (C1384i.m18322f()) {
                    C1526c.m17553e(context, a);
                    return;
                }
                return;
            }
        }
        C1526c.m17585a(context, intent.getAction(), a, intent);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onActivityLifeCallback(Activity activity, String str) {
        try {
            if (this.f6821d == null) {
                this.f6821d = new C1427c();
            }
            char c = 65535;
            switch (str.hashCode()) {
                case -1897185151:
                    if (str.equals("started")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1884319283:
                    if (str.equals("stopped")) {
                        c = 3;
                        break;
                    }
                    break;
                case -995321554:
                    if (str.equals("paused")) {
                        c = 2;
                        break;
                    }
                    break;
                case 1097547223:
                    if (str.equals("resumed")) {
                        c = 1;
                        break;
                    }
                    break;
                case 1986762265:
                    if (str.equals("destroyed")) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    this.f6821d.m18069b(activity);
                    return;
                case 1:
                    this.f6821d.m18067c(activity);
                    C1388a.m18301d(activity);
                    return;
                case 2:
                    this.f6821d.m18066d(activity);
                    return;
                case 3:
                    this.f6821d.m18065e(activity);
                    return;
                case 4:
                    this.f6821d.m18064f(activity);
                    return;
                default:
                    return;
            }
        } catch (Throwable th) {
            Logger.m18388w("JPushActionImpl", "onActivityLifeCallback failed. " + th.getMessage());
        }
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onInAppMessageArrived(Context context, NotificationMessage notificationMessage) {
        C1371a.m18382a(context, notificationMessage, JPushInterface.ACTION_IN_APP_MSG_RECEIVED);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onInAppMessageClick(Context context, NotificationMessage notificationMessage) {
        C1371a.m18382a(context, notificationMessage, JPushInterface.ACTION_IN_APP_MSG_CLICK);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onJPushMessageReceive(Context context, JPushMessageReceiver jPushMessageReceiver, Intent intent) {
        C1371a.m18385a().m18381a(context.getApplicationContext(), jPushMessageReceiver, intent);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onMessage(Context context, CustomMessage customMessage) {
        C1371a.m18383a(context, customMessage);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onMultiAction(Context context, Intent intent) {
        C1371a.m18384a(context, intent);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onNotifyMessageArrived(Context context, NotificationMessage notificationMessage) {
        C1371a.m18382a(context, notificationMessage, JPushInterface.ACTION_NOTIFICATION_RECEIVED);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onNotifyMessageOpened(Context context, NotificationMessage notificationMessage) {
        C1371a.m18382a(context, notificationMessage, JPushInterface.ACTION_NOTIFICATION_OPENED);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onTagAliasResponse(Context context, long j, int i, Intent intent) {
        C1311c.m18728a().m18723a(context.getApplicationContext(), j, i, intent);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void setAliasAndTags(Context context, String str, Set<String> set, CallBackParams callBackParams) {
        C1308a.m18749a(context, str, set, callBackParams);
    }
}
