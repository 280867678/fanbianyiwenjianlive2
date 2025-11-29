package org.apache.commons.compress.archivers.tar;

import com.seven.movie.common.utils.IOUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.ArchiveOutputStream;
import org.apache.commons.compress.archivers.zip.ZipEncoding;
import org.apache.commons.compress.archivers.zip.ZipEncodingHelper;
import org.apache.commons.compress.utils.CountingOutputStream;

public class TarArchiveOutputStream extends ArchiveOutputStream {
    private static final ZipEncoding ASCII = ZipEncodingHelper.getZipEncoding("ASCII");
    public static final int BIGNUMBER_ERROR = 0;
    public static final int BIGNUMBER_POSIX = 2;
    public static final int BIGNUMBER_STAR = 1;
    public static final int LONGFILE_ERROR = 0;
    public static final int LONGFILE_GNU = 2;
    public static final int LONGFILE_POSIX = 3;
    public static final int LONGFILE_TRUNCATE = 1;
    private boolean addPaxHeadersForNonAsciiNames;
    private final byte[] assemBuf;
    private int assemLen;
    private int bigNumberMode;
    private boolean closed;
    private long currBytes;
    private String currName;
    private long currSize;
    private final ZipEncoding encoding;
    private boolean finished;
    private boolean haveUnclosedEntry;
    private int longFileMode;
    private final OutputStream out;
    private final byte[] recordBuf;
    private final int recordSize;
    private final int recordsPerBlock;
    private int recordsWritten;

    private boolean shouldBeReplaced(char c) {
        if (!(c == '\u0000' || c == IOUtils.DIR_SEPARATOR_UNIX)) {
            if (c != IOUtils.DIR_SEPARATOR_WINDOWS) {
                return false;
            }
        }
        return true;
    }

    public TarArchiveOutputStream(OutputStream outputStream) {
        this(outputStream, (int) TarConstants.DEFAULT_BLKSIZE, 512);
    }

    public TarArchiveOutputStream(OutputStream outputStream, String str) {
        this(outputStream, TarConstants.DEFAULT_BLKSIZE, 512, str);
    }

    public TarArchiveOutputStream(OutputStream outputStream, int i) {
        this(outputStream, i, 512);
    }

    public TarArchiveOutputStream(OutputStream outputStream, int i, String str) {
        this(outputStream, i, 512, str);
    }

    public TarArchiveOutputStream(OutputStream outputStream, int i, int i2) {
        this(outputStream, i, i2, null);
    }

    public TarArchiveOutputStream(OutputStream outputStream, int i, int i2, String str) {
        this.longFileMode = 0;
        this.bigNumberMode = 0;
        this.closed = false;
        this.haveUnclosedEntry = false;
        this.finished = false;
        this.addPaxHeadersForNonAsciiNames = false;
        this.out = new CountingOutputStream(outputStream);
        this.encoding = ZipEncodingHelper.getZipEncoding(str);
        this.assemLen = 0;
        this.assemBuf = new byte[i2];
        this.recordBuf = new byte[i2];
        this.recordSize = i2;
        this.recordsPerBlock = i / i2;
    }

    public void setLongFileMode(int i) {
        this.longFileMode = i;
    }

    public void setBigNumberMode(int i) {
        this.bigNumberMode = i;
    }

    public void setAddPaxHeadersForNonAsciiNames(boolean z) {
        this.addPaxHeadersForNonAsciiNames = z;
    }

    @Deprecated
    public int getCount() {
        return (int) getBytesWritten();
    }

    public long getBytesWritten() {
        return ((CountingOutputStream) this.out).getBytesWritten();
    }

