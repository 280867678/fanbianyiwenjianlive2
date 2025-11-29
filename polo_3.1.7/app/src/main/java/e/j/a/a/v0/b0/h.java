package e.j.a.a.v0.b0;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.cache.Cache;
import e.j.a.a.v0.l;

/* compiled from: CacheUtil.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public static final f f10700a = a.f10675a;

    public static String a(Uri uri) {
        return uri.toString();
    }

    public static String a(l lVar) {
        String str = lVar.f10756g;
        return str != null ? str : a(lVar.f10750a);
    }

    public static void a(Cache cache, String str) {
        for (g gVar : cache.c(str)) {
            try {
                cache.a(gVar);
            } catch (Cache.CacheException unused) {
            }
        }
    }
}
