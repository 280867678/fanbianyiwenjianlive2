package org.eclipse.jetty.server.handler;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.http.HttpMethods;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class ShutdownHandler extends AbstractHandler {
    private static final Logger LOG = Log.getLogger(ShutdownHandler.class);
    private boolean _exitJvm = false;
    private final Server _server;
    private final String _shutdownToken;

    public ShutdownHandler(Server server, String str) {
        this._server = server;
        this._shutdownToken = str;
    }

    public void handle(String str, Request request, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        if (str.equals("/shutdown") != null) {
            if (httpServletRequest.getMethod().equals(HttpMethods.POST) == null) {
                httpServletResponse.sendError(400);
                return;
            }
            String str2 = "Unauthorized shutdown attempt from ";
            StringBuilder stringBuilder;
            if (hasCorrectSecurityToken(httpServletRequest) == null) {
                str = LOG;
                stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(getRemoteAddr(httpServletRequest));
                str.warn(stringBuilder.toString(), new Object[0]);
                httpServletResponse.sendError(401);
            } else if (requestFromLocalhost(httpServletRequest) == null) {
                str = LOG;
                stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(getRemoteAddr(httpServletRequest));
                str.warn(stringBuilder.toString(), new Object[0]);
                httpServletResponse.sendError(401);
            } else {
                str = LOG;
                request = new StringBuilder();
                request.append("Shutting down by request from ");
                request.append(getRemoteAddr(httpServletRequest));
                str.info(request.toString(), new Object[0]);
                new Thread() {
                    public void run() {
                        try {
                            ShutdownHandler.this.shutdownServer();
                        } catch (Throwable e) {
                            ShutdownHandler.LOG.ignore(e);
                        } catch (Throwable e2) {
                            throw new RuntimeException("Shutting down server", e2);
                        }
                    }
                }.start();
            }
        }
    }

    private boolean requestFromLocalhost(HttpServletRequest httpServletRequest) {
        return "127.0.0.1".equals(getRemoteAddr(httpServletRequest));
    }

    protected String getRemoteAddr(HttpServletRequest httpServletRequest) {
        return httpServletRequest.getRemoteAddr();
    }

    private boolean hasCorrectSecurityToken(HttpServletRequest httpServletRequest) {
        return this._shutdownToken.equals(httpServletRequest.getParameter("token"));
    }

    private void shutdownServer() throws Exception {
        this._server.stop();
        if (this._exitJvm) {
            System.exit(0);
        }
    }

    public void setExitJvm(boolean z) {
        this._exitJvm = z;
    }
}
