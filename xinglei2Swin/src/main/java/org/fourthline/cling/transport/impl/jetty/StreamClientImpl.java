package org.fourthline.cling.transport.impl.jetty;

import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.Callable;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.eclipse.jetty.client.ContentExchange;
import org.eclipse.jetty.client.HttpClient;
import org.eclipse.jetty.http.HttpFields;
import org.eclipse.jetty.io.Buffer;
import org.eclipse.jetty.io.ByteArrayBuffer;
import org.eclipse.jetty.util.thread.ExecutorThreadPool;
import org.fourthline.cling.model.message.StreamRequestMessage;
import org.fourthline.cling.model.message.StreamResponseMessage;
import org.fourthline.cling.model.message.UpnpHeaders;
import org.fourthline.cling.model.message.UpnpMessage;
import org.fourthline.cling.model.message.UpnpMessage.BodyType;
import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.message.UpnpResponse.Status;
import org.fourthline.cling.model.message.header.ContentTypeHeader;
import org.fourthline.cling.model.message.header.UpnpHeader.Type;
import org.fourthline.cling.transport.spi.AbstractStreamClient;
import org.fourthline.cling.transport.spi.InitializationException;
import org.fourthline.cling.transport.spi.StreamClient;
import org.seamless.http.Headers;
import org.seamless.util.Exceptions;
import org.seamless.util.MimeType;

public class StreamClientImpl extends AbstractStreamClient<StreamClientConfigurationImpl, HttpContentExchange> {
    private static final Logger log = Logger.getLogger(StreamClient.class.getName());
    protected final HttpClient client = new HttpClient();
    protected final StreamClientConfigurationImpl configuration;

    public static class HttpContentExchange extends ContentExchange {
        protected final HttpClient client;
        protected final StreamClientConfigurationImpl configuration;
        protected Throwable exception;
        protected final StreamRequestMessage requestMessage;

        public HttpContentExchange(StreamClientConfigurationImpl streamClientConfigurationImpl, HttpClient httpClient, StreamRequestMessage streamRequestMessage) {
            super(true);
            this.configuration = streamClientConfigurationImpl;
            this.client = httpClient;
            this.requestMessage = streamRequestMessage;
            applyRequestURLMethod();
            applyRequestHeaders();
            applyRequestBody();
        }

        protected void onConnectionFailed(Throwable th) {
            Logger access$000 = StreamClientImpl.log;
            Level level = Level.WARNING;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("HTTP connection failed: ");
            stringBuilder.append(this.requestMessage);
            access$000.log(level, stringBuilder.toString(), Exceptions.unwrap(th));
        }

        protected void onException(Throwable th) {
            Logger access$000 = StreamClientImpl.log;
            Level level = Level.WARNING;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("HTTP request failed: ");
            stringBuilder.append(this.requestMessage);
            access$000.log(level, stringBuilder.toString(), Exceptions.unwrap(th));
        }

        public StreamClientConfigurationImpl getConfiguration() {
            return this.configuration;
        }

        public StreamRequestMessage getRequestMessage() {
            return this.requestMessage;
        }

        protected void applyRequestURLMethod() {
            UpnpRequest upnpRequest = (UpnpRequest) getRequestMessage().getOperation();
            if (StreamClientImpl.log.isLoggable(Level.FINE)) {
                Logger access$000 = StreamClientImpl.log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Preparing HTTP request message with method '");
                stringBuilder.append(upnpRequest.getHttpMethodName());
                stringBuilder.append("': ");
                stringBuilder.append(getRequestMessage());
                access$000.fine(stringBuilder.toString());
            }
            setURL(upnpRequest.getURI().toString());
            setMethod(upnpRequest.getHttpMethodName());
        }

