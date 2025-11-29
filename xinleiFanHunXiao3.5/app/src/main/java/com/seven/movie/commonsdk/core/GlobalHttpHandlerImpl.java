package com.seven.movie.commonsdk.core;

import android.content.Context;
import com.jess.arms.http.GlobalHttpHandler;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import timber.log.Timber;

/* loaded from: classes10.dex */
public class GlobalHttpHandlerImpl implements GlobalHttpHandler {
    private Context context;

    /* renamed from: i */
    public int f1893i = 0;

    @Override // com.jess.arms.http.GlobalHttpHandler
    public Request onHttpRequestBefore(Interceptor.Chain chain, Request request) {
        return request;
    }

    @Override // com.jess.arms.http.GlobalHttpHandler
    public Response onHttpResultResponse(String str, Interceptor.Chain chain, Response response) {
        return response;
    }

    public GlobalHttpHandlerImpl(Context context) {
        this.context = context;
        Timber.Tree tag = Timber.tag("TTT");
        tag.mo18i("GlobalHttpHandlerImpl:" + this.f1893i, new Object[0]);
    }
}
