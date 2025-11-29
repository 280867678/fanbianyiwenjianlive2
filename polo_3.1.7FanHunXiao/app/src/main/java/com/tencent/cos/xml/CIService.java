package com.tencent.cos.xml;

import android.content.Context;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.exception.CosXmlServiceException;
import com.tencent.cos.xml.model.p038ci.DeleteBucketDPStateRequest;
import com.tencent.cos.xml.model.p038ci.DeleteBucketDPStateResult;
import com.tencent.cos.xml.model.p038ci.GetBucketDPStateRequest;
import com.tencent.cos.xml.model.p038ci.GetBucketDPStateResult;
import com.tencent.cos.xml.model.p038ci.PutBucketDPStateRequest;
import com.tencent.cos.xml.model.p038ci.PutBucketDPStateResult;
import com.tencent.qcloud.core.auth.COSXmlSigner;
import com.tencent.qcloud.core.auth.QCloudCredentialProvider;
import com.tencent.qcloud.core.auth.SignerFactory;

/* loaded from: classes2.dex */
public class CIService extends CosXmlService {

    /* renamed from: com.tencent.cos.xml.CIService$b */
    /* loaded from: classes2.dex */
    public static class C3316b extends COSXmlSigner {
        public C3316b() {
        }

        @Override // com.tencent.qcloud.core.auth.COSXmlSigner
        public String getSessionTokenKey() {
            return "x-ci-security-token";
        }
    }

    public CIService(Context context, CosXmlServiceConfig cosXmlServiceConfig, QCloudCredentialProvider qCloudCredentialProvider) {
        super(context, cosXmlServiceConfig, qCloudCredentialProvider);
        this.signerType = "CISigner";
        SignerFactory.registerSigner(this.signerType, new C3316b());
    }

    public DeleteBucketDPStateResult deleteBucketDocumentPreviewState(DeleteBucketDPStateRequest deleteBucketDPStateRequest) throws CosXmlClientException, CosXmlServiceException {
        return (DeleteBucketDPStateResult) execute(deleteBucketDPStateRequest, new DeleteBucketDPStateResult());
    }

    public GetBucketDPStateResult getBucketDocumentPreviewState(GetBucketDPStateRequest getBucketDPStateRequest) throws CosXmlClientException, CosXmlServiceException {
        return (GetBucketDPStateResult) execute(getBucketDPStateRequest, new GetBucketDPStateResult());
    }

    public PutBucketDPStateResult putBucketDocumentPreviewState(PutBucketDPStateRequest putBucketDPStateRequest) throws CosXmlClientException, CosXmlServiceException {
        return (PutBucketDPStateResult) execute(putBucketDPStateRequest, new PutBucketDPStateResult());
    }
}
