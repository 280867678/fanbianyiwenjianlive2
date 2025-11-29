package org.eclipse.jetty.server;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import javax.servlet.DispatcherType;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletInputStream;
import javax.servlet.ServletOutputStream;
import org.eclipse.jetty.continuation.ContinuationThrowable;
import org.eclipse.jetty.http.EncodedHttpURI;
import org.eclipse.jetty.http.Generator;
import org.eclipse.jetty.http.HttpBuffers;
import org.eclipse.jetty.http.HttpContent;
import org.eclipse.jetty.http.HttpException;
import org.eclipse.jetty.http.HttpFields;
import org.eclipse.jetty.http.HttpGenerator;
import org.eclipse.jetty.http.HttpHeaderValues;
import org.eclipse.jetty.http.HttpHeaders;
import org.eclipse.jetty.http.HttpMethods;
import org.eclipse.jetty.http.HttpParser;
import org.eclipse.jetty.http.HttpURI;
import org.eclipse.jetty.http.HttpVersions;
import org.eclipse.jetty.http.MimeTypes;
import org.eclipse.jetty.http.Parser;
import org.eclipse.jetty.io.AbstractConnection;
import org.eclipse.jetty.io.Buffer;
import org.eclipse.jetty.io.BufferCache;
import org.eclipse.jetty.io.Buffers;
import org.eclipse.jetty.io.Connection;
import org.eclipse.jetty.io.EndPoint;
import org.eclipse.jetty.io.EofException;
import org.eclipse.jetty.io.RuntimeIOException;
import org.eclipse.jetty.io.UncheckedPrintWriter;
import org.eclipse.jetty.server.nio.NIOConnector;
import org.eclipse.jetty.server.ssl.SslConnector;
import org.eclipse.jetty.util.QuotedStringTokenizer;
import org.eclipse.jetty.util.URIUtil;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;
import org.eclipse.jetty.util.resource.Resource;

/* loaded from: classes5.dex */
public abstract class AbstractHttpConnection extends AbstractConnection {
    private static final int UNKNOWN = -2;
    private Object _associatedObject;
    private String _charset;
    protected final Connector _connector;
    protected final Generator _generator;
    protected volatile ServletInputStream _in;
    int _include;
    protected volatile Output _out;
    protected final Parser _parser;
    protected volatile PrintWriter _printWriter;
    protected final Request _request;
    protected final HttpFields _requestFields;
    private int _requests;
    protected final Response _response;
    protected final HttpFields _responseFields;
    protected final Server _server;
    protected final HttpURI _uri;
    protected volatile OutputWriter _writer;
    private static final Logger LOG = Log.getLogger(AbstractHttpConnection.class);
    private static final ThreadLocal<AbstractHttpConnection> __currentConnection = new ThreadLocal<>();
    private int _version = -2;
    private boolean _expect = false;
    private boolean _expect100Continue = false;
    private boolean _expect102Processing = false;
    private boolean _head = false;
    private boolean _host = false;
    private boolean _delayedHandling = false;
    private boolean _earlyEOF = false;

    @Override // org.eclipse.jetty.io.Connection
    public abstract Connection handle() throws IOException;

    public static AbstractHttpConnection getCurrentConnection() {
        return __currentConnection.get();
    }

    public static void setCurrentConnection(AbstractHttpConnection abstractHttpConnection) {
        __currentConnection.set(abstractHttpConnection);
    }

    public AbstractHttpConnection(Connector connector, EndPoint endPoint, Server server) {
        super(endPoint);
        this._uri = "UTF-8".equals(URIUtil.__CHARSET) ? new HttpURI() : new EncodedHttpURI(URIUtil.__CHARSET);
        this._connector = connector;
        HttpBuffers httpBuffers = (HttpBuffers) connector;
        this._parser = newHttpParser(httpBuffers.getRequestBuffers(), endPoint, new RequestHandler());
        this._requestFields = new HttpFields();
        this._responseFields = new HttpFields();
        this._request = new Request(this);
        this._response = new Response(this);
        HttpGenerator newHttpGenerator = newHttpGenerator(httpBuffers.getResponseBuffers(), endPoint);
        this._generator = newHttpGenerator;
        newHttpGenerator.setSendServerVersion(server.getSendServerVersion());
        this._server = server;
    }

