package com.limit.cache.p348ui.page.login;

import android.app.Activity;
import com.basics.frame.bean.Auth;
import com.basics.frame.bean.UserInfo;
import com.limit.cache.ApplicationC5437b;

/* renamed from: com.limit.cache.ui.page.login.j */
/* loaded from: classes.dex */
public final class C6057j {

    /* renamed from: a */
    public static final C6057j f24392a = new C6057j();

    private C6057j() {
    }

    /* renamed from: a */
    public final void m6619a(UserInfo userInfo, Activity activity) {
        ApplicationC5437b applicationC5437b = ApplicationC5437b.f23061h;
        String str = null;
        String userId = userInfo == null ? null : userInfo.getUserId();
        if (userInfo != null) {
            str = userInfo.getToken();
        }
        applicationC5437b.m15531o(new Auth(userId, str));
        if (userInfo != null) {
            ApplicationC5437b.f23061h.m15527s(userInfo);
        }
    }
}
