package com.basics.frame.base;

import android.app.Application;
import android.text.TextUtils;
import com.basics.frame.bean.Auth;
import com.basics.frame.bean.PromoLink;
import com.basics.frame.bean.UserInfo;
import java.util.ArrayList;
import p063c.p089d.p090a.p092k.C1463c;
import p063c.p089d.p090a.p093l.C1495y;
import p063c.p120j.p189c.C2807f;

/* renamed from: com.basics.frame.base.b */
/* loaded from: classes.dex */
public class ApplicationC3387b extends Application {

    /* renamed from: a */
    public static ApplicationC3387b f13696a;

    /* renamed from: b */
    private UserInfo f13697b;

    /* renamed from: c */
    private Auth f13698c;

    /* renamed from: d */
    private PromoLink f13699d;

    /* renamed from: e */
    private String f13700e;

    /* renamed from: f */
    public String f13701f;

    /* renamed from: a */
    public void m15545a() {
        this.f13697b = null;
        UserInfo userInfo = new UserInfo();
        this.f13697b = userInfo;
        m15527s(userInfo);
    }

    /* renamed from: b */
    public Auth m15544b() {
        if (this.f13698c == null) {
            String str = (String) C1495y.m21629c("auth", "");
            if (!TextUtils.isEmpty(str)) {
                this.f13698c = (Auth) new C2807f().m17050i(str, Auth.class);
            }
        }
        return this.f13698c;
    }

    /* renamed from: c */
    public String m15543c() {
        return this.f13701f;
    }

    /* renamed from: d */
    public String m15542d() {
        return (String) C1495y.m21629c("loginAccount", "");
    }

    /* renamed from: e */
    public String m15541e() {
        return (String) C1495y.m21629c("loginPwd", "");
    }

    /* renamed from: f */
    public PromoLink m15540f() {
        if (this.f13699d == null) {
            String str = (String) C1495y.m21629c("promoLink", "");
            if (!TextUtils.isEmpty(str)) {
                this.f13699d = (PromoLink) new C2807f().m17050i(str, PromoLink.class);
            }
        }
        return this.f13699d;
    }

    /* renamed from: g */
    public C1463c m15539g() {
        String str = (String) C1495y.m21629c("tips", "");
        return !TextUtils.isEmpty(str) ? (C1463c) new C2807f().m17050i(str, C1463c.class) : new C1463c(new ArrayList(), new ArrayList());
    }

    /* renamed from: h */
    public UserInfo m15538h() {
        if (this.f13697b == null) {
            String str = (String) C1495y.m21629c("userinfo", "");
            if (!TextUtils.isEmpty(str)) {
                this.f13697b = (UserInfo) new C2807f().m17050i(str, UserInfo.class);
            } else {
                new UserInfo();
            }
        }
        if (this.f13697b == null) {
            this.f13697b = new UserInfo();
        }
        return this.f13697b;
    }

    /* renamed from: i */
    public boolean m15537i() {
        return m15535k() || m15536j();
    }

    /* renamed from: j */
    public boolean m15536j() {
        return m15538h().getIs_super_vip() == 1;
    }

    /* renamed from: k */
    public boolean m15535k() {
        return m15538h().getIs_vip() == 1;
    }

    /* renamed from: l */
    public boolean m15534l() {
        return m15538h().getIs_visitor() != 2;
    }

    /* renamed from: m */
    public void m15533m(String str) {
        C1495y.m21628d("loginAccount", str);
    }

    /* renamed from: n */
    public void m15532n(String str) {
        C1495y.m21628d("loginPwd", str);
    }

    /* renamed from: o */
    public void m15531o(Auth auth) {
        this.f13698c = auth;
        C1495y.m21628d("auth", new C2807f().m17041r(auth));
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        f13696a = this;
    }

    /* renamed from: p */
    public void m15530p(PromoLink promoLink) {
        C1495y.m21628d("promiLink", new C2807f().m17041r(promoLink));
        this.f13699d = promoLink;
    }

    /* renamed from: q */
    public void m15529q(String str) {
        C1495y.m21628d("re_today_view_times", str);
        this.f13700e = str;
    }

    /* renamed from: r */
    public void m15528r(C1463c c1463c) {
        C1495y.m21628d("tips", new C2807f().m17041r(c1463c));
    }

    /* renamed from: s */
    public void m15527s(UserInfo userInfo) {
        this.f13697b = userInfo;
        C1495y.m21628d("userinfo", new C2807f().m17041r(userInfo));
    }
}
