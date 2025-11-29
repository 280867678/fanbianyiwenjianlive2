package com.tencent.qcloud.core.http;

import com.tencent.cos.xml.BeaconService;
import com.tencent.qcloud.core.common.QCloudClientException;
import com.tencent.qcloud.core.common.QCloudServiceException;
import java.lang.reflect.Field;
import java.net.InetAddress;
import java.util.List;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Response;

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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.qcloud.core.http.HttpResult<T> executeHttpRequest(com.tencent.qcloud.core.http.HttpRequest<T> r8) throws com.tencent.qcloud.core.common.QCloudClientException, com.tencent.qcloud.core.common.QCloudServiceException {
        /*
            r7 = this;
            r0 = 0
            java.lang.String r1 = r7.identifier     // Catch: all -> 0x005d, IOException -> 0x005f
            r8.setOkHttpRequestTag(r1)     // Catch: all -> 0x005d, IOException -> 0x005f
            okhttp3.Request r1 = r8.buildRealRequest()     // Catch: all -> 0x005d, IOException -> 0x005f
            okhttp3.OkHttpClient r2 = r7.okHttpClient     // Catch: all -> 0x005d, IOException -> 0x005f
            okhttp3.Call r1 = r2.newCall(r1)     // Catch: all -> 0x005d, IOException -> 0x005f
            r7.httpCall = r1     // Catch: all -> 0x005d, IOException -> 0x005f
            java.lang.reflect.Field r1 = r7.eventListenerFiled     // Catch: all -> 0x005d, IOException -> 0x005f
            if (r1 != 0) goto L_0x0035
            okhttp3.Call r1 = r7.httpCall     // Catch: NoSuchFieldException | IllegalAccessException -> 0x0035, all -> 0x005d, IOException -> 0x005f
            java.lang.Class r1 = r1.getClass()     // Catch: NoSuchFieldException | IllegalAccessException -> 0x0035, all -> 0x005d, IOException -> 0x005f
            java.lang.String r2 = "eventListener"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r2)     // Catch: NoSuchFieldException | IllegalAccessException -> 0x0035, all -> 0x005d, IOException -> 0x005f
            r7.eventListenerFiled = r1     // Catch: NoSuchFieldException | IllegalAccessException -> 0x0035, all -> 0x005d, IOException -> 0x005f
            java.lang.reflect.Field r1 = r7.eventListenerFiled     // Catch: NoSuchFieldException | IllegalAccessException -> 0x0035, all -> 0x005d, IOException -> 0x005f
            r2 = 1
            r1.setAccessible(r2)     // Catch: NoSuchFieldException | IllegalAccessException -> 0x0035, all -> 0x005d, IOException -> 0x005f
            java.lang.reflect.Field r1 = r7.eventListenerFiled     // Catch: NoSuchFieldException | IllegalAccessException -> 0x0035, all -> 0x005d, IOException -> 0x005f
            okhttp3.Call r2 = r7.httpCall     // Catch: NoSuchFieldException | IllegalAccessException -> 0x0035, all -> 0x005d, IOException -> 0x005f
            java.lang.Object r1 = r1.get(r2)     // Catch: NoSuchFieldException | IllegalAccessException -> 0x0035, all -> 0x005d, IOException -> 0x005f
            com.tencent.qcloud.core.http.CallMetricsListener r1 = (com.tencent.qcloud.core.http.CallMetricsListener) r1     // Catch: NoSuchFieldException | IllegalAccessException -> 0x0035, all -> 0x005d, IOException -> 0x005f
            goto L_0x0036
        L_0x0035:
            r1 = r0
        L_0x0036:
            okhttp3.Call r2 = r7.httpCall     // Catch: IOException -> 0x0058, all -> 0x005d
            okhttp3.Response r2 = r2.execute()     // Catch: IOException -> 0x0058, all -> 0x005d
            if (r2 == 0) goto L_0x0045
            com.tencent.qcloud.core.http.HttpResult r3 = r7.convertResponse(r8, r2)     // Catch: IOException -> 0x0053, all -> 0x00af
            r4 = r3
            r3 = r0
            goto L_0x004d
        L_0x0045:
            com.tencent.qcloud.core.common.QCloudServiceException r3 = new com.tencent.qcloud.core.common.QCloudServiceException     // Catch: IOException -> 0x0053, all -> 0x00af
            java.lang.String r4 = "http response is null"
            r3.<init>(r4)     // Catch: IOException -> 0x0053, all -> 0x00af
            r4 = r0
        L_0x004d:
            if (r2 == 0) goto L_0x0094
            okhttp3.internal.Util.closeQuietly(r2)
            goto L_0x0094
        L_0x0053:
            r3 = move-exception
            r6 = r3
            r3 = r1
            r1 = r6
            goto L_0x0062
        L_0x0058:
            r2 = move-exception
            r3 = r1
            r1 = r2
            r2 = r0
            goto L_0x0062
        L_0x005d:
            r8 = move-exception
            goto L_0x00b1
        L_0x005f:
            r1 = move-exception
            r2 = r0
            r3 = r2
        L_0x0062:
            java.lang.Throwable r4 = r1.getCause()     // Catch: all -> 0x00af
            boolean r4 = r4 instanceof com.tencent.qcloud.core.common.QCloudClientException     // Catch: all -> 0x00af
            if (r4 == 0) goto L_0x0072
            java.lang.Throwable r1 = r1.getCause()     // Catch: all -> 0x00af
            com.tencent.qcloud.core.common.QCloudClientException r1 = (com.tencent.qcloud.core.common.QCloudClientException) r1     // Catch: all -> 0x00af
        L_0x0070:
            r4 = r0
            goto L_0x008a
        L_0x0072:
            java.lang.Throwable r4 = r1.getCause()     // Catch: all -> 0x00af
            boolean r4 = r4 instanceof com.tencent.qcloud.core.common.QCloudServiceException     // Catch: all -> 0x00af
            if (r4 == 0) goto L_0x0083
            java.lang.Throwable r1 = r1.getCause()     // Catch: all -> 0x00af
            com.tencent.qcloud.core.common.QCloudServiceException r1 = (com.tencent.qcloud.core.common.QCloudServiceException) r1     // Catch: all -> 0x00af
            r4 = r1
            r1 = r0
            goto L_0x008a
        L_0x0083:
            com.tencent.qcloud.core.common.QCloudClientException r4 = new com.tencent.qcloud.core.common.QCloudClientException     // Catch: all -> 0x00af
            r4.<init>(r1)     // Catch: all -> 0x00af
            r1 = r4
            goto L_0x0070
        L_0x008a:
            if (r2 == 0) goto L_0x008f
            okhttp3.internal.Util.closeQuietly(r2)
        L_0x008f:
            r6 = r4
            r4 = r0
            r0 = r1
            r1 = r3
            r3 = r6
        L_0x0094:
            if (r1 == 0) goto L_0x009b
            com.tencent.qcloud.core.http.HttpTaskMetrics r5 = r7.metrics
            r1.dumpMetrics(r5)
        L_0x009b:
            if (r0 != 0) goto L_0x00ae
            if (r3 != 0) goto L_0x00ad
            boolean r0 = r7.isCosResponse(r2)
            if (r0 == 0) goto L_0x00ac
            java.lang.String r8 = r8.host()
            r7.recordDns(r8, r1)
        L_0x00ac:
            return r4
        L_0x00ad:
            throw r3
        L_0x00ae:
            throw r0
        L_0x00af:
            r8 = move-exception
            r0 = r2
        L_0x00b1:
            if (r0 == 0) goto L_0x00b6
            okhttp3.internal.Util.closeQuietly(r0)
        L_0x00b6:
            goto L_0x00b8
        L_0x00b7:
            throw r8
        L_0x00b8:
            goto L_0x00b7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qcloud.core.http.OkHttpProxy.executeHttpRequest(com.tencent.qcloud.core.http.HttpRequest):com.tencent.qcloud.core.http.HttpResult");
    }
}
