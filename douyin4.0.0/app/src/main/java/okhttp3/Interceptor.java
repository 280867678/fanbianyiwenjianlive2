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
    public interface AbstractC7583a {
        /* renamed from: a */
        C7478ab mo951a();

        /* renamed from: a */
        C7483ad mo949a(C7478ab abVar) throws IOException;

        /* renamed from: a */
        AbstractC7583a mo950a(int i, TimeUnit timeUnit);

        @Nullable
        /* renamed from: b */
        Connection mo948b();

        /* renamed from: b */
        AbstractC7583a mo947b(int i, TimeUnit timeUnit);

        /* renamed from: c */
        AbstractC7499e mo946c();

        /* renamed from: c */
        AbstractC7583a mo945c(int i, TimeUnit timeUnit);

        /* renamed from: d */
        int mo944d();

        /* renamed from: e */
        int mo943e();

        /* renamed from: f */
        int mo942f();
    }

    /* renamed from: a */
    C7483ad mo544a(AbstractC7583a aVar) throws IOException;
}
