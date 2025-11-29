package com.mp4parser.iso14496.part30;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractBox;
import java.nio.ByteBuffer;

public class WebVTTConfigurationBox extends AbstractBox {
    public static final String TYPE = "vttC";
    String config;

    public WebVTTConfigurationBox() {
        super(TYPE);
    }

    protected long getContentSize() {
        return (long) Utf8.utf8StringLengthInBytes(this.config);
    }

    protected void getContent(ByteBuffer byteBuffer) {
        byteBuffer.put(Utf8.convert(this.config));
    }

    protected void _parseDetails(ByteBuffer byteBuffer) {
        this.config = IsoTypeReader.readString(byteBuffer, byteBuffer.remaining());
    }

    public String getConfig() {
        return this.config;
    }

    public void setConfig(String str) {
        this.config = str;
    }
}
