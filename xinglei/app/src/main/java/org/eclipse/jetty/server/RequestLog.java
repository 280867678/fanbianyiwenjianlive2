package org.eclipse.jetty.server;

import org.eclipse.jetty.util.component.LifeCycle;

/* loaded from: classes10.dex */
public interface RequestLog extends LifeCycle {
    void log(Request request, Response response);
}
