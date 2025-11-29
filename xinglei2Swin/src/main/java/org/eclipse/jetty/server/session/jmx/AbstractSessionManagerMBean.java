package org.eclipse.jetty.server.session.jmx;

import org.eclipse.jetty.server.Handler;
import org.eclipse.jetty.server.handler.AbstractHandlerContainer;
import org.eclipse.jetty.server.handler.ContextHandler;
import org.eclipse.jetty.server.handler.jmx.AbstractHandlerMBean;
import org.eclipse.jetty.server.session.AbstractSessionManager;

public class AbstractSessionManagerMBean extends AbstractHandlerMBean {
    public AbstractSessionManagerMBean(Object obj) {
        super(obj);
    }

    public String getObjectContextBasis() {
        if (this._managed != null && (this._managed instanceof AbstractSessionManager)) {
            String str = null;
            Handler sessionHandler = ((AbstractSessionManager) this._managed).getSessionHandler();
            if (sessionHandler != null) {
                ContextHandler contextHandler = (ContextHandler) AbstractHandlerContainer.findContainerOf(sessionHandler.getServer(), ContextHandler.class, sessionHandler);
                if (contextHandler != null) {
                    str = getContextName(contextHandler);
                }
            }
            if (str != null) {
                return str;
            }
        }
        return super.getObjectContextBasis();
    }
}
