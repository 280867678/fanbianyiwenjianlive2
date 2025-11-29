package org.apache.commons.compress.archivers.cpio;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.ArchiveOutputStream;
import org.apache.commons.compress.archivers.zip.ZipEncoding;
import org.apache.commons.compress.archivers.zip.ZipEncodingHelper;
import org.apache.commons.compress.utils.ArchiveUtils;

public class CpioArchiveOutputStream extends ArchiveOutputStream implements CpioConstants {
    private final int blockSize;
    private boolean closed;
    private long crc;
    private final ZipEncoding encoding;
    private CpioArchiveEntry entry;
    private final short entryFormat;
    private boolean finished;
    private final HashMap<String, CpioArchiveEntry> names;
    private long nextArtificalDeviceAndInode;
    private final OutputStream out;
    private long written;

    public CpioArchiveOutputStream(OutputStream outputStream, short s) {
        this(outputStream, s, 512, "US-ASCII");
    }

    public CpioArchiveOutputStream(OutputStream outputStream, short s, int i) {
        this(outputStream, s, i, "US-ASCII");
    }

    public CpioArchiveOutputStream(OutputStream outputStream, short s, int i, String str) {
        this.closed = false;
        this.names = new HashMap();
        this.crc = 0;
        this.nextArtificalDeviceAndInode = 1;
        this.out = outputStream;
        if (!(s == (short) 1 || s == (short) 2 || s == (short) 4)) {
            if (s != (short) 8) {
                i = new StringBuilder();
                i.append("Unknown format: ");
                i.append(s);
                throw new IllegalArgumentException(i.toString());
            }
        }
        this.entryFormat = s;
        this.blockSize = i;
        this.encoding = ZipEncodingHelper.getZipEncoding(str);
    }

    public CpioArchiveOutputStream(OutputStream outputStream) {
        this(outputStream, (short) 1);
    }

    public CpioArchiveOutputStream(OutputStream outputStream, String str) {
        this(outputStream, (short) 1, 512, str);
    }

    private void ensureOpen() throws IOException {
        if (this.closed) {
            throw new IOException("Stream closed");
        }
    }

