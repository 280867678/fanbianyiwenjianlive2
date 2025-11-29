package e.a.t;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import e.a.t.b;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Random;

/* compiled from: PredefinedRetryPolicies.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final e.a.t.b f7741a = new e.a.t.b(b.AbstractC0069b.f7753a, b.a.f7752a, 0, false);

    /* renamed from: c  reason: collision with root package name */
    public static final b.AbstractC0069b f7743c = new c();

    /* renamed from: d  reason: collision with root package name */
    public static final b.a f7744d = new b(100, 20000);

    /* renamed from: b  reason: collision with root package name */
    public static final e.a.t.b f7742b = a();

    /* compiled from: PredefinedRetryPolicies.java */
    /* loaded from: classes.dex */
    public static final class b implements b.a {

        /* renamed from: b  reason: collision with root package name */
        public final Random f7745b;

        /* renamed from: c  reason: collision with root package name */
        public final int f7746c;

        /* renamed from: d  reason: collision with root package name */
        public final int f7747d;

        @Override // e.a.t.b.a
        public final long a(e.a.b bVar, AmazonClientException amazonClientException, int i2) {
            if (i2 <= 0) {
                return 0L;
            }
            return this.f7745b.nextInt(Math.min(this.f7747d, (1 << i2) * this.f7746c));
        }

        public b(int i2, int i3) {
            this.f7745b = new Random();
            this.f7746c = i2;
            this.f7747d = i3;
        }
    }

    /* compiled from: PredefinedRetryPolicies.java */
    /* loaded from: classes.dex */
    public static class c implements b.AbstractC0069b {
        @Override // e.a.t.b.AbstractC0069b
        public boolean a(e.a.b bVar, AmazonClientException amazonClientException, int i2) {
            if ((amazonClientException.getCause() instanceof IOException) && !(amazonClientException.getCause() instanceof InterruptedIOException)) {
                return true;
            }
            if (!(amazonClientException instanceof AmazonServiceException)) {
                return false;
            }
            AmazonServiceException amazonServiceException = (AmazonServiceException) amazonClientException;
            int statusCode = amazonServiceException.getStatusCode();
            return statusCode == 500 || statusCode == 503 || statusCode == 502 || statusCode == 504 || e.a.t.c.b(amazonServiceException) || e.a.t.c.a(amazonServiceException);
        }
    }

    static {
        b();
    }

    public static e.a.t.b a() {
        return new e.a.t.b(f7743c, f7744d, 3, true);
    }

    public static e.a.t.b b() {
        return new e.a.t.b(f7743c, f7744d, 10, true);
    }
}