        protected void applyRequestHeaders() {
            Headers headers = getRequestMessage().getHeaders();
            if (StreamClientImpl.log.isLoggable(Level.FINE)) {
                Logger access$000 = StreamClientImpl.log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Writing headers on HttpContentExchange: ");
                stringBuilder.append(headers.size());
                access$000.fine(stringBuilder.toString());
            }
            if (!headers.containsKey(Type.USER_AGENT)) {
                setRequestHeader(Type.USER_AGENT.getHttpName(), getConfiguration().getUserAgentValue(getRequestMessage().getUdaMajorVersion(), getRequestMessage().getUdaMinorVersion()));
            }
            for (Entry entry : headers.entrySet()) {
                for (String str : (List) entry.getValue()) {
                    String str2 = (String) entry.getKey();
                    if (StreamClientImpl.log.isLoggable(Level.FINE)) {
                        Logger access$0002 = StreamClientImpl.log;
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Setting header '");
                        stringBuilder2.append(str2);
                        stringBuilder2.append("': ");
                        stringBuilder2.append(str);
                        access$0002.fine(stringBuilder2.toString());
                    }
                    addRequestHeader(str2, str);
                }
            }
        }

        protected void applyRequestBody() {
            if (getRequestMessage().hasBody()) {
                String str = "Content-Length";
                Logger access$000;
                StringBuilder stringBuilder;
                Buffer byteArrayBuffer;
                if (getRequestMessage().getBodyType() == BodyType.STRING) {
                    if (StreamClientImpl.log.isLoggable(Level.FINE)) {
                        access$000 = StreamClientImpl.log;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Writing textual request body: ");
                        stringBuilder.append(getRequestMessage());
                        access$000.fine(stringBuilder.toString());
                    }
                    MimeType mimeType = getRequestMessage().getContentTypeHeader() != null ? (MimeType) getRequestMessage().getContentTypeHeader().getValue() : ContentTypeHeader.DEFAULT_CONTENT_TYPE_UTF8;
                    String contentTypeCharset = getRequestMessage().getContentTypeCharset() != null ? getRequestMessage().getContentTypeCharset() : "UTF-8";
                    setRequestContentType(mimeType.toString());
                    try {
                        byteArrayBuffer = new ByteArrayBuffer(getRequestMessage().getBodyString(), contentTypeCharset);
                        setRequestHeader(str, String.valueOf(byteArrayBuffer.length()));
                        setRequestContent(byteArrayBuffer);
                        return;
                    } catch (Throwable e) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Unsupported character encoding: ");
                        stringBuilder2.append(contentTypeCharset);
                        throw new RuntimeException(stringBuilder2.toString(), e);
                    }
                }
                if (StreamClientImpl.log.isLoggable(Level.FINE)) {
                    access$000 = StreamClientImpl.log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Writing binary request body: ");
                    stringBuilder.append(getRequestMessage());
                    access$000.fine(stringBuilder.toString());
                }
                if (getRequestMessage().getContentTypeHeader() != null) {
                    setRequestContentType(((MimeType) getRequestMessage().getContentTypeHeader().getValue()).toString());
                    byteArrayBuffer = new ByteArrayBuffer(getRequestMessage().getBodyBytes());
                    setRequestHeader(str, String.valueOf(byteArrayBuffer.length()));
                    setRequestContent(byteArrayBuffer);
                    return;
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("Missing content type header in request message: ");
                stringBuilder.append(this.requestMessage);
                throw new RuntimeException(stringBuilder.toString());
            }
        }

