package com.github.piasy.biv.loader.glide;

import com.github.piasy.biv.loader.glide.GlideProgressSupport.ResponseProgressListener;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Interceptor.Chain;
import okhttp3.Request;
import okhttp3.Response;

class GlideProgressSupport$1 implements Interceptor {
    final /* synthetic */ ResponseProgressListener val$listener;

    GlideProgressSupport$1(ResponseProgressListener responseProgressListener) {
        this.val$listener = responseProgressListener;
    }

    public Response intercept(Chain chain) throws IOException {
        Request request = chain.request();
        chain = chain.proceed(request);
        return chain.newBuilder().body(new GlideProgressSupport$OkHttpProgressResponseBody(request.url(), chain.body(), this.val$listener)).build();
    }
}
