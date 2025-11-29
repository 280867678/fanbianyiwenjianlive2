package com.seven.movie.hotfix.pack.axmleditor.decode;

import java.io.IOException;
import java.util.List;

public class BTXTNode extends BXMLNode implements IVisitable {
    private final int TAG = 1048836;
    private int mRawName;

    public boolean hasChild() {
        return false;
    }

    public void prepare() {
    }

    public void readEnd(IntReader intReader) throws IOException {
    }

    public void writeEnd(IntWriter intWriter) {
    }

    public void checkTag(int i) throws IOException {
        super.checkTag(1048836, i);
    }

    public void readStart(IntReader intReader) throws IOException {
        super.readStart(intReader);
        this.mRawName = intReader.readInt();
        intReader.readInt();
        intReader.readInt();
    }

    public void writeStart(IntWriter intWriter) throws IOException {
        intWriter.writeInt(1048836);
        super.writeStart(intWriter);
        intWriter.writeInt(this.mRawName);
        intWriter.writeInt(0);
        intWriter.writeInt(0);
    }

    public int getName() {
        return this.mRawName;
    }

    public List<BXMLNode> getChildren() {
        throw new RuntimeException("Text node has no child");
    }

    public void addChild(BXMLNode bXMLNode) {
        throw new RuntimeException("Can't add child to Text node");
    }

    public void accept(IVisitor iVisitor) {
        iVisitor.visit(this);
    }
}
