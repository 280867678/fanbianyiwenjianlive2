package com.googlecode.mp4parser.contentprotection;

import java.nio.ByteBuffer;

public class PlayReadyHeader$PlayReadyRecord$DefaulPlayReadyRecord extends PlayReadyHeader$PlayReadyRecord {
    ByteBuffer value;

    public PlayReadyHeader$PlayReadyRecord$DefaulPlayReadyRecord(int i) {
        super(i);
    }

    public void parse(ByteBuffer byteBuffer) {
        this.value = byteBuffer.duplicate();
    }

    public ByteBuffer getValue() {
        return this.value;
    }
}
