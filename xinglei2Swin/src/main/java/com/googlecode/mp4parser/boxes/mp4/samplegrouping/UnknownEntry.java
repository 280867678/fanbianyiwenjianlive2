package com.googlecode.mp4parser.boxes.mp4.samplegrouping;

import com.coremedia.iso.Hex;
import java.nio.ByteBuffer;

public class UnknownEntry extends GroupEntry {
    private ByteBuffer content;
    private String type;

    public UnknownEntry(String str) {
        this.type = str;
    }

    public String getType() {
        return this.type;
    }

    public ByteBuffer getContent() {
        return this.content;
    }

    public void setContent(ByteBuffer byteBuffer) {
        this.content = (ByteBuffer) byteBuffer.duplicate().rewind();
    }

    public void parse(ByteBuffer byteBuffer) {
        this.content = (ByteBuffer) byteBuffer.duplicate().rewind();
    }

    public ByteBuffer get() {
        return this.content.duplicate();
    }

    public String toString() {
        ByteBuffer duplicate = this.content.duplicate();
        duplicate.rewind();
        byte[] bArr = new byte[duplicate.limit()];
        duplicate.get(bArr);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UnknownEntry{content=");
        stringBuilder.append(Hex.encodeHex(bArr));
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (UnknownEntry.class == obj.getClass()) {
                UnknownEntry unknownEntry = (UnknownEntry) obj;
                ByteBuffer byteBuffer = this.content;
                obj = unknownEntry.content;
                if (byteBuffer == null) {
                    return obj == null;
                } else {
                    if (byteBuffer.equals(obj) == null) {
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        ByteBuffer byteBuffer = this.content;
        return byteBuffer != null ? byteBuffer.hashCode() : 0;
    }
}
