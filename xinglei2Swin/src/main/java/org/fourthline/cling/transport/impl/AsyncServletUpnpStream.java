package org.fourthline.cling.transport.impl;

import com.slzhibo.library.utils.ConstantUtils;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.util.Enumeration;
import java.util.List;
import java.util.Map.Entry;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.AsyncContext;
import javax.servlet.AsyncEvent;
import javax.servlet.AsyncListener;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.fourthline.cling.model.message.Connection;
import org.fourthline.cling.model.message.StreamRequestMessage;
import org.fourthline.cling.model.message.StreamResponseMessage;
import org.fourthline.cling.model.message.UpnpHeaders;
import org.fourthline.cling.model.message.UpnpMessage;
import org.fourthline.cling.model.message.UpnpMessage.BodyType;
import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.model.message.UpnpRequest.Method;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.protocol.ProtocolFactory;
import org.fourthline.cling.transport.spi.UpnpStream;
import org.seamless.util.io.IO;

public abstract class AsyncServletUpnpStream extends UpnpStream implements AsyncListener {
    private static final Logger log = Logger.getLogger(UpnpStream.class.getName());
    protected final AsyncContext asyncContext;
    protected final HttpServletRequest request;
    protected StreamResponseMessage responseMessage;

    protected abstract Connection createConnection();

    public void onStartAsync(AsyncEvent asyncEvent) throws IOException {
    }

    public AsyncServletUpnpStream(ProtocolFactory protocolFactory, AsyncContext asyncContext, HttpServletRequest httpServletRequest) {
        super(protocolFactory);
        this.asyncContext = asyncContext;
        this.request = httpServletRequest;
        asyncContext.addListener(this);
    }

    protected HttpServletRequest getRequest() {
        return this.request;
    }

    protected HttpServletResponse getResponse() {
        ServletResponse response = this.asyncContext.getResponse();
        if (response != null) {
            return (HttpServletResponse) response;
        }
        throw new IllegalStateException("Couldn't get response from asynchronous context, already timed out");
    }

