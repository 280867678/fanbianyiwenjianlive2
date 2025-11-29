package com.google.android.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.d0.l;
import java.util.List;

/* compiled from: TrackSelection.java */
/* loaded from: classes.dex */
public interface f {

    /* compiled from: TrackSelection.java */
    /* loaded from: classes.dex */
    public interface a {
        f a(TrackGroup trackGroup, int... iArr);
    }

    int a(long j, List<? extends l> list);

    int a(Format format);

    Format a(int i);

    TrackGroup a();

    void a(float f);

    void a(long j, long j2, long j3);

    boolean a(int i, long j);

    int b();

    int b(int i);

    int c(int i);

    void c();

    int d();

    void e();

    Format f();

    int g();

    @Nullable
    Object h();

    int length();
}
