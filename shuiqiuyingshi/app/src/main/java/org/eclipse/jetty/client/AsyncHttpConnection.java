package org.eclipse.jetty.client;

import java.io.IOException;
import org.eclipse.jetty.io.AsyncEndPoint;
import org.eclipse.jetty.io.Buffer;
import org.eclipse.jetty.io.Buffers;
import org.eclipse.jetty.io.Connection;
import org.eclipse.jetty.io.EndPoint;
import org.eclipse.jetty.io.nio.AsyncConnection;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

/* loaded from: classes5.dex */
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

    /* JADX WARN: Removed duplicated region for block: B:125:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x015f  */
    @Override // org.eclipse.jetty.client.AbstractHttpConnection, org.eclipse.jetty.io.Connection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Connection handle() throws IOException {
        boolean z;
        boolean z2;
        Connection onSwitchProtocol;
        Connection onSwitchProtocol2;
        boolean z3;
        Connection onSwitchProtocol3;
        AsyncHttpConnection asyncHttpConnection = this;
        boolean z4 = true;
        boolean z5 = false;
        while (z4 && asyncHttpConnection == this) {
            try {
                Logger logger = LOG;
                logger.debug("while open={} more={} progress={}", Boolean.valueOf(this._endp.isOpen()), Boolean.valueOf(this._parser.isMoreInBuffer()), Boolean.valueOf(z4));
                HttpExchange httpExchange = this._exchange;
                logger.debug("exchange {} on {}", httpExchange, this);
                try {
                    if (this._generator.isCommitted() || httpExchange == null || httpExchange.getStatus() != 2) {
                        z = false;
                    } else {
                        logger.debug("commit {}", httpExchange);
                        try {
                            commitRequest();
                            z = true;
                        } catch (Throwable th) {
                            th = th;
                            z = true;
                            try {
                                Logger logger2 = LOG;
                                logger2.debug("Failure on " + this._exchange, th);
                                try {
                                    synchronized (this) {
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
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
                                                HttpExchange httpExchange2 = this._exchange;
                                                this._exchange = null;
                                                if (httpExchange2 != null) {
                                                    httpExchange2.cancelTimeout(this._destination.getHttpClient());
                                                }
                                                if (this._status == 101 && (onSwitchProtocol = httpExchange2.onSwitchProtocol(this._endp)) != null) {
                                                    if (this._pipeline != null) {
                                                        this._destination.send(this._pipeline);
                                                    }
                                                    this._pipeline = null;
                                                    asyncHttpConnection = onSwitchProtocol;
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
                                        throw th;
                                    }
                                    z2 = true;
                                    if (z2) {
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                    }
                    try {
                        if (this._generator.isCommitted() && !this._generator.isComplete()) {
                            if (this._generator.flushBuffer() > 0) {
                                logger.debug("flushed", new Object[0]);
                                z = true;
                            }
                            if (this._generator.isState(2)) {
                                if (this._requestContentChunk == null) {
                                    this._requestContentChunk = httpExchange.getRequestContentChunk(null);
                                }
                                if (this._requestContentChunk == null) {
                                    logger.debug("complete {}", httpExchange);
                                    this._generator.complete();
                                    if (httpExchange.getStatus() < 4) {
                                        httpExchange.setStatus(4);
                                    }
                                } else if (this._generator.isEmpty()) {
                                    logger.debug("addChunk", new Object[0]);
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
                            logger.debug("requestComplete {}", httpExchange);
                            this._requestComplete = true;
                            httpExchange.getEventListener().onRequestComplete();
                            z = true;
                        }
                        if (!this._parser.isComplete() && this._parser.parseAvailable()) {
                            logger.debug("parsed {}", httpExchange);
                            z = true;
                        }
                        this._endp.flush();
                        if (this._asyncEndp.hasProgressed()) {
                            logger.debug("hasProgressed {}", httpExchange);
                            z = true;
                        }
                        logger.debug("finally {} on {} progress={} {}", httpExchange, this, Boolean.valueOf(z), this._endp);
                    } catch (Throwable th4) {
                        th = th4;
                        Logger logger22 = LOG;
                        logger22.debug("Failure on " + this._exchange, th);
                        synchronized (this) {
                            if (httpExchange != null) {
                                if (httpExchange.getStatus() != 10 && httpExchange.getStatus() != 11 && !httpExchange.isDone() && httpExchange.setStatus(9)) {
                                    httpExchange.getEventListener().onException(th);
                                }
                            } else if (th instanceof IOException) {
                                throw ((IOException) th);
                            } else {
                                if (th instanceof Error) {
                                    throw ((Error) th);
                                }
                                if (th instanceof RuntimeException) {
                                    throw th;
                                }
                                throw new RuntimeException(th);
                            }
                        }
                        logger22.debug("finally {} on {} progress={} {}", httpExchange, this, Boolean.valueOf(z), this._endp);
                        this._generator.setPersistent(false);
                        reset();
                        synchronized (this) {
                            HttpExchange httpExchange3 = this._exchange;
                            this._exchange = null;
                            if (httpExchange3 != null) {
                                httpExchange3.cancelTimeout(this._destination.getHttpClient());
                            }
                            if (this._status == 101 && (onSwitchProtocol2 = httpExchange3.onSwitchProtocol(this._endp)) != null) {
                                if (this._pipeline != null) {
                                    this._destination.send(this._pipeline);
                                }
                                this._pipeline = null;
                                asyncHttpConnection = onSwitchProtocol2;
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
                    }
                } catch (Throwable th5) {
                    th = th5;
                    z = false;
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
                            if (this._status == 101 && (onSwitchProtocol3 = httpExchange4.onSwitchProtocol(this._endp)) != null) {
                                if (this._pipeline != null) {
                                    this._destination.send(this._pipeline);
                                }
                                this._pipeline = null;
                                asyncHttpConnection = onSwitchProtocol3;
                            }
                            if (this._pipeline != null) {
                                if (z7 && asyncHttpConnection == this) {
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
            } catch (Throwable th6) {
                this._parser.returnBuffers();
                this._generator.returnBuffers();
                LOG.debug("unhandle {} on {}", this._exchange, this._endp);
                throw th6;
            }
        }
        this._parser.returnBuffers();
        this._generator.returnBuffers();
        LOG.debug("unhandle {} on {}", this._exchange, this._endp);
        return asyncHttpConnection;
    }

    @Override // org.eclipse.jetty.io.nio.AsyncConnection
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
