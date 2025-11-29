package com.seven.movie.imgsearch.net;

import com.common.use.util.EncryptUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/imgsearch/net/SearchImgIntercept;", "Lokhttp3/Interceptor;", "()V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "module_img_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes13.dex */
public final class SearchImgIntercept implements Interceptor {
    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        String encryptMD5ToString = EncryptUtils.encryptMD5ToString(currentTimeMillis + RetrofitHelper.getInstance().getmImgSearchDomain().getSecretKey());
        Intrinsics.checkNotNullExpressionValue(encryptMD5ToString, "EncryptUtils.encryptMD5ToString(validateValue)");
        if (encryptMD5ToString != null) {
            String lowerCase = encryptMD5ToString.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
            Request.Builder newBuilder = chain.request().newBuilder();
            newBuilder.addHeader("jdbsign", currentTimeMillis + '.' + RetrofitHelper.getInstance().getmImgSearchDomain().getSecretId() + '.' + lowerCase);
            return chain.proceed(newBuilder.build());
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }
}
