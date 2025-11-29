package com.seven.movie.hotfix.pack.axmleditor.decode;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.apache.commons.compress.utils.CharsetNames;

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
    }

    public static class Style {
        List<Decorator> mDct = new ArrayList();

        public List<Decorator> getDecorator() {
            return this.mDct;
        }

        public void addStyle(Decorator decorator) {
            this.mDct.add(decorator);
        }

        public int getSize() {
            return ((getCount() * 3) + 0) + 1;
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
                    Decorator decorator2 = new Decorator();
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
            List list = this.mDct;
            int i = 0;
            if (list == null || list.size() <= 0) {
                return 0;
            }
            for (Decorator decorator : this.mDct) {
                i = ((i + intWriter.writeInt(decorator.mTag)) + intWriter.writeInt(decorator.mDoctBegin)) + intWriter.writeInt(decorator.mDoctEnd);
            }
            return i + intWriter.writeInt(-1);
        }
    }

    private short toShort(short s, short s2) {
        return (short) ((s2 << 8) + s);
    }

    public int getType() {
        return 0;
    }

    public void setSize(int i) {
    }

    public void setType(int i) {
    }

    public int getStringMapping(String str) {
        int size = this.mStrings.size();
        for (int i = 0; i < size; i++) {
            if (((String) this.mStrings.get(i)).equals(str)) {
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
        return (String) this.mStrings.set(i, str);
    }

    public String removeString(int i) {
        return (String) this.mStrings.remove(i);
    }

    public boolean containsString(String str) {
        return this.mStrings.contains(str.trim());
    }

    public int getStringCount() {
        return this.mStrings.size();
    }

    public void read(IntReader intReader) throws IOException {
        int i;
        this.mChunkSize = intReader.readInt();
        this.mStringsCount = intReader.readInt();
        this.mStylesCount = intReader.readInt();
        this.mEncoder = intReader.readInt();
        this.mStrBlockOffset = intReader.readInt();
        this.mStyBlockOffset = intReader.readInt();
        int i2 = this.mStringsCount;
        if (i2 > 0) {
            this.mPerStrOffset = intReader.readIntArray(i2);
            this.mStrings = new ArrayList(this.mStringsCount);
        }
        i2 = this.mStylesCount;
        if (i2 > 0) {
            this.mPerStyOffset = intReader.readIntArray(i2);
            this.mStyles = new ArrayList();
        }
        if (this.mStringsCount > 0) {
            i2 = this.mStyBlockOffset;
            if (i2 == 0) {
                i2 = this.mChunkSize;
            }
            byte[] readByteArray = intReader.readByteArray(i2 - this.mStrBlockOffset);
            for (i = 0; i < this.mStringsCount; i++) {
                int i3 = this.mPerStrOffset[i];
                this.mStrings.add(i, new String(readByteArray, i3 + 2, toShort((short) readByteArray[i3], (short) readByteArray[i3 + 1]) * 2, Charset.forName(CharsetNames.UTF_16LE)));
            }
        }
        if (this.mStylesCount > 0) {
            intReader = intReader.readIntArray((this.mChunkSize - this.mStyBlockOffset) / 4);
            for (i2 = 0; i2 < this.mStylesCount; i2++) {
                i = this.mPerStyOffset[i2];
                i3 = i;
                while (i3 < intReader.length) {
                    if (intReader[i3] == -1) {
                        break;
                    }
                    i3++;
                }
                Object obj = new int[(i3 - i)];
                System.arraycopy(intReader, i, obj, 0, obj.length);
                this.mStyles.add(Style.parse(obj));
            }
        }
    }

    public void write(IntWriter intWriter) throws IOException {
        int i;
        int writeInt = ((((((intWriter.writeInt(TAG) + 0) + intWriter.writeInt(this.mChunkSize)) + intWriter.writeInt(this.mStringsCount)) + intWriter.writeInt(this.mStylesCount)) + intWriter.writeInt(this.mEncoder)) + intWriter.writeInt(this.mStrBlockOffset)) + intWriter.writeInt(this.mStyBlockOffset);
        int[] iArr = this.mPerStrOffset;
        if (iArr != null) {
            i = writeInt;
            for (int writeInt2 : iArr) {
                i += intWriter.writeInt(writeInt2);
            }
            writeInt = i;
        }
        iArr = this.mPerStyOffset;
        if (iArr != null) {
            i = writeInt;
            for (int writeInt22 : iArr) {
                i += intWriter.writeInt(writeInt22);
            }
            writeInt = i;
        }
        List<String> list = this.mStrings;
        if (list != null) {
            for (String str : list) {
                writeInt = ((writeInt + intWriter.writeShort((short) str.length())) + intWriter.writeByteArray(str.getBytes(CharsetNames.UTF_16LE))) + intWriter.writeShort((short) 0);
            }
        }
        List<Style> list2 = this.mStyles;
        if (list2 != null) {
            for (Style write : list2) {
                writeInt += write.write(intWriter);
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
        int i3;
        int i4;
        List list = this.mStrings;
        this.mStringsCount = list == null ? 0 : list.size();
        list = this.mStyles;
        this.mStylesCount = list == null ? 0 : list.size();
        List list2 = this.mStrings;
        int[] iArr2;
        if (list2 != null) {
            iArr2 = new int[list2.size()];
            int i5 = 0;
            i = 0;
            while (i5 < this.mStrings.size()) {
                iArr2[i5] = i;
                try {
                    i += (((String) this.mStrings.get(i5)).getBytes(CharsetNames.UTF_16LE).length + 2) + 2;
                    i5++;
                } catch (Throwable e) {
                    throw new IOException(e);
                }
            }
        }
        iArr2 = null;
        i = 0;
        List list3 = this.mStyles;
        if (list3 != null) {
            iArr = new int[list3.size()];
            i2 = 0;
            for (i3 = 0; i3 < this.mStyles.size(); i3++) {
                iArr[i3] = i2;
                i2 += ((Style) this.mStyles.get(i3)).getSize();
            }
        } else {
            iArr = null;
            i2 = 0;
        }
        if (iArr2 == null) {
            i3 = 0;
        } else {
            i3 = iArr2.length * 4;
        }
        if (iArr == null) {
            i4 = 0;
        } else {
            i4 = iArr.length * 4;
        }
        List list4 = this.mStrings;
        if (list4 == null || list4.size() <= 0) {
            this.mStrBlockOffset = 0;
            this.mPerStrOffset = null;
        } else {
            this.mStrBlockOffset = (28 + i3) + i4;
            this.mPerStrOffset = iArr2;
        }
        list2 = this.mStyles;
        if (list2 == null || list2.size() <= 0) {
            this.mStyBlockOffset = 0;
            this.mPerStyOffset = null;
        } else {
            this.mStyBlockOffset = ((28 + i3) + i4) + i;
            this.mPerStyOffset = iArr;
        }
        this.mChunkSize = (((28 + i3) + i4) + i) + i2;
        int i6 = this.mChunkSize;
        int i7 = i6 % 4;
        if (i7 != 0) {
            this.mChunkSize = i6 + (4 - i7);
        }
    }

    public int getSize() {
        return this.mChunkSize;
    }

    public String getStringFor(int i) {
        String str = "";
        if (i < getSize() && i != -1) {
            return (String) this.mStrings.get(i);
        }
        return str;
    }

    public List<String> getMString() {
        return this.mStrings;
    }

    public Style getStyle(int i) {
        return (Style) this.mStyles.get(i);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("StringBlock{mChunkSize=");
        stringBuilder.append(this.mChunkSize);
        stringBuilder.append(", mStringsCount=");
        stringBuilder.append(this.mStringsCount);
        stringBuilder.append(", mStylesCount=");
        stringBuilder.append(this.mStylesCount);
        stringBuilder.append(", mEncoder=");
        stringBuilder.append(this.mEncoder);
        stringBuilder.append(", mStrBlockOffset=");
        stringBuilder.append(this.mStrBlockOffset);
        stringBuilder.append(", mStyBlockOffset=");
        stringBuilder.append(this.mStyBlockOffset);
        stringBuilder.append(", mPerStrOffset=");
        stringBuilder.append(Arrays.toString(this.mPerStrOffset));
        stringBuilder.append(", mPerStyOffset=");
        stringBuilder.append(Arrays.toString(this.mPerStyOffset));
        stringBuilder.append(", mStrings=");
        stringBuilder.append(this.mStrings);
        stringBuilder.append(", mStyles=");
        stringBuilder.append(this.mStyles);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
