package p063c.p120j.p121a.p122a.p153m2;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.C4653r;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: c.j.a.a.m2.w */
/* loaded from: classes.dex */
public final class C2321w {

    /* renamed from: a */
    private static final AtomicLong f9775a = new AtomicLong();

    /* renamed from: b */
    public final long f9776b;

    /* renamed from: c */
    public final C4653r f9777c;

    /* renamed from: d */
    public final Uri f9778d;

    /* renamed from: e */
    public final Map<String, List<String>> f9779e;

    /* renamed from: f */
    public final long f9780f;

    /* renamed from: g */
    public final long f9781g;

    /* renamed from: h */
    public final long f9782h;

    public C2321w(long j, C4653r c4653r, long j2) {
        this(j, c4653r, c4653r.f17714a, Collections.emptyMap(), j2, 0L, 0L);
    }

    public C2321w(long j, C4653r c4653r, Uri uri, Map<String, List<String>> map, long j2, long j3, long j4) {
        this.f9776b = j;
        this.f9777c = c4653r;
        this.f9778d = uri;
        this.f9779e = map;
        this.f9780f = j2;
        this.f9781g = j3;
        this.f9782h = j4;
    }

    /* renamed from: a */
    public static long m19202a() {
        return f9775a.getAndIncrement();
    }
}
