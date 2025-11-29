package org.apache.http;

import java.net.InetAddress;

/* loaded from: classes3.dex */
public interface HttpInetConnection extends HttpConnection {
    InetAddress getRemoteAddress();

    int getRemotePort();
}
