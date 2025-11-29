package com.mp4parser.iso23001.part7;

class CencSampleAuxiliaryDataFormat$ShortShortPair extends CencSampleAuxiliaryDataFormat$AbstractPair {
    private short clear;
    private short encrypted;
    final /* synthetic */ CencSampleAuxiliaryDataFormat this$0;

    public CencSampleAuxiliaryDataFormat$ShortShortPair(CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat, int i, long j) {
        this.this$0 = cencSampleAuxiliaryDataFormat;
        super(cencSampleAuxiliaryDataFormat);
        this.clear = (short) i;
        this.encrypted = (short) ((int) j);
    }

    public int clear() {
        return this.clear;
    }

    public long encrypted() {
        return (long) this.encrypted;
    }
}
