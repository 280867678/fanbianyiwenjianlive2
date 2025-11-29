package org.fourthline.cling.transport.spi;

import java.net.InetAddress;

/* loaded from: classes13.dex */
public interface MulticastReceiverConfiguration {
    InetAddress getGroup();

    int getMaxDatagramBytes();

    int getPort();
}
