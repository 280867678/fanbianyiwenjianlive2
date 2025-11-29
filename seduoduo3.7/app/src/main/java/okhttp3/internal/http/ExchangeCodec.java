package okhttp3.internal.http;

import java.io.IOException;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.connection.RealConnection;
import okio.Sink;
import okio.Source;

/* loaded from: classes3.dex */
public interface ExchangeCodec {
    /* renamed from: a */
    Response.Builder mo2743a(boolean z) throws IOException;

    /* renamed from: a */
    RealConnection mo2748a();

    /* renamed from: a */
    Sink mo2745a(Request request, long j) throws IOException;

    /* renamed from: a */
    Source mo2744a(Response response) throws IOException;

    /* renamed from: a */
    void mo2746a(Request request) throws IOException;

    /* renamed from: b */
    long mo2740b(Response response) throws IOException;

    /* renamed from: b */
    void mo2742b() throws IOException;

    /* renamed from: c */
    void mo2739c() throws IOException;

    void cancel();
}
