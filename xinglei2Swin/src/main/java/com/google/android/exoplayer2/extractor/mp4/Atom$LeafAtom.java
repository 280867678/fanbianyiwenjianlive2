package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.util.ParsableByteArray;

final class Atom$LeafAtom extends Atom {
    public final ParsableByteArray data;

    public Atom$LeafAtom(int i, ParsableByteArray parsableByteArray) {
        super(i);
        this.data = parsableByteArray;
    }
}
