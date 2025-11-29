package com.seven.movie.net.interceptor;

import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.http.log.RequestInterceptor;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.net.global.CryptoHelper;
import com.seven.movie.net.global.FilterContextHolder;
import com.seven.movie.net.global.entity.BodyEncrypt;
import com.seven.movie.net.global.entity.BodyReq;
import com.seven.movie.net.global.entity.HRequestHeader;
import com.seven.movie.net.mob.PhoneInfoManager;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes14.dex */
public class CheckMoreRequestInterceptor implements Interceptor {
    private Interceptor.Chain mChain;

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        this.mChain = chain;
        return controlResponse(chain.proceed(chain.request()));
    }

    private Response controlResponse(Response response) {
        try {
            BaseRep decryptResponseBody = decryptResponseBody(response);
            if (decryptResponseBody == null) {
                return response;
            }
            String code = decryptResponseBody.getCode();
            if (StringUtils.isEmpty(code)) {
                return response;
            }
            char c = 65535;
            if (code.hashCode() == 1479585 && code.equals(ResultCode.REQUEST_NEED_RELOAD)) {
                c = 0;
            }
            return c != 0 ? response : requestReload(decryptResponseBody, response);
        } catch (Exception unused) {
            return response;
        }
    }

    private BaseRep decryptResponseBody(Response response) throws Exception {
        try {
            String parseResponseBody = RequestInterceptor.parseResponseBody(response);
            if (StringUtils.isEmpty(parseResponseBody)) {
                return null;
            }
            int i = 0;
            if (response.header(HRequestHeader.REP_X_SERVER_ENCRPT) != null) {
                i = Integer.valueOf(response.header(HRequestHeader.REP_X_SERVER_ENCRPT)).intValue();
            }
            if (i == 1) {
                BodyEncrypt bodyEncrypt = (BodyEncrypt) GsonUtils.fromJson(parseResponseBody, (Class<Object>) BodyEncrypt.class);
                if (bodyEncrypt == null) {
                    return null;
                }
                String data = bodyEncrypt.getData();
                if (StringUtils.isEmpty(data)) {
                    return null;
                }
                parseResponseBody = new CryptoHelper().decryptBody(data, FilterContextHolder.getUrl(response.request().url().toString()));
            }
            return (BaseRep) GsonUtils.fromJson(parseResponseBody, (Class<Object>) BaseRep.class);
        } catch (Exception unused) {
            throw new Exception();
        }
    }

    private Response requestReload(BaseRep baseRep, Response response) {
        Request request;
        try {
            Object data = baseRep.getData();
            if (data == null) {
                request = response.request();
            } else {
                String str = (String) data;
                Request request2 = response.request();
                String httpUrl = request2.url().toString();
                String url = FilterContextHolder.getUrl(httpUrl);
                String decryptBody = new CryptoHelper().decryptBody(((BodyReq) GsonUtils.fromJson(RequestInterceptor.parseParamsToStr(request2), (Class<Object>) BodyReq.class)).getData(), url);
                if (StringUtils.isNotEmpty(decryptBody)) {
                    BasePageReq basePageReq = (BasePageReq) GsonUtils.fromJson(decryptBody, (Class<Object>) BasePageReq.class);
                    basePageReq.setAsyncId(str);
                    Request.Builder newBuilder = this.mChain.request().newBuilder();
                    bodyRequest(httpUrl, GsonUtils.toJson(basePageReq, false), newBuilder, request2, url);
                    request = newBuilder.build();
                } else {
                    request = response.request();
                }
            }
            Thread.sleep(1000L);
            return controlResponse(this.mChain.proceed(request));
        } catch (Exception e) {
            e.printStackTrace();
            return response;
        }
    }

    private void bodyRequest(String str, String str2, Request.Builder builder, Request request, String str3) {
        CryptoHelper cryptoHelper = new CryptoHelper();
        String cryptoBody = cryptoHelper.cryptoBody(str2, str3);
        String cryptoAESKey = cryptoHelper.cryptoAESKey(str3);
        builder.addHeader(HRequestHeader.REQ_HEADER_X_CLIENT_IDENTITY, PhoneInfoManager.getInstance().mobIdentity(str)).addHeader(HRequestHeader.REQ_HEADER_X_CLIENT_TIMESTAMP, String.valueOf(SessionManager.getDefault().getDiffServerTime())).addHeader(HRequestHeader.REQ_HEADER_X_CLIENT_SIGN, cryptoHelper.signImplData(str, cryptoBody)).addHeader(HRequestHeader.REQ_HEADER_X_AUTH_TOKEN, SessionManager.getDefault().getSessionToken().getAccessToken());
        BodyReq bodyReq = new BodyReq();
        bodyReq.setKey(cryptoAESKey);
        bodyReq.setData(cryptoBody);
        builder.method(request.method(), RequestBody.create(MediaType.parse("application/json;charset=UTF-8"), GsonUtils.toJson(bodyReq)));
    }
}
