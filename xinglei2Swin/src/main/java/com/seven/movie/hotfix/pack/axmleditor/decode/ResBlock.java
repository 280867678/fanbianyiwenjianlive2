package com.seven.movie.hotfix.pack.axmleditor.decode;

import com.slzhibo.library.utils.ConstantUtils;
import java.io.IOException;

public class ResBlock implements IAXMLSerialize {
    private static final int TAG = 524672;
    private final int INT_SIZE = 4;
    private int mChunkSize;
    private int[] mRawResIds;

    public int getType() {
        return TAG;
    }

    public void setSize(int i) {
    }

    public void setType(int i) {
    }

    public void print() {
        StringBuilder stringBuilder = new StringBuilder();
        for (int append : getResourceIds()) {
            stringBuilder.append(append);
            stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        }
        System.out.println(stringBuilder.toString());
    }

    public void read(IntReader intReader) throws IOException {
        this.mChunkSize = intReader.readInt();
        int i = this.mChunkSize;
        if (i < 8 || i % 4 != 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid resource ids size (");
            stringBuilder.append(this.mChunkSize);
            stringBuilder.append(").");
            throw new IOException(stringBuilder.toString());
        }
        this.mRawResIds = intReader.readIntArray((i / 4) - 2);
    }

    public void prepare() {
        int[] iArr = this.mRawResIds;
        this.mChunkSize = (iArr == null ? 0 : iArr.length * 4) + 8;
    }

    public void write(IntWriter intWriter) throws IOException {
        intWriter.writeInt(TAG);
        intWriter.writeInt(this.mChunkSize);
        int[] iArr = this.mRawResIds;
        if (iArr != null) {
            for (int writeInt : iArr) {
                intWriter.writeInt(writeInt);
            }
        }
    }

    public int[] getResourceIds() {
        return this.mRawResIds;
    }

    public int getResourceIdAt(int i) {
        return this.mRawResIds[i];
    }

    public int getSize() {
        return this.mChunkSize;
    }
}