    public void finish() throws IOException {
        if (this.finished) {
            throw new IOException("This archive has already been finished");
        } else if (this.haveUnclosedEntry) {
            throw new IOException("This archives contains unclosed entries.");
        } else {
            writeEOFRecord();
            writeEOFRecord();
            padAsNeeded();
            this.out.flush();
            this.finished = true;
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

    public int getRecordSize() {
        return this.recordSize;
    }

    public void putArchiveEntry(ArchiveEntry archiveEntry) throws IOException {
        if (this.finished) {
            throw new IOException("Stream has already been finished");
        }
        Object obj;
        int i;
        byte[] bArr;
        ZipEncoding zipEncoding;
        TarArchiveEntry tarArchiveEntry = (TarArchiveEntry) archiveEntry;
        Map hashMap = new HashMap();
        String name = tarArchiveEntry.getName();
        boolean handleLongName = handleLongName(name, hashMap, "path", TarConstants.LF_GNUTYPE_LONGNAME, "file name");
        String linkName = tarArchiveEntry.getLinkName();
        boolean z = false;
        if (linkName != null && linkName.length() > 0) {
            if (handleLongName(linkName, hashMap, "linkpath", TarConstants.LF_GNUTYPE_LONGLINK, "link name")) {
                obj = 1;
                i = this.bigNumberMode;
                if (i == 2) {
                    addPaxHeadersForBigNumbers(hashMap, tarArchiveEntry);
                } else if (i != 1) {
                    failForBigNumbers(tarArchiveEntry);
                }
                if (!(!this.addPaxHeadersForNonAsciiNames || handleLongName || ASCII.canEncode(name))) {
                    hashMap.put("path", name);
                }
                if (this.addPaxHeadersForNonAsciiNames && r0 == null && ((tarArchiveEntry.isLink() || tarArchiveEntry.isSymbolicLink()) && !ASCII.canEncode(linkName))) {
                    hashMap.put("linkpath", linkName);
                }
                if (hashMap.size() > 0) {
                    writePaxHeaders(name, hashMap);
                }
                bArr = this.recordBuf;
                zipEncoding = this.encoding;
                if (this.bigNumberMode == 1) {
                    z = true;
                }
                tarArchiveEntry.writeEntryHeader(bArr, zipEncoding, z);
                writeRecord(this.recordBuf);
                this.currBytes = 0;
                if (tarArchiveEntry.isDirectory()) {
                    this.currSize = tarArchiveEntry.getSize();
                } else {
                    this.currSize = 0;
                }
                this.currName = name;
                this.haveUnclosedEntry = true;
            }
        }
        obj = null;
        i = this.bigNumberMode;
        if (i == 2) {
            addPaxHeadersForBigNumbers(hashMap, tarArchiveEntry);
        } else if (i != 1) {
            failForBigNumbers(tarArchiveEntry);
        }
        hashMap.put("path", name);
        hashMap.put("linkpath", linkName);
        if (hashMap.size() > 0) {
            writePaxHeaders(name, hashMap);
        }
        bArr = this.recordBuf;
        zipEncoding = this.encoding;
        if (this.bigNumberMode == 1) {
            z = true;
        }
        tarArchiveEntry.writeEntryHeader(bArr, zipEncoding, z);
        writeRecord(this.recordBuf);
        this.currBytes = 0;
        if (tarArchiveEntry.isDirectory()) {
            this.currSize = tarArchiveEntry.getSize();
        } else {
            this.currSize = 0;
        }
        this.currName = name;
        this.haveUnclosedEntry = true;
    }

    public void closeArchiveEntry() throws IOException {
        if (this.finished) {
            throw new IOException("Stream has already been finished");
        } else if (this.haveUnclosedEntry) {
            int i = this.assemLen;
            if (i > 0) {
                byte[] bArr;
                while (true) {
                    bArr = this.assemBuf;
                    if (i >= bArr.length) {
                        break;
                    }
                    bArr[i] = (byte) 0;
                    i++;
                }
                writeRecord(bArr);
                this.currBytes += (long) this.assemLen;
                this.assemLen = 0;
            }
            if (this.currBytes >= this.currSize) {
                this.haveUnclosedEntry = false;
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("entry '");
            stringBuilder.append(this.currName);
            stringBuilder.append("' closed at '");
            stringBuilder.append(this.currBytes);
            stringBuilder.append("' before the '");
            stringBuilder.append(this.currSize);
            stringBuilder.append("' bytes specified in the header were written");
            throw new IOException(stringBuilder.toString());
        } else {
            throw new IOException("No current entry to close");
        }
    }

    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (!this.haveUnclosedEntry) {
            throw new IllegalStateException("No current tar entry");
        } else if (this.currBytes + ((long) i2) <= this.currSize) {
            int i3 = this.assemLen;
            if (i3 > 0) {
                int i4 = i3 + i2;
                Object obj = this.recordBuf;
                if (i4 >= obj.length) {
                    i4 = obj.length - i3;
                    System.arraycopy(this.assemBuf, 0, obj, 0, i3);
                    System.arraycopy(bArr, i, this.recordBuf, this.assemLen, i4);
                    writeRecord(this.recordBuf);
                    this.currBytes += (long) this.recordBuf.length;
                    i += i4;
                    i2 -= i4;
                    this.assemLen = 0;
                } else {
                    System.arraycopy(bArr, i, this.assemBuf, i3, i2);
                    i += i2;
                    this.assemLen += i2;
                    i2 = 0;
                }
            }
            while (i2 > 0) {
                if (i2 < this.recordBuf.length) {
                    System.arraycopy(bArr, i, this.assemBuf, this.assemLen, i2);
                    this.assemLen += i2;
                    return;
                }
                writeRecord(bArr, i);
                i3 = this.recordBuf.length;
                this.currBytes += (long) i3;
                i2 -= i3;
                i += i3;
            }
        } else {
            i = new StringBuilder();
            i.append("request to write '");
            i.append(i2);
            i.append("' bytes exceeds size in header of '");
            i.append(this.currSize);
            i.append("' bytes for entry '");
            i.append(this.currName);
            i.append("'");
            throw new IOException(i.toString());
        }
    }

    void writePaxHeaders(String str, Map<String, String> map) throws IOException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("./PaxHeaders.X/");
        stringBuilder.append(stripTo7Bits(str));
        str = stringBuilder.toString();
        if (str.length() >= 100) {
            str = str.substring(0, 99);
        }
        ArchiveEntry tarArchiveEntry = new TarArchiveEntry(str, (byte) 120);
        str = new StringWriter();
        map = map.entrySet().iterator();
        while (true) {
            String str2 = "UTF-8";
            if (map.hasNext()) {
                Entry entry = (Entry) map.next();
                String str3 = (String) entry.getKey();
                String str4 = (String) entry.getValue();
                int length = ((str3.length() + str4.length()) + 3) + 2;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(length);
                String str5 = ConstantUtils.PLACEHOLDER_STR_ONE;
                stringBuilder2.append(str5);
                stringBuilder2.append(str3);
                String str6 = "=";
                stringBuilder2.append(str6);
                stringBuilder2.append(str4);
                String str7 = IOUtils.LINE_SEPARATOR_UNIX;
                stringBuilder2.append(str7);
                String stringBuilder3 = stringBuilder2.toString();
                int length2 = stringBuilder3.getBytes(str2).length;
                while (length != length2) {
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append(length2);
                    stringBuilder4.append(str5);
                    stringBuilder4.append(str3);
                    stringBuilder4.append(str6);
                    stringBuilder4.append(str4);
                    stringBuilder4.append(str7);
                    stringBuilder3 = stringBuilder4.toString();
                    int i = length2;
                    length2 = stringBuilder3.getBytes(str2).length;
                    length = i;
                }
                str.write(stringBuilder3);
            } else {
                str = str.toString().getBytes(str2);
                tarArchiveEntry.setSize((long) str.length);
                putArchiveEntry(tarArchiveEntry);
                write(str);
                closeArchiveEntry();
                return;
            }
        }
    }

    private String stripTo7Bits(String str) {
        int length = str.length();
        StringBuilder stringBuilder = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            char charAt = (char) (str.charAt(i) & 127);
            if (shouldBeReplaced(charAt)) {
                stringBuilder.append("_");
            } else {
                stringBuilder.append(charAt);
            }
        }
        return stringBuilder.toString();
    }

