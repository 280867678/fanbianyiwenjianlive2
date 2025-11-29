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

public class ResponseErrorListenerImpl implements ResponseErrorListener {
    public void handleResponseError(Context context, Throwable th) {
        if ((th instanceof UnknownHostException) != null) {
            context = "网络不可用";
        } else if ((th instanceof SocketTimeoutException) != null) {
            context = "请求网络超时";
        } else if ((th instanceof NoNetworkException) != null) {
            context = "没有网络连接";
        } else if ((th instanceof HttpException) != null) {
            context = convertStatusCode((HttpException) th);
        } else {
            if ((th instanceof JsonParseException) == null && (th instanceof ParseException) == null && (th instanceof JSONException) == null) {
                if ((th instanceof JsonIOException) == null) {
                    context = (th instanceof SocketException) != null ? "网络连接错误" : "网络错误";
                }
            }
            context = "";
        }
        CheckDomainUtils.replaceApiDomain();
        if (StringUtils.isNotEmpty(context) != null) {
            ShowToast.showShort(context);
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
        } else if (httpException.code() == 307) {
            str = "请求被重定向到其他页面";
        } else {
            str = httpException.message();
        }
        if (String.valueOf(httpException.code()).startsWith(SessionUser.AUTH_LOU_FENG)) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append("(错误码：");
        stringBuilder.append(httpException.code());
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
