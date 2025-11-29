package com.seven.movie.player.app.service;

import androidx.annotation.NonNull;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import timber.log.Timber;

/* loaded from: classes3.dex */
class ZipInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    @NonNull
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        long nanoTime = System.nanoTime();
        String format = String.format("Sending request %s on %s%n%s", request.url(), chain.connection(), request.headers());
        Timber.Tree tag = Timber.tag("ZipInterceptor");
        tag.mo18i("requestInfo:" + format.toString(), new Object[0]);
        Response proceed = chain.proceed(request);
        double nanoTime2 = (double) (System.nanoTime() - nanoTime);
        Double.isNaN(nanoTime2);
        String format2 = String.format("Received response for %s in %.1fms%n%s", proceed.request().url(), Double.valueOf(nanoTime2 / 1000000.0d), proceed.headers());
        Timber.Tree tag2 = Timber.tag("ZipInterceptor");
        tag2.mo18i("response code:" + proceed.code() + ", message:" + proceed.message(), new Object[0]);
        Timber.Tree tag3 = Timber.tag("ZipInterceptor");
        StringBuilder sb = new StringBuilder();
        sb.append("responseInfo:");
        sb.append(format2.toString());
        tag3.mo18i(sb.toString(), new Object[0]);
        return proceed;
    }
}
