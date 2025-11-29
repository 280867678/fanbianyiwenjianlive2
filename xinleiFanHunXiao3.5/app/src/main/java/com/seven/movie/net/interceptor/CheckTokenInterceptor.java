package com.seven.movie.net.interceptor;

import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.net.global.entity.HRequestHeader;
import java.io.IOException;
import java.util.Set;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import timber.log.Timber;

/* loaded from: classes14.dex */
public class CheckTokenInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Set<String> names;
        Request request = chain.request();
        String header = request.header(HRequestHeader.REQ_HEADER_X_AUTH_TOKEN);
        String httpUrl = request.url().toString();
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        if (channelInfo == null) {
            return chain.proceed(request);
        }
        Headers headers = request.headers();
        if (!(headers == null || (names = headers.names()) == null || names.size() == 0)) {
            for (String str : names) {
                if (str.contains("Domain-Name")) {
                    return chain.proceed(request);
                }
            }
        }
        String toadAgentDomain = channelInfo.getToadAgentDomain();
        if (StringUtils.isNotEmpty(toadAgentDomain) && httpUrl.startsWith(toadAgentDomain)) {
            return chain.proceed(request);
        }
        if (!hasRequireAccessToken(httpUrl)) {
            return chain.proceed(request);
        }
        if (StringUtils.isNotEmpty(header)) {
            return chain.proceed(request);
        }
        Timber.Tree tag = Timber.tag("HHH");
        tag.mo18i("request token is null, url: " + httpUrl, new Object[0]);
        return new Response.Builder().code(200).addHeader("Content-Type", "application/json").request(request).protocol(Protocol.HTTP_1_1).message("token is null !").body(createBody(httpUrl)).build();
    }

    private ResponseBody createBody(String str) {
        BaseRep baseRep = new BaseRep();
        baseRep.setDescription("");
        String promotionPlatformUrl = SessionManager.getDefault().getSessionSysConfig().getPromotionPlatformUrl();
        if (!StringUtils.isNotEmpty(promotionPlatformUrl) || !str.startsWith(promotionPlatformUrl)) {
            baseRep.setCode(ResultCode.TOKEN_ERROR);
        } else {
            baseRep.setCode(ResultCode.PROMOTION_REFRESH_TOKEN);
        }
        return ResponseBody.create(MediaType.parse("application/json;charset=UTF-8"), GsonUtils.toJson(baseRep));
    }

    public static boolean hasRequireAccessToken(String str) {
        return !str.contains("queryApiAddr") && !str.contains("startup");
    }
}
