package org.eclipse.jetty.p144io;

import java.io.IOException;

/* renamed from: org.eclipse.jetty.io.Connection */
/* loaded from: classes12.dex */
public interface Connection {
    long getTimeStamp();

    Connection handle() throws IOException;

    boolean isIdle();

    boolean isSuspended();

    void onClose();

    void onIdleExpired(long j);
}
