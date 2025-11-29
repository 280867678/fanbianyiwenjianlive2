package com.mp4parser.iso23001.part7;

class CencSampleAuxiliaryDataFormat$IntIntPair extends CencSampleAuxiliaryDataFormat$AbstractPair {
    private int clear;
    private int encrypted;
    final /* synthetic */ CencSampleAuxiliaryDataFormat this$0;

    public CencSampleAuxiliaryDataFormat$IntIntPair(CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat, int i, long j) {
        this.this$0 = cencSampleAuxiliaryDataFormat;
        super(cencSampleAuxiliaryDataFormat);
        this.clear = i;
        this.encrypted = (int) j;
    }

    public int clear() {
        return this.clear;
    }

    public long encrypted() {
        return (long) this.encrypted;
    }
}
