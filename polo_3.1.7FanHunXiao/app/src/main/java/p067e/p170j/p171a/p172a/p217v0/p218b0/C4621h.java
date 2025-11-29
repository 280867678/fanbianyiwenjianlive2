package p067e.p170j.p171a.p172a.p217v0.p218b0;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.cache.Cache;
import p067e.p170j.p171a.p172a.p217v0.DataSpec;

/* compiled from: CacheUtil.java */
/* renamed from: e.j.a.a.v0.b0.h */
/* loaded from: classes.dex */
public final class C4621h {

    /* renamed from: a */
    public static final CacheKeyFactory f16244a = C4619a.f16205a;

    /* renamed from: a */
    public static String m6568a(Uri uri) {
        return uri.toString();
    }

    /* renamed from: a */
    public static String m6566a(DataSpec lVar) {
        String str = lVar.f16301g;
        return str != null ? str : m6568a(lVar.f16295a);
    }

    /* renamed from: a */
    public static void m6567a(Cache cache, String str) {
        for (CacheSpan gVar : cache.mo6484c(str)) {
            try {
                cache.mo6504a(gVar);
            } catch (Cache.CacheException unused) {
            }
        }
    }
}
