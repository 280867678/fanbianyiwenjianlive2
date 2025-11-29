package org.apache.commons.compress.archivers.cpio;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.ArchiveInputStream;
import org.apache.commons.compress.archivers.zip.ZipEncoding;
import org.apache.commons.compress.archivers.zip.ZipEncodingHelper;
import org.apache.commons.compress.utils.ArchiveUtils;
import org.apache.commons.compress.utils.IOUtils;

public class CpioArchiveInputStream extends ArchiveInputStream implements CpioConstants {
    private final byte[] FOUR_BYTES_BUF;
    private final byte[] SIX_BYTES_BUF;
    private final byte[] TWO_BYTES_BUF;
    private final int blockSize;
    private boolean closed;
    private long crc;
    private final ZipEncoding encoding;
    private CpioArchiveEntry entry;
    private long entryBytesRead;
    private boolean entryEOF;
    private final InputStream in;
    private final byte[] tmpbuf;

    public CpioArchiveInputStream(InputStream inputStream) {
        this(inputStream, 512, "US-ASCII");
    }

    public CpioArchiveInputStream(InputStream inputStream, String str) {
        this(inputStream, 512, str);
    }

    public CpioArchiveInputStream(InputStream inputStream, int i) {
        this(inputStream, i, "US-ASCII");
    }

    public CpioArchiveInputStream(InputStream inputStream, int i, String str) {
        this.closed = false;
        this.entryBytesRead = 0;
        this.entryEOF = false;
        this.tmpbuf = new byte[4096];
        this.crc = 0;
        this.TWO_BYTES_BUF = new byte[2];
        this.FOUR_BYTES_BUF = new byte[4];
        this.SIX_BYTES_BUF = new byte[6];
        this.in = inputStream;
        this.blockSize = i;
        this.encoding = ZipEncodingHelper.getZipEncoding(str);
    }

    public int available() throws IOException {
        ensureOpen();
        return this.entryEOF ? 0 : 1;
    }

    public void close() throws IOException {
        if (!this.closed) {
            this.in.close();
            this.closed = true;
        }
    }

    private void closeEntry() throws IOException {
        while (skip(2147483647L) == 2147483647L) {
        }
    }

    private void ensureOpen() throws IOException {
        if (this.closed) {
            throw new IOException("Stream closed");
        }
    }

