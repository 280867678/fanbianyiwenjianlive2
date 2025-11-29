package com.tencent.cos.xml;

import android.content.Context;
import android.text.TextUtils;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.lzy.okgo.cookie.SerializableCookie;
import com.tencent.beacon.core.info.BeaconPubParams;
import com.tencent.beacon.event.open.BeaconConfig;
import com.tencent.beacon.event.open.BeaconEvent;
import com.tencent.beacon.event.open.BeaconReport;
import com.tencent.beacon.event.open.EventResult;
import com.tencent.beacon.event.open.EventType;
import com.tencent.cos.xml.common.ClientErrorCode;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.exception.CosXmlServiceException;
import com.tencent.cos.xml.model.CosXmlRequest;
import com.tencent.qcloud.core.common.QCloudAuthenticationException;
import com.tencent.qcloud.core.common.QCloudClientException;
import com.tencent.qcloud.core.common.QCloudServiceException;
import com.tencent.qcloud.core.http.DnsRepository;
import com.tencent.qcloud.core.http.HttpTaskMetrics;
import com.tencent.qcloud.core.logger.QCloudLogger;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.ConnectException;
import java.net.HttpRetryException;
import java.net.InetAddress;
import java.net.NoRouteToHostException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.cert.CertificateException;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.SSLHandshakeException;

/* loaded from: classes2.dex */
public class BeaconService {
    public static final String APP_KEY = "0AND0VEVB24UBGDU";
    public static final String EVENT_CODE_BASE_SERVICE = "base_service";
    public static final String EVENT_CODE_COPY = "cos_copy";
    public static final String EVENT_CODE_DOWNLOAD = "cos_download";
    public static final String EVENT_CODE_ERROR = "cos_error";
    public static final String EVENT_CODE_UPLOAD = "cos_upload";
    public static final String EVENT_PARAMS_CLIENT = "Client";
    public static final String EVENT_PARAMS_FAILURE = "Failure";
    public static final String EVENT_PARAMS_NODE_GET = "GetObjectRequest";
    public static final String EVENT_PARAMS_NODE_HEAD = "HeadObjectRequest";
    public static final String EVENT_PARAMS_SERVER = "Server";
    public static final String EVENT_PARAMS_SUCCESS = "Success";
    public static final boolean IS_DEBUG = false;
    public static final String TAG = "BeaconProxy";
    public static BeaconService instance;
    public Context applicationContext;
    public CosXmlServiceConfig config;

    /* renamed from: com.tencent.cos.xml.BeaconService$a */
    /* loaded from: classes2.dex */
    public static class C3313a {

        /* renamed from: a */
        public final CosXmlClientException f10213a;

        /* renamed from: b */
        public final Map<String, String> f10214b;

        public C3313a(CosXmlClientException cosXmlClientException, Map<String, String> map) {
            this.f10213a = cosXmlClientException;
            this.f10214b = map;
        }
    }

    /* renamed from: com.tencent.cos.xml.BeaconService$b */
    /* loaded from: classes2.dex */
    public static class C3314b {

        /* renamed from: a */
        public final CosXmlServiceException f10215a;

        /* renamed from: b */
        public final Map<String, String> f10216b;

        public C3314b(CosXmlServiceException cosXmlServiceException, Map<String, String> map) {
            this.f10215a = cosXmlServiceException;
            this.f10216b = map;
        }
    }

    public BeaconService(Context context, CosXmlServiceConfig cosXmlServiceConfig) {
        this.applicationContext = context;
        this.config = cosXmlServiceConfig;
    }

