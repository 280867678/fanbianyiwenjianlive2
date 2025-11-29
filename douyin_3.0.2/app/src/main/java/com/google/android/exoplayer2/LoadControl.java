package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.upstream.Allocator;

/* renamed from: com.google.android.exoplayer2.n */
/* loaded from: classes.dex */
public interface LoadControl {
    /* renamed from: a */
    void mo22449a();

    /* renamed from: a */
    void mo22446a(Renderer[] rendererArr, TrackGroupArray trackGroupArray, TrackSelectionArray gVar);

    /* renamed from: a */
    boolean mo22448a(long j, float f);

    /* renamed from: a */
    boolean mo22447a(long j, float f, boolean z);

    /* renamed from: b */
    void mo22445b();

    /* renamed from: c */
    void mo22444c();

    /* renamed from: d */
    Allocator mo22443d();

    /* renamed from: e */
    long mo22442e();

    /* renamed from: f */
    boolean mo22441f();
}
