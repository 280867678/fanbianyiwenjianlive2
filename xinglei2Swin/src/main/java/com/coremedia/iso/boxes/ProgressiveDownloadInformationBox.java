package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class ProgressiveDownloadInformationBox extends AbstractFullBox {
    public static final String TYPE = "pdin";
    List<ProgressiveDownloadInformationBox$Entry> entries = Collections.emptyList();

    public ProgressiveDownloadInformationBox() {
        super(TYPE);
    }

    protected long getContentSize() {
        return (long) ((this.entries.size() * 8) + 4);
    }

    protected void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        for (ProgressiveDownloadInformationBox$Entry progressiveDownloadInformationBox$Entry : this.entries) {
            IsoTypeWriter.writeUInt32(byteBuffer, progressiveDownloadInformationBox$Entry.getRate());
            IsoTypeWriter.writeUInt32(byteBuffer, progressiveDownloadInformationBox$Entry.getInitialDelay());
        }
    }

    public List<ProgressiveDownloadInformationBox$Entry> getEntries() {
        return this.entries;
    }

    public void setEntries(List<ProgressiveDownloadInformationBox$Entry> list) {
        this.entries = list;
    }

    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.entries = new LinkedList();
        while (byteBuffer.remaining() >= 8) {
            this.entries.add(new ProgressiveDownloadInformationBox$Entry(IsoTypeReader.readUInt32(byteBuffer), IsoTypeReader.readUInt32(byteBuffer)));
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ProgressiveDownloadInfoBox{entries=");
        stringBuilder.append(this.entries);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
