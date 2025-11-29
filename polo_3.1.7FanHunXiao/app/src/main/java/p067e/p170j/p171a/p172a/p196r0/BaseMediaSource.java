package p067e.p170j.p171a.p172a.p196r0;

import android.os.Handler;
import android.support.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import p067e.p170j.p171a.p172a.ExoPlayer;
import p067e.p170j.p171a.p172a.Timeline;
import p067e.p170j.p171a.p172a.p196r0.MediaSource;
import p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4617a0;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.r0.n */
/* loaded from: classes.dex */
public abstract class BaseMediaSource implements MediaSource {

    /* renamed from: b */
    public final ArrayList<MediaSource.AbstractC4575b> f15601b = new ArrayList<>(1);

    /* renamed from: c */
    public final MediaSourceEventListener.C4483a f15602c = new MediaSourceEventListener.C4483a();
    @Nullable

    /* renamed from: d */
    public ExoPlayer f15603d;
    @Nullable

    /* renamed from: e */
    public Timeline f15604e;
    @Nullable

    /* renamed from: f */
    public Object f15605f;

    /* renamed from: a */
    public final void m7116a(Timeline g0Var, @Nullable Object obj) {
        this.f15604e = g0Var;
        this.f15605f = obj;
        Iterator<MediaSource.AbstractC4575b> it = this.f15601b.iterator();
        while (it.hasNext()) {
            it.next().mo7006a(this, g0Var, obj);
        }
    }

    /* renamed from: a */
    public abstract void mo7044a(ExoPlayer jVar, boolean z, @Nullable AbstractC4617a0 a0Var);

    /* renamed from: b */
    public abstract void mo7054b();

    /* renamed from: a */
    public final MediaSourceEventListener.C4483a m7115a(@Nullable MediaSource.C4574a aVar) {
        return this.f15602c.m7673a(0, aVar, 0L);
    }

    /* renamed from: a */
    public final MediaSourceEventListener.C4483a m7114a(MediaSource.C4574a aVar, long j) {
        Assertions.m6343a(aVar != null);
        return this.f15602c.m7673a(0, aVar, j);
    }

    /* renamed from: a */
    public final MediaSourceEventListener.C4483a m7117a(int i, @Nullable MediaSource.C4574a aVar, long j) {
        return this.f15602c.m7673a(i, aVar, j);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSource
    /* renamed from: a */
    public final void mo7014a(Handler handler, MediaSourceEventListener a0Var) {
        this.f15602c.m7671a(handler, a0Var);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSource
    /* renamed from: a */
    public final void mo7012a(MediaSourceEventListener a0Var) {
        this.f15602c.m7666a(a0Var);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSource
    /* renamed from: a */
    public final void mo7013a(ExoPlayer jVar, boolean z, MediaSource.AbstractC4575b bVar, @Nullable AbstractC4617a0 a0Var) {
        ExoPlayer jVar2 = this.f15603d;
        Assertions.m6343a(jVar2 == null || jVar2 == jVar);
        this.f15601b.add(bVar);
        if (this.f15603d == null) {
            this.f15603d = jVar;
            mo7044a(jVar, z, a0Var);
            return;
        }
        Timeline g0Var = this.f15604e;
        if (g0Var != null) {
            bVar.mo7006a(this, g0Var, this.f15605f);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSource
    /* renamed from: a */
    public final void mo7009a(MediaSource.AbstractC4575b bVar) {
        this.f15601b.remove(bVar);
        if (this.f15601b.isEmpty()) {
            this.f15603d = null;
            this.f15604e = null;
            this.f15605f = null;
            mo7054b();
        }
    }
}
