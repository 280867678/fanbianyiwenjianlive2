package org.fourthline.cling.model.message;

import java.net.InetAddress;

/* loaded from: classes13.dex */
public interface Connection {
    InetAddress getLocalAddress();

    InetAddress getRemoteAddress();

    boolean isOpen();
}
