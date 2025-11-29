package org.apache.commons.compress.compressors.bzip2;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import kotlin.text.Typography;
import org.apache.commons.compress.compressors.CompressorInputStream;

public class BZip2CompressorInputStream extends CompressorInputStream implements BZip2Constants {
    private static final int EOF = 0;
    private static final int NO_RAND_PART_A_STATE = 5;
    private static final int NO_RAND_PART_B_STATE = 6;
    private static final int NO_RAND_PART_C_STATE = 7;
    private static final int RAND_PART_A_STATE = 2;
    private static final int RAND_PART_B_STATE = 3;
    private static final int RAND_PART_C_STATE = 4;
    private static final int START_BLOCK_STATE = 1;
    private boolean blockRandomised;
    private int blockSize100k;
    private int bsBuff;
    private int bsLive;
    private int computedBlockCRC;
    private int computedCombinedCRC;
    private final CRC crc;
    private int currentState;
    private Data data;
    private final boolean decompressConcatenated;
    private InputStream in;
    private int last;
    private int nInUse;
    private int origPtr;
    private int storedBlockCRC;
    private int storedCombinedCRC;
    private int su_ch2;
    private int su_chPrev;
    private int su_count;
    private int su_i2;
    private int su_j2;
    private int su_rNToGo;
    private int su_rTPos;
    private int su_tPos;
    private char su_z;

    private static final class Data {
        final int[][] base;
        final int[] cftab;
        final char[] getAndMoveToFrontDecode_yy;
        final boolean[] inUse = new boolean[256];
        final int[][] limit;
        byte[] ll8;
        final int[] minLens;
        final int[][] perm;
        final byte[] recvDecodingTables_pos;
        final byte[] selector = new byte[BZip2Constants.MAX_SELECTORS];
        final byte[] selectorMtf = new byte[BZip2Constants.MAX_SELECTORS];
        final byte[] seqToUnseq = new byte[256];
        final char[][] temp_charArray2d;
        int[] tt;
        final int[] unzftab = new int[256];

        Data(int i) {
            Class cls = int.class;
            this.limit = (int[][]) Array.newInstance(cls, new int[]{6, 258});
            this.base = (int[][]) Array.newInstance(cls, new int[]{6, 258});
            this.perm = (int[][]) Array.newInstance(cls, new int[]{6, 258});
            this.minLens = new int[6];
            this.cftab = new int[257];
            this.getAndMoveToFrontDecode_yy = new char[256];
            this.temp_charArray2d = (char[][]) Array.newInstance(char.class, new int[]{6, 258});
            this.recvDecodingTables_pos = new byte[6];
            this.ll8 = new byte[(i * 100000)];
        }

        int[] initTT(int i) {
            int[] iArr = this.tt;
            if (iArr != null && iArr.length >= i) {
                return iArr;
            }
            iArr = new int[i];
            this.tt = iArr;
            return iArr;
        }
    }

    public BZip2CompressorInputStream(InputStream inputStream) throws IOException {
        this(inputStream, false);
    }

    public BZip2CompressorInputStream(InputStream inputStream, boolean z) throws IOException {
        this.crc = new CRC();
        this.currentState = 1;
        this.in = inputStream;
        this.decompressConcatenated = z;
        init(true);
        initBlock();
    }

