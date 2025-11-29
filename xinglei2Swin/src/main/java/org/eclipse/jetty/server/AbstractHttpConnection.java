package org.eclipse.jetty.server;

import com.slzhibo.library.utils.ConstantUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import javax.servlet.ServletInputStream;
import javax.servlet.ServletOutputStream;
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
import org.eclipse.jetty.http.HttpParser.EventHandler;
import org.eclipse.jetty.http.HttpURI;
import org.eclipse.jetty.http.HttpVersions;
import org.eclipse.jetty.http.MimeTypes;
import org.eclipse.jetty.http.Parser;
import org.eclipse.jetty.io.AbstractConnection;
import org.eclipse.jetty.io.Buffer;
import org.eclipse.jetty.io.BufferCache.CachedBuffer;
import org.eclipse.jetty.io.Buffers;
import org.eclipse.jetty.io.Connection;
import org.eclipse.jetty.io.EndPoint;
import org.eclipse.jetty.io.EofException;
import org.eclipse.jetty.io.UncheckedPrintWriter;
import org.eclipse.jetty.server.nio.NIOConnector;
import org.eclipse.jetty.server.ssl.SslConnector;
import org.eclipse.jetty.util.QuotedStringTokenizer;
import org.eclipse.jetty.util.URIUtil;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;
import org.eclipse.jetty.util.resource.Resource;

public abstract class AbstractHttpConnection extends AbstractConnection {
    private static final Logger LOG = Log.getLogger(AbstractHttpConnection.class);
    private static final int UNKNOWN = -2;
    private static final ThreadLocal<AbstractHttpConnection> __currentConnection = new ThreadLocal();
    private Object _associatedObject;
    private String _charset;
    protected final Connector _connector;
    private boolean _delayedHandling = false;
    private boolean _earlyEOF = false;
    private boolean _expect = false;
    private boolean _expect100Continue = false;
    private boolean _expect102Processing = false;
    protected final Generator _generator;
    private boolean _head = false;
    private boolean _host = false;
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
    private int _version = -2;
    protected volatile OutputWriter _writer;

    public class Output extends HttpOutput {
        Output() {
            super(AbstractHttpConnection.this);
        }

        public void close() throws IOException {
            if (!isClosed()) {
                if (AbstractHttpConnection.this.isIncluding() || this._generator.isCommitted()) {
                    AbstractHttpConnection.this.flushResponse();
                } else {
                    AbstractHttpConnection.this.commitResponse(true);
                }
                super.close();
            }
        }

