package com.limit.cache.p342ui.page.login;

import android.app.Activity;
import com.basics.frame.bean.Auth;
import com.basics.frame.bean.UserInfo;
import com.limit.cache.ApplicationC5344b;

/* renamed from: com.limit.cache.ui.page.login.e */
/* loaded from: classes.dex */
public final class C5782e {

    /* renamed from: a */
    public static final C5782e f23785a = new C5782e();

    private C5782e() {
    }

    /* renamed from: a */
    public final void m6296a(UserInfo userInfo, Activity activity) {
        ApplicationC5344b applicationC5344b = ApplicationC5344b.f22811h;
        String str = null;
        String userId = userInfo == null ? null : userInfo.getUserId();
        if (userInfo != null) {
            str = userInfo.getToken();
        }
        applicationC5344b.m14594o(new Auth(userId, str));
        if (userInfo != null) {
            ApplicationC5344b.f22811h.m14590s(userInfo);
        }
    }
}
