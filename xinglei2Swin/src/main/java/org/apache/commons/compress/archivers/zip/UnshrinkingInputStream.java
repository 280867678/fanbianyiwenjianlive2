package org.apache.commons.compress.archivers.zip;

import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream;

class UnshrinkingInputStream extends InternalLZWInputStream {
    private static final int MAX_CODE_SIZE = 13;
    private static final int MAX_TABLE_SIZE = 8192;
    private final boolean[] isUsed = new boolean[this.prefixes.length];

    public UnshrinkingInputStream(InputStream inputStream) throws IOException {
        super(inputStream);
        setClearCode(this.codeSize);
        initializeTables(13);
        for (inputStream = null; inputStream < 256; inputStream++) {
            this.isUsed[inputStream] = true;
        }
        this.tableSize = this.clearCode + 1;
    }

    protected int addEntry(int i, byte b) throws IOException {
        while (true) {
            int i2 = this.tableSize;
            if (i2 >= 8192 || !this.isUsed[i2]) {
                i = addEntry(i, b, 8192);
            } else {
                this.tableSize = i2 + 1;
            }
        }
        i = addEntry(i, b, 8192);
        if (i >= 0) {
            this.isUsed[i] = true;
        }
        return i;
    }

    private void partialClear() {
        boolean[] zArr = new boolean[8192];
        int i = 0;
        while (true) {
            boolean[] zArr2 = this.isUsed;
            if (i >= zArr2.length) {
                break;
            }
            if (zArr2[i]) {
                int[] iArr = this.prefixes;
                if (iArr[i] != -1) {
                    zArr[iArr[i]] = true;
                }
            }
            i++;
        }
        for (i = this.clearCode + 1; i < zArr.length; i++) {
            if (!zArr[i]) {
                this.isUsed[i] = false;
                this.prefixes[i] = -1;
            }
        }
    }

    protected int decompressNextSymbol() throws IOException {
        int readNextCode = readNextCode();
        if (readNextCode < 0) {
            return -1;
        }
        boolean z = false;
        if (readNextCode == this.clearCode) {
            readNextCode = readNextCode();
            if (readNextCode >= 0) {
                if (readNextCode == 1) {
                    readNextCode = this.codeSize;
                    if (readNextCode < 13) {
                        this.codeSize = readNextCode + 1;
                    } else {
                        throw new IOException("Attempt to increase code size beyond maximum");
                    }
                } else if (readNextCode == 2) {
                    partialClear();
                    this.tableSize = this.clearCode + 1;
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Invalid clear code subcode ");
                    stringBuilder.append(readNextCode);
                    throw new IOException(stringBuilder.toString());
                }
                return 0;
            }
            throw new IOException("Unexpected EOF;");
        }
        if (!this.isUsed[readNextCode]) {
            readNextCode = addRepeatOfPreviousCode();
            z = true;
        }
        return expandCodeToOutputStack(readNextCode, z);
    }
}
