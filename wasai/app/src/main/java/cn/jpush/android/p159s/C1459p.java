package cn.jpush.android.p159s;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jpush.android.helper.C1374c;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p141ad.AbstractRunnableC1327e;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p141ad.C1322b;
import cn.jpush.android.p141ad.C1324c;
import cn.jpush.android.p144d.C1354b;
import cn.jpush.android.p144d.C1356d;
import cn.jpush.android.p157q.C1408b;
import cn.jpush.android.p163v.C1508c;
import cn.jpush.android.p163v.C1509d;
import cn.jpush.android.p165x.C1522a;
import cn.jpush.android.p166y.C1526c;
import cn.jpush.android.p166y.C1530e;
import com.p416ut.device.AidConstants;
import io.agora.rtc.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.s.p */
/* loaded from: classes.dex */
public class C1459p extends AbstractC1442i implements AbstractC1432e {

    /* renamed from: a */
    private AbstractC1426b f7071a;

    /* renamed from: c */
    private C1433f f7073c;

    /* renamed from: d */
    private C1356d f7074d;

    /* renamed from: e */
    private int f7075e = 0;

    /* renamed from: b */
    private int f7072b = 2;

    /* renamed from: cn.jpush.android.s.p$a */
    /* loaded from: classes.dex */
    private static class C1460a extends AbstractRunnableC1327e {

        /* renamed from: a */
        Context f7076a;

        /* renamed from: b */
        C1356d f7077b;

        /* renamed from: c */
        AbstractC1426b f7078c;

        C1460a(Context context, C1356d dVar, AbstractC1426b bVar) {
            this.f7076a = context;
            this.f7077b = dVar;
            this.f7078c = bVar;
            this.f6526f = "NotifyInAppMessageAction";
        }

        /* renamed from: a */
        private boolean m17871a(Context context, C1356d dVar) {
            try {
                if (context == null || dVar == null) {
                    Logger.m18388w("NotificationInAppHelper", "unexpected nulrl param error, context is " + context + ", message is " + dVar);
                    return false;
                }
                Logger.m18398d("NotificationInAppHelper", "handle notify message, messageType: " + dVar.f6690au);
                if (m17870a(dVar)) {
                    Logger.m18387ww("NotificationInAppHelper", "notify inapp message expired");
                    C1374c.m18377a(dVar.f6711c, 1603, context);
                    return false;
                } else if (m17869b(context, dVar) != null) {
                    C1408b.m18192a(context, "cn.jpush.android.intent.INAPP_MESSAGE_ARRIVED", dVar, true);
                    return true;
                } else {
                    Logger.m18387ww("NotificationInAppHelper", "notify tpl dl failed");
                    return false;
                }
            } catch (Throwable th) {
                Logger.m18388w("NotificationInAppHelper", "handle notify in-app message failed, " + th.getMessage());
                return false;
            }
        }

        /* renamed from: a */
        private boolean m17870a(C1356d dVar) {
            if (TextUtils.isEmpty(dVar.f6688as)) {
                return false;
            }
            return System.currentTimeMillis() >= C1322b.m18620b(dVar.f6688as);
        }

