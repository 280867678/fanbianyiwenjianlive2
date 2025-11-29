package com.tencent.qcloud.core.http;

import com.tencent.cos.xml.BeaconService;
import com.tencent.qcloud.core.common.QCloudClientException;
import com.tencent.qcloud.core.common.QCloudServiceException;
import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.Field;
import java.net.InetAddress;
import java.util.List;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import okhttp3.internal.Util;

/* loaded from: classes2.dex */
public class OkHttpProxy<T> extends NetworkProxy<T> {
    public Field eventListenerFiled;
    public Call httpCall;
    public OkHttpClient okHttpClient;

    public OkHttpProxy(OkHttpClient okHttpClient) {
        this.okHttpClient = okHttpClient;
    }

    private boolean isCosResponse(Response response) {
        return response != null && "tencent-cos".equalsIgnoreCase(response.header(BeaconService.EVENT_PARAMS_SERVER));
    }

    private void recordDns(String str, CallMetricsListener callMetricsListener) {
        List<InetAddress> dumpDns;
        if (callMetricsListener != null && (dumpDns = callMetricsListener.dumpDns()) != null) {
            DnsRepository.getInstance().insertDnsRecordCache(str, dumpDns);
        }
    }

    @Override // com.tencent.qcloud.core.http.NetworkProxy
    public void cancel() {
        Call call = this.httpCall;
        if (call != null) {
            call.cancel();
        }
    }

    @Override // com.tencent.qcloud.core.http.NetworkProxy
    public HttpResult<T> convertResponse(HttpRequest<T> httpRequest, Response response) throws QCloudClientException, QCloudServiceException {
        HttpResponse<T> httpResponse = new HttpResponse<>(httpRequest, response);
        ResponseBodyConverter<T> responseBodyConverter = httpRequest.getResponseBodyConverter();
        if (responseBodyConverter instanceof ProgressBody) {
            ((ProgressBody) responseBodyConverter).setProgressListener(this.mProgressListener);
        }
        return new HttpResult<>(httpResponse, responseBodyConverter.convert(httpResponse));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:(2:55|3)|(9:53|5|49|7|51|(1:9)(2:10|11)|(1:13)|(1:34)|(1:(3:37|(1:39)|40)(1:41))(1:42))|6|49|7|51|(0)(0)|(0)|(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0053, code lost:
        r1 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0054, code lost:
        r3 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0058, code lost:
        r1 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
        r3 = r1;
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
        if ((r1.getCause() instanceof com.tencent.qcloud.core.common.QCloudClientException) != false) goto L_0x006a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
        r1 = (com.tencent.qcloud.core.common.QCloudClientException) r1.getCause();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0070, code lost:
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0078, code lost:
        if ((r1.getCause() instanceof com.tencent.qcloud.core.common.QCloudServiceException) != false) goto L_0x007a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007a, code lost:
        r4 = (com.tencent.qcloud.core.common.QCloudServiceException) r1.getCause();
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0088, code lost:
        r1 = new com.tencent.qcloud.core.common.QCloudClientException(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008a, code lost:
        if (r2 != null) goto L_0x008c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008c, code lost:
        okhttp3.internal.Util.closeQuietly(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008f, code lost:
        r4 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x00b0: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:44:0x00b0 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0045 A[Catch: IOException -> 0x0053, all -> 0x00af, TRY_LEAVE, TryCatch #1 {IOException -> 0x0053, blocks: (B:9:0x003e, B:10:0x0045), top: B:51:0x003c }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003e A[Catch: IOException -> 0x0053, all -> 0x00af, TRY_ENTER, TryCatch #1 {IOException -> 0x0053, blocks: (B:9:0x003e, B:10:0x0045), top: B:51:0x003c }] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // com.tencent.qcloud.core.http.NetworkProxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HttpResult<T> executeHttpRequest(HttpRequest<T> httpRequest) throws QCloudClientException, QCloudServiceException {
        HttpResult<T> httpResult;
        QCloudServiceException qCloudServiceException;
        Response response;
        CallMetricsListener callMetricsListener;
        Closeable closeable = null;
        r0 = null;
        QCloudClientException qCloudClientException = null;
        try {
            try {
                try {
                    httpRequest.setOkHttpRequestTag(this.identifier);
                    this.httpCall = this.okHttpClient.newCall(httpRequest.buildRealRequest());
                } catch (IOException e) {
                    IOException e2 = e;
                    response = null;
                    callMetricsListener = null;
                }
                if (this.eventListenerFiled == null) {
                    try {
                        this.eventListenerFiled = this.httpCall.getClass().getDeclaredField("eventListener");
                        this.eventListenerFiled.setAccessible(true);
                        callMetricsListener = (CallMetricsListener) this.eventListenerFiled.get(this.httpCall);
                    } catch (IllegalAccessException | NoSuchFieldException unused) {
                    }
                    response = this.httpCall.execute();
                    if (response == null) {
                        httpResult = convertResponse(httpRequest, response);
                        qCloudServiceException = null;
                    } else {
                        qCloudServiceException = new QCloudServiceException("http response is null");
                        httpResult = null;
                    }
                    if (response != null) {
                        Util.closeQuietly(response);
                    }
                    if (callMetricsListener != null) {
                        callMetricsListener.dumpMetrics(this.metrics);
                    }
                    if (qCloudClientException == null) {
                        throw qCloudClientException;
                    } else if (qCloudServiceException == null) {
                        if (isCosResponse(response)) {
                            recordDns(httpRequest.host(), callMetricsListener);
                        }
                        return httpResult;
                    } else {
                        throw qCloudServiceException;
                    }
                }
                callMetricsListener = null;
                response = this.httpCall.execute();
                if (response == null) {
                }
                if (response != null) {
                }
                if (callMetricsListener != null) {
                }
                if (qCloudClientException == null) {
                }
            } catch (Throwable th) {
                th = th;
                if (closeable != null) {
                    Util.closeQuietly(closeable);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