    public CpioArchiveEntry getNextCPIOEntry() throws IOException {
        ensureOpen();
        if (this.entry != null) {
            closeEntry();
        }
        byte[] bArr = this.TWO_BYTES_BUF;
        readFully(bArr, 0, bArr.length);
        if (CpioUtil.byteArray2long(this.TWO_BYTES_BUF, false) == 29127) {
            this.entry = readOldBinaryEntry(false);
        } else if (CpioUtil.byteArray2long(this.TWO_BYTES_BUF, true) == 29127) {
            this.entry = readOldBinaryEntry(true);
        } else {
            Object obj = this.TWO_BYTES_BUF;
            System.arraycopy(obj, 0, this.SIX_BYTES_BUF, 0, obj.length);
            readFully(this.SIX_BYTES_BUF, this.TWO_BYTES_BUF.length, this.FOUR_BYTES_BUF.length);
            String toAsciiString = ArchiveUtils.toAsciiString(this.SIX_BYTES_BUF);
            if (toAsciiString.equals(CpioConstants.MAGIC_NEW)) {
                this.entry = readNewEntry(false);
            } else if (toAsciiString.equals(CpioConstants.MAGIC_NEW_CRC)) {
                this.entry = readNewEntry(true);
            } else if (toAsciiString.equals(CpioConstants.MAGIC_OLD_ASCII)) {
                this.entry = readOldAsciiEntry();
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unknown magic [");
                stringBuilder.append(toAsciiString);
                stringBuilder.append("]. Occured at byte: ");
                stringBuilder.append(getBytesRead());
                throw new IOException(stringBuilder.toString());
            }
        }
        this.entryBytesRead = 0;
        this.entryEOF = false;
        this.crc = 0;
        if (!this.entry.getName().equals(CpioConstants.CPIO_TRAILER)) {
            return this.entry;
        }
        this.entryEOF = true;
        skipRemainderOfLastBlock();
        return null;
    }

    private void skip(int i) throws IOException {
        if (i > 0) {
            readFully(this.FOUR_BYTES_BUF, 0, i);
        }
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        ensureOpen();
        if (i < 0 || i2 < 0 || i > bArr.length - i2) {
            throw new IndexOutOfBoundsException();
        }
        int i3 = 0;
        if (i2 == 0) {
            return 0;
        }
        CpioArchiveEntry cpioArchiveEntry = this.entry;
        if (cpioArchiveEntry != null) {
            if (!this.entryEOF) {
                if (this.entryBytesRead == cpioArchiveEntry.getSize()) {
                    skip(this.entry.getDataPadCount());
                    this.entryEOF = 1;
                    if (this.entry.getFormat() == 2) {
                        if (this.crc != this.entry.getChksum()) {
                            i = new StringBuilder();
                            i.append("CRC Error. Occured at byte: ");
                            i.append(getBytesRead());
                            throw new IOException(i.toString());
                        }
                    }
                    return -1;
                }
                i2 = (int) Math.min((long) i2, this.entry.getSize() - this.entryBytesRead);
                if (i2 < 0) {
                    return -1;
                }
                i = readFully(bArr, i, i2);
                if (this.entry.getFormat() == 2) {
                    while (i3 < i) {
                        this.crc += (long) (bArr[i3] & 255);
                        i3++;
                    }
                }
                this.entryBytesRead += (long) i;
                return i;
            }
        }
        return -1;
    }

    private final int readFully(byte[] bArr, int i, int i2) throws IOException {
        int readFully = IOUtils.readFully(this.in, bArr, i, i2);
        count(readFully);
        if (readFully >= i2) {
            return readFully;
        }
        throw new EOFException();
    }

    private long readBinaryLong(int i, boolean z) throws IOException {
        i = new byte[i];
        readFully(i, 0, i.length);
        return CpioUtil.byteArray2long(i, z);
    }

    private long readAsciiLong(int i, int i2) throws IOException {
        i = new byte[i];
        readFully(i, 0, i.length);
        return Long.parseLong(ArchiveUtils.toAsciiString(i), i2);
    }

    private CpioArchiveEntry readNewEntry(boolean z) throws IOException {
        if (z) {
            z = new CpioArchiveEntry((short) 2);
        } else {
            z = new CpioArchiveEntry((short) 1);
        }
        z.setInode(readAsciiLong(8, 16));
        long readAsciiLong = readAsciiLong(8, 16);
        if (CpioUtil.fileType(readAsciiLong) != 0) {
            z.setMode(readAsciiLong);
        }
        z.setUID(readAsciiLong(8, 16));
        z.setGID(readAsciiLong(8, 16));
        z.setNumberOfLinks(readAsciiLong(8, 16));
        z.setTime(readAsciiLong(8, 16));
        z.setSize(readAsciiLong(8, 16));
        z.setDeviceMaj(readAsciiLong(8, 16));
        z.setDeviceMin(readAsciiLong(8, 16));
        z.setRemoteDeviceMaj(readAsciiLong(8, 16));
        z.setRemoteDeviceMin(readAsciiLong(8, 16));
        long readAsciiLong2 = readAsciiLong(8, 16);
        z.setChksum(readAsciiLong(8, 16));
        String readCString = readCString((int) readAsciiLong2);
        z.setName(readCString);
        if (CpioUtil.fileType(readAsciiLong) == 0) {
            if (!readCString.equals(CpioConstants.CPIO_TRAILER)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Mode 0 only allowed in the trailer. Found entry name: ");
                stringBuilder.append(readCString);
                stringBuilder.append(" Occured at byte: ");
                stringBuilder.append(getBytesRead());
                throw new IOException(stringBuilder.toString());
            }
        }
        skip(z.getHeaderPadCount());
        return z;
    }

    private CpioArchiveEntry readOldAsciiEntry() throws IOException {
        CpioArchiveEntry cpioArchiveEntry = new CpioArchiveEntry((short) 4);
        cpioArchiveEntry.setDevice(readAsciiLong(6, 8));
        cpioArchiveEntry.setInode(readAsciiLong(6, 8));
        long readAsciiLong = readAsciiLong(6, 8);
        if (CpioUtil.fileType(readAsciiLong) != 0) {
            cpioArchiveEntry.setMode(readAsciiLong);
        }
        cpioArchiveEntry.setUID(readAsciiLong(6, 8));
        cpioArchiveEntry.setGID(readAsciiLong(6, 8));
        cpioArchiveEntry.setNumberOfLinks(readAsciiLong(6, 8));
        cpioArchiveEntry.setRemoteDevice(readAsciiLong(6, 8));
        cpioArchiveEntry.setTime(readAsciiLong(11, 8));
        long readAsciiLong2 = readAsciiLong(6, 8);
        cpioArchiveEntry.setSize(readAsciiLong(11, 8));
        String readCString = readCString((int) readAsciiLong2);
        cpioArchiveEntry.setName(readCString);
        if (CpioUtil.fileType(readAsciiLong) == 0) {
            if (!readCString.equals(CpioConstants.CPIO_TRAILER)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Mode 0 only allowed in the trailer. Found entry: ");
                stringBuilder.append(readCString);
                stringBuilder.append(" Occured at byte: ");
                stringBuilder.append(getBytesRead());
                throw new IOException(stringBuilder.toString());
            }
        }
        return cpioArchiveEntry;
    }

    private CpioArchiveEntry readOldBinaryEntry(boolean z) throws IOException {
        CpioArchiveEntry cpioArchiveEntry = new CpioArchiveEntry((short) 8);
        cpioArchiveEntry.setDevice(readBinaryLong(2, z));
        cpioArchiveEntry.setInode(readBinaryLong(2, z));
        long readBinaryLong = readBinaryLong(2, z);
        if (CpioUtil.fileType(readBinaryLong) != 0) {
            cpioArchiveEntry.setMode(readBinaryLong);
        }
        cpioArchiveEntry.setUID(readBinaryLong(2, z));
        cpioArchiveEntry.setGID(readBinaryLong(2, z));
        cpioArchiveEntry.setNumberOfLinks(readBinaryLong(2, z));
        cpioArchiveEntry.setRemoteDevice(readBinaryLong(2, z));
        cpioArchiveEntry.setTime(readBinaryLong(4, z));
        long readBinaryLong2 = readBinaryLong(2, z);
        cpioArchiveEntry.setSize(readBinaryLong(4, z));
        z = readCString((int) readBinaryLong2);
        cpioArchiveEntry.setName(z);
        if (CpioUtil.fileType(readBinaryLong) == 0) {
            if (!z.equals(CpioConstants.CPIO_TRAILER)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Mode 0 only allowed in the trailer. Found entry: ");
                stringBuilder.append(z);
                stringBuilder.append("Occured at byte: ");
                stringBuilder.append(getBytesRead());
                throw new IOException(stringBuilder.toString());
            }
        }
        skip(cpioArchiveEntry.getHeaderPadCount());
        return cpioArchiveEntry;
    }

    private String readCString(int i) throws IOException {
        i = new byte[(i - 1)];
        readFully(i, 0, i.length);
        this.in.read();
        return this.encoding.decode(i);
    }

    public long skip(long j) throws IOException {
        if (j >= 0) {
            ensureOpen();
            int min = (int) Math.min(j, 2147483647L);
            int i = 0;
            while (i < min) {
                int i2 = min - i;
                byte[] bArr = this.tmpbuf;
                if (i2 > bArr.length) {
                    i2 = bArr.length;
                }
                i2 = read(this.tmpbuf, 0, i2);
                if (i2 == -1) {
                    this.entryEOF = 1;
                    break;
                }
                i += i2;
            }
            return (long) i;
        }
        throw new IllegalArgumentException("negative skip length");
    }

    public ArchiveEntry getNextEntry() throws IOException {
        return getNextCPIOEntry();
    }

    private void skipRemainderOfLastBlock() throws IOException {
        long bytesRead = getBytesRead();
        int i = this.blockSize;
        bytesRead %= (long) i;
        long j = bytesRead == 0 ? 0 : ((long) i) - bytesRead;
        while (j > 0) {
            long skip = skip(((long) this.blockSize) - bytesRead);
            if (skip > 0) {
                j -= skip;
            } else {
                return;
            }
        }
    }

    public static boolean matches(byte[] bArr, int i) {
        if (i < 6) {
            return false;
        }
        if (bArr[0] == 113 && (bArr[1] & 255) == 199) {
            return true;
        }
        if (bArr[1] == 113 && (bArr[0] & 255) == 199) {
            return true;
        }
        if (bArr[0] == 48 && bArr[1] == 55 && bArr[2] == 48 && bArr[3] == 55 && bArr[4] == 48) {
            return bArr[5] == (byte) 49 || bArr[5] == (byte) 50 || bArr[5] == 55;
        } else {
            return false;
        }
    }
}
