package p067e.slzhibo.library.http.interceptor;

import android.support.annotation.NonNull;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.slzhibo.library.utils.UserInfoManager;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Response;

/* renamed from: e.t.a.g.l.e */
/* loaded from: classes2.dex */
public class StatisticsHeaderInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        return chain.proceed(chain.request().newBuilder().header("deviceType", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME).header("appId", UserInfoManager.getInstance().getAppId()).build());
    }
}