    private CosXmlClientException convertClientException(QCloudClientException qCloudClientException) {
        if (!TextUtils.isEmpty(qCloudClientException.getMessage()) && qCloudClientException.getMessage().contains("NetworkNotConnected")) {
            return new CosXmlClientException(ClientErrorCode.NETWORK_NOT_CONNECTED.getCode(), qCloudClientException);
        }
        if (qCloudClientException instanceof CosXmlClientException) {
            return qCloudClientException.getCause() instanceof IOException ? new CosXmlClientException(subdivisionIOException(qCloudClientException.getCause()), qCloudClientException) : (CosXmlClientException) qCloudClientException;
        }
        Throwable cause = qCloudClientException.getCause();
        if (cause instanceof IllegalArgumentException) {
            return new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), qCloudClientException);
        }
        if (cause instanceof QCloudAuthenticationException) {
            return new CosXmlClientException(ClientErrorCode.INVALID_CREDENTIALS.getCode(), qCloudClientException);
        }
        if (cause instanceof IOException) {
            return new CosXmlClientException(subdivisionIOException(cause), qCloudClientException);
        }
        return new CosXmlClientException(ClientErrorCode.INTERNAL_ERROR.getCode(), qCloudClientException);
    }

    private CosXmlServiceException convertServerException(QCloudServiceException qCloudServiceException) {
        return qCloudServiceException instanceof CosXmlServiceException ? (CosXmlServiceException) qCloudServiceException : new CosXmlServiceException(qCloudServiceException);
    }

    private Map<String, String> getBaseServiceParams(CosXmlRequest cosXmlRequest, long j, boolean z) {
        Map<String, String> commonParams = getCommonParams();
        commonParams.put("result", z ? EVENT_PARAMS_SUCCESS : EVENT_PARAMS_FAILURE);
        commonParams.put("took_time", String.valueOf(j));
        commonParams.put("name", cosXmlRequest.getClass().getSimpleName());
        commonParams.put("region", TextUtils.isEmpty(cosXmlRequest.getRegion()) ? this.config.getRegion() : cosXmlRequest.getRegion());
        commonParams.put("accelerate", cosXmlRequest.isSupportAccelerate() ? "Y" : "N");
        if (!z) {
            HttpTaskMetrics metrics = cosXmlRequest.getMetrics();
            if (metrics != null) {
                commonParams.put("http_dns", String.valueOf(metrics.dnsLookupTookTime()));
                commonParams.put("http_connect", String.valueOf(metrics.connectTookTime()));
                commonParams.put("http_secure_connect", String.valueOf(metrics.secureConnectTookTime()));
                commonParams.put("http_md5", String.valueOf(metrics.calculateMD5STookTime()));
                commonParams.put("http_sign", String.valueOf(metrics.signRequestTookTime()));
                commonParams.put("http_read_header", String.valueOf(metrics.readResponseHeaderTookTime()));
                commonParams.put("http_read_body", String.valueOf(metrics.readResponseBodyTookTime()));
                commonParams.put("http_write_header", String.valueOf(metrics.writeRequestHeaderTookTime()));
                commonParams.put("http_write_body", String.valueOf(metrics.writeRequestBodyTookTime()));
                commonParams.put("http_full", String.valueOf(metrics.fullTaskTookTime()));
            }
            String requestHost = cosXmlRequest.getRequestHost(this.config);
            if (requestHost != null) {
                commonParams.put(SerializableCookie.HOST, requestHost);
                try {
                    StringBuilder sb = new StringBuilder();
                    for (InetAddress inetAddress : DnsRepository.getInstance().getDnsRecord(requestHost)) {
                        sb.append(inetAddress.getHostAddress());
                        sb.append(",");
                    }
                    commonParams.put("ips", sb.toString());
                } catch (UnknownHostException e) {
                    e.printStackTrace();
                }
            }
        }
        return commonParams;
    }

    private C3313a getClientExceptionParams(QCloudClientException qCloudClientException) {
        HashMap hashMap = new HashMap();
        CosXmlClientException convertClientException = convertClientException(qCloudClientException);
        String simpleName = (convertClientException.getCause() == null ? convertClientException.getClass() : convertClientException.getCause().getClass()).getSimpleName();
        String message = convertClientException.getCause() == null ? convertClientException.getMessage() : convertClientException.getCause().getMessage();
        hashMap.put("error_name", simpleName);
        hashMap.put("error_message", message);
        hashMap.put("error_code", String.valueOf(convertClientException.errorCode));
        hashMap.put("error_type", EVENT_PARAMS_CLIENT);
        return new C3313a(convertClientException, hashMap);
    }

    private Map<String, String> getCommonParams() {
        if (!isIncludeBeacon()) {
            return new HashMap();
        }
        HashMap hashMap = new HashMap();
        BeaconPubParams commonParams = BeaconReport.getInstance().getCommonParams(this.applicationContext);
        hashMap.put("boundle_id", commonParams.getBoundleId());
        hashMap.put("network_type", commonParams.getNetworkType());
        hashMap.put("cossdk_version", "5.6.0");
        return hashMap;
    }

    private Map<String, String> getDownloadParams(String str, boolean z) {
        Map<String, String> commonParams = getCommonParams();
        commonParams.put("result", z ? EVENT_PARAMS_SUCCESS : EVENT_PARAMS_FAILURE);
        commonParams.put("region", str);
        return commonParams;
    }

    public static BeaconService getInstance() {
        return instance;
    }

    private C3314b getServiceExceptionParams(QCloudServiceException qCloudServiceException) {
        HashMap hashMap = new HashMap();
        CosXmlServiceException convertServerException = convertServerException(qCloudServiceException);
        hashMap.put("error_request_id", convertServerException.getRequestId());
        hashMap.put("error_message", convertServerException.getErrorMessage());
        hashMap.put("error_code", convertServerException.getErrorCode());
        hashMap.put("error_status_code", String.valueOf(convertServerException.getStatusCode()));
        hashMap.put("error_service_name", convertServerException.getServiceName());
        hashMap.put("error_type", EVENT_PARAMS_SERVER);
        return new C3314b(convertServerException, hashMap);
    }

    private Map<String, String> getUploadParams(String str, boolean z) {
        Map<String, String> commonParams = getCommonParams();
        commonParams.put("result", z ? EVENT_PARAMS_SUCCESS : EVENT_PARAMS_FAILURE);
        commonParams.put("region", str);
        return commonParams;
    }

    public static void init(Context context, CosXmlServiceConfig cosXmlServiceConfig) {
        synchronized (BeaconService.class) {
            if (instance == null) {
                instance = new BeaconService(context, cosXmlServiceConfig);
                if (isIncludeBeacon()) {
                    BeaconConfig build = BeaconConfig.builder().auditEnable(false).bidEnable(false).collectMACEnable(false).collectIMEIEnable(false).collectAndroidIdEnable(false).collectProcessInfoEnable(false).qmspEnable(false).pagePathEnable(false).setNormalPollingTime(5000L).build();
                    BeaconReport instance2 = BeaconReport.getInstance();
                    instance2.setLogAble(false);
                    instance2.start(context, APP_KEY, build);
                }
            }
        }
    }

    public static boolean isIncludeBeacon() {
        try {
            Class.forName("com.tencent.beacon.event.open.BeaconReport");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private boolean isReport(CosXmlRequest cosXmlRequest) {
        String simpleName = cosXmlRequest.getClass().getSimpleName();
        return !"PutObjectRequest".equals(simpleName) && !EVENT_PARAMS_NODE_GET.equals(simpleName) && !"SelectObjectContentRequest".equals(simpleName) && !"InitMultipartUploadRequest".equals(simpleName) && !"ListPartsRequest".equals(simpleName) && !"UploadPartRequest".equals(simpleName) && !"CompleteMultiUploadRequest".equals(simpleName) && !"AbortMultiUploadRequest".equals(simpleName) && !"UploadPartCopyRequest".equals(simpleName);
    }

    private void report(String str, Map<String, String> map) {
        if (isIncludeBeacon()) {
            BeaconEvent.Builder withParams = BeaconEvent.builder().withAppKey(APP_KEY).withCode(str).withType(EventType.NORMAL).withParams(map);
            try {
                withParams.withIsSimpleParams(true);
            } catch (NoSuchMethodError unused) {
            }
            EventResult report = BeaconReport.getInstance().report(withParams.build());
            QCloudLogger.m12412d(TAG, "EventResult{ eventID:" + report.eventID + ", errorCode: " + report.errorCode + ", errorMsg: " + report.errMsg + "}", new Object[0]);
        }
    }

    private int subdivisionIOException(Throwable th) {
        if (th instanceof FileNotFoundException) {
            return ClientErrorCode.SINK_SOURCE_NOT_FOUND.getCode();
        }
        if (th instanceof UnknownHostException) {
            return 200032;
        }
        if (th instanceof SocketTimeoutException) {
            return 200033;
        }
        if (th instanceof ConnectException) {
            return 200034;
        }
        if (th instanceof HttpRetryException) {
            return 200035;
        }
        if (th instanceof NoRouteToHostException) {
            return 200036;
        }
        if (!(th instanceof SSLHandshakeException) || (th.getCause() instanceof CertificateException)) {
            return ClientErrorCode.IO_ERROR.getCode();
        }
        return 200037;
    }

    public void reportBaseService(CosXmlRequest cosXmlRequest, long j) {
        if (isReport(cosXmlRequest)) {
            report(EVENT_CODE_BASE_SERVICE, getBaseServiceParams(cosXmlRequest, j, true));
        }
    }

    public void reportCopy(String str) {
        report(EVENT_CODE_COPY, getUploadParams(str, true));
    }

    public void reportDownload(String str, long j, long j2) {
        Map<String, String> downloadParams = getDownloadParams(str, true);
        downloadParams.put("took_time", String.valueOf(j2));
        downloadParams.put("size", String.valueOf(j));
        report(EVENT_CODE_DOWNLOAD, downloadParams);
    }

    public void reportError(String str, Exception exc) {
        Map<String, String> commonParams = getCommonParams();
        commonParams.put(GlideExecutor.DEFAULT_SOURCE_EXECUTOR_NAME, str);
        commonParams.put("name", exc.getClass().getSimpleName());
        commonParams.put("message", exc.getMessage());
        report(EVENT_CODE_ERROR, commonParams);
    }

    public void reportUpload(String str, long j, long j2) {
        Map<String, String> uploadParams = getUploadParams(str, true);
        uploadParams.put("took_time", String.valueOf(j2));
        uploadParams.put("size", String.valueOf(j));
        report(EVENT_CODE_UPLOAD, uploadParams);
    }

    public void reportCopy(String str, String str2, QCloudClientException qCloudClientException) {
        C3313a clientExceptionParams = getClientExceptionParams(qCloudClientException);
        if (isReport(clientExceptionParams.f10213a)) {
            Map<String, String> uploadParams = getUploadParams(str, false);
            uploadParams.putAll(clientExceptionParams.f10214b);
            uploadParams.put("error_node", str2);
            report(EVENT_CODE_COPY, uploadParams);
        }
    }

    public CosXmlClientException reportBaseService(CosXmlRequest cosXmlRequest, long j, QCloudClientException qCloudClientException) {
        C3313a clientExceptionParams = getClientExceptionParams(qCloudClientException);
        if (isReport(clientExceptionParams.f10213a) && isReport(cosXmlRequest)) {
            Map<String, String> baseServiceParams = getBaseServiceParams(cosXmlRequest, j, false);
            baseServiceParams.putAll(clientExceptionParams.f10214b);
            report(EVENT_CODE_BASE_SERVICE, baseServiceParams);
        }
        return clientExceptionParams.f10213a;
    }

    public void reportDownload(String str, String str2, QCloudClientException qCloudClientException) {
        C3313a clientExceptionParams = getClientExceptionParams(qCloudClientException);
        if (isReport(clientExceptionParams.f10213a)) {
            Map<String, String> downloadParams = getDownloadParams(str, false);
            downloadParams.putAll(clientExceptionParams.f10214b);
            downloadParams.put("error_node", str2);
            report(EVENT_CODE_DOWNLOAD, downloadParams);
        }
    }

    public void reportUpload(String str, String str2, QCloudClientException qCloudClientException) {
        C3313a clientExceptionParams = getClientExceptionParams(qCloudClientException);
        if (isReport(clientExceptionParams.f10213a)) {
            Map<String, String> uploadParams = getUploadParams(str, false);
            uploadParams.putAll(clientExceptionParams.f10214b);
            uploadParams.put("error_node", str2);
            report(EVENT_CODE_UPLOAD, uploadParams);
        }
    }

    public void reportCopy(String str, String str2, QCloudServiceException qCloudServiceException) {
        C3314b serviceExceptionParams = getServiceExceptionParams(qCloudServiceException);
        if (isReport(serviceExceptionParams.f10215a)) {
            Map<String, String> uploadParams = getUploadParams(str, false);
            uploadParams.putAll(serviceExceptionParams.f10216b);
            uploadParams.put("error_node", str2);
            report(EVENT_CODE_COPY, uploadParams);
        }
    }

    public CosXmlServiceException reportBaseService(CosXmlRequest cosXmlRequest, long j, QCloudServiceException qCloudServiceException) {
        C3314b serviceExceptionParams = getServiceExceptionParams(qCloudServiceException);
        if (isReport(serviceExceptionParams.f10215a) && isReport(cosXmlRequest)) {
            Map<String, String> baseServiceParams = getBaseServiceParams(cosXmlRequest, j, false);
            baseServiceParams.putAll(serviceExceptionParams.f10216b);
            report(EVENT_CODE_BASE_SERVICE, baseServiceParams);
        }
        return serviceExceptionParams.f10215a;
    }

    private boolean isReport(CosXmlServiceException cosXmlServiceException) {
        return "BadDigest".equals(cosXmlServiceException.getErrorCode()) || "EntitySizeNotMatch".equals(cosXmlServiceException.getErrorCode()) || "IncompleteBody".equals(cosXmlServiceException.getErrorCode()) || "InvalidDigest".equals(cosXmlServiceException.getErrorCode()) || "InvalidSHA1Digest".equals(cosXmlServiceException.getErrorCode()) || "MalformedPOSTRequest".equals(cosXmlServiceException.getErrorCode()) || "MalformedXML".equals(cosXmlServiceException.getErrorCode()) || "MissingRequestBodyError".equals(cosXmlServiceException.getErrorCode()) || "RequestTimeout".equals(cosXmlServiceException.getErrorCode()) || "XMLSizeLimit".equals(cosXmlServiceException.getErrorCode()) || "SignatureDoesNotMatch".equals(cosXmlServiceException.getErrorCode()) || "MissingContentLength".equals(cosXmlServiceException.getErrorCode());
    }

    public void reportDownload(String str, String str2, QCloudServiceException qCloudServiceException) {
        C3314b serviceExceptionParams = getServiceExceptionParams(qCloudServiceException);
        if (isReport(serviceExceptionParams.f10215a)) {
            Map<String, String> downloadParams = getDownloadParams(str, false);
            downloadParams.putAll(serviceExceptionParams.f10216b);
            downloadParams.put("error_node", str2);
            report(EVENT_CODE_DOWNLOAD, downloadParams);
        }
    }

    public void reportUpload(String str, String str2, QCloudServiceException qCloudServiceException) {
        C3314b serviceExceptionParams = getServiceExceptionParams(qCloudServiceException);
        if (isReport(serviceExceptionParams.f10215a)) {
            Map<String, String> uploadParams = getUploadParams(str, false);
            uploadParams.putAll(serviceExceptionParams.f10216b);
            uploadParams.put("error_node", str2);
            report(EVENT_CODE_UPLOAD, uploadParams);
        }
    }

    private boolean isReport(CosXmlClientException cosXmlClientException) {
        int i;
        return cosXmlClientException.errorCode == ClientErrorCode.UNKNOWN.getCode() || cosXmlClientException.errorCode == ClientErrorCode.INTERNAL_ERROR.getCode() || cosXmlClientException.errorCode == ClientErrorCode.SERVERERROR.getCode() || cosXmlClientException.errorCode == ClientErrorCode.IO_ERROR.getCode() || (i = cosXmlClientException.errorCode) == 200032 || i == 200033 || i == 200034 || i == 200035 || i == 200036 || i == 200037;
    }
}
