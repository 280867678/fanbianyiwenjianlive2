package com.tencent.cos.xml;

import android.content.Context;
import com.tencent.cos.xml.common.Range;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.exception.CosXmlServiceException;
import com.tencent.cos.xml.listener.CosXmlResultListener;
import com.tencent.cos.xml.model.CosXmlRequest;
import com.tencent.cos.xml.model.CosXmlResult;
import com.tencent.cos.xml.model.object.AbortMultiUploadRequest;
import com.tencent.cos.xml.model.object.AbortMultiUploadResult;
import com.tencent.cos.xml.model.object.AppendObjectRequest;
import com.tencent.cos.xml.model.object.CompleteMultiUploadRequest;
import com.tencent.cos.xml.model.object.CompleteMultiUploadResult;
import com.tencent.cos.xml.model.object.DeleteObjectRequest;
import com.tencent.cos.xml.model.object.DeleteObjectResult;
import com.tencent.cos.xml.model.object.GetObjectRequest;
import com.tencent.cos.xml.model.object.GetObjectResult;
import com.tencent.cos.xml.model.object.InitMultipartUploadRequest;
import com.tencent.cos.xml.model.object.InitMultipartUploadResult;
import com.tencent.cos.xml.model.object.ListPartsRequest;
import com.tencent.cos.xml.model.object.ListPartsResult;
import com.tencent.cos.xml.model.object.PutObjectRequest;
import com.tencent.cos.xml.model.object.PutObjectResult;
import com.tencent.cos.xml.model.object.UploadPartRequest;
import com.tencent.cos.xml.model.object.UploadPartResult;
import com.tencent.cos.xml.transfer.ResponseFileBodySerializer;
import com.tencent.cos.xml.transfer.ResponseXmlS3BodySerializer;
import com.tencent.qcloud.core.auth.QCloudCredentialProvider;
import com.tencent.qcloud.core.common.QCloudClientException;
import com.tencent.qcloud.core.common.QCloudResultListener;
import com.tencent.qcloud.core.common.QCloudServiceException;
import com.tencent.qcloud.core.http.HttpConstants;
import com.tencent.qcloud.core.http.HttpResult;
import com.tencent.qcloud.core.http.HttpTask;
import com.tencent.qcloud.core.http.QCloudHttpClient;
import com.tencent.qcloud.core.http.QCloudHttpRequest;
import com.tencent.qcloud.core.http.ResponseBodyConverter;
import com.tencent.qcloud.core.logger.QCloudLogger;

/* loaded from: classes.dex */
public class CosXmlSimpleService implements SimpleCosXml {
    public static String appCachePath;
    protected String appid;
    protected QCloudCredentialProvider credentialProvider;
    protected String region;
    protected String scheme;
    protected String tag = "CosXml";
    protected QCloudHttpClient client = QCloudHttpClient.getDefault();

    public CosXmlSimpleService(Context context, CosXmlServiceConfig cosXmlServiceConfig, QCloudCredentialProvider qCloudCredentialProvider) {
        QCloudLogger.setUp(context);
        appCachePath = context.getExternalCacheDir().getPath();
        this.client.addVerifiedHost("*.myqcloud.com");
        this.client.setDebuggable(cosXmlServiceConfig.isDebuggable());
        this.scheme = cosXmlServiceConfig.getProtocol();
        this.region = cosXmlServiceConfig.getRegion();
        this.appid = cosXmlServiceConfig.getAppid();
        this.credentialProvider = qCloudCredentialProvider;
    }

