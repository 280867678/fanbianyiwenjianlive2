package com.google.android.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.p189a.MediaChunk;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.trackselection.f */
/* loaded from: classes.dex */
public interface TrackSelection {

    /* compiled from: TrackSelection.java */
    /* renamed from: com.google.android.exoplayer2.trackselection.f$a */
    /* loaded from: classes.dex */
    public interface AbstractC2800a {
        /* renamed from: b */
        TrackSelection mo23483b(TrackGroup trackGroup, int... iArr);
    }

    /* renamed from: a */
    int mo23500a();

    /* renamed from: a */
    int mo23495a(long j, List<? extends MediaChunk> list);

    /* renamed from: a */
    int mo23494a(Format format);

    /* renamed from: a */
    Format mo23498a(int i);

    /* renamed from: a */
    void mo23499a(float f);

    /* renamed from: a */
    void mo23496a(long j, long j2, long j3);

    /* renamed from: a */
    boolean mo23497a(int i, long j);

    /* renamed from: b */
    int mo23493b();

    /* renamed from: b */
    int mo23492b(int i);

    /* renamed from: c */
    int mo23490c(int i);

    @Nullable
    /* renamed from: c */
    Object mo23491c();

    /* renamed from: d */
    void mo23489d();

    /* renamed from: e */
    void mo23488e();

    /* renamed from: f */
    TrackGroup mo23487f();

    /* renamed from: g */
    int mo23486g();

    /* renamed from: h */
    Format mo23485h();

    /* renamed from: i */
    int mo23484i();
}
