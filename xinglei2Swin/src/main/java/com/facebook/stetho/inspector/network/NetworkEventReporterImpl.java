package com.facebook.stetho.inspector.network;

import android.os.SystemClock;
import com.amazonaws.services.s3.util.Mimetypes;
import com.facebook.stetho.common.Utf8Charset;
import com.facebook.stetho.inspector.console.CLog;
import com.facebook.stetho.inspector.helper.ChromePeerManager;
import com.facebook.stetho.inspector.protocol.module.Console.CallFrame;
import com.facebook.stetho.inspector.protocol.module.Console.MessageLevel;
import com.facebook.stetho.inspector.protocol.module.Console.MessageSource;
import com.facebook.stetho.inspector.protocol.module.Network.DataReceivedParams;
import com.facebook.stetho.inspector.protocol.module.Network.Initiator;
import com.facebook.stetho.inspector.protocol.module.Network.InitiatorType;
import com.facebook.stetho.inspector.protocol.module.Network.LoadingFailedParams;
import com.facebook.stetho.inspector.protocol.module.Network.LoadingFinishedParams;
import com.facebook.stetho.inspector.protocol.module.Network.Request;
import com.facebook.stetho.inspector.protocol.module.Network.RequestWillBeSentParams;
import com.facebook.stetho.inspector.protocol.module.Network.Response;
import com.facebook.stetho.inspector.protocol.module.Network.ResponseReceivedParams;
import com.facebook.stetho.inspector.protocol.module.Network.WebSocketClosedParams;
import com.facebook.stetho.inspector.protocol.module.Network.WebSocketCreatedParams;
import com.facebook.stetho.inspector.protocol.module.Network.WebSocketFrame;
import com.facebook.stetho.inspector.protocol.module.Network.WebSocketFrameErrorParams;
import com.facebook.stetho.inspector.protocol.module.Network.WebSocketFrameReceivedParams;
import com.facebook.stetho.inspector.protocol.module.Network.WebSocketFrameSentParams;
import com.facebook.stetho.inspector.protocol.module.Network.WebSocketHandshakeResponseReceivedParams;
import com.facebook.stetho.inspector.protocol.module.Network.WebSocketRequest;
import com.facebook.stetho.inspector.protocol.module.Network.WebSocketResponse;
import com.facebook.stetho.inspector.protocol.module.Network.WebSocketWillSendHandshakeRequestParams;
import com.facebook.stetho.inspector.protocol.module.Page.ResourceType;
import com.seven.movie.common.utils.IOUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.json.JSONObject;

public class NetworkEventReporterImpl implements NetworkEventReporter {
    private static NetworkEventReporter sInstance;
    private final AtomicInteger mNextRequestId = new AtomicInteger(0);
    @Nullable
    private ResourceTypeHelper mResourceTypeHelper;

    private NetworkEventReporterImpl() {
    }

    public static synchronized NetworkEventReporter get() {
        NetworkEventReporter networkEventReporter;
        synchronized (NetworkEventReporterImpl.class) {
            if (sInstance == null) {
                sInstance = new NetworkEventReporterImpl();
            }
            networkEventReporter = sInstance;
        }
        return networkEventReporter;
    }

    public boolean isEnabled() {
        return getPeerManagerIfEnabled() != null;
    }

    @Nullable
    private NetworkPeerManager getPeerManagerIfEnabled() {
        ChromePeerManager instanceOrNull = NetworkPeerManager.getInstanceOrNull();
        return (instanceOrNull == null || !instanceOrNull.hasRegisteredPeers()) ? null : instanceOrNull;
    }