        public void flush() throws IOException {
            if (!this._generator.isCommitted()) {
                AbstractHttpConnection.this.commitResponse(false);
            }
            super.flush();
        }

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
            } else if (this._generator.isWritten()) {
                throw new IllegalStateException("!empty");
            } else {
                Resource resource = null;
                if (obj instanceof HttpContent) {
                    HttpContent httpContent = (HttpContent) obj;
                    Buffer contentType = httpContent.getContentType();
                    if (!(contentType == null || AbstractHttpConnection.this._responseFields.containsKey(HttpHeaders.CONTENT_TYPE_BUFFER))) {
                        String setCharacterEncoding = AbstractHttpConnection.this._response.getSetCharacterEncoding();
                        if (setCharacterEncoding == null) {
                            AbstractHttpConnection.this._responseFields.add(HttpHeaders.CONTENT_TYPE_BUFFER, contentType);
                        } else {
                            String str = ";= ";
                            String str2 = ";charset=";
                            HttpFields httpFields;
                            Buffer buffer;
                            StringBuilder stringBuilder;
                            if (contentType instanceof CachedBuffer) {
                                Buffer associate = ((CachedBuffer) contentType).getAssociate(setCharacterEncoding);
                                if (associate != null) {
                                    AbstractHttpConnection.this._responseFields.put(HttpHeaders.CONTENT_TYPE_BUFFER, associate);
                                } else {
                                    httpFields = AbstractHttpConnection.this._responseFields;
                                    buffer = HttpHeaders.CONTENT_TYPE_BUFFER;
                                    stringBuilder = new StringBuilder();
                                    stringBuilder.append(contentType);
                                    stringBuilder.append(str2);
                                    stringBuilder.append(QuotedStringTokenizer.quoteIfNeeded(setCharacterEncoding, str));
                                    httpFields.put(buffer, stringBuilder.toString());
                                }
                            } else {
                                httpFields = AbstractHttpConnection.this._responseFields;
                                buffer = HttpHeaders.CONTENT_TYPE_BUFFER;
                                stringBuilder = new StringBuilder();
                                stringBuilder.append(contentType);
                                stringBuilder.append(str2);
                                stringBuilder.append(QuotedStringTokenizer.quoteIfNeeded(setCharacterEncoding, str));
                                httpFields.put(buffer, stringBuilder.toString());
                            }
                        }
                    }
                    if (httpContent.getContentLength() > 0) {
                        AbstractHttpConnection.this._responseFields.putLongField(HttpHeaders.CONTENT_LENGTH_BUFFER, httpContent.getContentLength());
                    }
                    contentType = httpContent.getLastModified();
                    long lastModified = httpContent.getResource().lastModified();
                    if (contentType != null) {
                        AbstractHttpConnection.this._responseFields.put(HttpHeaders.LAST_MODIFIED_BUFFER, contentType);
                    } else if (!(httpContent.getResource() == null || lastModified == -1)) {
                        AbstractHttpConnection.this._responseFields.putDateField(HttpHeaders.LAST_MODIFIED_BUFFER, lastModified);
                    }
                    contentType = httpContent.getETag();
                    if (contentType != null) {
                        AbstractHttpConnection.this._responseFields.put(HttpHeaders.ETAG_BUFFER, contentType);
                    }
                    Connector connector = AbstractHttpConnection.this._connector;
                    Object obj2 = ((connector instanceof NIOConnector) && ((NIOConnector) connector).getUseDirectBuffers() && !(AbstractHttpConnection.this._connector instanceof SslConnector)) ? 1 : null;
                    contentType = obj2 != null ? httpContent.getDirectBuffer() : httpContent.getIndirectBuffer();
                    obj = contentType == null ? httpContent.getInputStream() : contentType;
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
                    } finally {
                        if (resource != null) {
                            resource.release();
                        } else {
                            inputStream.close();
                        }
                    }
                } else {
                    throw new IllegalArgumentException("unknown content type?");
                }
            }
        }
    }

    public class OutputWriter extends HttpWriter {
        OutputWriter() {
            super(AbstractHttpConnection.this._out);
        }
    }

    private class RequestHandler extends EventHandler {
        private RequestHandler() {
        }

        public void startRequest(Buffer buffer, Buffer buffer2, Buffer buffer3) throws IOException {
            AbstractHttpConnection.this.startRequest(buffer, buffer2, buffer3);
        }

        public void parsedHeader(Buffer buffer, Buffer buffer2) throws IOException {
            AbstractHttpConnection.this.parsedHeader(buffer, buffer2);
        }

        public void headerComplete() throws IOException {
            AbstractHttpConnection.this.headerComplete();
        }

        public void content(Buffer buffer) throws IOException {
            AbstractHttpConnection.this.content(buffer);
        }

        public void messageComplete(long j) throws IOException {
            AbstractHttpConnection.this.messageComplete(j);
        }

        public void startResponse(Buffer buffer, int i, Buffer buffer2) {
            if (AbstractHttpConnection.LOG.isDebugEnabled()) {
                Logger access$100 = AbstractHttpConnection.LOG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Bad request!: ");
                stringBuilder.append(buffer);
                buffer = ConstantUtils.PLACEHOLDER_STR_ONE;
                stringBuilder.append(buffer);
                stringBuilder.append(i);
                stringBuilder.append(buffer);
                stringBuilder.append(buffer2);
                access$100.debug(stringBuilder.toString(), new Object[0]);
            }
        }

        public void earlyEOF() {
            AbstractHttpConnection.this.earlyEOF();
        }
    }

    public abstract Connection handle() throws IOException;

    public static AbstractHttpConnection getCurrentConnection() {
        return (AbstractHttpConnection) __currentConnection.get();
    }

    protected static void setCurrentConnection(AbstractHttpConnection abstractHttpConnection) {
        __currentConnection.set(abstractHttpConnection);
    }

    public AbstractHttpConnection(Connector connector, EndPoint endPoint, Server server) {
        super(endPoint);
        this._uri = "UTF-8".equals(URIUtil.__CHARSET) ? new HttpURI() : new EncodedHttpURI(URIUtil.__CHARSET);
        this._connector = connector;
        HttpBuffers httpBuffers = (HttpBuffers) this._connector;
        this._parser = newHttpParser(httpBuffers.getRequestBuffers(), endPoint, new RequestHandler());
        this._requestFields = new HttpFields();
        this._responseFields = new HttpFields();
        this._request = new Request(this);
        this._response = new Response(this);
        this._generator = newHttpGenerator(httpBuffers.getResponseBuffers(), endPoint);
        this._generator.setSendServerVersion(server.getSendServerVersion());
        this._server = server;
    }

    protected AbstractHttpConnection(Connector connector, EndPoint endPoint, Server server, Parser parser, Generator generator, Request request) {
        super(endPoint);
        this._uri = URIUtil.__CHARSET.equals("UTF-8") != null ? new HttpURI() : new EncodedHttpURI(URIUtil.__CHARSET);
        this._connector = connector;
        this._parser = parser;
        this._requestFields = new HttpFields();
        this._responseFields = new HttpFields();
        this._request = request;
        this._response = new Response(this);
        this._generator = generator;
        this._generator.setSendServerVersion(server.getSendServerVersion());
        this._server = server;
    }

    protected HttpParser newHttpParser(Buffers buffers, EndPoint endPoint, EventHandler eventHandler) {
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
        return (connector == null || connector.isConfidential(request) == null) ? null : true;
    }

    public boolean isIntegral(Request request) {
        Connector connector = this._connector;
        return (connector == null || connector.isIntegral(request) == null) ? null : true;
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
                this._printWriter = new PrintWriter(this._writer) {
                    public void close() {
                        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                        /*
                        r2 = this;
                        r0 = r2.lock;
                        monitor-enter(r0);
                        r1 = r2.out;	 Catch:{ IOException -> 0x000b }
                        r1.close();	 Catch:{ IOException -> 0x000b }
                        goto L_0x000e;
                    L_0x0009:
                        r1 = move-exception;
                        goto L_0x0010;
                    L_0x000b:
                        r2.setError();	 Catch:{ all -> 0x0009 }
                    L_0x000e:
                        monitor-exit(r0);	 Catch:{ all -> 0x0009 }
                        return;	 Catch:{ all -> 0x0009 }
                    L_0x0010:
                        monitor-exit(r0);	 Catch:{ all -> 0x0009 }
                        throw r1;
                        */
                        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.AbstractHttpConnection.1.close():void");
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

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected void handleRequest() throws java.io.IOException {
        /*
        r17 = this;
        r1 = r17;
        r2 = "Async Timeout";
        r3 = "100 continues not sent";
        r6 = 0;
        r7 = 1;
        r0 = LOG;	 Catch:{ all -> 0x0327 }
        r0 = r0.isDebugEnabled();	 Catch:{ all -> 0x0327 }
        if (r0 == 0) goto L_0x003f;
    L_0x0010:
        r0 = java.lang.Thread.currentThread();	 Catch:{ all -> 0x003a }
        r8 = r0.getName();	 Catch:{ all -> 0x003a }
        r0 = java.lang.Thread.currentThread();	 Catch:{ all -> 0x0036 }
        r9 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0036 }
        r9.<init>();	 Catch:{ all -> 0x0036 }
        r9.append(r8);	 Catch:{ all -> 0x0036 }
        r10 = " - ";
        r9.append(r10);	 Catch:{ all -> 0x0036 }
        r10 = r1._uri;	 Catch:{ all -> 0x0036 }
        r9.append(r10);	 Catch:{ all -> 0x0036 }
        r9 = r9.toString();	 Catch:{ all -> 0x0036 }
        r0.setName(r9);	 Catch:{ all -> 0x0036 }
        goto L_0x0040;
    L_0x0036:
        r0 = move-exception;
        r5 = 0;
        goto L_0x032b;
    L_0x003a:
        r0 = move-exception;
        r5 = 0;
        r8 = 0;
        goto L_0x032b;
    L_0x003f:
        r8 = 0;
    L_0x0040:
        r9 = r1._server;	 Catch:{ all -> 0x0323 }
        r0 = r1._request;	 Catch:{ all -> 0x0323 }
        r0 = r0._async;	 Catch:{ all -> 0x0323 }
        r0 = r0.isContinuation();	 Catch:{ all -> 0x0323 }
        r10 = r1._request;	 Catch:{ all -> 0x0323 }
        r10 = r10._async;	 Catch:{ all -> 0x0323 }
        r10 = r10.handling();	 Catch:{ all -> 0x0323 }
        if (r10 == 0) goto L_0x005e;
    L_0x0054:
        if (r9 == 0) goto L_0x005e;
    L_0x0056:
        r10 = r9.isRunning();	 Catch:{ all -> 0x0036 }
        if (r10 == 0) goto L_0x005e;
    L_0x005c:
        r10 = 1;
        goto L_0x005f;
    L_0x005e:
        r10 = 0;
    L_0x005f:
        r13 = r0;
        r11 = 0;
        r12 = 0;
    L_0x0062:
        if (r10 == 0) goto L_0x0296;
    L_0x0064:
        r0 = r1._request;	 Catch:{ all -> 0x0292 }
        r0.setHandled(r6);	 Catch:{ all -> 0x0292 }
        r10 = 400; // 0x190 float:5.6E-43 double:1.976E-321;
        r14 = 500; // 0x1f4 float:7.0E-43 double:2.47E-321;
        r0 = r1._uri;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x0153 }
        r0.getPort();	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x0153 }
        r0 = r1._uri;	 Catch:{ Exception -> 0x0079, ContinuationThrowable -> 0x0249, all -> 0x0153 }
        r0 = r0.getDecodedPath();	 Catch:{ Exception -> 0x0079, ContinuationThrowable -> 0x0249, all -> 0x0153 }
        goto L_0x0090;
    L_0x0079:
        r0 = move-exception;
        r15 = LOG;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x0153 }
        r4 = "Failed UTF-8 decode for request path, trying ISO-8859-1";
        r5 = new java.lang.Object[r6];	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x0153 }
        r15.warn(r4, r5);	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x0153 }
        r4 = LOG;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x0153 }
        r4.ignore(r0);	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x0153 }
        r0 = r1._uri;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x0153 }
        r4 = "ISO-8859-1";
        r0 = r0.getDecodedPath(r4);	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x0153 }
    L_0x0090:
        r5 = org.eclipse.jetty.util.URIUtil.canonicalPath(r0);	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x0153 }
        if (r5 != 0) goto L_0x00c6;
    L_0x0096:
        r4 = r1._request;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r4 = r4.getMethod();	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r15 = "CONNECT";
        r4 = r4.equals(r15);	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        if (r4 != 0) goto L_0x00c6;
    L_0x00a4:
        if (r0 != 0) goto L_0x00c0;
    L_0x00a6:
        r0 = r1._uri;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r0 = r0.getScheme();	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        if (r0 == 0) goto L_0x00c0;
    L_0x00ae:
        r0 = r1._uri;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r0 = r0.getHost();	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        if (r0 == 0) goto L_0x00c0;
    L_0x00b6:
        r5 = "/";
        r0 = r1._request;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r4 = "";
        r0.setRequestURI(r4);	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        goto L_0x00c6;
    L_0x00c0:
        r0 = new org.eclipse.jetty.http.HttpException;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r0.<init>(r10);	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        throw r0;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
    L_0x00c6:
        r0 = r1._request;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r0.setPathInfo(r5);	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r0 = r1._out;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        if (r0 == 0) goto L_0x00d4;
    L_0x00cf:
        r0 = r1._out;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r0.reopen();	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
    L_0x00d4:
        r0 = r1._request;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r0 = r0._async;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r0 = r0.isInitial();	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        if (r0 == 0) goto L_0x00f2;
    L_0x00de:
        r0 = r1._request;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r4 = javax.servlet.DispatcherType.REQUEST;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r0.setDispatcherType(r4);	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r0 = r1._connector;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r4 = r1._endp;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r13 = r1._request;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r0.customize(r4, r13);	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r9.handle(r1);	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        goto L_0x0128;
    L_0x00f2:
        r0 = r1._request;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r0 = r0._async;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r0 = r0.isExpired();	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        if (r0 == 0) goto L_0x011e;
    L_0x00fc:
        if (r13 != 0) goto L_0x011e;
    L_0x00fe:
        r0 = r1._response;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r0.setStatus(r14, r2);	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r0 = r1._request;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r4 = "javax.servlet.error.status_code";
        r13 = new java.lang.Integer;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r13.<init>(r14);	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r0.setAttribute(r4, r13);	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r0 = r1._request;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r4 = "javax.servlet.error.message";
        r0.setAttribute(r4, r2);	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r0 = r1._request;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r4 = javax.servlet.DispatcherType.ERROR;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r0.setDispatcherType(r4);	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        goto L_0x0125;
    L_0x011e:
        r0 = r1._request;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r4 = javax.servlet.DispatcherType.ASYNC;	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
        r0.setDispatcherType(r4);	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
    L_0x0125:
        r9.handleAsync(r1);	 Catch:{ ContinuationThrowable -> 0x0249, EofException -> 0x0206, RuntimeIOException -> 0x01d0, HttpException -> 0x018f, all -> 0x014c }
    L_0x0128:
        r0 = r1._request;	 Catch:{ all -> 0x0292 }
        r0 = r0._async;	 Catch:{ all -> 0x0292 }
        r0 = r0.isContinuation();	 Catch:{ all -> 0x0292 }
        r4 = r1._request;	 Catch:{ all -> 0x0292 }
        r4 = r4._async;	 Catch:{ all -> 0x0292 }
        r4 = r4.unhandle();	 Catch:{ all -> 0x0292 }
        if (r4 != 0) goto L_0x0146;
    L_0x013a:
        r4 = r9.isRunning();	 Catch:{ all -> 0x0292 }
        if (r4 == 0) goto L_0x0146;
    L_0x0140:
        r4 = r1._server;	 Catch:{ all -> 0x0292 }
        if (r4 == 0) goto L_0x0146;
    L_0x0144:
        r4 = 1;
        goto L_0x0147;
    L_0x0146:
        r4 = 0;
    L_0x0147:
        r13 = r0;
        r10 = r4;
        r4 = 0;
        goto L_0x0062;
    L_0x014c:
        r0 = move-exception;
        r16 = r5;
        r5 = r0;
        r0 = r16;
        goto L_0x0156;
    L_0x0153:
        r0 = move-exception;
        r5 = r0;
        r0 = 0;
    L_0x0156:
        r4 = LOG;	 Catch:{ all -> 0x0247 }
        r11 = r1._uri;	 Catch:{ all -> 0x0247 }
        r11 = java.lang.String.valueOf(r11);	 Catch:{ all -> 0x0247 }
        r4.warn(r11, r5);	 Catch:{ all -> 0x0247 }
        r4 = r1._request;	 Catch:{ all -> 0x0244 }
        r4.setHandled(r7);	 Catch:{ all -> 0x0244 }
        r4 = r1._generator;	 Catch:{ all -> 0x0244 }
        if (r0 != 0) goto L_0x016b;
    L_0x016a:
        goto L_0x016d;
    L_0x016b:
        r10 = 500; // 0x1f4 float:7.0E-43 double:2.47E-321;
    L_0x016d:
        r11 = 0;
        r4.sendError(r10, r11, r11, r7);	 Catch:{ all -> 0x0244 }
        r0 = r1._request;	 Catch:{ all -> 0x0202 }
        r0 = r0._async;	 Catch:{ all -> 0x0202 }
        r0 = r0.isContinuation();	 Catch:{ all -> 0x0202 }
        r4 = r1._request;	 Catch:{ all -> 0x0202 }
        r4 = r4._async;	 Catch:{ all -> 0x0202 }
        r4 = r4.unhandle();	 Catch:{ all -> 0x0202 }
        if (r4 != 0) goto L_0x01fa;
    L_0x0183:
        r4 = r9.isRunning();	 Catch:{ all -> 0x0202 }
        if (r4 == 0) goto L_0x01fa;
    L_0x0189:
        r4 = r1._server;	 Catch:{ all -> 0x0202 }
        if (r4 == 0) goto L_0x01fa;
    L_0x018d:
        goto L_0x01f8;
    L_0x018f:
        r0 = move-exception;
        r4 = LOG;	 Catch:{ all -> 0x0273 }
        r4.debug(r0);	 Catch:{ all -> 0x0273 }
        r4 = r1._request;	 Catch:{ all -> 0x01cc }
        r4.setHandled(r7);	 Catch:{ all -> 0x01cc }
        r4 = r1._response;	 Catch:{ all -> 0x01cc }
        r5 = r0.getStatus();	 Catch:{ all -> 0x01cc }
        r0 = r0.getReason();	 Catch:{ all -> 0x01cc }
        r4.sendError(r5, r0);	 Catch:{ all -> 0x01cc }
        r0 = r1._request;	 Catch:{ all -> 0x01c9 }
        r0 = r0._async;	 Catch:{ all -> 0x01c9 }
        r0 = r0.isContinuation();	 Catch:{ all -> 0x01c9 }
        r4 = r1._request;	 Catch:{ all -> 0x01c9 }
        r4 = r4._async;	 Catch:{ all -> 0x01c9 }
        r4 = r4.unhandle();	 Catch:{ all -> 0x01c9 }
        if (r4 != 0) goto L_0x01c5;
    L_0x01b9:
        r4 = r9.isRunning();	 Catch:{ all -> 0x01c9 }
        if (r4 == 0) goto L_0x01c5;
    L_0x01bf:
        r4 = r1._server;	 Catch:{ all -> 0x01c9 }
        if (r4 == 0) goto L_0x01c5;
    L_0x01c3:
        r4 = 1;
        goto L_0x01c6;
    L_0x01c5:
        r4 = 0;
    L_0x01c6:
        r13 = r0;
        r10 = r4;
        goto L_0x01fe;
    L_0x01c9:
        r0 = move-exception;
        r5 = r11;
        goto L_0x0203;
    L_0x01cc:
        r0 = move-exception;
        r5 = r11;
        goto L_0x0245;
    L_0x01d0:
        r0 = move-exception;
        r5 = r0;
        r0 = LOG;	 Catch:{ all -> 0x0247 }
        r0.debug(r5);	 Catch:{ all -> 0x0247 }
        r0 = r1._request;	 Catch:{ all -> 0x0244 }
        r0.setHandled(r7);	 Catch:{ all -> 0x0244 }
        r0 = r1._request;	 Catch:{ all -> 0x0202 }
        r0 = r0._async;	 Catch:{ all -> 0x0202 }
        r0 = r0.isContinuation();	 Catch:{ all -> 0x0202 }
        r4 = r1._request;	 Catch:{ all -> 0x0202 }
        r4 = r4._async;	 Catch:{ all -> 0x0202 }
        r4 = r4.unhandle();	 Catch:{ all -> 0x0202 }
        if (r4 != 0) goto L_0x01fa;
    L_0x01ee:
        r4 = r9.isRunning();	 Catch:{ all -> 0x0202 }
        if (r4 == 0) goto L_0x01fa;
    L_0x01f4:
        r4 = r1._server;	 Catch:{ all -> 0x0202 }
        if (r4 == 0) goto L_0x01fa;
    L_0x01f8:
        r4 = 1;
        goto L_0x01fb;
    L_0x01fa:
        r4 = 0;
    L_0x01fb:
        r13 = r0;
        r10 = r4;
        r11 = r5;
    L_0x01fe:
        r4 = 0;
    L_0x01ff:
        r12 = 1;
        goto L_0x0062;
    L_0x0202:
        r0 = move-exception;
    L_0x0203:
        r12 = 1;
        goto L_0x032c;
    L_0x0206:
        r0 = move-exception;
        r5 = r0;
        r0 = LOG;	 Catch:{ all -> 0x0247 }
        r0.debug(r5);	 Catch:{ all -> 0x0247 }
        r0 = r1._request;	 Catch:{ all -> 0x0244 }
        r0.setHandled(r7);	 Catch:{ all -> 0x0244 }
        r0 = r1._response;	 Catch:{ all -> 0x0244 }
        r0 = r0.isCommitted();	 Catch:{ all -> 0x0244 }
        if (r0 != 0) goto L_0x0221;
    L_0x021a:
        r0 = r1._generator;	 Catch:{ all -> 0x0244 }
        r4 = 0;
        r0.sendError(r14, r4, r4, r7);	 Catch:{ all -> 0x0244 }
        goto L_0x0222;
    L_0x0221:
        r4 = 0;
    L_0x0222:
        r0 = r1._request;	 Catch:{ all -> 0x0202 }
        r0 = r0._async;	 Catch:{ all -> 0x0202 }
        r0 = r0.isContinuation();	 Catch:{ all -> 0x0202 }
        r10 = r1._request;	 Catch:{ all -> 0x0202 }
        r10 = r10._async;	 Catch:{ all -> 0x0202 }
        r10 = r10.unhandle();	 Catch:{ all -> 0x0202 }
        if (r10 != 0) goto L_0x0240;
    L_0x0234:
        r10 = r9.isRunning();	 Catch:{ all -> 0x0202 }
        if (r10 == 0) goto L_0x0240;
    L_0x023a:
        r10 = r1._server;	 Catch:{ all -> 0x0202 }
        if (r10 == 0) goto L_0x0240;
    L_0x023e:
        r10 = 1;
        goto L_0x0241;
    L_0x0240:
        r10 = 0;
    L_0x0241:
        r13 = r0;
        r11 = r5;
        goto L_0x01ff;
    L_0x0244:
        r0 = move-exception;
    L_0x0245:
        r12 = 1;
        goto L_0x0275;
    L_0x0247:
        r0 = move-exception;
        goto L_0x0275;
    L_0x0249:
        r0 = move-exception;
        r4 = 0;
        r5 = LOG;	 Catch:{ all -> 0x0273 }
        r5.ignore(r0);	 Catch:{ all -> 0x0273 }
        r0 = r1._request;	 Catch:{ all -> 0x0292 }
        r0 = r0._async;	 Catch:{ all -> 0x0292 }
        r0 = r0.isContinuation();	 Catch:{ all -> 0x0292 }
        r5 = r1._request;	 Catch:{ all -> 0x0292 }
        r5 = r5._async;	 Catch:{ all -> 0x0292 }
        r5 = r5.unhandle();	 Catch:{ all -> 0x0292 }
        if (r5 != 0) goto L_0x026e;
    L_0x0262:
        r5 = r9.isRunning();	 Catch:{ all -> 0x0292 }
        if (r5 == 0) goto L_0x026e;
    L_0x0268:
        r5 = r1._server;	 Catch:{ all -> 0x0292 }
        if (r5 == 0) goto L_0x026e;
    L_0x026c:
        r5 = 1;
        goto L_0x026f;
    L_0x026e:
        r5 = 0;
    L_0x026f:
        r13 = r0;
        r10 = r5;
        goto L_0x0062;
    L_0x0273:
        r0 = move-exception;
        r5 = r11;
    L_0x0275:
        r2 = r1._request;	 Catch:{ all -> 0x028f }
        r2 = r2._async;	 Catch:{ all -> 0x028f }
        r2.isContinuation();	 Catch:{ all -> 0x028f }
        r2 = r1._request;	 Catch:{ all -> 0x028f }
        r2 = r2._async;	 Catch:{ all -> 0x028f }
        r2 = r2.unhandle();	 Catch:{ all -> 0x028f }
        if (r2 != 0) goto L_0x028e;
    L_0x0286:
        r2 = r9.isRunning();	 Catch:{ all -> 0x028f }
        if (r2 == 0) goto L_0x028e;
    L_0x028c:
        r2 = r1._server;	 Catch:{ all -> 0x028f }
    L_0x028e:
        throw r0;	 Catch:{ all -> 0x028f }
    L_0x028f:
        r0 = move-exception;
        goto L_0x032c;
    L_0x0292:
        r0 = move-exception;
        r5 = r11;
        goto L_0x032c;
    L_0x0296:
        if (r8 == 0) goto L_0x029f;
    L_0x0298:
        r0 = java.lang.Thread.currentThread();
        r0.setName(r8);
    L_0x029f:
        r0 = r1._request;
        r0 = r0._async;
        r0 = r0.isUncompleted();
        if (r0 == 0) goto L_0x0322;
    L_0x02a9:
        r0 = r1._request;
        r0 = r0._async;
        r0.doComplete(r11);
        r0 = r1._expect100Continue;
        if (r0 == 0) goto L_0x02ca;
    L_0x02b4:
        r0 = LOG;
        r2 = new java.lang.Object[r6];
        r0.debug(r3, r2);
        r1._expect100Continue = r6;
        r0 = r1._response;
        r0 = r0.isCommitted();
        if (r0 != 0) goto L_0x02ca;
    L_0x02c5:
        r0 = r1._generator;
        r0.setPersistent(r6);
    L_0x02ca:
        r0 = r1._endp;
        r0 = r0.isOpen();
        if (r0 == 0) goto L_0x0318;
    L_0x02d2:
        if (r12 == 0) goto L_0x02ec;
    L_0x02d4:
        r0 = r1._endp;
        r0.shutdownOutput();
        r0 = r1._generator;
        r0.setPersistent(r6);
        r0 = r1._generator;
        r0 = r0.isComplete();
        if (r0 != 0) goto L_0x031d;
    L_0x02e6:
        r0 = r1._response;
        r0.complete();
        goto L_0x031d;
    L_0x02ec:
        r0 = r1._response;
        r0 = r0.isCommitted();
        if (r0 != 0) goto L_0x0303;
    L_0x02f4:
        r0 = r1._request;
        r0 = r0.isHandled();
        if (r0 != 0) goto L_0x0303;
    L_0x02fc:
        r0 = r1._response;
        r2 = 404; // 0x194 float:5.66E-43 double:1.996E-321;
        r0.sendError(r2);
    L_0x0303:
        r0 = r1._response;
        r0.complete();
        r0 = r1._generator;
        r0 = r0.isPersistent();
        if (r0 == 0) goto L_0x031d;
    L_0x0310:
        r0 = r1._connector;
        r2 = r1._endp;
        r0.persist(r2);
        goto L_0x031d;
    L_0x0318:
        r0 = r1._response;
        r0.complete();
    L_0x031d:
        r0 = r1._request;
        r0.setHandled(r7);
    L_0x0322:
        return;
    L_0x0323:
        r0 = move-exception;
        r4 = 0;
        r5 = r4;
        goto L_0x032b;
    L_0x0327:
        r0 = move-exception;
        r4 = 0;
        r5 = r4;
        r8 = r5;
    L_0x032b:
        r12 = 0;
    L_0x032c:
        if (r8 == 0) goto L_0x0335;
    L_0x032e:
        r2 = java.lang.Thread.currentThread();
        r2.setName(r8);
    L_0x0335:
        r2 = r1._request;
        r2 = r2._async;
        r2 = r2.isUncompleted();
        if (r2 == 0) goto L_0x03b8;
    L_0x033f:
        r2 = r1._request;
        r2 = r2._async;
        r2.doComplete(r5);
        r2 = r1._expect100Continue;
        if (r2 == 0) goto L_0x0360;
    L_0x034a:
        r2 = LOG;
        r4 = new java.lang.Object[r6];
        r2.debug(r3, r4);
        r1._expect100Continue = r6;
        r2 = r1._response;
        r2 = r2.isCommitted();
        if (r2 != 0) goto L_0x0360;
    L_0x035b:
        r2 = r1._generator;
        r2.setPersistent(r6);
    L_0x0360:
        r2 = r1._endp;
        r2 = r2.isOpen();
        if (r2 == 0) goto L_0x03ae;
    L_0x0368:
        if (r12 == 0) goto L_0x0382;
    L_0x036a:
        r2 = r1._endp;
        r2.shutdownOutput();
        r2 = r1._generator;
        r2.setPersistent(r6);
        r2 = r1._generator;
        r2 = r2.isComplete();
        if (r2 != 0) goto L_0x03b3;
    L_0x037c:
        r2 = r1._response;
        r2.complete();
        goto L_0x03b3;
    L_0x0382:
        r2 = r1._response;
        r2 = r2.isCommitted();
        if (r2 != 0) goto L_0x0399;
    L_0x038a:
        r2 = r1._request;
        r2 = r2.isHandled();
        if (r2 != 0) goto L_0x0399;
    L_0x0392:
        r2 = r1._response;
        r3 = 404; // 0x194 float:5.66E-43 double:1.996E-321;
        r2.sendError(r3);
    L_0x0399:
        r2 = r1._response;
        r2.complete();
        r2 = r1._generator;
        r2 = r2.isPersistent();
        if (r2 == 0) goto L_0x03b3;
    L_0x03a6:
        r2 = r1._connector;
        r3 = r1._endp;
        r2.persist(r3);
        goto L_0x03b3;
    L_0x03ae:
        r2 = r1._response;
        r2.complete();
    L_0x03b3:
        r2 = r1._request;
        r2.setHandled(r7);
    L_0x03b8:
        goto L_0x03ba;
    L_0x03b9:
        throw r0;
    L_0x03ba:
        goto L_0x03b9;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.AbstractHttpConnection.handleRequest():void");
    }

    public void commitResponse(boolean z) throws IOException {
        if (!this._generator.isCommitted()) {
            this._generator.setResponse(this._response.getStatus(), this._response.getReason());
            try {
                if (this._expect100Continue && this._response.getStatus() != 100) {
                    this._generator.setPersistent(false);
                }
                this._generator.completeHeader(this._responseFields, z);
            } catch (boolean z2) {
                Logger logger = LOG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("header full: ");
                stringBuilder.append(z2);
                logger.warn(stringBuilder.toString(), new Object[0]);
                this._response.reset();
                this._generator.reset();
                this._generator.setResponse(500, null);
                this._generator.completeHeader(this._responseFields, true);
                this._generator.complete();
                throw new HttpException(500);
            }
        }
        if (z2) {
            this._generator.complete();
        }
    }

    public void completeResponse() throws IOException {
        if (!this._generator.isCommitted()) {
            this._generator.setResponse(this._response.getStatus(), this._response.getReason());
            try {
                this._generator.completeHeader(this._responseFields, true);
            } catch (Throwable e) {
                Logger logger = LOG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("header full: ");
                stringBuilder.append(e);
                logger.warn(stringBuilder.toString(), new Object[0]);
                LOG.debug(e);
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
            Throwable e2 = e;
            if (!(e2 instanceof EofException)) {
                e2 = new EofException(e2);
            }
            throw e2;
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

    public boolean isIdle() {
        return this._generator.isIdle() && (this._parser.isIdle() || this._delayedHandling);
    }

    public boolean isSuspended() {
        return this._request.getAsyncContinuation().isSuspended();
    }

    public void onClose() {
        LOG.debug("closed {}", new Object[]{this});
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

    public String toString() {
        return String.format("%s,g=%s,p=%s,r=%d", new Object[]{super.toString(), this._generator, this._parser, Integer.valueOf(this._requests)});
    }

    protected void startRequest(Buffer buffer, Buffer buffer2, Buffer buffer3) throws IOException {
        buffer2 = buffer2.asImmutableBuffer();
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
            buffer = HttpMethods.CACHE.getOrdinal(buffer);
            if (buffer == 3) {
                this._head = true;
                this._uri.parse(buffer2.array(), buffer2.getIndex(), buffer2.length());
            } else if (buffer != 8) {
                this._uri.parse(buffer2.array(), buffer2.getIndex(), buffer2.length());
            } else {
                this._uri.parseConnect(buffer2.array(), buffer2.getIndex(), buffer2.length());
            }
            this._request.setUri(this._uri);
            if (buffer3 == null) {
                this._request.setProtocol("");
                this._version = 9;
                return;
            }
            buffer = HttpVersions.CACHE.get(buffer3);
            if (buffer != null) {
                this._version = HttpVersions.CACHE.getOrdinal(buffer);
                if (this._version <= null) {
                    this._version = 10;
                }
                this._request.setProtocol(buffer.toString());
                return;
            }
            throw new HttpException(400, null);
        } catch (Buffer buffer4) {
            LOG.debug(buffer4);
            if ((buffer4 instanceof HttpException) != null) {
                throw ((HttpException) buffer4);
            }
            throw new HttpException(400, null, buffer4);
        }
    }

    protected void parsedHeader(Buffer buffer, Buffer buffer2) throws IOException {
        int ordinal = HttpHeaders.CACHE.getOrdinal(buffer);
        if (ordinal != 16) {
            if (ordinal != 21) {
                if (ordinal != 24) {
                    if (ordinal == 27) {
                        this._host = true;
                    } else if (ordinal != 40) {
                    }
                } else if (this._version >= 11) {
                    buffer2 = HttpHeaderValues.CACHE.lookup(buffer2);
                    ordinal = HttpHeaderValues.CACHE.getOrdinal(buffer2);
                    if (ordinal == 6) {
                        this._expect100Continue = this._generator instanceof HttpGenerator;
                    } else if (ordinal != 7) {
                        String[] split = buffer2.toString().split(",");
                        int i = 0;
                        while (split != null && i < split.length) {
                            CachedBuffer cachedBuffer = HttpHeaderValues.CACHE.get(split[i].trim());
                            if (cachedBuffer == null) {
                                this._expect = true;
                            } else {
                                int ordinal2 = cachedBuffer.getOrdinal();
                                if (ordinal2 == 6) {
                                    this._expect100Continue = this._generator instanceof HttpGenerator;
                                } else if (ordinal2 != 7) {
                                    this._expect = true;
                                } else {
                                    this._expect102Processing = this._generator instanceof HttpGenerator;
                                }
                            }
                            i++;
                        }
                    } else {
                        this._expect102Processing = this._generator instanceof HttpGenerator;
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
        switch (this._version) {
            case 9:
                break;
            case 10:
                this._generator.setHead(this._head);
                if (this._parser.isPersistent()) {
                    this._responseFields.add(HttpHeaders.CONNECTION_BUFFER, HttpHeaderValues.KEEP_ALIVE_BUFFER);
                    this._generator.setPersistent(true);
                } else {
                    if (HttpMethods.CONNECT.equals(this._request.getMethod())) {
                        this._generator.setPersistent(true);
                        this._parser.setPersistent(true);
                    }
                }
                if (this._server.getSendDateHeader()) {
                    this._generator.setDate(this._request.getTimeStampBuffer());
                    break;
                }
                break;
            case 11:
                this._generator.setHead(this._head);
                if (!this._parser.isPersistent()) {
                    this._responseFields.add(HttpHeaders.CONNECTION_BUFFER, HttpHeaderValues.CLOSE_BUFFER);
                    this._generator.setPersistent(false);
                }
                if (this._server.getSendDateHeader()) {
                    this._generator.setDate(this._request.getTimeStampBuffer());
                }
                if (!this._host) {
                    LOG.debug("!host {}", new Object[]{this});
                    this._generator.setResponse(400, null);
                    this._responseFields.put(HttpHeaders.CONNECTION_BUFFER, HttpHeaderValues.CLOSE_BUFFER);
                    this._generator.completeHeader(this._responseFields, true);
                    this._generator.complete();
                    return;
                } else if (this._expect) {
                    LOG.debug("!expectation {}", new Object[]{this});
                    this._generator.setResponse(417, null);
                    this._responseFields.put(HttpHeaders.CONNECTION_BUFFER, HttpHeaderValues.CLOSE_BUFFER);
                    this._generator.completeHeader(this._responseFields, true);
                    this._generator.complete();
                    return;
                }
                break;
            default:
                break;
        }
        String str = this._charset;
        if (str != null) {
            this._request.setCharacterEncodingUnchecked(str);
        }
        if ((((HttpParser) this._parser).getContentLength() > 0 || ((HttpParser) this._parser).isChunking()) && !this._expect100Continue) {
            this._delayedHandling = true;
        } else {
            handleRequest();
        }
    }

    protected void content(Buffer buffer) throws IOException {
        if (this._delayedHandling != null) {
            this._delayedHandling = null;
            handleRequest();
        }
    }

    public void messageComplete(long j) throws IOException {
        if (this._delayedHandling != null) {
            this._delayedHandling = 0;
            handleRequest();
        }
    }

    public void earlyEOF() {
        this._earlyEOF = true;
    }
}
