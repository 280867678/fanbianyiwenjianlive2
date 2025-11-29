package com.googlecode.mp4parser.boxes;

import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitWriterBuffer;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.List;

public class EC3SpecificBox extends AbstractBox {
    public static final String TYPE = "dec3";
    int dataRate;
    List<EC3SpecificBox$Entry> entries = new LinkedList();
    int numIndSub;

    public EC3SpecificBox() {
        super(TYPE);
    }

    public long getContentSize() {
        long j = 2;
        for (EC3SpecificBox$Entry eC3SpecificBox$Entry : this.entries) {
            j += eC3SpecificBox$Entry.num_dep_sub > 0 ? 4 : 3;
        }
        return j;
    }

    public void _parseDetails(ByteBuffer byteBuffer) {
        BitReaderBuffer bitReaderBuffer = new BitReaderBuffer(byteBuffer);
        this.dataRate = bitReaderBuffer.readBits(13);
        this.numIndSub = bitReaderBuffer.readBits(3) + 1;
        for (int i = 0; i < this.numIndSub; i++) {
            EC3SpecificBox$Entry eC3SpecificBox$Entry = new EC3SpecificBox$Entry();
            eC3SpecificBox$Entry.fscod = bitReaderBuffer.readBits(2);
            eC3SpecificBox$Entry.bsid = bitReaderBuffer.readBits(5);
            eC3SpecificBox$Entry.bsmod = bitReaderBuffer.readBits(5);
            eC3SpecificBox$Entry.acmod = bitReaderBuffer.readBits(3);
            eC3SpecificBox$Entry.lfeon = bitReaderBuffer.readBits(1);
            eC3SpecificBox$Entry.reserved = bitReaderBuffer.readBits(3);
            eC3SpecificBox$Entry.num_dep_sub = bitReaderBuffer.readBits(4);
            if (eC3SpecificBox$Entry.num_dep_sub > 0) {
                eC3SpecificBox$Entry.chan_loc = bitReaderBuffer.readBits(9);
            } else {
                eC3SpecificBox$Entry.reserved2 = bitReaderBuffer.readBits(1);
            }
            this.entries.add(eC3SpecificBox$Entry);
        }
    }

    public void getContent(ByteBuffer byteBuffer) {
        BitWriterBuffer bitWriterBuffer = new BitWriterBuffer(byteBuffer);
        bitWriterBuffer.writeBits(this.dataRate, 13);
        bitWriterBuffer.writeBits(this.entries.size() - 1, 3);
        for (EC3SpecificBox$Entry eC3SpecificBox$Entry : this.entries) {
            bitWriterBuffer.writeBits(eC3SpecificBox$Entry.fscod, 2);
            bitWriterBuffer.writeBits(eC3SpecificBox$Entry.bsid, 5);
            bitWriterBuffer.writeBits(eC3SpecificBox$Entry.bsmod, 5);
            bitWriterBuffer.writeBits(eC3SpecificBox$Entry.acmod, 3);
            bitWriterBuffer.writeBits(eC3SpecificBox$Entry.lfeon, 1);
            bitWriterBuffer.writeBits(eC3SpecificBox$Entry.reserved, 3);
            bitWriterBuffer.writeBits(eC3SpecificBox$Entry.num_dep_sub, 4);
            if (eC3SpecificBox$Entry.num_dep_sub > 0) {
                bitWriterBuffer.writeBits(eC3SpecificBox$Entry.chan_loc, 9);
            } else {
                bitWriterBuffer.writeBits(eC3SpecificBox$Entry.reserved2, 1);
            }
        }
    }

    public List<EC3SpecificBox$Entry> getEntries() {
        return this.entries;
    }

    public void setEntries(List<EC3SpecificBox$Entry> list) {
        this.entries = list;
    }

    public void addEntry(EC3SpecificBox$Entry eC3SpecificBox$Entry) {
        this.entries.add(eC3SpecificBox$Entry);
    }

    public int getDataRate() {
        return this.dataRate;
    }

    public void setDataRate(int i) {
        this.dataRate = i;
    }

    public int getNumIndSub() {
        return this.numIndSub;
    }

    public void setNumIndSub(int i) {
        this.numIndSub = i;
    }
}
