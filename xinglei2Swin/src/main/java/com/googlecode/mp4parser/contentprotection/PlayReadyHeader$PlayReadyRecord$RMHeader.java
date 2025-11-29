package com.googlecode.mp4parser.contentprotection;

import java.nio.ByteBuffer;
import org.apache.commons.compress.utils.CharsetNames;

public class PlayReadyHeader$PlayReadyRecord$RMHeader extends PlayReadyHeader$PlayReadyRecord {
    String header;

    public PlayReadyHeader$PlayReadyRecord$RMHeader() {
        super(1);
    }

    public void parse(ByteBuffer byteBuffer) {
        try {
            byte[] bArr = new byte[byteBuffer.slice().limit()];
            byteBuffer.get(bArr);
            this.header = new String(bArr, CharsetNames.UTF_16LE);
        } catch (ByteBuffer byteBuffer2) {
            throw new RuntimeException(byteBuffer2);
        }
    }

    public ByteBuffer getValue() {
        try {
            return ByteBuffer.wrap(this.header.getBytes(CharsetNames.UTF_16LE));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public void setHeader(String str) {
        this.header = str;
    }

    public String getHeader() {
        return this.header;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RMHeader");
        stringBuilder.append("{length=");
        stringBuilder.append(getValue().limit());
        stringBuilder.append(", header='");
        stringBuilder.append(this.header);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
