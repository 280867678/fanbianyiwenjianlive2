package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.List;

public class ItemLocationBox extends AbstractFullBox {
    public static final String TYPE = "iloc";
    public int baseOffsetSize = 8;
    public int indexSize = 0;
    public List<ItemLocationBox$Item> items = new LinkedList();
    public int lengthSize = 8;
    public int offsetSize = 8;

    public ItemLocationBox() {
        super(TYPE);
    }

    protected long getContentSize() {
        long j = 8;
        for (ItemLocationBox$Item size : this.items) {
            j += (long) size.getSize();
        }
        return j;
    }

    protected void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        IsoTypeWriter.writeUInt8(byteBuffer, (this.offsetSize << 4) | this.lengthSize);
        if (getVersion() == 1) {
            IsoTypeWriter.writeUInt8(byteBuffer, (this.baseOffsetSize << 4) | this.indexSize);
        } else {
            IsoTypeWriter.writeUInt8(byteBuffer, this.baseOffsetSize << 4);
        }
        IsoTypeWriter.writeUInt16(byteBuffer, this.items.size());
        for (ItemLocationBox$Item content : this.items) {
            content.getContent(byteBuffer);
        }
    }

    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        int readUInt8 = IsoTypeReader.readUInt8(byteBuffer);
        this.offsetSize = readUInt8 >>> 4;
        this.lengthSize = readUInt8 & 15;
        readUInt8 = IsoTypeReader.readUInt8(byteBuffer);
        this.baseOffsetSize = readUInt8 >>> 4;
        if (getVersion() == 1) {
            this.indexSize = readUInt8 & 15;
        }
        readUInt8 = IsoTypeReader.readUInt16(byteBuffer);
        for (int i = 0; i < readUInt8; i++) {
            this.items.add(new ItemLocationBox$Item(this, byteBuffer));
        }
    }

    public int getOffsetSize() {
        return this.offsetSize;
    }

    public void setOffsetSize(int i) {
        this.offsetSize = i;
    }

    public int getLengthSize() {
        return this.lengthSize;
    }

    public void setLengthSize(int i) {
        this.lengthSize = i;
    }

    public int getBaseOffsetSize() {
        return this.baseOffsetSize;
    }

    public void setBaseOffsetSize(int i) {
        this.baseOffsetSize = i;
    }

    public int getIndexSize() {
        return this.indexSize;
    }

    public void setIndexSize(int i) {
        this.indexSize = i;
    }

    public List<ItemLocationBox$Item> getItems() {
        return this.items;
    }

    public void setItems(List<ItemLocationBox$Item> list) {
        this.items = list;
    }

    public ItemLocationBox$Item createItem(int i, int i2, int i3, long j, List<ItemLocationBox$Extent> list) {
        return new ItemLocationBox$Item(this, i, i2, i3, j, list);
    }

    ItemLocationBox$Item createItem(ByteBuffer byteBuffer) {
        return new ItemLocationBox$Item(this, byteBuffer);
    }

    public ItemLocationBox$Extent createExtent(long j, long j2, long j3) {
        return new ItemLocationBox$Extent(this, j, j2, j3);
    }

    ItemLocationBox$Extent createExtent(ByteBuffer byteBuffer) {
        return new ItemLocationBox$Extent(this, byteBuffer);
    }
}
