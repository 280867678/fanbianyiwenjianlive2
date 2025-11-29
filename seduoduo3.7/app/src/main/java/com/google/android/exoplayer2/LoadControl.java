package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;

/* loaded from: classes.dex */
public interface LoadControl {
    /* renamed from: a */
    void mo30464a(Renderer[] rendererArr, TrackGroupArray trackGroupArray, ExoTrackSelection[] exoTrackSelectionArr);

    /* renamed from: a */
    boolean mo30467a();

    /* renamed from: a */
    boolean mo30466a(long j, float f, boolean z, long j2);

    /* renamed from: a */
    boolean mo30465a(long j, long j2, float f);

    /* renamed from: b */
    long mo30463b();

    /* renamed from: c */
    Allocator mo30462c();

    /* renamed from: d */
    void mo30461d();

    /* renamed from: e */
    void mo30460e();

    void onPrepared();
}
