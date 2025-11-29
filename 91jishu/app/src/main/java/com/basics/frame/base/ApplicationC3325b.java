package com.basics.frame.base;

import android.app.Application;
import android.text.TextUtils;
import com.basics.frame.bean.Auth;
import com.basics.frame.bean.PromoLink;
import com.basics.frame.bean.UserInfo;
import java.util.ArrayList;
import p063c.p089d.p090a.p092k.C1450c;
import p063c.p089d.p090a.p093l.C1478w;
import p063c.p118i.p187c.C2783f;

/* renamed from: com.basics.frame.base.b */
/* loaded from: classes.dex */
public class ApplicationC3325b extends Application {

    /* renamed from: a */
    public static ApplicationC3325b f13554a;

    /* renamed from: b */
    private UserInfo f13555b;

    /* renamed from: c */
    private Auth f13556c;

    /* renamed from: d */
    private PromoLink f13557d;

    /* renamed from: e */
    private String f13558e;

    /* renamed from: f */
    public String f13559f;

    /* renamed from: a */
    public void m14608a() {
        this.f13555b = null;
        UserInfo userInfo = new UserInfo();
        this.f13555b = userInfo;
        m14590s(userInfo);
    }

    /* renamed from: b */
    public Auth m14607b() {
        if (this.f13556c == null) {
            String str = (String) C1478w.m20617c("auth", "");
            if (!TextUtils.isEmpty(str)) {
                this.f13556c = (Auth) new C2783f().m16043i(str, Auth.class);
            }
        }
        return this.f13556c;
    }

    /* renamed from: c */
    public String m14606c() {
        return this.f13559f;
    }

    /* renamed from: d */
    public String m14605d() {
        return (String) C1478w.m20617c("loginAccount", "");
    }

    /* renamed from: e */
    public String m14604e() {
        return (String) C1478w.m20617c("loginPwd", "");
    }

    /* renamed from: f */
    public PromoLink m14603f() {
        if (this.f13557d == null) {
            String str = (String) C1478w.m20617c("promoLink", "");
            if (!TextUtils.isEmpty(str)) {
                this.f13557d = (PromoLink) new C2783f().m16043i(str, PromoLink.class);
            }
        }
        return this.f13557d;
    }

    /* renamed from: g */
    public C1450c m14602g() {
        String str = (String) C1478w.m20617c("tips", "");
        return !TextUtils.isEmpty(str) ? (C1450c) new C2783f().m16043i(str, C1450c.class) : new C1450c(new ArrayList(), new ArrayList());
    }

    /* renamed from: h */
    public UserInfo m14601h() {
        if (this.f13555b == null) {
            String str = (String) C1478w.m20617c("userinfo", "");
            if (!TextUtils.isEmpty(str)) {
                this.f13555b = (UserInfo) new C2783f().m16043i(str, UserInfo.class);
            } else {
                new UserInfo();
            }
        }
        if (this.f13555b == null) {
            this.f13555b = new UserInfo();
        }
        return this.f13555b;
    }

    /* renamed from: i */
    public boolean m14600i() {
        return m14598k() || m14599j();
    }

    /* renamed from: j */
    public boolean m14599j() {
        return m14601h().getIs_super_vip() == 1;
    }

    /* renamed from: k */
    public boolean m14598k() {
        return m14601h().getIs_vip() == 1;
    }

    /* renamed from: l */
    public boolean m14597l() {
        return m14601h().getIs_visitor() != 2;
    }

    /* renamed from: m */
    public void m14596m(String str) {
        C1478w.m20616d("loginAccount", str);
    }

    /* renamed from: n */
    public void m14595n(String str) {
        C1478w.m20616d("loginPwd", str);
    }

    /* renamed from: o */
    public void m14594o(Auth auth) {
        this.f13556c = auth;
        C1478w.m20616d("auth", new C2783f().m16034r(auth));
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        f13554a = this;
    }

    /* renamed from: p */
    public void m14593p(PromoLink promoLink) {
        C1478w.m20616d("promiLink", new C2783f().m16034r(promoLink));
        this.f13557d = promoLink;
    }

    /* renamed from: q */
    public void m14592q(String str) {
        C1478w.m20616d("re_today_view_times", str);
        this.f13558e = str;
    }

    /* renamed from: r */
    public void m14591r(C1450c c1450c) {
        C1478w.m20616d("tips", new C2783f().m16034r(c1450c));
    }

    /* renamed from: s */
    public void m14590s(UserInfo userInfo) {
        this.f13555b = userInfo;
        C1478w.m20616d("userinfo", new C2783f().m16034r(userInfo));
    }
}
