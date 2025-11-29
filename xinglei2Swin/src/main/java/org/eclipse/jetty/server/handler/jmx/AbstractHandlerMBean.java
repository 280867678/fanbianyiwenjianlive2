package org.eclipse.jetty.server.handler.jmx;

import org.eclipse.jetty.jmx.ObjectMBean;
import org.eclipse.jetty.server.HandlerContainer;
import org.eclipse.jetty.server.handler.AbstractHandler;
import org.eclipse.jetty.server.handler.AbstractHandlerContainer;
import org.eclipse.jetty.server.handler.ContextHandler;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class AbstractHandlerMBean extends ObjectMBean {
    private static final Logger LOG = Log.getLogger(AbstractHandlerMBean.class);

    public AbstractHandlerMBean(Object obj) {
        super(obj);
    }

    public String getObjectContextBasis() {
        if (this._managed != null) {
            String str = null;
            if (this._managed instanceof ContextHandler) {
                return null;
            }
            if (this._managed instanceof AbstractHandler) {
                AbstractHandler abstractHandler = (AbstractHandler) this._managed;
                HandlerContainer server = abstractHandler.getServer();
                if (server != null) {
                    ContextHandler contextHandler = (ContextHandler) AbstractHandlerContainer.findContainerOf(server, ContextHandler.class, abstractHandler);
                    if (contextHandler != null) {
                        str = getContextName(contextHandler);
                    }
                }
            }
            if (str != null) {
                return str;
            }
        }
        return super.getObjectContextBasis();
    }

    public String getObjectNameBasis() {
        if (this._managed != null) {
            String str = null;
            if (this._managed instanceof ContextHandler) {
                str = getContextName((ContextHandler) this._managed);
            }
            if (str != null) {
                return str;
            }
        }
        return super.getObjectNameBasis();
    }

    protected String getContextName(ContextHandler contextHandler) {
        String str;
        if (contextHandler.getContextPath() == null || contextHandler.getContextPath().length() <= 0) {
            str = null;
        } else {
            int lastIndexOf = contextHandler.getContextPath().lastIndexOf(47);
            str = lastIndexOf < 0 ? contextHandler.getContextPath() : contextHandler.getContextPath().substring(lastIndexOf + 1);
            if (str == null || str.length() == 0) {
                str = org.slf4j.Logger.ROOT_LOGGER_NAME;
            }
        }
        if (str != null || contextHandler.getBaseResource() == null) {
            return str;
        }
        try {
            if (contextHandler.getBaseResource().getFile() != null) {
                return contextHandler.getBaseResource().getFile().getName();
            }
            return str;
        } catch (Throwable e) {
            LOG.ignore(e);
            return contextHandler.getBaseResource().getName();
        }
    }
}