    public AbstractHttpConnection(Connector connector, EndPoint endPoint, Server server, Parser parser, Generator generator, Request request) {
        super(endPoint);
        this._uri = URIUtil.__CHARSET.equals("UTF-8") ? new HttpURI() : new EncodedHttpURI(URIUtil.__CHARSET);
        this._connector = connector;
        this._parser = parser;
        this._requestFields = new HttpFields();
        this._responseFields = new HttpFields();
        this._request = request;
        this._response = new Response(this);
        this._generator = generator;
        generator.setSendServerVersion(server.getSendServerVersion());
        this._server = server;
    }

    protected HttpParser newHttpParser(Buffers buffers, EndPoint endPoint, HttpParser.EventHandler eventHandler) {
        return new HttpParser(buffers, endPoint, eventHandler);
    }

    protected HttpGenerator newHttpGenerator(Buffers buffers, EndPoint endPoint) {
        return new HttpGenerator(buffers, endPoint);
    }

    public Parser getParser() {
        return this._parser;
    }

    public int getRequests() {
        return this._requests;
    }

    public Server getServer() {
        return this._server;
    }

    public Object getAssociatedObject() {
        return this._associatedObject;
    }

    public void setAssociatedObject(Object obj) {
        this._associatedObject = obj;
    }

    public Connector getConnector() {
        return this._connector;
    }

    public HttpFields getRequestFields() {
        return this._requestFields;
    }

    public HttpFields getResponseFields() {
        return this._responseFields;
    }

    public boolean isConfidential(Request request) {
        Connector connector = this._connector;
        return connector != null && connector.isConfidential(request);
    }

    public boolean isIntegral(Request request) {
        Connector connector = this._connector;
        return connector != null && connector.isIntegral(request);
    }

    public boolean getResolveNames() {
        return this._connector.getResolveNames();
    }

    public Request getRequest() {
        return this._request;
    }

    public Response getResponse() {
        return this._response;
    }

    public ServletInputStream getInputStream() throws IOException {
        if (this._expect100Continue) {
            if (((HttpParser) this._parser).getHeaderBuffer() == null || ((HttpParser) this._parser).getHeaderBuffer().length() < 2) {
                if (this._generator.isCommitted()) {
                    throw new IllegalStateException("Committed before 100 Continues");
                }
                ((HttpGenerator) this._generator).send1xx(100);
            }
            this._expect100Continue = false;
        }
        if (this._in == null) {
            this._in = new HttpInput(this);
        }
        return this._in;
    }

    public ServletOutputStream getOutputStream() {
        if (this._out == null) {
            this._out = new Output();
        }
        return this._out;
    }

    public PrintWriter getPrintWriter(String str) {
        getOutputStream();
        if (this._writer == null) {
            this._writer = new OutputWriter();
            if (this._server.isUncheckedPrintWriter()) {
                this._printWriter = new UncheckedPrintWriter(this._writer);
            } else {
                this._printWriter = new PrintWriter(this._writer) { // from class: org.eclipse.jetty.server.AbstractHttpConnection.1
                    {
                        AbstractHttpConnection.this = this;
                    }

                    @Override // java.io.PrintWriter, java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
                    public void close() {
                        synchronized (this.lock) {
                            try {
                                this.out.close();
                            } catch (IOException unused) {
                                setError();
                            }
                        }
                    }
                };
            }
        }
        this._writer.setCharacterEncoding(str);
        return this._printWriter;
    }

    public boolean isResponseCommitted() {
        return this._generator.isCommitted();
    }

    public boolean isEarlyEOF() {
        return this._earlyEOF;
    }

