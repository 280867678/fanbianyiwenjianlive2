package com.googlecode.mp4parser.boxes.threegpp26245;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractBox;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.List;

public class FontTableBox extends AbstractBox {
    public static final String TYPE = "ftab";
    List<FontTableBox$FontRecord> entries = new LinkedList();

    public FontTableBox() {
        super(TYPE);
    }

    protected long getContentSize() {
        int i = 2;
        for (FontTableBox$FontRecord size : this.entries) {
            i += size.getSize();
        }
        return (long) i;
    }

    public void _parseDetails(ByteBuffer byteBuffer) {
        int readUInt16 = IsoTypeReader.readUInt16(byteBuffer);
        for (int i = 0; i < readUInt16; i++) {
            FontTableBox$FontRecord fontTableBox$FontRecord = new FontTableBox$FontRecord();
            fontTableBox$FontRecord.parse(byteBuffer);
            this.entries.add(fontTableBox$FontRecord);
        }
    }

    protected void getContent(ByteBuffer byteBuffer) {
        IsoTypeWriter.writeUInt16(byteBuffer, this.entries.size());
        for (FontTableBox$FontRecord content : this.entries) {
            content.getContent(byteBuffer);
        }
    }

    public List<FontTableBox$FontRecord> getEntries() {
        return this.entries;
    }

    public void setEntries(List<FontTableBox$FontRecord> list) {
        this.entries = list;
    }
}
