package org.apache.commons.compress.archivers.zip;

class CircularBuffer {
    private final byte[] buffer;
    private int readIndex;
    private final int size;
    private int writeIndex;

    CircularBuffer(int i) {
        this.size = i;
        this.buffer = new byte[i];
    }

    public boolean available() {
        return this.readIndex != this.writeIndex;
    }

    public void put(int i) {
        byte[] bArr = this.buffer;
        int i2 = this.writeIndex;
        bArr[i2] = (byte) i;
        this.writeIndex = (i2 + 1) % this.size;
    }

    public int get() {
        if (!available()) {
            return -1;
        }
        byte[] bArr = this.buffer;
        int i = this.readIndex;
        byte b = bArr[i];
        this.readIndex = (i + 1) % this.size;
        return b & 255;
    }

    public void copy(int i, int i2) {
        int i3 = this.writeIndex - i;
        i2 += i3;
        while (i3 < i2) {
            i = this.buffer;
            int i4 = this.writeIndex;
            int i5 = this.size;
            i[i4] = i[(i3 + i5) % i5];
            this.writeIndex = (i4 + 1) % i5;
            i3++;
        }
    }
}
