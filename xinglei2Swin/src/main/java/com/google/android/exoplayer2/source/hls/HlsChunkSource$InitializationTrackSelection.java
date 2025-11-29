package com.google.android.exoplayer2.source.hls;

import android.os.SystemClock;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.trackselection.BaseTrackSelection;

final class HlsChunkSource$InitializationTrackSelection extends BaseTrackSelection {
    private int selectedIndex;

    public Object getSelectionData() {
        return null;
    }

    public int getSelectionReason() {
        return 0;
    }

    public HlsChunkSource$InitializationTrackSelection(TrackGroup trackGroup, int[] iArr) {
        super(trackGroup, iArr);
        this.selectedIndex = indexOf(trackGroup.getFormat(null));
    }

    public void updateSelectedTrack(long j, long j2, long j3) {
        j = SystemClock.elapsedRealtime();
        if (isBlacklisted(this.selectedIndex, j) != null) {
            j2 = this.length - 1;
            while (j2 >= null) {
                if (isBlacklisted(j2, j)) {
                    j2--;
                } else {
                    this.selectedIndex = j2;
                    return;
                }
            }
            throw new IllegalStateException();
        }
    }

    public int getSelectedIndex() {
        return this.selectedIndex;
    }
}
