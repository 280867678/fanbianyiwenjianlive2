package com.tencent.qcloud.core.http;

import com.tencent.qcloud.core.auth.QCloudCredentialProvider;
import com.tencent.qcloud.core.auth.QCloudCredentials;
import com.tencent.qcloud.core.auth.QCloudSigner;
import com.tencent.qcloud.core.common.QCloudClientException;
import com.tencent.qcloud.core.common.QCloudProgressListener;
import com.tencent.qcloud.core.common.QCloudServiceException;
import com.tencent.qcloud.core.http.HttpConstants;
import com.tencent.qcloud.core.task.CancelableTask;
import com.tencent.qcloud.core.task.TaskExecutors;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import p054c.Call;
import p054c.RequestBody;
import p054c.Response;
import p054c.p055a.Util;
import p462d.Buffer;

/* loaded from: classes.dex */
public final class HttpTask<T> extends CancelableTask<HttpResult<T>> {
    private static AtomicInteger increments = new AtomicInteger(1);
    private final QCloudCredentialProvider credentialProvider;
    private Call httpCall;
    private final QCloudHttpClient httpClient;
    private final HttpRequest<T> httpRequest;
    private HttpResponse<T> httpResponse;
    private HttpResult<T> httpResult;
    private QCloudProgressListener mProgressListener = new QCloudProgressListener() { // from class: com.tencent.qcloud.core.http.HttpTask.1
        @Override // com.tencent.qcloud.core.common.QCloudProgressListener
        public void onProgress(long j, long j2) {
            HttpTask.this.onProgress(j, j2);
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public HttpTask(HttpRequest<T> httpRequest, QCloudCredentialProvider qCloudCredentialProvider, QCloudHttpClient qCloudHttpClient) {
        super("HttpTask-" + httpRequest.tag() + "-" + increments.getAndIncrement(), httpRequest.tag());
        this.httpRequest = httpRequest;
        this.httpClient = qCloudHttpClient;
        this.credentialProvider = qCloudCredentialProvider;
    }

    public HttpTask<T> schedule() {
        if (this.httpRequest.getRequestBody() instanceof ProgressBody) {
            scheduleOn(TaskExecutors.UPLOAD_EXECUTOR);
        } else if (this.httpRequest.getResponseBodyConverter() instanceof ProgressBody) {
            scheduleOn(TaskExecutors.DOWNLOAD_EXECUTOR);
        } else {
            scheduleOn(TaskExecutors.COMMAND_EXECUTOR);
        }
        return this;
    }

    public boolean isSuccessful() {
        HttpResult<T> httpResult = this.httpResult;
        return httpResult != null && httpResult.isSuccessful();
    }

    @Override // com.tencent.qcloud.core.task.Task
    public HttpResult<T> getResult() {
        return this.httpResult;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isStreamingTask() {
        return (this.httpRequest.getRequestBody() instanceof ProgressBody) || (this.httpRequest.getResponseBodyConverter() instanceof ProgressBody);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isUploadTask() {
        return this.httpRequest.getRequestBody() instanceof ProgressBody;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isDownloadTask() {
        return this.httpRequest.getResponseBodyConverter() instanceof ProgressBody;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public double getAverageStreamingSpeed(long j) {
        ProgressBody progressBody;
        if (this.httpRequest.getRequestBody() instanceof ProgressBody) {
            progressBody = (ProgressBody) this.httpRequest.getRequestBody();
        } else {
            progressBody = this.httpRequest.getResponseBodyConverter() instanceof ProgressBody ? (ProgressBody) this.httpRequest.getResponseBodyConverter() : null;
        }
        if (progressBody != null) {
            return (progressBody.getBytesTransferred() / 1024.0d) / (j / 1000.0d);
        }
        return 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.qcloud.core.task.Task
    public HttpResult<T> onCommand() throws QCloudClientException, QCloudServiceException {
        if (this.httpRequest.shouldCalculateContentMD5()) {
            calculateContentMD5();
        }
        QCloudSigner qCloudSigner = this.httpRequest.getQCloudSigner();
        if (qCloudSigner != null) {
            signRequest(qCloudSigner, this.httpRequest);
        }
        if (this.httpRequest.getRequestBody() instanceof ProgressBody) {
            ((ProgressBody) this.httpRequest.getRequestBody()).setProgressListener(this.mProgressListener);
        }
        try {
            this.httpRequest.setOkHttpRequestTag(getIdentifier());
            this.httpCall = this.httpClient.getOkHttpCall(this.httpRequest.buildRealRequest());
            Response b = this.httpCall.mo20904b();
            if (b != null) {
                if (this.httpResult == null) {
                    convertResponse(b);
                } else {
                    Util.m21479a(b.m21167g());
                }
                return this.httpResult;
            }
            throw new QCloudServiceException("http response is null");
        } catch (IOException e) {
            if (e.getCause() instanceof QCloudClientException) {
                throw ((QCloudClientException) e.getCause());
            } else if (e.getCause() instanceof QCloudServiceException) {
                throw ((QCloudServiceException) e.getCause());
            } else {
                throw new QCloudClientException(e);
            }
        }
    }

    @Override // com.tencent.qcloud.core.task.CancelableTask
    protected boolean onCancel() {
        Call eVar = this.httpCall;
        if (eVar == null) {
            return true;
        }
        eVar.mo20903c();
        return true;
    }

    private void signRequest(QCloudSigner qCloudSigner, HttpRequest httpRequest) throws QCloudClientException {
        QCloudCredentialProvider qCloudCredentialProvider = this.credentialProvider;
        if (qCloudCredentialProvider != null) {
            QCloudCredentials credentials = qCloudCredentialProvider.getCredentials();
            if (credentials == null) {
                throw new QCloudClientException("can't get credentials for provider : " + this.credentialProvider);
            } else if (httpRequest.getSignProvider() != null) {
                qCloudSigner.sign((QCloudHttpRequest) httpRequest, credentials);
            } else {
                throw new QCloudClientException("no source to sign");
            }
        } else {
            throw new QCloudClientException("no credentials provider");
        }
    }

    private void calculateContentMD5() throws QCloudClientException {
        RequestBody requestBody = this.httpRequest.getRequestBody();
        if (requestBody != null) {
            Buffer cVar = new Buffer();
            try {
                requestBody.writeTo(cVar);
                this.httpRequest.addHeader(HttpConstants.Header.MD5, cVar.m279u().mo193b());
                cVar.close();
            } catch (IOException e) {
                throw new QCloudClientException("calculate md5 error", e);
            }
        } else {
            throw new QCloudClientException("get md5 canceled, request body is null.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void convertResponse(Response acVar) throws QCloudClientException, QCloudServiceException {
        try {
            this.httpResponse = new HttpResponse<>(this.httpRequest, acVar);
            ResponseBodyConverter<T> responseBodyConverter = this.httpRequest.getResponseBodyConverter();
            if (responseBodyConverter instanceof ProgressBody) {
                ((ProgressBody) responseBodyConverter).setProgressListener(this.mProgressListener);
            }
            this.httpResult = new HttpResult<>(this.httpResponse, responseBodyConverter.convert(this.httpResponse));
        } finally {
            Util.m21479a(acVar.m21167g());
        }
    }
}
