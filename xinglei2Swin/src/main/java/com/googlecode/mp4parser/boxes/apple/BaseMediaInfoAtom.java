package com.googlecode.mp4parser.boxes.apple;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import java.nio.ByteBuffer;

public class BaseMediaInfoAtom extends AbstractFullBox {
    public static final String TYPE = "gmin";
    short balance;
    short graphicsMode = (short) 64;
    int opColorB = 32768;
    int opColorG = 32768;
    int opColorR = 32768;
    short reserved;

    protected long getContentSize() {
        return 16;
    }

    public BaseMediaInfoAtom() {
        super(TYPE);
    }

    protected void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        byteBuffer.putShort(this.graphicsMode);
        IsoTypeWriter.writeUInt16(byteBuffer, this.opColorR);
        IsoTypeWriter.writeUInt16(byteBuffer, this.opColorG);
        IsoTypeWriter.writeUInt16(byteBuffer, this.opColorB);
        byteBuffer.putShort(this.balance);
        byteBuffer.putShort(this.reserved);
    }

    protected void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.graphicsMode = byteBuffer.getShort();
        this.opColorR = IsoTypeReader.readUInt16(byteBuffer);
        this.opColorG = IsoTypeReader.readUInt16(byteBuffer);
        this.opColorB = IsoTypeReader.readUInt16(byteBuffer);
        this.balance = byteBuffer.getShort();
        this.reserved = byteBuffer.getShort();
    }

    public short getGraphicsMode() {
        return this.graphicsMode;
    }

    public void setGraphicsMode(short s) {
        this.graphicsMode = s;
    }

    public int getOpColorR() {
        return this.opColorR;
    }

    public void setOpColorR(int i) {
        this.opColorR = i;
    }

    public int getOpColorG() {
        return this.opColorG;
    }

    public void setOpColorG(int i) {
        this.opColorG = i;
    }

    public int getOpColorB() {
        return this.opColorB;
    }

    public void setOpColorB(int i) {
        this.opColorB = i;
    }

    public short getBalance() {
        return this.balance;
    }

    public void setBalance(short s) {
        this.balance = s;
    }

    public short getReserved() {
        return this.reserved;
    }

    public void setReserved(short s) {
        this.reserved = s;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BaseMediaInfoAtom{graphicsMode=");
        stringBuilder.append(this.graphicsMode);
        stringBuilder.append(", opColorR=");
        stringBuilder.append(this.opColorR);
        stringBuilder.append(", opColorG=");
        stringBuilder.append(this.opColorG);
        stringBuilder.append(", opColorB=");
        stringBuilder.append(this.opColorB);
        stringBuilder.append(", balance=");
        stringBuilder.append(this.balance);
        stringBuilder.append(", reserved=");
        stringBuilder.append(this.reserved);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
