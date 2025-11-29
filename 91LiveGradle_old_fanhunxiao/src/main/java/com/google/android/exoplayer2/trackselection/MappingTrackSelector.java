package com.google.android.exoplayer2.trackselection;

import android.support.annotation.Nullable;

public abstract class MappingTrackSelector extends TrackSelector {

    public static final class MappedTrackInfo {
    }

    @Nullable
    public final MappedTrackInfo getCurrentMappedTrackInfo() {
        throw null;
    }
}