    public void requestWillBeSent(NetworkEventReporter$InspectorRequest networkEventReporter$InspectorRequest) {
        ChromePeerManager peerManagerIfEnabled = getPeerManagerIfEnabled();
        if (peerManagerIfEnabled != null) {
            Request request = new Request();
            request.url = networkEventReporter$InspectorRequest.url();
            request.method = networkEventReporter$InspectorRequest.method();
            request.headers = formatHeadersAsJSON(networkEventReporter$InspectorRequest);
            request.postData = readBodyAsString(peerManagerIfEnabled, networkEventReporter$InspectorRequest);
            String friendlyName = networkEventReporter$InspectorRequest.friendlyName();
            Integer friendlyNameExtra = networkEventReporter$InspectorRequest.friendlyNameExtra();
            Initiator initiator = new Initiator();
            initiator.type = InitiatorType.SCRIPT;
            initiator.stackTrace = new ArrayList();
            initiator.stackTrace.add(new CallFrame(friendlyName, friendlyName, friendlyNameExtra != null ? friendlyNameExtra.intValue() : 0, 0));
            RequestWillBeSentParams requestWillBeSentParams = new RequestWillBeSentParams();
            requestWillBeSentParams.requestId = networkEventReporter$InspectorRequest.id();
            String str = "1";
            requestWillBeSentParams.frameId = str;
            requestWillBeSentParams.loaderId = str;
            requestWillBeSentParams.documentURL = networkEventReporter$InspectorRequest.url();
            requestWillBeSentParams.request = request;
            double stethoNow = (double) stethoNow();
            Double.isNaN(stethoNow);
            requestWillBeSentParams.timestamp = stethoNow / 1000.0d;
            requestWillBeSentParams.initiator = initiator;
            requestWillBeSentParams.redirectResponse = null;
            requestWillBeSentParams.type = ResourceType.OTHER;
            peerManagerIfEnabled.sendNotificationToPeers("Network.requestWillBeSent", requestWillBeSentParams);
        }
    }

    @Nullable
    private static String readBodyAsString(NetworkPeerManager networkPeerManager, NetworkEventReporter$InspectorRequest networkEventReporter$InspectorRequest) {
        MessageLevel messageLevel;
        MessageSource messageSource;
        StringBuilder stringBuilder;
        try {
            networkEventReporter$InspectorRequest = networkEventReporter$InspectorRequest.body();
            if (networkEventReporter$InspectorRequest != null) {
                return new String(networkEventReporter$InspectorRequest, Utf8Charset.INSTANCE);
            }
        } catch (IOException e) {
            networkEventReporter$InspectorRequest = e;
            messageLevel = MessageLevel.WARNING;
            messageSource = MessageSource.NETWORK;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Could not reproduce POST body: ");
            stringBuilder.append(networkEventReporter$InspectorRequest);
            CLog.writeToConsole(networkPeerManager, messageLevel, messageSource, stringBuilder.toString());
            return null;
        } catch (OutOfMemoryError e2) {
            networkEventReporter$InspectorRequest = e2;
            messageLevel = MessageLevel.WARNING;
            messageSource = MessageSource.NETWORK;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Could not reproduce POST body: ");
            stringBuilder.append(networkEventReporter$InspectorRequest);
            CLog.writeToConsole(networkPeerManager, messageLevel, messageSource, stringBuilder.toString());
            return null;
        }
        return null;
    }

    public void responseHeadersReceived(NetworkEventReporter$InspectorResponse networkEventReporter$InspectorResponse) {
        ChromePeerManager peerManagerIfEnabled = getPeerManagerIfEnabled();
        if (peerManagerIfEnabled != null) {
            Response response = new Response();
            response.url = networkEventReporter$InspectorResponse.url();
            response.status = networkEventReporter$InspectorResponse.statusCode();
            response.statusText = networkEventReporter$InspectorResponse.reasonPhrase();
            response.headers = formatHeadersAsJSON(networkEventReporter$InspectorResponse);
            String contentType = getContentType(networkEventReporter$InspectorResponse);
            response.mimeType = contentType != null ? getResourceTypeHelper().stripContentExtras(contentType) : Mimetypes.MIMETYPE_OCTET_STREAM;
            response.connectionReused = networkEventReporter$InspectorResponse.connectionReused();
            response.connectionId = networkEventReporter$InspectorResponse.connectionId();
            response.fromDiskCache = Boolean.valueOf(networkEventReporter$InspectorResponse.fromDiskCache());
            ResponseReceivedParams responseReceivedParams = new ResponseReceivedParams();
            responseReceivedParams.requestId = networkEventReporter$InspectorResponse.requestId();
            String str = "1";
            responseReceivedParams.frameId = str;
            responseReceivedParams.loaderId = str;
            double stethoNow = (double) stethoNow();
            Double.isNaN(stethoNow);
            responseReceivedParams.timestamp = stethoNow / 1000.0d;
            responseReceivedParams.response = response;
            responseReceivedParams.type = determineResourceType(initAsyncPrettyPrinterForResponse(networkEventReporter$InspectorResponse, peerManagerIfEnabled), contentType, getResourceTypeHelper());
            peerManagerIfEnabled.sendNotificationToPeers("Network.responseReceived", responseReceivedParams);
        }
    }

