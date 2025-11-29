package com.googlecode.mp4parser.boxes.mp4;

import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor;
import java.nio.ByteBuffer;

public class ESDescriptorBox extends AbstractDescriptorBox {
    public static final String TYPE = "esds";

    public ESDescriptorBox() {
        super(TYPE);
    }

    public ESDescriptor getEsDescriptor() {
        return (ESDescriptor) super.getDescriptor();
    }

    public void setEsDescriptor(ESDescriptor eSDescriptor) {
        super.setDescriptor(eSDescriptor);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (ESDescriptorBox.class == obj.getClass()) {
                ESDescriptorBox eSDescriptorBox = (ESDescriptorBox) obj;
                ByteBuffer byteBuffer = this.data;
                obj = eSDescriptorBox.data;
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
        ByteBuffer byteBuffer = this.data;
        return byteBuffer != null ? byteBuffer.hashCode() : 0;
    }
}
