package org.eclipse.jetty.client;

import java.io.IOException;
import org.eclipse.jetty.p144io.AsyncEndPoint;
import org.eclipse.jetty.p144io.Buffer;
import org.eclipse.jetty.p144io.Buffers;
import org.eclipse.jetty.p144io.Connection;
import org.eclipse.jetty.p144io.EndPoint;
import org.eclipse.jetty.p144io.nio.AsyncConnection;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

/* loaded from: classes12.dex */
public class AsyncHttpConnection extends AbstractHttpConnection implements AsyncConnection {
    private static final Logger LOG = Log.getLogger(AsyncHttpConnection.class);
    private final AsyncEndPoint _asyncEndp;
    private boolean _requestComplete;
    private Buffer _requestContentChunk;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AsyncHttpConnection(Buffers buffers, Buffers buffers2, EndPoint endPoint) {
        super(buffers, buffers2, endPoint);
        this._asyncEndp = (AsyncEndPoint) endPoint;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.client.AbstractHttpConnection
    public void reset() throws IOException {
        this._requestComplete = false;
        super.reset();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0170  */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // org.eclipse.jetty.client.AbstractHttpConnection, org.eclipse.jetty.p144io.Connection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Connection handle() throws IOException {
        RuntimeException th;
        boolean z;
        Throwable th2;
        boolean z2;
        boolean z3;
        Connection connection = this;
        boolean z4 = true;
        boolean z5 = false;
        while (z4 && connection == this) {
            try {
                LOG.debug("while open={} more={} progress={}", Boolean.valueOf(this._endp.isOpen()), Boolean.valueOf(this._parser.isMoreInBuffer()), Boolean.valueOf(z4));
                HttpExchange httpExchange = this._exchange;
                LOG.debug("exchange {} on {}", httpExchange, this);
                try {
                    if (this._generator.isCommitted() || httpExchange == null || httpExchange.getStatus() != 2) {
                        z = false;
                    } else {
                        LOG.debug("commit {}", httpExchange);
                        try {
                            commitRequest();
                            z = true;
                        } catch (Throwable th3) {
                            th = th3;
                            z = true;
                            try {
                                Logger logger = LOG;
                                logger.debug("Failure on " + this._exchange, th);
                                try {
                                    synchronized (this) {
                                        if (httpExchange != null) {
                                            if (httpExchange.getStatus() != 10 && httpExchange.getStatus() != 11 && !httpExchange.isDone() && httpExchange.setStatus(9)) {
                                                httpExchange.getEventListener().onException(th);
                                            }
                                        } else if (th instanceof IOException) {
                                            throw ((IOException) th);
                                        } else if (th instanceof Error) {
                                            throw ((Error) th);
                                        } else if (th instanceof RuntimeException) {
                                            throw th;
                                        } else {
                                            throw new RuntimeException(th);
                                        }
                                    }
                                    LOG.debug("finally {} on {} progress={} {}", httpExchange, this, Boolean.valueOf(z), this._endp);
                                    this._generator.setPersistent(false);
                                    reset();
                                    synchronized (this) {
                                        HttpExchange httpExchange2 = this._exchange;
                                        this._exchange = null;
                                        if (httpExchange2 != null) {
                                            httpExchange2.cancelTimeout(this._destination.getHttpClient());
                                        }
                                        if (this._status != 101 || (connection = httpExchange2.onSwitchProtocol(this._endp)) == null) {
                                            connection = connection;
                                        } else {
                                            if (this._pipeline != null) {
                                                this._destination.send(this._pipeline);
                                            }
                                            this._pipeline = null;
                                        }
                                        if (this._pipeline != null) {
                                            this._destination.send(this._pipeline);
                                            this._pipeline = null;
                                        }
                                        if (this._exchange == null && !isReserved()) {
                                            this._destination.returnConnection(this, true);
                                        }
                                    }
                                    z4 = z;
                                    z5 = true;
                                } catch (Throwable th4) {
                                    th2 = th4;
                                    z5 = true;
                                    LOG.debug("finally {} on {} progress={} {}", httpExchange, this, Boolean.valueOf(z), this._endp);
                                    if (!z5 && (!this._generator.isComplete() || !this._parser.isComplete())) {
                                        z2 = false;
                                        if (z2) {
                                            boolean z6 = !z5 && this._parser.isPersistent() && this._generator.isPersistent();
                                            this._generator.setPersistent(z6);
                                            reset();
                                            if (z6) {
                                                this._endp.setMaxIdleTime((int) this._destination.getHttpClient().getIdleTimeout());
                                            }
                                            synchronized (this) {
                                                HttpExchange httpExchange3 = this._exchange;
                                                this._exchange = null;
                                                if (httpExchange3 != null) {
                                                    httpExchange3.cancelTimeout(this._destination.getHttpClient());
                                                }
                                                AsyncHttpConnection asyncHttpConnection = connection;
                                                if (this._status == 101) {
                                                    Connection onSwitchProtocol = httpExchange3.onSwitchProtocol(this._endp);
                                                    asyncHttpConnection = connection;
                                                    if (onSwitchProtocol != null) {
                                                        if (this._pipeline != null) {
                                                            this._destination.send(this._pipeline);
                                                        }
                                                        this._pipeline = null;
                                                        asyncHttpConnection = onSwitchProtocol;
                                                    }
                                                }
                                                if (this._pipeline != null) {
                                                    if (z6 && asyncHttpConnection == this) {
                                                        this._exchange = this._pipeline;
                                                        this._pipeline = null;
                                                    }
                                                    this._destination.send(this._pipeline);
                                                    this._pipeline = null;
                                                }
                                                if (this._exchange == null && !isReserved()) {
                                                    this._destination.returnConnection(this, !z6);
                                                }
                                            }
                                        }
                                        throw th2;
                                    }
                                    z2 = true;
                                    if (z2) {
                                    }
                                    throw th2;
                                }
                            } catch (Throwable th5) {
                                th2 = th5;
                            }
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    z = false;
                }
                try {
                    if (this._generator.isCommitted() && !this._generator.isComplete()) {
                        if (this._generator.flushBuffer() > 0) {
                            LOG.debug("flushed", new Object[0]);
                            z = true;
                        }
                        if (this._generator.isState(2)) {
                            if (this._requestContentChunk == null) {
                                this._requestContentChunk = httpExchange.getRequestContentChunk(null);
                            }
                            if (this._requestContentChunk == null) {
                                LOG.debug("complete {}", httpExchange);
                                this._generator.complete();
                                if (httpExchange.getStatus() < 4) {
                                    httpExchange.setStatus(4);
                                }
                            } else if (this._generator.isEmpty()) {
                                LOG.debug("addChunk", new Object[0]);
                                Buffer buffer = this._requestContentChunk;
                                this._requestContentChunk = httpExchange.getRequestContentChunk(null);
                                this._generator.addContent(buffer, this._requestContentChunk == null);
                                if (this._requestContentChunk == null) {
                                    httpExchange.setStatus(4);
                                }
                            }
                            z = true;
                        }
                    }
                    if (this._generator.isComplete() && !this._requestComplete) {
                        LOG.debug("requestComplete {}", httpExchange);
                        this._requestComplete = true;
                        httpExchange.getEventListener().onRequestComplete();
                        z = true;
                    }
                    if (!this._parser.isComplete() && this._parser.parseAvailable()) {
                        LOG.debug("parsed {}", httpExchange);
                        z = true;
                    }
                    this._endp.flush();
                    if (this._asyncEndp.hasProgressed()) {
                        LOG.debug("hasProgressed {}", httpExchange);
                        z = true;
                    }
                    LOG.debug("finally {} on {} progress={} {}", httpExchange, this, Boolean.valueOf(z), this._endp);
                } catch (Throwable th7) {
                    th = th7;
                    Logger logger2 = LOG;
                    logger2.debug("Failure on " + this._exchange, th);
                    synchronized (this) {
                    }
                }
                if (!z5 && (!this._generator.isComplete() || !this._parser.isComplete())) {
                    z3 = false;
                    if (z3) {
                        boolean z7 = !z5 && this._parser.isPersistent() && this._generator.isPersistent();
                        this._generator.setPersistent(z7);
                        reset();
                        if (z7) {
                            this._endp.setMaxIdleTime((int) this._destination.getHttpClient().getIdleTimeout());
                        }
                        synchronized (this) {
                            HttpExchange httpExchange4 = this._exchange;
                            this._exchange = null;
                            if (httpExchange4 != null) {
                                httpExchange4.cancelTimeout(this._destination.getHttpClient());
                            }
                            connection = connection;
                            if (this._status == 101) {
                                Connection onSwitchProtocol2 = httpExchange4.onSwitchProtocol(this._endp);
                                connection = connection;
                                if (onSwitchProtocol2 != null) {
                                    if (this._pipeline != null) {
                                        this._destination.send(this._pipeline);
                                    }
                                    this._pipeline = null;
                                    connection = onSwitchProtocol2;
                                }
                            }
                            if (this._pipeline != null) {
                                if (z7 && connection == this) {
                                    this._exchange = this._pipeline;
                                    this._pipeline = null;
                                }
                                this._destination.send(this._pipeline);
                                this._pipeline = null;
                            }
                            if (this._exchange == null && !isReserved()) {
                                this._destination.returnConnection(this, !z7);
                            }
                        }
                    }
                    z4 = z;
                }
                z3 = true;
                if (z3) {
                }
                z4 = z;
            } catch (Throwable th8) {
                this._parser.returnBuffers();
                this._generator.returnBuffers();
                LOG.debug("unhandle {} on {}", this._exchange, this._endp);
                throw th8;
            }
        }
        this._parser.returnBuffers();
        this._generator.returnBuffers();
        LOG.debug("unhandle {} on {}", this._exchange, this._endp);
        return connection;
    }

    @Override // org.eclipse.jetty.p144io.nio.AsyncConnection
    public void onInputShutdown() throws IOException {
        if (this._generator.isIdle()) {
            this._endp.shutdownOutput();
        }
    }

    @Override // org.eclipse.jetty.client.AbstractHttpConnection
    public boolean send(HttpExchange httpExchange) throws IOException {
        boolean send = super.send(httpExchange);
        if (send) {
            this._asyncEndp.asyncDispatch();
        }
        return send;
    }
}
