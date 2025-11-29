package org.apache.commons.compress.archivers.ar;

import com.slzhibo.library.utils.ConstantUtils;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.ArchiveOutputStream;
import org.apache.commons.compress.utils.ArchiveUtils;

public class ArArchiveOutputStream extends ArchiveOutputStream {
    public static final int LONGFILE_BSD = 1;
    public static final int LONGFILE_ERROR = 0;
    private long entryOffset = 0;
    private boolean finished = false;
    private boolean haveUnclosedEntry = false;
    private int longFileMode = 0;
    private final OutputStream out;
    private ArArchiveEntry prevEntry;

    public ArArchiveOutputStream(OutputStream outputStream) {
        this.out = outputStream;
    }

    public void setLongFileMode(int i) {
        this.longFileMode = i;
    }

    private long writeArchiveHeader() throws IOException {
        byte[] toAsciiBytes = ArchiveUtils.toAsciiBytes(ArArchiveEntry.HEADER);
        this.out.write(toAsciiBytes);
        return (long) toAsciiBytes.length;
    }

    public void closeArchiveEntry() throws IOException {
        if (this.finished) {
            throw new IOException("Stream has already been finished");
        } else if (this.prevEntry == null || !this.haveUnclosedEntry) {
            throw new IOException("No current entry to close");
        } else {
            if (this.entryOffset % 2 != 0) {
                this.out.write(10);
            }
            this.haveUnclosedEntry = false;
        }
    }

    public void putArchiveEntry(ArchiveEntry archiveEntry) throws IOException {
        if (this.finished) {
            throw new IOException("Stream has already been finished");
        }
        ArArchiveEntry arArchiveEntry = (ArArchiveEntry) archiveEntry;
        ArArchiveEntry arArchiveEntry2 = this.prevEntry;
        if (arArchiveEntry2 == null) {
            writeArchiveHeader();
        } else if (arArchiveEntry2.getLength() != this.entryOffset) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("length does not match entry (");
            stringBuilder.append(this.prevEntry.getLength());
            stringBuilder.append(" != ");
            stringBuilder.append(this.entryOffset);
            throw new IOException(stringBuilder.toString());
        } else if (this.haveUnclosedEntry) {
            closeArchiveEntry();
        }
        this.prevEntry = arArchiveEntry;
        writeEntryHeader(arArchiveEntry);
        this.entryOffset = 0;
        this.haveUnclosedEntry = true;
    }

    private long fill(long j, long j2, char c) throws IOException {
        j = j2 - j;
        if (j > 0) {
            for (int i = 0; ((long) i) < j; i++) {
                write(c);
            }
        }
        return j2;
    }

    private long write(String str) throws IOException {
        str = str.getBytes("ascii");
        write(str);
        return (long) str.length;
    }

    private long writeEntryHeader(ArArchiveEntry arArchiveEntry) throws IOException {
        long write;
        Object obj;
        String name = arArchiveEntry.getName();
        if (this.longFileMode == 0) {
            if (name.length() > 16) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("filename too long, > 16 chars: ");
                stringBuilder.append(name);
                throw new IOException(stringBuilder.toString());
            }
        }
        int i = 0;
        if (1 != this.longFileMode || (name.length() <= 16 && name.indexOf(ConstantUtils.PLACEHOLDER_STR_ONE) <= -1)) {
            write = 0 + write(name);
            obj = null;
        } else {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("#1/");
            stringBuilder2.append(String.valueOf(name.length()));
            write = 0 + write(stringBuilder2.toString());
            obj = 1;
        }
        long fill = fill(write, 16, ' ');
        StringBuilder stringBuilder3 = new StringBuilder();
        String str = "";
        stringBuilder3.append(str);
        stringBuilder3.append(arArchiveEntry.getLastModified());
        String stringBuilder4 = stringBuilder3.toString();
        if (stringBuilder4.length() <= 12) {
            fill = fill(write(stringBuilder4) + fill, 28, ' ');
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(str);
            stringBuilder3.append(arArchiveEntry.getUserId());
            stringBuilder4 = stringBuilder3.toString();
            if (stringBuilder4.length() <= 6) {
                fill = fill(write(stringBuilder4) + fill, 34, ' ');
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append(str);
                stringBuilder3.append(arArchiveEntry.getGroupId());
                stringBuilder4 = stringBuilder3.toString();
                if (stringBuilder4.length() <= 6) {
                    fill = fill(write(stringBuilder4) + fill, 40, ' ');
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(str);
                    stringBuilder3.append(Integer.toString(arArchiveEntry.getMode(), 8));
                    stringBuilder4 = stringBuilder3.toString();
                    if (stringBuilder4.length() <= 8) {
                        fill = fill(write(stringBuilder4) + fill, 48, ' ');
                        long length = arArchiveEntry.getLength();
                        if (obj != null) {
                            i = name.length();
                        }
                        stringBuilder4 = String.valueOf(length + ((long) i));
                        if (stringBuilder4.length() <= 10) {
                            fill = fill(write(stringBuilder4) + fill, 58, ' ') + write(ArArchiveEntry.TRAILER);
                            return obj != null ? fill + write(name) : fill;
                        } else {
                            throw new IOException("size too long");
                        }
                    }
                    throw new IOException("filemode too long");
                }
                throw new IOException("groupid too long");
            }
            throw new IOException("userid too long");
        }
        throw new IOException("modified too long");
    }

    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.out.write(bArr, i, i2);
        count(i2);
        this.entryOffset += (long) i2;
    }

    public void close() throws IOException {
        if (!this.finished) {
            finish();
        }
        this.out.close();
        this.prevEntry = null;
    }

    public ArchiveEntry createArchiveEntry(File file, String str) throws IOException {
        if (!this.finished) {
            return new ArArchiveEntry(file, str);
        }
        throw new IOException("Stream has already been finished");
    }

    public void finish() throws IOException {
        if (this.haveUnclosedEntry) {
            throw new IOException("This archive contains unclosed entries.");
        } else if (this.finished) {
            throw new IOException("This archive has already been finished");
        } else {
            this.finished = true;
        }
    }
}
