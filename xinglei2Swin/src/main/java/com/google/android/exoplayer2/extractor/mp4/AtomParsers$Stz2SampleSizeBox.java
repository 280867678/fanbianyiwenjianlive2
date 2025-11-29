package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox;
import com.google.android.exoplayer2.util.ParsableByteArray;

final class AtomParsers$Stz2SampleSizeBox implements SampleSizeBox {
    private int currentByte;
    private final ParsableByteArray data;
    private final int fieldSize = (this.data.readUnsignedIntToInt() & 255);
    private final int sampleCount = this.data.readUnsignedIntToInt();
    private int sampleIndex;

    public boolean isFixedSampleSize() {
        return false;
    }

    public AtomParsers$Stz2SampleSizeBox(Atom$LeafAtom atom$LeafAtom) {
        this.data = atom$LeafAtom.data;
        this.data.setPosition(12);
    }

    public int getSampleCount() {
        return this.sampleCount;
    }

    public int readNextSampleSize() {
        int i = this.fieldSize;
        if (i == 8) {
            return this.data.readUnsignedByte();
        }
        if (i == 16) {
            return this.data.readUnsignedShort();
        }
        i = this.sampleIndex;
        this.sampleIndex = i + 1;
        if (i % 2 != 0) {
            return this.currentByte & 15;
        }
        this.currentByte = this.data.readUnsignedByte();
        return (this.currentByte & 240) >> 4;
    }
}
