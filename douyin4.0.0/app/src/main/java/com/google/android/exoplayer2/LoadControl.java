package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.upstream.Allocator;

/* renamed from: com.google.android.exoplayer2.n */
/* loaded from: classes.dex */
public interface LoadControl {
    /* renamed from: a */
    void mo25034a();

    /* renamed from: a */
    void mo25031a(Renderer[] rendererArr, TrackGroupArray trackGroupArray, TrackSelectionArray gVar);

    /* renamed from: a */
    boolean mo25033a(long j, float f);

    /* renamed from: a */
    boolean mo25032a(long j, float f, boolean z);

    /* renamed from: b */
    void mo25030b();

    /* renamed from: c */
    void mo25029c();

    /* renamed from: d */
    Allocator mo25028d();

    /* renamed from: e */
    long mo25027e();

    /* renamed from: f */
    boolean mo25026f();
}
