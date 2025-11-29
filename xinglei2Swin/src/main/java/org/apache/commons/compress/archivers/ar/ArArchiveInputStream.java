package org.apache.commons.compress.archivers.ar;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.ArchiveInputStream;
import org.apache.commons.compress.utils.ArchiveUtils;
import org.apache.commons.compress.utils.IOUtils;

public class ArArchiveInputStream extends ArchiveInputStream {
    private static final String BSD_LONGNAME_PATTERN = "^#1/\\d+";
    static final String BSD_LONGNAME_PREFIX = "#1/";
    private static final int BSD_LONGNAME_PREFIX_LEN = 3;
    private static final String GNU_LONGNAME_PATTERN = "^/\\d+";
    private static final String GNU_STRING_TABLE_NAME = "//";
    private final byte[] FILE_MODE_BUF = new byte[8];
    private final byte[] ID_BUF = new byte[6];
    private final byte[] LAST_MODIFIED_BUF = new byte[12];
    private final byte[] LENGTH_BUF = new byte[10];
    private final byte[] NAME_BUF = new byte[16];
    private boolean closed;
    private ArArchiveEntry currentEntry = null;
    private long entryOffset = -1;
    private final InputStream input;
    private byte[] namebuffer = null;
    private long offset = 0;

    public ArArchiveInputStream(InputStream inputStream) {
        this.input = inputStream;
        this.closed = null;
    }

