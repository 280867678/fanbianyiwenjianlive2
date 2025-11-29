package org.fourthline.cling.transport.impl;

import com.tomatolive.library.utils.ConstantUtils;
import java.io.IOException;
import java.net.URI;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.AsyncContext;
import javax.servlet.AsyncEvent;
import javax.servlet.AsyncListener;
import javax.servlet.ServletInputStream;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.fourthline.cling.model.message.Connection;
import org.fourthline.cling.model.message.StreamRequestMessage;
import org.fourthline.cling.model.message.StreamResponseMessage;
import org.fourthline.cling.model.message.UpnpHeaders;
import org.fourthline.cling.model.message.UpnpMessage;
import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.protocol.ProtocolFactory;
import org.fourthline.cling.transport.spi.UpnpStream;
import org.seamless.util.C21467b;
import org.seamless.util.p595a.C21464c;

/* loaded from: classes.dex */
public abstract class AsyncServletUpnpStream extends UpnpStream implements AsyncListener {
    private static final Logger log = Logger.getLogger(UpnpStream.class.getName());
    protected final AsyncContext asyncContext;
    protected final HttpServletRequest request;
    protected StreamResponseMessage responseMessage;

    protected abstract Connection createConnection();

    @Override // javax.servlet.AsyncListener
    public void onStartAsync(AsyncEvent asyncEvent) throws IOException {
    }

