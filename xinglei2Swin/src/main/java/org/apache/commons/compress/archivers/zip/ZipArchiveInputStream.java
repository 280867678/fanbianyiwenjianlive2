package org.apache.commons.compress.archivers.zip;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.nio.ByteBuffer;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import java.util.zip.ZipException;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.ArchiveInputStream;
import org.apache.commons.compress.archivers.zip.UnsupportedZipFeatureException.Feature;
import org.apache.commons.compress.utils.IOUtils;
import org.eclipse.jetty.util.StringUtil;

public class ZipArchiveInputStream extends ArchiveInputStream {
    private static final byte[] CFH = ZipLong.CFH_SIG.getBytes();
    private static final int CFH_LEN = 46;
    private static final byte[] DD = ZipLong.DD_SIG.getBytes();
    private static final byte[] LFH = ZipLong.LFH_SIG.getBytes();
    private static final int LFH_LEN = 30;
    private static final long TWO_EXP_32 = 4294967296L;
    private final byte[] LFH_BUF;
    private final byte[] SHORT_BUF;
    private final byte[] SKIP_BUF;
    private final byte[] TWO_DWORD_BUF;
    private final byte[] WORD_BUF;
    private boolean allowStoredEntriesWithDataDescriptor;
    private final ByteBuffer buf;
    private boolean closed;
    private CurrentEntry current;
    private int entriesRead;
    private boolean hitCentralDirectory;
    private final InputStream in;
    private final Inflater inf;
    private ByteArrayInputStream lastStoredEntry;
    private final boolean useUnicodeExtraFields;
    private final ZipEncoding zipEncoding;

    private class BoundedInputStream extends InputStream {
        private final InputStream in;
        private final long max;
        private long pos = 0;

        public BoundedInputStream(InputStream inputStream, long j) {
            this.max = j;
            this.in = inputStream;
        }

        public int read() throws IOException {
            long j = this.max;
            if (j >= 0 && this.pos >= j) {
                return -1;
            }
            int read = this.in.read();
            this.pos++;
            ZipArchiveInputStream.this.count(1);
            ZipArchiveInputStream.this.current.bytesReadFromStream = 1 + ZipArchiveInputStream.this.current.bytesReadFromStream;
            return read;
        }

        public int read(byte[] bArr) throws IOException {
            return read(bArr, 0, bArr.length);
        }

        public int read(byte[] bArr, int i, int i2) throws IOException {
            long j = this.max;
            if (j >= 0 && this.pos >= j) {
                return -1;
            }
            j = this.max;
            bArr = this.in.read(bArr, i, (int) (j >= 0 ? Math.min((long) i2, j - this.pos) : (long) i2));
            if (bArr == -1) {
                return -1;
            }
            j = (long) bArr;
            this.pos += j;
            ZipArchiveInputStream.this.count((int) bArr);
            CurrentEntry.access$714(ZipArchiveInputStream.this.current, j);
            return bArr;
        }

        public long skip(long j) throws IOException {
            long j2 = this.max;
            if (j2 >= 0) {
                j = Math.min(j, j2 - this.pos);
            }
            j = this.in.skip(j);
            this.pos += j;
            return j;
        }

        public int available() throws IOException {
            long j = this.max;
            if (j < 0 || this.pos < j) {
                return this.in.available();
            }
            return 0;
        }
    }

    private static final class CurrentEntry {
        private long bytesRead;
        private long bytesReadFromStream;
        private final CRC32 crc;
        private final ZipArchiveEntry entry;
        private boolean hasDataDescriptor;
        private InputStream in;
        private boolean usesZip64;

        private CurrentEntry() {
            this.entry = new ZipArchiveEntry();
            this.crc = new CRC32();
        }

        static /* synthetic */ long access$614(CurrentEntry currentEntry, long j) {
            long j2 = currentEntry.bytesRead + j;
            currentEntry.bytesRead = j2;
            return j2;
        }

        static /* synthetic */ long access$714(CurrentEntry currentEntry, long j) {
            long j2 = currentEntry.bytesReadFromStream + j;
            currentEntry.bytesReadFromStream = j2;
            return j2;
        }
    }

    public ZipArchiveInputStream(InputStream inputStream) {
        this(inputStream, StringUtil.__UTF8Alt);
    }

