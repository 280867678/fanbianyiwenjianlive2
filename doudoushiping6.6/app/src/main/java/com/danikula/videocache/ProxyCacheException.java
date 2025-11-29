package com.danikula.videocache;

/* loaded from: classes2.dex */
public class ProxyCacheException extends Exception {

    /* renamed from: a */
    private static final String f12855a = ". Version: 1.0.9";

    public ProxyCacheException(String str) {
        super(str + f12855a);
    }

    public ProxyCacheException(String str, Throwable th) {
        super(str + f12855a, th);
    }

    public ProxyCacheException(Throwable th) {
        super("No explanation error. Version: 1.0.9", th);
    }
}
