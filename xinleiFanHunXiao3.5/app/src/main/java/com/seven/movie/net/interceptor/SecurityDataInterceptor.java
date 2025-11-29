package com.seven.movie.net.interceptor;

import com.jess.arms.http.log.RequestInterceptor;
import com.seven.movie.net.global.HRequest;
import com.seven.movie.net.global.HResponse;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes14.dex */
public class SecurityDataInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        HRequest hRequest = new HRequest(chain, chain.request());
        Request buildHeader = hRequest.buildHeader();
        String aesKey = hRequest.getAesKey();
        Response proceed = chain.proceed(buildHeader);
        HResponse hResponse = new HResponse(chain, proceed);
        hResponse.setAesKey(aesKey);
        if (hResponse.httpCode(RequestInterceptor.parseResponseBody(proceed))) {
            return hResponse.getmResponse();
        }
        return hResponse.checkBodyCode();
    }
}
