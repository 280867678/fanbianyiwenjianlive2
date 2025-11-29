package com.seven.movie.hotfix.tk.ziputil;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.zip.CRC32;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;

public class AlignedZipOutputStream extends DeflaterOutputStream {
    private static final long CENSIG = 33639248;
    public static final int DEFLATED = 8;
    private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
    private static final long ENDSIG = 101010256;
    private static final int EXTHDR = 16;
    private static final long EXTSIG = 134695760;
    private static final int GPBF_DATA_DESCRIPTOR_FLAG = 8;
    private static final int GPBF_UTF8_FLAG = 2048;
    private static final int LOCHDR = 30;
    private static final long LOCSIG = 67324752;
    private static final int MOD_DATE_CONST = 33;
    private static final byte[] ONE_ELEM_BYTE_ARRAY = new byte[]{(byte) 0};
    public static final int STORED = 0;
    private static final int TIME_CONST = 0;
    private static final int ZIPLocalHeaderVersionNeeded = 20;
    private final int alignBytes;
    private ByteArrayOutputStream cDir;
    private boolean closed;
    private byte[] commentBytes;
    private int compressionLevel;
    private final CRC32 crc;
    private long crcDataSize;
    private ZipEntry currentEntry;
    private int defaultCompressionMethod;
    private final HashSet<String> entries;
    private boolean finished;
    private byte[] nameBytes;
    private int nameLength;
    private int offset;
    private int padding;

    public AlignedZipOutputStream(OutputStream outputStream) {
        this(outputStream, 4);
    }

    public AlignedZipOutputStream(OutputStream outputStream, int i) {
        super(outputStream, new Deflater(-1, true));
        this.commentBytes = EMPTY_BYTE_ARRAY;
        this.entries = new HashSet();
        this.defaultCompressionMethod = 8;
        this.compressionLevel = -1;
        this.cDir = new ByteArrayOutputStream();
        this.crc = new CRC32();
        this.crcDataSize = 0;
        this.offset = 0;
        this.finished = false;
        this.closed = false;
        this.padding = 0;
        this.alignBytes = i;
    }

    public void close() throws IOException {
        if (!this.closed) {
            finish();
            this.def.end();
            this.out.close();
            this.out = null;
            this.closed = true;
        }
    }

    public void closeEntry() throws IOException {
        checkOpen();
        ZipEntry zipEntry = this.currentEntry;
        if (zipEntry != null) {
            int writeLong;
            if (zipEntry.getMethod() == 8) {
                super.finish();
            }
            if (this.currentEntry.getMethod() == 0) {
                if (this.crc.getValue() != this.currentEntry.getCrc()) {
                    throw new ZipException("CRC mismatch");
                } else if (this.currentEntry.getSize() != this.crcDataSize) {
                    throw new ZipException("Size mismatch");
                }
            }
            int i = 30;
            if (this.currentEntry.getMethod() != 0) {
                i = 46;
                writeLong(this.out, 134695760);
                this.currentEntry.setCrc(this.crc.getValue());
                writeLong(this.out, this.currentEntry.getCrc());
                this.currentEntry.setCompressedSize((long) this.def.getTotalOut());
                writeLong(this.out, this.currentEntry.getCompressedSize());
                this.currentEntry.setSize((long) this.def.getTotalIn());
                writeLong(this.out, this.currentEntry.getSize());
            }
            int i2 = (this.currentEntry.getMethod() == 0 ? 0 : 8) | 2048;
            writeLong(this.cDir, 33639248);
            writeShort(this.cDir, 20);
            writeShort(this.cDir, 20);
            writeShort(this.cDir, i2);
            writeShort(this.cDir, this.currentEntry.getMethod());
            writeShort(this.cDir, 0);
            writeShort(this.cDir, 33);
            writeLong(this.cDir, this.crc.getValue());
            if (this.currentEntry.getMethod() == 8) {
                writeLong = (int) (((long) i) + writeLong(this.cDir, (long) this.def.getTotalOut()));
                writeLong(this.cDir, (long) this.def.getTotalIn());
            } else {
                writeLong = (int) (((long) i) + writeLong(this.cDir, this.crcDataSize));
                writeLong(this.cDir, this.crcDataSize);
            }
            writeLong += writeShort(this.cDir, this.nameLength);
            if (this.currentEntry.getExtra() != null) {
                writeLong += writeShort(this.cDir, this.currentEntry.getExtra().length);
            } else {
                writeShort(this.cDir, 0);
            }
            String comment = this.currentEntry.getComment();
            byte[] bArr = EMPTY_BYTE_ARRAY;
            if (comment != null) {
                bArr = comment.getBytes(Charset.forName("UTF-8"));
            }
            writeShort(this.cDir, bArr.length);
            writeShort(this.cDir, 0);
            writeShort(this.cDir, 0);
            writeLong(this.cDir, 0);
            writeLong(this.cDir, (long) this.offset);
            this.cDir.write(this.nameBytes);
            this.nameBytes = null;
            if (this.currentEntry.getExtra() != null) {
                this.cDir.write(this.currentEntry.getExtra());
            }
            this.offset += writeLong + this.padding;
            this.padding = 0;
            if (bArr.length > 0) {
                this.cDir.write(bArr);
            }
            this.currentEntry = null;
            this.crc.reset();
            this.crcDataSize = 0;
            this.def.reset();
        }
    }