    public ArArchiveEntry getNextArEntry() throws IOException {
        byte[] bArr;
        StringBuilder stringBuilder;
        ArArchiveEntry arArchiveEntry = this.currentEntry;
        if (arArchiveEntry != null) {
            IOUtils.skip(this, (this.entryOffset + arArchiveEntry.getLength()) - this.offset);
            this.currentEntry = null;
        }
        if (this.offset == 0) {
            byte[] toAsciiBytes = ArchiveUtils.toAsciiBytes(ArArchiveEntry.HEADER);
            bArr = new byte[toAsciiBytes.length];
            if (IOUtils.readFully(this, bArr) == toAsciiBytes.length) {
                int i = 0;
                while (i < toAsciiBytes.length) {
                    if (toAsciiBytes[i] == bArr[i]) {
                        i++;
                    } else {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("invalid header ");
                        stringBuilder.append(ArchiveUtils.toAsciiString(bArr));
                        throw new IOException(stringBuilder.toString());
                    }
                }
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append("failed to read header. Occured at byte: ");
            stringBuilder.append(getBytesRead());
            throw new IOException(stringBuilder.toString());
        }
        if ((this.offset % 2 != 0 && read() < 0) || this.input.available() == 0) {
            return null;
        }
        IOUtils.readFully(this, this.NAME_BUF);
        IOUtils.readFully(this, this.LAST_MODIFIED_BUF);
        IOUtils.readFully(this, this.ID_BUF);
        int asInt = asInt(this.ID_BUF, true);
        IOUtils.readFully(this, this.ID_BUF);
        IOUtils.readFully(this, this.FILE_MODE_BUF);
        IOUtils.readFully(this, this.LENGTH_BUF);
        byte[] toAsciiBytes2 = ArchiveUtils.toAsciiBytes(ArArchiveEntry.TRAILER);
        bArr = new byte[toAsciiBytes2.length];
        if (IOUtils.readFully(this, bArr) == toAsciiBytes2.length) {
            int i2 = 0;
            while (i2 < toAsciiBytes2.length) {
                if (toAsciiBytes2[i2] == bArr[i2]) {
                    i2++;
                } else {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("invalid entry trailer. not read the content? Occured at byte: ");
                    stringBuilder.append(getBytesRead());
                    throw new IOException(stringBuilder.toString());
                }
            }
            this.entryOffset = this.offset;
            String trim = ArchiveUtils.toAsciiString(this.NAME_BUF).trim();
            if (isGNUStringTable(trim)) {
                this.currentEntry = readGNUStringTable(this.LENGTH_BUF);
                return getNextArEntry();
            }
            String substring;
            long length;
            String str;
            long asLong = asLong(this.LENGTH_BUF);
            if (trim.endsWith("/")) {
                substring = trim.substring(0, trim.length() - 1);
            } else if (isGNULongName(trim)) {
                substring = getExtendedName(Integer.parseInt(trim.substring(1)));
            } else if (isBSDLongName(trim)) {
                substring = getBSDLongName(trim);
                length = (long) substring.length();
                asLong -= length;
                this.entryOffset += length;
            } else {
                length = asLong;
                str = trim;
                this.currentEntry = new ArArchiveEntry(str, length, asInt, asInt(this.ID_BUF, true), asInt(this.FILE_MODE_BUF, 8), asLong(this.LAST_MODIFIED_BUF));
                return this.currentEntry;
            }
            length = asLong;
            str = substring;
            this.currentEntry = new ArArchiveEntry(str, length, asInt, asInt(this.ID_BUF, true), asInt(this.FILE_MODE_BUF, 8), asLong(this.LAST_MODIFIED_BUF));
            return this.currentEntry;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("failed to read entry trailer. Occured at byte: ");
        stringBuilder.append(getBytesRead());
        throw new IOException(stringBuilder.toString());
    }

    private String getExtendedName(int i) throws IOException {
        if (this.namebuffer != null) {
            byte[] bArr;
            int i2 = i;
            while (true) {
                bArr = this.namebuffer;
                if (i2 >= bArr.length) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Failed to read entry: ");
                    stringBuilder.append(i);
                    throw new IOException(stringBuilder.toString());
                } else if (bArr[i2] == (byte) 10) {
                    break;
                } else {
                    i2++;
                }
            }
            if (bArr[i2 - 1] == (byte) 47) {
                i2--;
            }
            return ArchiveUtils.toAsciiString(this.namebuffer, i, i2 - i);
        }
        throw new IOException("Cannot process GNU long filename as no // record was found");
    }

    private long asLong(byte[] bArr) {
        return Long.parseLong(ArchiveUtils.toAsciiString(bArr).trim());
    }

    private int asInt(byte[] bArr) {
        return asInt(bArr, 10, false);
    }

    private int asInt(byte[] bArr, boolean z) {
        return asInt(bArr, 10, z);
    }

    private int asInt(byte[] bArr, int i) {
        return asInt(bArr, i, false);
    }

    private int asInt(byte[] bArr, int i, boolean z) {
        bArr = ArchiveUtils.toAsciiString(bArr).trim();
        if (bArr.length() == 0 && z) {
            return null;
        }
        return Integer.parseInt(bArr, i);
    }

    public ArchiveEntry getNextEntry() throws IOException {
        return getNextArEntry();
    }

    public void close() throws IOException {
        if (!this.closed) {
            this.closed = true;
            this.input.close();
        }
        this.currentEntry = null;
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        ArArchiveEntry arArchiveEntry = this.currentEntry;
        if (arArchiveEntry != null) {
            long length = this.entryOffset + arArchiveEntry.getLength();
            if (i2 > 0) {
                long j = this.offset;
                if (length > j) {
                    i2 = (int) Math.min((long) i2, length - j);
                }
            }
            return -1;
        }
        int read = this.input.read(bArr, i, i2);
        count(read);
        this.offset += read > 0 ? (long) read : 0;
        return read;
    }

    public static boolean matches(byte[] bArr, int i) {
        return i >= 8 && bArr[0] == 33 && bArr[1] == (byte) 60 && bArr[2] == (byte) 97 && bArr[3] == (byte) 114 && bArr[4] == (byte) 99 && bArr[5] == (byte) 104 && bArr[6] == (byte) 62 && bArr[7] == 10;
    }

    private static boolean isBSDLongName(String str) {
        return (str == null || str.matches(BSD_LONGNAME_PATTERN) == null) ? null : true;
    }

    private String getBSDLongName(String str) throws IOException {
        str = Integer.parseInt(str.substring(BSD_LONGNAME_PREFIX_LEN));
        byte[] bArr = new byte[str];
        int readFully = IOUtils.readFully(this.input, bArr);
        count(readFully);
        if (readFully == str) {
            return ArchiveUtils.toAsciiString(bArr);
        }
        throw new EOFException();
    }

    private static boolean isGNUStringTable(String str) {
        return GNU_STRING_TABLE_NAME.equals(str);
    }

    private ArArchiveEntry readGNUStringTable(byte[] bArr) throws IOException {
        bArr = asInt(bArr);
        this.namebuffer = new byte[bArr];
        int readFully = IOUtils.readFully(this, this.namebuffer, 0, bArr);
        if (readFully == bArr) {
            return new ArArchiveEntry(GNU_STRING_TABLE_NAME, (long) bArr);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Failed to read complete // record: expected=");
        stringBuilder.append(bArr);
        stringBuilder.append(" read=");
        stringBuilder.append(readFully);
        throw new IOException(stringBuilder.toString());
    }

    private boolean isGNULongName(String str) {
        return (str == null || str.matches(GNU_LONGNAME_PATTERN) == null) ? null : true;
    }
}
