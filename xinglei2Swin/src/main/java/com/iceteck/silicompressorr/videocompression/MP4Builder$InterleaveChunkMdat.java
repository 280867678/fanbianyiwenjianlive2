package com.iceteck.silicompressorr.videocompression;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.mdat.MediaDataBox;
import com.googlecode.mp4parser.DataSource;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

class MP4Builder$InterleaveChunkMdat implements Box {
    private long contentSize;
    private long dataOffset;
    private Container parent;
    final /* synthetic */ MP4Builder this$0;

    private boolean isSmallBox(long j) {
        return j + 8 < 4294967296L;
    }

    public String getType() {
        return MediaDataBox.TYPE;
    }

    public void parse(DataSource dataSource, ByteBuffer byteBuffer, long j, BoxParser boxParser) throws IOException {
    }

    private MP4Builder$InterleaveChunkMdat(MP4Builder mP4Builder) {
        this.this$0 = mP4Builder;
        this.contentSize = 1073741824;
        this.dataOffset = 0;
    }

    public Container getParent() {
        return this.parent;
    }

    public long getOffset() {
        return this.dataOffset;
    }

    public void setDataOffset(long j) {
        this.dataOffset = j;
    }

    public void setParent(Container container) {
        this.parent = container;
    }

    public void setContentSize(long j) {
        this.contentSize = j;
    }

    public long getContentSize() {
        return this.contentSize;
    }

    public long getSize() {
        return this.contentSize + 16;
    }

    public void getBox(WritableByteChannel writableByteChannel) throws IOException {
        ByteBuffer allocate = ByteBuffer.allocate(16);
        long size = getSize();
        if (isSmallBox(size)) {
            IsoTypeWriter.writeUInt32(allocate, size);
        } else {
            IsoTypeWriter.writeUInt32(allocate, 1);
        }
        allocate.put(IsoFile.fourCCtoBytes(MediaDataBox.TYPE));
        if (isSmallBox(size)) {
            allocate.put(new byte[8]);
        } else {
            IsoTypeWriter.writeUInt64(allocate, size);
        }
        allocate.rewind();
        writableByteChannel.write(allocate);
    }
}
