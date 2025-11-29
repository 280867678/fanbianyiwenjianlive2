package e.a.u.a.d;

import com.amazonaws.AmazonClientException;
import com.amazonaws.services.s3.model.AmazonS3Exception;
import e.a.t.b;

/* compiled from: CompleteMultipartUploadRetryCondition.java */
/* loaded from: classes.dex */
public class c implements b.AbstractC0069b {

    /* renamed from: b  reason: collision with root package name */
    public final int f7768b;

    public c() {
        this(3);
    }

    @Override // e.a.t.b.AbstractC0069b
    public boolean a(e.a.b bVar, AmazonClientException amazonClientException, int i2) {
        return (amazonClientException instanceof AmazonS3Exception) && a((AmazonS3Exception) amazonClientException) && i2 < this.f7768b;
    }

    public c(int i2) {
        this.f7768b = i2;
    }

    public boolean a(AmazonS3Exception amazonS3Exception) {
        return (amazonS3Exception == null || amazonS3Exception.getErrorCode() == null || amazonS3Exception.getErrorMessage() == null || !amazonS3Exception.getErrorCode().contains("InternalError") || !amazonS3Exception.getErrorMessage().contains("Please try again.")) ? false : true;
    }
}
