package com.seven.movie.imgsearch.net;

import okhttp3.logging.HttpLoggingInterceptor.Logger;
import timber.log.Timber;
import timber.log.Timber.Tree;

class RetrofitHelper$1 implements Logger {
    RetrofitHelper$1() {
    }

    public void log(String str) {
        Tree tag = Timber.tag("IMG");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("msg:");
        stringBuilder.append(str);
        tag.i(stringBuilder.toString(), new Object[0]);
    }
}
