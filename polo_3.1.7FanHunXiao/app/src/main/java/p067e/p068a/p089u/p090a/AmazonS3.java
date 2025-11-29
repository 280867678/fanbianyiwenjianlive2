package p067e.p068a.p089u.p090a;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.services.p010s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.p010s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.p010s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.p010s3.model.GetObjectRequest;
import com.amazonaws.services.p010s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.p010s3.model.PutObjectRequest;
import com.amazonaws.services.p010s3.model.S3Object;
import com.amazonaws.services.p010s3.model.UploadPartRequest;
import p067e.p068a.p087s.Region;
import p067e.p068a.p089u.p090a.p091d.S3DirectSpi;
import p067e.p068a.p089u.p090a.p093f.InitiateMultipartUploadResult;
import p067e.p068a.p089u.p090a.p093f.PutObjectResult;
import p067e.p068a.p089u.p090a.p093f.UploadPartResult;

/* renamed from: e.a.u.a.a */
/* loaded from: classes.dex */
public interface AmazonS3 extends S3DirectSpi {
    /* renamed from: a */
    CompleteMultipartUploadResult mo10636a(CompleteMultipartUploadRequest completeMultipartUploadRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    S3Object mo10635a(GetObjectRequest getObjectRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    InitiateMultipartUploadResult mo10634a(InitiateMultipartUploadRequest initiateMultipartUploadRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    PutObjectResult mo10633a(PutObjectRequest putObjectRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    UploadPartResult mo10632a(UploadPartRequest uploadPartRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo10637a(AbortMultipartUploadRequest abortMultipartUploadRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo10631a(Region aVar) throws IllegalArgumentException;

    /* renamed from: a */
    void mo10630a(S3ClientOptions bVar);

    /* renamed from: a */
    void mo10629a(String str);
}
