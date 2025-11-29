package org.apache.commons.compress.archivers.dump;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.zip.Inflater;
import org.apache.commons.compress.archivers.dump.DumpArchiveConstants.COMPRESSION_TYPE;
import org.apache.commons.compress.utils.IOUtils;

class TapeInputStream extends FilterInputStream {
    private static final int recordSize = 1024;
    private byte[] blockBuffer = new byte[1024];
    private int blockSize = 1024;
    private long bytesRead = 0;
    private int currBlkIdx = -1;
    private boolean isCompressed = null;
    private int readOffset = 1024;

    /* renamed from: org.apache.commons.compress.archivers.dump.TapeInputStream$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$commons$compress$archivers$dump$DumpArchiveConstants$COMPRESSION_TYPE = new int[COMPRESSION_TYPE.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = org.apache.commons.compress.archivers.dump.DumpArchiveConstants.COMPRESSION_TYPE.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$org$apache$commons$compress$archivers$dump$DumpArchiveConstants$COMPRESSION_TYPE = r0;
            r0 = $SwitchMap$org$apache$commons$compress$archivers$dump$DumpArchiveConstants$COMPRESSION_TYPE;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = org.apache.commons.compress.archivers.dump.DumpArchiveConstants.COMPRESSION_TYPE.ZLIB;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$org$apache$commons$compress$archivers$dump$DumpArchiveConstants$COMPRESSION_TYPE;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = org.apache.commons.compress.archivers.dump.DumpArchiveConstants.COMPRESSION_TYPE.BZLIB;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$org$apache$commons$compress$archivers$dump$DumpArchiveConstants$COMPRESSION_TYPE;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = org.apache.commons.compress.archivers.dump.DumpArchiveConstants.COMPRESSION_TYPE.LZO;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.compress.archivers.dump.TapeInputStream.1.<clinit>():void");
        }
    }

    public TapeInputStream(InputStream inputStream) {
        super(inputStream);
    }

    public void resetBlockSize(int i, boolean z) throws IOException {
        this.isCompressed = z;
        this.blockSize = i * 1024;
        i = this.blockBuffer;
        this.blockBuffer = new byte[this.blockSize];
        System.arraycopy(i, 0, this.blockBuffer, 0, 1024);
        readFully(this.blockBuffer, 1024, this.blockSize - 1024);
        this.currBlkIdx = 0;
        this.readOffset = 1024;
    }

    public int available() throws IOException {
        int i = this.readOffset;
        int i2 = this.blockSize;
        if (i < i2) {
            return i2 - i;
        }
        return this.in.available();
    }

    public int read() throws IOException {
        throw new IllegalArgumentException("all reads must be multiple of record size (1024 bytes.");
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 % 1024 == 0) {
            int i3 = 0;
            while (i3 < i2) {
                if (this.readOffset == this.blockSize && !readBlock(true)) {
                    return -1;
                }
                int i4 = this.readOffset;
                int i5 = i2 - i3;
                int i6 = i4 + i5;
                int i7 = this.blockSize;
                if (i6 > i7) {
                    i5 = i7 - i4;
                }
                System.arraycopy(this.blockBuffer, this.readOffset, bArr, i, i5);
                this.readOffset += i5;
                i3 += i5;
                i += i5;
            }
            return i3;
        }
        throw new IllegalArgumentException("all reads must be multiple of record size (1024 bytes.");
    }

    public long skip(long j) throws IOException {
        long j2 = 0;
        if (j % 1024 == 0) {
            while (j2 < j) {
                int i = this.readOffset;
                int i2 = this.blockSize;
                if (i == i2) {
                    if (!readBlock(j - j2 < ((long) i2))) {
                        return -1;
                    }
                }
                i = this.readOffset;
                long j3 = j - j2;
                long j4 = ((long) i) + j3;
                i2 = this.blockSize;
                if (j4 > ((long) i2)) {
                    j3 = (long) (i2 - i);
                }
                this.readOffset = (int) (((long) this.readOffset) + j3);
                j2 += j3;
            }
            return j2;
        }
        throw new IllegalArgumentException("all reads must be multiple of record size (1024 bytes.");
    }

    public void close() throws IOException {
        if (this.in != null && this.in != System.in) {
            this.in.close();
        }
    }

    public byte[] peek() throws IOException {
        if (this.readOffset == this.blockSize && !readBlock(true)) {
            return null;
        }
        Object obj = new byte[1024];
        System.arraycopy(this.blockBuffer, this.readOffset, obj, 0, obj.length);
        return obj;
    }

    public byte[] readRecord() throws IOException {
        byte[] bArr = new byte[1024];
        if (-1 != read(bArr, 0, bArr.length)) {
            return bArr;
        }
        throw new ShortFileException();
    }

    private boolean readBlock(boolean z) throws IOException {
        if (this.in != null) {
            if (this.isCompressed) {
                if (this.currBlkIdx != -1) {
                    if (!readFully(this.blockBuffer, 0, 4)) {
                        return false;
                    }
                    this.bytesRead += 4;
                    int convert32 = DumpArchiveUtil.convert32(this.blockBuffer, 0);
                    if (((convert32 & 1) == 1 ? 1 : null) == null) {
                        z = readFully(this.blockBuffer, 0, this.blockSize);
                        this.bytesRead += (long) this.blockSize;
                    } else {
                        int i = (convert32 >> 1) & 7;
                        convert32 = (convert32 >> 4) & 268435455;
                        byte[] bArr = new byte[convert32];
                        boolean readFully = readFully(bArr, 0, convert32);
                        this.bytesRead += (long) convert32;
                        if (z) {
                            z = AnonymousClass1.$SwitchMap$org$apache$commons$compress$archivers$dump$DumpArchiveConstants$COMPRESSION_TYPE[COMPRESSION_TYPE.find(i & 3).ordinal()];
                            if (z) {
                                try {
                                    z = new Inflater();
                                    z.setInput(bArr, 0, bArr.length);
                                    if (z.inflate(this.blockBuffer) == this.blockSize) {
                                        z.end();
                                    } else {
                                        throw new ShortFileException();
                                    }
                                } catch (boolean z2) {
                                    throw new DumpArchiveException("bad data", z2);
                                }
                            } else if (z2) {
                                throw new UnsupportedCompressionAlgorithmException("BZLIB2");
                            } else if (!z2) {
                                throw new UnsupportedCompressionAlgorithmException();
                            } else {
                                throw new UnsupportedCompressionAlgorithmException("LZO");
                            }
                        }
                        Arrays.fill(this.blockBuffer, (byte) 0);
                        z2 = readFully;
                    }
                    this.currBlkIdx++;
                    this.readOffset = 0;
                    return z2;
                }
            }
            z2 = readFully(this.blockBuffer, 0, this.blockSize);
            this.bytesRead += (long) this.blockSize;
            this.currBlkIdx++;
            this.readOffset = 0;
            return z2;
        }
        throw new IOException("input buffer is closed");
    }

    private boolean readFully(byte[] bArr, int i, int i2) throws IOException {
        if (IOUtils.readFully(this.in, bArr, i, i2) >= i2) {
            return 1;
        }
        throw new ShortFileException();
    }

    public long getBytesRead() {
        return this.bytesRead;
    }
}
