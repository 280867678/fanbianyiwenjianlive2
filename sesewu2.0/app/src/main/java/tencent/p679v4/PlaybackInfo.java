package tencent.p679v4;

import java.util.List;
import tencent.p092c9.AbstractIndexedListIterator;
import tencent.p092c9.ImmutableList;
import tencent.p092c9.RegularImmutableList;
import tencent.p525q5.Metadata;
import tencent.p650u6.TrackSelectorResult;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.TrackGroupArray;

/* renamed from: tencent.v4.l1 */
/* loaded from: classes.dex */
public final class PlaybackInfo {

    /* renamed from: t */
    public static final AbstractC7134d0.C7135a f21918t = new AbstractC7134d0.C7135a(new Object());

    /* renamed from: a */
    public final Timeline f21919a;

    /* renamed from: b */
    public final AbstractC7134d0.C7135a f21920b;

    /* renamed from: c */
    public final long f21921c;

    /* renamed from: d */
    public final long f21922d;

    /* renamed from: e */
    public final int f21923e;

    /* renamed from: f */
    public final ExoPlaybackException f21924f;

    /* renamed from: g */
    public final boolean f21925g;

    /* renamed from: h */
    public final TrackGroupArray f21926h;

    /* renamed from: i */
    public final TrackSelectorResult f21927i;

    /* renamed from: j */
    public final List<Metadata> f21928j;

    /* renamed from: k */
    public final AbstractC7134d0.C7135a f21929k;

    /* renamed from: l */
    public final boolean f21930l;

    /* renamed from: m */
    public final int f21931m;

    /* renamed from: n */
    public final PlaybackParameters f21932n;

    /* renamed from: o */
    public final boolean f21933o;

    /* renamed from: p */
    public final boolean f21934p;

    /* renamed from: q */
    public volatile long f21935q;

    /* renamed from: r */
    public volatile long f21936r;

    /* renamed from: s */
    public volatile long f21937s;

    public PlaybackInfo(Timeline z1Var, AbstractC7134d0.C7135a aVar, long j, long j2, int i, ExoPlaybackException r0Var, boolean z, TrackGroupArray r0Var2, TrackSelectorResult nVar, List<Metadata> list, AbstractC7134d0.C7135a aVar2, boolean z2, int i2, PlaybackParameters m1Var, long j3, long j4, long j5, boolean z3, boolean z4) {
        this.f21919a = z1Var;
        this.f21920b = aVar;
        this.f21921c = j;
        this.f21922d = j2;
        this.f21923e = i;
        this.f21924f = r0Var;
        this.f21925g = z;
        this.f21926h = r0Var2;
        this.f21927i = nVar;
        this.f21928j = list;
        this.f21929k = aVar2;
        this.f21930l = z2;
        this.f21931m = i2;
        this.f21932n = m1Var;
        this.f21935q = j3;
        this.f21936r = j4;
        this.f21937s = j5;
        this.f21933o = z3;
        this.f21934p = z4;
    }

    /* renamed from: i */
    public static PlaybackInfo m2778i(TrackSelectorResult nVar) {
        Timeline z1Var = Timeline.f22261a;
        AbstractC7134d0.C7135a aVar = f21918t;
        TrackGroupArray r0Var = TrackGroupArray.f27209d;
        AbstractIndexedListIterator<Object> aVar2 = ImmutableList.f6743b;
        return new PlaybackInfo(z1Var, aVar, -9223372036854775807L, 0L, 1, null, false, r0Var, nVar, RegularImmutableList.f6711e, aVar, false, 0, PlaybackParameters.f21942d, 0L, 0L, 0L, false, false);
    }

    /* renamed from: a */
    public PlaybackInfo m2786a(AbstractC7134d0.C7135a aVar) {
        return new PlaybackInfo(this.f21919a, this.f21920b, this.f21921c, this.f21922d, this.f21923e, this.f21924f, this.f21925g, this.f21926h, this.f21927i, this.f21928j, aVar, this.f21930l, this.f21931m, this.f21932n, this.f21935q, this.f21936r, this.f21937s, this.f21933o, this.f21934p);
    }

    /* renamed from: b */
    public PlaybackInfo m2785b(AbstractC7134d0.C7135a aVar, long j, long j2, long j3, long j4, TrackGroupArray r0Var, TrackSelectorResult nVar, List<Metadata> list) {
        return new PlaybackInfo(this.f21919a, aVar, j2, j3, this.f21923e, this.f21924f, this.f21925g, r0Var, nVar, list, this.f21929k, this.f21930l, this.f21931m, this.f21932n, this.f21935q, j4, j, this.f21933o, this.f21934p);
    }

    /* renamed from: c */
    public PlaybackInfo m2784c(boolean z) {
        return new PlaybackInfo(this.f21919a, this.f21920b, this.f21921c, this.f21922d, this.f21923e, this.f21924f, this.f21925g, this.f21926h, this.f21927i, this.f21928j, this.f21929k, this.f21930l, this.f21931m, this.f21932n, this.f21935q, this.f21936r, this.f21937s, z, this.f21934p);
    }

    /* renamed from: d */
    public PlaybackInfo m2783d(boolean z, int i) {
        return new PlaybackInfo(this.f21919a, this.f21920b, this.f21921c, this.f21922d, this.f21923e, this.f21924f, this.f21925g, this.f21926h, this.f21927i, this.f21928j, this.f21929k, z, i, this.f21932n, this.f21935q, this.f21936r, this.f21937s, this.f21933o, this.f21934p);
    }

    /* renamed from: e */
    public PlaybackInfo m2782e(ExoPlaybackException r0Var) {
        return new PlaybackInfo(this.f21919a, this.f21920b, this.f21921c, this.f21922d, this.f21923e, r0Var, this.f21925g, this.f21926h, this.f21927i, this.f21928j, this.f21929k, this.f21930l, this.f21931m, this.f21932n, this.f21935q, this.f21936r, this.f21937s, this.f21933o, this.f21934p);
    }

    /* renamed from: f */
    public PlaybackInfo m2781f(PlaybackParameters m1Var) {
        return new PlaybackInfo(this.f21919a, this.f21920b, this.f21921c, this.f21922d, this.f21923e, this.f21924f, this.f21925g, this.f21926h, this.f21927i, this.f21928j, this.f21929k, this.f21930l, this.f21931m, m1Var, this.f21935q, this.f21936r, this.f21937s, this.f21933o, this.f21934p);
    }

    /* renamed from: g */
    public PlaybackInfo m2780g(int i) {
        return new PlaybackInfo(this.f21919a, this.f21920b, this.f21921c, this.f21922d, i, this.f21924f, this.f21925g, this.f21926h, this.f21927i, this.f21928j, this.f21929k, this.f21930l, this.f21931m, this.f21932n, this.f21935q, this.f21936r, this.f21937s, this.f21933o, this.f21934p);
    }

    /* renamed from: h */
    public PlaybackInfo m2779h(Timeline z1Var) {
        return new PlaybackInfo(z1Var, this.f21920b, this.f21921c, this.f21922d, this.f21923e, this.f21924f, this.f21925g, this.f21926h, this.f21927i, this.f21928j, this.f21929k, this.f21930l, this.f21931m, this.f21932n, this.f21935q, this.f21936r, this.f21937s, this.f21933o, this.f21934p);
    }
}
