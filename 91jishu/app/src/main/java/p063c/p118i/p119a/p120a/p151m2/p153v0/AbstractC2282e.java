package p063c.p118i.p119a.p120a.p151m2.p153v0;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC4576o;
import com.google.android.exoplayer2.upstream.C4512f0;
import com.google.android.exoplayer2.upstream.C4535j0;
import com.google.android.exoplayer2.upstream.C4580r;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p151m2.C2297w;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.m2.v0.e */
/* loaded from: classes.dex */
public abstract class AbstractC2282e implements C4512f0.AbstractC4517e {

    /* renamed from: a */
    public final long f9690a = C2297w.m18195a();

    /* renamed from: b */
    public final C4580r f9691b;

    /* renamed from: c */
    public final int f9692c;

    /* renamed from: d */
    public final C2521v0 f9693d;

    /* renamed from: e */
    public final int f9694e;

    /* renamed from: f */
    public final Object f9695f;

    /* renamed from: g */
    public final long f9696g;

    /* renamed from: h */
    public final long f9697h;

    /* renamed from: i */
    protected final C4535j0 f9698i;

    public AbstractC2282e(AbstractC4576o abstractC4576o, C4580r c4580r, int i, C2521v0 c2521v0, int i2, Object obj, long j, long j2) {
        this.f9698i = new C4535j0(abstractC4576o);
        this.f9691b = (C4580r) C2445f.m17560e(c4580r);
        this.f9692c = i;
        this.f9693d = c2521v0;
        this.f9694e = i2;
        this.f9695f = obj;
        this.f9696g = j;
        this.f9697h = j2;
    }

    /* renamed from: b */
    public final long m18239b() {
        return this.f9698i.m11188p();
    }

    /* renamed from: d */
    public final long m18238d() {
        return this.f9697h - this.f9696g;
    }

    /* renamed from: e */
    public final Map<String, List<String>> m18237e() {
        return this.f9698i.m11186r();
    }

    /* renamed from: f */
    public final Uri m18236f() {
        return this.f9698i.m11187q();
    }
}
