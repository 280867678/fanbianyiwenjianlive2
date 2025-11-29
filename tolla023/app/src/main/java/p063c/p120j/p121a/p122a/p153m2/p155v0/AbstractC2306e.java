package p063c.p120j.p121a.p122a.p153m2.p155v0;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC4649o;
import com.google.android.exoplayer2.upstream.C4585f0;
import com.google.android.exoplayer2.upstream.C4608j0;
import com.google.android.exoplayer2.upstream.C4653r;
import java.util.List;
import java.util.Map;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p153m2.C2321w;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.m2.v0.e */
/* loaded from: classes.dex */
public abstract class AbstractC2306e implements C4585f0.AbstractC4590e {

    /* renamed from: a */
    public final long f9718a = C2321w.m19202a();

    /* renamed from: b */
    public final C4653r f9719b;

    /* renamed from: c */
    public final int f9720c;

    /* renamed from: d */
    public final C2545v0 f9721d;

    /* renamed from: e */
    public final int f9722e;

    /* renamed from: f */
    public final Object f9723f;

    /* renamed from: g */
    public final long f9724g;

    /* renamed from: h */
    public final long f9725h;

    /* renamed from: i */
    protected final C4608j0 f9726i;

    public AbstractC2306e(AbstractC4649o abstractC4649o, C4653r c4653r, int i, C2545v0 c2545v0, int i2, Object obj, long j, long j2) {
        this.f9726i = new C4608j0(abstractC4649o);
        this.f9719b = (C4653r) C2469f.m18567e(c4653r);
        this.f9720c = i;
        this.f9721d = c2545v0;
        this.f9722e = i2;
        this.f9723f = obj;
        this.f9724g = j;
        this.f9725h = j2;
    }

    /* renamed from: b */
    public final long m19246b() {
        return this.f9726i.m12098p();
    }

    /* renamed from: d */
    public final long m19245d() {
        return this.f9725h - this.f9724g;
    }

    /* renamed from: e */
    public final Map<String, List<String>> m19244e() {
        return this.f9726i.m12096r();
    }

    /* renamed from: f */
    public final Uri m19243f() {
        return this.f9726i.m12097q();
    }
}
