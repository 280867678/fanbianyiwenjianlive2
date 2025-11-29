package com.seven.movie.hotfix.pack.axmleditor.decode;

import com.seven.movie.hotfix.pack.axmleditor.utils.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public abstract class BXMLNode implements IVisitable {
    private List<BXMLNode> mChild;
    public Pair<Integer, Integer> mChunkSize = new Pair();
    public Pair<Integer, Integer> mLineNumber = new Pair();

    public abstract void prepare();

    public BXMLNode() {
        Pair pair = this.mLineNumber;
        Integer valueOf = Integer.valueOf(0);
        pair.first = valueOf;
        this.mLineNumber.second = valueOf;
    }

    public void checkTag(int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException("Can't read current node");
        }
    }

    public void readStart(IntReader intReader) throws IOException {
        this.mChunkSize.first = Integer.valueOf(intReader.readInt());
        this.mLineNumber.first = Integer.valueOf(intReader.readInt());
    }

    public void readEnd(IntReader intReader) throws IOException {
        this.mChunkSize.second = Integer.valueOf(intReader.readInt());
        this.mLineNumber.second = Integer.valueOf(intReader.readInt());
    }

    public void writeStart(IntWriter intWriter) throws IOException {
        intWriter.writeInt(((Integer) this.mChunkSize.first).intValue());
        intWriter.writeInt(((Integer) this.mLineNumber.first).intValue());
    }

    public void writeEnd(IntWriter intWriter) throws IOException {
        intWriter.writeInt(((Integer) this.mChunkSize.second).intValue());
        intWriter.writeInt(((Integer) this.mLineNumber.second).intValue());
    }

    public boolean hasChild() {
        List list = this.mChild;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public List<BXMLNode> getChildren() {
        return this.mChild;
    }

    public void addChild(BXMLNode bXMLNode) {
        if (this.mChild == null) {
            this.mChild = new ArrayList();
        }
        if (bXMLNode != null) {
            this.mChild.add(bXMLNode);
        }
    }

    public Pair<Integer, Integer> getSize() {
        return this.mChunkSize;
    }

    public Pair<Integer, Integer> getLineNumber() {
        return this.mLineNumber;
    }
}
