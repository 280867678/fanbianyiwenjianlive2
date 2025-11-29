package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.extractor.SeekMap;

/* loaded from: classes6.dex */
public interface Seeker extends SeekMap {

    /* loaded from: classes6.dex */
    public static class UnseekableSeeker extends SeekMap.Unseekable implements Seeker {
        public UnseekableSeeker() {
            super(C1080C.TIME_UNSET);
        }

        @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
        public long getDataEndPosition() {
            return -1L;
        }

        @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
        public long getTimeUs(long j) {
            return 0L;
        }
    }

    long getDataEndPosition();

    long getTimeUs(long j);
}
