package cn.jiguang.p096bb;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.android.IDataShare;
import cn.jiguang.internal.ActionManager;
import cn.jiguang.internal.JConstants;
import cn.jiguang.internal.JCoreInternalHelper;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p103bi.C1106h;
import cn.jiguang.p116f.C1180a;
import cn.jpush.android.service.DataShare;
import cn.jpush.android.service.JCommonService;
import cn.jpush.android.service.PushReceiver;
import java.util.HashMap;
import java.util.Map;

/* renamed from: cn.jiguang.bb.e */
/* loaded from: classes.dex */
public class C1031e {

    /* renamed from: a */
    private static C1031e f5590a;

    /* renamed from: b */
    private static Map<String, String> f5591b = new HashMap();

    private C1031e() {
    }

    /* renamed from: a */
    private Bundle m20369a(String str, String str2, Bundle bundle, String str3) {
        String str4 = str + "." + str2;
        try {
            IDataShare instance = DataShare.getInstance(str3);
            if (instance != null) {
                C1037c.m20344c("JMessenger", "sendByAidl, " + str4);
                if ("INTERNAL_API".equals(str)) {
                    return instance.execute(str, str2, bundle);
                }
                instance.onAction(str, str2, bundle);
                return new Bundle();
            }
            C1037c.m20344c("JMessenger", str3 + "'s aidl not found, " + str4);
            return null;
        } catch (Throwable th) {
            C1037c.m20337g("JMessenger", "sendByAidl, " + str4 + ", e=" + th);
            return null;
        }
    }

    /* renamed from: a */
    public static C1031e m20374a() {
        if (f5590a == null) {
            synchronized (C1031e.class) {
                if (f5590a == null) {
                    f5590a = new C1031e();
                }
            }
        }
        return f5590a;
    }

    /* renamed from: a */
    private static String m20372a(Context context, String str) {
        StringBuilder sb;
        String str2 = f5591b.get(str);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        String str3 = context.getPackageName() + JConstants.DATA_PROVIDER_SUFFIX;
        ProviderInfo a = C1180a.m19498a(context, context.getPackageName(), str3);
        String str4 = null;
        if (str.equals(a != null ? a.processName : null)) {
            sb = new StringBuilder();
        } else {
            str3 = context.getPackageName() + ".DownloadProvider";
            ProviderInfo a2 = C1180a.m19498a(context, context.getPackageName(), str3);
            if (a2 != null) {
                str4 = a2.processName;
            }
            if (!str.equals(str4)) {
                return "";
            }
            sb = new StringBuilder();
        }
        sb.append("content://");
        sb.append(str3);
        sb.append("/");
        String sb2 = sb.toString();
        f5591b.put(str, sb2);
        return sb2;
    }

    /* renamed from: a */
    private boolean m20373a(Context context, Class cls, String str, Bundle bundle) {
        Intent intent;
        if (cls == null) {
            return false;
        }
        String str2 = cls.getName() + "." + str;
        try {
            intent = new Intent();
            intent.setClass(context, cls);
            intent.setAction(str);
            intent.setPackage(context.getPackageName());
            if (bundle != null) {
                intent.putExtras(bundle);
            }
        } catch (Throwable th) {
            C1037c.m20337g("JMessenger", "sendByComponent, " + str2 + " e=" + th);
        }
        if (BroadcastReceiver.class.isAssignableFrom(cls)) {
            context.sendBroadcast(intent);
            C1037c.m20344c("JMessenger", "sendByReceiver, " + str2);
            return true;
        }
        if (Service.class.isAssignableFrom(cls)) {
            if (context.startService(intent) != null) {
                C1037c.m20344c("JMessenger", "sendByService, " + str2);
                return true;
            }
            C1037c.m20337g("JMessenger", "startService, " + str2 + ", can't find component");
        }
        return false;
    }

    /* renamed from: b */
    private Bundle m20367b(Context context, String str, String str2, Bundle bundle, String str3) {
        String str4 = str + "." + str2;
        try {
            if (Build.VERSION.SDK_INT < 11) {
                return null;
            }
            String a = m20372a(context, str3);
            if (!TextUtils.isEmpty(a)) {
                Uri parse = Uri.parse(a);
                C1037c.m20344c("JMessenger", "sendByProvider, uri=" + a + ", " + str4);
                return context.getContentResolver().call(parse, str, str2, bundle);
            }
            C1037c.m20344c("JMessenger", "uri is null, check provider config");
            return null;
        } catch (Throwable th) {
            C1037c.m20337g("JMessenger", "provider call:" + th);
            return null;
        }
    }

