package org.apache.http.conn;

import org.apache.http.HttpConnection;
import org.apache.http.config.ConnectionConfig;

/* loaded from: classes3.dex */
public interface HttpConnectionFactory<T, C extends HttpConnection> {
    /* renamed from: a */
    C mo1020a(T t, ConnectionConfig connectionConfig);
}
