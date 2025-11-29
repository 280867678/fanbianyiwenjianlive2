package e.j.a.a.t0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import e.j.a.a.r0.i0.l;
import e.j.a.a.r0.i0.m;
import e.j.a.a.v0.e;
import java.util.List;

/* compiled from: TrackSelection.java */
/* loaded from: classes.dex */
public interface f {

    /* compiled from: TrackSelection.java */
    /* loaded from: classes.dex */
    public interface a {
        f a(TrackGroup trackGroup, e eVar, int... iArr);
    }

    int a(long j, List<? extends l> list);

    int a(Format format);

    Format a(int i2);

    TrackGroup a();

    void a(float f2);

    @Deprecated
    void a(long j, long j2, long j3);

    void a(long j, long j2, long j3, List<? extends l> list, m[] mVarArr);

    boolean a(int i2, long j);

    int b();

    int b(int i2);

    int c(int i2);

    void c();

    void d();

    int e();

    Format f();

    int g();

    @Nullable
    Object h();

    int length();
}
