package org.fourthline.cling.transport.impl;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map.Entry;
import java.util.logging.Logger;
import org.fourthline.cling.model.message.StreamRequestMessage;
import org.fourthline.cling.model.message.StreamResponseMessage;
import org.fourthline.cling.model.message.UpnpHeaders;
import org.fourthline.cling.model.message.UpnpMessage;
import org.fourthline.cling.model.message.UpnpMessage.BodyType;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.message.header.UpnpHeader.Type;
import org.fourthline.cling.transport.spi.StreamClient;
import org.seamless.http.Headers;
import org.seamless.util.io.IO;

public class StreamClientImpl implements StreamClient {
    static final String HACK_STREAM_HANDLER_SYSTEM_PROPERTY = "hackStreamHandlerProperty";
    private static final Logger log = Logger.getLogger(StreamClient.class.getName());
    protected final StreamClientConfigurationImpl configuration;

    public void stop() {
    }

    public StreamClientImpl(org.fourthline.cling.transport.impl.StreamClientConfigurationImpl r4) throws org.fourthline.cling.transport.spi.InitializationException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r3.<init>();
        r3.configuration = r4;
        r0 = org.fourthline.cling.model.ModelUtil.ANDROID_EMULATOR;
        if (r0 != 0) goto L_0x0061;
    L_0x0009:
        r0 = org.fourthline.cling.model.ModelUtil.ANDROID_RUNTIME;
        if (r0 != 0) goto L_0x0061;
    L_0x000d:
        r0 = log;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Using persistent HTTP stream client connections: ";
        r1.append(r2);
        r2 = r4.isUsePersistentConnections();
        r1.append(r2);
        r1 = r1.toString();
        r0.fine(r1);
        r4 = r4.isUsePersistentConnections();
        r4 = java.lang.Boolean.toString(r4);
        r0 = "http.keepAlive";
        java.lang.System.setProperty(r0, r4);
        r4 = "hackStreamHandlerProperty";
        r0 = java.lang.System.getProperty(r4);
        if (r0 != 0) goto L_0x0060;
    L_0x003c:
        r0 = log;
        r1 = "Setting custom static URLStreamHandlerFactory to work around bad JDK defaults";
        r0.fine(r1);
        r0 = "org.fourthline.cling.transport.impl.FixedSunURLStreamHandler";	 Catch:{ all -> 0x0058 }
        r0 = java.lang.Class.forName(r0);	 Catch:{ all -> 0x0058 }
        r0 = r0.newInstance();	 Catch:{ all -> 0x0058 }
        r0 = (java.net.URLStreamHandlerFactory) r0;	 Catch:{ all -> 0x0058 }
        java.net.URL.setURLStreamHandlerFactory(r0);	 Catch:{ all -> 0x0058 }
        r0 = "alreadyWorkedAroundTheEvilJDK";
        java.lang.System.setProperty(r4, r0);
        goto L_0x0060;
    L_0x0058:
        r4 = new org.fourthline.cling.transport.spi.InitializationException;
        r0 = "Failed to set modified URLStreamHandlerFactory in this environment. Can't use bundled default client based on HTTPURLConnection, see manual.";
        r4.<init>(r0);
        throw r4;
    L_0x0060:
        return;
    L_0x0061:
        r4 = new org.fourthline.cling.transport.spi.InitializationException;
        r0 = "This client does not work on Android. The design of HttpURLConnection is broken, we can not add additional 'permitted' HTTP methods. Read the Cling manual.";
        r4.<init>(r0);
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.transport.impl.StreamClientImpl.<init>(org.fourthline.cling.transport.impl.StreamClientConfigurationImpl):void");
    }

    public StreamClientConfigurationImpl getConfiguration() {
        return this.configuration;
    }

    public org.fourthline.cling.model.message.StreamResponseMessage sendRequest(org.fourthline.cling.model.message.StreamRequestMessage r8) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxRuntimeException: Exception block dominator not found, method:org.fourthline.cling.transport.impl.StreamClientImpl.sendRequest(org.fourthline.cling.model.message.StreamRequestMessage):org.fourthline.cling.model.message.StreamResponseMessage. bs: [B:18:0x008d, B:42:0x0125]
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:86)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r7 = this;
        r0 = "HTTP request failed: ";
        r1 = r8.getOperation();
        r1 = (org.fourthline.cling.model.message.UpnpRequest) r1;
        r2 = log;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "Preparing HTTP request message with method '";
        r3.append(r4);
        r4 = r1.getHttpMethodName();
        r3.append(r4);
        r4 = "': ";
        r3.append(r4);
        r3.append(r8);
        r3 = r3.toString();
        r2.fine(r3);
        r2 = r1.getURI();
        r2 = org.seamless.util.URIUtil.toURL(r2);
        r3 = 0;
        r2 = r2.openConnection();	 Catch:{ ProtocolException -> 0x015a, IOException -> 0x00ad, Exception -> 0x008b, all -> 0x0087 }
        r2 = (java.net.HttpURLConnection) r2;	 Catch:{ ProtocolException -> 0x015a, IOException -> 0x00ad, Exception -> 0x008b, all -> 0x0087 }
        r1 = r1.getHttpMethodName();	 Catch:{ ProtocolException -> 0x0084, IOException -> 0x0082, Exception -> 0x0080 }
        r2.setRequestMethod(r1);	 Catch:{ ProtocolException -> 0x0084, IOException -> 0x0082, Exception -> 0x0080 }
        r1 = r7.configuration;	 Catch:{ ProtocolException -> 0x0084, IOException -> 0x0082, Exception -> 0x0080 }
        r1 = r1.getTimeoutSeconds();	 Catch:{ ProtocolException -> 0x0084, IOException -> 0x0082, Exception -> 0x0080 }
        r1 = r1 * 1000;	 Catch:{ ProtocolException -> 0x0084, IOException -> 0x0082, Exception -> 0x0080 }
        r2.setReadTimeout(r1);	 Catch:{ ProtocolException -> 0x0084, IOException -> 0x0082, Exception -> 0x0080 }
        r1 = r7.configuration;	 Catch:{ ProtocolException -> 0x0084, IOException -> 0x0082, Exception -> 0x0080 }
        r1 = r1.getTimeoutSeconds();	 Catch:{ ProtocolException -> 0x0084, IOException -> 0x0082, Exception -> 0x0080 }
        r1 = r1 * 1000;	 Catch:{ ProtocolException -> 0x0084, IOException -> 0x0082, Exception -> 0x0080 }
        r2.setConnectTimeout(r1);	 Catch:{ ProtocolException -> 0x0084, IOException -> 0x0082, Exception -> 0x0080 }
        r7.applyRequestProperties(r2, r8);	 Catch:{ ProtocolException -> 0x0084, IOException -> 0x0082, Exception -> 0x0080 }
        r7.applyRequestBody(r2, r8);	 Catch:{ ProtocolException -> 0x0084, IOException -> 0x0082, Exception -> 0x0080 }
        r1 = log;	 Catch:{ ProtocolException -> 0x0084, IOException -> 0x0082, Exception -> 0x0080 }
        r4 = new java.lang.StringBuilder;	 Catch:{ ProtocolException -> 0x0084, IOException -> 0x0082, Exception -> 0x0080 }
        r4.<init>();	 Catch:{ ProtocolException -> 0x0084, IOException -> 0x0082, Exception -> 0x0080 }
        r5 = "Sending HTTP request: ";	 Catch:{ ProtocolException -> 0x0084, IOException -> 0x0082, Exception -> 0x0080 }
        r4.append(r5);	 Catch:{ ProtocolException -> 0x0084, IOException -> 0x0082, Exception -> 0x0080 }
        r4.append(r8);	 Catch:{ ProtocolException -> 0x0084, IOException -> 0x0082, Exception -> 0x0080 }
        r4 = r4.toString();	 Catch:{ ProtocolException -> 0x0084, IOException -> 0x0082, Exception -> 0x0080 }
        r1.fine(r4);	 Catch:{ ProtocolException -> 0x0084, IOException -> 0x0082, Exception -> 0x0080 }
        r1 = r2.getInputStream();	 Catch:{ ProtocolException -> 0x0084, IOException -> 0x0082, Exception -> 0x0080 }
        r8 = r7.createResponse(r2, r1);	 Catch:{ ProtocolException -> 0x0084, IOException -> 0x0082, Exception -> 0x0080 }
        if (r2 == 0) goto L_0x007f;
    L_0x007c:
        r2.disconnect();
    L_0x007f:
        return r8;
    L_0x0080:
        r1 = move-exception;
        goto L_0x008d;
    L_0x0082:
        r1 = move-exception;
        goto L_0x00af;
    L_0x0084:
        r1 = move-exception;
        goto L_0x015c;
    L_0x0087:
        r8 = move-exception;
        r2 = r3;
        goto L_0x017d;
    L_0x008b:
        r1 = move-exception;
        r2 = r3;
    L_0x008d:
        r4 = log;	 Catch:{ all -> 0x017c }
        r5 = java.util.logging.Level.WARNING;	 Catch:{ all -> 0x017c }
        r6 = new java.lang.StringBuilder;	 Catch:{ all -> 0x017c }
        r6.<init>();	 Catch:{ all -> 0x017c }
        r6.append(r0);	 Catch:{ all -> 0x017c }
        r6.append(r8);	 Catch:{ all -> 0x017c }
        r8 = r6.toString();	 Catch:{ all -> 0x017c }
        r0 = org.seamless.util.Exceptions.unwrap(r1);	 Catch:{ all -> 0x017c }
        r4.log(r5, r8, r0);	 Catch:{ all -> 0x017c }
        if (r2 == 0) goto L_0x00ac;
    L_0x00a9:
        r2.disconnect();
    L_0x00ac:
        return r3;
    L_0x00ad:
        r1 = move-exception;
        r2 = r3;
    L_0x00af:
        if (r2 != 0) goto L_0x00d1;
    L_0x00b1:
        r4 = log;	 Catch:{ all -> 0x017c }
        r5 = java.util.logging.Level.WARNING;	 Catch:{ all -> 0x017c }
        r6 = new java.lang.StringBuilder;	 Catch:{ all -> 0x017c }
        r6.<init>();	 Catch:{ all -> 0x017c }
        r6.append(r0);	 Catch:{ all -> 0x017c }
        r6.append(r8);	 Catch:{ all -> 0x017c }
        r8 = r6.toString();	 Catch:{ all -> 0x017c }
        r0 = org.seamless.util.Exceptions.unwrap(r1);	 Catch:{ all -> 0x017c }
        r4.log(r5, r8, r0);	 Catch:{ all -> 0x017c }
        if (r2 == 0) goto L_0x00d0;
    L_0x00cd:
        r2.disconnect();
    L_0x00d0:
        return r3;
    L_0x00d1:
        r0 = r1 instanceof java.net.SocketTimeoutException;	 Catch:{ all -> 0x017c }
        if (r0 == 0) goto L_0x0101;	 Catch:{ all -> 0x017c }
    L_0x00d5:
        r0 = log;	 Catch:{ all -> 0x017c }
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x017c }
        r1.<init>();	 Catch:{ all -> 0x017c }
        r4 = "Timeout of ";	 Catch:{ all -> 0x017c }
        r1.append(r4);	 Catch:{ all -> 0x017c }
        r4 = r7.getConfiguration();	 Catch:{ all -> 0x017c }
        r4 = r4.getTimeoutSeconds();	 Catch:{ all -> 0x017c }
        r1.append(r4);	 Catch:{ all -> 0x017c }
        r4 = " seconds while waiting for HTTP request to complete, aborting: ";	 Catch:{ all -> 0x017c }
        r1.append(r4);	 Catch:{ all -> 0x017c }
        r1.append(r8);	 Catch:{ all -> 0x017c }
        r8 = r1.toString();	 Catch:{ all -> 0x017c }
        r0.info(r8);	 Catch:{ all -> 0x017c }
        if (r2 == 0) goto L_0x0100;
    L_0x00fd:
        r2.disconnect();
    L_0x0100:
        return r3;
    L_0x0101:
        r8 = log;	 Catch:{ all -> 0x017c }
        r0 = java.util.logging.Level.FINE;	 Catch:{ all -> 0x017c }
        r8 = r8.isLoggable(r0);	 Catch:{ all -> 0x017c }
        if (r8 == 0) goto L_0x0125;	 Catch:{ all -> 0x017c }
    L_0x010b:
        r8 = log;	 Catch:{ all -> 0x017c }
        r0 = new java.lang.StringBuilder;	 Catch:{ all -> 0x017c }
        r0.<init>();	 Catch:{ all -> 0x017c }
        r4 = "Exception occurred, trying to read the error stream: ";	 Catch:{ all -> 0x017c }
        r0.append(r4);	 Catch:{ all -> 0x017c }
        r1 = org.seamless.util.Exceptions.unwrap(r1);	 Catch:{ all -> 0x017c }
        r0.append(r1);	 Catch:{ all -> 0x017c }
        r0 = r0.toString();	 Catch:{ all -> 0x017c }
        r8.fine(r0);	 Catch:{ all -> 0x017c }
    L_0x0125:
        r8 = r2.getErrorStream();	 Catch:{ Exception -> 0x0133 }
        r8 = r7.createResponse(r2, r8);	 Catch:{ Exception -> 0x0133 }
        if (r2 == 0) goto L_0x0132;
    L_0x012f:
        r2.disconnect();
    L_0x0132:
        return r8;
    L_0x0133:
        r8 = move-exception;
        r0 = log;	 Catch:{ all -> 0x017c }
        r1 = java.util.logging.Level.FINE;	 Catch:{ all -> 0x017c }
        r0 = r0.isLoggable(r1);	 Catch:{ all -> 0x017c }
        if (r0 == 0) goto L_0x0154;	 Catch:{ all -> 0x017c }
    L_0x013e:
        r0 = log;	 Catch:{ all -> 0x017c }
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x017c }
        r1.<init>();	 Catch:{ all -> 0x017c }
        r4 = "Could not read error stream: ";	 Catch:{ all -> 0x017c }
        r1.append(r4);	 Catch:{ all -> 0x017c }
        r1.append(r8);	 Catch:{ all -> 0x017c }
        r8 = r1.toString();	 Catch:{ all -> 0x017c }
        r0.fine(r8);	 Catch:{ all -> 0x017c }
    L_0x0154:
        if (r2 == 0) goto L_0x0159;
    L_0x0156:
        r2.disconnect();
    L_0x0159:
        return r3;
    L_0x015a:
        r1 = move-exception;
        r2 = r3;
    L_0x015c:
        r4 = log;	 Catch:{ all -> 0x017c }
        r5 = java.util.logging.Level.WARNING;	 Catch:{ all -> 0x017c }
        r6 = new java.lang.StringBuilder;	 Catch:{ all -> 0x017c }
        r6.<init>();	 Catch:{ all -> 0x017c }
        r6.append(r0);	 Catch:{ all -> 0x017c }
        r6.append(r8);	 Catch:{ all -> 0x017c }
        r8 = r6.toString();	 Catch:{ all -> 0x017c }
        r0 = org.seamless.util.Exceptions.unwrap(r1);	 Catch:{ all -> 0x017c }
        r4.log(r5, r8, r0);	 Catch:{ all -> 0x017c }
        if (r2 == 0) goto L_0x017b;
    L_0x0178:
        r2.disconnect();
    L_0x017b:
        return r3;
    L_0x017c:
        r8 = move-exception;
    L_0x017d:
        if (r2 == 0) goto L_0x0182;
    L_0x017f:
        r2.disconnect();
    L_0x0182:
        throw r8;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.transport.impl.StreamClientImpl.sendRequest(org.fourthline.cling.model.message.StreamRequestMessage):org.fourthline.cling.model.message.StreamResponseMessage");
    }

    protected void applyRequestProperties(HttpURLConnection httpURLConnection, StreamRequestMessage streamRequestMessage) {
        httpURLConnection.setInstanceFollowRedirects(false);
        if (!streamRequestMessage.getHeaders().containsKey(Type.USER_AGENT)) {
            httpURLConnection.setRequestProperty(Type.USER_AGENT.getHttpName(), getConfiguration().getUserAgentValue(streamRequestMessage.getUdaMajorVersion(), streamRequestMessage.getUdaMinorVersion()));
        }
        applyHeaders(httpURLConnection, streamRequestMessage.getHeaders());
    }

    protected void applyHeaders(HttpURLConnection httpURLConnection, Headers headers) {
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Writing headers on HttpURLConnection: ");
        stringBuilder.append(headers.size());
        logger.fine(stringBuilder.toString());
        for (Entry entry : headers.entrySet()) {
            for (String str : (List) entry.getValue()) {
                String str2 = (String) entry.getKey();
                Logger logger2 = log;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Setting header '");
                stringBuilder2.append(str2);
                stringBuilder2.append("': ");
                stringBuilder2.append(str);
                logger2.fine(stringBuilder2.toString());
                httpURLConnection.setRequestProperty(str2, str);
            }
        }
    }

    protected void applyRequestBody(HttpURLConnection httpURLConnection, StreamRequestMessage streamRequestMessage) throws IOException {
        if (streamRequestMessage.hasBody()) {
            httpURLConnection.setDoOutput(true);
            if (streamRequestMessage.getBodyType().equals(BodyType.STRING)) {
                IO.writeUTF8(httpURLConnection.getOutputStream(), streamRequestMessage.getBodyString());
            } else if (streamRequestMessage.getBodyType().equals(BodyType.BYTES)) {
                IO.writeBytes(httpURLConnection.getOutputStream(), streamRequestMessage.getBodyBytes());
            }
            httpURLConnection.getOutputStream().flush();
            return;
        }
        httpURLConnection.setDoOutput(null);
    }

    protected StreamResponseMessage createResponse(HttpURLConnection httpURLConnection, InputStream inputStream) throws Exception {
        Object obj = null;
        if (httpURLConnection.getResponseCode() == -1) {
            inputStream = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Received an invalid HTTP response: ");
            stringBuilder.append(httpURLConnection.getURL());
            inputStream.warning(stringBuilder.toString());
            log.warning("Is your Cling-based server sending connection heartbeats with RemoteClientInfo#isRequestCancelled? This client can't handle heartbeats, read the manual.");
            return null;
        }
        UpnpResponse upnpResponse = new UpnpResponse(httpURLConnection.getResponseCode(), httpURLConnection.getResponseMessage());
        Logger logger = log;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Received response: ");
        stringBuilder2.append(upnpResponse);
        logger.fine(stringBuilder2.toString());
        UpnpMessage streamResponseMessage = new StreamResponseMessage(upnpResponse);
        streamResponseMessage.setHeaders(new UpnpHeaders(httpURLConnection.getHeaderFields()));
        if (inputStream != null) {
            try {
                obj = IO.readBytes(inputStream);
            } catch (Throwable th) {
                if (inputStream != null) {
                    inputStream.close();
                }
            }
        }
        if (inputStream != null) {
            inputStream.close();
        }
        if (obj != null && obj.length > null && streamResponseMessage.isContentTypeMissingOrText() != null) {
            log.fine("Response contains textual entity body, converting then setting string on message");
            streamResponseMessage.setBodyCharacters(obj);
        } else if (obj == null || obj.length <= null) {
            log.fine("Response did not contain entity body");
        } else {
            log.fine("Response contains binary entity body, setting bytes on message");
            streamResponseMessage.setBody(BodyType.BYTES, obj);
        }
        httpURLConnection = log;
        inputStream = new StringBuilder();
        inputStream.append("Response message complete: ");
        inputStream.append(streamResponseMessage);
        httpURLConnection.fine(inputStream.toString());
        return streamResponseMessage;
    }
}
