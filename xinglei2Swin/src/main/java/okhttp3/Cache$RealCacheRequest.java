package okhttp3;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.cache.CacheRequest;
import okhttp3.internal.cache.DiskLruCache.Editor;
import okio.ForwardingSink;
import okio.Sink;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u0013\b\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003R\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0012\u0010\u0002\u001a\u00060\u0003R\u00020\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lokhttp3/Cache$RealCacheRequest;", "Lokhttp3/internal/cache/CacheRequest;", "editor", "Lokhttp3/internal/cache/DiskLruCache$Editor;", "Lokhttp3/internal/cache/DiskLruCache;", "(Lokhttp3/Cache;Lokhttp3/internal/cache/DiskLruCache$Editor;)V", "body", "Lokio/Sink;", "cacheOut", "done", "", "getDone$okhttp", "()Z", "setDone$okhttp", "(Z)V", "abort", "", "okhttp"}, k = 1, mv = {1, 1, 15})
final class Cache$RealCacheRequest implements CacheRequest {
    private final Sink body = new ForwardingSink(this.cacheOut) {
        public void close() throws IOException {
            synchronized (this.this$0) {
                if (this.getDone$okhttp()) {
                    return;
                }
                this.setDone$okhttp(true);
                Cache cache = this.this$0;
                cache.setWriteSuccessCount$okhttp(cache.getWriteSuccessCount$okhttp() + 1);
                super.close();
                this.editor.commit();
            }
        }
    };
    private final Sink cacheOut = this.editor.newSink(1);
    private boolean done;
    private final Editor editor;
    final /* synthetic */ Cache this$0;

    public Cache$RealCacheRequest(@NotNull Cache cache, Editor editor) {
        Intrinsics.checkParameterIsNotNull(editor, "editor");
        this.this$0 = cache;
        this.editor = editor;
    }

    public final boolean getDone$okhttp() {
        return this.done;
    }

    public final void setDone$okhttp(boolean z) {
        this.done = z;
    }

    public void abort() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = r4.this$0;
        monitor-enter(r0);
        r1 = r4.done;	 Catch:{ all -> 0x0022 }
        if (r1 == 0) goto L_0x0009;
    L_0x0007:
        monitor-exit(r0);
        return;
    L_0x0009:
        r1 = 1;
        r4.done = r1;	 Catch:{ all -> 0x0022 }
        r2 = r4.this$0;	 Catch:{ all -> 0x0022 }
        r3 = r2.getWriteAbortCount$okhttp();	 Catch:{ all -> 0x0022 }
        r3 = r3 + r1;	 Catch:{ all -> 0x0022 }
        r2.setWriteAbortCount$okhttp(r3);	 Catch:{ all -> 0x0022 }
        monitor-exit(r0);
        r0 = r4.cacheOut;
        okhttp3.internal.Util.closeQuietly(r0);
        r0 = r4.editor;	 Catch:{ IOException -> 0x0021 }
        r0.abort();	 Catch:{ IOException -> 0x0021 }
    L_0x0021:
        return;
    L_0x0022:
        r1 = move-exception;
        monitor-exit(r0);
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Cache$RealCacheRequest.abort():void");
    }

    @NotNull
    public Sink body() {
        return this.body;
    }
}
