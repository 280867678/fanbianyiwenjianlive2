package com.googlecode.mp4parser.contentprotection;

import java.nio.ByteBuffer;

public class PlayReadyHeader$PlayReadyRecord$EmeddedLicenseStore extends PlayReadyHeader$PlayReadyRecord {
    ByteBuffer value;

    public PlayReadyHeader$PlayReadyRecord$EmeddedLicenseStore() {
        super(3);
    }

    public void parse(ByteBuffer byteBuffer) {
        this.value = byteBuffer.duplicate();
    }

    public ByteBuffer getValue() {
        return this.value;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("EmeddedLicenseStore");
        stringBuilder.append("{length=");
        stringBuilder.append(getValue().limit());
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