    public void finish() throws IOException {
        checkOpen();
        if (!this.finished) {
            if (this.entries.isEmpty()) {
                throw new ZipException("No entries");
            }
            if (this.currentEntry != null) {
                closeEntry();
            }
            int size = this.cDir.size();
            writeLong(this.cDir, 101010256);
            writeShort(this.cDir, 0);
            writeShort(this.cDir, 0);
            writeShort(this.cDir, this.entries.size());
            writeShort(this.cDir, this.entries.size());
            writeLong(this.cDir, (long) size);
            writeLong(this.cDir, (long) (this.offset + this.padding));
            writeShort(this.cDir, this.commentBytes.length);
            byte[] bArr = this.commentBytes;
            if (bArr.length > 0) {
                this.cDir.write(bArr);
            }
            this.cDir.writeTo(this.out);
            this.cDir = null;
            this.finished = true;
        }
    }

    private int getPaddingByteCount(ZipEntry zipEntry, int i) {
        if (zipEntry.getMethod() == null) {
            zipEntry = this.alignBytes;
            if (zipEntry != null) {
                return (zipEntry - (i % zipEntry)) % zipEntry;
            }
        }
        return null;
    }

    private void makePaddingToStream(OutputStream outputStream, int i) throws IOException {
        if (i > 0) {
            while (true) {
                int i2 = i - 1;
                if (i > 0) {
                    outputStream.write(0);
                    i = i2;
                } else {
                    return;
                }
            }
        }
    }

