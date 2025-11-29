package com.jess.arms.di.module;

import com.jess.arms.http.GlobalHttpHandler;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Interceptor.Chain;
import okhttp3.Response;

class ClientModule$1 implements Interceptor {
    final /* synthetic */ GlobalHttpHandler val$handler;

    ClientModule$1(GlobalHttpHandler globalHttpHandler) {
        this.val$handler = globalHttpHandler;
    }

    public Response intercept(Chain chain) throws IOException {
        return chain.proceed(this.val$handler.onHttpRequestBefore(chain, chain.request()));
    }
}
