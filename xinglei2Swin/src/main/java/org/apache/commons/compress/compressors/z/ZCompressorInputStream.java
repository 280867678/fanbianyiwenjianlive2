package org.apache.commons.compress.compressors.z;

import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream;

public class ZCompressorInputStream extends InternalLZWInputStream {
    private static final int BLOCK_MODE_MASK = 128;
    private static final int MAGIC_1 = 31;
    private static final int MAGIC_2 = 157;
    private static final int MAX_CODE_SIZE_MASK = 31;
    private final boolean blockMode;
    private final int maxCodeSize;
    private long totalCodesRead = 0;

    public ZCompressorInputStream(InputStream inputStream) throws IOException {
        super(inputStream);
        inputStream = this.in.read();
        int read = this.in.read();
        int read2 = this.in.read();
        if (inputStream == 31 && read == MAGIC_2 && read2 >= 0) {
            this.blockMode = (read2 & 128) != null ? true : null;
            this.maxCodeSize = read2 & 31;
            if (this.blockMode != null) {
                setClearCode(this.codeSize);
            }
            initializeTables(this.maxCodeSize);
            clearEntries();
            return;
        }
        throw new IOException("Input is not in .Z format");
    }

    private void clearEntries() {
        this.tableSize = 256;
        if (this.blockMode) {
            this.tableSize++;
        }
    }

    protected int readNextCode() throws IOException {
        int readNextCode = super.readNextCode();
        if (readNextCode >= 0) {
            this.totalCodesRead++;
        }
        return readNextCode;
    }

    private void reAlignReading() throws IOException {
        long j = 8 - (this.totalCodesRead % 8);
        long j2 = 0;
        if (j == 8) {
            j = 0;
        }
        while (j2 < j) {
            readNextCode();
            j2++;
        }
        this.bitsCached = 0;
        this.bitsCachedSize = 0;
    }

    protected int addEntry(int i, byte b) throws IOException {
        byte b2 = 1 << this.codeSize;
        i = addEntry(i, b, b2);
        if (this.tableSize == b2 && this.codeSize < this.maxCodeSize) {
            reAlignReading();
            this.codeSize++;
        }
        return i;
    }

    protected int decompressNextSymbol() throws IOException {
        int readNextCode = readNextCode();
        if (readNextCode < 0) {
            return -1;
        }
        if (this.blockMode && readNextCode == this.clearCode) {
            clearEntries();
            reAlignReading();
            this.codeSize = 9;
            this.previousCode = -1;
            return 0;
        }
        int i = this.tableSize;
        boolean z = true;
        if (readNextCode == i) {
            addRepeatOfPreviousCode();
        } else if (readNextCode <= i) {
            z = false;
        } else {
            throw new IOException(String.format("Invalid %d bit code 0x%x", new Object[]{Integer.valueOf(this.codeSize), Integer.valueOf(readNextCode)}));
        }
        return expandCodeToOutputStack(readNextCode, z);
    }

    public static boolean matches(byte[] bArr, int i) {
        return i > 3 && bArr[0] == 31 && bArr[1] == -99;
    }
}
