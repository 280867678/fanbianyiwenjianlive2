package com.basics.frame.base;

import android.app.Application;
import android.text.TextUtils;
import com.basics.frame.bean.Auth;
import com.basics.frame.bean.PromoLink;
import com.basics.frame.bean.UserInfo;
import java.util.ArrayList;
import p063c.p089d.p090a.p092k.C1432c;
import p063c.p089d.p090a.p093l.C1460w;
import p063c.p118i.p187c.C2765f;

/* renamed from: com.basics.frame.base.b */
/* loaded from: classes.dex */
public class ApplicationC3307b extends Application {

    /* renamed from: a */
    public static ApplicationC3307b f13548a;

    /* renamed from: b */
    private UserInfo f13549b;

    /* renamed from: c */
    private Auth f13550c;

    /* renamed from: d */
    private PromoLink f13551d;

    /* renamed from: e */
    private String f13552e;

    /* renamed from: f */
    public String f13553f;

    /* renamed from: a */
    public void mo12198a() {
        this.f13549b = null;
        UserInfo userInfo = new UserInfo();
        this.f13549b = userInfo;
        mo12217s(userInfo);
    }

    /* renamed from: b */
    public Auth mo12199b() {
        if (this.f13550c == null) {
            String str = (String) C1460w.m7428c("auth", "");
            if (!TextUtils.isEmpty(str)) {
                this.f13550c = (Auth) new C2765f().mo9868i(str, Auth.class);
            }
        }
        return this.f13550c;
    }

    /* renamed from: c */
    public String mo12200c() {
        return this.f13553f;
    }

    /* renamed from: d */
    public String mo12201d() {
        return (String) C1460w.m7428c("loginAccount", "");
    }

    /* renamed from: e */
    public String mo12202e() {
        return (String) C1460w.m7428c("loginPwd", "");
    }

    /* renamed from: f */
    public PromoLink mo12203f() {
        if (this.f13551d == null) {
            String str = (String) C1460w.m7428c("promoLink", "");
            if (!TextUtils.isEmpty(str)) {
                this.f13551d = (PromoLink) new C2765f().mo9868i(str, PromoLink.class);
            }
        }
        return this.f13551d;
    }

    /* renamed from: g */
    public C1432c mo12204g() {
        String str = (String) C1460w.m7428c("tips", "");
        return !TextUtils.isEmpty(str) ? (C1432c) new C2765f().mo9868i(str, C1432c.class) : new C1432c(new ArrayList(), new ArrayList());
    }

    /* renamed from: h */
    public UserInfo mo12205h() {
        if (this.f13549b == null) {
            String str = (String) C1460w.m7428c("userinfo", "");
            if (!TextUtils.isEmpty(str)) {
                this.f13549b = (UserInfo) new C2765f().mo9868i(str, UserInfo.class);
            } else {
                new UserInfo();
            }
        }
        if (this.f13549b == null) {
            this.f13549b = new UserInfo();
        }
        return this.f13549b;
    }

    /* renamed from: i */
    public boolean mo12206i() {
        return mo12208k() || mo12207j();
    }

    /* renamed from: j */
    public boolean mo12207j() {
        return mo12205h().getIs_super_vip() == 1;
    }

    /* renamed from: k */
    public boolean mo12208k() {
        return mo12205h().getIs_vip() == 1;
    }

    /* renamed from: l */
    public boolean mo12209l() {
        return mo12205h().getIs_visitor() != 2;
    }

    /* renamed from: m */
    public void mo12210m(String str) {
        C1460w.m7429d("loginAccount", str);
    }

    /* renamed from: n */
    public void mo12211n(String str) {
        C1460w.m7429d("loginPwd", str);
    }

    /* renamed from: o */
    public void mo12212o(Auth auth) {
        this.f13550c = auth;
        C1460w.m7429d("auth", new C2765f().mo9876r(auth));
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        f13548a = this;
    }

    /* renamed from: p */
    public void mo12214p(PromoLink promoLink) {
        C1460w.m7429d("promiLink", new C2765f().mo9876r(promoLink));
        this.f13551d = promoLink;
    }

    /* renamed from: q */
    public void mo12215q(String str) {
        C1460w.m7429d("re_today_view_times", str);
        this.f13552e = str;
    }

    /* renamed from: r */
    public void mo12216r(C1432c c1432c) {
        C1460w.m7429d("tips", new C2765f().mo9876r(c1432c));
    }

    /* renamed from: s */
    public void mo12217s(UserInfo userInfo) {
        this.f13549b = userInfo;
        C1460w.m7429d("userinfo", new C2765f().mo9876r(userInfo));
    }
}
