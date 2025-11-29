package p063c.p120j.p121a.p122a.p153m2;

import android.content.Context;
import android.util.SparseArray;
import com.google.android.exoplayer2.upstream.AbstractC4649o;
import com.google.android.exoplayer2.upstream.C4662v;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2062o;
import p063c.p120j.p121a.p122a.p153m2.C2261k0;

/* renamed from: c.j.a.a.m2.s */
/* loaded from: classes.dex */
public final class C2288s implements AbstractC2250h0 {

    /* renamed from: a */
    private final AbstractC4649o.AbstractC4650a f9659a;

    /* renamed from: b */
    private final SparseArray<AbstractC2250h0> f9660b;

    /* renamed from: c */
    private final int[] f9661c;

    /* renamed from: d */
    private long f9662d;

    /* renamed from: e */
    private long f9663e;

    /* renamed from: f */
    private long f9664f;

    /* renamed from: g */
    private float f9665g;

    /* renamed from: h */
    private float f9666h;

    public C2288s(Context context, AbstractC2062o abstractC2062o) {
        this(new C4662v(context), abstractC2062o);
    }

    public C2288s(AbstractC4649o.AbstractC4650a abstractC4650a, AbstractC2062o abstractC2062o) {
        this.f9659a = abstractC4650a;
        SparseArray<AbstractC2250h0> m19268a = m19268a(abstractC4650a, abstractC2062o);
        this.f9660b = m19268a;
        this.f9661c = new int[m19268a.size()];
        for (int i = 0; i < this.f9660b.size(); i++) {
            this.f9661c[i] = this.f9660b.keyAt(i);
        }
        this.f9662d = -9223372036854775807L;
        this.f9663e = -9223372036854775807L;
        this.f9664f = -9223372036854775807L;
        this.f9665g = -3.4028235E38f;
        this.f9666h = -3.4028235E38f;
    }

    /* renamed from: a */
    private static SparseArray<AbstractC2250h0> m19268a(AbstractC4649o.AbstractC4650a abstractC4650a, AbstractC2062o abstractC2062o) {
        SparseArray<AbstractC2250h0> sparseArray = new SparseArray<>();
        try {
            sparseArray.put(0, (AbstractC2250h0) Class.forName("com.google.android.exoplayer2.source.dash.DashMediaSource$Factory").asSubclass(AbstractC2250h0.class).getConstructor(AbstractC4649o.AbstractC4650a.class).newInstance(abstractC4650a));
        } catch (Exception unused) {
        }
        try {
            sparseArray.put(1, (AbstractC2250h0) Class.forName("com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource$Factory").asSubclass(AbstractC2250h0.class).getConstructor(AbstractC4649o.AbstractC4650a.class).newInstance(abstractC4650a));
        } catch (Exception unused2) {
        }
        try {
            sparseArray.put(2, (AbstractC2250h0) Class.forName("com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory").asSubclass(AbstractC2250h0.class).getConstructor(AbstractC4649o.AbstractC4650a.class).newInstance(abstractC4650a));
        } catch (Exception unused3) {
        }
        sparseArray.put(3, new C2261k0.C2263b(abstractC4650a, abstractC2062o));
        return sparseArray;
    }
}
