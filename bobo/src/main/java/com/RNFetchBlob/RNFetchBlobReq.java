package com.RNFetchBlob;

import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.v4.app.NotificationCompat;
import android.util.Base64;
import com.RNFetchBlob.Response.RNFetchBlobDefaultResp;
import com.RNFetchBlob.Response.RNFetchBlobFileResp;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferService;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.amazonaws.services.s3.util.Mimetypes;
import com.facebook.common.logging.FLog;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.gcm.Task;
import com.liulishuo.okdownload.core.Util;
import com.tomato.ijk.media.player.misc.IMediaFormat;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Call;
import okhttp3.ConnectionPool;
import okhttp3.ConnectionSpec;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.TlsVersion;

public class RNFetchBlobReq extends BroadcastReceiver implements Runnable {
    public static HashMap<String, Long> androidDownloadManagerTaskTable = new HashMap<>();
    static ConnectionPool pool = new ConnectionPool();
    static HashMap<String, RNFetchBlobProgressConfig> progressReport = new HashMap<>();
    public static HashMap<String, Call> taskTable = new HashMap<>();
    static HashMap<String, RNFetchBlobProgressConfig> uploadProgressReport = new HashMap<>();
    Callback callback;
    OkHttpClient client;
    long contentLength;
    String destPath;
    long downloadManagerId;
    ReadableMap headers;
    String method;
    RNFetchBlobConfig options;
    String rawRequestBody;
    ReadableArray rawRequestBodyArray;
    ArrayList<String> redirects = new ArrayList<>();
    RNFetchBlobBody requestBody;
    RequestType requestType;
    WritableMap respInfo;
    ResponseFormat responseFormat = ResponseFormat.Auto;
    ResponseType responseType;
    String taskId;
    boolean timeout = false;
    String url;

    /* access modifiers changed from: package-private */
    public enum RequestType {
        Form,
        SingleFile,
        AsIs,
        WithoutBody,
        Others
    }

    /* access modifiers changed from: package-private */
    public enum ResponseFormat {
        Auto,
        UTF8,
        BASE64
    }

    /* access modifiers changed from: package-private */
    public enum ResponseType {
        KeepInMemory,
        FileStorage
    }

    public RNFetchBlobReq(ReadableMap readableMap, String str, String str2, String str3, ReadableMap readableMap2, String str4, ReadableArray readableArray, OkHttpClient okHttpClient, Callback callback2) {
        this.method = str2.toUpperCase();
        this.options = new RNFetchBlobConfig(readableMap);
        this.taskId = str;
        this.url = str3;
        this.headers = readableMap2;
        this.callback = callback2;
        this.rawRequestBody = str4;
        this.rawRequestBodyArray = readableArray;
        this.client = okHttpClient;
        if (this.options.fileCache.booleanValue() || this.options.path != null) {
            this.responseType = ResponseType.FileStorage;
        } else {
            this.responseType = ResponseType.KeepInMemory;
        }
        if (str4 != null) {
            this.requestType = RequestType.SingleFile;
        } else if (readableArray != null) {
            this.requestType = RequestType.Form;
        } else {
            this.requestType = RequestType.WithoutBody;
        }
    }

    public static void cancelTask(String str) {
        if (taskTable.containsKey(str)) {
            taskTable.get(str).cancel();
            taskTable.remove(str);
        }
        if (androidDownloadManagerTaskTable.containsKey(str)) {
            ((DownloadManager) RNFetchBlob.RCTContext.getApplicationContext().getSystemService("download")).remove(androidDownloadManagerTaskTable.get(str).longValue());
        }
    }

