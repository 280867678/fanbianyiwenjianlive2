package org.eclipse.jetty.server;

import java.io.IOException;
import org.eclipse.jetty.http.Generator;
import org.eclipse.jetty.http.Parser;
import org.eclipse.jetty.io.Connection;
import org.eclipse.jetty.io.EndPoint;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class BlockingHttpConnection extends AbstractHttpConnection {
    private static final Logger LOG = Log.getLogger(BlockingHttpConnection.class);

    public BlockingHttpConnection(Connector connector, EndPoint endPoint, Server server) {
        super(connector, endPoint, server);
    }

    public BlockingHttpConnection(Connector connector, EndPoint endPoint, Server server, Parser parser, Generator generator, Request request) {
        super(connector, endPoint, server, parser, generator, request);
    }

    protected void handleRequest() throws IOException {
        super.handleRequest();
    }

    public Connection handle() throws IOException {
        Connection connection;
        String str = "Safety net oshut!!! Please open a bugzilla";
        String str2 = "org.eclipse.jetty.io.Connection";
        AbstractHttpConnection.setCurrentConnection(this);
        Connection connection2 = this;
        while (this._endp.isOpen() && connection2 == this) {
            try {
                if (!(this._parser.isComplete() || this._endp.isInputShutdown())) {
                    this._parser.parseAvailable();
                }
                if (!(!this._generator.isCommitted() || this._generator.isComplete() || this._endp.isOutputShutdown())) {
                    this._generator.flushBuffer();
                }
                this._endp.flush();
            } catch (Throwable e) {
                if (LOG.isDebugEnabled()) {
                    Logger logger = LOG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("uri=");
                    stringBuilder.append(this._uri);
                    logger.debug(stringBuilder.toString(), new Object[0]);
                    logger = LOG;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("fields=");
                    stringBuilder.append(this._requestFields);
                    logger.debug(stringBuilder.toString(), new Object[0]);
                    LOG.debug(e);
                }
                this._generator.sendError(e.getStatus(), e.getReason(), null, true);
                this._parser.reset();
                this._endp.shutdownOutput();
                if (this._parser.isComplete() && this._generator.isComplete()) {
                    reset();
                    if (this._response.getStatus() == 101) {
                        connection = (Connection) this._request.getAttribute(str2);
                        if (connection != null) {
                            connection2 = connection;
                        }
                    }
                    if (!(this._generator.isPersistent() || this._endp.isOutputShutdown())) {
                        LOG.warn(str, new Object[0]);
                        this._endp.shutdownOutput();
                    }
                }
                if (this._endp.isInputShutdown() && this._generator.isIdle() && !this._request.getAsyncContinuation().isSuspended()) {
                    EndPoint endPoint = this._endp;
                }
            }
            try {
                if (this._parser.isComplete() && this._generator.isComplete()) {
                    reset();
                    if (this._response.getStatus() == 101) {
                        connection = (Connection) this._request.getAttribute(str2);
                        if (connection != null) {
                            connection2 = connection;
                        }
                    }
                    if (!(this._generator.isPersistent() || this._endp.isOutputShutdown())) {
                        LOG.warn(str, new Object[0]);
                        this._endp.shutdownOutput();
                    }
                }
                if (this._endp.isInputShutdown() && this._generator.isIdle() && !this._request.getAsyncContinuation().isSuspended()) {
                    endPoint = this._endp;
                    endPoint.close();
                }
            } catch (Throwable th) {
                AbstractHttpConnection.setCurrentConnection(null);
                this._parser.returnBuffers();
                this._generator.returnBuffers();
            }
        }
        AbstractHttpConnection.setCurrentConnection(null);
        this._parser.returnBuffers();
        this._generator.returnBuffers();
        return connection2;
    }
}
