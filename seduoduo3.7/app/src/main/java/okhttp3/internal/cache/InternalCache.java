package okhttp3.internal.cache;

import java.io.IOException;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes3.dex */
public interface InternalCache {
    /* renamed from: a */
    CacheRequest mo2989a(Response response) throws IOException;

    /* renamed from: a */
    void mo2991a();

    /* renamed from: a */
    void mo2990a(Request request) throws IOException;

    /* renamed from: a */
    void mo2988a(Response response, Response response2);

    /* renamed from: a */
    void mo2987a(CacheStrategy cacheStrategy);

    /* renamed from: b */
    Response mo2986b(Request request) throws IOException;
}