    public void putNextEntry(ZipEntry zipEntry) throws IOException {
        if (this.currentEntry != null) {
            closeEntry();
        }
        int method = zipEntry.getMethod();
        if (method == -1) {
            method = this.defaultCompressionMethod;
        }
        if (method == 0) {
            if (zipEntry.getCompressedSize() == -1) {
                zipEntry.setCompressedSize(zipEntry.getSize());
            } else if (zipEntry.getSize() == -1) {
                zipEntry.setSize(zipEntry.getCompressedSize());
            }
            if (zipEntry.getCrc() == -1) {
                throw new ZipException("STORED entry missing CRC");
            } else if (zipEntry.getSize() == -1) {
                throw new ZipException("STORED entry missing size");
            } else if (zipEntry.getSize() != zipEntry.getCompressedSize()) {
                throw new ZipException("STORED entry size/compressed size mismatch");
            }
        }
        checkOpen();
        if (this.entries.contains(zipEntry.getName())) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Entry already exists: ");
            stringBuilder.append(zipEntry.getName());
            throw new ZipException(stringBuilder.toString());
        } else if (this.entries.size() != 65535) {
            this.nameBytes = zipEntry.getName().getBytes(Charset.forName("UTF-8"));
            this.nameLength = this.nameBytes.length;
            if (this.nameLength <= 65535) {
                this.def.setLevel(this.compressionLevel);
                zipEntry.setMethod(method);
                this.currentEntry = zipEntry;
                this.entries.add(this.currentEntry.getName());
                zipEntry = null;
                int i = (method == 0 ? 0 : 8) | 2048;
                writeLong(this.out, 67324752);
                writeShort(this.out, 20);
                writeShort(this.out, i);
                writeShort(this.out, method);
                if (this.currentEntry.getTime() == -1) {
                    this.currentEntry.setTime(System.currentTimeMillis());
                }
                writeShort(this.out, 0);
                writeShort(this.out, 33);
                if (method == 0) {
                    writeLong(this.out, this.currentEntry.getCrc());
                    writeLong(this.out, this.currentEntry.getSize());
                    writeLong(this.out, this.currentEntry.getSize());
                } else {
                    writeLong(this.out, 0);
                    writeLong(this.out, 0);
                    writeLong(this.out, 0);
                }
                writeShort(this.out, this.nameLength);
                method = (this.offset + 30) + this.nameLength;
                if (this.currentEntry.getExtra() != null) {
                    zipEntry = this.currentEntry.getExtra().length;
                }
                this.padding = getPaddingByteCount(this.currentEntry, method + zipEntry);
                if (this.currentEntry.getExtra() != null) {
                    writeShort(this.out, this.currentEntry.getExtra().length + this.padding);
                } else {
                    writeShort(this.out, this.padding);
                }
                this.out.write(this.nameBytes);
                if (this.currentEntry.getExtra() != null) {
                    this.out.write(this.currentEntry.getExtra());
                }
                makePaddingToStream(this.out, this.padding);
                return;
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Name too long: ");
            stringBuilder2.append(this.nameLength);
            stringBuilder2.append(" UTF-8 bytes");
            throw new IllegalArgumentException(stringBuilder2.toString());
        } else {
            throw new ZipException("Too many entries for the zip file format's 16-bit entry count");
        }
    }

    public void setComment(String str) {
        if (str == null) {
            this.commentBytes = null;
            return;
        }
        str = str.getBytes(Charset.forName("UTF-8"));
        if (str.length <= 65535) {
            this.commentBytes = str;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Comment too long: ");
        stringBuilder.append(str.length);
        stringBuilder.append(" bytes");
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public void setLevel(int i) {
        if (i < -1 || i > 9) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Bad level: ");
            stringBuilder.append(i);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        this.compressionLevel = i;
    }

    public void setMethod(int i) {
        if (i != 0) {
            if (i != 8) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Bad method: ");
                stringBuilder.append(i);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        this.defaultCompressionMethod = i;
    }

    private long writeLong(OutputStream outputStream, long j) throws IOException {
        outputStream.write((int) (255 & j));
        outputStream.write(((int) (j >> 8)) & 255);
        outputStream.write(((int) (j >> 16)) & 255);
        outputStream.write(((int) (j >> 24)) & 255);
        return j;
    }

    private int writeShort(OutputStream outputStream, int i) throws IOException {
        if (i <= 65535) {
            outputStream.write(i & 255);
            outputStream.write((i >> 8) & 255);
            return i;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("value ");
        stringBuilder.append(i);
        stringBuilder.append(" is too large for type 'short'.");
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public void write(int i) throws IOException {
        byte[] bArr = ONE_ELEM_BYTE_ARRAY;
        bArr[0] = (byte) (i & 255);
        write(bArr, 0, 1);
    }

    public void write(byte[] bArr, int i, int i2) throws IOException {
        checkOffsetAndCount(bArr.length, i, i2);
        ZipEntry zipEntry = this.currentEntry;
        if (zipEntry != null) {
            if (zipEntry.getMethod() == 0) {
                this.out.write(bArr, i, i2);
            } else {
                super.write(bArr, i, i2);
            }
            this.crc.update(bArr, i, i2);
            this.crcDataSize += (long) i2;
            return;
        }
        throw new ZipException("No active entry");
    }

    private void checkOffsetAndCount(int i, int i2, int i3) {
        if ((i2 | i3) < 0 || i2 > i || i - i2 < i3) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("length=");
            stringBuilder.append(i);
            stringBuilder.append("; regionStart=");
            stringBuilder.append(i2);
            stringBuilder.append("; regionLength=");
            stringBuilder.append(i3);
            throw new ArrayIndexOutOfBoundsException(stringBuilder.toString());
        }
    }

    private void checkOpen() throws IOException {
        if (this.closed) {
            throw new IOException("Stream is closed");
        }
    }
}