    public int read() throws IOException {
        if (this.in != null) {
            int read0 = read0();
            count(read0 < 0 ? -1 : 1);
            return read0;
        }
        throw new IOException("stream closed");
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        String str = ") < 0.";
        String str2 = "offs(";
        if (i < 0) {
            i2 = new StringBuilder();
            i2.append(str2);
            i2.append(i);
            i2.append(str);
            throw new IndexOutOfBoundsException(i2.toString());
        } else if (i2 >= 0) {
            int i3 = i + i2;
            if (i3 > bArr.length) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(i);
                stringBuilder.append(") + len(");
                stringBuilder.append(i2);
                stringBuilder.append(") > dest.length(");
                stringBuilder.append(bArr.length);
                stringBuilder.append(").");
                throw new IndexOutOfBoundsException(stringBuilder.toString());
            } else if (this.in != 0) {
                i2 = i;
                while (i2 < i3) {
                    int read0 = read0();
                    if (read0 < 0) {
                        break;
                    }
                    int i4 = i2 + 1;
                    bArr[i2] = (byte) read0;
                    count(1);
                    i2 = i4;
                }
                return i2 == i ? -1 : i2 - i;
            } else {
                throw new IOException("stream closed");
            }
        } else {
            i = new StringBuilder();
            i.append("len(");
            i.append(i2);
            i.append(str);
            throw new IndexOutOfBoundsException(i.toString());
        }
    }

    private void makeMaps() {
        Data data = this.data;
        boolean[] zArr = data.inUse;
        byte[] bArr = data.seqToUnseq;
        int i = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            if (zArr[i2]) {
                int i3 = i + 1;
                bArr[i] = (byte) i2;
                i = i3;
            }
        }
        this.nInUse = i;
    }

    private int read0() throws IOException {
        switch (this.currentState) {
            case 0:
                return -1;
            case 1:
                return setupBlock();
            case 2:
                throw new IllegalStateException();
            case 3:
                return setupRandPartB();
            case 4:
                return setupRandPartC();
            case 5:
                throw new IllegalStateException();
            case 6:
                return setupNoRandPartB();
            case 7:
                return setupNoRandPartC();
            default:
                throw new IllegalStateException();
        }
    }

    private boolean init(boolean z) throws IOException {
        InputStream inputStream = this.in;
        if (inputStream != null) {
            int read = inputStream.read();
            if (read == -1 && !z) {
                return false;
            }
            int read2 = this.in.read();
            int read3 = this.in.read();
            if (read == 66 && read2 == 90) {
                if (read3 == 104) {
                    z = this.in.read();
                    if (z < true || z > true) {
                        throw new IOException("BZip2 block size is invalid");
                    }
                    this.blockSize100k = z - 48;
                    this.bsLive = 0;
                    this.computedCombinedCRC = 0;
                    return true;
                }
            }
            throw new IOException(z ? "Stream is not in the BZip2 format" : "Garbage after a valid BZip2 stream");
        }
        throw new IOException("No InputStream");
    }

    private void initBlock() throws IOException {
        do {
            char bsGetUByte = bsGetUByte();
            char bsGetUByte2 = bsGetUByte();
            char bsGetUByte3 = bsGetUByte();
            char bsGetUByte4 = bsGetUByte();
            char bsGetUByte5 = bsGetUByte();
            char bsGetUByte6 = bsGetUByte();
            if (bsGetUByte == '\u0017' && bsGetUByte2 == 'r' && bsGetUByte3 == 'E' && bsGetUByte4 == '8' && bsGetUByte5 == 'P') {
                if (bsGetUByte6 != '') {
                }
            }
            boolean z = false;
            if (bsGetUByte == '1' && bsGetUByte2 == 'A' && bsGetUByte3 == 'Y' && bsGetUByte4 == Typography.amp && bsGetUByte5 == 'S' && bsGetUByte6 == 'Y') {
                this.storedBlockCRC = bsGetInt();
                if (bsR(1) == 1) {
                    z = true;
                }
                this.blockRandomised = z;
                if (this.data == null) {
                    this.data = new Data(this.blockSize100k);
                }
                getAndMoveToFrontDecode();
                this.crc.initialiseCRC();
                this.currentState = 1;
                return;
            }
            this.currentState = 0;
            throw new IOException("bad block header");
        } while (!complete());
    }

    private void endBlock() throws IOException {
        this.computedBlockCRC = this.crc.getFinalCRC();
        int i = this.storedBlockCRC;
        int i2 = this.computedBlockCRC;
        if (i == i2) {
            i = this.computedCombinedCRC;
            this.computedCombinedCRC = (i >>> 31) | (i << 1);
            this.computedCombinedCRC ^= i2;
            return;
        }
        i2 = this.storedCombinedCRC;
        this.computedCombinedCRC = (i2 >>> 31) | (i2 << 1);
        this.computedCombinedCRC = i ^ this.computedCombinedCRC;
        throw new IOException("BZip2 CRC error");
    }

    private boolean complete() throws IOException {
        this.storedCombinedCRC = bsGetInt();
        this.currentState = 0;
        this.data = null;
        if (this.storedCombinedCRC != this.computedCombinedCRC) {
            throw new IOException("BZip2 CRC error");
        } else if (this.decompressConcatenated && init(false)) {
            return false;
        } else {
            return true;
        }
    }

    public void close() throws IOException {
        InputStream inputStream = this.in;
        if (inputStream != null) {
            try {
                if (inputStream != System.in) {
                    inputStream.close();
                }
                this.data = null;
                this.in = null;
            } catch (Throwable th) {
                this.data = null;
                this.in = null;
            }
        }
    }

    private int bsR(int i) throws IOException {
        int i2 = this.bsLive;
        int i3 = this.bsBuff;
        if (i2 < i) {
            InputStream inputStream = this.in;
            do {
                int read = inputStream.read();
                if (read >= 0) {
                    i3 = (i3 << 8) | read;
                    i2 += 8;
                } else {
                    throw new IOException("unexpected end of stream");
                }
            } while (i2 < i);
            this.bsBuff = i3;
        }
        i2 -= i;
        this.bsLive = i2;
        return ((1 << i) - 1) & (i3 >> i2);
    }

    private boolean bsGetBit() throws IOException {
        int i = this.bsLive;
        int i2 = this.bsBuff;
        if (i < 1) {
            int read = this.in.read();
            if (read >= 0) {
                i2 = (i2 << 8) | read;
                i += 8;
                this.bsBuff = i2;
            } else {
                throw new IOException("unexpected end of stream");
            }
        }
        i--;
        this.bsLive = i;
        if (((i2 >> i) & 1) != 0) {
            return true;
        }
        return false;
    }

    private char bsGetUByte() throws IOException {
        return (char) bsR(8);
    }

    private int bsGetInt() throws IOException {
        return bsR(8) | (((((bsR(8) << 8) | bsR(8)) << 8) | bsR(8)) << 8);
    }

    private static void hbCreateDecodeTables(int[] iArr, int[] iArr2, int[] iArr3, char[] cArr, int i, int i2, int i3) {
        int i4 = 0;
        char c = i;
        int i5 = 0;
        while (c <= i2) {
            int i6 = i5;
            for (i5 = 0; i5 < i3; i5++) {
                if (cArr[i5] == c) {
                    int i7 = i6 + 1;
                    iArr3[i6] = i5;
                    i6 = i7;
                }
            }
            c++;
            i5 = i6;
        }
        int i8 = 23;
        while (true) {
            i8--;
            if (i8 <= 0) {
                break;
            }
            iArr2[i8] = 0;
            iArr[i8] = 0;
        }
        for (i8 = 0; i8 < i3; i8++) {
            i6 = cArr[i8] + 1;
            iArr2[i6] = iArr2[i6] + 1;
        }
        i3 = iArr2[0];
        for (Object obj = true; obj < 23; obj++) {
            i3 += iArr2[obj];
            iArr2[obj] = i3;
        }
        cArr = iArr2[i];
        iArr3 = i;
        while (iArr3 <= i2) {
            i3 = iArr3 + 1;
            i8 = iArr2[i3];
            i4 += i8 - cArr;
            iArr[iArr3] = i4 - 1;
            i4 <<= 1;
            iArr3 = i3;
            cArr = i8;
        }
        for (i++; i <= i2; i++) {
            iArr2[i] = ((iArr[i - 1] + 1) << 1) - iArr2[i];
        }
    }

    private void recvDecodingTables() throws IOException {
        int i;
        int i2;
        int i3;
        Data data = this.data;
        boolean[] zArr = data.inUse;
        byte[] bArr = data.recvDecodingTables_pos;
        byte[] bArr2 = data.selector;
        byte[] bArr3 = data.selectorMtf;
        int i4 = 0;
        for (i = 0; i < 16; i++) {
            if (bsGetBit()) {
                i4 |= 1 << i;
            }
        }
        i = 256;
        while (true) {
            i--;
            if (i < 0) {
                break;
            }
            zArr[i] = false;
        }
        for (i = 0; i < 16; i++) {
            if (((1 << i) & i4) != 0) {
                i2 = i << 4;
                for (int i5 = 0; i5 < 16; i5++) {
                    if (bsGetBit()) {
                        zArr[i2 + i5] = true;
                    }
                }
            }
        }
        makeMaps();
        int i6 = this.nInUse + 2;
        i = bsR(3);
        i4 = bsR(15);
        for (i3 = 0; i3 < i4; i3++) {
            i2 = 0;
            while (bsGetBit()) {
                i2++;
            }
            bArr3[i3] = (byte) i2;
        }
        i3 = i;
        while (true) {
            i3--;
            if (i3 < 0) {
                break;
            }
            bArr[i3] = (byte) i3;
        }
        for (i3 = 0; i3 < i4; i3++) {
            i2 = bArr3[i3] & 255;
            byte b = bArr[i2];
            while (i2 > 0) {
                bArr[i2] = bArr[i2 - 1];
                i2--;
            }
            bArr[0] = b;
            bArr2[i3] = b;
        }
        char[][] cArr = data.temp_charArray2d;
        for (int i7 = 0; i7 < i; i7++) {
            int bsR = bsR(5);
            char[] cArr2 = cArr[i7];
            i4 = bsR;
            for (bsR = 0; bsR < i6; bsR++) {
                while (bsGetBit()) {
                    i4 += bsGetBit() ? -1 : 1;
                }
                cArr2[bsR] = (char) i4;
            }
        }
        createHuffmanDecodingTables(i6, i);
    }

    private void createHuffmanDecodingTables(int i, int i2) {
        Data data = this.data;
        char[][] cArr = data.temp_charArray2d;
        int[] iArr = data.minLens;
        int[][] iArr2 = data.limit;
        int[][] iArr3 = data.base;
        int[][] iArr4 = data.perm;
        int i3 = i2;
        for (int i4 = 0; i4 < i3; i4++) {
            char[] cArr2 = cArr[i4];
            int i5 = i;
            char c = '\u0000';
            int i6 = 32;
            while (true) {
                i5--;
                if (i5 < 0) {
                    break;
                }
                char c2 = cArr2[i5];
                if (c2 > c) {
                    c = c2;
                }
                if (c2 < i6) {
                    i6 = c2;
                }
            }
            char c3 = c;
            char c4 = i6;
            hbCreateDecodeTables(iArr2[i4], iArr3[i4], iArr4[i4], cArr[i4], i6, c3, i);
            iArr[i4] = c4;
        }
    }

    private void getAndMoveToFrontDecode() throws IOException {
        BZip2CompressorInputStream bZip2CompressorInputStream;
        this.origPtr = bsR(24);
        recvDecodingTables();
        InputStream inputStream = this.in;
        Data data = this.data;
        byte[] bArr = data.ll8;
        int[] iArr = data.unzftab;
        byte[] bArr2 = data.selector;
        byte[] bArr3 = data.seqToUnseq;
        Object obj = data.getAndMoveToFrontDecode_yy;
        int[] iArr2 = data.minLens;
        int[][] iArr3 = data.limit;
        int[][] iArr4 = data.base;
        int[][] iArr5 = data.perm;
        int i = this.blockSize100k * 100000;
        int i2 = 256;
        while (true) {
            i2--;
            if (i2 < 0) {
                break;
            }
            obj[i2] = (char) i2;
            iArr[i2] = 0;
        }
        i2 = bZip2CompressorInputStream.nInUse + 1;
        int andMoveToFrontDecode0 = getAndMoveToFrontDecode0(0);
        int i3 = bZip2CompressorInputStream.bsBuff;
        int i4 = bZip2CompressorInputStream.bsLive;
        int i5 = i3;
        i3 = bArr2[0] & 255;
        int[] iArr6 = iArr4[i3];
        int[] iArr7 = iArr3[i3];
        int i6 = i4;
        int i7 = i5;
        int[] iArr8 = iArr5[i3];
        i4 = -1;
        i5 = 49;
        int[] iArr9 = iArr7;
        iArr7 = iArr6;
        int i8 = iArr2[i3];
        i3 = andMoveToFrontDecode0;
        andMoveToFrontDecode0 = 0;
        while (i3 != i2) {
            int i9;
            int i10;
            int[][] iArr10;
            String str = "block overrun";
            int i11 = i2;
            String str2 = "unexpected end of stream";
            if (i3 != 0) {
                if (i3 != 1) {
                    i4++;
                    if (i4 < i) {
                        int i12;
                        int i13 = i3 - 1;
                        char c = obj[i13];
                        i9 = bArr3[c] & 255;
                        iArr[i9] = iArr[i9] + 1;
                        bArr[i4] = bArr3[c];
                        if (i3 <= 16) {
                            while (i13 > 0) {
                                i9 = i13 - 1;
                                obj[i13] = obj[i9];
                                i13 = i9;
                            }
                            i9 = 0;
                        } else {
                            i9 = 0;
                            System.arraycopy(obj, 0, obj, 1, i13);
                        }
                        obj[i9] = c;
                        if (i5 == 0) {
                            andMoveToFrontDecode0++;
                            i9 = bArr2[andMoveToFrontDecode0] & 255;
                            int[] iArr11 = iArr4[i9];
                            int[] iArr12 = iArr3[i9];
                            int[] iArr13 = iArr5[i9];
                            i9 = iArr2[i9];
                            iArr7 = iArr11;
                            iArr9 = iArr12;
                            iArr8 = iArr13;
                            i5 = 49;
                        } else {
                            i5--;
                            i9 = i8;
                        }
                        i3 = i6;
                        while (i3 < i9) {
                            i13 = inputStream.read();
                            if (i13 >= 0) {
                                i7 = (i7 << 8) | i13;
                                i3 += 8;
                            } else {
                                throw new IOException(str2);
                            }
                        }
                        i3 -= i9;
                        i13 = (i7 >> i3) & ((1 << i9) - 1);
                        i6 = i3;
                        i8 = i9;
                        while (i13 > iArr9[i8]) {
                            i8++;
                            i12 = i9;
                            i3 = i6;
                            while (i3 < 1) {
                                i9 = inputStream.read();
                                if (i9 >= 0) {
                                    i7 = (i7 << 8) | i9;
                                    i3 += 8;
                                } else {
                                    throw new IOException(str2);
                                }
                            }
                            i6 = i3 - 1;
                            i13 = (i13 << 1) | ((i7 >> i6) & 1);
                            i9 = i12;
                        }
                        i12 = i9;
                        i3 = iArr8[i13 - iArr7[i8]];
                        bZip2CompressorInputStream = this;
                        i2 = i11;
                        i8 = i12;
                    } else {
                        throw new IOException(str);
                    }
                }
            }
            int[] iArr14 = iArr8;
            i9 = -1;
            iArr8 = iArr9;
            iArr9 = iArr7;
            int i14 = i8;
            i8 = andMoveToFrontDecode0;
            andMoveToFrontDecode0 = 1;
            while (true) {
                if (i3 != 0) {
                    i10 = i4;
                    if (i3 != 1) {
                        break;
                    }
                    i9 += andMoveToFrontDecode0 << 1;
                } else {
                    i9 += andMoveToFrontDecode0;
                    i10 = i4;
                }
                if (i5 == 0) {
                    i8++;
                    i3 = bArr2[i8] & 255;
                    iArr9 = iArr4[i3];
                    iArr8 = iArr3[i3];
                    iArr14 = iArr5[i3];
                    i3 = iArr2[i3];
                    i5 = 49;
                } else {
                    i5--;
                    i3 = i14;
                }
                i4 = i6;
                while (i4 < i3) {
                    i14 = inputStream.read();
                    if (i14 >= 0) {
                        i7 = (i7 << 8) | i14;
                        i4 += 8;
                    } else {
                        throw new IOException(str2);
                    }
                }
                i4 -= i3;
                int i15 = i9;
                i6 = i4;
                i4 = (i7 >> i4) & ((1 << i3) - 1);
                int i16 = i3;
                while (i4 > iArr8[i16]) {
                    int i17 = i16 + 1;
                    iArr10 = iArr5;
                    i9 = i6;
                    while (i9 < 1) {
                        int read = inputStream.read();
                        if (read >= 0) {
                            i7 = (i7 << 8) | read;
                            i9 += 8;
                        } else {
                            throw new IOException(str2);
                        }
                    }
                    i6 = i9 - 1;
                    i4 = (i4 << 1) | ((i7 >> i6) & 1);
                    i16 = i17;
                    iArr5 = iArr10;
                }
                iArr10 = iArr5;
                i9 = iArr14[i4 - iArr9[i16]];
                andMoveToFrontDecode0 <<= 1;
                i14 = i3;
                i4 = i10;
                i3 = i9;
                i9 = i15;
            }
            iArr10 = iArr5;
            byte b = bArr3[obj[0]];
            i4 = b & 255;
            iArr[i4] = iArr[i4] + (i9 + 1);
            i4 = i10;
            while (true) {
                andMoveToFrontDecode0 = i9 - 1;
                if (i9 < 0) {
                    break;
                }
                i4++;
                bArr[i4] = b;
                i9 = andMoveToFrontDecode0;
            }
            if (i4 < i) {
                bZip2CompressorInputStream = this;
                andMoveToFrontDecode0 = i8;
                i8 = i14;
                iArr7 = iArr9;
                iArr9 = iArr8;
                i2 = i11;
                iArr8 = iArr14;
                iArr5 = iArr10;
            } else {
                throw new IOException(str);
            }
        }
        bZip2CompressorInputStream.last = i4;
        bZip2CompressorInputStream.bsLive = i6;
        bZip2CompressorInputStream.bsBuff = i7;
    }

    private int getAndMoveToFrontDecode0(int i) throws IOException {
        InputStream inputStream = this.in;
        Data data = this.data;
        i = data.selector[i] & 255;
        int[] iArr = data.limit[i];
        int i2 = data.minLens[i];
        int bsR = bsR(i2);
        int i3 = this.bsLive;
        int i4 = this.bsBuff;
        while (bsR > iArr[i2]) {
            i2++;
            while (i3 < 1) {
                int read = inputStream.read();
                if (read >= 0) {
                    i4 = (i4 << 8) | read;
                    i3 += 8;
                } else {
                    throw new IOException("unexpected end of stream");
                }
            }
            i3--;
            bsR = (bsR << 1) | (1 & (i4 >> i3));
        }
        this.bsLive = i3;
        this.bsBuff = i4;
        return data.perm[i][bsR - data.base[i][i2]];
    }

    private int setupBlock() throws IOException {
        if (this.currentState != 0) {
            Data data = this.data;
            if (data != null) {
                Object obj = data.cftab;
                int i = 1;
                int[] initTT = data.initTT(this.last + 1);
                Data data2 = this.data;
                byte[] bArr = data2.ll8;
                obj[0] = null;
                System.arraycopy(data2.unzftab, 0, obj, 1, 256);
                int i2 = obj[0];
                while (i <= 256) {
                    i2 += obj[i];
                    obj[i] = i2;
                    i++;
                }
                i2 = this.last;
                for (i = 0; i <= i2; i++) {
                    int i3 = bArr[i] & 255;
                    int i4 = obj[i3];
                    obj[i3] = i4 + 1;
                    initTT[i4] = i;
                }
                int i5 = this.origPtr;
                if (i5 < 0 || i5 >= initTT.length) {
                    throw new IOException("stream corrupted");
                }
                this.su_tPos = initTT[i5];
                this.su_count = 0;
                this.su_i2 = 0;
                this.su_ch2 = 256;
                if (!this.blockRandomised) {
                    return setupNoRandPartA();
                }
                this.su_rNToGo = 0;
                this.su_rTPos = 0;
                return setupRandPartA();
            }
        }
        return -1;
    }

    private int setupRandPartA() throws IOException {
        if (this.su_i2 <= this.last) {
            this.su_chPrev = this.su_ch2;
            Data data = this.data;
            byte[] bArr = data.ll8;
            int i = this.su_tPos;
            int i2 = bArr[i] & 255;
            this.su_tPos = data.tt[i];
            int i3 = this.su_rNToGo;
            i = 0;
            if (i3 == 0) {
                this.su_rNToGo = Rand.rNums(this.su_rTPos) - 1;
                i3 = this.su_rTPos + 1;
                this.su_rTPos = i3;
                if (i3 == 512) {
                    this.su_rTPos = 0;
                }
            } else {
                this.su_rNToGo = i3 - 1;
            }
            if (this.su_rNToGo == 1) {
                i = 1;
            }
            i3 = i2 ^ i;
            this.su_ch2 = i3;
            this.su_i2++;
            this.currentState = 3;
            this.crc.updateCRC(i3);
            return i3;
        }
        endBlock();
        initBlock();
        return setupBlock();
    }

    private int setupNoRandPartA() throws IOException {
        int i = this.su_i2;
        if (i <= this.last) {
            this.su_chPrev = this.su_ch2;
            Data data = this.data;
            byte[] bArr = data.ll8;
            int i2 = this.su_tPos;
            int i3 = bArr[i2] & 255;
            this.su_ch2 = i3;
            this.su_tPos = data.tt[i2];
            this.su_i2 = i + 1;
            this.currentState = 6;
            this.crc.updateCRC(i3);
            return i3;
        }
        this.currentState = 5;
        endBlock();
        initBlock();
        return setupBlock();
    }

    private int setupRandPartB() throws IOException {
        if (this.su_ch2 != this.su_chPrev) {
            this.currentState = 2;
            this.su_count = 1;
            return setupRandPartA();
        }
        int i = this.su_count + 1;
        this.su_count = i;
        if (i >= 4) {
            Data data = this.data;
            byte[] bArr = data.ll8;
            int i2 = this.su_tPos;
            this.su_z = (char) (bArr[i2] & 255);
            this.su_tPos = data.tt[i2];
            i = this.su_rNToGo;
            if (i == 0) {
                this.su_rNToGo = Rand.rNums(this.su_rTPos) - 1;
                i = this.su_rTPos + 1;
                this.su_rTPos = i;
                if (i == 512) {
                    this.su_rTPos = 0;
                }
            } else {
                this.su_rNToGo = i - 1;
            }
            this.su_j2 = 0;
            this.currentState = 4;
            if (this.su_rNToGo == 1) {
                this.su_z = (char) (this.su_z ^ 1);
            }
            return setupRandPartC();
        }
        this.currentState = 2;
        return setupRandPartA();
    }

    private int setupRandPartC() throws IOException {
        if (this.su_j2 < this.su_z) {
            this.crc.updateCRC(this.su_ch2);
            this.su_j2++;
            return this.su_ch2;
        }
        this.currentState = 2;
        this.su_i2++;
        this.su_count = 0;
        return setupRandPartA();
    }

    private int setupNoRandPartB() throws IOException {
        if (this.su_ch2 != this.su_chPrev) {
            this.su_count = 1;
            return setupNoRandPartA();
        }
        int i = this.su_count + 1;
        this.su_count = i;
        if (i < 4) {
            return setupNoRandPartA();
        }
        Data data = this.data;
        byte[] bArr = data.ll8;
        int i2 = this.su_tPos;
        this.su_z = (char) (bArr[i2] & 255);
        this.su_tPos = data.tt[i2];
        this.su_j2 = 0;
        return setupNoRandPartC();
    }

    private int setupNoRandPartC() throws IOException {
        if (this.su_j2 < this.su_z) {
            int i = this.su_ch2;
            this.crc.updateCRC(i);
            this.su_j2++;
            this.currentState = 7;
            return i;
        }
        this.su_i2++;
        this.su_count = 0;
        return setupNoRandPartA();
    }

    public static boolean matches(byte[] bArr, int i) {
        return i >= 3 && bArr[0] == 66 && bArr[1] == (byte) 90 && bArr[2] == 104;
    }
}
