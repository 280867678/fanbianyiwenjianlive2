package d.e.b.g;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.support.v4.app.FragmentActivity;
import com.duoduo.data.model.v;
import com.duoduo.dj.App;
import com.duoduo.ui.widgets.j;
import com.duoduo.util.f0;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.w0.o;
import com.jg.bh.BH;
import com.shoujiduoduo.dj.R;
import com.umeng.socialize.PlatformConfig;
import com.umeng.socialize.UMAuthListener;
import com.umeng.socialize.UMShareAPI;
import com.umeng.socialize.bean.SHARE_MEDIA;
import d.e.b.f.h;
import d.e.b.f.x;
import g.s;
import java.io.IOException;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: UserMgr.java */
/* loaded from: classes.dex */
public class q {
    public static final String WEIXIN_APP_ID = "wx1e7c471af7c85aec";

    /* renamed from: e  reason: collision with root package name */
    private static final String f8050e = "UMengSocialUtils";

    /* renamed from: f  reason: collision with root package name */
    private static final String f8051f = "ThirdOpenId";

    /* renamed from: g  reason: collision with root package name */
    private static final String f8052g = "DuoduoId";

    /* renamed from: h  reason: collision with root package name */
    private static final String f8053h = "DuoduoSession";

    /* renamed from: i  reason: collision with root package name */
    private static final String f8054i = "DuoduoUserInfo";

    /* renamed from: j  reason: collision with root package name */
    private static final String f8055j = "WxOpenIdKey";

    /* renamed from: k  reason: collision with root package name */
    private static final String f8056k = "UserLoginTimeKey";
    private static final String l = "7092b495b6d326e34fd287dcb44cd19c";
    private static q m;

    /* renamed from: a  reason: collision with root package name */
    private UMShareAPI f8057a;

    /* renamed from: b  reason: collision with root package name */
    private SHARE_MEDIA f8058b;

    /* renamed from: c  reason: collision with root package name */
    public v f8059c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f8060d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UserMgr.java */
    /* loaded from: classes.dex */
    public class a implements j.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Activity f8061a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ g f8062b;

        a(Activity activity, g gVar) {
            this.f8061a = activity;
            this.f8062b = gVar;
        }

