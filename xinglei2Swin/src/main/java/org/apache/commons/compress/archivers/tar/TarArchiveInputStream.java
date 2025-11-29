package org.apache.commons.compress.archivers.tar;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.ArchiveInputStream;
import org.apache.commons.compress.archivers.zip.ZipEncoding;
import org.apache.commons.compress.archivers.zip.ZipEncodingHelper;
import org.apache.commons.compress.utils.ArchiveUtils;
import org.apache.commons.compress.utils.IOUtils;

public class TarArchiveInputStream extends ArchiveInputStream {
    private static final int SMALL_BUFFER_SIZE = 256;
    private final byte[] SMALL_BUF;
    private final int blockSize;
    private TarArchiveEntry currEntry;
    private final ZipEncoding encoding;
    private long entryOffset;
    private long entrySize;
    private boolean hasHitEOF;
    private final InputStream is;
    private final int recordSize;

    public TarArchiveInputStream(InputStream inputStream) {
        this(inputStream, (int) TarConstants.DEFAULT_BLKSIZE, 512);
    }

    public TarArchiveInputStream(InputStream inputStream, String str) {
        this(inputStream, TarConstants.DEFAULT_BLKSIZE, 512, str);
    }

    public TarArchiveInputStream(InputStream inputStream, int i) {
        this(inputStream, i, 512);
    }

    public TarArchiveInputStream(InputStream inputStream, int i, String str) {
        this(inputStream, i, 512, str);
    }

    public TarArchiveInputStream(InputStream inputStream, int i, int i2) {
        this(inputStream, i, i2, null);
    }

    public TarArchiveInputStream(InputStream inputStream, int i, int i2, String str) {
        this.SMALL_BUF = new byte[256];
        this.is = inputStream;
        this.hasHitEOF = null;
        this.encoding = ZipEncodingHelper.getZipEncoding(str);
        this.recordSize = i2;
        this.blockSize = i;
    }

    public void close() throws IOException {
        this.is.close();
    }

    public int getRecordSize() {
        return this.recordSize;
    }

    public int available() throws IOException {
        long j = this.entrySize;
        long j2 = this.entryOffset;
        return j - j2 > 2147483647L ? Integer.MAX_VALUE : (int) (j - j2);
    }

    public long skip(long j) throws IOException {
        if (j <= 0) {
            return 0;
        }
        j = this.is.skip(Math.min(j, this.entrySize - this.entryOffset));
        count(j);
        this.entryOffset += j;
        return j;
    }

    public synchronized void reset() {
    }

    public TarArchiveEntry getNextTarEntry() throws IOException {
        if (this.hasHitEOF) {
            return null;
        }
        if (this.currEntry != null) {
            IOUtils.skip(this, Long.MAX_VALUE);
            skipRecordPadding();
        }
        byte[] record = getRecord();
        if (record == null) {
            this.currEntry = null;
            return null;
        }
        try {
            this.currEntry = new TarArchiveEntry(record, this.encoding);
            this.entryOffset = 0;
            this.entrySize = this.currEntry.getSize();
            if (this.currEntry.isGNULongLinkEntry()) {
                record = getLongNameData();
                if (record == null) {
                    return null;
                }
                this.currEntry.setLinkName(this.encoding.decode(record));
            }
            if (this.currEntry.isGNULongNameEntry()) {
                record = getLongNameData();
                if (record == null) {
                    return null;
                }
                this.currEntry.setName(this.encoding.decode(record));
            }
            if (this.currEntry.isPaxHeader()) {
                paxHeaders();
            }
            if (this.currEntry.isGNUSparse()) {
                readGNUSparse();
            }
            this.entrySize = this.currEntry.getSize();
            return this.currEntry;
        } catch (Throwable e) {
            IOException iOException = new IOException("Error detected parsing the header");
            iOException.initCause(e);
            throw iOException;
        }
    }

    private void skipRecordPadding() throws IOException {
        long j = this.entrySize;
        if (j > 0) {
            int i = this.recordSize;
            if (j % ((long) i) != 0) {
                count(IOUtils.skip(this.is, (((j / ((long) i)) + 1) * ((long) i)) - j));
            }
        }
    }

