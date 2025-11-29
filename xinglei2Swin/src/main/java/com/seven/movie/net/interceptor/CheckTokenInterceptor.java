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
import okhttp3.Interceptor.Chain;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Response$Builder;
import okhttp3.ResponseBody;
import timber.log.Timber;

public class CheckTokenInterceptor implements Interceptor {
    public Response intercept(Chain chain) throws IOException {
        Request request = chain.request();
        CharSequence header = request.header(HRequestHeader.REQ_HEADER_X_AUTH_TOKEN);
        String httpUrl = request.url().toString();
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        if (channelInfo == null) {
            return chain.proceed(request);
        }
        Headers headers = request.headers();
        if (headers != null) {
            Set<String> names = headers.names();
            if (!(names == null || names.size() == 0)) {
                for (String contains : names) {
                    if (contains.contains("Domain-Name")) {
                        return chain.proceed(request);
                    }
                }
            }
        }
        Object toadAgentDomain = channelInfo.getToadAgentDomain();
        if (StringUtils.isNotEmpty(toadAgentDomain) && httpUrl.startsWith(toadAgentDomain)) {
            return chain.proceed(request);
        }
        if (!hasRequireAccessToken(httpUrl)) {
            return chain.proceed(request);
        }
        if (StringUtils.isNotEmpty(header)) {
            return chain.proceed(request);
        }
        chain = Timber.tag("HHH");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("request token is null, url: ");
        stringBuilder.append(httpUrl);
        chain.i(stringBuilder.toString(), new Object[0]);
        return new Response$Builder().code(200).addHeader("Content-Type", "application/json").request(request).protocol(Protocol.HTTP_1_1).message("token is null !").body(createBody(httpUrl)).build();
    }

    private ResponseBody createBody(String str) {
        BaseRep baseRep = new BaseRep();
        baseRep.setDescription("");
        Object promotionPlatformUrl = SessionManager.getDefault().getSessionSysConfig().getPromotionPlatformUrl();
        if (!StringUtils.isNotEmpty(promotionPlatformUrl) || str.startsWith(promotionPlatformUrl) == null) {
            baseRep.setCode(ResultCode.TOKEN_ERROR);
        } else {
            baseRep.setCode(ResultCode.PROMOTION_REFRESH_TOKEN);
        }
        return ResponseBody.create(MediaType.parse("application/json;charset=UTF-8"), GsonUtils.toJson(baseRep));
    }

    public static boolean hasRequireAccessToken(String str) {
        if (!str.contains("queryApiAddr")) {
            if (str.contains("startup") == null) {
                return true;
            }
        }
        return null;
    }
}
