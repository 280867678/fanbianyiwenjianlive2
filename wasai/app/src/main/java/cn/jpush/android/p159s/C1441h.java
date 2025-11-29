package cn.jpush.android.p159s;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.helper.C1374c;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p141ad.AbstractRunnableC1327e;
import cn.jpush.android.p141ad.C1324c;
import cn.jpush.android.p144d.C1356d;
import cn.jpush.android.p157q.C1408b;
import cn.jpush.android.p163v.C1509d;
import cn.jpush.android.p165x.C1522a;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.s.h */
/* loaded from: classes.dex */
public class C1441h extends AbstractRunnableC1327e {

    /* renamed from: a */
    private Context f7007a;

    /* renamed from: b */
    private C1356d f7008b;

    /* renamed from: c */
    private AbstractC1426b f7009c;

    public C1441h(Context context, C1356d dVar, AbstractC1426b bVar) {
        this.f7007a = context;
        this.f7008b = dVar;
        this.f7009c = bVar;
        this.f6526f = "AdInAppHelper#Action";
    }

    /* renamed from: a */
    private boolean m17996a(Context context, C1356d dVar) {
        if (context == null || dVar == null) {
            Logger.m18398d("InAppMessageAction", "[handleInAppMessage] context or pushEntity is null");
            if (dVar != null) {
                C1438g.m18015a(context, "handleInAppMessage", dVar.f6711c);
            }
            return false;
        }
        Logger.m18398d("InAppMessageAction", "[handleInAppMessage] message: type: " + dVar.f6695az + ", showType: " + dVar.f6644aA + ", showPos: " + dVar.f6645aB + ", checkIntentType: " + dVar.f6669aZ);
        try {
            int b = m17995b(context, dVar);
            if (b != 0) {
                C1374c.m18377a(dVar.f6711c, b, context);
                Logger.m18388w("InAppMessageAction", "in-app message frequency is too frequently, drop it[msgID: " + dVar.f6711c + "]");
                return false;
            } else if (m17994c(context, dVar)) {
                return false;
            } else {
                if (!m17992e(context, dVar)) {
                    Logger.m18388w("InAppMessageAction", "wx mini program link, but some param not match, in-app not show");
                    Logger.m18387ww("IN-AT", "bad params of wx mini link");
                    return false;
                } else if (!m17993d(context, dVar)) {
                    Logger.m18387ww("IN-AT", "bad params of d link");
                    return false;
                } else if (m17991f(context, dVar) != null) {
                    C1374c.m18377a(dVar.f6711c, 1263, context);
                    C1408b.m18192a(context, "cn.jpush.android.intent.INAPP_MESSAGE_ARRIVED", dVar, true);
                    return true;
                } else {
                    Logger.m18387ww("IN-AT", "dl tpl failed");
                    return false;
                }
            }
        } catch (Throwable th) {
            C1374c.m18377a(dVar.f6711c, 1268, context);
            Logger.m18388w("InAppMessageAction", "[handleInAppMessage] error. " + th.getMessage());
            return false;
        }
    }

