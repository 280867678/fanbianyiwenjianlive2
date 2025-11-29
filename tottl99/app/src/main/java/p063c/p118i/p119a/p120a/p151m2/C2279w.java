package p063c.p118i.p119a.p120a.p151m2;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.C4558r;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: c.i.a.a.m2.w */
/* loaded from: classes.dex */
public final class C2279w {

    /* renamed from: a */
    private static final AtomicLong f9741a = new AtomicLong();

    /* renamed from: b */
    public final long f9742b;

    /* renamed from: c */
    public final C4558r f9743c;

    /* renamed from: d */
    public final Uri f9744d;

    /* renamed from: e */
    public final Map<String, List<String>> f9745e;

    /* renamed from: f */
    public final long f9746f;

    /* renamed from: g */
    public final long f9747g;

    /* renamed from: h */
    public final long f9748h;

    public C2279w(long j, C4558r c4558r, long j2) {
        this(j, c4558r, c4558r.f17528a, Collections.emptyMap(), j2, 0L, 0L);
    }

    public C2279w(long j, C4558r c4558r, Uri uri, Map<String, List<String>> map, long j2, long j3, long j4) {
        this.f9742b = j;
        this.f9743c = c4558r;
        this.f9744d = uri;
        this.f9745e = map;
        this.f9746f = j2;
        this.f9747g = j3;
        this.f9748h = j4;
    }

    /* renamed from: a */
    public static long m10957a() {
        return f9741a.getAndIncrement();
    }
}
