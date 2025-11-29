package com.coremedia.iso.boxes;

import com.googlecode.mp4parser.AbstractBox;
import java.nio.ByteBuffer;

public class UserBox extends AbstractBox {
    public static final String TYPE = "uuid";
    byte[] data;

    public UserBox(byte[] bArr) {
        super(TYPE, bArr);
    }

    protected long getContentSize() {
        return (long) this.data.length;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UserBox[type=");
        stringBuilder.append(getType());
        stringBuilder.append(";userType=");
        stringBuilder.append(new String(getUserType()));
        stringBuilder.append(";contentLength=");
        stringBuilder.append(this.data.length);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public byte[] getData() {
        return this.data;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public void _parseDetails(ByteBuffer byteBuffer) {
        this.data = new byte[byteBuffer.remaining()];
        byteBuffer.get(this.data);
    }

    protected void getContent(ByteBuffer byteBuffer) {
        byteBuffer.put(this.data);
    }
}
