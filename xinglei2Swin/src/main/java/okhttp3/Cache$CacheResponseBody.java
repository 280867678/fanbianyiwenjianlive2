package okhttp3;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okhttp3.internal.cache.DiskLruCache.Snapshot;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B'\b\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003R\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\b\u0010\u0007\u001a\u00020\rH\u0016J\n\u0010\u0005\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\nH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0002\u001a\u00060\u0003R\u00020\u0004X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lokhttp3/Cache$CacheResponseBody;", "Lokhttp3/ResponseBody;", "snapshot", "Lokhttp3/internal/cache/DiskLruCache$Snapshot;", "Lokhttp3/internal/cache/DiskLruCache;", "contentType", "", "contentLength", "(Lokhttp3/internal/cache/DiskLruCache$Snapshot;Ljava/lang/String;Ljava/lang/String;)V", "bodySource", "Lokio/BufferedSource;", "getSnapshot$okhttp", "()Lokhttp3/internal/cache/DiskLruCache$Snapshot;", "", "Lokhttp3/MediaType;", "source", "okhttp"}, k = 1, mv = {1, 1, 15})
final class Cache$CacheResponseBody extends ResponseBody {
    private final BufferedSource bodySource;
    private final String contentLength;
    private final String contentType;
    @NotNull
    private final Snapshot snapshot;

    @NotNull
    public final Snapshot getSnapshot$okhttp() {
        return this.snapshot;
    }

    public Cache$CacheResponseBody(@NotNull Snapshot snapshot, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkParameterIsNotNull(snapshot, "snapshot");
        this.snapshot = snapshot;
        this.contentType = str;
        this.contentLength = str2;
        snapshot = this.snapshot.getSource(1);
        this.bodySource = Okio.buffer(new ForwardingSource(snapshot, snapshot) {
            final /* synthetic */ Source $source;

            public void close() throws IOException {
                this.getSnapshot$okhttp().close();
                super.close();
            }
        });
    }

    @Nullable
    public MediaType contentType() {
        String str = this.contentType;
        return str != null ? MediaType.Companion.parse(str) : null;
    }

    public long contentLength() {
        String str = this.contentLength;
        return str != null ? Util.toLongOrDefault(str, -1) : -1;
    }

    @NotNull
    public BufferedSource source() {
        return this.bodySource;
    }
}
