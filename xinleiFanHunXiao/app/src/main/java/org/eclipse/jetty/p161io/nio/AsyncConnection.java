package org.eclipse.jetty.p161io.nio;

import java.io.IOException;
import org.eclipse.jetty.p161io.Connection;

/* renamed from: org.eclipse.jetty.io.nio.AsyncConnection */
/* loaded from: classes6.dex */
public interface AsyncConnection extends Connection {
    void onInputShutdown() throws IOException;
}
