package org.apache.http;

import java.io.IOException;

/* loaded from: classes3.dex */
public class ConnectionClosedException extends IOException {
    public ConnectionClosedException() {
        super("Connection is closed");
    }

    public ConnectionClosedException(String str) {
        super(HttpException.m2115a(str));
    }

    public ConnectionClosedException(String str, Object... objArr) {
        super(HttpException.m2115a(String.format(str, objArr)));
    }
}
