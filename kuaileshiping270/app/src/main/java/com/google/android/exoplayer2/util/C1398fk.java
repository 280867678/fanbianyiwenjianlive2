package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.offline.DownloadHelper;
import com.google.android.exoplayer2.trackselection.TrackSelector;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.fk */
/* loaded from: classes6.dex */
public final /* synthetic */ class C1398fk implements TrackSelector.InvalidationListener {
    public static final /* synthetic */ C1398fk OooO0Oo = new C1398fk();

    private /* synthetic */ C1398fk() {
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector.InvalidationListener
    public final void onTrackSelectionsInvalidated() {
        DownloadHelper.OooO00o();
    }
}