    /* renamed from: a */
    public Bundle m20370a(Context context, String str, String str2, Bundle bundle, String str3) {
        if (TextUtils.isEmpty(str3)) {
            return null;
        }
        String a = C1180a.m19505a(context);
        if (TextUtils.isEmpty(a)) {
            return null;
        }
        if (a.equals(str3)) {
            return m20368b(context, str, str2, bundle);
        }
        Bundle a2 = m20369a(str, str2, bundle, str3);
        if (a2 != null) {
            return a2;
        }
        Bundle b = m20367b(context, str, str2, bundle, str3);
        if (b != null) {
            return b;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005e A[Catch: Throwable -> 0x0065, TRY_LEAVE, TryCatch #1 {Throwable -> 0x0065, blocks: (B:15:0x0056, B:18:0x005e), top: B:28:0x0056 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m20371a(android.content.Context r12, java.lang.String r13, java.lang.String r14, android.os.Bundle r15) {
        /*
            r11 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r13)
            java.lang.String r1 = "."
            r0.append(r1)
            r0.append(r14)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.Class r2 = java.lang.Class.forName(r13)     // Catch: Throwable -> 0x0035
            java.lang.Class<android.app.Service> r3 = android.app.Service.class
            boolean r3 = r3.isAssignableFrom(r2)     // Catch: Throwable -> 0x0033
            if (r3 == 0) goto L_0x0026
            java.lang.String r1 = cn.jiguang.p116f.C1180a.m19501a(r12, r13)     // Catch: Throwable -> 0x0033
            goto L_0x0050
        L_0x0026:
            java.lang.Class<android.content.BroadcastReceiver> r3 = android.content.BroadcastReceiver.class
            boolean r3 = r3.isAssignableFrom(r2)     // Catch: Throwable -> 0x0033
            if (r3 == 0) goto L_0x0050
            java.lang.String r1 = cn.jiguang.p116f.C1180a.m19492b(r12, r13)     // Catch: Throwable -> 0x0033
            goto L_0x0050
        L_0x0033:
            r3 = move-exception
            goto L_0x0037
        L_0x0035:
            r3 = move-exception
            r2 = r1
        L_0x0037:
            java.lang.String r4 = "JMessenger"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r0)
            java.lang.String r6 = " meet e:"
            r5.append(r6)
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            cn.jiguang.p097bc.C1037c.m20344c(r4, r3)
        L_0x0050:
            r10 = r1
            r5 = r11
            r6 = r12
            r7 = r13
            r8 = r14
            r9 = r15
            android.os.Bundle r13 = r5.m20370a(r6, r7, r8, r9, r10)     // Catch: Throwable -> 0x0065
            r1 = 1
            if (r13 == 0) goto L_0x005e
            return r1
        L_0x005e:
            boolean r12 = r11.m20373a(r12, r2, r14, r15)     // Catch: Throwable -> 0x0065
            if (r12 == 0) goto L_0x0084
            return r1
        L_0x0065:
            r12 = move-exception
            java.lang.String r13 = "JMessenger"
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r15 = "send, "
            r14.append(r15)
            r14.append(r0)
            java.lang.String r15 = " meet e:"
            r14.append(r15)
            r14.append(r12)
            java.lang.String r12 = r14.toString()
            cn.jiguang.p097bc.C1037c.m20337g(r13, r12)
        L_0x0084:
            java.lang.String r12 = "JMessenger"
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r14 = "send all failed, "
            r13.append(r14)
            r13.append(r0)
            java.lang.String r13 = r13.toString()
            cn.jiguang.p097bc.C1037c.m20335i(r12, r13)
            r12 = 0
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p096bb.C1031e.m20371a(android.content.Context, java.lang.String, java.lang.String, android.os.Bundle):boolean");
    }

    /* renamed from: b */
    public Bundle m20368b(Context context, String str, String str2, Bundle bundle) {
        try {
            C1037c.m20344c("JMessenger", "directHandle, " + str + "." + str2);
            if (!"INTERNAL_API".equals(str)) {
                Class<?> cls = Class.forName(str);
                if (!BroadcastReceiver.class.isAssignableFrom(cls) && !Service.class.isAssignableFrom(cls)) {
                    C1037c.m20335i("JMessenger", "directHandle, not support " + str + "." + str2);
                    return null;
                } else if (JCommonService.class.isAssignableFrom(cls)) {
                    C1037c.m20344c("JMessenger", "JCommonService handle succeed," + str + "." + str2);
                    JCoreInternalHelper.getInstance().onEvent(context, JConstants.SDK_TYPE, 2, true, str2, bundle, new Object[0]);
                    return new Bundle();
                } else {
                    Intent intent = new Intent(str2);
                    intent.setClass(context, cls);
                    if (bundle != null) {
                        intent.putExtras(bundle);
                    }
                    intent.setPackage(context.getPackageName());
                    intent.addCategory(context.getPackageName());
                    if (PushReceiver.class.isAssignableFrom(cls)) {
                        C1037c.m20344c("JMessenger", "PushReceiver handle succeed," + str + "." + str2);
                        ActionManager.getInstance().handleMessage(context, bundle != null ? bundle.getString("sdktype") : null, intent);
                    } else if (BroadcastReceiver.class.isAssignableFrom(cls)) {
                        C1037c.m20344c("JMessenger", "Receiver onReceive," + str + "." + str2);
                        ((BroadcastReceiver) cls.newInstance()).onReceive(context, intent);
                    } else {
                        C1037c.m20344c("JMessenger", "Service onStartCommand," + str + "." + str2);
                        ((Service) cls.newInstance()).onStartCommand(intent, 0, 0);
                    }
                    return new Bundle();
                }
            } else if (str2.equals("isTcpLoggedIn")) {
                boolean d = C1106h.m19962a().m19940d();
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("state", d);
                return bundle2;
            } else {
                C1037c.m20335i("JMessenger", "directHandle, not support " + str + "." + str2);
                return null;
            }
        } catch (Throwable th) {
            C1037c.m20335i("JMessenger", "directHandle e:" + th);
            return null;
        }
    }
}
