package com.tomatolive.library.http.interceptor;

import android.support.annotation.AbstractC0208af;
import com.tomatolive.library.utils.LogConstants;
import com.tomatolive.library.utils.UserInfoManager;
import java.io.IOException;
import okhttp3.AbstractC20158w;
import okhttp3.C19977ad;

/* loaded from: classes5.dex */
public class StatisticsHeaderInterceptor implements AbstractC20158w {
    @Override // okhttp3.AbstractC20158w
    public C19977ad intercept(@AbstractC0208af AbstractC20158w.AbstractC20159a aVar) throws IOException {
        return aVar.mo7634a(aVar.mo7636a().m8564f().m8557a("deviceType", "android").m8557a(LogConstants.APP_ID, UserInfoManager.getInstance().getAppId()).m8544d());
    }
}