    @Nullable
    private static AsyncPrettyPrinter initAsyncPrettyPrinterForResponse(NetworkEventReporter$InspectorResponse networkEventReporter$InspectorResponse, NetworkPeerManager networkPeerManager) {
        AsyncPrettyPrinter createPrettyPrinterForResponse = createPrettyPrinterForResponse(networkEventReporter$InspectorResponse, networkPeerManager.getAsyncPrettyPrinterRegistry());
        if (createPrettyPrinterForResponse != null) {
            networkPeerManager.getResponseBodyFileManager().associateAsyncPrettyPrinterWithId(networkEventReporter$InspectorResponse.requestId(), createPrettyPrinterForResponse);
        }
        return createPrettyPrinterForResponse;
    }

    private static ResourceType determineResourceType(AsyncPrettyPrinter asyncPrettyPrinter, String str, ResourceTypeHelper resourceTypeHelper) {
        if (asyncPrettyPrinter != null) {
            return asyncPrettyPrinter.getPrettifiedType().getResourceType();
        }
        return str != null ? resourceTypeHelper.determineResourceType(str) : ResourceType.OTHER;
    }

    @Nullable
    static AsyncPrettyPrinter createPrettyPrinterForResponse(NetworkEventReporter$InspectorResponse networkEventReporter$InspectorResponse, @Nullable AsyncPrettyPrinterRegistry asyncPrettyPrinterRegistry) {
        if (asyncPrettyPrinterRegistry != null) {
            int headerCount = networkEventReporter$InspectorResponse.headerCount();
            for (int i = 0; i < headerCount; i++) {
                AsyncPrettyPrinterFactory lookup = asyncPrettyPrinterRegistry.lookup(networkEventReporter$InspectorResponse.headerName(i));
                if (lookup != null) {
                    return lookup.getInstance(networkEventReporter$InspectorResponse.headerName(i), networkEventReporter$InspectorResponse.headerValue(i));
                }
            }
        }
        return null;
    }

