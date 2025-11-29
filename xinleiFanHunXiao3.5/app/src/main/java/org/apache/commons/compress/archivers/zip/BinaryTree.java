package org.apache.commons.compress.archivers.zip;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* loaded from: classes12.dex */
class BinaryTree {
    private static final int NODE = -2;
    private static final int UNDEFINED = -1;
    private final int[] tree;

    public BinaryTree(int i) {
        this.tree = new int[(1 << (i + 1)) - 1];
        Arrays.fill(this.tree, -1);
    }

    public void addLeaf(int i, int i2, int i3, int i4) {
        if (i3 == 0) {
            int[] iArr = this.tree;
            if (iArr[i] == -1) {
                iArr[i] = i4;
                return;
            }
            throw new IllegalArgumentException("Tree value at index " + i + " has already been assigned (" + this.tree[i] + ")");
        }
        this.tree[i] = -2;
        addLeaf((i * 2) + 1 + (i2 & 1), i2 >>> 1, i3 - 1, i4);
    }

    public int read(BitStream bitStream) throws IOException {
        int i = 0;
        while (true) {
            int nextBit = bitStream.nextBit();
            if (nextBit == -1) {
                return -1;
            }
            int i2 = (i * 2) + 1 + nextBit;
            int i3 = this.tree[i2];
            if (i3 == -2) {
                i = i2;
            } else if (i3 != -1) {
                return i3;
            } else {
                throw new IOException("The child " + nextBit + " of node at index " + i + " is not defined");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static BinaryTree decode(InputStream inputStream, int i) throws IOException {
        int read = inputStream.read() + 1;
        if (read != 0) {
            byte[] bArr = new byte[read];
            new DataInputStream(inputStream).readFully(bArr);
            int[] iArr = new int[i];
            int length = bArr.length;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (i2 < length) {
                byte b = bArr[i2];
                int i5 = ((b & 240) >> 4) + 1;
                int i6 = (b & 15) + 1;
                for (int i7 = 0; i7 < i5; i7++) {
                    i4++;
                    iArr[i4] = i6;
                }
                i3 = Math.max(i3, i6);
                i2++;
                i4 = i4;
            }
            int[] iArr2 = new int[iArr.length];
            for (int i8 = 0; i8 < iArr2.length; i8++) {
                iArr2[i8] = i8;
            }
            int[] iArr3 = new int[iArr.length];
            int i9 = 0;
            int i10 = 0;
            while (i9 < iArr.length) {
                for (int i11 = 0; i11 < iArr.length; i11++) {
                    if (iArr[i11] == i9) {
                        iArr3[i10] = i9;
                        iArr2[i10] = i11;
                        i10++;
                    }
                }
                i9++;
                i10 = i10;
            }
            int[] iArr4 = new int[i];
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            for (int i15 = i - 1; i15 >= 0; i15--) {
                i12 += i13;
                if (iArr3[i15] != i14) {
                    int i16 = iArr3[i15];
                    i13 = 1 << (16 - i16);
                    i14 = i16;
                }
                iArr4[iArr2[i15]] = i12;
            }
            BinaryTree binaryTree = new BinaryTree(i3);
            for (int i17 = 0; i17 < iArr4.length; i17++) {
                int i18 = iArr[i17];
                if (i18 > 0) {
                    binaryTree.addLeaf(0, Integer.reverse(iArr4[i17] << 16), i18, i17);
                }
            }
            return binaryTree;
        }
        throw new IOException("Cannot read the size of the encoded tree, unexpected end of stream");
    }
}
