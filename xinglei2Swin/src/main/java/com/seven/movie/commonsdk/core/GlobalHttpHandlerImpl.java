package com.seven.movie.commonsdk.core;

import android.content.Context;
import com.jess.arms.http.GlobalHttpHandler;
import okhttp3.Interceptor.Chain;
import okhttp3.Request;
import okhttp3.Response;
import timber.log.Timber;

public class GlobalHttpHandlerImpl implements GlobalHttpHandler {
    private Context context;
    public int i = 0;

    public Request onHttpRequestBefore(Chain chain, Request request) {
        return request;
    }

    public Response onHttpResultResponse(String str, Chain chain, Response response) {
        return response;
    }

    public GlobalHttpHandlerImpl(Context context) {
        this.context = context;
        context = Timber.tag("TTT");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GlobalHttpHandlerImpl:");
        stringBuilder.append(this.i);
        context.i(stringBuilder.toString(), new Object[0]);
    }
}
