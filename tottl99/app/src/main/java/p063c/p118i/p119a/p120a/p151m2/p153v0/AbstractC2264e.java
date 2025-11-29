package p063c.p118i.p119a.p120a.p151m2.p153v0;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC4554o;
import com.google.android.exoplayer2.upstream.C4490f0;
import com.google.android.exoplayer2.upstream.C4513j0;
import com.google.android.exoplayer2.upstream.C4558r;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p151m2.C2279w;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.m2.v0.e */
/* loaded from: classes.dex */
public abstract class AbstractC2264e implements C4490f0.AbstractC4495e {

    /* renamed from: a */
    public final long f9684a = C2279w.m10957a();

    /* renamed from: b */
    public final C4558r f9685b;

    /* renamed from: c */
    public final int f9686c;

    /* renamed from: d */
    public final C2503v0 f9687d;

    /* renamed from: e */
    public final int f9688e;

    /* renamed from: f */
    public final Object f9689f;

    /* renamed from: g */
    public final long f9690g;

    /* renamed from: h */
    public final long f9691h;

    /* renamed from: i */
    protected final C4513j0 f9692i;

    public AbstractC2264e(AbstractC4554o abstractC4554o, C4558r c4558r, int i, C2503v0 c2503v0, int i2, Object obj, long j, long j2) {
        this.f9692i = new C4513j0(abstractC4554o);
        this.f9685b = (C4558r) C2427f.m11766e(c4558r);
        this.f9686c = i;
        this.f9687d = c2503v0;
        this.f9688e = i2;
        this.f9689f = obj;
        this.f9690g = j;
        this.f9691h = j2;
    }

    /* renamed from: b */
    public final long mo8499b() {
        return this.f9692i.mo15757p();
    }

    /* renamed from: d */
    public final long mo8500d() {
        return this.f9691h - this.f9690g;
    }

    /* renamed from: e */
    public final Map<String, List<String>> mo8501e() {
        return this.f9692i.mo15759r();
    }

    /* renamed from: f */
    public final Uri mo8502f() {
        return this.f9692i.mo15758q();
    }
}
