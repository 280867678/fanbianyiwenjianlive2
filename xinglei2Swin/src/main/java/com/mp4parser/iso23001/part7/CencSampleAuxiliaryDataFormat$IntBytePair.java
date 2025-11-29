package com.mp4parser.iso23001.part7;

class CencSampleAuxiliaryDataFormat$IntBytePair extends CencSampleAuxiliaryDataFormat$AbstractPair {
    private int clear;
    private byte encrypted;
    final /* synthetic */ CencSampleAuxiliaryDataFormat this$0;

    public CencSampleAuxiliaryDataFormat$IntBytePair(CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat, int i, long j) {
        this.this$0 = cencSampleAuxiliaryDataFormat;
        super(cencSampleAuxiliaryDataFormat);
        this.clear = i;
        this.encrypted = (byte) ((int) j);
    }

    public int clear() {
        return this.clear;
    }

    public long encrypted() {
        return (long) this.encrypted;
    }
}
