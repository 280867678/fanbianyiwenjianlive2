package com.limit.cache.p343ui.page.login;

import android.app.Activity;
import com.basics.frame.bean.Auth;
import com.basics.frame.bean.UserInfo;
import com.limit.cache.ApplicationC5319b;

/* renamed from: com.limit.cache.ui.page.login.e */
/* loaded from: classes.dex */
public final class C5756e {

    /* renamed from: a */
    public static final C5756e f21633a = new C5756e();

    private C5756e() {
    }

    /* renamed from: a */
    public final void mo21450a(UserInfo userInfo, Activity activity) {
        ApplicationC5319b applicationC5319b = ApplicationC5319b.f20658h;
        String str = null;
        String userId = userInfo == null ? null : userInfo.getUserId();
        if (userInfo != null) {
            str = userInfo.getToken();
        }
        applicationC5319b.mo12212o(new Auth(userId, str));
        if (userInfo != null) {
            ApplicationC5319b.f20658h.mo12217s(userInfo);
        }
    }
}
