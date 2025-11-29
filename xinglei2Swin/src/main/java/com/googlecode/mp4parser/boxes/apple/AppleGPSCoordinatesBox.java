package com.googlecode.mp4parser.boxes.apple;

import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractBox;
import java.nio.ByteBuffer;

public class AppleGPSCoordinatesBox extends AbstractBox {
    private static final int DEFAULT_LANG = 5575;
    public static final String TYPE = "©xyz";
    String coords;
    int lang = DEFAULT_LANG;

    public AppleGPSCoordinatesBox() {
        super(TYPE);
    }

    public String getValue() {
        return this.coords;
    }

    public void setValue(String str) {
        this.lang = DEFAULT_LANG;
        this.coords = str;
    }

    protected long getContentSize() {
        return (long) (Utf8.utf8StringLengthInBytes(this.coords) + 4);
    }

    protected void getContent(ByteBuffer byteBuffer) {
        byteBuffer.putShort((short) this.coords.length());
        byteBuffer.putShort((short) this.lang);
        byteBuffer.put(Utf8.convert(this.coords));
    }

    protected void _parseDetails(ByteBuffer byteBuffer) {
        short s = byteBuffer.getShort();
        this.lang = byteBuffer.getShort();
        byte[] bArr = new byte[s];
        byteBuffer.get(bArr);
        this.coords = Utf8.convert(bArr);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppleGPSCoordinatesBox[");
        stringBuilder.append(this.coords);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
