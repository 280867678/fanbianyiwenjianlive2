package tencent.p743x6;

import java.util.TreeSet;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.x6.p */
/* loaded from: classes.dex */
public final class LeastRecentlyUsedCacheEvictor implements CacheEvictor {

    /* renamed from: a */
    public final TreeSet<CacheSpan> f25302a = new TreeSet<>(C6733b.f25223a);

    /* renamed from: b */
    public long f25303b;

    public LeastRecentlyUsedCacheEvictor(long j) {
    }

    @Override // tencent.p743x6.AbstractC6734c.AbstractC6736b
    /* renamed from: a */
    public void mo1303a(AbstractC6734c cVar, CacheSpan jVar) {
        this.f25302a.remove(jVar);
        this.f25303b -= jVar.f25268c;
    }

    @Override // tencent.p743x6.AbstractC6734c.AbstractC6736b
    /* renamed from: b */
    public void mo1302b(AbstractC6734c cVar, CacheSpan jVar, CacheSpan jVar2) {
        this.f25302a.remove(jVar);
        this.f25303b -= jVar.f25268c;
        mo1301c(cVar, jVar2);
    }

    @Override // tencent.p743x6.AbstractC6734c.AbstractC6736b
    /* renamed from: c */
    public void mo1301c(AbstractC6734c cVar, CacheSpan jVar) {
        this.f25302a.add(jVar);
        this.f25303b += jVar.f25268c;
        m1300d(cVar, 0L);
    }

    /* renamed from: d */
    public final void m1300d(AbstractC6734c cVar, long j) {
        while (this.f25303b + j > IjkMediaMeta.AV_CH_STEREO_LEFT && !this.f25302a.isEmpty()) {
            cVar.mo1295e(this.f25302a.first());
        }
    }
}
