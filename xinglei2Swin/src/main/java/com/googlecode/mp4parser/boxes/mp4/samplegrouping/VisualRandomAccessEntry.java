package com.googlecode.mp4parser.boxes.mp4.samplegrouping;

import java.nio.ByteBuffer;

public class VisualRandomAccessEntry extends GroupEntry {
    public static final String TYPE = "rap ";
    private short numLeadingSamples;
    private boolean numLeadingSamplesKnown;

    public String getType() {
        return TYPE;
    }

    public boolean isNumLeadingSamplesKnown() {
        return this.numLeadingSamplesKnown;
    }

    public void setNumLeadingSamplesKnown(boolean z) {
        this.numLeadingSamplesKnown = z;
    }

    public short getNumLeadingSamples() {
        return this.numLeadingSamples;
    }

    public void setNumLeadingSamples(short s) {
        this.numLeadingSamples = s;
    }

    public void parse(ByteBuffer byteBuffer) {
        byteBuffer = byteBuffer.get();
        this.numLeadingSamplesKnown = (byteBuffer & 128) == 128;
        this.numLeadingSamples = (short) (byteBuffer & 127);
    }

    public ByteBuffer get() {
        ByteBuffer allocate = ByteBuffer.allocate(1);
        allocate.put((byte) ((this.numLeadingSamplesKnown ? 128 : 0) | (this.numLeadingSamples & 127)));
        allocate.rewind();
        return allocate;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (VisualRandomAccessEntry.class == obj.getClass()) {
                VisualRandomAccessEntry visualRandomAccessEntry = (VisualRandomAccessEntry) obj;
                return this.numLeadingSamples == visualRandomAccessEntry.numLeadingSamples && this.numLeadingSamplesKnown == visualRandomAccessEntry.numLeadingSamplesKnown;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.numLeadingSamplesKnown * 31) + this.numLeadingSamples;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VisualRandomAccessEntry");
        stringBuilder.append("{numLeadingSamplesKnown=");
        stringBuilder.append(this.numLeadingSamplesKnown);
        stringBuilder.append(", numLeadingSamples=");
        stringBuilder.append(this.numLeadingSamples);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
