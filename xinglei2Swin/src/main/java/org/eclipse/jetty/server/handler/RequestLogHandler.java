package org.eclipse.jetty.server.handler;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.continuation.Continuation;
import org.eclipse.jetty.continuation.ContinuationListener;
import org.eclipse.jetty.server.AsyncContinuation;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.server.RequestLog;
import org.eclipse.jetty.server.Response;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.util.component.AbstractLifeCycle;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class RequestLogHandler extends HandlerWrapper {
    private static final Logger LOG = Log.getLogger(RequestLogHandler.class);
    private RequestLog _requestLog;

    private static class NullRequestLog extends AbstractLifeCycle implements RequestLog {
        public void log(Request request, Response response) {
        }

        private NullRequestLog() {
        }
    }

    public void handle(String str, final Request request, HttpServletRequest httpServletRequest, final HttpServletResponse httpServletResponse) throws IOException, ServletException {
        AsyncContinuation asyncContinuation = request.getAsyncContinuation();
        if (!asyncContinuation.isInitial()) {
            request.setDispatchTime(System.currentTimeMillis());
        }
        try {
            super.handle(str, request, httpServletRequest, httpServletResponse);
        } finally {
            if (asyncContinuation.isAsync() == null) {
                this._requestLog.log(request, (Response) httpServletResponse);
            } else if (asyncContinuation.isInitial() != null) {
                asyncContinuation.addContinuationListener(new ContinuationListener() {
                    public void onTimeout(Continuation continuation) {
                    }

                    public void onComplete(Continuation continuation) {
                        RequestLogHandler.this._requestLog.log(request, (Response) httpServletResponse);
                    }
                });
            }
        }
    }

    public void setRequestLog(RequestLog requestLog) {
        try {
            if (this._requestLog != null) {
                this._requestLog.stop();
            }
        } catch (Throwable e) {
            LOG.warn(e);
        }
        if (getServer() != null) {
            getServer().getContainer().update(this, this._requestLog, requestLog, "logimpl", true);
        }
        this._requestLog = requestLog;
        try {
            if (isStarted() != null && this._requestLog != null) {
                this._requestLog.start();
            }
        } catch (RequestLog requestLog2) {
            throw new RuntimeException(requestLog2);
        }
    }

    public void setServer(Server server) {
        if (this._requestLog != null) {
            if (!(getServer() == null || getServer() == server)) {
                getServer().getContainer().update(this, this._requestLog, null, "logimpl", true);
            }
            super.setServer(server);
            if (server != null && server != getServer()) {
                server.getContainer().update(this, null, this._requestLog, "logimpl", true);
                return;
            }
            return;
        }
        super.setServer(server);
    }

    public RequestLog getRequestLog() {
        return this._requestLog;
    }

    protected void doStart() throws Exception {
        if (this._requestLog == null) {
            LOG.warn("!RequestLog", new Object[0]);
            this._requestLog = new NullRequestLog();
        }
        super.doStart();
        this._requestLog.start();
    }

    protected void doStop() throws Exception {
        super.doStop();
        this._requestLog.stop();
        if (this._requestLog instanceof NullRequestLog) {
            this._requestLog = null;
        }
    }
}
