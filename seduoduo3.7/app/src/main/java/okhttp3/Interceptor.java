package okhttp3;

import java.io.IOException;

/* loaded from: classes3.dex */
public interface Interceptor {

    /* loaded from: classes3.dex */
    public interface Chain {
        /* renamed from: a */
        Connection mo2864a();

        /* renamed from: a */
        Response mo2863a(Request request) throws IOException;

        /* renamed from: b */
        int mo2861b();

        /* renamed from: c */
        int mo2860c();

        /* renamed from: d */
        int mo2859d();

        /* renamed from: y */
        Request mo2856y();
    }

    Response intercept(Chain chain) throws IOException;
}