    public void reset() {
        this._parser.reset();
        this._parser.returnBuffers();
        this._requestFields.clear();
        this._request.recycle();
        this._generator.reset();
        this._generator.returnBuffers();
        this._responseFields.clear();
        this._response.recycle();
        this._uri.clear();
        this._writer = null;
        this._earlyEOF = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:178:0x01be, code lost:
        if (r17._server != null) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x01e7, code lost:
        if (r17._server != null) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0189, code lost:
        if (r17._server != null) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01e9, code lost:
        r4 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:219:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0330  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handleRequest() throws IOException {
        String str;
        EofException eofException;
        boolean z;
        String name;
        boolean z2;
        boolean z3;
        boolean isContinuation;
        String str2;
        Throwable th;
        String str3;
        String decodedPath;
        try {
            if (LOG.isDebugEnabled()) {
                try {
                    name = Thread.currentThread().getName();
                    try {
                        Thread.currentThread().setName(name + " - " + this._uri);
                    } catch (Throwable th2) {
                        th = th2;
                        str = name;
                        eofException = null;
                        z = false;
                        if (str != null) {
                        }
                        if (this._request._async.isUncompleted()) {
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str = null;
                    eofException = null;
                    z = false;
                    if (str != null) {
                    }
                    if (this._request._async.isUncompleted()) {
                    }
                    throw th;
                }
            } else {
                name = null;
            }
            try {
                Server server = this._server;
                boolean isContinuation2 = this._request._async.isContinuation();
                if (this._request._async.handling() && server != null) {
                    if (server.isRunning()) {
                        z2 = true;
                        eofException = null;
                        z = false;
                        boolean z4 = z2;
                        boolean z5 = isContinuation2;
                        z3 = z4;
                        while (z3) {
                            try {
                                this._request.setHandled(false);
                                int i = 400;
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    this._uri.getPort();
                                                    try {
                                                        decodedPath = this._uri.getDecodedPath();
                                                    } catch (Exception e) {
                                                        Logger logger = LOG;
                                                        logger.warn("Failed UTF-8 decode for request path, trying ISO-8859-1", new Object[0]);
                                                        logger.ignore(e);
                                                        decodedPath = this._uri.getDecodedPath("ISO-8859-1");
                                                    }
                                                    str2 = URIUtil.canonicalPath(decodedPath);
                                                    if (str2 == null) {
                                                        try {
                                                            if (!this._request.getMethod().equals(HttpMethods.CONNECT)) {
                                                                if (decodedPath != null || this._uri.getScheme() == null || this._uri.getHost() == null) {
                                                                    throw new HttpException(400);
                                                                    break;
                                                                } else {
                                                                    str2 = "/";
                                                                    this._request.setRequestURI("");
                                                                }
                                                            }
                                                        } catch (Throwable th4) {
                                                            eofException = th4;
                                                            try {
                                                                LOG.warn(String.valueOf(this._uri), eofException);
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                th = eofException;
                                                            }
                                                            try {
                                                                this._request.setHandled(true);
                                                                Generator generator = this._generator;
                                                                if (str2 == null) {
                                                                    str3 = null;
                                                                } else {
                                                                    str3 = null;
                                                                    i = 500;
                                                                }
                                                                generator.sendError(i, str3, str3, true);
                                                                try {
                                                                    isContinuation = this._request._async.isContinuation();
                                                                    if (!this._request._async.unhandle()) {
                                                                        if (server.isRunning()) {
                                                                        }
                                                                    }
                                                                    boolean z6 = false;
                                                                    z5 = isContinuation;
                                                                    z3 = z6;
                                                                    z = true;
                                                                } catch (Throwable th6) {
                                                                    th = th6;
                                                                    str = name;
                                                                    z = true;
                                                                    if (str != null) {
                                                                        Thread.currentThread().setName(str);
                                                                    }
                                                                    if (this._request._async.isUncompleted()) {
                                                                        this._request._async.doComplete(eofException);
                                                                        if (this._expect100Continue) {
                                                                            LOG.debug("100 continues not sent", new Object[0]);
                                                                            this._expect100Continue = false;
                                                                            if (!this._response.isCommitted()) {
                                                                                this._generator.setPersistent(false);
                                                                            }
                                                                        }
                                                                        if (!this._endp.isOpen()) {
                                                                            this._response.complete();
                                                                        } else if (z) {
                                                                            this._endp.shutdownOutput();
                                                                            this._generator.setPersistent(false);
                                                                            if (!this._generator.isComplete()) {
                                                                                this._response.complete();
                                                                            }
                                                                        } else {
                                                                            if (!this._response.isCommitted() && !this._request.isHandled()) {
                                                                                this._response.sendError(404);
                                                                            }
                                                                            this._response.complete();
                                                                            if (this._generator.isPersistent()) {
                                                                                this._connector.persist(this._endp);
                                                                            }
                                                                        }
                                                                        this._request.setHandled(true);
                                                                    }
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th7) {
                                                                th = th7;
                                                                th = eofException;
                                                                z = true;
                                                                try {
                                                                    this._request._async.isContinuation();
                                                                    if (!this._request._async.unhandle() && server.isRunning()) {
                                                                        Server server2 = this._server;
                                                                    }
                                                                    throw th;
                                                                } catch (Throwable th8) {
                                                                    th = th8;
                                                                    eofException = th;
                                                                    str = name;
                                                                    if (str != null) {
                                                                    }
                                                                    if (this._request._async.isUncompleted()) {
                                                                    }
                                                                    throw th;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    this._request.setPathInfo(str2);
                                                    if (this._out != null) {
                                                        this._out.reopen();
                                                    }
                                                    if (this._request._async.isInitial()) {
                                                        this._request.setDispatcherType(DispatcherType.REQUEST);
                                                        this._connector.customize(this._endp, this._request);
                                                        server.handle(this);
                                                    } else {
                                                        if (!this._request._async.isExpired() || z5) {
                                                            this._request.setDispatcherType(DispatcherType.ASYNC);
                                                        } else {
                                                            this._response.setStatus(500, "Async Timeout");
                                                            this._request.setAttribute(RequestDispatcher.ERROR_STATUS_CODE, new Integer(500));
                                                            this._request.setAttribute(RequestDispatcher.ERROR_MESSAGE, "Async Timeout");
                                                            this._request.setDispatcherType(DispatcherType.ERROR);
                                                        }
                                                        server.handleAsync(this);
                                                    }
                                                    z5 = this._request._async.isContinuation();
                                                    z3 = !this._request._async.unhandle() && server.isRunning() && this._server != null;
                                                } catch (ContinuationThrowable e2) {
                                                    LOG.ignore(e2);
                                                    z5 = this._request._async.isContinuation();
                                                    z3 = !this._request._async.unhandle() && server.isRunning() && this._server != null;
                                                }
                                            } catch (EofException e3) {
                                                eofException = e3;
                                                LOG.debug(eofException);
                                                this._request.setHandled(true);
                                                if (!this._response.isCommitted()) {
                                                    this._generator.sendError(500, null, null, true);
                                                }
                                                z5 = this._request._async.isContinuation();
                                                z3 = !this._request._async.unhandle() && server.isRunning() && this._server != null;
                                                z = true;
                                            }
                                        } catch (HttpException e4) {
                                            LOG.debug(e4);
                                            this._request.setHandled(true);
                                            this._response.sendError(e4.getStatus(), e4.getReason());
                                            isContinuation = this._request._async.isContinuation();
                                            if (!this._request._async.unhandle()) {
                                                if (server.isRunning()) {
                                                }
                                            }
                                            boolean z62 = false;
                                            z5 = isContinuation;
                                            z3 = z62;
                                            z = true;
                                        }
                                    } catch (Throwable th9) {
                                        eofException = th9;
                                        str2 = null;
                                    }
                                } catch (RuntimeIOException e5) {
                                    eofException = e5;
                                    LOG.debug(eofException);
                                    this._request.setHandled(true);
                                    isContinuation = this._request._async.isContinuation();
                                    if (!this._request._async.unhandle()) {
                                        if (server.isRunning()) {
                                        }
                                    }
                                    boolean z622 = false;
                                    z5 = isContinuation;
                                    z3 = z622;
                                    z = true;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                            }
                        }
                        if (name != null) {
                            Thread.currentThread().setName(name);
                        }
                        if (this._request._async.isUncompleted()) {
                            return;
                        }
                        this._request._async.doComplete(eofException);
                        if (this._expect100Continue) {
                            LOG.debug("100 continues not sent", new Object[0]);
                            this._expect100Continue = false;
                            if (!this._response.isCommitted()) {
                                this._generator.setPersistent(false);
                            }
                        }
                        if (!this._endp.isOpen()) {
                            this._response.complete();
                        } else if (z) {
                            this._endp.shutdownOutput();
                            this._generator.setPersistent(false);
                            if (!this._generator.isComplete()) {
                                this._response.complete();
                            }
                        } else {
                            if (!this._response.isCommitted() && !this._request.isHandled()) {
                                this._response.sendError(404);
                            }
                            this._response.complete();
                            if (this._generator.isPersistent()) {
                                this._connector.persist(this._endp);
                            }
                        }
                        this._request.setHandled(true);
                        return;
                    }
                }
                z2 = false;
                eofException = null;
                z = false;
                boolean z42 = z2;
                boolean z52 = isContinuation2;
                z3 = z42;
                while (z3) {
                }
                if (name != null) {
                }
                if (this._request._async.isUncompleted()) {
                }
            } catch (Throwable th11) {
                th = th11;
                eofException = null;
                str = name;
                z = false;
                if (str != null) {
                }
                if (this._request._async.isUncompleted()) {
                }
                throw th;
            }
        } catch (Throwable th12) {
            th = th12;
            str = null;
            eofException = null;
        }
    }

    public void commitResponse(boolean z) throws IOException {
        if (!this._generator.isCommitted()) {
            this._generator.setResponse(this._response.getStatus(), this._response.getReason());
            try {
                if (this._expect100Continue && this._response.getStatus() != 100) {
                    this._generator.setPersistent(false);
                }
                this._generator.completeHeader(this._responseFields, z);
            } catch (RuntimeException e) {
                Logger logger = LOG;
                logger.warn("header full: " + e, new Object[0]);
                this._response.reset();
                this._generator.reset();
                this._generator.setResponse(500, null);
                this._generator.completeHeader(this._responseFields, true);
                this._generator.complete();
                throw new HttpException(500);
            }
        }
        if (z) {
            this._generator.complete();
        }
    }

    public void completeResponse() throws IOException {
        if (!this._generator.isCommitted()) {
            this._generator.setResponse(this._response.getStatus(), this._response.getReason());
            try {
                this._generator.completeHeader(this._responseFields, true);
            } catch (RuntimeException e) {
                Logger logger = LOG;
                logger.warn("header full: " + e, new Object[0]);
                logger.debug(e);
                this._response.reset();
                this._generator.reset();
                this._generator.setResponse(500, null);
                this._generator.completeHeader(this._responseFields, true);
                this._generator.complete();
                throw new HttpException(500);
            }
        }
        this._generator.complete();
    }

    public void flushResponse() throws IOException {
        try {
            commitResponse(false);
            this._generator.flushBuffer();
        } catch (IOException e) {
            if (!(e instanceof EofException)) {
                throw new EofException(e);
            }
        }
    }

    public Generator getGenerator() {
        return this._generator;
    }

    public boolean isIncluding() {
        return this._include > 0;
    }

    public void include() {
        this._include++;
    }

    public void included() {
        this._include--;
        if (this._out != null) {
            this._out.reopen();
        }
    }

    @Override // org.eclipse.jetty.io.Connection
    public boolean isIdle() {
        return this._generator.isIdle() && (this._parser.isIdle() || this._delayedHandling);
    }

    @Override // org.eclipse.jetty.io.Connection
    public boolean isSuspended() {
        return this._request.getAsyncContinuation().isSuspended();
    }

    @Override // org.eclipse.jetty.io.Connection
    public void onClose() {
        LOG.debug("closed {}", this);
    }

    public boolean isExpecting100Continues() {
        return this._expect100Continue;
    }

    public boolean isExpecting102Processing() {
        return this._expect102Processing;
    }

    public int getMaxIdleTime() {
        if (this._connector.isLowResources() && this._endp.getMaxIdleTime() == this._connector.getMaxIdleTime()) {
            return this._connector.getLowResourceMaxIdleTime();
        }
        if (this._endp.getMaxIdleTime() > 0) {
            return this._endp.getMaxIdleTime();
        }
        return this._connector.getMaxIdleTime();
    }

    @Override // org.eclipse.jetty.io.AbstractConnection
    public String toString() {
        return String.format("%s,g=%s,p=%s,r=%d", super.toString(), this._generator, this._parser, Integer.valueOf(this._requests));
    }

    protected void startRequest(Buffer buffer, Buffer buffer2, Buffer buffer3) throws IOException {
        Buffer asImmutableBuffer = buffer2.asImmutableBuffer();
        this._host = false;
        this._expect = false;
        this._expect100Continue = false;
        this._expect102Processing = false;
        this._delayedHandling = false;
        this._charset = null;
        if (this._request.getTimeStamp() == 0) {
            this._request.setTimeStamp(System.currentTimeMillis());
        }
        this._request.setMethod(buffer.toString());
        try {
            this._head = false;
            int ordinal = HttpMethods.CACHE.getOrdinal(buffer);
            if (ordinal == 3) {
                this._head = true;
                this._uri.parse(asImmutableBuffer.array(), asImmutableBuffer.getIndex(), asImmutableBuffer.length());
            } else if (ordinal == 8) {
                this._uri.parseConnect(asImmutableBuffer.array(), asImmutableBuffer.getIndex(), asImmutableBuffer.length());
            } else {
                this._uri.parse(asImmutableBuffer.array(), asImmutableBuffer.getIndex(), asImmutableBuffer.length());
            }
            this._request.setUri(this._uri);
            if (buffer3 == null) {
                this._request.setProtocol("");
                this._version = 9;
                return;
            }
            BufferCache.CachedBuffer cachedBuffer = HttpVersions.CACHE.get(buffer3);
            if (cachedBuffer == null) {
                throw new HttpException(400, null);
            }
            int ordinal2 = HttpVersions.CACHE.getOrdinal(cachedBuffer);
            this._version = ordinal2;
            if (ordinal2 <= 0) {
                this._version = 10;
            }
            this._request.setProtocol(cachedBuffer.toString());
        } catch (Exception e) {
            LOG.debug(e);
            if (e instanceof HttpException) {
                throw ((HttpException) e);
            }
            throw new HttpException(400, null, e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
        if (r0 != 40) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void parsedHeader(Buffer buffer, Buffer buffer2) throws IOException {
        int ordinal = HttpHeaders.CACHE.getOrdinal(buffer);
        if (ordinal != 16) {
            if (ordinal != 21) {
                if (ordinal != 24) {
                    if (ordinal == 27) {
                        this._host = true;
                    }
                } else if (this._version >= 11) {
                    buffer2 = HttpHeaderValues.CACHE.lookup(buffer2);
                    int ordinal2 = HttpHeaderValues.CACHE.getOrdinal(buffer2);
                    if (ordinal2 == 6) {
                        this._expect100Continue = this._generator instanceof HttpGenerator;
                    } else if (ordinal2 == 7) {
                        this._expect102Processing = this._generator instanceof HttpGenerator;
                    } else {
                        String[] split = buffer2.toString().split(",");
                        for (int i = 0; split != null && i < split.length; i++) {
                            BufferCache.CachedBuffer cachedBuffer = HttpHeaderValues.CACHE.get(split[i].trim());
                            if (cachedBuffer == null) {
                                this._expect = true;
                            } else {
                                int ordinal3 = cachedBuffer.getOrdinal();
                                if (ordinal3 == 6) {
                                    this._expect100Continue = this._generator instanceof HttpGenerator;
                                } else if (ordinal3 == 7) {
                                    this._expect102Processing = this._generator instanceof HttpGenerator;
                                } else {
                                    this._expect = true;
                                }
                            }
                        }
                    }
                }
            }
            buffer2 = HttpHeaderValues.CACHE.lookup(buffer2);
        } else {
            buffer2 = MimeTypes.CACHE.lookup(buffer2);
            this._charset = MimeTypes.getCharsetFromContentType(buffer2);
        }
        this._requestFields.add(buffer, buffer2);
    }

    protected void headerComplete() throws IOException {
        if (this._endp.isOutputShutdown()) {
            this._endp.close();
            return;
        }
        this._requests++;
        this._generator.setVersion(this._version);
        int i = this._version;
        if (i == 10) {
            this._generator.setHead(this._head);
            if (this._parser.isPersistent()) {
                this._responseFields.add(HttpHeaders.CONNECTION_BUFFER, HttpHeaderValues.KEEP_ALIVE_BUFFER);
                this._generator.setPersistent(true);
            } else if (HttpMethods.CONNECT.equals(this._request.getMethod())) {
                this._generator.setPersistent(true);
                this._parser.setPersistent(true);
            }
            if (this._server.getSendDateHeader()) {
                this._generator.setDate(this._request.getTimeStampBuffer());
            }
        } else if (i == 11) {
            this._generator.setHead(this._head);
            if (!this._parser.isPersistent()) {
                this._responseFields.add(HttpHeaders.CONNECTION_BUFFER, HttpHeaderValues.CLOSE_BUFFER);
                this._generator.setPersistent(false);
            }
            if (this._server.getSendDateHeader()) {
                this._generator.setDate(this._request.getTimeStampBuffer());
            }
            if (!this._host) {
                LOG.debug("!host {}", this);
                this._generator.setResponse(400, null);
                this._responseFields.put(HttpHeaders.CONNECTION_BUFFER, HttpHeaderValues.CLOSE_BUFFER);
                this._generator.completeHeader(this._responseFields, true);
                this._generator.complete();
                return;
            } else if (this._expect) {
                LOG.debug("!expectation {}", this);
                this._generator.setResponse(417, null);
                this._responseFields.put(HttpHeaders.CONNECTION_BUFFER, HttpHeaderValues.CLOSE_BUFFER);
                this._generator.completeHeader(this._responseFields, true);
                this._generator.complete();
                return;
            }
        }
        String str = this._charset;
        if (str != null) {
            this._request.setCharacterEncodingUnchecked(str);
        }
        if ((((HttpParser) this._parser).getContentLength() <= 0 && !((HttpParser) this._parser).isChunking()) || this._expect100Continue) {
            handleRequest();
        } else {
            this._delayedHandling = true;
        }
    }

    protected void content(Buffer buffer) throws IOException {
        if (this._delayedHandling) {
            this._delayedHandling = false;
            handleRequest();
        }
    }

    public void messageComplete(long j) throws IOException {
        if (this._delayedHandling) {
            this._delayedHandling = false;
            handleRequest();
        }
    }

    public void earlyEOF() {
        this._earlyEOF = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public class RequestHandler extends HttpParser.EventHandler {
        private RequestHandler() {
            AbstractHttpConnection.this = r1;
        }

        @Override // org.eclipse.jetty.http.HttpParser.EventHandler
        public void startRequest(Buffer buffer, Buffer buffer2, Buffer buffer3) throws IOException {
            AbstractHttpConnection.this.startRequest(buffer, buffer2, buffer3);
        }

        @Override // org.eclipse.jetty.http.HttpParser.EventHandler
        public void parsedHeader(Buffer buffer, Buffer buffer2) throws IOException {
            AbstractHttpConnection.this.parsedHeader(buffer, buffer2);
        }

        @Override // org.eclipse.jetty.http.HttpParser.EventHandler
        public void headerComplete() throws IOException {
            AbstractHttpConnection.this.headerComplete();
        }

        @Override // org.eclipse.jetty.http.HttpParser.EventHandler
        public void content(Buffer buffer) throws IOException {
            AbstractHttpConnection.this.content(buffer);
        }

        @Override // org.eclipse.jetty.http.HttpParser.EventHandler
        public void messageComplete(long j) throws IOException {
            AbstractHttpConnection.this.messageComplete(j);
        }

        @Override // org.eclipse.jetty.http.HttpParser.EventHandler
        public void startResponse(Buffer buffer, int i, Buffer buffer2) {
            if (AbstractHttpConnection.LOG.isDebugEnabled()) {
                Logger logger = AbstractHttpConnection.LOG;
                logger.debug("Bad request!: " + buffer + " " + i + " " + buffer2, new Object[0]);
            }
        }

        @Override // org.eclipse.jetty.http.HttpParser.EventHandler
        public void earlyEOF() {
            AbstractHttpConnection.this.earlyEOF();
        }
    }

    /* loaded from: classes5.dex */
    public class Output extends HttpOutput {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        Output() {
            super(r1);
            AbstractHttpConnection.this = r1;
        }

        @Override // org.eclipse.jetty.server.HttpOutput, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (isClosed()) {
                return;
            }
            if (!AbstractHttpConnection.this.isIncluding() && !this._generator.isCommitted()) {
                AbstractHttpConnection.this.commitResponse(true);
            } else {
                AbstractHttpConnection.this.flushResponse();
            }
            super.close();
        }

        @Override // org.eclipse.jetty.server.HttpOutput, java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            if (!this._generator.isCommitted()) {
                AbstractHttpConnection.this.commitResponse(false);
            }
            super.flush();
        }

        @Override // org.eclipse.jetty.server.HttpOutput, javax.servlet.ServletOutputStream
        public void print(String str) throws IOException {
            if (isClosed()) {
                throw new IOException("Closed");
            }
            AbstractHttpConnection.this.getPrintWriter(null).print(str);
        }

        public void sendResponse(Buffer buffer) throws IOException {
            ((HttpGenerator) this._generator).sendResponse(buffer);
        }

        public void sendContent(Object obj) throws IOException {
            if (isClosed()) {
                throw new IOException("Closed");
            }
            if (this._generator.isWritten()) {
                throw new IllegalStateException("!empty");
            }
            Resource resource = null;
            if (obj instanceof HttpContent) {
                HttpContent httpContent = (HttpContent) obj;
                Buffer contentType = httpContent.getContentType();
                if (contentType != null && !AbstractHttpConnection.this._responseFields.containsKey(HttpHeaders.CONTENT_TYPE_BUFFER)) {
                    String setCharacterEncoding = AbstractHttpConnection.this._response.getSetCharacterEncoding();
                    if (setCharacterEncoding == null) {
                        AbstractHttpConnection.this._responseFields.add(HttpHeaders.CONTENT_TYPE_BUFFER, contentType);
                    } else if (contentType instanceof BufferCache.CachedBuffer) {
                        BufferCache.CachedBuffer associate = ((BufferCache.CachedBuffer) contentType).getAssociate(setCharacterEncoding);
                        if (associate != null) {
                            AbstractHttpConnection.this._responseFields.put(HttpHeaders.CONTENT_TYPE_BUFFER, associate);
                        } else {
                            HttpFields httpFields = AbstractHttpConnection.this._responseFields;
                            Buffer buffer = HttpHeaders.CONTENT_TYPE_BUFFER;
                            httpFields.put(buffer, contentType + ";charset=" + QuotedStringTokenizer.quoteIfNeeded(setCharacterEncoding, ";= "));
                        }
                    } else {
                        HttpFields httpFields2 = AbstractHttpConnection.this._responseFields;
                        Buffer buffer2 = HttpHeaders.CONTENT_TYPE_BUFFER;
                        httpFields2.put(buffer2, contentType + ";charset=" + QuotedStringTokenizer.quoteIfNeeded(setCharacterEncoding, ";= "));
                    }
                }
                if (httpContent.getContentLength() > 0) {
                    AbstractHttpConnection.this._responseFields.putLongField(HttpHeaders.CONTENT_LENGTH_BUFFER, httpContent.getContentLength());
                }
                Buffer lastModified = httpContent.getLastModified();
                long lastModified2 = httpContent.getResource().lastModified();
                if (lastModified != null) {
                    AbstractHttpConnection.this._responseFields.put(HttpHeaders.LAST_MODIFIED_BUFFER, lastModified);
                } else if (httpContent.getResource() != null && lastModified2 != -1) {
                    AbstractHttpConnection.this._responseFields.putDateField(HttpHeaders.LAST_MODIFIED_BUFFER, lastModified2);
                }
                Buffer eTag = httpContent.getETag();
                if (eTag != null) {
                    AbstractHttpConnection.this._responseFields.put(HttpHeaders.ETAG_BUFFER, eTag);
                }
                Buffer directBuffer = (AbstractHttpConnection.this._connector instanceof NIOConnector) && ((NIOConnector) AbstractHttpConnection.this._connector).getUseDirectBuffers() && !(AbstractHttpConnection.this._connector instanceof SslConnector) ? httpContent.getDirectBuffer() : httpContent.getIndirectBuffer();
                obj = directBuffer == null ? httpContent.getInputStream() : directBuffer;
            } else if (obj instanceof Resource) {
                resource = (Resource) obj;
                AbstractHttpConnection.this._responseFields.putDateField(HttpHeaders.LAST_MODIFIED_BUFFER, resource.lastModified());
                obj = resource.getInputStream();
            }
            if (obj instanceof Buffer) {
                this._generator.addContent((Buffer) obj, true);
                AbstractHttpConnection.this.commitResponse(true);
            } else if (obj instanceof InputStream) {
                InputStream inputStream = (InputStream) obj;
                try {
                    int readFrom = this._generator.getUncheckedBuffer().readFrom(inputStream, this._generator.prepareUncheckedAddContent());
                    while (readFrom >= 0) {
                        this._generator.completeUncheckedAddContent();
                        AbstractHttpConnection.this._out.flush();
                        readFrom = this._generator.getUncheckedBuffer().readFrom(inputStream, this._generator.prepareUncheckedAddContent());
                    }
                    this._generator.completeUncheckedAddContent();
                    AbstractHttpConnection.this._out.flush();
                    if (resource != null) {
                        resource.release();
                    } else {
                        inputStream.close();
                    }
                } catch (Throwable th) {
                    if (resource != null) {
                        resource.release();
                    } else {
                        inputStream.close();
                    }
                    throw th;
                }
            } else {
                throw new IllegalArgumentException("unknown content type?");
            }
        }
    }

    /* loaded from: classes5.dex */
    public class OutputWriter extends HttpWriter {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        OutputWriter() {
            super(r1._out);
            AbstractHttpConnection.this = r1;
        }
    }
}