    protected void complete() {
        try {
            this.asyncContext.complete();
        } catch (IllegalStateException e) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error calling servlet container's AsyncContext#complete() method: ");
            stringBuilder.append(e);
            logger.info(stringBuilder.toString());
        }
    }

    public void run() {
        Logger logger;
        StringBuilder stringBuilder;
        try {
            StreamRequestMessage readRequestMessage = readRequestMessage();
            if (log.isLoggable(Level.FINER)) {
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Processing new request message: ");
                stringBuilder.append(readRequestMessage);
                logger.finer(stringBuilder.toString());
            }
            this.responseMessage = process(readRequestMessage);
            if (this.responseMessage != null) {
                if (log.isLoggable(Level.FINER)) {
                    Logger logger2 = log;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Preparing HTTP response message: ");
                    stringBuilder2.append(this.responseMessage);
                    logger2.finer(stringBuilder2.toString());
                }
                writeResponseMessage(this.responseMessage);
            } else {
                if (log.isLoggable(Level.FINER)) {
                    log.finer("Sending HTTP response status: 404");
                }
                getResponse().setStatus(404);
            }
        } catch (Throwable th) {
            complete();
        }
        complete();
    }

    public void onComplete(AsyncEvent asyncEvent) throws IOException {
        if (log.isLoggable(Level.FINER)) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Completed asynchronous processing of HTTP request: ");
            stringBuilder.append(asyncEvent.getSuppliedRequest());
            logger.finer(stringBuilder.toString());
        }
        responseSent(this.responseMessage);
    }

    public void onTimeout(AsyncEvent asyncEvent) throws IOException {
        if (log.isLoggable(Level.FINER)) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Asynchronous processing of HTTP request timed out: ");
            stringBuilder.append(asyncEvent.getSuppliedRequest());
            logger.finer(stringBuilder.toString());
        }
        responseException(new Exception("Asynchronous request timed out"));
    }

    public void onError(AsyncEvent asyncEvent) throws IOException {
        if (log.isLoggable(Level.FINER)) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Asynchronous processing of HTTP request error: ");
            stringBuilder.append(asyncEvent.getThrowable());
            logger.finer(stringBuilder.toString());
        }
        responseException(asyncEvent.getThrowable());
    }

    protected StreamRequestMessage readRequestMessage() throws IOException {
        String method = getRequest().getMethod();
        String requestURI = getRequest().getRequestURI();
        if (log.isLoggable(Level.FINER)) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Processing HTTP request: ");
            stringBuilder.append(method);
            stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            stringBuilder.append(requestURI);
            logger.finer(stringBuilder.toString());
        }
        try {
            UpnpMessage streamRequestMessage = new StreamRequestMessage(Method.getByHttpName(method), URI.create(requestURI));
            if (((UpnpRequest) streamRequestMessage.getOperation()).getMethod().equals(Method.UNKNOWN)) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Method not supported: ");
                stringBuilder2.append(method);
                throw new RuntimeException(stringBuilder2.toString());
            }
            streamRequestMessage.setConnection(createConnection());
            UpnpHeaders upnpHeaders = new UpnpHeaders();
            Enumeration headerNames = getRequest().getHeaderNames();
            while (headerNames.hasMoreElements()) {
                String str = (String) headerNames.nextElement();
                Enumeration headers = getRequest().getHeaders(str);
                while (headers.hasMoreElements()) {
                    upnpHeaders.add(str, (String) headers.nextElement());
                }
            }
            streamRequestMessage.setHeaders(upnpHeaders);
            InputStream inputStream = null;
            try {
                inputStream = getRequest().getInputStream();
                Object readBytes = IO.readBytes(inputStream);
                if (log.isLoggable(Level.FINER)) {
                    Logger logger2 = log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Reading request body bytes: ");
                    stringBuilder.append(readBytes.length);
                    logger2.finer(stringBuilder.toString());
                }
                if (readBytes.length > 0 && streamRequestMessage.isContentTypeMissingOrText()) {
                    if (log.isLoggable(Level.FINER)) {
                        log.finer("Request contains textual entity body, converting then setting string on message");
                    }
                    streamRequestMessage.setBodyCharacters(readBytes);
                } else if (readBytes.length > 0) {
                    if (log.isLoggable(Level.FINER)) {
                        log.finer("Request contains binary entity body, setting bytes on message");
                    }
                    streamRequestMessage.setBody(BodyType.BYTES, readBytes);
                } else if (log.isLoggable(Level.FINER)) {
                    log.finer("Request did not contain entity body");
                }
                return streamRequestMessage;
            } finally {
                if (inputStream != null) {
                    inputStream.close();
                }
            }
        } catch (Throwable e) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid request URI: ");
            stringBuilder.append(requestURI);
            throw new RuntimeException(stringBuilder.toString(), e);
        }
    }

    protected void writeResponseMessage(StreamResponseMessage streamResponseMessage) throws IOException {
        if (log.isLoggable(Level.FINER)) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Sending HTTP response status: ");
            stringBuilder.append(((UpnpResponse) streamResponseMessage.getOperation()).getStatusCode());
            logger.finer(stringBuilder.toString());
        }
        getResponse().setStatus(((UpnpResponse) streamResponseMessage.getOperation()).getStatusCode());
        for (Entry entry : streamResponseMessage.getHeaders().entrySet()) {
            for (String addHeader : (List) entry.getValue()) {
                getResponse().addHeader((String) entry.getKey(), addHeader);
            }
        }
        getResponse().setDateHeader("Date", System.currentTimeMillis());
        streamResponseMessage = streamResponseMessage.hasBody() ? streamResponseMessage.getBodyBytes() : null;
        int length = streamResponseMessage != null ? streamResponseMessage.length : -1;
        if (length > 0) {
            getResponse().setContentLength(length);
            log.finer("Response message has body, writing bytes to stream...");
            IO.writeBytes(getResponse().getOutputStream(), streamResponseMessage);
        }
    }
}
