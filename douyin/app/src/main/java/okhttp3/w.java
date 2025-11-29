package okhttp3;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* compiled from: Interceptor.java */
/* loaded from: classes2.dex */
public interface w {

    /* compiled from: Interceptor.java */
    /* loaded from: classes2.dex */
    public interface a {
        int a();

        d0 a(b0 b0Var) throws IOException;

        a a(int i, TimeUnit timeUnit);

        int b();

        a b(int i, TimeUnit timeUnit);

        @Nullable
        j c();

        a c(int i, TimeUnit timeUnit);

        e call();

        int d();

        b0 x();
    }

    d0 a(a aVar) throws IOException;
}
