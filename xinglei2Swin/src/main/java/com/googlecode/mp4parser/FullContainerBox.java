package com.googlecode.mp4parser;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.FullBox;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.List;
import java.util.logging.Logger;

public abstract class FullContainerBox extends AbstractContainerBox implements FullBox {
    private static Logger LOG = Logger.getLogger(FullContainerBox.class.getName());
    private int flags;
    private int version;

    public int getVersion() {
        return this.version;
    }

    public void setVersion(int i) {
        this.version = i;
    }

    public int getFlags() {
        return this.flags;
    }

    public void setFlags(int i) {
        this.flags = i;
    }

    public <T extends Box> List<T> getBoxes(Class<T> cls) {
        return getBoxes(cls, false);
    }

    public FullContainerBox(String str) {
        super(str);
    }

    public void parse(DataSource dataSource, ByteBuffer byteBuffer, long j, BoxParser boxParser) throws IOException {
        ByteBuffer allocate = ByteBuffer.allocate(4);
        dataSource.read(allocate);
        parseVersionAndFlags((ByteBuffer) allocate.rewind());
        super.parse(dataSource, byteBuffer, j, boxParser);
    }

    public void getBox(WritableByteChannel writableByteChannel) throws IOException {
        super.getBox(writableByteChannel);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(FullContainerBox.class.getSimpleName());
        stringBuilder.append("[childBoxes]");
        return stringBuilder.toString();
    }

    protected final long parseVersionAndFlags(ByteBuffer byteBuffer) {
        this.version = IsoTypeReader.readUInt8(byteBuffer);
        this.flags = IsoTypeReader.readUInt24(byteBuffer);
        return 4;
    }

    protected final void writeVersionAndFlags(ByteBuffer byteBuffer) {
        IsoTypeWriter.writeUInt8(byteBuffer, this.version);
        IsoTypeWriter.writeUInt24(byteBuffer, this.flags);
    }

    protected ByteBuffer getHeader() {
        ByteBuffer wrap;
        if (!this.largeBox) {
            if (getSize() < 4294967296L) {
                wrap = ByteBuffer.wrap(new byte[]{(byte) 0, (byte) 0, (byte) 0, (byte) 0, r0.type.getBytes()[0], r0.type.getBytes()[1], r0.type.getBytes()[2], r0.type.getBytes()[3], (byte) 0, (byte) 0, (byte) 0, (byte) 0});
                IsoTypeWriter.writeUInt32(wrap, getSize());
                wrap.position(8);
                writeVersionAndFlags(wrap);
                wrap.rewind();
                return wrap;
            }
        }
        wrap = ByteBuffer.wrap(new byte[]{(byte) 0, (byte) 0, (byte) 0, (byte) 1, r0.type.getBytes()[0], r0.type.getBytes()[1], r0.type.getBytes()[2], r0.type.getBytes()[3], (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0});
        wrap.position(8);
        IsoTypeWriter.writeUInt64(wrap, getSize());
        writeVersionAndFlags(wrap);
        wrap.rewind();
        return wrap;
    }
}
