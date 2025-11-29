package okhttp3;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* renamed from: okhttp3.w */
/* loaded from: classes3.dex */
public interface AbstractC20158w {

    /* renamed from: okhttp3.w$a */
    /* loaded from: classes3.dex */
    public interface AbstractC20159a {
        /* renamed from: a */
        C19971ab mo7636a();

        /* renamed from: a */
        C19977ad mo7634a(C19971ab abVar) throws IOException;

        /* renamed from: a */
        AbstractC20159a mo7635a(int i, TimeUnit timeUnit);

        @Nullable
        /* renamed from: b */
        AbstractC20132j mo7633b();

        /* renamed from: b */
        AbstractC20159a mo7632b(int i, TimeUnit timeUnit);

        /* renamed from: c */
        AbstractC19999e mo7631c();

        /* renamed from: c */
        AbstractC20159a mo7630c(int i, TimeUnit timeUnit);

        /* renamed from: d */
        int mo7629d();

        /* renamed from: e */
        int mo7628e();

        /* renamed from: f */
        int mo7627f();
    }

    C19977ad intercept(AbstractC20159a aVar) throws IOException;
}
