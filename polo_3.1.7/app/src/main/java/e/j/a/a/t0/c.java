package e.j.a.a.t0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.source.TrackGroup;
import e.j.a.a.r0.i0.l;
import e.j.a.a.r0.i0.m;
import java.util.List;

/* compiled from: FixedTrackSelection.java */
/* loaded from: classes.dex */
public final class c extends b {

    /* renamed from: g  reason: collision with root package name */
    public final int f10602g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public final Object f10603h;

    public c(TrackGroup trackGroup, int i2) {
        this(trackGroup, i2, 0, null);
    }

    @Override // e.j.a.a.t0.b, e.j.a.a.t0.f
    public void a(long j, long j2, long j3, List<? extends l> list, m[] mVarArr) {
    }

    @Override // e.j.a.a.t0.f
    public int b() {
        return 0;
    }

    @Override // e.j.a.a.t0.f
    public int g() {
        return this.f10602g;
    }

    @Override // e.j.a.a.t0.f
    @Nullable
    public Object h() {
        return this.f10603h;
    }

    public c(TrackGroup trackGroup, int i2, int i3, @Nullable Object obj) {
        super(trackGroup, i2);
        this.f10602g = i3;
        this.f10603h = obj;
    }
}
