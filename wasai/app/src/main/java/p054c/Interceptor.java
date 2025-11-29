package p054c;

import java.io.IOException;
import javax.annotation.Nullable;

/* renamed from: c.u */
/* loaded from: classes.dex */
public interface Interceptor {

    /* compiled from: Interceptor.java */
    /* renamed from: c.u$a */
    /* loaded from: classes.dex */
    public interface AbstractC0895a {
        /* renamed from: a */
        Request mo20973a();

        /* renamed from: a */
        Response mo20972a(Request aaVar) throws IOException;

        @Nullable
        /* renamed from: b */
        Connection mo20971b();
    }

    Response intercept(AbstractC0895a aVar) throws IOException;
}