        /* renamed from: b */
        private C1356d m17869b(Context context, C1356d dVar) {
            boolean z;
            try {
                String str = "";
                String str2 = dVar.f6698bb;
                if (TextUtils.isEmpty(str2)) {
                    str2 = C1320a.m18645d(dVar.f6699bc);
                }
                String str3 = dVar.f6711c;
                LinkedHashMap<String, C1509d> a = C1456n.m17903a(context);
                C1509d dVar2 = a.get(str2);
                if (dVar2 != null) {
                    str = dVar2.f7263b;
                    if (C1324c.m18613a(str)) {
                        dVar.f6667aX = "file://" + str;
                        dVar2.f7264c = System.currentTimeMillis();
                        Logger.m18398d("NotificationInAppHelper", "use cache template, templateId: " + str2 + ", webPagePath: " + str + ", totalTemplateCount: " + a.values().size() + ", update template file time: " + new File(str).setLastModified(dVar2.f7264c));
                    } else {
                        str = "";
                        a.remove(str2);
                        Logger.m18398d("NotificationInAppHelper", "local config has template path, but the template file is not exist, will download again.");
                    }
                    C1456n.m17902a(context, a);
                }
                String str4 = "";
                String str5 = dVar.f6699bc;
                int i = 0;
                if (TextUtils.isEmpty(str)) {
                    Logger.m18398d("NotificationInAppHelper", "no local template cache, start download template, url: " + str5);
                    if (!TextUtils.isEmpty(str5)) {
                        String a2 = C1522a.m17628a(str5, 5, 5000L);
                        boolean isEmpty = TextUtils.isEmpty(a2);
                        if (!isEmpty) {
                            str4 = a2;
                        }
                        z = !isEmpty;
                    } else {
                        Logger.m18388w("NotificationInAppHelper", "template url is Empty! Give up to download!");
                        z = false;
                    }
                    if (z) {
                        String str6 = C1324c.m18617a(context, "h5_tpls", 20) + str2 + ".html";
                        Logger.m18398d("NotificationInAppHelper", "download template success, will save to local of path: " + str6);
                        if (C1324c.m18607b(str6, str4)) {
                            dVar.f6667aX = "file://" + str6;
                            Logger.m18398d("NotificationInAppHelper", "cache h5 template to local success, templateId: " + str2 + ", path: " + dVar.f6667aX);
                            a.put(str2, C1509d.m17687a(str2, str6, System.currentTimeMillis()));
                            C1456n.m17902a(context, a);
                        } else {
                            dVar.f6667aX = dVar.f6699bc;
                        }
                    } else {
                        Logger.m18388w("NotificationInAppHelper", "NOTE: failed to download html page. Give up this.");
                        return null;
                    }
                }
                if (dVar.f6703bg.size() > 0) {
                    Logger.m18398d("NotificationInAppHelper", "template has image resource, start download image to local, images: " + dVar.f6703bg.toString());
                    ArrayList<String> a3 = C1456n.m17901a(dVar.f6703bg, context, str5.substring(0, str5.lastIndexOf("/") + 1), str3);
                    if (a3 == null) {
                        Logger.m18388w("NotificationInAppHelper", "Load notify in-app message image resources failed, give up this in app!");
                        return null;
                    }
                    Logger.m18398d("NotificationInAppHelper", "Load notify in-app message image succeed, webView will open cache!");
                    JSONObject jSONObject = new JSONObject(dVar.f6701be);
                    while (i < a3.size()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("in_pic_path");
                        int i2 = i + 1;
                        sb.append(i2);
                        jSONObject.put(sb.toString(), a3.get(i));
                        i = i2;
                    }
                    dVar.f6701be = jSONObject.toString();
                    Logger.m18398d("NotificationInAppHelper", "http image resources replace local path, new templateData: " + dVar.f6701be);
                } else {
                    Logger.m18398d("NotificationInAppHelper", "template no image resource.");
                }
            } catch (Throwable unused) {
            }
            return dVar;
        }

        @Override // cn.jpush.android.p141ad.AbstractRunnableC1327e
        /* renamed from: a */
        public void mo17533a() {
            C1356d dVar;
            if (!m17871a(this.f7076a, this.f7077b) && (dVar = this.f7077b) != null) {
                if (!TextUtils.isEmpty(dVar.f6711c)) {
                    C1374c.m18377a(this.f7077b.f6711c, 1604, this.f7076a);
                }
                if (this.f7077b.f6690au == 104) {
                    Logger.m18398d("NotificationInAppHelper", "in app handle failed, start handle notification");
                    C1354b.m18441a(this.f7076a, this.f7077b);
                }
                AbstractC1426b bVar = this.f7078c;
                if (bVar != null) {
                    bVar.mo18075a(this.f7076a, this.f7077b.f6706bj, 0);
                }
            }
        }
    }

    public C1459p(C1433f fVar, AbstractC1426b bVar) {
        this.f7071a = bVar;
        this.f7073c = fVar;
        this.f7073c.m18059a(201, this);
    }

    /* renamed from: b */
    private void m17880b(Context context, C1508c cVar, int i) {
        if (cVar != null) {
            int i2 = cVar.m17690s().f6706bj;
            AbstractC1426b bVar = this.f7071a;
            if (bVar != null) {
                bVar.mo18075a(context, i2, i);
            }
            if (!(i == 1 || cVar.m17690s().f6690au != 104 || this.f7075e == 2)) {
                Logger.m18398d("NotificationInAppHelper", "in app handle completed, start handle notification, state: " + i);
                m17872f(context, cVar.m17690s());
            }
        }
        this.f7075e = i;
    }