    private void writeEOFRecord() throws IOException {
        Arrays.fill(this.recordBuf, (byte) 0);
        writeRecord(this.recordBuf);
    }

    public void flush() throws IOException {
        this.out.flush();
    }

    public ArchiveEntry createArchiveEntry(File file, String str) throws IOException {
        if (!this.finished) {
            return new TarArchiveEntry(file, str);
        }
        throw new IOException("Stream has already been finished");
    }

    private void writeRecord(byte[] bArr) throws IOException {
        if (bArr.length == this.recordSize) {
            this.out.write(bArr);
            this.recordsWritten++;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("record to write has length '");
        stringBuilder.append(bArr.length);
        stringBuilder.append("' which is not the record size of '");
        stringBuilder.append(this.recordSize);
        stringBuilder.append("'");
        throw new IOException(stringBuilder.toString());
    }

    private void writeRecord(byte[] bArr, int i) throws IOException {
        int i2 = this.recordSize;
        if (i + i2 <= bArr.length) {
            this.out.write(bArr, i, i2);
            this.recordsWritten++;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("record has length '");
        stringBuilder.append(bArr.length);
        stringBuilder.append("' with offset '");
        stringBuilder.append(i);
        stringBuilder.append("' which is less than the record size of '");
        stringBuilder.append(this.recordSize);
        stringBuilder.append("'");
        throw new IOException(stringBuilder.toString());
    }

    private void padAsNeeded() throws IOException {
        int i = this.recordsWritten % this.recordsPerBlock;
        if (i != 0) {
            while (i < this.recordsPerBlock) {
                writeEOFRecord();
                i++;
            }
        }
    }

    private void addPaxHeadersForBigNumbers(Map<String, String> map, TarArchiveEntry tarArchiveEntry) {
        Map<String, String> map2 = map;
        addPaxHeaderForBigNumber(map2, "size", tarArchiveEntry.getSize(), TarConstants.MAXSIZE);
        Map<String, String> map3 = map;
        addPaxHeaderForBigNumber(map3, "gid", (long) tarArchiveEntry.getGroupId(), TarConstants.MAXID);
        Map<String, String> map4 = map;
        addPaxHeaderForBigNumber(map4, "mtime", tarArchiveEntry.getModTime().getTime() / 1000, TarConstants.MAXSIZE);
        map3 = map;
        addPaxHeaderForBigNumber(map3, "uid", (long) tarArchiveEntry.getUserId(), TarConstants.MAXID);
        addPaxHeaderForBigNumber(map3, "SCHILY.devmajor", (long) tarArchiveEntry.getDevMajor(), TarConstants.MAXID);
        addPaxHeaderForBigNumber(map3, "SCHILY.devminor", (long) tarArchiveEntry.getDevMinor(), TarConstants.MAXID);
        failForBigNumber("mode", (long) tarArchiveEntry.getMode(), TarConstants.MAXID);
    }

    private void addPaxHeaderForBigNumber(Map<String, String> map, String str, long j, long j2) {
        if (j < 0 || j > j2) {
            map.put(str, String.valueOf(j));
        }
    }

    private void failForBigNumbers(TarArchiveEntry tarArchiveEntry) {
        failForBigNumber("entry size", tarArchiveEntry.getSize(), TarConstants.MAXSIZE);
        failForBigNumber("group id", (long) tarArchiveEntry.getGroupId(), TarConstants.MAXID);
        failForBigNumber("last modification time", tarArchiveEntry.getModTime().getTime() / 1000, TarConstants.MAXSIZE);
        failForBigNumber("user id", (long) tarArchiveEntry.getUserId(), TarConstants.MAXID);
        failForBigNumber("mode", (long) tarArchiveEntry.getMode(), TarConstants.MAXID);
        failForBigNumber("major device number", (long) tarArchiveEntry.getDevMajor(), TarConstants.MAXID);
        failForBigNumber("minor device number", (long) tarArchiveEntry.getDevMinor(), TarConstants.MAXID);
    }

    private void failForBigNumber(String str, long j, long j2) {
        if (j < 0 || j > j2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(" '");
            stringBuilder.append(j);
            stringBuilder.append("' is too big ( > ");
            stringBuilder.append(j2);
            stringBuilder.append(" )");
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private boolean handleLongName(String str, Map<String, String> map, String str2, byte b, String str3) throws IOException {
        ByteBuffer encode = this.encoding.encode(str);
        int limit = encode.limit() - encode.position();
        if (limit >= 100) {
            int i = this.longFileMode;
            if (i == 3) {
                map.put(str2, str);
                return true;
            } else if (i == 2) {
                str = new TarArchiveEntry(TarConstants.GNU_LONGLINK, b);
                str.setSize((long) (limit + 1));
                putArchiveEntry(str);
                write(encode.array(), encode.arrayOffset(), limit);
                write(0);
                closeArchiveEntry();
            } else if (i != 1) {
                str2 = new StringBuilder();
                str2.append(str3);
                str2.append(" '");
                str2.append(str);
                str2.append("' is too long ( > ");
                str2.append(100);
                str2.append(" bytes)");
                throw new RuntimeException(str2.toString());
            }
        }
        return false;
    }
}
