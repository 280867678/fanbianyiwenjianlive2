package com.seven.movie.player.app.service;

import androidx.annotation.NonNull;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Interceptor.Chain;
import okhttp3.Request;
import okhttp3.Response;
import timber.log.Timber;
import timber.log.Timber.Tree;

class ZipInterceptor implements Interceptor {
    ZipInterceptor() {
    }

    @NonNull
    public Response intercept(@NonNull Chain chain) throws IOException {
        Request request = chain.request();
        long nanoTime = System.nanoTime();
        String format = String.format("Sending request %s on %s%n%s", new Object[]{request.url(), chain.connection(), request.headers()});
        String str = "ZipInterceptor";
        Tree tag = Timber.tag(str);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("requestInfo:");
        stringBuilder.append(format.toString());
        tag.i(stringBuilder.toString(), new Object[0]);
        chain = chain.proceed(request);
        long nanoTime2 = System.nanoTime();
        Object[] objArr = new Object[3];
        objArr[0] = chain.request().url();
        double d = (double) (nanoTime2 - nanoTime);
        Double.isNaN(d);
        objArr[1] = Double.valueOf(d / 1000000.0d);
        objArr[2] = chain.headers();
        String format2 = String.format("Received response for %s in %.1fms%n%s", objArr);
        Tree tag2 = Timber.tag(str);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("response code:");
        stringBuilder2.append(chain.code());
        stringBuilder2.append(", message:");
        stringBuilder2.append(chain.message());
        tag2.i(stringBuilder2.toString(), new Object[0]);
        tag2 = Timber.tag(str);
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append("responseInfo:");
        stringBuilder2.append(format2.toString());
        tag2.i(stringBuilder2.toString(), new Object[0]);
        return chain;
    }
}
