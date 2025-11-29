package org.fourthline.cling.transport.impl;

import com.slzhibo.library.utils.ConstantUtils;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.eclipse.jetty.http.HttpVersions;
import org.fourthline.cling.model.message.Connection;
import org.fourthline.cling.model.message.StreamRequestMessage;
import org.fourthline.cling.model.message.UpnpHeaders;
import org.fourthline.cling.model.message.UpnpMessage;
import org.fourthline.cling.model.message.UpnpMessage.BodyType;
import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.model.message.UpnpRequest.Method;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.protocol.ProtocolFactory;
import org.fourthline.cling.transport.spi.UpnpStream;
import org.seamless.util.Exceptions;
import org.seamless.util.io.IO;

public abstract class HttpExchangeUpnpStream extends UpnpStream {
    private static Logger log = Logger.getLogger(UpnpStream.class.getName());
    private HttpExchange httpExchange;

    protected abstract Connection createConnection();

    public HttpExchangeUpnpStream(ProtocolFactory protocolFactory, HttpExchange httpExchange) {
        super(protocolFactory);
        this.httpExchange = httpExchange;
    }

    public HttpExchange getHttpExchange() {
        return this.httpExchange;
    }

    public void run() {
        StringBuilder stringBuilder;
        Throwable th;
        StringBuilder stringBuilder2;
        Logger logger;
        StringBuilder stringBuilder3;
        OutputStream responseBody;
        try {
            Logger logger2 = log;
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Processing HTTP request: ");
            stringBuilder2.append(getHttpExchange().getRequestMethod());
            stringBuilder2.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            stringBuilder2.append(getHttpExchange().getRequestURI());
            logger2.fine(stringBuilder2.toString());
            UpnpMessage streamRequestMessage = new StreamRequestMessage(Method.getByHttpName(getHttpExchange().getRequestMethod()), getHttpExchange().getRequestURI());
            if (((UpnpRequest) streamRequestMessage.getOperation()).getMethod().equals(Method.UNKNOWN)) {
                logger2 = log;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Method not supported by UPnP stack: ");
                stringBuilder2.append(getHttpExchange().getRequestMethod());
                logger2.fine(stringBuilder2.toString());
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Method not supported: ");
                stringBuilder2.append(getHttpExchange().getRequestMethod());
                throw new RuntimeException(stringBuilder2.toString());
            }
            ((UpnpRequest) streamRequestMessage.getOperation()).setHttpMinorVersion(getHttpExchange().getProtocol().toUpperCase(Locale.ROOT).equals(HttpVersions.HTTP_1_1) ? 1 : 0);
            logger = log;
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Created new request message: ");
            stringBuilder3.append(streamRequestMessage);
            logger.fine(stringBuilder3.toString());
            streamRequestMessage.setConnection(createConnection());
            streamRequestMessage.setHeaders(new UpnpHeaders(getHttpExchange().getRequestHeaders()));
            InputStream inputStream = null;
            try {
                InputStream requestBody = getHttpExchange().getRequestBody();
                try {
                    Object readBytes = IO.readBytes(requestBody);
                    if (requestBody != null) {
                        requestBody.close();
                    }
                    Logger logger3 = log;
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append("Reading request body bytes: ");
                    stringBuilder4.append(readBytes.length);
                    logger3.fine(stringBuilder4.toString());
                    if (readBytes.length > 0 && streamRequestMessage.isContentTypeMissingOrText()) {
                        log.fine("Request contains textual entity body, converting then setting string on message");
                        streamRequestMessage.setBodyCharacters(readBytes);
                    } else if (readBytes.length > 0) {
                        log.fine("Request contains binary entity body, setting bytes on message");
                        streamRequestMessage.setBody(BodyType.BYTES, readBytes);
                    } else {
                        log.fine("Request did not contain entity body");
                    }
                    streamRequestMessage = process(streamRequestMessage);
                    if (streamRequestMessage != null) {
                        logger3 = log;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Preparing HTTP response message: ");
                        stringBuilder.append(streamRequestMessage);
                        logger3.fine(stringBuilder.toString());
                        getHttpExchange().getResponseHeaders().putAll(streamRequestMessage.getHeaders());
                        byte[] bodyBytes = streamRequestMessage.hasBody() ? streamRequestMessage.getBodyBytes() : null;
                        int length = bodyBytes != null ? bodyBytes.length : -1;
                        Logger logger4 = log;
                        StringBuilder stringBuilder5 = new StringBuilder();
                        stringBuilder5.append("Sending HTTP response message: ");
                        stringBuilder5.append(streamRequestMessage);
                        stringBuilder5.append(" with content length: ");
                        stringBuilder5.append(length);
                        logger4.fine(stringBuilder5.toString());
                        getHttpExchange().sendResponseHeaders(((UpnpResponse) streamRequestMessage.getOperation()).getStatusCode(), (long) length);
                        if (length > 0) {
                            log.fine("Response message has body, writing bytes to stream...");
                            responseBody = getHttpExchange().getResponseBody();
                            IO.writeBytes(responseBody, bodyBytes);
                            responseBody.flush();
                            if (responseBody != null) {
                                responseBody.close();
                            }
                        }
                    } else {
                        log.fine("Sending HTTP response status: 404");
                        getHttpExchange().sendResponseHeaders(404, -1);
                    }
                    responseSent(streamRequestMessage);
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = requestBody;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        } catch (Throwable th4) {
            logger = log;
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Exception occured during UPnP stream processing: ");
            stringBuilder3.append(th4);
            logger.fine(stringBuilder3.toString());
            if (log.isLoggable(Level.FINE)) {
                logger = log;
                Level level = Level.FINE;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Cause: ");
                stringBuilder.append(Exceptions.unwrap(th4));
                logger.log(level, stringBuilder.toString(), Exceptions.unwrap(th4));
            }
            try {
                this.httpExchange.sendResponseHeaders(500, -1);
            } catch (IOException e) {
                Logger logger5 = log;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Couldn't send error response: ");
                stringBuilder2.append(e);
                logger5.warning(stringBuilder2.toString());
            }
            responseException(th4);
        }
    }
}
