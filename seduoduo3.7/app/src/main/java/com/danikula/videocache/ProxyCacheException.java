package com.danikula.videocache;

/* loaded from: classes.dex */
public class ProxyCacheException extends Exception {
    public ProxyCacheException(String str) {
        super(str + ". Version: 8.1.2");
    }

    public ProxyCacheException(String str, Throwable th) {
        super(str + ". Version: 8.1.2", th);
    }
}
