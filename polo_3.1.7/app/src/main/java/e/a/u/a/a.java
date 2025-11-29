package e.a.u.a;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.services.s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.s3.model.GetObjectRequest;
import com.amazonaws.services.s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.services.s3.model.UploadPartRequest;
import e.a.u.a.d.o;
import e.a.u.a.f.e;
import e.a.u.a.f.j;
import e.a.u.a.f.q;

/* compiled from: AmazonS3.java */
/* loaded from: classes.dex */
public interface a extends o {
    CompleteMultipartUploadResult a(CompleteMultipartUploadRequest completeMultipartUploadRequest) throws AmazonClientException, AmazonServiceException;

    S3Object a(GetObjectRequest getObjectRequest) throws AmazonClientException, AmazonServiceException;

    e a(InitiateMultipartUploadRequest initiateMultipartUploadRequest) throws AmazonClientException, AmazonServiceException;

    j a(PutObjectRequest putObjectRequest) throws AmazonClientException, AmazonServiceException;

    q a(UploadPartRequest uploadPartRequest) throws AmazonClientException, AmazonServiceException;

    void a(AbortMultipartUploadRequest abortMultipartUploadRequest) throws AmazonClientException, AmazonServiceException;

    void a(e.a.s.a aVar) throws IllegalArgumentException;

    void a(b bVar);

    void a(String str);
}
