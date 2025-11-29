package com.niming.weipa.d;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.d0.a.d;
import com.google.android.exoplayer2.source.dash.c;
import com.google.android.exoplayer2.source.dash.g;
import com.google.android.exoplayer2.source.e0.b;
import com.google.android.exoplayer2.source.e0.f;
import com.google.android.exoplayer2.source.hls.k;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.source.q;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.upstream.m;
import com.google.android.exoplayer2.upstream.w;
import com.google.android.exoplayer2.util.b0;
import java.io.File;
import java.util.Map;
import java.util.NavigableSet;
import tv.danmaku.ijk.media.exo2.c;

/* compiled from: MyExoSourceManager.java */
/* loaded from: classes2.dex */
public class e {
    private static final String e = "ExoSourceManager";
    private static final long f = 536870912;
    public static final int g = 4;
    private static Cache h;
    private static c i;

    /* renamed from: a  reason: collision with root package name */
    private Context f8411a;

    /* renamed from: b  reason: collision with root package name */
    private Map<String, String> f8412b;

    /* renamed from: c  reason: collision with root package name */
    private String f8413c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f8414d = false;

    private e(Context context, Map<String, String> map) {
        this.f8411a = context.getApplicationContext();
        this.f8412b = map;
    }

    public static e a(Context context, @Nullable Map<String, String> map) {
        return new e(context, map);
    }

    public static c c() {
        return i;
    }

    public static void d() {
        i = null;
    }

    public void b() {
        this.f8414d = false;
        Cache cache = h;
        if (cache != null) {
            try {
                cache.release();
                h = null;
            } catch (Cache.CacheException e2) {
                e2.printStackTrace();
            }
        }
    }

    public s a(String str, boolean z, boolean z2, boolean z3, File file) {
        s sVar;
        c cVar = i;
        s a2 = cVar != null ? cVar.a(str, z, z2, z3, file) : null;
        if (a2 != null) {
            return a2;
        }
        this.f8413c = str;
        Uri parse = Uri.parse(str);
        int a3 = a(str);
        if (a3 == 0) {
            g.a aVar = new g.a(a(this.f8411a, z2, z, file));
            Context context = this.f8411a;
            sVar = new c.e(aVar, new m(context, (w<? super h>) null, b(context, z))).a(parse);
        } else if (a3 == 1) {
            b.a aVar2 = new b.a(a(this.f8411a, z2, z, file));
            Context context2 = this.f8411a;
            sVar = new f.b(aVar2, new m(context2, (w<? super h>) null, b(context2, z))).a(parse);
        } else if (a3 == 2) {
            sVar = new k.b(a(this.f8411a, z2, z, file)).a(parse);
        } else if (a3 != 4) {
            sVar = new o.d(a(this.f8411a, z2, z, file)).a((com.google.android.exoplayer2.e0.h) new com.google.android.exoplayer2.e0.c()).a(parse);
        } else {
            sVar = new o.d(new d(null)).a((com.google.android.exoplayer2.e0.h) new com.google.android.exoplayer2.e0.c()).a(parse);
        }
        return z3 ? new q(sVar) : sVar;
    }

    public static void b(Context context, File file, String str) {
        try {
            Cache a2 = a(context, file);
            if (!TextUtils.isEmpty(str)) {
                if (a2 != null) {
                    com.google.android.exoplayer2.upstream.cache.e.a(a2, com.google.android.exoplayer2.upstream.cache.e.a(Uri.parse(str)));
                }
            } else if (a2 != null) {
                for (String str2 : a2.a()) {
                    com.google.android.exoplayer2.upstream.cache.e.a(a2, str2);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private h.a b(Context context, boolean z) {
        b bVar = new b(b0.c(context, e), z ? null : new com.google.android.exoplayer2.upstream.k(), 8000, 8000, true);
        Map<String, String> map = this.f8412b;
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : this.f8412b.entrySet()) {
                bVar.c().a(entry.getKey(), entry.getValue());
            }
        }
        return bVar;
    }

    public static void a(tv.danmaku.ijk.media.exo2.c cVar) {
        i = cVar;
    }

    public static int a(String str) {
        String k = b0.k(str);
        if (k.endsWith(".mpd")) {
            return 0;
        }
        if (k.endsWith(".m3u8") || k.contains(".m3u8?")) {
            return 2;
        }
        if (k.endsWith(".ism") || k.endsWith(".isml") || k.endsWith(".ism/manifest") || k.endsWith(".isml/manifest")) {
            return 1;
        }
        return k.startsWith("rtmp:") ? 4 : 3;
    }

    public static synchronized Cache a(Context context, File file) {
        Cache cache;
        synchronized (e.class) {
            String absolutePath = context.getCacheDir().getAbsolutePath();
            if (file != null) {
                absolutePath = file.getAbsolutePath();
            }
            if (h == null) {
                String str = absolutePath + File.separator + "exo";
                if (!com.google.android.exoplayer2.upstream.cache.o.b(new File(str))) {
                    h = new com.google.android.exoplayer2.upstream.cache.o(new File(str), new com.google.android.exoplayer2.upstream.cache.m(536870912L));
                }
            }
            cache = h;
        }
        return cache;
    }

    public static boolean a(Context context, File file, String str) {
        return a(a(context, file), str);
    }

    public boolean a() {
        return this.f8414d;
    }

    private h.a a(Context context, boolean z, boolean z2, File file) {
        Cache a2;
        if (!z || (a2 = a(context, file)) == null) {
            return a(context, z2);
        }
        this.f8414d = a(a2, this.f8413c);
        return new com.google.android.exoplayer2.upstream.cache.b(a2, a(context, z2), 2);
    }

    private h.a a(Context context, boolean z) {
        return new m(context, z ? null : new com.google.android.exoplayer2.upstream.k(), b(context, z));
    }

    private static boolean a(Cache cache, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String a2 = com.google.android.exoplayer2.upstream.cache.e.a(Uri.parse(str));
        if (!TextUtils.isEmpty(a2)) {
            NavigableSet<com.google.android.exoplayer2.upstream.cache.d> c2 = cache.c(a2);
            if (c2.size() != 0) {
                long b2 = cache.b(a2);
                long j = 0;
                for (com.google.android.exoplayer2.upstream.cache.d dVar : c2) {
                    j += cache.b(a2, dVar.p0, dVar.q0);
                }
                if (j >= b2) {
                    return true;
                }
            }
        }
        return false;
    }
}
