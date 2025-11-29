package p063c.p118i.p119a.p120a.p151m2;

import android.content.Context;
import android.util.SparseArray;
import com.google.android.exoplayer2.upstream.AbstractC4576o;
import com.google.android.exoplayer2.upstream.C4589v;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2038o;
import p063c.p118i.p119a.p120a.p151m2.C2237k0;

/* renamed from: c.i.a.a.m2.s */
/* loaded from: classes.dex */
public final class C2264s implements AbstractC2226h0 {

    /* renamed from: a */
    private final AbstractC4576o.AbstractC4577a f9631a;

    /* renamed from: b */
    private final SparseArray<AbstractC2226h0> f9632b;

    /* renamed from: c */
    private final int[] f9633c;

    /* renamed from: d */
    private long f9634d;

    /* renamed from: e */
    private long f9635e;

    /* renamed from: f */
    private long f9636f;

    /* renamed from: g */
    private float f9637g;

    /* renamed from: h */
    private float f9638h;

    public C2264s(Context context, AbstractC2038o abstractC2038o) {
        this(new C4589v(context), abstractC2038o);
    }

    public C2264s(AbstractC4576o.AbstractC4577a abstractC4577a, AbstractC2038o abstractC2038o) {
        this.f9631a = abstractC4577a;
        SparseArray<AbstractC2226h0> m18261a = m18261a(abstractC4577a, abstractC2038o);
        this.f9632b = m18261a;
        this.f9633c = new int[m18261a.size()];
        for (int i = 0; i < this.f9632b.size(); i++) {
            this.f9633c[i] = this.f9632b.keyAt(i);
        }
        this.f9634d = -9223372036854775807L;
        this.f9635e = -9223372036854775807L;
        this.f9636f = -9223372036854775807L;
        this.f9637g = -3.4028235E38f;
        this.f9638h = -3.4028235E38f;
    }

    /* renamed from: a */
    private static SparseArray<AbstractC2226h0> m18261a(AbstractC4576o.AbstractC4577a abstractC4577a, AbstractC2038o abstractC2038o) {
        SparseArray<AbstractC2226h0> sparseArray = new SparseArray<>();
        try {
            sparseArray.put(0, (AbstractC2226h0) Class.forName("com.google.android.exoplayer2.source.dash.DashMediaSource$Factory").asSubclass(AbstractC2226h0.class).getConstructor(AbstractC4576o.AbstractC4577a.class).newInstance(abstractC4577a));
        } catch (Exception unused) {
        }
        try {
            sparseArray.put(1, (AbstractC2226h0) Class.forName("com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource$Factory").asSubclass(AbstractC2226h0.class).getConstructor(AbstractC4576o.AbstractC4577a.class).newInstance(abstractC4577a));
        } catch (Exception unused2) {
        }
        try {
            sparseArray.put(2, (AbstractC2226h0) Class.forName("com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory").asSubclass(AbstractC2226h0.class).getConstructor(AbstractC4576o.AbstractC4577a.class).newInstance(abstractC4577a));
        } catch (Exception unused3) {
        }
        sparseArray.put(3, new C2237k0.C2239b(abstractC4577a, abstractC2038o));
        return sparseArray;
    }
}
