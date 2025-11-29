package com.google.android.exoplayer2.source.hls;

import android.support.annotation.AbstractC0209ag;
import java.io.IOException;

/* loaded from: classes4.dex */
public final class SampleQueueMappingException extends IOException {
    public SampleQueueMappingException(@AbstractC0209ag String str) {
        super("Unable to bind a sample queue to TrackGroup with mime type " + str + ".");
    }
}
