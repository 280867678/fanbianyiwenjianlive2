package com.tencent.qcloud.core.http;

import com.tencent.qcloud.core.auth.QCloudCredentialProvider;
import com.tencent.qcloud.core.auth.QCloudCredentials;
import com.tencent.qcloud.core.auth.QCloudSigner;
import com.tencent.qcloud.core.auth.ScopeLimitCredentialProvider;
import com.tencent.qcloud.core.common.QCloudAuthenticationException;
import com.tencent.qcloud.core.common.QCloudClientException;
import com.tencent.qcloud.core.common.QCloudDigistListener;
import com.tencent.qcloud.core.common.QCloudProgressListener;
import com.tencent.qcloud.core.common.QCloudServiceException;
import com.tencent.qcloud.core.http.HttpConstants;
import com.tencent.qcloud.core.task.QCloudTask;
import com.tencent.qcloud.core.task.TaskExecutors;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.Buffer;
import p007c.CancellationTokenSource;

/* loaded from: classes2.dex */
public final class HttpTask<T> extends QCloudTask<HttpResult<T>> {
    public static AtomicInteger increments = new AtomicInteger(1);
    public final QCloudCredentialProvider credentialProvider;
    public final HttpRequest<T> httpRequest;
    public HttpResult<T> httpResult;
    public QCloudProgressListener mProgressListener = new C3437a();
    public HttpTaskMetrics metrics;
    public NetworkProxy<T> networkProxy;

    /* renamed from: com.tencent.qcloud.core.http.HttpTask$a */
    /* loaded from: classes2.dex */
    public class C3437a implements QCloudProgressListener {
        public C3437a() {
        }

        @Override // com.tencent.qcloud.core.common.QCloudProgressListener
        public void onProgress(long j, long j2) {
            HttpTask.this.onProgress(j, j2);
        }
    }

    public HttpTask(HttpRequest<T> httpRequest, QCloudCredentialProvider qCloudCredentialProvider, NetworkClient networkClient) {
        super("HttpTask-" + httpRequest.tag() + "-" + increments.getAndIncrement(), httpRequest.tag());
        this.httpRequest = httpRequest;
        this.credentialProvider = qCloudCredentialProvider;
        this.networkProxy = networkClient.getNetworkProxy();
        this.networkProxy.identifier = getIdentifier();
        this.networkProxy.mProgressListener = this.mProgressListener;
    }

    private void calculateContentMD5() throws QCloudClientException {
        RequestBody requestBody = this.httpRequest.getRequestBody();
        if (requestBody == null) {
            throw new QCloudClientException(new IllegalArgumentException("get md5 canceled, request body is null."));
        } else if (requestBody instanceof QCloudDigistListener) {
            try {
                if (this.httpRequest.getRequestBody() instanceof MultipartStreamRequestBody) {
                    ((MultipartStreamRequestBody) this.httpRequest.getRequestBody()).addMd5();
                } else {
                    this.httpRequest.addHeader(HttpConstants.Header.CONTENT_MD5, ((QCloudDigistListener) requestBody).onGetMd5());
                }
            } catch (IOException e) {
                throw new QCloudClientException("calculate md5 error: " + e.getMessage(), e);
            }
        } else {
            Buffer buffer = new Buffer();
            try {
                requestBody.writeTo(buffer);
                this.httpRequest.addHeader(HttpConstants.Header.CONTENT_MD5, buffer.md5().base64());
                buffer.close();
            } catch (IOException e2) {
                throw new QCloudClientException("calculate md5 error", e2);
            }
        }
    }

    private boolean isClockSkewedError(QCloudServiceException qCloudServiceException) {
        return QCloudServiceException.ERR0R_REQUEST_IS_EXPIRED.equals(qCloudServiceException.getErrorCode()) || QCloudServiceException.ERR0R_REQUEST_TIME_TOO_SKEWED.equals(qCloudServiceException.getErrorCode());
    }

    private void signRequest(QCloudSigner qCloudSigner, QCloudHttpRequest qCloudHttpRequest) throws QCloudClientException {
        QCloudCredentials qCloudCredentials;
        QCloudCredentialProvider qCloudCredentialProvider = this.credentialProvider;
        if (qCloudCredentialProvider != null) {
            if (qCloudCredentialProvider instanceof ScopeLimitCredentialProvider) {
                qCloudCredentials = ((ScopeLimitCredentialProvider) qCloudCredentialProvider).getCredentials(qCloudHttpRequest.getCredentialScope());
            } else {
                qCloudCredentials = qCloudCredentialProvider.getCredentials();
            }
            qCloudSigner.sign(qCloudHttpRequest, qCloudCredentials);
            return;
        }
        throw new QCloudClientException(new QCloudAuthenticationException("no credentials provider"));
    }

    public HttpTask<T> attachMetric(HttpTaskMetrics httpTaskMetrics) {
        this.metrics = httpTaskMetrics;
        return this;
    }

    @Override // com.tencent.qcloud.core.task.QCloudTask
    public void cancel() {
        this.networkProxy.cancel();
        super.cancel();
    }

    public void convertResponse(Response response) throws QCloudClientException, QCloudServiceException {
        this.httpResult = this.networkProxy.convertResponse(this.httpRequest, response);
    }

    public double getAverageStreamingSpeed(long j) {
        ProgressBody progressBody;
        if (this.httpRequest.getRequestBody() instanceof ProgressBody) {
            progressBody = (ProgressBody) this.httpRequest.getRequestBody();
        } else {
            progressBody = this.httpRequest.getResponseBodyConverter() instanceof ProgressBody ? (ProgressBody) this.httpRequest.getResponseBodyConverter() : null;
        }
        if (progressBody == null) {
            return 0.0d;
        }
        double bytesTransferred = progressBody.getBytesTransferred();
        Double.isNaN(bytesTransferred);
        double d = j;
        Double.isNaN(d);
        return (bytesTransferred / 1024.0d) / (d / 1000.0d);
    }