    public java.io.InputStream interpretResponseStream(java.lang.String r8, @javax.annotation.Nullable java.lang.String r9, @javax.annotation.Nullable java.lang.String r10, @javax.annotation.Nullable java.io.InputStream r11, com.facebook.stetho.inspector.network.ResponseHandler r12) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r6 = r7.getPeerManagerIfEnabled();
        if (r6 == 0) goto L_0x0049;
    L_0x0006:
        r0 = 0;
        if (r11 != 0) goto L_0x000d;
    L_0x0009:
        r12.onEOF();
        return r0;
    L_0x000d:
        if (r9 == 0) goto L_0x0017;
    L_0x000f:
        r0 = r7.getResourceTypeHelper();
        r0 = r0.determineResourceType(r9);
    L_0x0017:
        r9 = 0;
        if (r0 == 0) goto L_0x001f;
    L_0x001a:
        r1 = com.facebook.stetho.inspector.protocol.module.Page.ResourceType.IMAGE;
        if (r0 != r1) goto L_0x001f;
    L_0x001e:
        r9 = 1;
    L_0x001f:
        r0 = r6.getResponseBodyFileManager();	 Catch:{ IOException -> 0x0031 }
        r3 = r0.openResponseBodyFile(r8, r9);	 Catch:{ IOException -> 0x0031 }
        r0 = r6;	 Catch:{ IOException -> 0x0031 }
        r1 = r8;	 Catch:{ IOException -> 0x0031 }
        r2 = r11;	 Catch:{ IOException -> 0x0031 }
        r4 = r10;	 Catch:{ IOException -> 0x0031 }
        r5 = r12;	 Catch:{ IOException -> 0x0031 }
        r8 = com.facebook.stetho.inspector.network.DecompressionHelper.teeInputWithDecompression(r0, r1, r2, r3, r4, r5);	 Catch:{ IOException -> 0x0031 }
        return r8;
    L_0x0031:
        r9 = com.facebook.stetho.inspector.protocol.module.Console.MessageLevel.ERROR;
        r10 = com.facebook.stetho.inspector.protocol.module.Console.MessageSource.NETWORK;
        r12 = new java.lang.StringBuilder;
        r12.<init>();
        r0 = "Error writing response body data for request #";
        r12.append(r0);
        r12.append(r8);
        r8 = r12.toString();
        com.facebook.stetho.inspector.console.CLog.writeToConsole(r6, r9, r10, r8);
    L_0x0049:
        return r11;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.stetho.inspector.network.NetworkEventReporterImpl.interpretResponseStream(java.lang.String, java.lang.String, java.lang.String, java.io.InputStream, com.facebook.stetho.inspector.network.ResponseHandler):java.io.InputStream");
    }

    public void httpExchangeFailed(String str, String str2) {
        loadingFailed(str, str2);
    }

    public void responseReadFinished(String str) {
        loadingFinished(str);
    }

    private void loadingFinished(String str) {
        ChromePeerManager peerManagerIfEnabled = getPeerManagerIfEnabled();
        if (peerManagerIfEnabled != null) {
            LoadingFinishedParams loadingFinishedParams = new LoadingFinishedParams();
            loadingFinishedParams.requestId = str;
            double stethoNow = (double) stethoNow();
            Double.isNaN(stethoNow);
            loadingFinishedParams.timestamp = stethoNow / 1000.0d;
            peerManagerIfEnabled.sendNotificationToPeers("Network.loadingFinished", loadingFinishedParams);
        }
    }

    public void responseReadFailed(String str, String str2) {
        loadingFailed(str, str2);
    }

    private void loadingFailed(String str, String str2) {
        ChromePeerManager peerManagerIfEnabled = getPeerManagerIfEnabled();
        if (peerManagerIfEnabled != null) {
            LoadingFailedParams loadingFailedParams = new LoadingFailedParams();
            loadingFailedParams.requestId = str;
            double stethoNow = (double) stethoNow();
            Double.isNaN(stethoNow);
            loadingFailedParams.timestamp = stethoNow / 1000.0d;
            loadingFailedParams.errorText = str2;
            loadingFailedParams.type = ResourceType.OTHER;
            peerManagerIfEnabled.sendNotificationToPeers("Network.loadingFailed", loadingFailedParams);
        }
    }

    public void dataSent(String str, int i, int i2) {
        dataReceived(str, i, i2);
    }

    public void dataReceived(String str, int i, int i2) {
        ChromePeerManager peerManagerIfEnabled = getPeerManagerIfEnabled();
        if (peerManagerIfEnabled != null) {
            DataReceivedParams dataReceivedParams = new DataReceivedParams();
            dataReceivedParams.requestId = str;
            double stethoNow = (double) stethoNow();
            Double.isNaN(stethoNow);
            dataReceivedParams.timestamp = stethoNow / 1000.0d;
            dataReceivedParams.dataLength = i;
            dataReceivedParams.encodedDataLength = i2;
            peerManagerIfEnabled.sendNotificationToPeers("Network.dataReceived", dataReceivedParams);
        }
    }

    public String nextRequestId() {
        return String.valueOf(this.mNextRequestId.getAndIncrement());
    }

    @Nullable
    private String getContentType(NetworkEventReporter$InspectorHeaders networkEventReporter$InspectorHeaders) {
        return networkEventReporter$InspectorHeaders.firstHeaderValue("Content-Type");
    }

    public void webSocketCreated(String str, String str2) {
        ChromePeerManager peerManagerIfEnabled = getPeerManagerIfEnabled();
        if (peerManagerIfEnabled != null) {
            WebSocketCreatedParams webSocketCreatedParams = new WebSocketCreatedParams();
            webSocketCreatedParams.requestId = str;
            webSocketCreatedParams.url = str2;
            peerManagerIfEnabled.sendNotificationToPeers("Network.webSocketCreated", webSocketCreatedParams);
        }
    }

    public void webSocketClosed(String str) {
        ChromePeerManager peerManagerIfEnabled = getPeerManagerIfEnabled();
        if (peerManagerIfEnabled != null) {
            WebSocketClosedParams webSocketClosedParams = new WebSocketClosedParams();
            webSocketClosedParams.requestId = str;
            double stethoNow = (double) stethoNow();
            Double.isNaN(stethoNow);
            webSocketClosedParams.timestamp = stethoNow / 1000.0d;
            peerManagerIfEnabled.sendNotificationToPeers("Network.webSocketClosed", webSocketClosedParams);
        }
    }

    public void webSocketWillSendHandshakeRequest(NetworkEventReporter$InspectorWebSocketRequest networkEventReporter$InspectorWebSocketRequest) {
        ChromePeerManager peerManagerIfEnabled = getPeerManagerIfEnabled();
        if (peerManagerIfEnabled != null) {
            WebSocketWillSendHandshakeRequestParams webSocketWillSendHandshakeRequestParams = new WebSocketWillSendHandshakeRequestParams();
            webSocketWillSendHandshakeRequestParams.requestId = networkEventReporter$InspectorWebSocketRequest.id();
            double stethoNow = (double) stethoNow();
            Double.isNaN(stethoNow);
            webSocketWillSendHandshakeRequestParams.timestamp = stethoNow / 1000.0d;
            stethoNow = (double) System.currentTimeMillis();
            Double.isNaN(stethoNow);
            webSocketWillSendHandshakeRequestParams.wallTime = stethoNow / 1000.0d;
            WebSocketRequest webSocketRequest = new WebSocketRequest();
            webSocketRequest.headers = formatHeadersAsJSON(networkEventReporter$InspectorWebSocketRequest);
            webSocketWillSendHandshakeRequestParams.request = webSocketRequest;
            peerManagerIfEnabled.sendNotificationToPeers("Network.webSocketWillSendHandshakeRequest", webSocketWillSendHandshakeRequestParams);
        }
    }

    public void webSocketHandshakeResponseReceived(NetworkEventReporter$InspectorWebSocketResponse networkEventReporter$InspectorWebSocketResponse) {
        ChromePeerManager peerManagerIfEnabled = getPeerManagerIfEnabled();
        if (peerManagerIfEnabled != null) {
            WebSocketHandshakeResponseReceivedParams webSocketHandshakeResponseReceivedParams = new WebSocketHandshakeResponseReceivedParams();
            webSocketHandshakeResponseReceivedParams.requestId = networkEventReporter$InspectorWebSocketResponse.requestId();
            double stethoNow = (double) stethoNow();
            Double.isNaN(stethoNow);
            webSocketHandshakeResponseReceivedParams.timestamp = stethoNow / 1000.0d;
            WebSocketResponse webSocketResponse = new WebSocketResponse();
            webSocketResponse.headers = formatHeadersAsJSON(networkEventReporter$InspectorWebSocketResponse);
            webSocketResponse.headersText = null;
            if (networkEventReporter$InspectorWebSocketResponse.requestHeaders() != null) {
                webSocketResponse.requestHeaders = formatHeadersAsJSON(networkEventReporter$InspectorWebSocketResponse.requestHeaders());
                webSocketResponse.requestHeadersText = null;
            }
            webSocketResponse.status = networkEventReporter$InspectorWebSocketResponse.statusCode();
            webSocketResponse.statusText = networkEventReporter$InspectorWebSocketResponse.reasonPhrase();
            webSocketHandshakeResponseReceivedParams.response = webSocketResponse;
            peerManagerIfEnabled.sendNotificationToPeers("Network.webSocketHandshakeResponseReceived", webSocketHandshakeResponseReceivedParams);
        }
    }

    public void webSocketFrameSent(NetworkEventReporter$InspectorWebSocketFrame networkEventReporter$InspectorWebSocketFrame) {
        ChromePeerManager peerManagerIfEnabled = getPeerManagerIfEnabled();
        if (peerManagerIfEnabled != null) {
            WebSocketFrameSentParams webSocketFrameSentParams = new WebSocketFrameSentParams();
            webSocketFrameSentParams.requestId = networkEventReporter$InspectorWebSocketFrame.requestId();
            double stethoNow = (double) stethoNow();
            Double.isNaN(stethoNow);
            webSocketFrameSentParams.timestamp = stethoNow / 1000.0d;
            webSocketFrameSentParams.response = convertFrame(networkEventReporter$InspectorWebSocketFrame);
            peerManagerIfEnabled.sendNotificationToPeers("Network.webSocketFrameSent", webSocketFrameSentParams);
        }
    }

    public void webSocketFrameReceived(NetworkEventReporter$InspectorWebSocketFrame networkEventReporter$InspectorWebSocketFrame) {
        ChromePeerManager peerManagerIfEnabled = getPeerManagerIfEnabled();
        if (peerManagerIfEnabled != null) {
            WebSocketFrameReceivedParams webSocketFrameReceivedParams = new WebSocketFrameReceivedParams();
            webSocketFrameReceivedParams.requestId = networkEventReporter$InspectorWebSocketFrame.requestId();
            double stethoNow = (double) stethoNow();
            Double.isNaN(stethoNow);
            webSocketFrameReceivedParams.timestamp = stethoNow / 1000.0d;
            webSocketFrameReceivedParams.response = convertFrame(networkEventReporter$InspectorWebSocketFrame);
            peerManagerIfEnabled.sendNotificationToPeers("Network.webSocketFrameReceived", webSocketFrameReceivedParams);
        }
    }

    private static WebSocketFrame convertFrame(NetworkEventReporter$InspectorWebSocketFrame networkEventReporter$InspectorWebSocketFrame) {
        WebSocketFrame webSocketFrame = new WebSocketFrame();
        webSocketFrame.opcode = networkEventReporter$InspectorWebSocketFrame.opcode();
        webSocketFrame.mask = networkEventReporter$InspectorWebSocketFrame.mask();
        webSocketFrame.payloadData = networkEventReporter$InspectorWebSocketFrame.payloadData();
        return webSocketFrame;
    }

    public void webSocketFrameError(String str, String str2) {
        ChromePeerManager peerManagerIfEnabled = getPeerManagerIfEnabled();
        if (peerManagerIfEnabled != null) {
            WebSocketFrameErrorParams webSocketFrameErrorParams = new WebSocketFrameErrorParams();
            webSocketFrameErrorParams.requestId = str;
            double stethoNow = (double) stethoNow();
            Double.isNaN(stethoNow);
            webSocketFrameErrorParams.timestamp = stethoNow / 1000.0d;
            webSocketFrameErrorParams.errorMessage = str2;
            peerManagerIfEnabled.sendNotificationToPeers("Network.webSocketFrameError", webSocketFrameErrorParams);
        }
    }

    private static JSONObject formatHeadersAsJSON(NetworkEventReporter$InspectorHeaders networkEventReporter$InspectorHeaders) {
        JSONObject jSONObject = new JSONObject();
        int i = 0;
        while (i < networkEventReporter$InspectorHeaders.headerCount()) {
            String headerName = networkEventReporter$InspectorHeaders.headerName(i);
            String headerValue = networkEventReporter$InspectorHeaders.headerValue(i);
            try {
                if (jSONObject.has(headerName)) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(jSONObject.getString(headerName));
                    stringBuilder.append(IOUtils.LINE_SEPARATOR_UNIX);
                    stringBuilder.append(headerValue);
                    jSONObject.put(headerName, stringBuilder.toString());
                } else {
                    jSONObject.put(headerName, headerValue);
                }
                i++;
            } catch (NetworkEventReporter$InspectorHeaders networkEventReporter$InspectorHeaders2) {
                throw new RuntimeException(networkEventReporter$InspectorHeaders2);
            }
        }
        return jSONObject;
    }

    @Nonnull
    private ResourceTypeHelper getResourceTypeHelper() {
        if (this.mResourceTypeHelper == null) {
            this.mResourceTypeHelper = new ResourceTypeHelper();
        }
        return this.mResourceTypeHelper;
    }

    private static long stethoNow() {
        return SystemClock.elapsedRealtime();
    }
}
