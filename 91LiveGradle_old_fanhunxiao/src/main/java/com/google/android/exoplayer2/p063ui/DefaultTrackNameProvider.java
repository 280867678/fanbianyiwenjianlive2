package com.google.android.exoplayer2.p063ui;

import android.content.res.Resources;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.ui.DefaultTrackNameProvider */
public class DefaultTrackNameProvider implements TrackNameProvider {
    private final Resources resources;

    public DefaultTrackNameProvider(Resources resources2) {
        Assertions.checkNotNull(resources2);
        this.resources = resources2;
    }
}
