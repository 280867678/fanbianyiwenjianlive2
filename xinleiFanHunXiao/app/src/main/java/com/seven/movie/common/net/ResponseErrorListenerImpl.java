package com.seven.movie.common.net;

import android.content.Context;
import android.net.ParseException;
import com.common.use.util.StringUtils;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.seven.movie.common.utils.ShowToast;
import com.seven.movie.commonsdk.core.NoNetworkException;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.net.domain.CheckDomainUtils;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import me.jessyan.rxerrorhandler.handler.listener.ResponseErrorListener;
import org.json.JSONException;
import retrofit2.HttpException;

/* loaded from: classes10.dex */
public class ResponseErrorListenerImpl implements ResponseErrorListener {
    @Override // me.jessyan.rxerrorhandler.handler.listener.ResponseErrorListener
    public void handleResponseError(Context context, Throwable th) {
        String str;
        if (th instanceof UnknownHostException) {
            str = "网络不可用";
        } else if (th instanceof SocketTimeoutException) {
            str = "请求网络超时";
        } else if (th instanceof NoNetworkException) {
            str = "没有网络连接";
        } else if (th instanceof HttpException) {
            str = convertStatusCode((HttpException) th);
        } else if ((th instanceof JsonParseException) || (th instanceof ParseException) || (th instanceof JSONException) || (th instanceof JsonIOException)) {
            str = "";
        } else {
            str = th instanceof SocketException ? "网络连接错误" : "网络错误";
        }
        CheckDomainUtils.replaceApiDomain();
        if (StringUtils.isNotEmpty(str)) {
            ShowToast.showShort(str);
        }
    }

    private String convertStatusCode(HttpException httpException) {
        String str;
        if (httpException.code() == 500) {
            str = "服务器发生错误";
        } else if (httpException.code() == 404) {
            str = "请求地址不存在";
        } else if (httpException.code() == 403) {
            str = "请求被服务器拒绝";
        } else if (httpException.code() == 401) {
            str = "未授权";
        } else {
            str = httpException.code() == 307 ? "请求被重定向到其他页面" : httpException.message();
        }
        if (String.valueOf(httpException.code()).startsWith(SessionUser.AUTH_LOU_FENG)) {
            return "";
        }
        return str + "(错误码：" + httpException.code() + ")";
    }
}