        protected StreamResponseMessage createResponse() {
            UpnpResponse upnpResponse = new UpnpResponse(getResponseStatus(), Status.getByStatusCode(getResponseStatus()).getStatusMsg());
            if (StreamClientImpl.log.isLoggable(Level.FINE)) {
                Logger access$000 = StreamClientImpl.log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Received response: ");
                stringBuilder.append(upnpResponse);
                access$000.fine(stringBuilder.toString());
            }
            UpnpMessage streamResponseMessage = new StreamResponseMessage(upnpResponse);
            UpnpHeaders upnpHeaders = new UpnpHeaders();
            HttpFields responseFields = getResponseFields();
            for (String str : responseFields.getFieldNamesCollection()) {
                for (String add : responseFields.getValuesCollection(str)) {
                    upnpHeaders.add(str, add);
                }
            }
            streamResponseMessage.setHeaders(upnpHeaders);
            Object responseContentBytes = getResponseContentBytes();
            if (responseContentBytes != null && responseContentBytes.length > 0 && streamResponseMessage.isContentTypeMissingOrText()) {
                if (StreamClientImpl.log.isLoggable(Level.FINE)) {
                    StreamClientImpl.log.fine("Response contains textual entity body, converting then setting string on message");
                }
                try {
                    streamResponseMessage.setBodyCharacters(responseContentBytes);
                } catch (Throwable e) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Unsupported character encoding: ");
                    stringBuilder.append(e);
                    throw new RuntimeException(stringBuilder.toString(), e);
                }
            } else if (responseContentBytes != null && responseContentBytes.length > 0) {
                if (StreamClientImpl.log.isLoggable(Level.FINE)) {
                    StreamClientImpl.log.fine("Response contains binary entity body, setting bytes on message");
                }
                streamResponseMessage.setBody(BodyType.BYTES, responseContentBytes);
            } else if (StreamClientImpl.log.isLoggable(Level.FINE)) {
                StreamClientImpl.log.fine("Response did not contain entity body");
            }
            if (StreamClientImpl.log.isLoggable(Level.FINE)) {
                Logger access$0002 = StreamClientImpl.log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Response message complete: ");
                stringBuilder.append(streamResponseMessage);
                access$0002.fine(stringBuilder.toString());
            }
            return streamResponseMessage;
        }
    }

    protected boolean logExecutionException(Throwable th) {
        return false;
    }

    public StreamClientImpl(StreamClientConfigurationImpl streamClientConfigurationImpl) throws InitializationException {
        this.configuration = streamClientConfigurationImpl;
        log.info("Starting Jetty HttpClient...");
        this.client.setThreadPool(new ExecutorThreadPool(getConfiguration().getRequestExecutorService()) {
            protected void doStop() throws Exception {
            }
        });
        this.client.setTimeout((long) ((streamClientConfigurationImpl.getTimeoutSeconds() + 5) * 1000));
        this.client.setConnectTimeout((streamClientConfigurationImpl.getTimeoutSeconds() + 5) * 1000);
        this.client.setMaxRetries(streamClientConfigurationImpl.getRequestRetryCount());
        try {
            this.client.start();
        } catch (StreamClientConfigurationImpl streamClientConfigurationImpl2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Could not start Jetty HTTP client: ");
            stringBuilder.append(streamClientConfigurationImpl2);
            throw new InitializationException(stringBuilder.toString(), streamClientConfigurationImpl2);
        }
    }

    public StreamClientConfigurationImpl getConfiguration() {
        return this.configuration;
    }

    protected HttpContentExchange createRequest(StreamRequestMessage streamRequestMessage) {
        return new HttpContentExchange(getConfiguration(), this.client, streamRequestMessage);
    }

    protected Callable<StreamResponseMessage> createCallable(final StreamRequestMessage streamRequestMessage, final HttpContentExchange httpContentExchange) {
        return new Callable<StreamResponseMessage>() {
            public StreamResponseMessage call() throws Exception {
                Logger access$000;
                if (StreamClientImpl.log.isLoggable(Level.FINE)) {
                    Logger access$0002 = StreamClientImpl.log;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Sending HTTP request: ");
                    stringBuilder.append(streamRequestMessage);
                    access$0002.fine(stringBuilder.toString());
                }
                StreamClientImpl.this.client.send(httpContentExchange);
                int waitForDone = httpContentExchange.waitForDone();
                if (waitForDone == 7) {
                    try {
                        return httpContentExchange.createResponse();
                    } catch (Throwable th) {
                        access$000 = StreamClientImpl.log;
                        Level level = Level.WARNING;
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Error reading response: ");
                        stringBuilder2.append(streamRequestMessage);
                        access$000.log(level, stringBuilder2.toString(), Exceptions.unwrap(th));
                        return null;
                    }
                } else if (waitForDone == 11 || waitForDone == 9) {
                    return null;
                } else {
                    access$000 = StreamClientImpl.log;
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("Unhandled HTTP exchange status: ");
                    stringBuilder3.append(waitForDone);
                    access$000.warning(stringBuilder3.toString());
                    return null;
                }
            }
        };
    }

    protected void abort(HttpContentExchange httpContentExchange) {
        httpContentExchange.cancel();
    }

    public void stop() {
        try {
            this.client.stop();
        } catch (Exception e) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error stopping HTTP client: ");
            stringBuilder.append(e);
            logger.info(stringBuilder.toString());
        }
    }
}
