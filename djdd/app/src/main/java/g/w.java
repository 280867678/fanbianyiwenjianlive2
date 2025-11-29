package g;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* compiled from: Interceptor.java */
/* loaded from: classes.dex */
public interface w {

    /* compiled from: Interceptor.java */
    /* loaded from: classes.dex */
    public interface a {
        c0 W();

        int a();

        e0 a(c0 c0Var) throws IOException;

        a a(int i2, TimeUnit timeUnit);

        int b();

        a b(int i2, TimeUnit timeUnit);

        @Nullable
        j c();

        a c(int i2, TimeUnit timeUnit);

        e call();

        int d();
    }

    e0 a(a aVar) throws IOException;
}
