package com.danikula.videocache;

/* loaded from: classes.dex */
public class ProxyCacheException extends Exception {
    private static final String o0 = ". Version: 6.0.1";

    public ProxyCacheException(String str) {
        super(str + o0);
    }

    public ProxyCacheException(String str, Throwable th) {
        super(str + o0, th);
    }

    public ProxyCacheException(Throwable th) {
        super("No explanation error. Version: 6.0.1", th);
    }
}
