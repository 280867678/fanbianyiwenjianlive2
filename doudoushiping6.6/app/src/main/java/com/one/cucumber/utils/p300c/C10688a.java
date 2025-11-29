package com.one.cucumber.utils.p300c;

import android.content.Context;
import android.text.TextUtils;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.LiveLoginInfo;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10724x;
import com.tomatolive.library.TomatoLiveSDK;
import com.tomatolive.library.model.UserEntity;
import com.tomatolive.library.utils.UserInfoManager;

/* renamed from: com.one.cucumber.utils.c.a */
/* loaded from: classes4.dex */
public class C10688a {

    /* renamed from: c */
    private static final C10688a f36297c = new C10688a();

    /* renamed from: d */
    private final long f36300d = 86400000;

    /* renamed from: a */
    public TomatoLiveSDK.LiveSDKLoginCallbackListener f36298a = new TomatoLiveSDK.LiveSDKLoginCallbackListener() { // from class: com.one.cucumber.utils.c.a.1
        @Override // com.tomatolive.library.TomatoLiveSDK.LiveSDKLoginCallbackListener
        public void onLoginSuccessListener(Context context) {
            C10624ag.m36660a("TCT", "直播SDK登录成功");
            LiveLoginInfo o = C10633an.m36595a().m36555o();
            o.setLoginLive(true);
            C10633an.m36595a().m36591a(o);
        }

        @Override // com.tomatolive.library.TomatoLiveSDK.LiveSDKLoginCallbackListener
        public void onLoginFailListener(Context context) {
            C10624ag.m36660a("TCT", "直播SDK登录失败");
            LiveLoginInfo o = C10633an.m36595a().m36555o();
            o.setLoginLive(false);
            C10633an.m36595a().m36591a(o);
        }
    };

    /* renamed from: b */
    public TomatoLiveSDK.LiveSDKLogoutCallbackListener f36299b = new TomatoLiveSDK.LiveSDKLogoutCallbackListener() { // from class: com.one.cucumber.utils.c.a.2
        @Override // com.tomatolive.library.TomatoLiveSDK.LiveSDKLogoutCallbackListener
        public void onLogoutSuccessListener(Context context) {
            C10624ag.m36660a("TCT", "直播SDK登出成功");
            C10633an.m36595a().m36582a(C8911g.f29005O, "");
            TomatoLiveSDK.getSingleton().clearUserTokenInfo();
            LiveLoginInfo o = C10633an.m36595a().m36555o();
            o.setLoginLive(false);
            o.setReportTime(0L);
            C10633an.m36595a().m36591a(o);
        }

        @Override // com.tomatolive.library.TomatoLiveSDK.LiveSDKLogoutCallbackListener
        public void onLogoutFailListener(Context context) {
            C10624ag.m36660a("TCT", "直播SDK登出失败");
            C10633an.m36595a().m36582a(C8911g.f29005O, "");
            TomatoLiveSDK.getSingleton().clearUserTokenInfo();
            LiveLoginInfo o = C10633an.m36595a().m36555o();
            o.setLoginLive(false);
            o.setReportTime(0L);
            C10633an.m36595a().m36591a(o);
        }
    };

    private C10688a() {
    }

    /* renamed from: a */
    public static C10688a m36253a() {
        return f36297c;
    }

    /* renamed from: a */
    public UserEntity m36251a(UserInfoBean userInfoBean) {
        String str;
        UserEntity userEntity = new UserEntity();
        userEntity.setUserId(String.valueOf(userInfoBean.getUserId()));
        int i = userInfoBean.getGender() == 0 ? 2 : 1;
        userEntity.setSex(i + "");
        userEntity.setAvatar(C8915i.m41417a(1002) + userInfoBean.getIcon());
        userEntity.setToken(C10633an.m36595a().m36566f(C8911g.f29005O));
        if (!TextUtils.isEmpty(userInfoBean.getAliasName())) {
            str = userInfoBean.getAliasName();
        } else if (!TextUtils.isEmpty(userInfoBean.getName())) {
            str = userInfoBean.getName();
        } else {
            str = C10724x.m35991b(userInfoBean.getPhone());
        }
        if (TextUtils.isEmpty(str)) {
            str = "游客";
        }
        userEntity.setName(str);
        return userEntity;
    }

    /* renamed from: a */
    public void m36252a(Context context) {
        UserInfoManager.getInstance().loadUserInfo(m36251a(C10633an.m36595a().m36558l()));
        TomatoLiveSDK.getSingleton().loginSDK(context, this.f36298a);
    }

    /* renamed from: b */
    public void m36249b(Context context) {
        TomatoLiveSDK.getSingleton().exitSDK(context, this.f36299b);
    }

    /* renamed from: c */
    public boolean m36248c(Context context) {
        C10633an.m36595a().m36558l();
        boolean z = false;
        if (TextUtils.isEmpty(C10633an.m36595a().m36556n())) {
            return false;
        }
        LiveLoginInfo o = C10633an.m36595a().m36555o();
        if (86400000 < System.currentTimeMillis() - o.getReportTime()) {
            z = true;
        }
        if (!o.isLoginLive()) {
            m36253a().m36252a(context);
        }
        return z;
    }

    /* renamed from: a */
    public void m36250a(String str, String str2) {
        TomatoLiveSDK.getSingleton().updateAdvChannelField(str, str2);
    }
}
