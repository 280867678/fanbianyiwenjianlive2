package org.apache.commons.compress.compressors.z._internal_;

import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.compress.compressors.CompressorInputStream;

public abstract class InternalLZWInputStream extends CompressorInputStream {
    protected int bitsCached = 0;
    protected int bitsCachedSize = 0;
    protected byte[] characters;
    protected int clearCode = -1;
    protected int codeSize = 9;
    protected final InputStream in;
    private final byte[] oneByte = new byte[1];
    private byte[] outputStack;
    private int outputStackLocation;
    protected int[] prefixes;
    protected int previousCode = -1;
    protected int tableSize = 0;

    protected abstract int addEntry(int i, byte b) throws IOException;

    protected abstract int decompressNextSymbol() throws IOException;

    protected InternalLZWInputStream(InputStream inputStream) {
        this.in = inputStream;
    }

    public void close() throws IOException {
        this.in.close();
    }

    public int read() throws IOException {
        int read = read(this.oneByte);
        if (read < 0) {
            return read;
        }
        return this.oneByte[0] & 255;
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        int decompressNextSymbol;
        int readFromStack = readFromStack(bArr, i, i2);
        while (true) {
            int i3 = i2 - readFromStack;
            if (i3 > 0) {
                decompressNextSymbol = decompressNextSymbol();
                if (decompressNextSymbol < 0) {
                    break;
                }
                readFromStack += readFromStack(bArr, i + readFromStack, i3);
            } else {
                count(readFromStack);
                return readFromStack;
            }
        }
        if (readFromStack <= 0) {
            return decompressNextSymbol;
        }
        count(readFromStack);
        return readFromStack;
    }

    protected void setClearCode(int i) {
        this.clearCode = 1 << (i - 1);
    }

    protected void initializeTables(int i) {
        i = 1 << i;
        this.prefixes = new int[i];
        this.characters = new byte[i];
        this.outputStack = new byte[i];
        this.outputStackLocation = i;
        for (i = 0; i < 256; i++) {
            this.prefixes[i] = -1;
            this.characters[i] = (byte) i;
        }
    }

    protected int readNextCode() throws IOException {
        while (true) {
            int i = this.bitsCachedSize;
            int i2 = this.codeSize;
            int i3;
            if (i < i2) {
                i = this.in.read();
                if (i < 0) {
                    return i;
                }
                i2 = this.bitsCached;
                i3 = this.bitsCachedSize;
                this.bitsCached = (i << i3) | i2;
                this.bitsCachedSize = i3 + 8;
            } else {
                int i4 = (1 << i2) - 1;
                i3 = this.bitsCached;
                i4 &= i3;
                this.bitsCached = i3 >>> i2;
                this.bitsCachedSize = i - i2;
                return i4;
            }
        }
    }

    protected int addEntry(int i, byte b, int i2) {
        int i3 = this.tableSize;
        if (i3 >= i2) {
            return -1;
        }
        this.prefixes[i3] = i;
        this.characters[i3] = b;
        this.tableSize = i3 + 1;
        return i3;
    }

    protected int addRepeatOfPreviousCode() throws IOException {
        int i = this.previousCode;
        if (i != -1) {
            byte b = (byte) 0;
            while (i >= 0) {
                b = this.characters[i];
                i = this.prefixes[i];
            }
            return addEntry(this.previousCode, b);
        }
        throw new IOException("The first code can't be a reference to its preceding code");
    }

    protected int expandCodeToOutputStack(int i, boolean z) throws IOException {
        int i2 = i;
        while (i2 >= 0) {
            byte[] bArr = this.outputStack;
            int i3 = this.outputStackLocation - 1;
            this.outputStackLocation = i3;
            bArr[i3] = this.characters[i2];
            i2 = this.prefixes[i2];
        }
        i2 = this.previousCode;
        if (!(i2 == -1 || z)) {
            addEntry(i2, this.outputStack[this.outputStackLocation]);
        }
        this.previousCode = i;
        return this.outputStackLocation;
    }

    private int readFromStack(byte[] bArr, int i, int i2) {
        int length = this.outputStack.length - this.outputStackLocation;
        if (length <= 0) {
            return null;
        }
        i2 = Math.min(length, i2);
        System.arraycopy(this.outputStack, this.outputStackLocation, bArr, i, i2);
        this.outputStackLocation += i2;
        return i2;
    }
}
