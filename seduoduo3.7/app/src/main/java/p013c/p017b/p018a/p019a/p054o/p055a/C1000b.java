package p013c.p017b.p018a.p019a.p054o.p055a;

import com.google.android.exoplayer2.upstream.cache.CacheSpan;
import com.google.android.exoplayer2.upstream.cache.LeastRecentlyUsedCacheEvictor;
import java.util.Comparator;

/* compiled from: lambda */
/* renamed from: c.b.a.a.o.a.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C1000b implements Comparator {

    /* renamed from: a */
    public static final /* synthetic */ C1000b f6925a = new C1000b();

    private /* synthetic */ C1000b() {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return LeastRecentlyUsedCacheEvictor.m25773a((CacheSpan) obj, (CacheSpan) obj2);
    }
}
