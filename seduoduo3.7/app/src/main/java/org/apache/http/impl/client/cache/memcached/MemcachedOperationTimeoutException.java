package org.apache.http.impl.client.cache.memcached;

import java.io.IOException;

/* loaded from: classes3.dex */
public class MemcachedOperationTimeoutException extends IOException {
    public MemcachedOperationTimeoutException(Throwable th) {
        super(th.getMessage());
        initCause(th);
    }
}
