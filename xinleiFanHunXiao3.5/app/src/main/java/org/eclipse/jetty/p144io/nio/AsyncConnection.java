package org.eclipse.jetty.p144io.nio;

import java.io.IOException;
import org.eclipse.jetty.p144io.Connection;

/* renamed from: org.eclipse.jetty.io.nio.AsyncConnection */
/* loaded from: classes12.dex */
public interface AsyncConnection extends Connection {
    void onInputShutdown() throws IOException;
}
