package com.danikula.videocache;

/* loaded from: classes.dex */
public class ProxyCacheException extends Exception {

    /* renamed from: a */
    private static final String f12719a = ". Version: 6.0.1";

    public ProxyCacheException(String str) {
        super(str + f12719a);
    }

    public ProxyCacheException(String str, Throwable th) {
        super(str + f12719a, th);
    }

    public ProxyCacheException(Throwable th) {
        super("No explanation error. Version: 6.0.1", th);
    }
}
