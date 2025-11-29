package p067e.p068a.p089u.p090a.p091d;

import com.amazonaws.AmazonClientException;
import com.amazonaws.services.p010s3.model.AmazonS3Exception;
import p067e.p068a.AmazonWebServiceRequest;
import p067e.p068a.p088t.RetryPolicy;

/* renamed from: e.a.u.a.d.c */
/* loaded from: classes.dex */
public class CompleteMultipartUploadRetryCondition implements RetryPolicy.AbstractC3938b {

    /* renamed from: b */
    public final int f12010b;

    public CompleteMultipartUploadRetryCondition() {
        this(3);
    }

    @Override // p067e.p068a.p088t.RetryPolicy.AbstractC3938b
    /* renamed from: a */
    public boolean mo10612a(AmazonWebServiceRequest bVar, AmazonClientException amazonClientException, int i) {
        return (amazonClientException instanceof AmazonS3Exception) && m10613a((AmazonS3Exception) amazonClientException) && i < this.f12010b;
    }

    public CompleteMultipartUploadRetryCondition(int i) {
        this.f12010b = i;
    }

    /* renamed from: a */
    public boolean m10613a(AmazonS3Exception amazonS3Exception) {
        return (amazonS3Exception == null || amazonS3Exception.getErrorCode() == null || amazonS3Exception.getErrorMessage() == null || !amazonS3Exception.getErrorCode().contains("InternalError") || !amazonS3Exception.getErrorMessage().contains("Please try again.")) ? false : true;
    }
}
