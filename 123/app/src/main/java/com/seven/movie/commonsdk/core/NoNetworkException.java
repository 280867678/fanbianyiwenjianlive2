package com.seven.movie.commonsdk.core;

import java.io.IOException;

/* loaded from: classes10.dex */
public class NoNetworkException extends IOException {
    public NoNetworkException() {
    }

    public NoNetworkException(String str) {
        super(str);
    }

    public NoNetworkException(String str, Throwable th) {
        super(str, th);
    }

    public NoNetworkException(Throwable th) {
        super(th);
    }
}
