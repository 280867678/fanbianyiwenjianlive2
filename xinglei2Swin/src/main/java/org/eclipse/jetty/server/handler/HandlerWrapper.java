package org.eclipse.jetty.server.handler;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.server.Handler;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.util.component.AbstractLifeCycle;
import org.eclipse.jetty.util.component.LifeCycle;

public class HandlerWrapper extends AbstractHandlerContainer {
    protected Handler _handler;

    public Handler getHandler() {
        return this._handler;
    }

    public Handler[] getHandlers() {
        if (this._handler == null) {
            return new Handler[0];
        }
        return new Handler[]{this._handler};
    }

    public void setHandler(Handler handler) {
        if (isStarted()) {
            throw new IllegalStateException(AbstractLifeCycle.STARTED);
        }
        Handler handler2 = this._handler;
        this._handler = handler;
        if (handler != null) {
            handler.setServer(getServer());
        }
        if (getServer() != null) {
            getServer().getContainer().update(this, handler2, handler, "handler");
        }
    }

    protected void doStart() throws Exception {
        LifeCycle lifeCycle = this._handler;
        if (lifeCycle != null) {
            lifeCycle.start();
        }
        super.doStart();
    }

    protected void doStop() throws Exception {
        LifeCycle lifeCycle = this._handler;
        if (lifeCycle != null) {
            lifeCycle.stop();
        }
        super.doStop();
    }

    public void handle(String str, Request request, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        if (this._handler != null && isStarted()) {
            this._handler.handle(str, request, httpServletRequest, httpServletResponse);
        }
    }

    public void setServer(Server server) {
        Server server2 = getServer();
        if (server != server2) {
            if (isStarted()) {
                throw new IllegalStateException(AbstractLifeCycle.STARTED);
            }
            super.setServer(server);
            Handler handler = getHandler();
            if (handler != null) {
                handler.setServer(server);
            }
            if (!(server == null || server == server2)) {
                server.getContainer().update(this, null, this._handler, "handler");
            }
        }
    }

    protected Object expandChildren(Object obj, Class cls) {
        return expandHandler(this._handler, obj, cls);
    }

    public <H extends Handler> H getNestedHandlerByClass(Class<H> cls) {
        H h = this;
        while (h != null) {
            if (!cls.isInstance(h)) {
                Handler handler = h.getHandler();
                if (!(handler instanceof HandlerWrapper)) {
                    break;
                }
                HandlerWrapper handlerWrapper = (HandlerWrapper) handler;
            } else {
                return h;
            }
        }
        return null;
    }

    public void destroy() {
        if (isStopped()) {
            Handler handler = getHandler();
            if (handler != null) {
                setHandler(null);
                handler.destroy();
            }
            super.destroy();
            return;
        }
        throw new IllegalStateException("!STOPPED");
    }
}