    public void putArchiveEntry(ArchiveEntry archiveEntry) throws IOException {
        if (this.finished) {
            throw new IOException("Stream has already been finished");
        }
        CpioArchiveEntry cpioArchiveEntry = (CpioArchiveEntry) archiveEntry;
        ensureOpen();
        if (this.entry != null) {
            closeArchiveEntry();
        }
        if (cpioArchiveEntry.getTime() == -1) {
            cpioArchiveEntry.setTime(System.currentTimeMillis() / 1000);
        }
        short format = cpioArchiveEntry.getFormat();
        StringBuilder stringBuilder;
        if (format != this.entryFormat) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Header format: ");
            stringBuilder.append(format);
            stringBuilder.append(" does not match existing format: ");
            stringBuilder.append(this.entryFormat);
            throw new IOException(stringBuilder.toString());
        } else if (this.names.put(cpioArchiveEntry.getName(), cpioArchiveEntry) == null) {
            writeHeader(cpioArchiveEntry);
            this.entry = cpioArchiveEntry;
            this.written = 0;
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append("duplicate entry: ");
            stringBuilder.append(cpioArchiveEntry.getName());
            throw new IOException(stringBuilder.toString());
        }
    }

    private void writeHeader(CpioArchiveEntry cpioArchiveEntry) throws IOException {
        short format = cpioArchiveEntry.getFormat();
        if (format == (short) 1) {
            this.out.write(ArchiveUtils.toAsciiBytes(CpioConstants.MAGIC_NEW));
            count(6);
            writeNewEntry(cpioArchiveEntry);
        } else if (format == (short) 2) {
            this.out.write(ArchiveUtils.toAsciiBytes(CpioConstants.MAGIC_NEW_CRC));
            count(6);
            writeNewEntry(cpioArchiveEntry);
        } else if (format == (short) 4) {
            this.out.write(ArchiveUtils.toAsciiBytes(CpioConstants.MAGIC_OLD_ASCII));
            count(6);
            writeOldAsciiEntry(cpioArchiveEntry);
        } else if (format == (short) 8) {
            writeBinaryLong(29127, 2, true);
            writeOldBinaryEntry(cpioArchiveEntry, true);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unknown format ");
            stringBuilder.append(cpioArchiveEntry.getFormat());
            throw new IOException(stringBuilder.toString());
        }
    }

    private void writeNewEntry(CpioArchiveEntry cpioArchiveEntry) throws IOException {
        long inode = cpioArchiveEntry.getInode();
        long deviceMin = cpioArchiveEntry.getDeviceMin();
        if (CpioConstants.CPIO_TRAILER.equals(cpioArchiveEntry.getName())) {
            inode = 0;
            deviceMin = inode;
        } else if (inode == 0 && deviceMin == 0) {
            inode = this.nextArtificalDeviceAndInode;
            long j = inode & -1;
            this.nextArtificalDeviceAndInode = 1 + inode;
            deviceMin = -1 & (inode >> 32);
            inode = j;
        } else {
            this.nextArtificalDeviceAndInode = Math.max(this.nextArtificalDeviceAndInode, (4294967296L * deviceMin) + inode) + 1;
        }
        writeAsciiLong(inode, 8, 16);
        writeAsciiLong(cpioArchiveEntry.getMode(), 8, 16);
        writeAsciiLong(cpioArchiveEntry.getUID(), 8, 16);
        writeAsciiLong(cpioArchiveEntry.getGID(), 8, 16);
        writeAsciiLong(cpioArchiveEntry.getNumberOfLinks(), 8, 16);
        writeAsciiLong(cpioArchiveEntry.getTime(), 8, 16);
        writeAsciiLong(cpioArchiveEntry.getSize(), 8, 16);
        writeAsciiLong(cpioArchiveEntry.getDeviceMaj(), 8, 16);
        writeAsciiLong(deviceMin, 8, 16);
        writeAsciiLong(cpioArchiveEntry.getRemoteDeviceMaj(), 8, 16);
        writeAsciiLong(cpioArchiveEntry.getRemoteDeviceMin(), 8, 16);
        writeAsciiLong((long) (cpioArchiveEntry.getName().length() + 1), 8, 16);
        writeAsciiLong(cpioArchiveEntry.getChksum(), 8, 16);
        writeCString(cpioArchiveEntry.getName());
        pad(cpioArchiveEntry.getHeaderPadCount());
    }

    private void writeOldAsciiEntry(CpioArchiveEntry cpioArchiveEntry) throws IOException {
        long inode = cpioArchiveEntry.getInode();
        long device = cpioArchiveEntry.getDevice();
        if (CpioConstants.CPIO_TRAILER.equals(cpioArchiveEntry.getName())) {
            inode = 0;
            device = inode;
        } else if (inode == 0 && device == 0) {
            inode = this.nextArtificalDeviceAndInode;
            long j = inode & 262143;
            this.nextArtificalDeviceAndInode = 1 + inode;
            device = 262143 & (inode >> 18);
            inode = j;
        } else {
            this.nextArtificalDeviceAndInode = Math.max(this.nextArtificalDeviceAndInode, (PlaybackStateCompat.ACTION_SET_REPEAT_MODE * device) + inode) + 1;
        }
        writeAsciiLong(device, 6, 8);
        writeAsciiLong(inode, 6, 8);
        writeAsciiLong(cpioArchiveEntry.getMode(), 6, 8);
        writeAsciiLong(cpioArchiveEntry.getUID(), 6, 8);
        writeAsciiLong(cpioArchiveEntry.getGID(), 6, 8);
        writeAsciiLong(cpioArchiveEntry.getNumberOfLinks(), 6, 8);
        writeAsciiLong(cpioArchiveEntry.getRemoteDevice(), 6, 8);
        writeAsciiLong(cpioArchiveEntry.getTime(), 11, 8);
        writeAsciiLong((long) (cpioArchiveEntry.getName().length() + 1), 6, 8);
        writeAsciiLong(cpioArchiveEntry.getSize(), 11, 8);
        writeCString(cpioArchiveEntry.getName());
    }

    private void writeOldBinaryEntry(CpioArchiveEntry cpioArchiveEntry, boolean z) throws IOException {
        long inode = cpioArchiveEntry.getInode();
        long device = cpioArchiveEntry.getDevice();
        if (CpioConstants.CPIO_TRAILER.equals(cpioArchiveEntry.getName())) {
            inode = 0;
            device = inode;
        } else if (inode == 0 && device == 0) {
            inode = this.nextArtificalDeviceAndInode;
            long j = inode & WebSocketProtocol.PAYLOAD_SHORT_MAX;
            this.nextArtificalDeviceAndInode = 1 + inode;
            device = WebSocketProtocol.PAYLOAD_SHORT_MAX & (inode >> 16);
            inode = j;
        } else {
            this.nextArtificalDeviceAndInode = Math.max(this.nextArtificalDeviceAndInode, (65536 * device) + inode) + 1;
        }
        writeBinaryLong(device, 2, z);
        writeBinaryLong(inode, 2, z);
        writeBinaryLong(cpioArchiveEntry.getMode(), 2, z);
        writeBinaryLong(cpioArchiveEntry.getUID(), 2, z);
        writeBinaryLong(cpioArchiveEntry.getGID(), 2, z);
        writeBinaryLong(cpioArchiveEntry.getNumberOfLinks(), 2, z);
        writeBinaryLong(cpioArchiveEntry.getRemoteDevice(), 2, z);
        writeBinaryLong(cpioArchiveEntry.getTime(), 4, z);
        writeBinaryLong((long) (cpioArchiveEntry.getName().length() + 1), 2, z);
        writeBinaryLong(cpioArchiveEntry.getSize(), 4, z);
        writeCString(cpioArchiveEntry.getName());
        pad(cpioArchiveEntry.getHeaderPadCount());
    }

    public void closeArchiveEntry() throws IOException {
        if (this.finished) {
            throw new IOException("Stream has already been finished");
        }
        ensureOpen();
        CpioArchiveEntry cpioArchiveEntry = this.entry;
        if (cpioArchiveEntry == null) {
            throw new IOException("Trying to close non-existent entry");
        } else if (cpioArchiveEntry.getSize() == this.written) {
            pad(this.entry.getDataPadCount());
            if (this.entry.getFormat() == (short) 2) {
                if (this.crc != this.entry.getChksum()) {
                    throw new IOException("CRC Error");
                }
            }
            this.entry = null;
            this.crc = 0;
            this.written = 0;
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("invalid entry size (expected ");
            stringBuilder.append(this.entry.getSize());
            stringBuilder.append(" but got ");
            stringBuilder.append(this.written);
            stringBuilder.append(" bytes)");
            throw new IOException(stringBuilder.toString());
        }
    }

    public void write(byte[] bArr, int i, int i2) throws IOException {
        ensureOpen();
        if (i < 0 || i2 < 0 || i > bArr.length - i2) {
            throw new IndexOutOfBoundsException();
        } else if (i2 != 0) {
            CpioArchiveEntry cpioArchiveEntry = this.entry;
            if (cpioArchiveEntry != null) {
                long j = (long) i2;
                if (this.written + j <= cpioArchiveEntry.getSize()) {
                    this.out.write(bArr, i, i2);
                    this.written += j;
                    if (this.entry.getFormat() == 2) {
                        for (i = 0; i < i2; i++) {
                            this.crc += (long) (bArr[i] & 255);
                        }
                    }
                    count(i2);
                    return;
                }
                throw new IOException("attempt to write past end of STORED entry");
            }
            throw new IOException("no current CPIO entry");
        }
    }

    public void finish() throws IOException {
        ensureOpen();
        if (this.finished) {
            throw new IOException("This archive has already been finished");
        } else if (this.entry == null) {
            this.entry = new CpioArchiveEntry(this.entryFormat);
            this.entry.setName(CpioConstants.CPIO_TRAILER);
            this.entry.setNumberOfLinks(1);
            writeHeader(this.entry);
            closeArchiveEntry();
            long bytesWritten = getBytesWritten();
            int i = this.blockSize;
            int i2 = (int) (bytesWritten % ((long) i));
            if (i2 != 0) {
                pad(i - i2);
            }
            this.finished = true;
        } else {
            throw new IOException("This archive contains unclosed entries.");
        }
    }

    public void close() throws IOException {
        if (!this.finished) {
            finish();
        }
        if (!this.closed) {
            this.out.close();
            this.closed = true;
        }
    }

    private void pad(int i) throws IOException {
        if (i > 0) {
            this.out.write(new byte[i]);
            count(i);
        }
    }

    private void writeBinaryLong(long j, int i, boolean z) throws IOException {
        j = CpioUtil.long2byteArray(j, i, z);
        this.out.write(j);
        count(j.length);
    }

    private void writeAsciiLong(long j, int i, int i2) throws IOException {
        StringBuilder stringBuilder = new StringBuilder();
        if (i2 == 16) {
            stringBuilder.append(Long.toHexString(j));
        } else if (i2 == 8) {
            stringBuilder.append(Long.toOctalString(j));
        } else {
            stringBuilder.append(Long.toString(j));
        }
        if (stringBuilder.length() <= i) {
            j = (long) (i - stringBuilder.length());
            for (i2 = 0; ((long) i2) < j; i2++) {
                stringBuilder.insert(0, "0");
            }
            j = stringBuilder.toString();
        } else {
            j = stringBuilder.substring(stringBuilder.length() - i);
        }
        j = ArchiveUtils.toAsciiBytes(j);
        this.out.write(j);
        count(j.length);
    }

    private void writeCString(String str) throws IOException {
        str = this.encoding.encode(str);
        int limit = str.limit() - str.position();
        this.out.write(str.array(), str.arrayOffset(), limit);
        this.out.write(0);
        count(limit + 1);
    }

    public ArchiveEntry createArchiveEntry(File file, String str) throws IOException {
        if (!this.finished) {
            return new CpioArchiveEntry(file, str);
        }
        throw new IOException("Stream has already been finished");
    }
}
