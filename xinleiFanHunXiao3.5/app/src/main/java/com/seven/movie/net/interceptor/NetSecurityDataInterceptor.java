package com.seven.movie.net.interceptor;

import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.http.log.RequestInterceptor;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.net.global.CryptoHelper;
import com.seven.movie.net.global.entity.BodyEncrypt;
import com.seven.movie.net.global.entity.BodyReq;
import com.seven.movie.net.global.entity.HRequestHeader;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes14.dex */
public class NetSecurityDataInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        String parseParamsToStr = RequestInterceptor.parseParamsToStr(request);
        String path = request.url().uri().getPath();
        Request.Builder newBuilder = request.newBuilder();
        CryptoHelper cryptoHelper = new CryptoHelper(SessionManager.getDefault().getDiffServerTime());
        String key = cryptoHelper.getKey();
        String cryptoBody = cryptoHelper.cryptoBody(parseParamsToStr, key);
        String cryptoAESKey = cryptoHelper.cryptoAESKey(key);
        cryptoHelper.signImplData(path, cryptoBody);
        BodyReq bodyReq = new BodyReq();
        bodyReq.setKey(cryptoAESKey);
        bodyReq.setData(cryptoBody);
        newBuilder.method(request.method(), RequestBody.create(MediaType.parse("application/json;charset=UTF-8"), GsonUtils.toJson(bodyReq)));
        Response proceed = chain.proceed(newBuilder.build());
        return convertData(proceed, decryptResponseBody(proceed, key));
    }

    private Response convertData(Response response, @NotNull String str) {
        return new Response.Builder().code(response.code()).request(response.request()).protocol(response.protocol()).message(response.message()).body(ResponseBody.create(MediaType.parse("application/json;charset=UTF-8"), str)).build();
    }

    private String decryptResponseBody(Response response, String str) throws IOException {
        try {
            String parseResponseBody = RequestInterceptor.parseResponseBody(response);
            if (StringUtils.isEmpty(parseResponseBody)) {
                return null;
            }
            int i = 0;
            if (response.header(HRequestHeader.REP_X_SERVER_ENCRPT) != null) {
                i = Integer.valueOf(response.header(HRequestHeader.REP_X_SERVER_ENCRPT)).intValue();
            }
            if (i != 1) {
                return parseResponseBody;
            }
            BodyEncrypt bodyEncrypt = (BodyEncrypt) GsonUtils.fromJson(parseResponseBody, (Class<Object>) BodyEncrypt.class);
            if (bodyEncrypt == null) {
                return null;
            }
            String data = bodyEncrypt.getData();
            if (StringUtils.isEmpty(data)) {
                return null;
            }
            return new CryptoHelper().decryptBody(data, str);
        } catch (Exception unused) {
            throw new IOException();
        }
    }
}
