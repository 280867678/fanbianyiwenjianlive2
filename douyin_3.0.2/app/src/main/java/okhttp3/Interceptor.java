package okhttp3;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* renamed from: okhttp3.w */
/* loaded from: classes2.dex */
public interface Interceptor {

    /* compiled from: Interceptor.java */
    /* renamed from: okhttp3.w$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6515a {
        /* renamed from: a */
        C6410ab mo951a();

        /* renamed from: a */
        C6415ad mo949a(C6410ab abVar) throws IOException;

        /* renamed from: a */
        AbstractC6515a mo950a(int i, TimeUnit timeUnit);

        @Nullable
        /* renamed from: b */
        Connection mo948b();

        /* renamed from: b */
        AbstractC6515a mo947b(int i, TimeUnit timeUnit);

        /* renamed from: c */
        AbstractC6431e mo946c();

        /* renamed from: c */
        AbstractC6515a mo945c(int i, TimeUnit timeUnit);

        /* renamed from: d */
        int mo944d();

        /* renamed from: e */
        int mo943e();

        /* renamed from: f */
        int mo942f();
    }

    /* renamed from: a */
    C6415ad mo544a(AbstractC6515a aVar) throws IOException;
}