    public long getTransferBodySize() {
        ProgressBody progressBody;
        if (this.httpRequest.getRequestBody() instanceof ProgressBody) {
            progressBody = (ProgressBody) this.httpRequest.getRequestBody();
        } else {
            progressBody = this.httpRequest.getResponseBodyConverter() instanceof ProgressBody ? (ProgressBody) this.httpRequest.getResponseBodyConverter() : null;
        }
        if (progressBody != null) {
            return progressBody.getBytesTransferred();
        }
        return 0L;
    }

    public boolean isDownloadTask() {
        return this.httpRequest.getResponseBodyConverter() instanceof ProgressBody;
    }

    public boolean isSuccessful() {
        HttpResult<T> httpResult = this.httpResult;
        return httpResult != null && httpResult.isSuccessful();
    }

    public boolean isUploadTask() {
        if (this.httpRequest.getRequestBody() instanceof StreamingRequestBody) {
            return ((StreamingRequestBody) this.httpRequest.getRequestBody()).isLargeData();
        }
        return false;
    }

    public HttpRequest<T> request() {
        return this.httpRequest;
    }

    public HttpTask<T> schedule() {
        schedule(2);
        return this;
    }

    public HttpTask<T> scheduleOn(Executor executor) {
        scheduleOn(executor, 2);
        return this;
    }

    @Override // com.tencent.qcloud.core.task.QCloudTask
    public HttpResult<T> execute() throws QCloudClientException, QCloudServiceException {
        HttpResult<T> httpResult;
        if (this.metrics == null) {
            this.metrics = new HttpTaskMetrics();
        }
        NetworkProxy<T> networkProxy = this.networkProxy;
        HttpTaskMetrics httpTaskMetrics = this.metrics;
        networkProxy.metrics = httpTaskMetrics;
        httpTaskMetrics.onTaskStart();
        if (this.httpRequest.shouldCalculateContentMD5()) {
            this.metrics.onCalculateMD5Start();
            calculateContentMD5();
            this.metrics.onCalculateMD5End();
        }
        if (this.httpRequest.getRequestBody() instanceof ReactiveBody) {
            try {
                ((ReactiveBody) this.httpRequest.getRequestBody()).prepare();
            } catch (IOException e) {
                throw new QCloudClientException(e);
            }
        }
        QCloudSigner qCloudSigner = this.httpRequest.getQCloudSigner();
        if (qCloudSigner != null) {
            this.metrics.onSignRequestStart();
            signRequest(qCloudSigner, (QCloudHttpRequest) this.httpRequest);
            this.metrics.onSignRequestEnd();
        }
        if (this.httpRequest.getRequestBody() instanceof ProgressBody) {
            ((ProgressBody) this.httpRequest.getRequestBody()).setProgressListener(this.mProgressListener);
        }
        try {
            try {
                this.httpResult = this.networkProxy.executeHttpRequest(this.httpRequest);
                httpResult = this.httpResult;
                if (this.httpRequest.getRequestBody() instanceof ReactiveBody) {
                    try {
                        ((ReactiveBody) this.httpRequest.getRequestBody()).end(this.httpResult);
                    } catch (IOException e2) {
                        e = e2;
                        e.printStackTrace();
                        this.metrics.onTaskEnd();
                        return httpResult;
                    }
                }
            } catch (Throwable th) {
                if (this.httpRequest.getRequestBody() instanceof ReactiveBody) {
                    try {
                        ((ReactiveBody) this.httpRequest.getRequestBody()).end(this.httpResult);
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                this.metrics.onTaskEnd();
                throw th;
            }
        } catch (QCloudServiceException e4) {
            if (isClockSkewedError(e4)) {
                if (qCloudSigner != null) {
                    this.metrics.onSignRequestStart();
                    signRequest(qCloudSigner, (QCloudHttpRequest) this.httpRequest);
                    this.metrics.onSignRequestEnd();
                }
                this.httpResult = this.networkProxy.executeHttpRequest(this.httpRequest);
                httpResult = this.httpResult;
                if (this.httpRequest.getRequestBody() instanceof ReactiveBody) {
                    try {
                        ((ReactiveBody) this.httpRequest.getRequestBody()).end(this.httpResult);
                    } catch (IOException e5) {
                        e = e5;
                        e.printStackTrace();
                        this.metrics.onTaskEnd();
                        return httpResult;
                    }
                }
            } else {
                throw e4;
            }
        }
        this.metrics.onTaskEnd();
        return httpResult;
    }

    @Override // com.tencent.qcloud.core.task.QCloudTask
    public HttpResult<T> getResult() {
        return this.httpResult;
    }

    public HttpTask<T> schedule(int i) {
        if (this.httpRequest.getRequestBody() instanceof ProgressBody) {
            scheduleOn(TaskExecutors.UPLOAD_EXECUTOR, i);
        } else if (this.httpRequest.getResponseBodyConverter() instanceof ProgressBody) {
            scheduleOn(TaskExecutors.DOWNLOAD_EXECUTOR, i);
        } else {
            scheduleOn(TaskExecutors.COMMAND_EXECUTOR, i);
        }
        return this;
    }

    public HttpTask<T> scheduleOn(Executor executor, int i) {
        scheduleOn(executor, new CancellationTokenSource(), i);
        return this;
    }
}
