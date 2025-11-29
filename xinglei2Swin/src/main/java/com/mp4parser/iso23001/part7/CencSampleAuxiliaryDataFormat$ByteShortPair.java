package com.mp4parser.iso23001.part7;

class CencSampleAuxiliaryDataFormat$ByteShortPair extends CencSampleAuxiliaryDataFormat$AbstractPair {
    private byte clear;
    private short encrypted;
    final /* synthetic */ CencSampleAuxiliaryDataFormat this$0;

    public CencSampleAuxiliaryDataFormat$ByteShortPair(CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat, int i, long j) {
        this.this$0 = cencSampleAuxiliaryDataFormat;
        super(cencSampleAuxiliaryDataFormat);
        this.clear = (byte) i;
        this.encrypted = (short) ((int) j);
    }

    public int clear() {
        return this.clear;
    }

    public long encrypted() {
        return (long) this.encrypted;
    }
}
