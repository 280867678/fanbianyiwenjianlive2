package com.mp4parser.iso23001.part7;

class CencSampleAuxiliaryDataFormat$ShortLongPair extends CencSampleAuxiliaryDataFormat$AbstractPair {
    private short clear;
    private long encrypted;
    final /* synthetic */ CencSampleAuxiliaryDataFormat this$0;

    public CencSampleAuxiliaryDataFormat$ShortLongPair(CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat, int i, long j) {
        this.this$0 = cencSampleAuxiliaryDataFormat;
        super(cencSampleAuxiliaryDataFormat);
        this.clear = (short) i;
        this.encrypted = j;
    }

    public int clear() {
        return this.clear;
    }

    public long encrypted() {
        return this.encrypted;
    }
}