        @Override // com.duoduo.ui.widgets.j.a
        public void a(SHARE_MEDIA share_media) {
            q.this.f8058b = share_media;
            com.duoduo.util.v0.a.b(q.f8050e, "src=" + share_media.getName());
            q qVar = q.this;
            qVar.a(this.f8061a, qVar.f8058b, this.f8062b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UserMgr.java */
    /* loaded from: classes.dex */
    public class b implements UMAuthListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Activity f8064a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ g f8065b;

        b(Activity activity, g gVar) {
            this.f8064a = activity;
            this.f8065b = gVar;
        }

        public void onCancel(SHARE_MEDIA share_media, int i2) {
            n0.a(k0.b((int) R.string.accredit_cancel));
            com.duoduo.util.v0.a.b(q.f8050e, "doOauthVerify_授权取消action=" + i2);
        }

        public void onComplete(SHARE_MEDIA share_media, int i2, Map<String, String> map) {
            com.duoduo.util.v0.a.b(q.f8050e, "doOauthVerify_onComplete_action=" + i2);
            String str = "";
            String str2 = null;
            if (map != null) {
                for (String str3 : map.keySet()) {
                    if (q.this.f8058b == SHARE_MEDIA.WEIXIN) {
                        if ("unionid".equals(str3) && map.get(str3) != null) {
                            str = map.get(str3);
                        }
                        if ("openid".equals(str3) && map.get(str3) != null) {
                            str2 = map.get(str3);
                        }
                    } else if ("uid".equals(str3) && map.get(str3) != null) {
                        str = map.get(str3);
                    }
                }
                d.e.b.a.a(q.this.f8058b);
            }
            if (k0.e(str)) {
                q.this.a(this.f8064a);
                n0.a("登录失败请重试");
                com.duoduo.util.v0.a.b(q.f8050e, "doOauthVerify_登录失败");
                return;
            }
            f0.b(q.f8051f, str);
            if (str2 != null) {
                f0.b(q.f8055j, str2);
            }
            q.this.a(this.f8064a, share_media, str, this.f8065b);
        }

        public void onError(SHARE_MEDIA share_media, int i2, Throwable th) {
            g gVar = this.f8065b;
            if (gVar != null) {
                gVar.a(k0.b((int) R.string.qq_accredit_fail) + "platform:" + share_media.getName() + "Msg:" + th.getMessage());
            }
            com.duoduo.util.v0.a.b(q.f8050e, "doOauthVerify_授权失败action=" + i2);
        }

        public void onStart(SHARE_MEDIA share_media) {
            com.duoduo.util.v0.a.b(q.f8050e, "doOauthVerify_share_media=" + share_media.getName());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UserMgr.java */
    /* loaded from: classes.dex */
    public class c implements UMAuthListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f8067a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ g f8068b;

        c(String str, g gVar) {
            this.f8067a = str;
            this.f8068b = gVar;
        }

        public void onCancel(SHARE_MEDIA share_media, int i2) {
            n0.a(k0.b((int) R.string.cancel_get_info));
            com.duoduo.util.v0.a.b(q.f8050e, "获取用户信息取消...action=" + i2);
        }

        public void onComplete(SHARE_MEDIA share_media, int i2, Map<String, String> map) {
            com.duoduo.util.v0.a.b(q.f8050e, "getPlatformInfo_onComplete_action= " + i2);
            if (map != null) {
                v vVar = new v();
                vVar.f3724h = q.b(share_media);
                vVar.f3722f = -1;
                vVar.f3718b = this.f8067a;
                for (String str : map.keySet()) {
                    if (!k0.e(str)) {
                        if (str.equals("gender") || str.equals("sex")) {
                            vVar.f3722f = q.b(map.get(str));
                        } else if (str.equals("screen_name") || str.equals("nickname")) {
                            vVar.f3720d = map.get(str);
                            if (!k0.e(vVar.f3720d)) {
                                vVar.f3720d = vVar.f3720d.trim();
                            }
                        } else if (str.equals("profile_image_url") || str.equals("headimgurl")) {
                            vVar.f3723g = map.get(str);
                        }
                    }
                }
                if (k0.e(this.f8067a)) {
                    com.duoduo.util.v0.a.b(q.f8050e, "id/name/source不能为空");
                    g gVar = this.f8068b;
                    if (gVar != null) {
                        gVar.a(k0.b((int) R.string.get_other_userinfo_fail));
                        return;
                    }
                    return;
                }
                if (k0.e(vVar.f3720d)) {
                    vVar.f3720d = "无名用户-" + vVar.hashCode();
                }
                d.e.b.a.a(q.this.f8058b);
                f0.b(q.f8056k, System.currentTimeMillis());
                q.this.a(vVar, this.f8068b);
                return;
            }
            com.duoduo.util.v0.a.b(q.f8050e, "获取平台信息错误, action= " + i2);
            f0.b(q.f8052g, 0);
        }

        public void onError(SHARE_MEDIA share_media, int i2, Throwable th) {
            com.duoduo.util.v0.a.b(q.f8050e, th.toString());
            com.duoduo.util.v0.a.b(q.f8050e, "获取用户信息错误...action=" + i2);
            g gVar = this.f8068b;
            if (gVar != null) {
                gVar.a(k0.b((int) R.string.login_fail_tips));
            }
        }

        public void onStart(SHARE_MEDIA share_media) {
            com.duoduo.util.v0.a.b(q.f8050e, "getPlatformInfo_openId=" + this.f8067a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UserMgr.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class f {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8075a = new int[SHARE_MEDIA.values().length];

        static {
            try {
                f8075a[SHARE_MEDIA.SINA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8075a[SHARE_MEDIA.QQ.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8075a[SHARE_MEDIA.WEIXIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: UserMgr.java */
    /* loaded from: classes.dex */
    public interface g {
        void a();

        void a(String str);
    }

    public q() {
        if (l()) {
            f0.b(f8054i);
            if (!k0.e("IQaQRnsg9b/Zv98n2OkDXidOLVkumbsRTkh15BtYVsqazsOSY7R5PS0UC7rz5McTB7N5yF8sWTjgynv2pCRfOochrnbGEW4VW1mI04x2LI7btgyJbS9pbF9n6fjen26Guwe4uNZ2DDgb3r0FDdf/gUo2HbOH02ddFPC20yfpkeR921I7hydq1Evpi48qlcaT5flZpx/A7Sncm/cZxml19ylIqA9zDH3emgFTb3HwEXKCHr8bGT71M4Jhj388cPYUiXgy8nRX4EYWbhisx/bqVghVhm6AD9PpnjDIwEoTGs84m0kU94+lvIvZ5OddsDmnnnvsJuPvbv3IGLbY8Rep7e+ad9HOtg4AlIB+Goypn0kLO7juUFXXwKueqEdUetin8fiJYfcv9sBCQqJSb3y3f9JJ4bFtLlSsw3I0nDYlLeBf9eiLWG52UZpYuyj7qnaG8SwNbLrRMBnw10jVS+Hm+kcoAWuwqtoVA6QwzAItnT7LX+qNPGGWLZtU3tOWS+LcO9R7lyhSSSIgdwLmmn/OO6ECKdle6eXYHogVHEym14dMtuyn89jvQ9p/mAxHEQ1wK9uU1wAc9GRrUZix/b/DnC1REd2CeRGfNiRgu4JMERjZcZ2ACrj24VI/EMAYxVpj")) {
                this.f8059c = v.a(com.duoduo.util.s0.c.e("IQaQRnsg9b/Zv98n2OkDXidOLVkumbsRTkh15BtYVsqazsOSY7R5PS0UC7rz5McTB7N5yF8sWTjgynv2pCRfOochrnbGEW4VW1mI04x2LI7btgyJbS9pbF9n6fjen26Guwe4uNZ2DDgb3r0FDdf/gUo2HbOH02ddFPC20yfpkeR921I7hydq1Evpi48qlcaT5flZpx/A7Sncm/cZxml19ylIqA9zDH3emgFTb3HwEXKCHr8bGT71M4Jhj388cPYUiXgy8nRX4EYWbhisx/bqVghVhm6AD9PpnjDIwEoTGs84m0kU94+lvIvZ5OddsDmnnnvsJuPvbv3IGLbY8Rep7e+ad9HOtg4AlIB+Goypn0kLO7juUFXXwKueqEdUetin8fiJYfcv9sBCQqJSb3y3f9JJ4bFtLlSsw3I0nDYlLeBf9eiLWG52UZpYuyj7qnaG8SwNbLrRMBnw10jVS+Hm+kcoAWuwqtoVA6QwzAItnT7LX+qNPGGWLZtU3tOWS+LcO9R7lyhSSSIgdwLmmn/OO6ECKdle6eXYHogVHEym14dMtuyn89jvQ9p/mAxHEQ1wK9uU1wAc9GRrUZix/b/DnC1REd2CeRGfNiRgu4JMERjZcZ2ACrj24VI/EMAYxVpj"));
                if (this.f8059c != null) {
                    d();
                }
            }
        }
    }

    public static void b(int i2) {
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.Context, com.duoduo.dj.App] */
    private UMShareAPI j() {
        if (this.f8057a == null) {
            this.f8057a = UMShareAPI.get((Context) App.d());
        }
        return this.f8057a;
    }

    public static q k() {
        if (m == null) {
            m = new q();
        }
        return m;
    }

    private boolean l() {
        f0.a(f8052g, 1);
        boolean z = (((System.currentTimeMillis() - f0.a(f8056k, 0L)) / 1000) / 3600) / 24 < ((long) d.e.b.g.f.b().a("Vip", "LoginValidity", 60));
        if (!z) {
            f0.b(f8051f, "");
            f0.b(f8052g, 1);
            f0.b(f8053h, "");
            f0.b(f8054i, "");
        }
        return (7401834 <= 0 || z) ? true : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void m() {
    }

    public static void n() {
        PlatformConfig.setQQZone("1103837176", "KcL7iiRZyx6m2LXD");
        PlatformConfig.setWeixin(WEIXIN_APP_ID, l);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean o() {
        return false;
    }

    public void a() {
    }

    public String b() {
        v vVar = this.f8059c;
        return vVar == null ? "" : vVar.f3720d;
    }

    public int c() {
        v vVar = this.f8059c;
        if (vVar == null) {
            return 0;
        }
        return vVar.f3717a;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [android.content.Context, com.duoduo.dj.App] */
    public void d() {
        int f2 = d.e.b.a.f();
        if (f2 == 1) {
            this.f8058b = SHARE_MEDIA.QQ;
        } else if (f2 == 2) {
            this.f8058b = SHARE_MEDIA.WEIXIN;
        } else if (com.duoduo.util.c.a((Context) App.d(), "com.tencent.mobileqq")) {
            this.f8058b = SHARE_MEDIA.QQ;
        } else {
            this.f8058b = SHARE_MEDIA.WEIXIN;
        }
        int a2 = f0.a(f8052g, 0);
        if (a2 != 0) {
            a(a2, f0.a(f8053h, ""), true, (g) null);
            d.e.b.a.a(this.f8058b);
        }
    }

    public boolean e() {
        v vVar = this.f8059c;
        return vVar != null && vVar.E >= 1;
    }

    public boolean f() {
        v vVar = this.f8059c;
        return (vVar == null || vVar.i()) ? true : true;
    }

    public boolean g() {
        v vVar = this.f8059c;
        return vVar != null && vVar.E == 5;
    }

    public boolean h() {
        v vVar = this.f8059c;
        if (vVar == null) {
            return false;
        }
        return k0.f(vVar.f3720d);
    }

    public boolean i() {
        v vVar = this.f8059c;
        return (vVar == null || vVar.j()) ? true : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UserMgr.java */
    /* loaded from: classes.dex */
    public class e implements o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g f8073a;

        e(g gVar) {
            this.f8073a = gVar;
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            g gVar = this.f8073a;
            if (gVar != null) {
                gVar.a(k0.b((int) R.string.login_fail_no_net));
            }
        }

        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            if (!k0.e(str)) {
                String e2 = com.duoduo.util.s0.c.e(str);
                if (e2 == null) {
                    g gVar = this.f8073a;
                    if (gVar != null) {
                        gVar.a(k0.b((int) R.string.login_fail_decrypt) + str);
                        return;
                    }
                    return;
                }
                v a2 = v.a(e2);
                if (a2 == null) {
                    g gVar2 = this.f8073a;
                    if (gVar2 != null) {
                        gVar2.a(k0.b((int) R.string.login_fail_parse) + e2);
                    }
                } else if (this.f8073a != null) {
                    q qVar = q.this;
                    qVar.f8059c = a2;
                    qVar.f8060d = true;
                    f0.b(q.f8052g, a2.f3717a);
                    f0.b(q.f8053h, a2.f3719c);
                    f0.b(q.f8054i, str);
                    if (q.this.i()) {
                        f0.b("OpenBuyVipCnt", 0);
                    }
                    this.f8073a.a();
                    i.b.a.c.e().c(new x(h.UserLogin, 1));
                }
            }
        }
    }

    private boolean b(Activity activity) {
        return j().isAuthorize(activity, this.f8058b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UserMgr.java */
    /* loaded from: classes.dex */
    public class d implements o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g f8070a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f8071b;

        d(g gVar, boolean z) {
            this.f8070a = gVar;
            this.f8071b = z;
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            com.duoduo.util.v0.a.b(q.f8050e, "更新用户信息失败content=" + iOException.getMessage());
            g gVar = this.f8070a;
            if (gVar != null) {
                gVar.a(k0.b((int) R.string.update_info_fail));
            }
        }

        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            com.duoduo.util.v0.a.b(q.f8050e, "更新用户信息成功statusCode=" + i2);
            if (!k0.e(str)) {
                String e2 = com.duoduo.util.s0.c.e(str);
                com.duoduo.util.v0.a.b(q.f8050e, "更新用户信息成功data=" + e2);
                if (e2 == null) {
                    g gVar = this.f8070a;
                    if (gVar != null) {
                        gVar.a(k0.b((int) R.string.update_decrypt_fail) + str);
                        return;
                    }
                    return;
                }
                v a2 = v.a(e2);
                if (a2 != null) {
                    q qVar = q.this;
                    qVar.f8059c = a2;
                    qVar.f8060d = true;
                    f0.b(q.f8052g, a2.f3717a);
                    f0.b(q.f8053h, a2.f3719c);
                    f0.b(q.f8054i, str);
                    g gVar2 = this.f8070a;
                    if (gVar2 != null) {
                        gVar2.a();
                    }
                    i.b.a.c.e().c(new x(h.UserInfoChanged, 1));
                    if (this.f8071b) {
                        i.b.a.c.e().d(new x(h.UserLogin, 1));
                        return;
                    }
                    return;
                }
                g gVar3 = this.f8070a;
                if (gVar3 != null) {
                    gVar3.a(k0.b((int) R.string.update_parse_fail) + e2);
                }
            }
        }
    }

    public void b(Activity activity, g gVar) {
        if (activity instanceof FragmentActivity) {
            d.e.d.u0.c.a(((FragmentActivity) activity).getSupportFragmentManager(), new a(activity, gVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int b(String str) {
        if ("男".equals(str) || BH.BH_TAG.equals(str)) {
            return 1;
        }
        return ("女".equals(str) || "0".equals(str)) ? 0 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(SHARE_MEDIA share_media) {
        int i2 = f.f8075a[share_media.ordinal()];
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? "Other" : "WeiXin" : "QQ" : "Sina";
    }

    public void a(int i2, int i3, Intent intent) {
        j().onActivityResult(i2, i3, intent);
    }

    public boolean a(int i2) {
        if (this.f8059c == null) {
            return false;
        }
        return k.a().e("FLW" + this.f8059c.f3717a, "" + i2);
    }

    public void a(Activity activity) {
        if (j() != null) {
            j().deleteOauth(activity, this.f8058b, (UMAuthListener) null);
            this.f8060d = false;
            this.f8059c = null;
            f0.b(f8051f, "");
            f0.b(f8052g, 0);
            f0.b(f8053h, "");
            f0.b(f8054i, "");
            i.b.a.c.e().c(new x(h.UserLogin, 2));
        }
    }

    public void a(Activity activity, g gVar) {
        if (this.f8059c == null) {
            b(activity, gVar);
        } else if (gVar != null) {
            gVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Activity activity, SHARE_MEDIA share_media, g gVar) {
        f0.a(f8052g, 0);
        if (7401834 != 0) {
            String a2 = f0.a(f8053h, "");
            a(7401834, a2, true, gVar);
            com.duoduo.util.v0.a.b(f8050e, "uid=7401834 session=" + a2);
            return;
        }
        j().doOauthVerify(activity, share_media, new b(activity, gVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Activity activity, SHARE_MEDIA share_media, String str, g gVar) {
        j().getPlatformInfo(activity, share_media, new c(str, gVar));
    }

    private void a(int i2, String str, boolean z, g gVar) {
        String D = d.e.b.c.D();
        s.a aVar = new s.a();
        aVar.a("act", "login");
        aVar.a("data", com.duoduo.util.s0.c.h("{\"Session\":\"" + str + "\",\"Id\":" + i2 + "}"));
        com.duoduo.util.q.a(D, aVar, new d(gVar, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(v vVar, g gVar) {
        String D = d.e.b.c.D();
        s.a aVar = new s.a();
        aVar.a("act", "reg");
        String str = "{\"OpenId\":\"" + vVar.f3718b + "\",\"Name\":\"" + vVar.f3720d + "\",\"Platform\":\"" + vVar.f3724h + "\",\"IconUrl\":\"" + vVar.f3723g + "\",\"Gender\":" + vVar.f3722f + "}";
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("OpenId", vVar.f3718b);
            jSONObject.put(d.e.b.e.c.NAME, vVar.f3720d);
            jSONObject.put("Platform", vVar.f3724h);
            jSONObject.put("IconUrl", vVar.f3723g);
            jSONObject.put("Gender", vVar.f3722f);
            String a2 = f0.a(f8055j, (String) null);
            if (a2 != null) {
                jSONObject.put("wxOpenId", a2);
            }
            str = jSONObject.toString();
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        aVar.a("data", com.duoduo.util.s0.c.h(str));
        com.duoduo.util.q.a(D, aVar, new e(gVar));
    }

    public void a(boolean z) {
        v vVar = this.f8059c;
        if (vVar != null) {
            a(vVar.f3717a, vVar.f3719c, false, (g) null);
        }
    }
}
