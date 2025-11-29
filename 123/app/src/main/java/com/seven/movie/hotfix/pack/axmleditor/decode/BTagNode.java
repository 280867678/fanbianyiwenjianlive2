package com.seven.movie.hotfix.pack.axmleditor.decode;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class BTagNode extends BXMLNode {
    private static final int INT_SIZE = 4;
    private short mRawAttrCount;
    private List<Attribute> mRawAttrs;
    private short mRawClassAttr;
    private short mRawIdAttr;
    private int mRawNSUri;
    private int mRawName;
    private short mRawStyleAttr;
    private final int TAG_START = 1048834;
    private final int TAG_END = 1048835;

    public boolean setAttrValueForKey(int i, int i2, int i3) {
        return false;
    }

    public BTagNode() {
    }

    public BTagNode(int i, int i2) {
        this.mRawName = i2;
        this.mRawNSUri = i;
    }

    public void checkStartTag(int i) throws IOException {
        checkTag(1048834, i);
    }

    public void checkEndTag(int i) throws IOException {
        checkTag(1048835, i);
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.decode.BXMLNode
    public void readStart(IntReader intReader) throws IOException {
        super.readStart(intReader);
        intReader.readInt();
        this.mRawNSUri = intReader.readInt();
        this.mRawName = intReader.readInt();
        intReader.readInt();
        this.mRawAttrCount = (short) intReader.readShort();
        this.mRawIdAttr = (short) intReader.readShort();
        this.mRawClassAttr = (short) intReader.readShort();
        this.mRawStyleAttr = (short) intReader.readShort();
        if (this.mRawAttrCount > 0) {
            if (this.mRawName == 62) {
                System.out.println();
            }
            this.mRawAttrs = new ArrayList();
            int[] readIntArray = intReader.readIntArray(this.mRawAttrCount * 5);
            for (int i = 0; i < this.mRawAttrCount; i++) {
                this.mRawAttrs.add(new Attribute(subArray(readIntArray, i * 5, 5)));
                this.mRawAttrs.get(i);
            }
        }
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.decode.BXMLNode
    public void readEnd(IntReader intReader) throws IOException {
        super.readEnd(intReader);
        intReader.readInt();
        int readInt = intReader.readInt();
        int readInt2 = intReader.readInt();
        if (readInt != this.mRawNSUri || readInt2 != this.mRawName) {
            throw new IOException("Invalid end element");
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Integer, T1] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Integer, T2] */
    @Override // com.seven.movie.hotfix.pack.axmleditor.decode.BXMLNode
    public void prepare() {
        List<Attribute> list = this.mRawAttrs;
        int i = 0;
        this.mRawAttrCount = (short) (list == null ? 0 : list.size());
        List<Attribute> list2 = this.mRawAttrs;
        if (list2 != null) {
            i = list2.size() * 5 * 4;
        }
        this.mChunkSize.first = Integer.valueOf(i + 36);
        this.mChunkSize.second = 24;
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.decode.BXMLNode
    public void writeStart(IntWriter intWriter) throws IOException {
        intWriter.writeInt(1048834);
        super.writeStart(intWriter);
        intWriter.writeInt(-1);
        intWriter.writeInt(this.mRawNSUri);
        intWriter.writeInt(this.mRawName);
        intWriter.writeInt(1310740);
        intWriter.writeShort(this.mRawAttrCount);
        intWriter.writeShort(this.mRawIdAttr);
        intWriter.writeShort(this.mRawClassAttr);
        intWriter.writeShort(this.mRawStyleAttr);
        if (this.mRawAttrCount > 0) {
            for (Attribute attribute : this.mRawAttrs) {
                intWriter.writeInt(attribute.mNameSpace);
                intWriter.writeInt(attribute.mName);
                intWriter.writeInt(attribute.mString);
                intWriter.writeInt(attribute.mType);
                intWriter.writeInt(attribute.mValue);
            }
        }
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.decode.BXMLNode
    public void writeEnd(IntWriter intWriter) throws IOException {
        intWriter.writeInt(1048835);
        super.writeEnd(intWriter);
        intWriter.writeInt(-1);
        intWriter.writeInt(this.mRawNSUri);
        intWriter.writeInt(this.mRawName);
    }

    public int getIdAttr() {
        return getAttrStringForKey(this.mRawIdAttr);
    }

    public int getClassAttr() {
        return getAttrStringForKey(this.mRawClassAttr);
    }

    public int getStyleAttr() {
        return getAttrStringForKey(this.mRawStyleAttr);
    }

    public Attribute[] getAttribute() {
        List<Attribute> list = this.mRawAttrs;
        return list == null ? new Attribute[0] : (Attribute[]) list.toArray(new Attribute[list.size()]);
    }

    public void setAttribute(Attribute attribute) {
        if (this.mRawAttrs == null) {
            this.mRawAttrs = new ArrayList();
        }
        this.mRawAttrs.add(attribute);
    }

    public int getAttrStringForKey(int i) {
        Attribute[] attribute;
        for (Attribute attribute2 : getAttribute()) {
            if (attribute2.mName == i) {
                return attribute2.mString;
            }
        }
        return -1;
    }

    public boolean setAttrStringForKey(int i, int i2) {
        Attribute[] attribute;
        for (Attribute attribute2 : getAttribute()) {
            if (attribute2.mName == i) {
                attribute2.setValue(3, i2);
                return true;
            }
        }
        return false;
    }

    public boolean setAttrIntForKey(int i, int i2) {
        Attribute[] attribute;
        for (Attribute attribute2 : getAttribute()) {
            if (attribute2.mName == i) {
                attribute2.setValue(16, i2);
                return true;
            }
        }
        return false;
    }

    public int[] getAttrValueForKey(int i) {
        Attribute[] attribute;
        for (Attribute attribute2 : getAttribute()) {
            if (attribute2.mName == i) {
                return new int[]{attribute2.mType, attribute2.mValue};
            }
        }
        return null;
    }

    public int getName() {
        return this.mRawName;
    }

    public void setName(int i) {
        this.mRawName = i;
    }

    public int getNamesapce() {
        return this.mRawNSUri;
    }

    public void setNamespace(int i) {
        this.mRawNSUri = i;
    }

    /* loaded from: classes12.dex */
    public static class Attribute {
        public static final int SIZE = 5;
        public int mName;
        public int mNameSpace;
        public int mString;
        public int mType;
        public int mValue;

        public Attribute(int i, int i2, int i3) {
            this.mNameSpace = i;
            this.mName = i2;
            this.mType = i3 << 24;
        }

        public void setString(int i) {
            if ((this.mType >> 24) == 3) {
                this.mString = i;
                this.mValue = i;
                return;
            }
            throw new RuntimeException("Can't set string for none string type");
        }

        public void setValue(int i, int i2) {
            this.mType = i << 24;
            if (i == 3) {
                this.mValue = i2;
                this.mString = i2;
                return;
            }
            this.mValue = i2;
            this.mString = -1;
        }

        public Attribute(int[] iArr) {
            this.mNameSpace = iArr[0];
            this.mName = iArr[1];
            this.mString = iArr[2];
            this.mType = iArr[3];
            this.mValue = iArr[4];
        }

        public boolean hasNamespace() {
            return this.mNameSpace != -1;
        }

        public String toString() {
            return "Attribute{mNameSpace=" + this.mNameSpace + ", mName=" + this.mName + ", mString=" + this.mString + ", mType=" + this.mType + ", mValue=" + this.mValue + '}';
        }
    }

    private int[] subArray(int[] iArr, int i, int i2) {
        if (i + i2 <= iArr.length) {
            int[] iArr2 = new int[i2];
            System.arraycopy(iArr, i, iArr2, 0, i2);
            return iArr2;
        }
        throw new RuntimeException("OutOfArrayBound");
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.decode.IVisitable
    public void accept(IVisitor iVisitor) {
        iVisitor.visit(this);
    }
}
