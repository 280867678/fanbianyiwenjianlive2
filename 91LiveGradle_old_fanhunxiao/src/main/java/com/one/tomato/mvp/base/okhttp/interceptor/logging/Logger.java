package com.one.tomato.mvp.base.okhttp.interceptor.logging;

import okhttp3.internal.platform.Platform;

public interface Logger {
    void log(int i, String str, String str2);

    static {
        new Logger() {
            /* class com.one.tomato.mvp.base.okhttp.interceptor.logging.Logger.C24071 */

            @Override // com.one.tomato.mvp.base.okhttp.interceptor.logging.Logger
            public void log(int i, String str, String str2) {
                Platform.get().log(i, str2, null);
            }
        };
    }
}
