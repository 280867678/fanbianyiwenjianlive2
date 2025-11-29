package p063c.p118i.p119a.p120a.p151m2;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.C4580r;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: c.i.a.a.m2.w */
/* loaded from: classes.dex */
public final class C2297w {

    /* renamed from: a */
    private static final AtomicLong f9747a = new AtomicLong();

    /* renamed from: b */
    public final long f9748b;

    /* renamed from: c */
    public final C4580r f9749c;

    /* renamed from: d */
    public final Uri f9750d;

    /* renamed from: e */
    public final Map<String, List<String>> f9751e;

    /* renamed from: f */
    public final long f9752f;

    /* renamed from: g */
    public final long f9753g;

    /* renamed from: h */
    public final long f9754h;

    public C2297w(long j, C4580r c4580r, long j2) {
        this(j, c4580r, c4580r.f17541a, Collections.emptyMap(), j2, 0L, 0L);
    }

    public C2297w(long j, C4580r c4580r, Uri uri, Map<String, List<String>> map, long j2, long j3, long j4) {
        this.f9748b = j;
        this.f9749c = c4580r;
        this.f9750d = uri;
        this.f9751e = map;
        this.f9752f = j2;
        this.f9753g = j3;
        this.f9754h = j4;
    }

    /* renamed from: a */
    public static long m18195a() {
        return f9747a.getAndIncrement();
    }
}
