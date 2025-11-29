package okhttp3.internal.cache;

import java.io.IOException;
import okio.Sink;

/* loaded from: classes3.dex */
public interface CacheRequest {
    /* renamed from: a */
    Sink mo3030a() throws IOException;

    void abort();
}
