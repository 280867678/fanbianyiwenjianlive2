package com.seven.movie.imgsearch.net;

import com.common.use.util.EncryptUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Interceptor.Chain;
import okhttp3.Request$Builder;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/seven/movie/imgsearch/net/SearchImgIntercept;", "Lokhttp3/Interceptor;", "()V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "module_img_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SearchImgIntercept implements Interceptor {
    @NotNull
    public Response intercept(@NotNull Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        long currentTimeMillis = System.currentTimeMillis() / ((long) 1000);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(currentTimeMillis);
        stringBuilder.append(RetrofitHelper.getInstance().getmImgSearchDomain().getSecretKey());
        String encryptMD5ToString = EncryptUtils.encryptMD5ToString(stringBuilder.toString());
        Intrinsics.checkNotNullExpressionValue(encryptMD5ToString, "EncryptUtils.encryptMD5ToString(validateValue)");
        if (encryptMD5ToString != null) {
            encryptMD5ToString = encryptMD5ToString.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(encryptMD5ToString, "(this as java.lang.String).toLowerCase()");
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(currentTimeMillis);
            stringBuilder2.append('.');
            stringBuilder2.append(RetrofitHelper.getInstance().getmImgSearchDomain().getSecretId());
            stringBuilder2.append('.');
            stringBuilder2.append(encryptMD5ToString);
            String stringBuilder3 = stringBuilder2.toString();
            Request$Builder newBuilder = chain.request().newBuilder();
            newBuilder.addHeader("jdbsign", stringBuilder3);
            return chain.proceed(newBuilder.build());
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }
}
