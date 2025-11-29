package e.t.a.g.l;

import android.support.annotation.NonNull;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.slzhibo.library.utils.UserInfoManager;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Response;

/* compiled from: StatisticsHeaderInterceptor.java */
/* loaded from: classes2.dex */
public class e implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        return chain.proceed(chain.request().newBuilder().header("deviceType", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME).header("appId", UserInfoManager.getInstance().getAppId()).build());
    }
}