    protected byte[] getLongNameData() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int read = read(this.SMALL_BUF);
            if (read < 0) {
                break;
            }
            byteArrayOutputStream.write(this.SMALL_BUF, 0, read);
        }
        getNextEntry();
        if (this.currEntry == null) {
            return null;
        }
        byte[] toByteArray = byteArrayOutputStream.toByteArray();
        read = toByteArray.length;
        while (read > 0 && toByteArray[read - 1] == (byte) 0) {
            read--;
        }
        if (read != toByteArray.length) {
            Object obj = new byte[read];
            System.arraycopy(toByteArray, 0, obj, 0, read);
            toByteArray = obj;
        }
        return toByteArray;
    }

    private byte[] getRecord() throws IOException {
        byte[] readRecord = readRecord();
        this.hasHitEOF = isEOFRecord(readRecord);
        if (!this.hasHitEOF || readRecord == null) {
            return readRecord;
        }
        tryToConsumeSecondEOFRecord();
        consumeRemainderOfLastBlock();
        return null;
    }

    protected boolean isEOFRecord(byte[] bArr) {
        if (bArr != null) {
            if (ArchiveUtils.isArrayZero(bArr, this.recordSize) == null) {
                return null;
            }
        }
        return 1;
    }

    protected byte[] readRecord() throws IOException {
        byte[] bArr = new byte[this.recordSize];
        int readFully = IOUtils.readFully(this.is, bArr);
        count(readFully);
        return readFully != this.recordSize ? null : bArr;
    }

    private void paxHeaders() throws IOException {
        Map parsePaxHeaders = parsePaxHeaders(this);
        getNextEntry();
        applyPaxHeadersToCurrentEntry(parsePaxHeaders);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    java.util.Map<java.lang.String, java.lang.String> parsePaxHeaders(java.io.InputStream r10) throws java.io.IOException {
        /*
        r9 = this;
        r0 = new java.util.HashMap;
        r0.<init>();
    L_0x0005:
        r1 = 0;
        r2 = 0;
        r3 = 0;
    L_0x0008:
        r4 = r10.read();
        r5 = -1;
        if (r4 == r5) goto L_0x006c;
    L_0x000f:
        r2 = r2 + 1;
        r6 = 32;
        if (r4 != r6) goto L_0x0066;
    L_0x0015:
        r4 = new java.io.ByteArrayOutputStream;
        r4.<init>();
    L_0x001a:
        r6 = r10.read();
        if (r6 == r5) goto L_0x0064;
    L_0x0020:
        r2 = r2 + 1;
        r7 = 61;
        if (r6 != r7) goto L_0x005f;
    L_0x0026:
        r7 = "UTF-8";
        r4 = r4.toString(r7);
        r3 = r3 - r2;
        r2 = new byte[r3];
        r8 = org.apache.commons.compress.utils.IOUtils.readFully(r10, r2);
        if (r8 != r3) goto L_0x0040;
    L_0x0035:
        r8 = new java.lang.String;
        r3 = r3 + -1;
        r8.<init>(r2, r1, r3, r7);
        r0.put(r4, r8);
        goto L_0x0064;
    L_0x0040:
        r10 = new java.io.IOException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Failed to read Paxheader. Expected ";
        r0.append(r1);
        r0.append(r3);
        r1 = " bytes, read ";
        r0.append(r1);
        r0.append(r8);
        r0 = r0.toString();
        r10.<init>(r0);
        throw r10;
    L_0x005f:
        r6 = (byte) r6;
        r4.write(r6);
        goto L_0x001a;
    L_0x0064:
        r4 = r6;
        goto L_0x006c;
    L_0x0066:
        r3 = r3 * 10;
        r4 = r4 + -48;
        r3 = r3 + r4;
        goto L_0x0008;
    L_0x006c:
        if (r4 != r5) goto L_0x0005;
    L_0x006e:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.parsePaxHeaders(java.io.InputStream):java.util.Map<java.lang.String, java.lang.String>");
    }

    private void applyPaxHeadersToCurrentEntry(Map<String, String> map) {
        map = map.entrySet().iterator();
        while (map.hasNext()) {
            Entry entry = (Entry) map.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if ("path".equals(str)) {
                this.currEntry.setName(str2);
            } else if ("linkpath".equals(str)) {
                this.currEntry.setLinkName(str2);
            } else if ("gid".equals(str)) {
                this.currEntry.setGroupId(Integer.parseInt(str2));
            } else if ("gname".equals(str)) {
                this.currEntry.setGroupName(str2);
            } else if ("uid".equals(str)) {
                this.currEntry.setUserId(Integer.parseInt(str2));
            } else if ("uname".equals(str)) {
                this.currEntry.setUserName(str2);
            } else if ("size".equals(str)) {
                this.currEntry.setSize(Long.parseLong(str2));
            } else if ("mtime".equals(str)) {
                this.currEntry.setModTime((long) (Double.parseDouble(str2) * 1000.0d));
            } else if ("SCHILY.devminor".equals(str)) {
                this.currEntry.setDevMinor(Integer.parseInt(str2));
            } else if ("SCHILY.devmajor".equals(str)) {
                this.currEntry.setDevMajor(Integer.parseInt(str2));
            }
        }
    }

    private void readGNUSparse() throws IOException {
        if (this.currEntry.isExtended()) {
            byte[] record;
            do {
                record = getRecord();
                if (record == null) {
                    this.currEntry = null;
                    return;
                }
            } while (new TarArchiveSparseEntry(record).isExtended());
        }
    }

    public ArchiveEntry getNextEntry() throws IOException {
        return getNextTarEntry();
    }

    private void tryToConsumeSecondEOFRecord() throws IOException {
        boolean markSupported = this.is.markSupported();
        if (markSupported) {
            this.is.mark(this.recordSize);
        }
        try {
            if ((isEOFRecord(readRecord()) ^ 1) == 0) {
            }
        } finally {
            long j = markSupported;
            if (markSupported) {
                pushedBackBytes((long) this.recordSize);
                this.is.reset();
            }
        }
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (!this.hasHitEOF) {
            if (this.entryOffset < this.entrySize) {
                if (this.currEntry != null) {
                    i2 = Math.min(i2, available());
                    int read = this.is.read(bArr, i, i2);
                    if (read != -1) {
                        count(read);
                        this.entryOffset += (long) read;
                    } else if (i2 <= 0) {
                        this.hasHitEOF = true;
                    } else {
                        throw new IOException("Truncated TAR archive");
                    }
                    return read;
                }
                throw new IllegalStateException("No current tar entry");
            }
        }
        return -1;
    }

    public boolean canReadEntryData(ArchiveEntry archiveEntry) {
        return archiveEntry instanceof TarArchiveEntry ? ((TarArchiveEntry) archiveEntry).isGNUSparse() ^ 1 : null;
    }

    public TarArchiveEntry getCurrentEntry() {
        return this.currEntry;
    }

    protected final void setCurrentEntry(TarArchiveEntry tarArchiveEntry) {
        this.currEntry = tarArchiveEntry;
    }

    protected final boolean isAtEOF() {
        return this.hasHitEOF;
    }

    protected final void setAtEOF(boolean z) {
        this.hasHitEOF = z;
    }

    private void consumeRemainderOfLastBlock() throws IOException {
        long bytesRead = getBytesRead();
        int i = this.blockSize;
        bytesRead %= (long) i;
        if (bytesRead > 0) {
            count(IOUtils.skip(this.is, ((long) i) - bytesRead));
        }
    }

    public static boolean matches(byte[] bArr, int i) {
        if (i < 265) {
            return false;
        }
        i = "ustar\u0000";
        if (ArchiveUtils.matchAsciiBuffer(i, bArr, 257, 6) && ArchiveUtils.matchAsciiBuffer("00", bArr, TarConstants.VERSION_OFFSET, 2)) {
            return true;
        }
        if (ArchiveUtils.matchAsciiBuffer(TarConstants.MAGIC_GNU, bArr, 257, 6) && (ArchiveUtils.matchAsciiBuffer(TarConstants.VERSION_GNU_SPACE, bArr, TarConstants.VERSION_OFFSET, 2) || ArchiveUtils.matchAsciiBuffer(TarConstants.VERSION_GNU_ZERO, bArr, TarConstants.VERSION_OFFSET, 2))) {
            return true;
        }
        return (ArchiveUtils.matchAsciiBuffer(i, bArr, 257, 6) == 0 || ArchiveUtils.matchAsciiBuffer(TarConstants.VERSION_ANT, bArr, TarConstants.VERSION_OFFSET, 2) == null) ? false : true;
    }
}
