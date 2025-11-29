package com.google.android.exoplayer2.trackselection;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import java.util.List;

/* compiled from: TrackSelection.java */
/* loaded from: classes.dex */
public interface e {

    /* compiled from: TrackSelection.java */
    /* loaded from: classes.dex */
    public interface a {
        e a(TrackGroup trackGroup, int... iArr);
    }

    int a(long j, List<? extends ce> list);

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

    void d();

    int e();

    Format f();

    int g();

    @Nullable
    Object h();

    int length();
}
