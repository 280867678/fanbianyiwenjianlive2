package okhttp3;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u0003\u001a\u00020\u0000J\u0016\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\t\u001a\u00020\u0000J\u0006\u0010\n\u001a\u00020\u0000J\u0006\u0010\u000b\u001a\u00020\u0000J\u0006\u0010\f\u001a\u00020\u0000J\f\u0010\u0014\u001a\u00020\u0006*\u00020\u0015H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lokhttp3/CacheControl$Builder;", "", "()V", "immutable", "", "maxAgeSeconds", "", "maxStaleSeconds", "minFreshSeconds", "noCache", "noStore", "noTransform", "onlyIfCached", "build", "Lokhttp3/CacheControl;", "maxAge", "timeUnit", "Ljava/util/concurrent/TimeUnit;", "maxStale", "minFresh", "clampToInt", "", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class CacheControl$Builder {
    private boolean immutable;
    private int maxAgeSeconds = -1;
    private int maxStaleSeconds = -1;
    private int minFreshSeconds = -1;
    private boolean noCache;
    private boolean noStore;
    private boolean noTransform;
    private boolean onlyIfCached;

    private final int clampToInt(long j) {
        return j > ((long) 2147483647) ? Integer.MAX_VALUE : (int) j;
    }

    @NotNull
    public final CacheControl$Builder noCache() {
        this.noCache = true;
        return this;
    }

    @NotNull
    public final CacheControl$Builder noStore() {
        this.noStore = true;
        return this;
    }

    @NotNull
    public final CacheControl$Builder maxAge(int i, @NotNull TimeUnit timeUnit) {
        Intrinsics.checkParameterIsNotNull(timeUnit, "timeUnit");
        if ((i >= 0 ? 1 : null) != null) {
            this.maxAgeSeconds = clampToInt(timeUnit.toSeconds((long) i));
            return this;
        }
        timeUnit = new StringBuilder();
        timeUnit.append("maxAge < 0: ");
        timeUnit.append(i);
        throw new IllegalArgumentException(timeUnit.toString().toString());
    }

    @NotNull
    public final CacheControl$Builder maxStale(int i, @NotNull TimeUnit timeUnit) {
        Intrinsics.checkParameterIsNotNull(timeUnit, "timeUnit");
        if ((i >= 0 ? 1 : null) != null) {
            this.maxStaleSeconds = clampToInt(timeUnit.toSeconds((long) i));
            return this;
        }
        timeUnit = new StringBuilder();
        timeUnit.append("maxStale < 0: ");
        timeUnit.append(i);
        throw new IllegalArgumentException(timeUnit.toString().toString());
    }

    @NotNull
    public final CacheControl$Builder minFresh(int i, @NotNull TimeUnit timeUnit) {
        Intrinsics.checkParameterIsNotNull(timeUnit, "timeUnit");
        if ((i >= 0 ? 1 : null) != null) {
            this.minFreshSeconds = clampToInt(timeUnit.toSeconds((long) i));
            return this;
        }
        timeUnit = new StringBuilder();
        timeUnit.append("minFresh < 0: ");
        timeUnit.append(i);
        throw new IllegalArgumentException(timeUnit.toString().toString());
    }

    @NotNull
    public final CacheControl$Builder onlyIfCached() {
        this.onlyIfCached = true;
        return this;
    }

    @NotNull
    public final CacheControl$Builder noTransform() {
        this.noTransform = true;
        return this;
    }

    @NotNull
    public final CacheControl$Builder immutable() {
        this.immutable = true;
        return this;
    }

    @NotNull
    public final CacheControl build() {
        return new CacheControl(this.noCache, this.noStore, this.maxAgeSeconds, -1, false, false, false, this.maxStaleSeconds, this.minFreshSeconds, this.onlyIfCached, this.noTransform, this.immutable, null, null);
    }
}
