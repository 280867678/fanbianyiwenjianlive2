package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.extractor.SeekMap;

/* loaded from: classes.dex */
public interface Seeker extends SeekMap {

    /* loaded from: classes.dex */
    public static class UnseekableSeeker extends SeekMap.Unseekable implements Seeker {
        public UnseekableSeeker() {
            super(-9223372036854775807L);
        }

        @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
        /* renamed from: a */
        public long mo29134a() {
            return -1L;
        }

        @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
        /* renamed from: a */
        public long mo29132a(long j) {
            return 0L;
        }
    }

    /* renamed from: a */
    long mo29134a();

    /* renamed from: a */
    long mo29132a(long j);
}