    public void run() {
        String str;
        OkHttpClient.Builder builder;
        if (this.options.addAndroidDownloads == null || !this.options.addAndroidDownloads.hasKey("useDownloadManager") || !this.options.addAndroidDownloads.getBoolean("useDownloadManager")) {
            String str2 = this.taskId;
            if (this.options.appendExt.isEmpty()) {
                str = "";
            } else {
                str = "." + this.options.appendExt;
            }
            if (this.options.key != null) {
                str2 = RNFetchBlobUtils.getMD5(this.options.key);
                if (str2 == null) {
                    str2 = this.taskId;
                }
                File file = new File(RNFetchBlobFS.getTmpPath(str2) + str);
                if (file.exists()) {
                    this.callback.invoke(null, RNFetchBlobConst.RNFB_RESPONSE_PATH, file.getAbsolutePath());
                    return;
                }
            }
            if (this.options.path != null) {
                this.destPath = this.options.path;
            } else if (this.options.fileCache.booleanValue()) {
                this.destPath = RNFetchBlobFS.getTmpPath(str2) + str;
            }
            try {
                if (this.options.trusty.booleanValue()) {
                    builder = RNFetchBlobUtils.getUnsafeOkHttpClient(this.client);
                } else {
                    builder = this.client.newBuilder();
                }
                Request.Builder builder2 = new Request.Builder();
                try {
                    builder2.url(new URL(this.url));
                } catch (MalformedURLException e) {
                    e.printStackTrace();
                }
                HashMap<String, String> hashMap = new HashMap<>();
                if (this.headers != null) {
                    ReadableMapKeySetIterator keySetIterator = this.headers.keySetIterator();
                    while (keySetIterator.hasNextKey()) {
                        String nextKey = keySetIterator.nextKey();
                        String string = this.headers.getString(nextKey);
                        if (!nextKey.equalsIgnoreCase("RNFB-Response")) {
                            builder2.header(nextKey.toLowerCase(), string);
                            hashMap.put(nextKey.toLowerCase(), string);
                        } else if (string.equalsIgnoreCase("base64")) {
                            this.responseFormat = ResponseFormat.BASE64;
                        } else if (string.equalsIgnoreCase(RNFetchBlobConst.RNFB_RESPONSE_UTF8)) {
                            this.responseFormat = ResponseFormat.UTF8;
                        }
                    }
                }
                if (this.method.equalsIgnoreCase("post") || this.method.equalsIgnoreCase("put") || this.method.equalsIgnoreCase("patch")) {
                    String lowerCase = getHeaderIgnoreCases(hashMap, "Content-Type").toLowerCase();
                    if (this.rawRequestBodyArray != null) {
                        this.requestType = RequestType.Form;
                    } else if (lowerCase.isEmpty()) {
                        builder2.header("Content-Type", Mimetypes.MIMETYPE_OCTET_STREAM);
                        this.requestType = RequestType.SingleFile;
                    }
                    if (this.rawRequestBody != null) {
                        if (this.rawRequestBody.startsWith(RNFetchBlobConst.FILE_PREFIX)) {
                            this.requestType = RequestType.SingleFile;
                        } else if (lowerCase.toLowerCase().contains(";base64") || lowerCase.toLowerCase().startsWith("application/octet")) {
                            String replace = lowerCase.replace(";base64", "").replace(";BASE64", "");
                            if (hashMap.containsKey("content-type")) {
                                hashMap.put("content-type", replace);
                            }
                            if (hashMap.containsKey("Content-Type")) {
                                hashMap.put("Content-Type", replace);
                            }
                            this.requestType = RequestType.SingleFile;
                        } else {
                            this.requestType = RequestType.AsIs;
                        }
                    }
                } else {
                    this.requestType = RequestType.WithoutBody;
                }
                boolean equalsIgnoreCase = getHeaderIgnoreCases(hashMap, Util.TRANSFER_ENCODING).equalsIgnoreCase(Util.VALUE_CHUNKED);
                int i = AnonymousClass4.$SwitchMap$com$RNFetchBlob$RNFetchBlobReq$RequestType[this.requestType.ordinal()];
                if (i == 1) {
                    this.requestBody = new RNFetchBlobBody(this.taskId).chunkedEncoding(equalsIgnoreCase).setRequestType(this.requestType).setBody(this.rawRequestBody).setMIME(MediaType.parse(getHeaderIgnoreCases(hashMap, "content-type")));
                    builder2.method(this.method, this.requestBody);
                } else if (i == 2) {
                    this.requestBody = new RNFetchBlobBody(this.taskId).chunkedEncoding(equalsIgnoreCase).setRequestType(this.requestType).setBody(this.rawRequestBody).setMIME(MediaType.parse(getHeaderIgnoreCases(hashMap, "content-type")));
                    builder2.method(this.method, this.requestBody);
                } else if (i == 3) {
                    RNFetchBlobBody body = new RNFetchBlobBody(this.taskId).chunkedEncoding(equalsIgnoreCase).setRequestType(this.requestType).setBody(this.rawRequestBodyArray);
                    this.requestBody = body.setMIME(MediaType.parse("multipart/form-data; boundary=" + ("RNFetchBlob-" + this.taskId)));
                    builder2.method(this.method, this.requestBody);
                } else if (i == 4) {
                    if (this.method.equalsIgnoreCase("post") || this.method.equalsIgnoreCase("put") || this.method.equalsIgnoreCase("patch")) {
                        builder2.method(this.method, RequestBody.create((MediaType) null, new byte[0]));
                    } else {
                        builder2.method(this.method, null);
                    }
                }
                final Request build = builder2.build();
                builder.addNetworkInterceptor(new Interceptor() {
                    /* class com.RNFetchBlob.RNFetchBlobReq.AnonymousClass1 */

                    @Override // okhttp3.Interceptor
                    public Response intercept(Interceptor.Chain chain) throws IOException {
                        RNFetchBlobReq.this.redirects.add(chain.request().url().toString());
                        return chain.proceed(chain.request());
                    }
                });
                builder.addInterceptor(new Interceptor() {
                    /* class com.RNFetchBlob.RNFetchBlobReq.AnonymousClass2 */

                    @Override // okhttp3.Interceptor
                    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
                        ResponseBody responseBody;
                        try {
                            Response proceed = chain.proceed(build);
                            int i = AnonymousClass4.$SwitchMap$com$RNFetchBlob$RNFetchBlobReq$ResponseType[RNFetchBlobReq.this.responseType.ordinal()];
                            if (i == 1) {
                                responseBody = new RNFetchBlobDefaultResp(RNFetchBlob.RCTContext, RNFetchBlobReq.this.taskId, proceed.body(), RNFetchBlobReq.this.options.increment.booleanValue());
                            } else if (i != 2) {
                                responseBody = new RNFetchBlobDefaultResp(RNFetchBlob.RCTContext, RNFetchBlobReq.this.taskId, proceed.body(), RNFetchBlobReq.this.options.increment.booleanValue());
                            } else {
                                responseBody = new RNFetchBlobFileResp(RNFetchBlob.RCTContext, RNFetchBlobReq.this.taskId, proceed.body(), RNFetchBlobReq.this.destPath, RNFetchBlobReq.this.options.overwrite.booleanValue());
                            }
                            return proceed.newBuilder().body(responseBody).build();
                        } catch (SocketException unused) {
                            RNFetchBlobReq.this.timeout = true;
                            return chain.proceed(chain.request());
                        } catch (SocketTimeoutException e) {
                            RNFetchBlobReq.this.timeout = true;
                            RNFetchBlobUtils.emitWarningEvent("RNFetchBlob error when sending request : " + e.getLocalizedMessage());
                            return chain.proceed(chain.request());
                        } catch (Exception unused2) {
                            return chain.proceed(chain.request());
                        }
                    }
                });
                if (this.options.timeout >= 0) {
                    builder.connectTimeout(this.options.timeout, TimeUnit.MILLISECONDS);
                    builder.readTimeout(this.options.timeout, TimeUnit.MILLISECONDS);
                }
                builder.connectionPool(pool);
                builder.retryOnConnectionFailure(false);
                builder.followRedirects(this.options.followRedirect.booleanValue());
                builder.followSslRedirects(this.options.followRedirect.booleanValue());
                builder.retryOnConnectionFailure(true);
                Call newCall = enableTls12OnPreLollipop(builder).build().newCall(build);
                taskTable.put(this.taskId, newCall);
                newCall.enqueue(new okhttp3.Callback() {
                    /* class com.RNFetchBlob.RNFetchBlobReq.AnonymousClass3 */

                    @Override // okhttp3.Callback
                    public void onFailure(@NonNull Call call, IOException iOException) {
                        RNFetchBlobReq.cancelTask(RNFetchBlobReq.this.taskId);
                        if (RNFetchBlobReq.this.respInfo == null) {
                            RNFetchBlobReq.this.respInfo = Arguments.createMap();
                        }
                        if (iOException.getClass().equals(SocketTimeoutException.class)) {
                            RNFetchBlobReq.this.respInfo.putBoolean("timeout", true);
                            RNFetchBlobReq.this.callback.invoke("request timed out.", null, null);
                        } else {
                            RNFetchBlobReq.this.callback.invoke(iOException.getLocalizedMessage(), null, null);
                        }
                        RNFetchBlobReq.this.releaseTaskResource();
                    }

                    @Override // okhttp3.Callback
                    public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                        ReadableMap readableMap = RNFetchBlobReq.this.options.addAndroidDownloads;
                        if (readableMap != null) {
                            String str = "";
                            String string = readableMap.hasKey("title") ? RNFetchBlobReq.this.options.addAndroidDownloads.getString("title") : str;
                            if (readableMap.hasKey("description")) {
                                str = readableMap.getString("description");
                            }
                            String string2 = readableMap.hasKey(IMediaFormat.KEY_MIME) ? readableMap.getString(IMediaFormat.KEY_MIME) : "text/plain";
                            boolean z = readableMap.hasKey("mediaScannable") ? readableMap.getBoolean("mediaScannable") : false;
                            boolean z2 = readableMap.hasKey(TransferService.INTENT_KEY_NOTIFICATION) ? readableMap.getBoolean(TransferService.INTENT_KEY_NOTIFICATION) : false;
                            ReactApplicationContext reactApplicationContext = RNFetchBlob.RCTContext;
                            ReactApplicationContext reactApplicationContext2 = RNFetchBlob.RCTContext;
                            ((DownloadManager) reactApplicationContext.getSystemService("download")).addCompletedDownload(string, str, z, string2, RNFetchBlobReq.this.destPath, RNFetchBlobReq.this.contentLength, z2);
                        }
                        RNFetchBlobReq.this.done(response);
                    }
                });
            } catch (Exception e2) {
                e2.printStackTrace();
                releaseTaskResource();
                this.callback.invoke("RNFetchBlob request error: " + e2.getMessage() + e2.getCause());
            }
        } else {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(this.url));
            request.setNotificationVisibility(1);
            if (this.options.addAndroidDownloads.hasKey("title")) {
                request.setTitle(this.options.addAndroidDownloads.getString("title"));
            }
            if (this.options.addAndroidDownloads.hasKey("description")) {
                request.setDescription(this.options.addAndroidDownloads.getString("description"));
            }
            if (this.options.addAndroidDownloads.hasKey(RNFetchBlobConst.RNFB_RESPONSE_PATH)) {
                request.setDestinationUri(Uri.parse("file://" + this.options.addAndroidDownloads.getString(RNFetchBlobConst.RNFB_RESPONSE_PATH)));
            }
            if (this.options.addAndroidDownloads.hasKey(IMediaFormat.KEY_MIME)) {
                request.setMimeType(this.options.addAndroidDownloads.getString(IMediaFormat.KEY_MIME));
            }
            ReadableMapKeySetIterator keySetIterator2 = this.headers.keySetIterator();
            if (this.options.addAndroidDownloads.hasKey("mediaScannable") && this.options.addAndroidDownloads.hasKey("mediaScannable")) {
                request.allowScanningByMediaScanner();
            }
            while (keySetIterator2.hasNextKey()) {
                String nextKey2 = keySetIterator2.nextKey();
                request.addRequestHeader(nextKey2, this.headers.getString(nextKey2));
            }
            Context applicationContext = RNFetchBlob.RCTContext.getApplicationContext();
            this.downloadManagerId = ((DownloadManager) applicationContext.getSystemService("download")).enqueue(request);
            androidDownloadManagerTaskTable.put(this.taskId, Long.valueOf(this.downloadManagerId));
            applicationContext.registerReceiver(this, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.RNFetchBlob.RNFetchBlobReq$4  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$RNFetchBlob$RNFetchBlobReq$RequestType = new int[RequestType.values().length];
        static final /* synthetic */ int[] $SwitchMap$com$RNFetchBlob$RNFetchBlobReq$ResponseType = new int[ResponseType.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(15:0|(2:1|2)|3|5|6|7|9|10|11|12|13|14|15|16|18) */
        /* JADX WARNING: Can't wrap try/catch for region: R(16:0|1|2|3|5|6|7|9|10|11|12|13|14|15|16|18) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0032 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0047 */
        static {
            try {
                $SwitchMap$com$RNFetchBlob$RNFetchBlobReq$ResponseType[ResponseType.KeepInMemory.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$RNFetchBlob$RNFetchBlobReq$ResponseType[ResponseType.FileStorage.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $SwitchMap$com$RNFetchBlob$RNFetchBlobReq$RequestType[RequestType.SingleFile.ordinal()] = 1;
            $SwitchMap$com$RNFetchBlob$RNFetchBlobReq$RequestType[RequestType.AsIs.ordinal()] = 2;
            $SwitchMap$com$RNFetchBlob$RNFetchBlobReq$RequestType[RequestType.Form.ordinal()] = 3;
            try {
                $SwitchMap$com$RNFetchBlob$RNFetchBlobReq$RequestType[RequestType.WithoutBody.ordinal()] = 4;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void releaseTaskResource() {
        if (taskTable.containsKey(this.taskId)) {
            taskTable.remove(this.taskId);
        }
        if (androidDownloadManagerTaskTable.containsKey(this.taskId)) {
            androidDownloadManagerTaskTable.remove(this.taskId);
        }
        if (uploadProgressReport.containsKey(this.taskId)) {
            uploadProgressReport.remove(this.taskId);
        }
        if (progressReport.containsKey(this.taskId)) {
            progressReport.remove(this.taskId);
        }
        RNFetchBlobBody rNFetchBlobBody = this.requestBody;
        if (rNFetchBlobBody != null) {
            rNFetchBlobBody.clearRequestBody();
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void done(Response response) {
        boolean isBlobResponse = isBlobResponse(response);
        emitStateEvent(getResponseInfo(response, isBlobResponse));
        int i = AnonymousClass4.$SwitchMap$com$RNFetchBlob$RNFetchBlobReq$ResponseType[this.responseType.ordinal()];
        if (i == 1) {
            if (isBlobResponse) {
                try {
                    if (this.options.auto.booleanValue()) {
                        String tmpPath = RNFetchBlobFS.getTmpPath(this.taskId);
                        InputStream byteStream = response.body().byteStream();
                        FileOutputStream fileOutputStream = new FileOutputStream(new File(tmpPath));
                        byte[] bArr = new byte[Task.EXTRAS_LIMIT_BYTES];
                        while (true) {
                            int read = byteStream.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, read);
                        }
                        byteStream.close();
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        this.callback.invoke(null, RNFetchBlobConst.RNFB_RESPONSE_PATH, tmpPath);
                    }
                } catch (IOException unused) {
                    this.callback.invoke("RNFetchBlob failed to encode response data to BASE64 string.", null);
                }
            }
            byte[] bytes = response.body().bytes();
            CharsetEncoder newEncoder = Charset.forName("UTF-8").newEncoder();
            if (this.responseFormat == ResponseFormat.BASE64) {
                this.callback.invoke(null, "base64", Base64.encodeToString(bytes, 2));
                return;
            }
            try {
                newEncoder.encode(ByteBuffer.wrap(bytes).asCharBuffer());
                String str = new String(bytes);
                this.callback.invoke(null, RNFetchBlobConst.RNFB_RESPONSE_UTF8, str);
            } catch (CharacterCodingException unused2) {
                if (this.responseFormat == ResponseFormat.UTF8) {
                    this.callback.invoke(null, RNFetchBlobConst.RNFB_RESPONSE_UTF8, "");
                } else {
                    this.callback.invoke(null, "base64", Base64.encodeToString(bytes, 2));
                }
            }
        } else if (i != 2) {
            try {
                this.callback.invoke(null, RNFetchBlobConst.RNFB_RESPONSE_UTF8, new String(response.body().bytes(), "UTF-8"));
            } catch (IOException unused3) {
                this.callback.invoke("RNFetchBlob failed to encode response data to UTF8 string.", null);
            }
        } else {
            try {
                response.body().bytes();
            } catch (Exception unused4) {
            }
            this.destPath = this.destPath.replace("?append=true", "");
            this.callback.invoke(null, RNFetchBlobConst.RNFB_RESPONSE_PATH, this.destPath);
        }
        response.body().close();
        releaseTaskResource();
    }

    public static RNFetchBlobProgressConfig getReportProgress(String str) {
        if (!progressReport.containsKey(str)) {
            return null;
        }
        return progressReport.get(str);
    }

    public static RNFetchBlobProgressConfig getReportUploadProgress(String str) {
        if (!uploadProgressReport.containsKey(str)) {
            return null;
        }
        return uploadProgressReport.get(str);
    }

    private WritableMap getResponseInfo(Response response, boolean z) {
        WritableMap createMap = Arguments.createMap();
        createMap.putInt(NotificationCompat.CATEGORY_STATUS, response.code());
        createMap.putString(TransferTable.COLUMN_STATE, "2");
        createMap.putString("taskId", this.taskId);
        createMap.putBoolean("timeout", this.timeout);
        WritableMap createMap2 = Arguments.createMap();
        for (int i = 0; i < response.headers().size(); i++) {
            createMap2.putString(response.headers().name(i), response.headers().value(i));
        }
        WritableArray createArray = Arguments.createArray();
        Iterator<String> it2 = this.redirects.iterator();
        while (it2.hasNext()) {
            createArray.pushString(it2.next());
        }
        createMap.putArray("redirects", createArray);
        createMap.putMap("headers", createMap2);
        Headers headers2 = response.headers();
        if (z) {
            createMap.putString("respType", "blob");
        } else if (getHeaderIgnoreCases(headers2, "content-type").equalsIgnoreCase("text/")) {
            createMap.putString("respType", "text");
        } else if (getHeaderIgnoreCases(headers2, "content-type").contains("application/json")) {
            createMap.putString("respType", "json");
        } else {
            createMap.putString("respType", "");
        }
        return createMap;
    }

    private boolean isBlobResponse(Response response) {
        boolean z;
        String headerIgnoreCases = getHeaderIgnoreCases(response.headers(), "Content-Type");
        boolean z2 = !headerIgnoreCases.equalsIgnoreCase("text/");
        boolean z3 = !headerIgnoreCases.equalsIgnoreCase("application/json");
        if (this.options.binaryContentTypes != null) {
            int i = 0;
            while (true) {
                if (i >= this.options.binaryContentTypes.size()) {
                    break;
                } else if (headerIgnoreCases.toLowerCase().contains(this.options.binaryContentTypes.getString(i).toLowerCase())) {
                    z = true;
                    break;
                } else {
                    i++;
                }
            }
            if ((!z3 || z2) && !z) {
                return false;
            }
            return true;
        }
        z = false;
        if (!z3) {
        }
        return false;
    }

    private String getHeaderIgnoreCases(Headers headers2, String str) {
        String str2 = headers2.get(str);
        if (str2 != null) {
            return str2;
        }
        return headers2.get(str.toLowerCase()) == null ? "" : headers2.get(str.toLowerCase());
    }

    private String getHeaderIgnoreCases(HashMap<String, String> hashMap, String str) {
        String str2 = hashMap.get(str);
        if (str2 != null) {
            return str2;
        }
        String str3 = hashMap.get(str.toLowerCase());
        return str3 == null ? "" : str3;
    }

    private void emitStateEvent(WritableMap writableMap) {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) RNFetchBlob.RCTContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(RNFetchBlobConst.EVENT_HTTP_STATE, writableMap);
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x00db A[SYNTHETIC, Splitter:B:22:0x00db] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0118  */
    public void onReceive(Context context, Intent intent) {
        String str;
        Cursor query;
        if ("android.intent.action.DOWNLOAD_COMPLETE".equals(intent.getAction())) {
            Context applicationContext = RNFetchBlob.RCTContext.getApplicationContext();
            if (intent.getExtras().getLong("extra_download_id") == this.downloadManagerId) {
                releaseTaskResource();
                DownloadManager.Query query2 = new DownloadManager.Query();
                query2.setFilterById(this.downloadManagerId);
                DownloadManager downloadManager = (DownloadManager) applicationContext.getSystemService("download");
                downloadManager.query(query2);
                Cursor query3 = downloadManager.query(query2);
                if (query3.moveToFirst()) {
                    int i = query3.getInt(query3.getColumnIndex(NotificationCompat.CATEGORY_STATUS));
                    if (i == 16) {
                        this.callback.invoke("Download manager failed to download from  " + this.url + ". Statu Code = " + i, null, null);
                        return;
                    }
                    String string = query3.getString(query3.getColumnIndex("local_uri"));
                    if (string != null && this.options.addAndroidDownloads.hasKey(IMediaFormat.KEY_MIME) && this.options.addAndroidDownloads.getString(IMediaFormat.KEY_MIME).contains(TtmlNode.TAG_IMAGE) && (query = applicationContext.getContentResolver().query(Uri.parse(string), new String[]{"_data"}, null, null, null)) != null) {
                        query.moveToFirst();
                        str = query.getString(0);
                        query.close();
                        if (!this.options.addAndroidDownloads.hasKey(RNFetchBlobConst.RNFB_RESPONSE_PATH)) {
                            try {
                                String string2 = this.options.addAndroidDownloads.getString(RNFetchBlobConst.RNFB_RESPONSE_PATH);
                                if (new File(string2).exists()) {
                                    this.callback.invoke(null, RNFetchBlobConst.RNFB_RESPONSE_PATH, string2);
                                    return;
                                }
                                throw new Exception("Download manager download failed, the file does not downloaded to destination.");
                            } catch (Exception e) {
                                e.printStackTrace();
                                this.callback.invoke(e.getLocalizedMessage(), null);
                                return;
                            }
                        } else if (str == null) {
                            this.callback.invoke("Download manager could not resolve downloaded file path.", RNFetchBlobConst.RNFB_RESPONSE_PATH, null);
                            return;
                        } else {
                            this.callback.invoke(null, RNFetchBlobConst.RNFB_RESPONSE_PATH, str);
                            return;
                        }
                    }
                }
                str = null;
                if (!this.options.addAndroidDownloads.hasKey(RNFetchBlobConst.RNFB_RESPONSE_PATH)) {
                }
            }
        }
    }

    public static OkHttpClient.Builder enableTls12OnPreLollipop(OkHttpClient.Builder builder) {
        if (Build.VERSION.SDK_INT >= 16 && Build.VERSION.SDK_INT <= 19) {
            try {
                TrustManagerFactory instance = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                instance.init((KeyStore) null);
                TrustManager[] trustManagers = instance.getTrustManagers();
                if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
                    throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
                }
                X509TrustManager x509TrustManager = (X509TrustManager) trustManagers[0];
                SSLContext instance2 = SSLContext.getInstance("SSL");
                instance2.init(null, new TrustManager[]{x509TrustManager}, null);
                builder.sslSocketFactory(instance2.getSocketFactory(), x509TrustManager);
                ConnectionSpec build = new ConnectionSpec.Builder(ConnectionSpec.MODERN_TLS).tlsVersions(TlsVersion.TLS_1_2).build();
                ArrayList arrayList = new ArrayList();
                arrayList.add(build);
                arrayList.add(ConnectionSpec.COMPATIBLE_TLS);
                arrayList.add(ConnectionSpec.CLEARTEXT);
                builder.connectionSpecs(arrayList);
            } catch (Exception e) {
                FLog.e("OkHttpClientProvider", "Error while enabling TLS 1.2", e);
            }
        }
        return builder;
    }
}
