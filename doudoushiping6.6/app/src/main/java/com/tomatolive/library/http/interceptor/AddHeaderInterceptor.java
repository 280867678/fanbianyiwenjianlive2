package com.tomatolive.library.http.interceptor;

import android.support.annotation.AbstractC0208af;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.blankj.utilcode.util.C3702s;
import com.tomatolive.library.TomatoLiveSDK;
import com.tomatolive.library.utils.LogConstants;
import com.tomatolive.library.utils.StringUtils;
import com.tomatolive.library.utils.UserInfoManager;
import java.io.IOException;
import okhttp3.AbstractC20158w;
import okhttp3.C19977ad;

/* loaded from: classes5.dex */
public class AddHeaderInterceptor implements AbstractC20158w {
    public static final String DEVICE_ID = "deviceId";
    public static final String RANDOM_STR = "randomStr";
    public static final String TIME_STAMP_STR = "timeStampStr";

    @Override // okhttp3.AbstractC20158w
    public C19977ad intercept(@AbstractC0208af AbstractC20158w.AbstractC20159a aVar) throws IOException {
        return aVar.mo7634a(aVar.mo7636a().m8564f().m8557a("deviceType", "android").m8557a(LogConstants.APP_ID, UserInfoManager.getInstance().getAppId()).m8557a("appKey", TomatoLiveSDK.getSingleton().APP_KEY).m8557a("sdkVersion", "3.2.2").m8557a("osVersion", C3702s.m58245c()).m8557a("deviceName", C3702s.m58240h()).m8557a(TIME_STAMP_STR, String.valueOf(System.currentTimeMillis() / 1000)).m8557a(RANDOM_STR, StringUtils.getRandomString(16)).m8557a("deviceId", C3702s.m58243e()).m8557a(LogConstants.OPEN_ID, UserInfoManager.getInstance().getAppOpenId()).m8557a("token", UserInfoManager.getInstance().getToken()).m8557a(TopicDb.COLUMN_NAME_USERID, UserInfoManager.getInstance().getUserId()).m8544d());
    }
}
