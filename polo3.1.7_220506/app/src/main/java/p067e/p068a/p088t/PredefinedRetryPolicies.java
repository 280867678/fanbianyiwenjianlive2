package p067e.p068a.p088t;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Random;
import p067e.p068a.AmazonWebServiceRequest;
import p067e.p068a.p088t.RetryPolicy;

/* renamed from: e.a.t.a */
/* loaded from: classes.dex */
public class PredefinedRetryPolicies {

    /* renamed from: a */
    public static final RetryPolicy f11983a = new RetryPolicy(RetryPolicy.AbstractC3938b.f11995a, RetryPolicy.AbstractC3936a.f11994a, 0, false);

    /* renamed from: c */
    public static final RetryPolicy.AbstractC3938b f11985c = new C3935c();

    /* renamed from: d */
    public static final RetryPolicy.AbstractC3936a f11986d = new C3934b(100, 20000);

    /* renamed from: b */
    public static final RetryPolicy f11984b = m10647a();

    /* compiled from: PredefinedRetryPolicies.java */
    /* renamed from: e.a.t.a$b */
    /* loaded from: classes.dex */
    public static final class C3934b implements RetryPolicy.AbstractC3936a {

        /* renamed from: b */
        public final Random f11987b;

        /* renamed from: c */
        public final int f11988c;

        /* renamed from: d */
        public final int f11989d;

        @Override // p067e.p068a.p088t.RetryPolicy.AbstractC3936a
        /* renamed from: a */
        public final long mo10641a(AmazonWebServiceRequest bVar, AmazonClientException amazonClientException, int i) {
            if (i <= 0) {
                return 0L;
            }
            return this.f11987b.nextInt(Math.min(this.f11989d, (1 << i) * this.f11988c));
        }

        public C3934b(int i, int i2) {
            this.f11987b = new Random();
            this.f11988c = i;
            this.f11989d = i2;
        }
    }

    /* compiled from: PredefinedRetryPolicies.java */
    /* renamed from: e.a.t.a$c */
    /* loaded from: classes.dex */
    public static class C3935c implements RetryPolicy.AbstractC3938b {
        @Override // p067e.p068a.p088t.RetryPolicy.AbstractC3938b
        /* renamed from: a */
        public boolean mo10612a(AmazonWebServiceRequest bVar, AmazonClientException amazonClientException, int i) {
            if ((amazonClientException.getCause() instanceof IOException) && !(amazonClientException.getCause() instanceof InterruptedIOException)) {
                return true;
            }
            if (!(amazonClientException instanceof AmazonServiceException)) {
                return false;
            }
            AmazonServiceException amazonServiceException = (AmazonServiceException) amazonClientException;
            int statusCode = amazonServiceException.getStatusCode();
            return statusCode == 500 || statusCode == 503 || statusCode == 502 || statusCode == 504 || RetryUtils.m10638b(amazonServiceException) || RetryUtils.m10640a(amazonServiceException);
        }
    }

    static {
        m10646b();
    }

    /* renamed from: a */
    public static RetryPolicy m10647a() {
        return new RetryPolicy(f11985c, f11986d, 3, true);
    }

    /* renamed from: b */
    public static RetryPolicy m10646b() {
        return new RetryPolicy(f11985c, f11986d, 10, true);
    }
}
