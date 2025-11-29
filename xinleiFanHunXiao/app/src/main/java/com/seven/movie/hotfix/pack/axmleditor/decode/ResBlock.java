package com.seven.movie.hotfix.pack.axmleditor.decode;

import com.slzhibo.library.utils.ConstantUtils;
import java.io.IOException;

/* loaded from: classes12.dex */
public class ResBlock implements IAXMLSerialize {
    private static final int TAG = 524672;
    private final int INT_SIZE = 4;
    private int mChunkSize;
    private int[] mRawResIds;

    @Override // com.seven.movie.hotfix.pack.axmleditor.decode.IAXMLSerialize
    public int getType() {
        return TAG;
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.decode.IAXMLSerialize
    public void setSize(int i) {
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.decode.IAXMLSerialize
    public void setType(int i) {
    }

    public void print() {
        StringBuilder sb = new StringBuilder();
        for (int i : getResourceIds()) {
            sb.append(i);
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        }
        System.out.println(sb.toString());
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.decode.IAXMLSerialize
    public void read(IntReader intReader) throws IOException {
        this.mChunkSize = intReader.readInt();
        int i = this.mChunkSize;
        if (i < 8 || i % 4 != 0) {
            throw new IOException("Invalid resource ids size (" + this.mChunkSize + ").");
        }
        this.mRawResIds = intReader.readIntArray((i / 4) - 2);
    }

    public void prepare() {
        int[] iArr = this.mRawResIds;
        this.mChunkSize = (iArr == null ? 0 : iArr.length * 4) + 8;
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.decode.IAXMLSerialize
    public void write(IntWriter intWriter) throws IOException {
        intWriter.writeInt(TAG);
        intWriter.writeInt(this.mChunkSize);
        int[] iArr = this.mRawResIds;
        if (iArr != null) {
            for (int i : iArr) {
                intWriter.writeInt(i);
            }
        }
    }

    public int[] getResourceIds() {
        return this.mRawResIds;
    }

    public int getResourceIdAt(int i) {
        return this.mRawResIds[i];
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.decode.IAXMLSerialize
    public int getSize() {
        return this.mChunkSize;
    }
}
