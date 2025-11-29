package com.seven.movie.hotfix.pack.axmleditor.decode;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.apache.commons.compress.utils.CharsetNames;

/* loaded from: classes12.dex */
public class StringBlock implements IAXMLSerialize {
    private static final int INT_SIZE = 4;
    private static final int TAG = 1835009;
    private int mChunkSize;
    private int mEncoder;
    private int[] mPerStrOffset;
    private int[] mPerStyOffset;
    private int mStrBlockOffset;
    private List<String> mStrings;
    private int mStringsCount;
    private int mStyBlockOffset;
    private List<Style> mStyles;
    private int mStylesCount;

    private short toShort(short s, short s2) {
        return (short) ((s2 << 8) + s);
    }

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

    public int getStringMapping(String str) {
        int size = this.mStrings.size();
        for (int i = 0; i < size; i++) {
            if (this.mStrings.get(i).equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public int putString(String str) {
        if (containsString(str)) {
            return getStringMapping(str);
        }
        return addString(str);
    }

    public int addString(String str) {
        this.mStrings.add(str);
        return this.mStrings.size() - 1;
    }

    public String setString(int i, String str) {
        return this.mStrings.set(i, str);
    }

    public String removeString(int i) {
        return this.mStrings.remove(i);
    }

    public boolean containsString(String str) {
        return this.mStrings.contains(str.trim());
    }

    public int getStringCount() {
        return this.mStrings.size();
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.decode.IAXMLSerialize
    public void read(IntReader intReader) throws IOException {
        this.mChunkSize = intReader.readInt();
        this.mStringsCount = intReader.readInt();
        this.mStylesCount = intReader.readInt();
        this.mEncoder = intReader.readInt();
        this.mStrBlockOffset = intReader.readInt();
        this.mStyBlockOffset = intReader.readInt();
        int i = this.mStringsCount;
        if (i > 0) {
            this.mPerStrOffset = intReader.readIntArray(i);
            this.mStrings = new ArrayList(this.mStringsCount);
        }
        int i2 = this.mStylesCount;
        if (i2 > 0) {
            this.mPerStyOffset = intReader.readIntArray(i2);
            this.mStyles = new ArrayList();
        }
        if (this.mStringsCount > 0) {
            int i3 = this.mStyBlockOffset;
            if (i3 == 0) {
                i3 = this.mChunkSize;
            }
            byte[] readByteArray = intReader.readByteArray(i3 - this.mStrBlockOffset);
            for (int i4 = 0; i4 < this.mStringsCount; i4++) {
                int i5 = this.mPerStrOffset[i4];
                this.mStrings.add(i4, new String(readByteArray, i5 + 2, toShort(readByteArray[i5], readByteArray[i5 + 1]) * 2, Charset.forName(CharsetNames.UTF_16LE)));
            }
        }
        if (this.mStylesCount > 0) {
            int[] readIntArray = intReader.readIntArray((this.mChunkSize - this.mStyBlockOffset) / 4);
            for (int i6 = 0; i6 < this.mStylesCount; i6++) {
                int i7 = this.mPerStyOffset[i6];
                int i8 = i7;
                while (i8 < readIntArray.length && readIntArray[i8] != -1) {
                    i8++;
                }
                int[] iArr = new int[i8 - i7];
                System.arraycopy(readIntArray, i7, iArr, 0, iArr.length);
                this.mStyles.add(Style.parse(iArr));
            }
        }
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.decode.IAXMLSerialize
    public void write(IntWriter intWriter) throws IOException {
        int writeInt = intWriter.writeInt(TAG) + 0 + intWriter.writeInt(this.mChunkSize) + intWriter.writeInt(this.mStringsCount) + intWriter.writeInt(this.mStylesCount) + intWriter.writeInt(this.mEncoder) + intWriter.writeInt(this.mStrBlockOffset) + intWriter.writeInt(this.mStyBlockOffset);
        int[] iArr = this.mPerStrOffset;
        if (iArr != null) {
            int i = writeInt;
            for (int i2 : iArr) {
                i += intWriter.writeInt(i2);
            }
            writeInt = i;
        }
        int[] iArr2 = this.mPerStyOffset;
        if (iArr2 != null) {
            int i3 = writeInt;
            for (int i4 : iArr2) {
                i3 += intWriter.writeInt(i4);
            }
            writeInt = i3;
        }
        List<String> list = this.mStrings;
        if (list != null) {
            for (String str : list) {
                writeInt = writeInt + intWriter.writeShort((short) str.length()) + intWriter.writeByteArray(str.getBytes(CharsetNames.UTF_16LE)) + intWriter.writeShort((short) 0);
            }
        }
        List<Style> list2 = this.mStyles;
        if (list2 != null) {
            for (Style style : list2) {
                writeInt += style.write(intWriter);
            }
        }
        if (this.mChunkSize > writeInt) {
            intWriter.writeShort((short) 0);
        }
    }

    public void prepare() throws IOException {
        int i;
        int[] iArr;
        int i2;
        int[] iArr2;
        List<String> list = this.mStrings;
        this.mStringsCount = list == null ? 0 : list.size();
        List<Style> list2 = this.mStyles;
        this.mStylesCount = list2 == null ? 0 : list2.size();
        List<String> list3 = this.mStrings;
        if (list3 != null) {
            iArr = new int[list3.size()];
            i = 0;
            for (int i3 = 0; i3 < this.mStrings.size(); i3++) {
                iArr[i3] = i;
                try {
                    i += this.mStrings.get(i3).getBytes(CharsetNames.UTF_16LE).length + 2 + 2;
                } catch (UnsupportedEncodingException e) {
                    throw new IOException(e);
                }
            }
        } else {
            iArr = null;
            i = 0;
        }
        List<Style> list4 = this.mStyles;
        if (list4 != null) {
            iArr2 = new int[list4.size()];
            i2 = 0;
            for (int i4 = 0; i4 < this.mStyles.size(); i4++) {
                iArr2[i4] = i2;
                i2 += this.mStyles.get(i4).getSize();
            }
        } else {
            iArr2 = null;
            i2 = 0;
        }
        int length = iArr == null ? 0 : iArr.length * 4;
        int length2 = iArr2 == null ? 0 : iArr2.length * 4;
        List<String> list5 = this.mStrings;
        if (list5 == null || list5.size() <= 0) {
            this.mStrBlockOffset = 0;
            this.mPerStrOffset = null;
        } else {
            this.mStrBlockOffset = 28 + length + length2;
            this.mPerStrOffset = iArr;
        }
        List<Style> list6 = this.mStyles;
        if (list6 == null || list6.size() <= 0) {
            this.mStyBlockOffset = 0;
            this.mPerStyOffset = null;
        } else {
            this.mStyBlockOffset = 28 + length + length2 + i;
            this.mPerStyOffset = iArr2;
        }
        this.mChunkSize = 28 + length + length2 + i + i2;
        int i5 = this.mChunkSize;
        int i6 = i5 % 4;
        if (i6 != 0) {
            this.mChunkSize = i5 + (4 - i6);
        }
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.decode.IAXMLSerialize
    public int getSize() {
        return this.mChunkSize;
    }

    public String getStringFor(int i) {
        return (i < getSize() && i != -1) ? this.mStrings.get(i) : "";
    }

    public List<String> getMString() {
        return this.mStrings;
    }

    public Style getStyle(int i) {
        return this.mStyles.get(i);
    }

    /* loaded from: classes12.dex */
    public static class Style {
        List<Decorator> mDct = new ArrayList();

        public List<Decorator> getDecorator() {
            return this.mDct;
        }

        public void addStyle(Decorator decorator) {
            this.mDct.add(decorator);
        }

        public int getSize() {
            return (getCount() * 3) + 0 + 1;
        }

        public int getCount() {
            return this.mDct.size();
        }

        public static Style parse(int[] iArr) throws IOException {
            if (iArr == null || iArr.length % 3 != 0) {
                throw new IOException("Fail to parse style");
            }
            Style style = new Style();
            Decorator decorator = null;
            for (int i = 0; i < iArr.length; i++) {
                int i2 = i % 3;
                if (i2 == 0) {
                    new Decorator();
                }
                if (i2 == 0) {
                    decorator = new Decorator();
                    decorator.mTag = iArr[i];
                } else if (i2 == 1) {
                    decorator.mDoctBegin = iArr[i];
                } else if (i2 == 2) {
                    decorator.mDoctEnd = iArr[i];
                    style.mDct.add(decorator);
                }
            }
            return style;
        }

        public int write(IntWriter intWriter) throws IOException {
            List<Decorator> list = this.mDct;
            int i = 0;
            if (list == null || list.size() <= 0) {
                return 0;
            }
            for (Decorator decorator : this.mDct) {
                i = i + intWriter.writeInt(decorator.mTag) + intWriter.writeInt(decorator.mDoctBegin) + intWriter.writeInt(decorator.mDoctEnd);
            }
            return i + intWriter.writeInt(-1);
        }
    }

    /* loaded from: classes12.dex */
    public static class Decorator {
        public static final int SIZE = 3;
        public int mDoctBegin;
        public int mDoctEnd;
        public int mTag;

        public Decorator(int[] iArr) {
            this.mTag = iArr[0];
            this.mDoctBegin = iArr[1];
            this.mDoctEnd = iArr[2];
        }

        public Decorator() {
        }
    }

    public String toString() {
        return "StringBlock{mChunkSize=" + this.mChunkSize + ", mStringsCount=" + this.mStringsCount + ", mStylesCount=" + this.mStylesCount + ", mEncoder=" + this.mEncoder + ", mStrBlockOffset=" + this.mStrBlockOffset + ", mStyBlockOffset=" + this.mStyBlockOffset + ", mPerStrOffset=" + Arrays.toString(this.mPerStrOffset) + ", mPerStyOffset=" + Arrays.toString(this.mPerStyOffset) + ", mStrings=" + this.mStrings + ", mStyles=" + this.mStyles + '}';
    }
}
