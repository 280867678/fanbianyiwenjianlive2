package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekMap$Unseekable;
import java.io.IOException;

final class StreamReader$UnseekableOggSeeker implements OggSeeker {
    public long read(ExtractorInput extractorInput) throws IOException, InterruptedException {
        return -1;
    }

    public long startSeek(long j) {
        return 0;
    }

    private StreamReader$UnseekableOggSeeker() {
    }

    public SeekMap createSeekMap() {
        return new SeekMap$Unseekable(C.TIME_UNSET);
    }
}
