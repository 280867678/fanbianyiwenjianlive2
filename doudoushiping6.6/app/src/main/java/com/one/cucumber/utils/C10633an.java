package com.one.cucumber.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.one.cucumber.base.BaseApplication;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.entity.CodeQrBean;
import com.one.cucumber.entity.LiveLoginInfo;
import com.one.cucumber.entity.LoginInfo;
import com.one.cucumber.entity.ParamBean;
import com.one.cucumber.entity.StartUpCombine;
import com.one.cucumber.entity.UserInfoBean;
import java.util.Date;
import java.util.Set;

/* renamed from: com.one.cucumber.utils.an */
/* loaded from: classes2.dex */
public class C10633an {

    /* renamed from: a */
    public static final String f36129a = "RESUME_VIDEO_ID";

    /* renamed from: b */
    public static final String f36130b = "RESUME_VIDEO_TIME";

    /* renamed from: c */
    private static final String f36131c = "PreferencesUtil";

    /* renamed from: e */
    private static Context f36132e = BaseApplication.application();

    /* renamed from: f */
    private static C10633an f36133f;

    /* renamed from: g */
    private SharedPreferences f36135g;

    /* renamed from: h */
    private SharedPreferences.Editor f36136h;

    /* renamed from: i */
    private LoginInfo f36137i;

    /* renamed from: k */
    private UserInfoBean f36139k;

    /* renamed from: l */
    private LiveLoginInfo f36140l;

    /* renamed from: m */
    private int f36141m;

    /* renamed from: n */
    private String f36142n;

    /* renamed from: o */
    private ParamBean f36143o;

    /* renamed from: p */
    private CodeQrBean f36144p;

    /* renamed from: j */
    private int f36138j = 1;

    /* renamed from: d */
    private Gson f36134d = new Gson();

    /* renamed from: a */
    public static C10633an m36595a() {
        if (f36133f == null) {
            f36133f = new C10633an(f36132e);
        }
        return f36133f;
    }

    /* renamed from: b */
    public static void m36579b() {
        if (f36133f == null) {
            f36133f = new C10633an(f36132e);
        }
    }

    private C10633an(Context context) {
        this.f36135g = context.getSharedPreferences(C8911g.f28993C, 0);
        this.f36136h = this.f36135g.edit();
        m36550t();
    }

    /* renamed from: t */
    private void m36550t() {
        String f = m36566f(C8911g.f28994D);
        if (!TextUtils.isEmpty(f)) {
            this.f36137i = (LoginInfo) this.f36134d.fromJson(f, (Class<Object>) LoginInfo.class);
        }
        String f2 = m36566f(C8911g.f28995E);
        if (!TextUtils.isEmpty(f2)) {
            this.f36139k = (UserInfoBean) this.f36134d.fromJson(f2, (Class<Object>) UserInfoBean.class);
        }
        String f3 = m36566f(C8911g.f29004N);
        if (!TextUtils.isEmpty(f3)) {
            this.f36140l = (LiveLoginInfo) this.f36134d.fromJson(f3, (Class<Object>) LiveLoginInfo.class);
        }
    }

    /* renamed from: a */
    public void m36590a(LoginInfo loginInfo) {
        if (loginInfo != null) {
            this.f36137i = loginInfo;
            this.f36138j++;
            m36582a(C8911g.f28994D, BaseApplication.getGson().toJson(loginInfo));
        }
    }

    /* renamed from: c */
    public void m36573c() {
        this.f36137i = null;
        m36582a(C8911g.f28994D, (String) null);
    }

    /* renamed from: d */
    public LoginInfo m36571d() {
        if (this.f36137i == null) {
            this.f36137i = new LoginInfo();
        }
        return this.f36137i;
    }

    /* renamed from: e */
    public String m36569e() {
        LoginInfo loginInfo = this.f36137i;
        return loginInfo != null ? loginInfo.getAuthorization() : "";
    }

    /* renamed from: f */
    public int m36567f() {
        return this.f36138j;
    }

    /* renamed from: a */
    public void m36587a(UserInfoBean userInfoBean) {
        this.f36139k = userInfoBean;
        if (userInfoBean != null) {
            m36582a(C8911g.f28995E, BaseApplication.getGson().toJson(userInfoBean));
        } else {
            m36582a(C8911g.f28995E, "");
        }
    }

    /* renamed from: g */
    public void m36565g() {
        UserInfoBean userInfoBean = this.f36139k;
        if (userInfoBean != null) {
            String myInviteCode = userInfoBean.getMyInviteCode();
            Date b = C10713q.m36116b(new Date());
            m36583a(myInviteCode + C8911g.f29003M, b.getTime());
        }
    }

