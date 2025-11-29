package e.j.a.a.t0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.TrackGroupArray;
import e.j.a.a.b0;
import e.j.a.a.v0.e;

/* compiled from: TrackSelector.java */
/* loaded from: classes.dex */
public abstract class h {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public e f10615a;

    /* compiled from: TrackSelector.java */
    /* loaded from: classes.dex */
    public interface a {
    }

    public abstract i a(b0[] b0VarArr, TrackGroupArray trackGroupArray) throws ExoPlaybackException;

    public final void a(a aVar, e eVar) {
        this.f10615a = eVar;
    }

    public abstract void a(Object obj);

    public final e a() {
        e eVar = this.f10615a;
        e.j.a.a.w0.e.a(eVar);
        return eVar;
    }
}