    /* renamed from: e */
    private boolean m17873e(Context context, C1356d dVar) {
        String str;
        String str2;
        boolean z = false;
        if (context == null) {
            Logger.m18388w("NotificationInAppHelper", "[openDeepLink] context is null");
            return false;
        } else if (dVar == null || TextUtils.isEmpty(dVar.f6626J)) {
            Logger.m18398d("NotificationInAppHelper", "is not deep link notification in app");
            return false;
        } else {
            try {
                Logger.m18398d("NotificationInAppHelper", "open deeplink notification in app, targetPkg:" + dVar.f6629M);
            } catch (Throwable th) {
                Logger.m18388w("NotificationInAppHelper", "url failed:" + th.getMessage());
            }
            if (TextUtils.isEmpty(dVar.f6629M)) {
                z = C1526c.m17583a(context, dVar.f6626J, dVar.f6629M);
                if (z) {
                    str2 = dVar.f6711c;
                    C1374c.m18377a(str2, 1605, context);
                    return z;
                }
                str = dVar.f6711c;
                C1374c.m18377a(str, 1606, context);
                return z;
            } else if (C1320a.m18669a(context, dVar.f6629M, dVar.f6626J)) {
                z = C1438g.m18011b(context, new C1508c(dVar));
                if (z) {
                    str2 = dVar.f6711c;
                    C1374c.m18377a(str2, 1605, context);
                    return z;
                }
                str = dVar.f6711c;
                C1374c.m18377a(str, 1606, context);
                return z;
            } else {
                Logger.m18398d("NotificationInAppHelper", "app not installed,fail_handle_type:" + dVar.f6627K + ",fail_handle_url:" + dVar.f6628L);
                switch (dVar.f6627K) {
                    case 0:
                        Intent g = C1320a.m18640g(context);
                        if (g != null) {
                            context.startActivity(g);
                            break;
                        }
                        break;
                    case 1:
                    case 2:
                        if (!TextUtils.isEmpty(dVar.f6628L)) {
                            z = C1526c.m17552e(context, dVar.f6628L);
                            if (!z) {
                                str = dVar.f6711c;
                                C1374c.m18377a(str, 1606, context);
                                break;
                            } else {
                                str2 = dVar.f6711c;
                                C1374c.m18377a(str2, 1605, context);
                                break;
                            }
                        } else {
                            Logger.m18398d("NotificationInAppHelper", "fail_handle_url is empty");
                            break;
                        }
                }
                return z;
            }
        }
    }

    /* renamed from: f */
    private void m17872f(Context context, C1356d dVar) {
        if (dVar != null) {
            Logger.m18398d("NotificationInAppHelper", "notify in app, start handle notify message");
            Bundle bundle = new Bundle();
            bundle.putString("content", dVar.m18420c());
            JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "in_app_notify_msg", bundle);
        }
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: a */
    public int mo17888a(Context context) {
        return this.f7072b;
    }