    /* renamed from: h */
    public long m36563h() {
        UserInfoBean userInfoBean = this.f36139k;
        if (userInfoBean == null) {
            return 0L;
        }
        String myInviteCode = userInfoBean.getMyInviteCode();
        return m36572c(myInviteCode + C8911g.f29003M);
    }

    /* renamed from: a */
    public boolean m36586a(String str) {
        String b = m36575b(C8911g.f28996F, "");
        if (!TextUtils.isEmpty(b) && TextUtils.equals(str, b)) {
            return false;
        }
        m36582a(C8911g.f28996F, str);
        return true;
    }

    /* renamed from: a */
    public void m36588a(StartUpCombine startUpCombine) {
        if (startUpCombine != null) {
            m36582a(C8911g.f28997G, BaseApplication.getGson().toJson(startUpCombine));
        }
    }

    /* renamed from: i */
    public StartUpCombine m36561i() {
        String f = m36566f(C8911g.f28997G);
        if (!TextUtils.isEmpty(f)) {
            return (StartUpCombine) this.f36134d.fromJson(f, (Class<Object>) StartUpCombine.class);
        }
        return new StartUpCombine();
    }

    /* renamed from: j */
    public float m36560j() {
        return m36570d(C8911g.f29019aB);
    }

    /* renamed from: a */
    public void m36594a(float f) {
        m36585a(C8911g.f29019aB, f);
    }

    /* renamed from: k */
    public void m36559k() {
        m36585a(C8911g.f29019aB, 0.0f);
    }

    /* renamed from: l */
    public UserInfoBean m36558l() {
        String f = m36566f(C8911g.f28995E);
        if (!TextUtils.isEmpty(f)) {
            return (UserInfoBean) this.f36134d.fromJson(f, (Class<Object>) UserInfoBean.class);
        }
        return null;
    }

    /* renamed from: m */
    public long m36557m() {
        UserInfoBean userInfoBean = this.f36139k;
        if (userInfoBean != null) {
            return userInfoBean.getUserId();
        }
        UserInfoBean l = m36558l();
        if (l != null) {
            return l.getUserId();
        }
        return 0L;
    }

    /* renamed from: n */
    public String m36556n() {
        LiveLoginInfo liveLoginInfo = this.f36140l;
        return (liveLoginInfo == null || TextUtils.isEmpty(liveLoginInfo.getToken())) ? "" : this.f36140l.getToken();
    }

    /* renamed from: a */
    public void m36591a(LiveLoginInfo liveLoginInfo) {
        if (liveLoginInfo != null) {
            this.f36140l = liveLoginInfo;
            m36582a(C8911g.f29004N, this.f36134d.toJson(liveLoginInfo));
        }
    }

    /* renamed from: o */
    public LiveLoginInfo m36555o() {
        if (this.f36140l == null) {
            this.f36140l = new LiveLoginInfo();
        }
        return this.f36140l;
    }

    /* renamed from: h */
    private boolean m36562h(String str) {
        return TextUtils.isEmpty(str);
    }

    /* renamed from: a */
    public void m36584a(String str, int i) {
        if (m36562h(str)) {
            C10624ag.m36655c(f36131c, "key值为空,无法保存数据.");
            return;
        }
        this.f36136h.putInt(str, i);
        this.f36136h.commit();
    }

    /* renamed from: b */
    public int m36577b(String str) {
        if (!m36562h(str)) {
            return this.f36135g.getInt(str, 0);
        }
        C10624ag.m36655c(f36131c, "key值为空,无法获取数据.");
        return 0;
    }

    /* renamed from: b */
    public int m36576b(String str, int i) {
        if (!m36562h(str)) {
            return this.f36135g.getInt(str, i);
        }
        C10624ag.m36655c(f36131c, "key值为空,无法获取数据.");
        return i;
    }

    /* renamed from: a */
    public void m36583a(String str, long j) {
        if (m36562h(str)) {
            C10624ag.m36655c(f36131c, "key值为空,无法保存数据.");
            return;
        }
        this.f36136h.putLong(str, j);
        this.f36136h.commit();
    }

    /* renamed from: c */
    public long m36572c(String str) {
        if (!m36562h(str)) {
            return this.f36135g.getLong(str, 0L);
        }
        C10624ag.m36655c(f36131c, "key值为空,无法获取数据.");
        return 0L;
    }

    /* renamed from: a */
    public void m36585a(String str, float f) {
        if (m36562h(str)) {
            C10624ag.m36655c(f36131c, "key值为空,无法保存数据.");
            return;
        }
        this.f36136h.putFloat(str, f);
        this.f36136h.commit();
    }

