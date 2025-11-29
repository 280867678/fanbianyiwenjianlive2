package p067e.slzhibo.library.http.interceptor;

import android.support.annotation.NonNull;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.utils.UserInfoManager;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Response;
import p067e.blankj.utilcode.util.DeviceUtils;
import p067e.slzhibo.library.utils.C5970b0;

/* renamed from: e.t.a.g.l.a */
/* loaded from: classes2.dex */
public class AddHeaderInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        return chain.proceed(chain.request().newBuilder().header("deviceType", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME).header("appId", UserInfoManager.getInstance().getAppId()).header("appKey", SLLiveSDK.getSingleton().APP_KEY).header("sdkVersion", "3.6.0").header("osVersion", DeviceUtils.m10350d()).header("deviceName", DeviceUtils.m10351c()).header("timeStampStr", String.valueOf(System.currentTimeMillis() / 1000)).header("randomStr", C5970b0.m1626a(16)).header("deviceId", DeviceUtils.m10353a()).header("openId", UserInfoManager.getInstance().getAppOpenId()).header("token", UserInfoManager.getInstance().getToken()).header("userId", UserInfoManager.getInstance().getUserId()).build());
    }
}
