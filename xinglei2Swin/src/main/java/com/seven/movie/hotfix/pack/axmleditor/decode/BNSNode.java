package com.seven.movie.hotfix.pack.axmleditor.decode;

import java.io.IOException;

public class BNSNode extends BXMLNode {
    private final int TAG_END = 1048833;
    private final int TAG_START = 1048832;
    private int mPrefix;
    private int mUri;

    public void prepare() {
    }

    public void checkStartTag(int i) throws IOException {
        checkTag(1048832, i);
    }

    public void checkEndTag(int i) throws IOException {
        checkTag(1048833, i);
    }

    public void readStart(IntReader intReader) throws IOException {
        super.readStart(intReader);
        intReader.readInt();
        this.mPrefix = intReader.readInt();
        this.mUri = intReader.readInt();
    }

    public void readEnd(IntReader intReader) throws IOException {
        super.readEnd(intReader);
        intReader.readInt();
        int readInt = intReader.readInt();
        intReader = intReader.readInt();
        if (readInt != this.mPrefix || intReader != this.mUri) {
            throw new IOException("Invalid end element");
        }
    }

    public void writeStart(IntWriter intWriter) throws IOException {
        intWriter.writeInt(1048832);
        super.writeStart(intWriter);
        intWriter.writeInt(-1);
        intWriter.writeInt(this.mPrefix);
        intWriter.writeInt(this.mUri);
    }

    public void writeEnd(IntWriter intWriter) throws IOException {
        intWriter.writeInt(1048833);
        super.writeEnd(intWriter);
        intWriter.writeInt(-1);
        intWriter.writeInt(this.mPrefix);
        intWriter.writeInt(this.mUri);
    }

    public int getPrefix() {
        return this.mPrefix;
    }

    public int getUri() {
        return this.mUri;
    }

    public void accept(IVisitor iVisitor) {
        iVisitor.visit(this);
    }
}