    /* renamed from: b */
    private static int m17995b(Context context, C1356d dVar) {
        try {
            if (dVar == null || context == null) {
                Logger.m18388w("InAppMessageAction", "unexcepted error param is null");
                return 1269;
            }
            int max = Math.max(dVar.f6652aI, 0);
            long max2 = Math.max(dVar.f6653aJ, 0L) * 1000;
            if (max > 0) {
                Logger.m18398d("InAppMessageAction", "set in-app message LimitCount:" + max);
            }
            if (max2 > 0) {
                Logger.m18398d("InAppMessageAction", "set in-app message LimitInterval:" + max2);
            }
            switch (C1438g.m18022a(context, max, max2)) {
                case -2:
                    return 1203;
                case -1:
                    return 1202;
                default:
                    return 0;
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppMessageAction", "parse in-app message notificationExtra failed, error:" + th.getMessage());
            return 1269;
        }
    }

    /* renamed from: c */
    private static boolean m17994c(Context context, C1356d dVar) {
        if (!(context == null || dVar == null)) {
            try {
                if (dVar.f6649aF == 1 && C1408b.m18203a().m18178c(context, 200)) {
                    Logger.m18397dd("InAppMessageAction", "need not show in-app message by user");
                    C1408b.m18192a(context, "cn.jpush.android.intent.IN_APP_MSG_UN_SHOW_INTERVAL", dVar, false);
                    C1374c.m18377a(dVar.f6711c, 1206, context);
                    return true;
                }
            } catch (Throwable th) {
                Logger.m18388w("InAppMessageAction", "check user intercept the message show error. " + th.getMessage());
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00c2, code lost:
        cn.jpush.android.helper.Logger.m18398d("InAppMessageAction", "deeplink is empty or not a http/https url, not show in-app message");
        cn.jpush.android.helper.C1374c.m18377a(r2, 1207, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ce, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0106, code lost:
        cn.jpush.android.helper.Logger.m18388w("InAppMessageAction", "targetPkgname:" + r4 + " not installed and failed type:" + r9 + ", not show in-app message");
        cn.jpush.android.helper.C1374c.m18377a(r2, 1208, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x012e, code lost:
        return false;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean m17993d(android.content.Context r13, cn.jpush.android.p144d.C1356d r14) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p159s.C1441h.m17993d(android.content.Context, cn.jpush.android.d.d):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x01e0 A[Catch: Throwable -> 0x0223, TryCatch #0 {Throwable -> 0x0223, blocks: (B:5:0x000b, B:6:0x002e, B:8:0x0034, B:11:0x005b, B:13:0x0063, B:15:0x0070, B:18:0x00ae, B:20:0x00b4, B:22:0x00ba, B:25:0x00c9, B:27:0x00e3, B:30:0x00f9, B:32:0x0145, B:34:0x0153, B:36:0x0159, B:39:0x0161, B:41:0x0167, B:43:0x0175, B:45:0x017b, B:47:0x0189, B:49:0x01a5, B:51:0x01ab, B:54:0x01b2, B:58:0x01c0, B:60:0x01ce, B:63:0x01d9, B:65:0x01e0, B:66:0x01e3, B:67:0x01ea, B:70:0x01fa, B:72:0x021a), top: B:77:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d9 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v6, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean m17992e(android.content.Context r22, cn.jpush.android.p144d.C1356d r23) {
        /*
            Method dump skipped, instructions count: 583
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p159s.C1441h.m17992e(android.content.Context, cn.jpush.android.d.d):boolean");
    }

    /* renamed from: f */
    private static C1356d m17991f(Context context, C1356d dVar) {
        boolean z;
        if (context == null || dVar == null) {
            Logger.m18388w("InAppMessageAction", "unexpected param is null, context: " + context + ", pushEntity: " + dVar);
            if (dVar != null) {
                C1438g.m18015a(context, "handleH5Template", dVar.f6711c);
            }
            return null;
        }
        String str = "";
        String str2 = dVar.f6698bb;
        String str3 = dVar.f6711c;
        LinkedHashMap<String, C1509d> a = C1456n.m17903a(context);
        C1509d dVar2 = a.get(str2);
        if (dVar2 != null) {
            str = dVar2.f7263b;
            if (C1324c.m18613a(str)) {
                dVar.f6667aX = "file://" + str;
                dVar2.f7264c = System.currentTimeMillis();
                boolean lastModified = new File(str).setLastModified(dVar2.f7264c);
                C1374c.m18377a(str3, 1283, context);
                Logger.m18398d("InAppMessageAction", "use cache template, templateId: " + str2 + ", webPagePath: " + str + ", totalTemplateCount: " + a.values().size() + ", update template file time: " + lastModified);
            } else {
                str = "";
                a.remove(str2);
                Logger.m18398d("InAppMessageAction", "local config has template path, but the template file is not exist, will download again.");
            }
            C1456n.m17902a(context, a);
        }
        String str4 = "";
        String str5 = dVar.f6699bc;
        int i = 0;
        if (TextUtils.isEmpty(str)) {
            Logger.m18398d("InAppMessageAction", "no local template cache, start download template, url: " + str5);
            if (!TextUtils.isEmpty(str5)) {
                String a2 = C1522a.m17628a(str5, 5, 5000L);
                boolean isEmpty = TextUtils.isEmpty(a2);
                if (!isEmpty) {
                    str4 = a2;
                }
                z = !isEmpty;
            } else {
                Logger.m18388w("InAppMessageAction", "template url is Empty! Give up to download!");
                z = false;
            }
            if (z) {
                String str6 = C1324c.m18617a(context, "h5_tpls", 20) + str2 + ".html";
                Logger.m18398d("InAppMessageAction", "download template success, will save to local of path: " + str6);
                if (C1324c.m18607b(str6, str4)) {
                    dVar.f6667aX = "file://" + str6;
                    Logger.m18398d("InAppMessageAction", "cache h5 template to local success, templateId: " + str2 + ", path: " + dVar.f6667aX);
                    a.put(str2, C1509d.m17687a(str2, str6, System.currentTimeMillis()));
                    C1456n.m17902a(context, a);
                    C1374c.m18377a(str3, 1273, context);
                } else {
                    C1374c.m18377a(str3, 1233, context);
                    dVar.f6667aX = dVar.f6699bc;
                }
            } else {
                Logger.m18388w("InAppMessageAction", "NOTE: failed to download html page. Give up this.");
                C1374c.m18377a(dVar.f6711c, 1231, context);
                return null;
            }
        }
        if (dVar.f6703bg.size() > 0) {
            Logger.m18398d("InAppMessageAction", "template has image resource, start download image to local, images: " + dVar.f6703bg.toString());
            ArrayList<String> a3 = C1456n.m17901a(dVar.f6703bg, context, str5.substring(0, str5.lastIndexOf("/") + 1), str3);
            if (a3 == null) {
                C1374c.m18377a(str3, 1232, context);
                Logger.m18388w("InAppMessageAction", "Loads in-app message image resources failed, give up this in app!");
                return null;
            }
            Logger.m18398d("InAppMessageAction", "Loads in-app message image succeed, webView will open cache!");
            String str7 = dVar.f6701be;
            try {
                JSONObject jSONObject = new JSONObject(str7);
                while (i < a3.size()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("in_pic_path");
                    int i2 = i + 1;
                    sb.append(i2);
                    jSONObject.put(sb.toString(), a3.get(i));
                    i = i2;
                }
                dVar.f6701be = jSONObject.toString();
                Logger.m18398d("InAppMessageAction", "http image resources replace local path, new templateData: " + dVar.f6701be);
            } catch (JSONException e) {
                dVar.f6701be = str7;
                C1374c.m18377a(str3, 1266, context);
                Logger.m18388w("InAppMessageAction", "replace template picture resource error, " + e.getMessage());
            }
        } else {
            Logger.m18398d("InAppMessageAction", "template no image resource.");
        }
        return dVar;
    }

    @Override // cn.jpush.android.p141ad.AbstractRunnableC1327e
    /* renamed from: a */
    public void mo17533a() {
        try {
            if (!m17996a(this.f7007a, this.f7008b) && this.f7009c != null) {
                this.f7009c.mo18075a(this.f7007a, this.f7008b.f6706bj, 0);
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppMessageAction", "run InAppMessageAction failed:" + th.getMessage());
        }
    }
}
