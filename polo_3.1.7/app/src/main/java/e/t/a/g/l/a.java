package e.t.a.g.l;

import android.support.annotation.NonNull;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.utils.UserInfoManager;
import e.b.a.b.e;
import e.t.a.i.b0;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Response;

/* compiled from: AddHeaderInterceptor.java */
/* loaded from: classes2.dex */
public class a implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        return chain.proceed(chain.request().newBuilder().header("deviceType", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME).header("appId", UserInfoManager.getInstance().getAppId()).header("appKey", SLLiveSDK.getSingleton().APP_KEY).header("sdkVersion", "3.6.0").header("osVersion", e.d()).header("deviceName", e.c()).header("timeStampStr", String.valueOf(System.currentTimeMillis() / 1000)).header("randomStr", b0.a(16)).header("deviceId", e.a()).header("openId", UserInfoManager.getInstance().getAppOpenId()).header("token", UserInfoManager.getInstance().getToken()).header("userId", UserInfoManager.getInstance().getUserId()).build());
    }
}
