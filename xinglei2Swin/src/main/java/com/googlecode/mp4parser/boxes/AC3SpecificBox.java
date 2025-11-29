package com.googlecode.mp4parser.boxes;

import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitWriterBuffer;
import java.nio.ByteBuffer;

public class AC3SpecificBox extends AbstractBox {
    public static final String TYPE = "dac3";
    int acmod;
    int bitRateCode;
    int bsid;
    int bsmod;
    int fscod;
    int lfeon;
    int reserved;

    protected long getContentSize() {
        return 3;
    }

    public AC3SpecificBox() {
        super(TYPE);
    }

    public void _parseDetails(ByteBuffer byteBuffer) {
        BitReaderBuffer bitReaderBuffer = new BitReaderBuffer(byteBuffer);
        this.fscod = bitReaderBuffer.readBits(2);
        this.bsid = bitReaderBuffer.readBits(5);
        this.bsmod = bitReaderBuffer.readBits(3);
        this.acmod = bitReaderBuffer.readBits(3);
        this.lfeon = bitReaderBuffer.readBits(1);
        this.bitRateCode = bitReaderBuffer.readBits(5);
        this.reserved = bitReaderBuffer.readBits(5);
    }

    protected void getContent(ByteBuffer byteBuffer) {
        BitWriterBuffer bitWriterBuffer = new BitWriterBuffer(byteBuffer);
        bitWriterBuffer.writeBits(this.fscod, 2);
        bitWriterBuffer.writeBits(this.bsid, 5);
        bitWriterBuffer.writeBits(this.bsmod, 3);
        bitWriterBuffer.writeBits(this.acmod, 3);
        bitWriterBuffer.writeBits(this.lfeon, 1);
        bitWriterBuffer.writeBits(this.bitRateCode, 5);
        bitWriterBuffer.writeBits(this.reserved, 5);
    }

    public int getFscod() {
        return this.fscod;
    }

    public void setFscod(int i) {
        this.fscod = i;
    }

    public int getBsid() {
        return this.bsid;
    }

    public void setBsid(int i) {
        this.bsid = i;
    }

    public int getBsmod() {
        return this.bsmod;
    }

    public void setBsmod(int i) {
        this.bsmod = i;
    }

    public int getAcmod() {
        return this.acmod;
    }

    public void setAcmod(int i) {
        this.acmod = i;
    }

    public int getLfeon() {
        return this.lfeon;
    }

    public void setLfeon(int i) {
        this.lfeon = i;
    }

    public int getBitRateCode() {
        return this.bitRateCode;
    }

    public void setBitRateCode(int i) {
        this.bitRateCode = i;
    }

    public int getReserved() {
        return this.reserved;
    }

    public void setReserved(int i) {
        this.reserved = i;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AC3SpecificBox{fscod=");
        stringBuilder.append(this.fscod);
        stringBuilder.append(", bsid=");
        stringBuilder.append(this.bsid);
        stringBuilder.append(", bsmod=");
        stringBuilder.append(this.bsmod);
        stringBuilder.append(", acmod=");
        stringBuilder.append(this.acmod);
        stringBuilder.append(", lfeon=");
        stringBuilder.append(this.lfeon);
        stringBuilder.append(", bitRateCode=");
        stringBuilder.append(this.bitRateCode);
        stringBuilder.append(", reserved=");
        stringBuilder.append(this.reserved);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