    protected <T1 extends CosXmlRequest, T2 extends CosXmlResult> QCloudHttpRequest buildHttpRequest(T1 t1, T2 t2) throws CosXmlClientException {
        t1.checkParameters();
        String host = t1.getHost(this.appid, this.region);
        QCloudHttpRequest.Builder signer = new QCloudHttpRequest.Builder().method(t1.getMethod()).scheme(this.scheme).host(host).path(t1.getPath()).addHeader(HttpConstants.Header.HOST, host).userAgent(CosXmlServiceConfig.DEFAULT_USER_AGENT).tag((Object) this.tag).signer("CosXmlSigner", t1.getSignSourceProvider());
        signer.query(t1.getQueryString());
        signer.addHeaders(t1.getRequestHeaders());
        if (t1.isNeedMD5()) {
            signer.contentMD5();
        }
        if (t1.getRequestBody() != null) {
            signer.body(t1.getRequestBody());
        }
        if (t1 instanceof GetObjectRequest) {
            GetObjectRequest getObjectRequest = (GetObjectRequest) t1;
            String downloadPath = getObjectRequest.getDownloadPath();
            Range range = getObjectRequest.getRange();
            long j = 0;
            if (range != null) {
                j = range.getStart();
            }
            signer.converter((ResponseBodyConverter) new ResponseFileBodySerializer((GetObjectResult) t2, downloadPath, j));
        } else {
            signer.converter((ResponseBodyConverter) new ResponseXmlS3BodySerializer(t2));
        }
        return signer.build();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <T1 extends CosXmlRequest, T2 extends CosXmlResult> T2 execute(T1 t1, T2 t2) throws CosXmlClientException, CosXmlServiceException {
        try {
            HttpTask resolveRequest = this.client.resolveRequest(buildHttpRequest(t1, t2), this.credentialProvider);
            t1.setTask(resolveRequest);
            if (t1 instanceof AppendObjectRequest) {
                resolveRequest.addProgressListener(((AppendObjectRequest) t1).getProgressListener());
            } else if (t1 instanceof PutObjectRequest) {
                resolveRequest.addProgressListener(((PutObjectRequest) t1).getProgressListener());
            } else if (t1 instanceof UploadPartRequest) {
                resolveRequest.addProgressListener(((UploadPartRequest) t1).getProgressListener());
            } else if (t1 instanceof GetObjectRequest) {
                resolveRequest.addProgressListener(((GetObjectRequest) t1).getProgressListener());
            }
            return (T2) ((CosXmlResult) resolveRequest.executeNow().content());
        } catch (QCloudClientException e) {
            throw new CosXmlClientException(e);
        } catch (QCloudServiceException e2) {
            throw ((CosXmlServiceException) e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <T1 extends CosXmlRequest, T2 extends CosXmlResult> void schedule(final T1 t1, T2 t2, final CosXmlResultListener cosXmlResultListener) {
        Object obj = new QCloudResultListener<HttpResult<T2>>() { // from class: com.tencent.cos.xml.CosXmlSimpleService.1
            public void onSuccess(HttpResult<T2> httpResult) {
                cosXmlResultListener.onSuccess(t1, (CosXmlResult) httpResult.content());
            }

            @Override // com.tencent.qcloud.core.common.QCloudResultListener
            public void onFailure(QCloudClientException qCloudClientException, QCloudServiceException qCloudServiceException) {
                if (qCloudClientException != null) {
                    cosXmlResultListener.onFail(t1, new CosXmlClientException(qCloudClientException), null);
                } else {
                    cosXmlResultListener.onFail(t1, null, (CosXmlServiceException) qCloudServiceException);
                }
            }
        };
        try {
            HttpTask resolveRequest = this.client.resolveRequest(buildHttpRequest(t1, t2), this.credentialProvider);
            t1.setTask(resolveRequest);
            if (t1 instanceof AppendObjectRequest) {
                resolveRequest.addProgressListener(((AppendObjectRequest) t1).getProgressListener());
            } else if (t1 instanceof PutObjectRequest) {
                resolveRequest.addProgressListener(((PutObjectRequest) t1).getProgressListener());
            } else if (t1 instanceof UploadPartRequest) {
                resolveRequest.addProgressListener(((UploadPartRequest) t1).getProgressListener());
            } else if (t1 instanceof GetObjectRequest) {
                resolveRequest.addProgressListener(((GetObjectRequest) t1).getProgressListener());
            }
            resolveRequest.schedule().addResultListener(obj);
        } catch (QCloudClientException e) {
            cosXmlResultListener.onFail(t1, new CosXmlClientException(e), null);
        }
    }

    public String getAccessUrl(CosXmlRequest cosXmlRequest) {
        String host = cosXmlRequest.getHost(this.appid, this.region);
        String path = cosXmlRequest.getPath();
        return host + path;
    }

    @Override // com.tencent.cos.xml.SimpleCosXml
    public InitMultipartUploadResult initMultipartUpload(InitMultipartUploadRequest initMultipartUploadRequest) throws CosXmlClientException, CosXmlServiceException {
        return (InitMultipartUploadResult) execute(initMultipartUploadRequest, new InitMultipartUploadResult());
    }

    @Override // com.tencent.cos.xml.SimpleCosXml
    public void initMultipartUploadAsync(InitMultipartUploadRequest initMultipartUploadRequest, CosXmlResultListener cosXmlResultListener) {
        schedule(initMultipartUploadRequest, new InitMultipartUploadResult(), cosXmlResultListener);
    }

    @Override // com.tencent.cos.xml.SimpleCosXml
    public ListPartsResult listParts(ListPartsRequest listPartsRequest) throws CosXmlClientException, CosXmlServiceException {
        return (ListPartsResult) execute(listPartsRequest, new ListPartsResult());
    }

    @Override // com.tencent.cos.xml.SimpleCosXml
    public void listPartsAsync(ListPartsRequest listPartsRequest, CosXmlResultListener cosXmlResultListener) {
        schedule(listPartsRequest, new ListPartsResult(), cosXmlResultListener);
    }

    @Override // com.tencent.cos.xml.SimpleCosXml
    public UploadPartResult uploadPart(UploadPartRequest uploadPartRequest) throws CosXmlClientException, CosXmlServiceException {
        return (UploadPartResult) execute(uploadPartRequest, new UploadPartResult());
    }

    @Override // com.tencent.cos.xml.SimpleCosXml
    public void uploadPartAsync(UploadPartRequest uploadPartRequest, CosXmlResultListener cosXmlResultListener) {
        schedule(uploadPartRequest, new UploadPartResult(), cosXmlResultListener);
    }

    @Override // com.tencent.cos.xml.SimpleCosXml
    public AbortMultiUploadResult abortMultiUpload(AbortMultiUploadRequest abortMultiUploadRequest) throws CosXmlClientException, CosXmlServiceException {
        return (AbortMultiUploadResult) execute(abortMultiUploadRequest, new AbortMultiUploadResult());
    }

    @Override // com.tencent.cos.xml.SimpleCosXml
    public void abortMultiUploadAsync(AbortMultiUploadRequest abortMultiUploadRequest, CosXmlResultListener cosXmlResultListener) {
        schedule(abortMultiUploadRequest, new AbortMultiUploadResult(), cosXmlResultListener);
    }

    @Override // com.tencent.cos.xml.SimpleCosXml
    public CompleteMultiUploadResult completeMultiUpload(CompleteMultiUploadRequest completeMultiUploadRequest) throws CosXmlClientException, CosXmlServiceException {
        CompleteMultiUploadResult completeMultiUploadResult = new CompleteMultiUploadResult();
        completeMultiUploadResult.accessUrl = getAccessUrl(completeMultiUploadRequest);
        return (CompleteMultiUploadResult) execute(completeMultiUploadRequest, completeMultiUploadResult);
    }

    @Override // com.tencent.cos.xml.SimpleCosXml
    public void completeMultiUploadAsync(CompleteMultiUploadRequest completeMultiUploadRequest, CosXmlResultListener cosXmlResultListener) {
        CompleteMultiUploadResult completeMultiUploadResult = new CompleteMultiUploadResult();
        completeMultiUploadResult.accessUrl = getAccessUrl(completeMultiUploadRequest);
        schedule(completeMultiUploadRequest, completeMultiUploadResult, cosXmlResultListener);
    }

    @Override // com.tencent.cos.xml.SimpleCosXml
    public DeleteObjectResult deleteObject(DeleteObjectRequest deleteObjectRequest) throws CosXmlClientException, CosXmlServiceException {
        return (DeleteObjectResult) execute(deleteObjectRequest, new DeleteObjectResult());
    }

    @Override // com.tencent.cos.xml.SimpleCosXml
    public void deleteObjectAsync(DeleteObjectRequest deleteObjectRequest, CosXmlResultListener cosXmlResultListener) {
        schedule(deleteObjectRequest, new DeleteObjectResult(), cosXmlResultListener);
    }

    @Override // com.tencent.cos.xml.SimpleCosXml
    public GetObjectResult getObject(GetObjectRequest getObjectRequest) throws CosXmlClientException, CosXmlServiceException {
        return (GetObjectResult) execute(getObjectRequest, new GetObjectResult());
    }

    @Override // com.tencent.cos.xml.SimpleCosXml
    public void getObjectAsync(GetObjectRequest getObjectRequest, CosXmlResultListener cosXmlResultListener) {
        schedule(getObjectRequest, new GetObjectResult(), cosXmlResultListener);
    }

    @Override // com.tencent.cos.xml.SimpleCosXml
    public PutObjectResult putObject(PutObjectRequest putObjectRequest) throws CosXmlClientException, CosXmlServiceException {
        PutObjectResult putObjectResult = new PutObjectResult();
        putObjectResult.accessUrl = getAccessUrl(putObjectRequest);
        return (PutObjectResult) execute(putObjectRequest, putObjectResult);
    }

    @Override // com.tencent.cos.xml.SimpleCosXml
    public void putObjectAsync(PutObjectRequest putObjectRequest, CosXmlResultListener cosXmlResultListener) {
        PutObjectResult putObjectResult = new PutObjectResult();
        putObjectResult.accessUrl = getAccessUrl(putObjectRequest);
        schedule(putObjectRequest, putObjectResult, cosXmlResultListener);
    }

    @Override // com.tencent.cos.xml.SimpleCosXml
    public void cancel(CosXmlRequest cosXmlRequest) {
        if (cosXmlRequest != null && cosXmlRequest.getHttpTask() != null) {
            cosXmlRequest.getHttpTask().cancel();
        }
    }

    @Override // com.tencent.cos.xml.SimpleCosXml
    public void cancelAll() {
        for (HttpTask httpTask : this.client.getTasksByTag(this.tag)) {
            httpTask.cancel();
        }
    }

    @Override // com.tencent.cos.xml.SimpleCosXml
    public void release() {
        cancelAll();
    }
}
