package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox;
import com.google.android.exoplayer2.util.ParsableByteArray;

final class AtomParsers$StszSampleSizeBox implements SampleSizeBox {
    private final ParsableByteArray data;
    private final int fixedSampleSize = this.data.readUnsignedIntToInt();
    private final int sampleCount = this.data.readUnsignedIntToInt();

    public AtomParsers$StszSampleSizeBox(Atom$LeafAtom atom$LeafAtom) {
        this.data = atom$LeafAtom.data;
        this.data.setPosition(12);
    }

    public int getSampleCount() {
        return this.sampleCount;
    }

    public int readNextSampleSize() {
        int i = this.fixedSampleSize;
        return i == 0 ? this.data.readUnsignedIntToInt() : i;
    }

    public boolean isFixedSampleSize() {
        return this.fixedSampleSize != 0;
    }
}
