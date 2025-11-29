package org.eclipse.jetty.p161io;

import java.io.IOException;

/* renamed from: org.eclipse.jetty.io.Connection */
/* loaded from: classes6.dex */
public interface Connection {
    long getTimeStamp();

    Connection handle() throws IOException;

    boolean isIdle();

    boolean isSuspended();

    void onClose();

    void onIdleExpired(long j);
}
