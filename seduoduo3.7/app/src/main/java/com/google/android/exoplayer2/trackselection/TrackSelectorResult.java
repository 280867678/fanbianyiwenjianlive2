package com.google.android.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.RendererConfiguration;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class TrackSelectorResult {

    /* renamed from: a */
    public final int f18581a;

    /* renamed from: b */
    public final RendererConfiguration[] f18582b;

    /* renamed from: c */
    public final ExoTrackSelection[] f18583c;
    @Nullable

    /* renamed from: d */
    public final Object f18584d;

    public TrackSelectorResult(RendererConfiguration[] rendererConfigurationArr, ExoTrackSelection[] exoTrackSelectionArr, @Nullable Object obj) {
        this.f18582b = rendererConfigurationArr;
        this.f18583c = (ExoTrackSelection[]) exoTrackSelectionArr.clone();
        this.f18584d = obj;
        this.f18581a = rendererConfigurationArr.length;
    }

    /* renamed from: a */
    public boolean m26493a(int i) {
        return this.f18582b[i] != null;
    }

    /* renamed from: a */
    public boolean m26492a(@Nullable TrackSelectorResult trackSelectorResult) {
        if (trackSelectorResult == null || trackSelectorResult.f18583c.length != this.f18583c.length) {
            return false;
        }
        for (int i = 0; i < this.f18583c.length; i++) {
            if (!m26491a(trackSelectorResult, i)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public boolean m26491a(@Nullable TrackSelectorResult trackSelectorResult, int i) {
        return trackSelectorResult != null && Util.m25334a(this.f18582b[i], trackSelectorResult.f18582b[i]) && Util.m25334a(this.f18583c[i], trackSelectorResult.f18583c[i]);
    }
}