    @Override // cn.jpush.android.p159s.AbstractC1432e
    /* renamed from: a */
    public Boolean mo17886a(Context context, int i, C1508c cVar, Object... objArr) {
        if (context == null) {
            Logger.m18388w("NotificationInAppHelper", "unexpected error context is null, eventType: " + i);
            return false;
        } else if (cVar == null) {
            Logger.m18387ww("NotificationInAppHelper", "unexpected error message is null, eventType: " + i);
            return false;
        } else {
            try {
                String l = cVar.m17697l();
                int i2 = cVar.m17690s().f6706bj;
                switch (i) {
                    case AidConstants.EVENT_REQUEST_STARTED /* 1000 */:
                    case 1001:
                    case 1002:
                    case 1015:
                        if (i != 1015) {
                            C1374c.m18377a(l, 1604, context);
                        }
                        m17880b(context, cVar, 0);
                        break;
                    case 1003:
                    case 1004:
                    case 1007:
                    case 1011:
                    case 1017:
                    case 1021:
                    case 1023:
                    case 1024:
                    case 1025:
                        break;
                    case 1005:
                    case 1006:
                    case 1008:
                    case 1009:
                    case 1010:
                    case 1013:
                    case 1018:
                    case Constants.WARN_ADM_PLAYOUT_ABNORMAL_FREQUENCY /* 1020 */:
                        C1374c.m18377a(l, 1604, context);
                        break;
                    case 1012:
                        boolean a = C1530e.m17519a(context, cVar.m17697l(), "");
                        if (a) {
                            C1374c.m18377a(l, 1602, context);
                        }
                        return Boolean.valueOf(a);
                    case 1014:
                        C1374c.m18377a(l, 1600, context);
                        m17880b(context, cVar, 2);
                        break;
                    case 1016:
                        C1374c.m18377a(l, 1602, context);
                        break;
                    case 1019:
                        C1374c.m18377a(l, 1601, context);
                        m17873e(context, cVar.m17690s());
                        break;
                    case 1022:
                        if (this.f7071a != null) {
                            this.f7071a.mo18074a(context, l, i2);
                            break;
                        }
                        break;
                    default:
                        Logger.m18398d("NotificationInAppHelper", "onDisplayEvent default eventType: " + i);
                        break;
                }
            } catch (Throwable th) {
                Logger.m18388w("NotificationInAppHelper", "onDisplayEvent error: " + th.getMessage());
            }
            return true;
        }
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: a */
    public void mo17887a(Context context, int i) {
        C1433f fVar = this.f7073c;
        if (fVar != null) {
            fVar.m18057a(context, i);
        }
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: a */
    public void mo17885a(Context context, C1356d dVar) {
        if (!C1320a.m18633l(context) || C1438g.m18004d(context)) {
            Logger.m18397dd("NotificationInAppHelper", "cache notify message in background or page in black list");
            mo17881b(context, dVar);
            AbstractC1426b bVar = this.f7071a;
            if (bVar != null) {
                bVar.mo18075a(context, dVar.f6706bj, 0);
                return;
            }
            return;
        }
        this.f7074d = dVar;
        this.f7072b = dVar.f6707bk;
        JCoreHelper.normalExecutor(context, JPushConstants.SDK_TYPE, new C1460a(context, dVar, this.f7071a));
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: a */
    public void mo17884a(Context context, C1508c cVar, int i) {
        C1433f fVar = this.f7073c;
        if (fVar != null) {
            fVar.m18052a(context, cVar, i);
        }
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: a */
    public void mo17883a(C1508c cVar, int i, String str) {
        C1433f fVar = this.f7073c;
        if (fVar != null) {
            fVar.m18042a(cVar, i, str);
        }
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: b */
    public C1356d mo17882b(Context context) {
        return C1461q.m17863b(context);
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: b */
    public void mo17881b(Context context, C1356d dVar) {
        if (dVar != null) {
            this.f7072b = dVar.f6707bk;
            C1461q.m17867a(context, dVar);
        }
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: c */
    public void mo17877c(Context context, String str) {
        C1433f fVar = this.f7073c;
        if (fVar != null) {
            fVar.m18030c(context, str);
        }
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: c */
    public boolean mo17879c(Context context) {
        return C1461q.m17868a(context) > 0;
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: c */
    public boolean mo17878c(Context context, C1356d dVar) {
        C1433f fVar = this.f7073c;
        if (fVar == null) {
            return false;
        }
        this.f7074d = dVar;
        return fVar.m18054a(context, dVar);
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: d */
    public void mo17876d(Context context) {
        C1433f fVar = this.f7073c;
        if (fVar != null && this.f7075e == 2) {
            fVar.m18058a(context);
        }
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: d */
    public void mo17875d(Context context, C1356d dVar) {
        C1433f fVar = this.f7073c;
        if (fVar != null) {
            fVar.m18049a(context, dVar.f6711c, false, false);
        }
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: d */
    public void mo17874d(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            Logger.m18388w("NotificationInAppHelper", "unexpected param is null");
            return;
        }
        String[] split = str.split(",");
        for (String str2 : split) {
            if (!TextUtils.isEmpty(str2)) {
                if (C1461q.m17866a(context, str2)) {
                    if (split.length == 2) {
                        str2 = split[1];
                    }
                    C1374c.m18377a(str2, 1602, context);
                } else if (this.f7073c != null) {
                    C1356d dVar = this.f7074d;
                    this.f7073c.m18049a(context, str2, dVar != null && dVar.f6711c.equals(str2), true);
                }
            }
        }
    }
}