    /* renamed from: d */
    public float m36570d(String str) {
        if (!m36562h(str)) {
            return this.f36135g.getFloat(str, 0.0f);
        }
        C10624ag.m36655c(f36131c, "key值为空,无法获取数据.");
        return 0.0f;
    }

    /* renamed from: a */
    public void m36580a(String str, boolean z) {
        if (m36562h(str)) {
            C10624ag.m36655c(f36131c, "key值为空,无法保存数据.");
            return;
        }
        this.f36136h.putBoolean(str, z);
        this.f36136h.commit();
    }

    /* renamed from: e */
    public boolean m36568e(String str) {
        if (!m36562h(str)) {
            return this.f36135g.getBoolean(str, false);
        }
        C10624ag.m36655c(f36131c, "key值为空,无法获取数据.");
        return false;
    }

    /* renamed from: b */
    public boolean m36574b(String str, boolean z) {
        if (!m36562h(str)) {
            return this.f36135g.getBoolean(str, z);
        }
        C10624ag.m36655c(f36131c, "key值为空,无法获取数据.");
        return z;
    }

    /* renamed from: a */
    public void m36582a(String str, String str2) {
        if (m36562h(str)) {
            C10624ag.m36655c(f36131c, "key值为空,无法保存数据.");
            return;
        }
        this.f36136h.putString(str, str2);
        this.f36136h.commit();
    }

    /* renamed from: f */
    public String m36566f(String str) {
        if (!m36562h(str)) {
            return this.f36135g.getString(str, "");
        }
        C10624ag.m36655c(f36131c, "key值为空,无法获取数据.");
        return "";
    }

    /* renamed from: b */
    public String m36575b(String str, String str2) {
        String string = this.f36135g.getString(str, str2);
        return TextUtils.isEmpty(string) ? str2 : string;
    }

    /* renamed from: a */
    public void m36581a(String str, Set<String> set) {
        if (m36562h(str)) {
            C10624ag.m36655c(f36131c, "key值为空,无法保存数据.");
            return;
        }
        this.f36136h.putStringSet(str, set);
        this.f36136h.commit();
    }

    /* renamed from: g */
    public Set<String> m36564g(String str) {
        if (!m36562h(str)) {
            return this.f36135g.getStringSet(str, null);
        }
        C10624ag.m36655c(f36131c, "key值为空,无法获取数据.");
        return null;
    }

    /* renamed from: p */
    public void m36554p() {
        this.f36136h.clear().commit();
    }

    /* renamed from: a */
    public void m36589a(ParamBean paramBean) {
        if (paramBean != null) {
            this.f36143o = paramBean;
            m36582a(C8911g.f29007Q, BaseApplication.getGson().toJson(paramBean));
        }
    }

    /* renamed from: q */
    public ParamBean m36553q() {
        String f = m36566f(C8911g.f29007Q);
        if (!TextUtils.isEmpty(f)) {
            return (ParamBean) this.f36134d.fromJson(f, (Class<Object>) ParamBean.class);
        }
        return new ParamBean();
    }

    /* renamed from: a */
    public void m36592a(CodeQrBean codeQrBean) {
        if (codeQrBean != null) {
            this.f36144p = codeQrBean;
            m36582a(C8911g.f29008R, BaseApplication.getGson().toJson(codeQrBean));
        }
    }

    /* renamed from: r */
    public CodeQrBean m36552r() {
        String f = m36566f(C8911g.f29008R);
        if (!TextUtils.isEmpty(f)) {
            return (CodeQrBean) this.f36134d.fromJson(f, (Class<Object>) CodeQrBean.class);
        }
        return null;
    }

    /* renamed from: a */
    public void m36593a(int i) {
        if (i != -1) {
            m36584a(C8911g.f29023aF, i);
        }
    }

    /* renamed from: s */
    public int m36551s() {
        return m36576b(C8911g.f29023aF, -1);
    }

    /* renamed from: b */
    public String m36578b(UserInfoBean userInfoBean) {
        String str;
        if (userInfoBean == null) {
            return "游客";
        }
        if (!TextUtils.isEmpty(userInfoBean.getAliasName())) {
            str = userInfoBean.getAliasName();
        } else if (!TextUtils.isEmpty(userInfoBean.getName())) {
            str = userInfoBean.getName();
        } else {
            str = C10724x.m35991b(userInfoBean.getPhone());
        }
        return TextUtils.isEmpty(str) ? "游客" : str;
    }
}
