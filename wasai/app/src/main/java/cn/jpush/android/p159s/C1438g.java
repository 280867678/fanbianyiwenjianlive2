package cn.jpush.android.p159s;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.widget.Toast;
import cn.jpush.android.cache.C1352a;
import cn.jpush.android.helper.C1374c;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p141ad.C1322b;
import cn.jpush.android.p144d.C1356d;
import cn.jpush.android.p156p.C1406b;
import cn.jpush.android.p157q.C1407a;
import cn.jpush.android.p157q.C1408b;
import cn.jpush.android.p158r.C1416d;
import cn.jpush.android.p158r.C1423h;
import cn.jpush.android.p161u.C1482a;
import cn.jpush.android.p162ui.PushActivity;
import cn.jpush.android.p163v.C1508c;
import cn.jpush.android.p166y.C1526c;
import cn.jpush.android.service.JNotifyActivity;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.s.g */
/* loaded from: classes.dex */
public class C1438g {

    /* renamed from: a */
    private static long f6993a;

    /* renamed from: b */
    private static int f6994b;

    /* renamed from: c */
    private static Map<String, String> f6995c = new HashMap();

    /* renamed from: d */
    private static Map<String, String> f6996d = new HashMap();

    /* JADX WARN: Removed duplicated region for block: B:17:0x002c A[Catch: Throwable -> 0x0025, TryCatch #2 {Throwable -> 0x0025, blocks: (B:12:0x0022, B:17:0x002c, B:18:0x002e, B:20:0x0038, B:22:0x003e, B:24:0x0048, B:28:0x006c, B:29:0x0074, B:31:0x007a, B:33:0x00a2), top: B:41:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038 A[Catch: Throwable -> 0x0025, TryCatch #2 {Throwable -> 0x0025, blocks: (B:12:0x0022, B:17:0x002c, B:18:0x002e, B:20:0x0038, B:22:0x003e, B:24:0x0048, B:28:0x006c, B:29:0x0074, B:31:0x007a, B:33:0x00a2), top: B:41:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a2 A[Catch: Throwable -> 0x0025, TRY_LEAVE, TryCatch #2 {Throwable -> 0x0025, blocks: (B:12:0x0022, B:17:0x002c, B:18:0x002e, B:20:0x0038, B:22:0x003e, B:24:0x0048, B:28:0x006c, B:29:0x0074, B:31:0x007a, B:33:0x00a2), top: B:41:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0022 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m18022a(android.content.Context r9, int r10, long r11) {
        /*
            r0 = 0
            if (r9 != 0) goto L_0x0004
            return r0
        L_0x0004:
            r1 = 0
            java.lang.String r3 = cn.jpush.android.cache.C1352a.m18449p(r9)     // Catch: Throwable -> 0x001e
            java.lang.String r4 = ","
            java.lang.String[] r3 = r3.split(r4)     // Catch: Throwable -> 0x001e
            r4 = r3[r0]     // Catch: Throwable -> 0x001e
            int r4 = java.lang.Integer.parseInt(r4)     // Catch: Throwable -> 0x001e
            r5 = 1
            r3 = r3[r5]     // Catch: Throwable -> 0x001f
            long r5 = java.lang.Long.parseLong(r3)     // Catch: Throwable -> 0x001f
            goto L_0x0020
        L_0x001e:
            r4 = 0
        L_0x001f:
            r5 = r1
        L_0x0020:
            if (r4 != 0) goto L_0x0028
            int r4 = cn.jpush.android.p159s.C1438g.f6994b     // Catch: Throwable -> 0x0025
            goto L_0x0028
        L_0x0025:
            r9 = move-exception
            goto L_0x00b3
        L_0x0028:
            int r3 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r3 != 0) goto L_0x002e
            long r5 = cn.jpush.android.p159s.C1438g.f6993a     // Catch: Throwable -> 0x0025
        L_0x002e:
            long r7 = java.lang.System.currentTimeMillis()     // Catch: Throwable -> 0x0025
            boolean r3 = cn.jpush.android.p141ad.C1322b.m18622a(r7, r5)     // Catch: Throwable -> 0x0025
            if (r3 == 0) goto L_0x00a2
            cn.jpush.android.p159s.C1438g.f6994b = r4     // Catch: Throwable -> 0x0025
            cn.jpush.android.p159s.C1438g.f6993a = r5     // Catch: Throwable -> 0x0025
            if (r10 != 0) goto L_0x0046
            java.lang.String r9 = "InAppHelper"
            java.lang.String r10 = "inApp count is 0, not limit count"
            cn.jpush.android.helper.Logger.m18398d(r9, r10)     // Catch: Throwable -> 0x0025
            goto L_0x0068
        L_0x0046:
            if (r4 < r10) goto L_0x0068
            java.lang.String r9 = "InAppHelper"
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: Throwable -> 0x0025
            r11.<init>()     // Catch: Throwable -> 0x0025
            java.lang.String r12 = "inApp message count limit,inAppLastCount:"
            r11.append(r12)     // Catch: Throwable -> 0x0025
            r11.append(r4)     // Catch: Throwable -> 0x0025
            java.lang.String r12 = ",inAppLimitCount:"
            r11.append(r12)     // Catch: Throwable -> 0x0025
            r11.append(r10)     // Catch: Throwable -> 0x0025
            java.lang.String r10 = r11.toString()     // Catch: Throwable -> 0x0025
            cn.jpush.android.helper.Logger.m18398d(r9, r10)     // Catch: Throwable -> 0x0025
            r9 = -1
            return r9
        L_0x0068:
            int r9 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r9 != 0) goto L_0x0074
            java.lang.String r9 = "InAppHelper"
            java.lang.String r10 = "inApp interval is 0, not limit time"
            cn.jpush.android.helper.Logger.m18398d(r9, r10)     // Catch: Throwable -> 0x0025
            goto L_0x00cd
        L_0x0074:
            long r9 = r7 - r5
            int r1 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r1 > 0) goto L_0x00cd
            java.lang.String r9 = "InAppHelper"
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: Throwable -> 0x0025
            r10.<init>()     // Catch: Throwable -> 0x0025
            java.lang.String r1 = "inApp message time limit,inAppLastTime:"
            r10.append(r1)     // Catch: Throwable -> 0x0025
            r10.append(r5)     // Catch: Throwable -> 0x0025
            java.lang.String r1 = ",currentTime:"
            r10.append(r1)     // Catch: Throwable -> 0x0025
            r10.append(r7)     // Catch: Throwable -> 0x0025
            java.lang.String r1 = ",inAppLimitInterval:"
            r10.append(r1)     // Catch: Throwable -> 0x0025
            r10.append(r11)     // Catch: Throwable -> 0x0025
            java.lang.String r10 = r10.toString()     // Catch: Throwable -> 0x0025
            cn.jpush.android.helper.Logger.m18398d(r9, r10)     // Catch: Throwable -> 0x0025
            r9 = -2
            return r9
        L_0x00a2:
            cn.jpush.android.p159s.C1438g.f6994b = r0     // Catch: Throwable -> 0x0025
            cn.jpush.android.p159s.C1438g.f6993a = r1     // Catch: Throwable -> 0x0025
            java.lang.String r10 = "InAppHelper"
            java.lang.String r11 = "is a new day,reset inAppState"
            cn.jpush.android.helper.Logger.m18398d(r10, r11)     // Catch: Throwable -> 0x0025
            java.lang.String r10 = "0,0"
            cn.jpush.android.cache.C1352a.m18459h(r9, r10)     // Catch: Throwable -> 0x0025
            goto L_0x00cd
        L_0x00b3:
            java.lang.String r10 = "InAppHelper"
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "getSSPState error:"
            r11.append(r12)
            java.lang.String r9 = r9.getMessage()
            r11.append(r9)
            java.lang.String r9 = r11.toString()
            cn.jpush.android.helper.Logger.m18388w(r10, r9)
        L_0x00cd:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p159s.C1438g.m18022a(android.content.Context, int, long):int");
    }

    /* renamed from: a */
    private static String m18024a() {
        String str = "";
        Iterator<String> it2 = f6995c.values().iterator();
        if (it2.hasNext()) {
            str = it2.next();
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        Iterator<String> it3 = f6995c.keySet().iterator();
        return it3.hasNext() ? it3.next() : str;
    }

    /* renamed from: a */
    public static void m18023a(Context context) {
        long j;
        if (context != null) {
            try {
                long currentTimeMillis = System.currentTimeMillis();
                int i = 0;
                int i2 = 1;
                try {
                    String[] split = C1352a.m18449p(context).split(",");
                    i = Integer.parseInt(split[0]);
                    j = Long.parseLong(split[1]);
                } catch (Throwable unused) {
                    j = 0;
                }
                if (i == 0) {
                    i = f6994b;
                }
                if (j == 0) {
                    j = f6993a;
                }
                if (C1322b.m18622a(currentTimeMillis, j)) {
                    i2 = 1 + i;
                }
                f6994b = i2;
                f6993a = currentTimeMillis;
                Logger.m18398d("InAppHelper", "setInAppState inAppCount:" + i2 + ",inAppTime:" + currentTimeMillis);
                StringBuilder sb = new StringBuilder();
                sb.append(i2);
                sb.append(",");
                sb.append(currentTimeMillis);
                C1352a.m18459h(context, sb.toString());
            } catch (Throwable th) {
                Logger.m18388w("InAppHelper", "setInAppLastState error:" + th.getMessage());
            }
        }
    }

    /* renamed from: a */
    private static void m18020a(Context context, Intent intent) {
        if ("com.mt.mtxx.mtxx".equals(context.getPackageName())) {
            intent.putExtra("infoProvider", "JPush");
        }
    }

    /* renamed from: a */
    public static void m18019a(Context context, C1356d dVar) {
        try {
            String str = dVar.f6693ax;
            String str2 = dVar.f6694ay;
            long currentTimeMillis = System.currentTimeMillis();
            String d = C1320a.m18645d(str + str2);
            Logger.m18398d("InAppHelper", "in-app message contentMd5: " + d);
            if (!TextUtils.isEmpty(d)) {
                C1406b.m18213a(context, d, currentTimeMillis);
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppHelper", "setLatestInAppInfo failed, " + th.getMessage());
        }
    }

    /* renamed from: a */
    public static void m18016a(Context context, String str) {
        try {
            if ((context instanceof Activity) && C1320a.m18647d(context).equals(context.getPackageName())) {
                Toast.makeText(context, str, 1).show();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m18015a(Context context, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("funName", str);
            }
            if (context == null) {
                context = JPushConstants.mApplicationContext;
            }
            C1374c.m18376a(str2, 1257, jSONObject.toString(), context);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static synchronized void m18014a(String str, int i, boolean z) {
        synchronized (C1438g.class) {
            if (TextUtils.isEmpty(str)) {
                Logger.m18388w("InAppHelper", "[updateCurrentPage] pageName is null");
                return;
            }
            if (z) {
                if (i == 0 && !f6995c.isEmpty()) {
                    f6996d.putAll(f6995c);
                }
                if (f6995c.containsKey(str)) {
                    f6995c.clear();
                }
                if (i == 1) {
                    f6995c.put(str, f6996d.get(str));
                }
            } else if (i == 1) {
                Iterator<String> it2 = f6995c.keySet().iterator();
                if (it2.hasNext()) {
                    f6995c.put(it2.next(), str);
                }
            } else {
                Iterator<String> it3 = f6995c.keySet().iterator();
                if (it3.hasNext()) {
                    String next = it3.next();
                    if (str.equals(f6995c.get(next))) {
                        f6995c.put(next, "");
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private static boolean m18021a(Context context, int i, String str, C1356d dVar) {
        if (TextUtils.isEmpty(str) || context == null) {
            Logger.m18398d("InAppHelper", "link uri is empty, url: " + str + ", context: " + context);
            return false;
        }
        Logger.m18398d("InAppHelper", "[openWebUri], urlOpenType: " + i + ", url: " + str);
        try {
            Intent intent = new Intent();
            intent.addFlags(268435456);
            switch (i) {
                case 0:
                    if (m18000f(context)) {
                        intent.setClass(context, PushActivity.class);
                        if (dVar != null) {
                            dVar.f6637U = str;
                            intent.putExtra(PushActivity.FROM_OTHER_WAY, true);
                            intent.putExtra("msg_data", dVar.m18420c());
                        }
                        if (Build.VERSION.SDK_INT >= 11) {
                            intent.addFlags(NTLMConstants.FLAG_NEGOTIATE_128_BIT_ENCRYPTION);
                            break;
                        }
                    } else {
                        Logger.m18387ww("InAppHelper", "please check layout file jpush_webview_layout.xml!");
                        throw new Throwable("not found layout file jpush_webview_layout.xml");
                    }
                    break;
                case 1:
                    if (C1320a.m18646d(context, "com.android.browser")) {
                        intent.setAction("android.intent.action.VIEW");
                        intent.setData(Uri.parse(str));
                        intent.setClassName("com.android.browser", "com.android.browser.BrowserActivity");
                        m18020a(context, intent);
                        break;
                    } else {
                        Logger.m18397dd("InAppHelper", "not found com.android.browser,user will choose other browser");
                        throw new Throwable("not found com.android.browser,user will choose other browser");
                    }
            }
            context.startActivity(intent);
            return true;
        } catch (Throwable th) {
            Logger.m18388w("InAppHelper", "first open url failed, use browser open again. " + th.getMessage());
            try {
                try {
                    if (C1320a.m18646d(context, "com.android.browser")) {
                        Intent intent2 = new Intent();
                        intent2.setAction("android.intent.action.VIEW");
                        intent2.setData(Uri.parse(str));
                        intent2.setFlags(268435456);
                        intent2.setClassName("com.android.browser", "com.android.browser.BrowserActivity");
                        m18020a(context, intent2);
                        context.startActivity(intent2);
                        return true;
                    }
                    Logger.m18397dd("InAppHelper", "not found com.android.browser,user will choose other browser");
                    throw new Throwable("not found com.android.browser,user will choose other browser");
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    Logger.m18398d("InAppHelper", "[openWebUri] start fail uri error:" + th2.getMessage());
                    return false;
                }
            } catch (Throwable unused) {
                Intent parseUri = Intent.parseUri(str, 0);
                parseUri.setFlags(268435456);
                m18020a(context, parseUri);
                context.startActivity(parseUri);
                return true;
            }
        }
    }

    /* renamed from: a */
    public static boolean m18018a(Context context, C1508c cVar) {
        String l;
        String l2;
        String l3;
        String l4;
        if (context == null || cVar == null) {
            Logger.m18388w("InAppHelper", "deep link open with unexpected error, context: " + context + ", message: " + cVar);
            if (cVar != null) {
                m18015a(context, "deepLinkOpen", cVar.m17697l());
            }
            return false;
        } else if (!TextUtils.isEmpty(cVar.f7237b) || cVar.f7254s) {
            try {
                if (cVar.m17698k() == 2) {
                    Logger.m18398d("InAppHelper", "open wechat mini program");
                    m18006c(context, cVar);
                } else {
                    Logger.m18398d("InAppHelper", "in-app open deeplink, targetPkg:" + cVar.f7240e + ", forNewUser: " + cVar.f7242g);
                    if (!TextUtils.isEmpty(cVar.f7240e)) {
                        if (C1320a.m18669a(context, cVar.f7240e, !cVar.f7242g ? cVar.f7237b : "")) {
                            Logger.m18398d("InAppHelper", "p installed, targetPkgName: " + cVar.f7240e);
                            if (cVar.f7242g) {
                                Logger.m18388w("InAppHelper", "link for new user, p installed not download");
                                C1374c.m18377a(cVar.m17697l(), 1248, context);
                            } else if (m18011b(context, cVar)) {
                                l4 = cVar.m17697l();
                                C1374c.m18377a(l4, 1214, context);
                            } else {
                                l3 = cVar.m17697l();
                                C1374c.m18377a(l3, 1215, context);
                            }
                        } else if (!cVar.f7242g) {
                            C1374c.m18377a(cVar.m17697l(), 1216, context);
                            Logger.m18398d("InAppHelper", "app not installed,fail_handle_type:" + cVar.f7238c + ",fail_handle_url:" + cVar.f7239d);
                            if (cVar.f7238c != 1) {
                                C1374c.m18377a(cVar.m17697l(), 1301, context);
                            } else if (TextUtils.isEmpty(cVar.f7239d)) {
                                Logger.m18388w("InAppHelper", "fail_handle_url is empty");
                            } else {
                                cVar.f7237b = cVar.f7239d;
                                if (m18011b(context, cVar)) {
                                    C1374c.m18377a(cVar.m17697l(), 1217, context);
                                } else {
                                    C1374c.m18377a(cVar.m17697l(), 1218, context);
                                }
                            }
                        } else if (m18003d(context, cVar)) {
                            l2 = cVar.m17697l();
                            C1374c.m18377a(l2, 1300, context);
                        } else {
                            l = cVar.m17697l();
                            C1374c.m18377a(l, 1299, context);
                        }
                    } else if (cVar.f7242g) {
                        if (m18003d(context, cVar)) {
                            l2 = cVar.m17697l();
                            C1374c.m18377a(l2, 1300, context);
                        } else {
                            l = cVar.m17697l();
                            C1374c.m18377a(l, 1299, context);
                        }
                    } else if (m18011b(context, cVar)) {
                        l4 = cVar.m17697l();
                        C1374c.m18377a(l4, 1214, context);
                    } else {
                        l3 = cVar.m17697l();
                        C1374c.m18377a(l3, 1215, context);
                    }
                }
                return true;
            } catch (Throwable th) {
                C1374c.m18377a(cVar.m17697l(), 1294, context);
                Logger.m18388w("InAppHelper", "url failed:" + th.getMessage());
                return false;
            }
        } else {
            Logger.m18388w("InAppHelper", "is not deep link in-app message");
            C1374c.m18377a(cVar.m17697l(), 1293, context);
            return false;
        }
    }

    /* renamed from: b */
    private static int m18008b(Context context, String str, String str2) {
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, str2, context.getPackageName());
    }

    /* renamed from: b */
    public static String m18013b(Context context) {
        return C1352a.m18448q(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
        r0.f7243h = r3.optString("n_target_app_name", "");
        r0.f7244i = r3.optString("n_target_app_icon", "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
        if (r3.optInt("n_no_swipe_cancel", 0) != 0) goto L_0x006c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006a, code lost:
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006c, code lost:
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006d, code lost:
        r0.f7245j = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0075, code lost:
        if (r3.optInt("n_use_range", 0) == 0) goto L_0x0079;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0077, code lost:
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0079, code lost:
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007a, code lost:
        r0.f7246k = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0082, code lost:
        if (r3.optInt("n_install_type", 0) != 0) goto L_0x0086;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0084, code lost:
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0086, code lost:
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0087, code lost:
        r0.f7247l = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008f, code lost:
        if (r3.optInt("n_fail_install_type", 0) != 0) goto L_0x0093;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0091, code lost:
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0093, code lost:
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0094, code lost:
        r0.f7248m = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009c, code lost:
        if (r3.optInt("n_pop_grant_win", 0) != 0) goto L_0x009f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009e, code lost:
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009f, code lost:
        r0.f7249n = r9;
        cn.jpush.android.helper.Logger.m18398d("InAppHelper", "in-app h5 download apk, inAppData: " + r0.toString());
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m18012b(android.content.Context r8, cn.jpush.android.p144d.C1356d r9) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p159s.C1438g.m18012b(android.content.Context, cn.jpush.android.d.d):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m18010b(Context context, C1508c cVar, boolean z) {
        C1407a.m18206a(context).m18205a(C1416d.m18153d().m18149a(cVar.m17697l()).m18143e(cVar.f7240e).m18145c(cVar.f7243h).m18144d(cVar.f7244i).m18147b(cVar.f7237b).m18146b(cVar.f7246k).m18150a(z ? 1 : 0).m18148a(cVar.f7245j).m18151a());
    }

    /* renamed from: b */
    public static boolean m18011b(Context context, C1508c cVar) {
        if (context == null || cVar == null) {
            return false;
        }
        try {
            return (TextUtils.isEmpty(cVar.f7237b) || !cVar.f7237b.startsWith("http")) ? C1526c.m17583a(context, cVar.f7237b, cVar.f7240e) : m18021a(context, cVar.f7241f, cVar.f7237b, cVar.m17690s());
        } catch (Throwable th) {
            Logger.m18388w("InAppHelper", "open deeplink failed, error: " + th.getMessage());
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m18009b(Context context, String str) {
        if (context == null) {
            Logger.m18388w("InAppHelper", "[checkInBlackList] context is null");
            return false;
        } else if (!C1482a.m17803b(context)) {
            Logger.m18398d("InAppHelper", "[checkInBlackList] request black list not completed");
            return true;
        } else {
            List<String> d = C1482a.m17800d(context);
            if (d != null && !d.isEmpty()) {
                return d.contains(str);
            }
            Logger.m18398d("InAppHelper", "no blacklist and check whitelist");
            return !m18005c(context, str);
        }
    }

    /* renamed from: c */
    public static void m18007c(Context context) {
        if (context == null) {
            Logger.m18387ww("InAppHelper", "context is null");
        } else if (!C1320a.m18672a(context, JNotifyActivity.class)) {
            Logger.m18394ee("InAppHelper", "AndroidManifest.xml missing required activity: " + JNotifyActivity.class.getCanonicalName());
        } else {
            if (!C1320a.m18652c(context)) {
                Logger.m18397dd("InAppHelper", "no draw overlay permission");
            }
            boolean i = C1320a.m18636i(context);
            C1406b.f6885c = i;
            int i2 = -1;
            if (i) {
                i2 = C1423h.m18099a(context);
            }
            if (i2 == 0) {
                Logger.m18397dd("InAppHelper", "can install apk by system");
            } else {
                Logger.m18387ww("InAppHelper", "not allowed install apk by system");
            }
            if (!m18000f(context)) {
                Logger.m18387ww("InAppHelper", "please check layout file jpush_webview_layout.xml, no this file can not open h5 in app");
            }
            Logger.m18397dd("InAppHelper", "in app is integrated succeed~");
        }
    }

    /* renamed from: c */
    private static void m18006c(Context context, C1508c cVar) {
        int i;
        cVar.f7240e = "com.tencent.mm";
        String l = cVar.m17697l();
        if (C1320a.m18669a(context, cVar.f7240e, "weixin://")) {
            i = !C1526c.m17582a(context, cVar.f7250o, cVar.f7251p, cVar.f7253r, cVar.f7252q) ? 1213 : 1212;
        } else {
            Logger.m18398d("InAppHelper", "wechat apk not install");
            i = 1221;
        }
        C1374c.m18377a(l, i, context);
    }

    /* renamed from: c */
    private static boolean m18005c(Context context, String str) {
        if (context == null) {
            Logger.m18388w("InAppHelper", "[checkInWhiteList] context is null");
            return false;
        } else if (!C1482a.m17803b(context)) {
            Logger.m18398d("InAppHelper", "[checkInWhiteList] request black list not completed");
            return false;
        } else {
            List<String> c = C1482a.m17801c(context);
            if (c == null || c.isEmpty()) {
                return true;
            }
            return c.contains(str);
        }
    }

    /* renamed from: d */
    public static boolean m18004d(Context context) {
        Activity s;
        String canonicalName;
        if (!f6995c.isEmpty()) {
            canonicalName = m18024a();
        } else if (!m17997h(context) || (s = C1320a.m18626s(context)) == null) {
            return false;
        } else {
            canonicalName = s.getClass().getCanonicalName();
            C1408b.m18203a().m18194a(context, canonicalName, 1, true);
        }
        return m18009b(context, canonicalName);
    }

    /* renamed from: d */
    private static boolean m18003d(Context context, C1508c cVar) {
        boolean z = false;
        try {
            if (!TextUtils.isEmpty(cVar.f7237b) && cVar.f7237b.startsWith("http")) {
                if (cVar.f7237b.endsWith(".apk")) {
                    m18001e(context, cVar);
                    z = true;
                } else {
                    z = m18021a(context, cVar.f7241f, cVar.f7237b, cVar.m17690s());
                }
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppHelper", "[openForNewerLink] failed, " + th.getMessage());
        }
        return z;
    }

    /* renamed from: e */
    private static void m18001e(final Context context, final C1508c cVar) {
        try {
            String str = cVar.f7237b;
            final String l = cVar.m17697l();
            if (context != null && !TextUtils.isEmpty(str)) {
                if (!TextUtils.isEmpty(cVar.f7240e) && C1320a.m18646d(context, cVar.f7240e)) {
                    Logger.m18388w("InAppHelper", "targetPkgName: " + cVar.f7240e + " has installed already, not download url: " + str);
                    C1374c.m18377a(cVar.m17697l(), 1248, context);
                    return;
                } else if (m17999f(context, cVar)) {
                    final Context g = m17998g(context);
                    Locale locale = Locale.getDefault();
                    boolean z = locale == null || locale.getLanguage().contains("zh");
                    final String str2 = z ? "下载任务同步至通知栏，将在WiFi连接后自动下载" : "The download task is synchronized to the notification bar, and it will be automatically downloaded after WiFi connection";
                    if (!C1320a.m18674a(context)) {
                        Logger.m18388w("InAppHelper", "network is disconnected, add wait download task");
                        C1374c.m18377a(l, 1287, context);
                        m18010b(context, cVar, true);
                        m18016a(g, str2);
                        return;
                    }
                    final int p = C1320a.m18629p(context);
                    Logger.m18398d("InAppHelper", "download apk, netType: " + p + ", url: " + str + ", appName: " + cVar.f7243h + ", appIcon: " + cVar.f7244i + ", canCancel: " + cVar.f7245j);
                    final String str3 = z ? "已开始下载，可在通知栏查看管理" : "The download has started, you can view and manage it in the notification bar";
                    if (p == 1) {
                        m18010b(context, cVar, false);
                        m18016a(g, str3);
                        return;
                    } else if (g != null) {
                        String str4 = "提示";
                        String str5 = "取消";
                        String str6 = "下载";
                        String str7 = "您当前未连接WI-FI，是否继续下载？";
                        if (!z) {
                            str4 = "prompt";
                            str5 = "cancel";
                            str6 = "download";
                            str7 = "You are not currently connected to WI-FI. Do you want to continue downloading?";
                        }
                        AlertDialog.Builder builder = new AlertDialog.Builder(g);
                        builder.setTitle(str4);
                        builder.setMessage(str7);
                        builder.setNegativeButton(str5, new DialogInterface.OnClickListener() { // from class: cn.jpush.android.s.g.1
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i) {
                                Logger.m18388w("InAppHelper", "user cancel download apk, no wifi network, netType: " + p);
                                try {
                                    C1374c.m18377a(l, 1240, context);
                                    C1438g.m18010b(context, cVar, true);
                                    dialogInterface.dismiss();
                                    C1438g.m18016a(g, str2);
                                } catch (Throwable th) {
                                    Logger.m18388w("InAppHelper", "cancel download with data network error, " + th.getMessage());
                                }
                            }
                        });
                        builder.setPositiveButton(str6, new DialogInterface.OnClickListener() { // from class: cn.jpush.android.s.g.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i) {
                                C1438g.m18010b(context, cVar, false);
                                dialogInterface.dismiss();
                                C1438g.m18016a(g, str3);
                            }
                        });
                        builder.setCancelable(false);
                        builder.create().show();
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            Logger.m18388w("InAppHelper", "download apk unexpected error, context: " + context + ", url: " + str);
            m18015a(context, "startDownloadApk", l);
        } catch (Throwable th) {
            Logger.m18388w("InAppHelper", "start download apk failed, " + th.getMessage());
        }
    }

    /* renamed from: e */
    public static boolean m18002e(Context context) {
        Activity s;
        String canonicalName;
        if (!f6995c.isEmpty()) {
            canonicalName = m18024a();
        } else if (!m17997h(context) || (s = C1320a.m18626s(context)) == null) {
            return true;
        } else {
            canonicalName = s.getClass().getCanonicalName();
            C1408b.m18203a().m18194a(context, canonicalName, 1, true);
        }
        return m18005c(context, canonicalName);
    }

    /* renamed from: f */
    private static boolean m18000f(Context context) {
        if (context == null) {
            Logger.m18388w("InAppHelper", "context is null");
            return false;
        }
        return m18008b(context, "jpush_webview_layout", "layout") > 0 && m18008b(context, "actionbarLayoutId", "id") > 0 && m18008b(context, "rlRichpushTitleBar", "id") > 0 && m18008b(context, "tvRichpushTitle", "id") > 0 && m18008b(context, "imgRichpushBtnBack", "id") > 0 && m18008b(context, "pushPrograssBar", "id") > 0;
    }

    /* renamed from: f */
    private static boolean m17999f(Context context, C1508c cVar) {
        String str;
        String l = cVar.m17697l();
        String str2 = cVar.f7237b;
        try {
            if (!cVar.f7247l) {
                Logger.m18398d("InAppHelper", "use browser install, not to download apk, url: " + str2);
                str = cVar.f7240e;
            } else {
                int a = C1423h.m18099a(context);
                if (a == 0 || a == 1286) {
                    C1374c.m18377a(l, 1278, context);
                } else {
                    C1374c.m18377a(l, a, context);
                    if (a == 1285 && cVar.f7249n) {
                        C1374c.m18377a(l, 1288, context);
                        Logger.m18398d("InAppHelper", "no permission of installing app from unknown source, will pop grant win notify user");
                    } else if (cVar.f7248m) {
                        Logger.m18398d("InAppHelper", "install condition not support, use browser");
                        str = cVar.f7240e;
                    } else {
                        Logger.m18398d("InAppHelper", "install condition not support, not download apk");
                        return false;
                    }
                }
                return true;
            }
            C1423h.m18097a(context, str2, l, str);
            return false;
        } catch (Throwable th) {
            C1374c.m18377a(l, 1277, context);
            Logger.m18388w("InAppHelper", "[checkUseSysInstallType] failed, " + th.getMessage());
            return false;
        }
    }

    /* renamed from: g */
    private static Context m17998g(Context context) {
        return context instanceof Activity ? context : C1427c.m18071a(context);
    }

    /* renamed from: h */
    private static boolean m17997h(Context context) {
        return context.getPackageName().equals(C1320a.m18647d(context));
    }
}
