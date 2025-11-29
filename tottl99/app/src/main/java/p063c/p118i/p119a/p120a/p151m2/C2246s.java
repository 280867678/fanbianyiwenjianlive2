package p063c.p118i.p119a.p120a.p151m2;

import android.content.Context;
import android.util.SparseArray;
import com.google.android.exoplayer2.upstream.AbstractC4554o;
import com.google.android.exoplayer2.upstream.C4567v;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2020o;
import p063c.p118i.p119a.p120a.p151m2.C2219k0;

/* renamed from: c.i.a.a.m2.s */
/* loaded from: classes.dex */
public final class C2246s implements AbstractC2208h0 {

    /* renamed from: a */
    private final AbstractC4554o.AbstractC4555a f9625a;

    /* renamed from: b */
    private final SparseArray<AbstractC2208h0> f9626b;

    /* renamed from: c */
    private final int[] f9627c;

    /* renamed from: d */
    private long f9628d;

    /* renamed from: e */
    private long f9629e;

    /* renamed from: f */
    private long f9630f;

    /* renamed from: g */
    private float f9631g;

    /* renamed from: h */
    private float f9632h;

    public C2246s(Context context, AbstractC2020o abstractC2020o) {
        this(new C4567v(context), abstractC2020o);
    }

    public C2246s(AbstractC4554o.AbstractC4555a abstractC4555a, AbstractC2020o abstractC2020o) {
        this.f9625a = abstractC4555a;
        SparseArray<AbstractC2208h0> m10824a = m10824a(abstractC4555a, abstractC2020o);
        this.f9626b = m10824a;
        this.f9627c = new int[m10824a.size()];
        for (int i = 0; i < this.f9626b.size(); i++) {
            this.f9627c[i] = this.f9626b.keyAt(i);
        }
        this.f9628d = -9223372036854775807L;
        this.f9629e = -9223372036854775807L;
        this.f9630f = -9223372036854775807L;
        this.f9631g = -3.4028235E38f;
        this.f9632h = -3.4028235E38f;
    }

    /* renamed from: a */
    private static SparseArray<AbstractC2208h0> m10824a(AbstractC4554o.AbstractC4555a abstractC4555a, AbstractC2020o abstractC2020o) {
        SparseArray<AbstractC2208h0> sparseArray = new SparseArray<>();
        try {
            sparseArray.put(0, (AbstractC2208h0) Class.forName("com.google.android.exoplayer2.source.dash.DashMediaSource$Factory").asSubclass(AbstractC2208h0.class).getConstructor(AbstractC4554o.AbstractC4555a.class).newInstance(abstractC4555a));
        } catch (Exception unused) {
        }
        try {
            sparseArray.put(1, (AbstractC2208h0) Class.forName("com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource$Factory").asSubclass(AbstractC2208h0.class).getConstructor(AbstractC4554o.AbstractC4555a.class).newInstance(abstractC4555a));
        } catch (Exception unused2) {
        }
        try {
            sparseArray.put(2, (AbstractC2208h0) Class.forName("com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory").asSubclass(AbstractC2208h0.class).getConstructor(AbstractC4554o.AbstractC4555a.class).newInstance(abstractC4555a));
        } catch (Exception unused3) {
        }
        sparseArray.put(3, new C2219k0.C2221b(abstractC4555a, abstractC2020o));
        return sparseArray;
    }
}
