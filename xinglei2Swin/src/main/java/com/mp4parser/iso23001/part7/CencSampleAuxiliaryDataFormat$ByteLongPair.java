package com.mp4parser.iso23001.part7;

class CencSampleAuxiliaryDataFormat$ByteLongPair extends CencSampleAuxiliaryDataFormat$AbstractPair {
    private byte clear;
    private long encrypted;
    final /* synthetic */ CencSampleAuxiliaryDataFormat this$0;

    public CencSampleAuxiliaryDataFormat$ByteLongPair(CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat, int i, long j) {
        this.this$0 = cencSampleAuxiliaryDataFormat;
        super(cencSampleAuxiliaryDataFormat);
        this.clear = (byte) i;
        this.encrypted = j;
    }

    public int clear() {
        return this.clear;
    }

    public long encrypted() {
        return this.encrypted;
    }
}
