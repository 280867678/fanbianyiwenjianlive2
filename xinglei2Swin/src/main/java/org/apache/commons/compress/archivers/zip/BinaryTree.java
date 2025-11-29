package org.apache.commons.compress.archivers.zip;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

class BinaryTree {
    private static final int NODE = -2;
    private static final int UNDEFINED = -1;
    private final int[] tree;

    public BinaryTree(int i) {
        this.tree = new int[((1 << (i + 1)) - 1)];
        Arrays.fill(this.tree, -1);
    }

    public void addLeaf(int i, int i2, int i3, int i4) {
        if (i3 == 0) {
            i2 = this.tree;
            if (i2[i] == -1) {
                i2[i] = i4;
                return;
            }
            i3 = new StringBuilder();
            i3.append("Tree value at index ");
            i3.append(i);
            i3.append(" has already been assigned (");
            i3.append(this.tree[i]);
            i3.append(")");
            throw new IllegalArgumentException(i3.toString());
        }
        this.tree[i] = -2;
        addLeaf(((i * 2) + 1) + (i2 & 1), i2 >>> 1, i3 - 1, i4);
    }

    public int read(BitStream bitStream) throws IOException {
        int i = 0;
        while (true) {
            int i2;
            int nextBit = bitStream.nextBit();
            if (nextBit != -1) {
                int i3 = ((i * 2) + 1) + nextBit;
                i2 = this.tree[i3];
                if (i2 != -2) {
                    break;
                }
                i = i3;
            } else {
                return -1;
            }
        }
        if (i2 != -1) {
            return i2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The child ");
        stringBuilder.append(nextBit);
        stringBuilder.append(" of node at index ");
        stringBuilder.append(i);
        stringBuilder.append(" is not defined");
        throw new IOException(stringBuilder.toString());
    }

    static BinaryTree decode(InputStream inputStream, int i) throws IOException {
        int read = inputStream.read() + 1;
        if (read != 0) {
            int i2;
            int i3;
            byte[] bArr = new byte[read];
            new DataInputStream(inputStream).readFully(bArr);
            inputStream = new int[i];
            int length = bArr.length;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (i4 < length) {
                byte b = bArr[i4];
                i2 = ((b & 240) >> 4) + 1;
                i3 = (b & 15) + 1;
                int i7 = i6;
                i6 = 0;
                while (i6 < i2) {
                    int i8 = i7 + 1;
                    inputStream[i7] = i3;
                    i6++;
                    i7 = i8;
                }
                i5 = Math.max(i5, i3);
                i4++;
                i6 = i7;
            }
            int[] iArr = new int[inputStream.length];
            for (length = 0; length < iArr.length; length++) {
                iArr[length] = length;
            }
            int[] iArr2 = new int[inputStream.length];
            i4 = 0;
            i6 = 0;
            while (i4 < inputStream.length) {
                i3 = i6;
                for (i6 = 0; i6 < inputStream.length; i6++) {
                    if (inputStream[i6] == i4) {
                        iArr2[i3] = i4;
                        iArr[i3] = i6;
                        i3++;
                    }
                }
                i4++;
                i6 = i3;
            }
            int[] iArr3 = new int[i];
            i6 = 0;
            i3 = 0;
            i2 = 0;
            for (i--; i >= 0; i--) {
                i6 += i3;
                if (iArr2[i] != i2) {
                    i3 = iArr2[i];
                    i2 = i3;
                    i3 = 1 << (16 - i3);
                }
                iArr3[iArr[i]] = i6;
            }
            i = new BinaryTree(i5);
            for (read = 0; read < iArr3.length; read++) {
                int i9 = inputStream[read];
                if (i9 > 0) {
                    i.addLeaf(0, Integer.reverse(iArr3[read] << 16), i9, read);
                }
            }
            return i;
        }
        throw new IOException("Cannot read the size of the encoded tree, unexpected end of stream");
    }
}