    public AsyncServletUpnpStream(ProtocolFactory protocolFactory, AsyncContext asyncContext, HttpServletRequest httpServletRequest) {
        super(protocolFactory);
        this.asyncContext = asyncContext;
        this.request = httpServletRequest;
        asyncContext.mo5002a((AsyncListener) this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public HttpServletRequest getRequest() {
        return this.request;
    }

    protected HttpServletResponse getResponse() {
        ServletResponse b = this.asyncContext.mo4995b();
        if (b != null) {
            return (HttpServletResponse) b;
        }
        throw new IllegalStateException("Couldn't get response from asynchronous context, already timed out");
    }

    protected void complete() {
        try {
            this.asyncContext.mo4989e();
        } catch (IllegalStateException e) {
            Logger logger = log;
            logger.info("Error calling servlet container's AsyncContext#complete() method: " + e);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            StreamRequestMessage readRequestMessage = readRequestMessage();
            if (log.isLoggable(Level.FINER)) {
                Logger logger = log;
                logger.finer("Processing new request message: " + readRequestMessage);
            }
            this.responseMessage = process(readRequestMessage);
            if (this.responseMessage != null) {
                if (log.isLoggable(Level.FINER)) {
                    Logger logger2 = log;
                    logger2.finer("Preparing HTTP response message: " + this.responseMessage);
                }
                writeResponseMessage(this.responseMessage);
            } else {
                if (log.isLoggable(Level.FINER)) {
                    log.finer("Sending HTTP response status: 404");
                }
                getResponse().mo3952d(404);
            }
        } catch (Throwable th) {
            try {
                Logger logger3 = log;
                logger3.info("Exception occurred during UPnP stream processing: " + th);
                if (log.isLoggable(Level.FINER)) {
                    Logger logger4 = log;
                    Level level = Level.FINER;
                    logger4.log(level, "Cause: " + C21467b.m1325a(th), C21467b.m1325a(th));
                }
                if (!getResponse().mo4040h()) {
                    log.finer("Response hasn't been committed, returning INTERNAL SERVER ERROR to client");
                    getResponse().mo3952d(500);
                } else {
                    log.info("Could not return INTERNAL SERVER ERROR to client, response was already committed");
                }
                responseException(th);
            } finally {
                complete();
            }
        }
    }

    @Override // javax.servlet.AsyncListener
    public void onComplete(AsyncEvent asyncEvent) throws IOException {
        if (log.isLoggable(Level.FINER)) {
            Logger logger = log;
            logger.finer("Completed asynchronous processing of HTTP request: " + asyncEvent.m14989b());
        }
        responseSent(this.responseMessage);
    }

    @Override // javax.servlet.AsyncListener
    public void onTimeout(AsyncEvent asyncEvent) throws IOException {
        if (log.isLoggable(Level.FINER)) {
            Logger logger = log;
            logger.finer("Asynchronous processing of HTTP request timed out: " + asyncEvent.m14989b());
        }
        responseException(new Exception("Asynchronous request timed out"));
    }

    @Override // javax.servlet.AsyncListener
    public void onError(AsyncEvent asyncEvent) throws IOException {
        if (log.isLoggable(Level.FINER)) {
            Logger logger = log;
            logger.finer("Asynchronous processing of HTTP request error: " + asyncEvent.m14987d());
        }
        responseException(asyncEvent.m14987d());
    }

    protected StreamRequestMessage readRequestMessage() throws IOException {
        String E = getRequest().mo3989E();
        String M = getRequest().mo3982M();
        if (log.isLoggable(Level.FINER)) {
            Logger logger = log;
            logger.finer("Processing HTTP request: " + E + ConstantUtils.PLACEHOLDER_STR_ONE + M);
        }
        try {
            StreamRequestMessage streamRequestMessage = new StreamRequestMessage(UpnpRequest.Method.getByHttpName(E), URI.create(M));
            if (!((UpnpRequest) streamRequestMessage.getOperation()).getMethod().equals(UpnpRequest.Method.UNKNOWN)) {
                streamRequestMessage.setConnection(createConnection());
                UpnpHeaders upnpHeaders = new UpnpHeaders();
                Enumeration<String> D = getRequest().mo3990D();
                while (D.hasMoreElements()) {
                    String nextElement = D.nextElement();
                    Enumeration<String> j = getRequest().mo3968j(nextElement);
                    while (j.hasMoreElements()) {
                        upnpHeaders.add(nextElement, j.nextElement());
                    }
                }
                streamRequestMessage.setHeaders(upnpHeaders);
                ServletInputStream servletInputStream = null;
                try {
                    servletInputStream = getRequest().mo4135e();
                    byte[] a = C21464c.m1381a(servletInputStream);
                    if (log.isLoggable(Level.FINER)) {
                        Logger logger2 = log;
                        logger2.finer("Reading request body bytes: " + a.length);
                    }
                    if (a.length > 0 && streamRequestMessage.isContentTypeMissingOrText()) {
                        if (log.isLoggable(Level.FINER)) {
                            log.finer("Request contains textual entity body, converting then setting string on message");
                        }
                        streamRequestMessage.setBodyCharacters(a);
                    } else if (a.length > 0) {
                        if (log.isLoggable(Level.FINER)) {
                            log.finer("Request contains binary entity body, setting bytes on message");
                        }
                        streamRequestMessage.setBody(UpnpMessage.BodyType.BYTES, a);
                    } else if (log.isLoggable(Level.FINER)) {
                        log.finer("Request did not contain entity body");
                    }
                    return streamRequestMessage;
                } finally {
                    if (servletInputStream != null) {
                        servletInputStream.close();
                    }
                }
            } else {
                throw new RuntimeException("Method not supported: " + E);
            }
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid request URI: " + M, e);
        }
    }

    protected void writeResponseMessage(StreamResponseMessage streamResponseMessage) throws IOException {
        if (log.isLoggable(Level.FINER)) {
            Logger logger = log;
            logger.finer("Sending HTTP response status: " + streamResponseMessage.getOperation().getStatusCode());
        }
        getResponse().mo3952d(streamResponseMessage.getOperation().getStatusCode());
        for (Map.Entry<String, List<String>> entry : streamResponseMessage.getHeaders().entrySet()) {
            for (String str : entry.getValue()) {
                getResponse().mo3955b(entry.getKey(), str);
            }
        }
        getResponse().mo3961a("Date", System.currentTimeMillis());
        byte[] bodyBytes = streamResponseMessage.hasBody() ? streamResponseMessage.getBodyBytes() : null;
        int length = bodyBytes != null ? bodyBytes.length : -1;
        if (length > 0) {
            getResponse().mo4055a(length);
            log.finer("Response message has body, writing bytes to stream...");
            C21464c.m1373a(getResponse().mo4045c(), bodyBytes);
        }
    }
}
