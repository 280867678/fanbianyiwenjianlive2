package com.seven.movie.hotfix.pack.axmleditor.decode;

import com.seven.movie.hotfix.pack.axmleditor.utils.Pair;
import java.io.IOException;
import java.util.Stack;

/* loaded from: classes12.dex */
public class BXMLTree implements IAXMLSerialize {
    private int mSize;
    private final int NS_START = 1048832;
    private final int NS_END = 1048833;
    private final int NODE_START = 1048834;
    private final int NODE_END = 1048835;
    private final int TEXT = 1048836;
    private BNSNode mRoot = new BNSNode();
    private Stack<BXMLNode> mVisitor = new Stack<>();

    @Override // com.seven.movie.hotfix.pack.axmleditor.decode.IAXMLSerialize
    public int getType() {
        return 0;
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.decode.IAXMLSerialize
    public void setSize(int i) {
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.decode.IAXMLSerialize
    public void setType(int i) {
    }

    public void print(IVisitor iVisitor) {
        this.mRoot.accept(iVisitor);
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.decode.IAXMLSerialize
    public void write(IntWriter intWriter) throws IOException {
        write(this.mRoot, intWriter);
    }

    public void prepare() {
        this.mSize = 0;
        prepare(this.mRoot);
    }

    private void write(BXMLNode bXMLNode, IntWriter intWriter) throws IOException {
        bXMLNode.writeStart(intWriter);
        if (bXMLNode.hasChild()) {
            for (BXMLNode bXMLNode2 : bXMLNode.getChildren()) {
                write(bXMLNode2, intWriter);
            }
        }
        bXMLNode.writeEnd(intWriter);
    }

    private void prepare(BXMLNode bXMLNode) {
        bXMLNode.prepare();
        Pair<Integer, Integer> size = bXMLNode.getSize();
        this.mSize += size.first.intValue() + size.second.intValue();
        if (bXMLNode.hasChild()) {
            for (BXMLNode bXMLNode2 : bXMLNode.getChildren()) {
                prepare(bXMLNode2);
            }
        }
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.decode.IAXMLSerialize
    public int getSize() {
        return this.mSize;
    }

    public BXMLNode getRoot() {
        return this.mRoot;
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.decode.IAXMLSerialize
    public void read(IntReader intReader) throws IOException {
        this.mRoot.checkStartTag(1048832);
        this.mVisitor.push(this.mRoot);
        this.mRoot.readStart(intReader);
        while (true) {
            int readInt = intReader.readInt();
            switch (readInt) {
                case 1048833:
                    if (this.mRoot.equals(this.mVisitor.pop())) {
                        this.mRoot.checkEndTag(readInt);
                        this.mRoot.readEnd(intReader);
                        return;
                    }
                    throw new IOException("doc has invalid end");
                case 1048834:
                    BTagNode bTagNode = new BTagNode();
                    bTagNode.checkStartTag(1048834);
                    this.mVisitor.peek().addChild(bTagNode);
                    this.mVisitor.push(bTagNode);
                    bTagNode.readStart(intReader);
                    break;
                case 1048835:
                    BTagNode bTagNode2 = (BTagNode) this.mVisitor.pop();
                    bTagNode2.checkEndTag(1048835);
                    bTagNode2.readEnd(intReader);
                    break;
                case 1048836:
                    System.out.println("Hello Text");
                    break;
            }
        }
    }
}