    public ZipArchiveInputStream(InputStream inputStream, String str) {
        this(inputStream, str, true);
    }

    public ZipArchiveInputStream(InputStream inputStream, String str, boolean z) {
        this(inputStream, str, z, false);
    }

    public ZipArchiveInputStream(InputStream inputStream, String str, boolean z, boolean z2) {
        this.inf = new Inflater(true);
        this.buf = ByteBuffer.allocate(512);
        this.current = null;
        this.closed = false;
        this.hitCentralDirectory = false;
        this.lastStoredEntry = null;
        this.allowStoredEntriesWithDataDescriptor = false;
        this.LFH_BUF = new byte[30];
        this.SKIP_BUF = new byte[1024];
        this.SHORT_BUF = new byte[2];
        this.WORD_BUF = new byte[4];
        this.TWO_DWORD_BUF = new byte[16];
        this.entriesRead = 0;
        this.zipEncoding = ZipEncodingHelper.getZipEncoding(str);
        this.useUnicodeExtraFields = z;
        this.in = new PushbackInputStream(inputStream, this.buf.capacity());
        this.allowStoredEntriesWithDataDescriptor = z2;
        this.buf.limit(0);
    }

    public org.apache.commons.compress.archivers.zip.ZipArchiveEntry getNextZipEntry() throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = r9.closed;
        r1 = 0;
        if (r0 != 0) goto L_0x01ab;
    L_0x0005:
        r0 = r9.hitCentralDirectory;
        if (r0 == 0) goto L_0x000b;
    L_0x0009:
        goto L_0x01ab;
    L_0x000b:
        r0 = r9.current;
        r2 = 1;
        if (r0 == 0) goto L_0x0015;
    L_0x0010:
        r9.closeEntry();
        r0 = 0;
        goto L_0x0016;
    L_0x0015:
        r0 = 1;
    L_0x0016:
        if (r0 == 0) goto L_0x001e;
    L_0x0018:
        r0 = r9.LFH_BUF;	 Catch:{ EOFException -> 0x01ab }
        r9.readFirstLocalFileHeader(r0);	 Catch:{ EOFException -> 0x01ab }
        goto L_0x0023;	 Catch:{ EOFException -> 0x01ab }
    L_0x001e:
        r0 = r9.LFH_BUF;	 Catch:{ EOFException -> 0x01ab }
        r9.readFully(r0);	 Catch:{ EOFException -> 0x01ab }
    L_0x0023:
        r0 = new org.apache.commons.compress.archivers.zip.ZipLong;
        r3 = r9.LFH_BUF;
        r0.<init>(r3);
        r3 = org.apache.commons.compress.archivers.zip.ZipLong.CFH_SIG;
        r3 = r0.equals(r3);
        if (r3 != 0) goto L_0x003a;
    L_0x0032:
        r3 = org.apache.commons.compress.archivers.zip.ZipLong.AED_SIG;
        r3 = r0.equals(r3);
        if (r3 == 0) goto L_0x003f;
    L_0x003a:
        r9.hitCentralDirectory = r2;
        r9.skipRemainderOfArchive();
    L_0x003f:
        r3 = org.apache.commons.compress.archivers.zip.ZipLong.LFH_SIG;
        r0 = r0.equals(r3);
        if (r0 != 0) goto L_0x0048;
    L_0x0047:
        return r1;
    L_0x0048:
        r0 = 4;
        r3 = new org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry;
        r3.<init>();
        r9.current = r3;
        r3 = r9.LFH_BUF;
        r0 = org.apache.commons.compress.archivers.zip.ZipShort.getValue(r3, r0);
        r3 = 6;
        r4 = r9.current;
        r4 = r4.entry;
        r5 = 8;
        r0 = r0 >> r5;
        r0 = r0 & 15;
        r4.setPlatform(r0);
        r0 = r9.LFH_BUF;
        r0 = org.apache.commons.compress.archivers.zip.GeneralPurposeBit.parse(r0, r3);
        r3 = r0.usesUTF8ForNames();
        if (r3 == 0) goto L_0x0074;
    L_0x0071:
        r4 = org.apache.commons.compress.archivers.zip.ZipEncodingHelper.UTF8_ZIP_ENCODING;
        goto L_0x0076;
    L_0x0074:
        r4 = r9.zipEncoding;
    L_0x0076:
        r6 = r9.current;
        r7 = r0.usesDataDescriptor();
        r6.hasDataDescriptor = r7;
        r6 = r9.current;
        r6 = r6.entry;
        r6.setGeneralPurposeBit(r0);
        r0 = r9.current;
        r0 = r0.entry;
        r6 = r9.LFH_BUF;
        r5 = org.apache.commons.compress.archivers.zip.ZipShort.getValue(r6, r5);
        r0.setMethod(r5);
        r0 = 10;
        r5 = r9.LFH_BUF;
        r5 = org.apache.commons.compress.archivers.zip.ZipLong.getValue(r5, r0);
        r5 = org.apache.commons.compress.archivers.zip.ZipUtil.dosToJavaTime(r5);
        r0 = r9.current;
        r0 = r0.entry;
        r0.setTime(r5);
        r0 = 14;
        r5 = r9.current;
        r5 = r5.hasDataDescriptor;
        if (r5 != 0) goto L_0x00d8;
    L_0x00b6:
        r5 = r9.current;
        r5 = r5.entry;
        r6 = r9.LFH_BUF;
        r6 = org.apache.commons.compress.archivers.zip.ZipLong.getValue(r6, r0);
        r5.setCrc(r6);
        r0 = 18;
        r5 = new org.apache.commons.compress.archivers.zip.ZipLong;
        r6 = r9.LFH_BUF;
        r5.<init>(r6, r0);
        r0 = 22;
        r6 = new org.apache.commons.compress.archivers.zip.ZipLong;
        r7 = r9.LFH_BUF;
        r6.<init>(r7, r0);
        goto L_0x00da;
    L_0x00d8:
        r5 = r1;
        r6 = r5;
    L_0x00da:
        r0 = 26;
        r7 = r9.LFH_BUF;
        r0 = org.apache.commons.compress.archivers.zip.ZipShort.getValue(r7, r0);
        r7 = 28;
        r8 = r9.LFH_BUF;
        r7 = org.apache.commons.compress.archivers.zip.ZipShort.getValue(r8, r7);
        r0 = new byte[r0];
        r9.readFully(r0);
        r8 = r9.current;
        r8 = r8.entry;
        r4 = r4.decode(r0);
        r8.setName(r4, r0);
        r4 = new byte[r7];
        r9.readFully(r4);
        r7 = r9.current;
        r7 = r7.entry;
        r7.setExtra(r4);
        if (r3 != 0) goto L_0x0119;
    L_0x010c:
        r3 = r9.useUnicodeExtraFields;
        if (r3 == 0) goto L_0x0119;
    L_0x0110:
        r3 = r9.current;
        r3 = r3.entry;
        org.apache.commons.compress.archivers.zip.ZipUtil.setNameAndCommentFromExtraFields(r3, r0, r1);
    L_0x0119:
        r9.processZip64Extra(r6, r5);
        r0 = r9.current;
        r0 = r0.entry;
        r0 = r0.getCompressedSize();
        r3 = -1;
        r5 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1));
        if (r5 == 0) goto L_0x019f;
    L_0x012c:
        r0 = r9.current;
        r0 = r0.entry;
        r0 = r0.getMethod();
        r1 = org.apache.commons.compress.archivers.zip.ZipMethod.UNSHRINKING;
        r1 = r1.getCode();
        if (r0 != r1) goto L_0x0158;
    L_0x013e:
        r0 = r9.current;
        r1 = new org.apache.commons.compress.archivers.zip.UnshrinkingInputStream;
        r3 = new org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$BoundedInputStream;
        r4 = r9.in;
        r5 = r0.entry;
        r5 = r5.getCompressedSize();
        r3.<init>(r4, r5);
        r1.<init>(r3);
        r0.in = r1;
        goto L_0x019f;
    L_0x0158:
        r0 = r9.current;
        r0 = r0.entry;
        r0 = r0.getMethod();
        r1 = org.apache.commons.compress.archivers.zip.ZipMethod.IMPLODING;
        r1 = r1.getCode();
        if (r0 != r1) goto L_0x019f;
    L_0x016a:
        r0 = r9.current;
        r1 = new org.apache.commons.compress.archivers.zip.ExplodingInputStream;
        r3 = r0.entry;
        r3 = r3.getGeneralPurposeBit();
        r3 = r3.getSlidingDictionarySize();
        r4 = r9.current;
        r4 = r4.entry;
        r4 = r4.getGeneralPurposeBit();
        r4 = r4.getNumberOfShannonFanoTrees();
        r5 = new org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$BoundedInputStream;
        r6 = r9.in;
        r7 = r9.current;
        r7 = r7.entry;
        r7 = r7.getCompressedSize();
        r5.<init>(r6, r7);
        r1.<init>(r3, r4, r5);
        r0.in = r1;
    L_0x019f:
        r0 = r9.entriesRead;
        r0 = r0 + r2;
        r9.entriesRead = r0;
        r0 = r9.current;
        r0 = r0.entry;
        return r0;
    L_0x01ab:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.getNextZipEntry():org.apache.commons.compress.archivers.zip.ZipArchiveEntry");
    }

    private void readFirstLocalFileHeader(byte[] bArr) throws IOException {
        readFully(bArr);
        ZipLong zipLong = new ZipLong(bArr);
        if (zipLong.equals(ZipLong.DD_SIG)) {
            throw new UnsupportedZipFeatureException(Feature.SPLITTING);
        } else if (zipLong.equals(ZipLong.SINGLE_SEGMENT_SPLIT_MARKER)) {
            Object obj = new byte[4];
            readFully(obj);
            System.arraycopy(bArr, 4, bArr, 0, 26);
            System.arraycopy(obj, 0, bArr, 26, 4);
        }
    }

    private void processZip64Extra(ZipLong zipLong, ZipLong zipLong2) {
        Zip64ExtendedInformationExtraField zip64ExtendedInformationExtraField = (Zip64ExtendedInformationExtraField) this.current.entry.getExtraField(Zip64ExtendedInformationExtraField.HEADER_ID);
        this.current.usesZip64 = zip64ExtendedInformationExtraField != null;
        if (!this.current.hasDataDescriptor) {
            if (zip64ExtendedInformationExtraField == null || !(zipLong2.equals(ZipLong.ZIP64_MAGIC) || zipLong.equals(ZipLong.ZIP64_MAGIC))) {
                this.current.entry.setCompressedSize(zipLong2.getValue());
                this.current.entry.setSize(zipLong.getValue());
                return;
            }
            this.current.entry.setCompressedSize(zip64ExtendedInformationExtraField.getCompressedSize().getLongValue());
            this.current.entry.setSize(zip64ExtendedInformationExtraField.getSize().getLongValue());
        }
    }

    public ArchiveEntry getNextEntry() throws IOException {
        return getNextZipEntry();
    }

    public boolean canReadEntryData(ArchiveEntry archiveEntry) {
        if (!(archiveEntry instanceof ZipArchiveEntry)) {
            return false;
        }
        ZipArchiveEntry zipArchiveEntry = (ZipArchiveEntry) archiveEntry;
        if (!ZipUtil.canHandleEntryData(zipArchiveEntry) || supportsDataDescriptorFor(zipArchiveEntry) == null) {
            return false;
        }
        return true;
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.closed) {
            throw new IOException("The stream is closed");
        }
        CurrentEntry currentEntry = this.current;
        if (currentEntry == null) {
            return -1;
        }
        if (i > bArr.length || i2 < 0 || i < 0 || bArr.length - i < i2) {
            throw new ArrayIndexOutOfBoundsException();
        }
        ZipUtil.checkRequestedFeatures(currentEntry.entry);
        if (supportsDataDescriptorFor(this.current.entry)) {
            if (this.current.entry.getMethod() == 0) {
                i2 = readStored(bArr, i, i2);
            } else if (this.current.entry.getMethod() == 8) {
                i2 = readDeflated(bArr, i, i2);
            } else {
                if (this.current.entry.getMethod() != ZipMethod.UNSHRINKING.getCode()) {
                    if (this.current.entry.getMethod() != ZipMethod.IMPLODING.getCode()) {
                        throw new UnsupportedZipFeatureException(ZipMethod.getMethodByCode(this.current.entry.getMethod()), this.current.entry);
                    }
                }
                i2 = this.current.in.read(bArr, i, i2);
            }
            if (i2 >= 0) {
                this.current.crc.update(bArr, i, i2);
            }
            return i2;
        }
        throw new UnsupportedZipFeatureException(Feature.DATA_DESCRIPTOR, this.current.entry);
    }

    private int readStored(byte[] bArr, int i, int i2) throws IOException {
        if (this.current.hasDataDescriptor) {
            if (this.lastStoredEntry == null) {
                readStoredEntry();
            }
            return this.lastStoredEntry.read(bArr, i, i2);
        }
        long size = this.current.entry.getSize();
        if (this.current.bytesRead >= size) {
            return -1;
        }
        if (this.buf.position() >= this.buf.limit()) {
            this.buf.position(0);
            int read = this.in.read(this.buf.array());
            if (read == -1) {
                return -1;
            }
            this.buf.limit(read);
            count(read);
            CurrentEntry.access$714(this.current, (long) read);
        }
        i2 = Math.min(this.buf.remaining(), i2);
        if (size - this.current.bytesRead < ((long) i2)) {
            i2 = (int) (size - this.current.bytesRead);
        }
        this.buf.get(bArr, i, i2);
        CurrentEntry.access$614(this.current, (long) i2);
        return i2;
    }

    private int readDeflated(byte[] bArr, int i, int i2) throws IOException {
        bArr = readFromInflater(bArr, i, i2);
        if (bArr <= null) {
            if (this.inf.finished() != 0) {
                return -1;
            }
            if (this.inf.needsDictionary() != 0) {
                throw new ZipException("This archive needs a preset dictionary which is not supported by Commons Compress.");
            } else if (bArr == -1) {
                throw new IOException("Truncated ZIP file");
            }
        }
        return bArr;
    }

    private int readFromInflater(byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        do {
            if (this.inf.needsInput()) {
                int fill = fill();
                if (fill > 0) {
                    CurrentEntry.access$714(this.current, (long) this.buf.limit());
                } else if (fill == -1) {
                    return -1;
                }
            }
            try {
                i3 = this.inf.inflate(bArr, i, i2);
                if (i3 != 0) {
                    break;
                }
            } catch (byte[] bArr2) {
                throw ((IOException) new ZipException(bArr2.getMessage()).initCause(bArr2));
            }
        } while (this.inf.needsInput());
        return i3;
    }

    public void close() throws IOException {
        if (!this.closed) {
            this.closed = true;
            this.in.close();
            this.inf.end();
        }
    }

    public long skip(long j) throws IOException {
        long j2 = 0;
        if (j >= 0) {
            while (j2 < j) {
                long j3 = j - j2;
                byte[] bArr = this.SKIP_BUF;
                if (((long) bArr.length) <= j3) {
                    j3 = (long) bArr.length;
                }
                int read = read(bArr, 0, (int) j3);
                if (read == -1) {
                    return j2;
                }
                j2 += (long) read;
            }
            return j2;
        }
        throw new IllegalArgumentException();
    }

    public static boolean matches(byte[] bArr, int i) {
        byte[] bArr2 = ZipArchiveOutputStream.LFH_SIG;
        boolean z = false;
        if (i < bArr2.length) {
            return false;
        }
        if (!(checksig(bArr, bArr2) == 0 && checksig(bArr, ZipArchiveOutputStream.EOCD_SIG) == 0 && checksig(bArr, ZipArchiveOutputStream.DD_SIG) == 0 && checksig(bArr, ZipLong.SINGLE_SEGMENT_SPLIT_MARKER.getBytes()) == null)) {
            z = true;
        }
        return z;
    }

    private static boolean checksig(byte[] bArr, byte[] bArr2) {
        for (int i = 0; i < bArr2.length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return 1;
    }

    private void closeEntry() throws IOException {
        if (this.closed) {
            throw new IOException("The stream is closed");
        }
        CurrentEntry currentEntry = this.current;
        if (currentEntry != null) {
            if (currentEntry.bytesReadFromStream > this.current.entry.getCompressedSize() || this.current.hasDataDescriptor) {
                skip(Long.MAX_VALUE);
                int access$700 = (int) (this.current.bytesReadFromStream - (this.current.entry.getMethod() == 8 ? getBytesInflated() : this.current.bytesRead));
                if (access$700 > 0) {
                    pushback(this.buf.array(), this.buf.limit() - access$700, access$700);
                }
            } else {
                drainCurrentEntryData();
            }
            if (this.lastStoredEntry == null && this.current.hasDataDescriptor) {
                readDataDescriptor();
            }
            this.inf.reset();
            this.buf.clear().flip();
            this.current = null;
            this.lastStoredEntry = null;
        }
    }

    private void drainCurrentEntryData() throws IOException {
        long compressedSize = this.current.entry.getCompressedSize() - this.current.bytesReadFromStream;
        while (compressedSize > 0) {
            long read = (long) this.in.read(this.buf.array(), 0, (int) Math.min((long) this.buf.capacity(), compressedSize));
            if (read >= 0) {
                count(read);
                compressedSize -= read;
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Truncated ZIP entry: ");
                stringBuilder.append(this.current.entry.getName());
                throw new EOFException(stringBuilder.toString());
            }
        }
    }

    private long getBytesInflated() {
        long bytesRead = this.inf.getBytesRead();
        if (this.current.bytesReadFromStream >= 4294967296L) {
            while (true) {
                long j = bytesRead + 4294967296L;
                if (j > this.current.bytesReadFromStream) {
                    break;
                }
                bytesRead = j;
            }
        }
        return bytesRead;
    }

    private int fill() throws IOException {
        if (this.closed) {
            throw new IOException("The stream is closed");
        }
        int read = this.in.read(this.buf.array());
        if (read > 0) {
            this.buf.limit(read);
            count(this.buf.limit());
            this.inf.setInput(this.buf.array(), 0, this.buf.limit());
        }
        return read;
    }

    private void readFully(byte[] bArr) throws IOException {
        int readFully = IOUtils.readFully(this.in, bArr);
        count(readFully);
        if (readFully < bArr.length) {
            throw new EOFException();
        }
    }

    private void readDataDescriptor() throws IOException {
        readFully(this.WORD_BUF);
        ZipLong zipLong = new ZipLong(this.WORD_BUF);
        if (ZipLong.DD_SIG.equals(zipLong)) {
            readFully(this.WORD_BUF);
            zipLong = new ZipLong(this.WORD_BUF);
        }
        this.current.entry.setCrc(zipLong.getValue());
        readFully(this.TWO_DWORD_BUF);
        zipLong = new ZipLong(this.TWO_DWORD_BUF, 8);
        if (!zipLong.equals(ZipLong.CFH_SIG)) {
            if (!zipLong.equals(ZipLong.LFH_SIG)) {
                this.current.entry.setCompressedSize(ZipEightByteInteger.getLongValue(this.TWO_DWORD_BUF));
                this.current.entry.setSize(ZipEightByteInteger.getLongValue(this.TWO_DWORD_BUF, 8));
                return;
            }
        }
        pushback(this.TWO_DWORD_BUF, 8, 8);
        this.current.entry.setCompressedSize(ZipLong.getValue(this.TWO_DWORD_BUF));
        this.current.entry.setSize(ZipLong.getValue(this.TWO_DWORD_BUF, 4));
    }

    private boolean supportsDataDescriptorFor(ZipArchiveEntry zipArchiveEntry) {
        if (zipArchiveEntry.getGeneralPurposeBit().usesDataDescriptor() && !(this.allowStoredEntriesWithDataDescriptor && zipArchiveEntry.getMethod() == 0)) {
            if (zipArchiveEntry.getMethod() != 8) {
                return null;
            }
        }
        return true;
    }

    private void readStoredEntry() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = this.current.usesZip64 ? 20 : 12;
        boolean z = false;
        int i2 = 0;
        while (!z) {
            int read = this.in.read(this.buf.array(), i2, 512 - i2);
            if (read > 0) {
                int i3 = read + i2;
                if (i3 < 4) {
                    i2 = i3;
                } else {
                    z = bufferContainsSignature(byteArrayOutputStream, i2, read, i);
                    if (!z) {
                        i2 = cacheBytesRead(byteArrayOutputStream, i2, read, i);
                    }
                }
            } else {
                throw new IOException("Truncated ZIP file");
            }
        }
        this.lastStoredEntry = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
    }

    private boolean bufferContainsSignature(ByteArrayOutputStream byteArrayOutputStream, int i, int i2, int i3) throws IOException {
        boolean z = false;
        int i4 = 0;
        int i5 = 0;
        while (!z && i4 < i2 - 4) {
            if (this.buf.array()[i4] == LFH[0]) {
                boolean z2 = true;
                if (this.buf.array()[i4 + 1] == LFH[1]) {
                    int i6 = i4 + 2;
                    if ((this.buf.array()[i6] == LFH[2] && this.buf.array()[i4 + 3] == LFH[3]) || (this.buf.array()[i4] == CFH[2] && this.buf.array()[i4 + 3] == CFH[3])) {
                        i5 = ((i + i2) - i4) - i3;
                    } else if (this.buf.array()[i6] == DD[2] && this.buf.array()[i4 + 3] == DD[3]) {
                        i5 = (i + i2) - i4;
                    } else {
                        z2 = z;
                    }
                    if (z2) {
                        pushback(this.buf.array(), (i + i2) - i5, i5);
                        byteArrayOutputStream.write(this.buf.array(), 0, i4);
                        readDataDescriptor();
                    }
                    z = z2;
                }
            }
            i4++;
        }
        return z;
    }

    private int cacheBytesRead(ByteArrayOutputStream byteArrayOutputStream, int i, int i2, int i3) {
        i += i2;
        i2 = (i - i3) - 3;
        if (i2 <= 0) {
            return i;
        }
        byteArrayOutputStream.write(this.buf.array(), 0, i2);
        i3 += 3;
        System.arraycopy(this.buf.array(), i2, this.buf.array(), 0, i3);
        return i3;
    }

    private void pushback(byte[] bArr, int i, int i2) throws IOException {
        ((PushbackInputStream) this.in).unread(bArr, i, i2);
        pushedBackBytes((long) i2);
    }

    private void skipRemainderOfArchive() throws IOException {
        realSkip((long) ((this.entriesRead * 46) - 30));
        findEocdRecord();
        realSkip(16);
        readFully(this.SHORT_BUF);
        realSkip((long) ZipShort.getValue(this.SHORT_BUF));
    }

    private void findEocdRecord() throws IOException {
        boolean z = false;
        int i = -1;
        while (true) {
            if (!z) {
                int readOneByte = readOneByte();
                if (readOneByte > -1) {
                    i = readOneByte;
                } else {
                    return;
                }
            }
            if (isFirstByteOfEocdSig(i)) {
                i = readOneByte();
                if (i == ZipArchiveOutputStream.EOCD_SIG[1]) {
                    i = readOneByte();
                    if (i == ZipArchiveOutputStream.EOCD_SIG[2]) {
                        i = readOneByte();
                        if (i == -1) {
                            return;
                        }
                        if (i != ZipArchiveOutputStream.EOCD_SIG[3]) {
                            z = isFirstByteOfEocdSig(i);
                        } else {
                            return;
                        }
                    } else if (i != (byte) -1) {
                        z = isFirstByteOfEocdSig(i);
                    } else {
                        return;
                    }
                } else if (i != (byte) -1) {
                    z = isFirstByteOfEocdSig(i);
                } else {
                    return;
                }
            }
            z = false;
        }
    }

    private void realSkip(long j) throws IOException {
        long j2 = 0;
        if (j >= 0) {
            while (j2 < j) {
                long j3 = j - j2;
                InputStream inputStream = this.in;
                byte[] bArr = this.SKIP_BUF;
                if (((long) bArr.length) <= j3) {
                    j3 = (long) bArr.length;
                }
                int read = inputStream.read(bArr, 0, (int) j3);
                if (read != -1) {
                    count(read);
                    j2 += (long) read;
                } else {
                    return;
                }
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    private int readOneByte() throws IOException {
        int read = this.in.read();
        if (read != -1) {
            count(1);
        }
        return read;
    }

    private boolean isFirstByteOfEocdSig(int i) {
        return i == ZipArchiveOutputStream.EOCD_SIG[0];
    }
}
