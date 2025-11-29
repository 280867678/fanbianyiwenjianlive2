package com.seven.movie.hotfix.pack.axmleditor.decode;

import com.seven.movie.hotfix.pack.axmleditor.utils.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public abstract class BXMLNode implements IVisitable {
    private List<BXMLNode> mChild;
    public Pair<Integer, Integer> mChunkSize = new Pair<>();
    public Pair<Integer, Integer> mLineNumber = new Pair<>();

    public abstract void prepare();

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Integer, T1, T2] */
    public BXMLNode() {
        this.mLineNumber.first = 0;
        this.mLineNumber.second = 0;
    }

    public void checkTag(int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException("Can't read current node");
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Integer, T1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Integer, T1] */
    public void readStart(IntReader intReader) throws IOException {
        this.mChunkSize.first = Integer.valueOf(intReader.readInt());
        this.mLineNumber.first = Integer.valueOf(intReader.readInt());
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Integer, T2] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Integer, T2] */
    public void readEnd(IntReader intReader) throws IOException {
        this.mChunkSize.second = Integer.valueOf(intReader.readInt());
        this.mLineNumber.second = Integer.valueOf(intReader.readInt());
    }

    public void writeStart(IntWriter intWriter) throws IOException {
        intWriter.writeInt(this.mChunkSize.first.intValue());
        intWriter.writeInt(this.mLineNumber.first.intValue());
    }

    public void writeEnd(IntWriter intWriter) throws IOException {
        intWriter.writeInt(this.mChunkSize.second.intValue());
        intWriter.writeInt(this.mLineNumber.second.intValue());
    }

    public boolean hasChild() {
        List<BXMLNode> list = this.mChild;
        return list != null && !list.isEmpty();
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
