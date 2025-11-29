package org.apache.commons.compress.archivers.zip;

import com.seven.movie.hotfix.tk.ziputil.ZipConstants;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.zip.CRC32;
import java.util.zip.Deflater;
import java.util.zip.ZipException;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.ArchiveOutputStream;
import org.bouncycastle.asn1.cmc.BodyPartID;

public class ZipArchiveOutputStream extends ArchiveOutputStream {
    static final int BUFFER_SIZE = 512;
    static final byte[] CFH_SIG = ZipLong.CFH_SIG.getBytes();
    static final byte[] DD_SIG = ZipLong.DD_SIG.getBytes();
    public static final int DEFAULT_COMPRESSION = -1;
    static final String DEFAULT_ENCODING = "UTF8";
    public static final int DEFLATED = 8;
    private static final int DEFLATER_BLOCK_SIZE = 8192;
    @Deprecated
    public static final int EFS_FLAG = 2048;
    private static final byte[] EMPTY = new byte[0];
    static final byte[] EOCD_SIG = ZipLong.getBytes(ZipConstants.ENDSIG);
    static final byte[] LFH_SIG = ZipLong.LFH_SIG.getBytes();
    private static final byte[] LZERO = new byte[]{(byte) 0, (byte) 0, (byte) 0, (byte) 0};
    private static final byte[] ONE = ZipLong.getBytes(1);
    public static final int STORED = 0;
    private static final byte[] ZERO = new byte[]{(byte) 0, (byte) 0};
    static final byte[] ZIP64_EOCD_LOC_SIG = ZipLong.getBytes(117853008);
    static final byte[] ZIP64_EOCD_SIG = ZipLong.getBytes(101075792);
    private final byte[] buf;
    private long cdLength = 0;
    private long cdOffset = 0;
    private String comment = "";
    private final CRC32 crc = new CRC32();
    private UnicodeExtraFieldPolicy createUnicodeExtraFields;
    protected final Deflater def;
    private String encoding;
    private final List<ZipArchiveEntry> entries = new LinkedList();
    private CurrentEntry entry;
    private boolean fallbackToUTF8;
    protected boolean finished = false;
    private boolean hasCompressionLevelChanged = false;
    private boolean hasUsedZip64;
    private int level = -1;
    private int method = 8;
    private final Map<ZipArchiveEntry, Long> offsets = new HashMap();
    private final OutputStream out;
    private final RandomAccessFile raf;
    private boolean useUTF8Flag;
    private long written = 0;
    private Zip64Mode zip64Mode;
    private ZipEncoding zipEncoding;

    private static final class CurrentEntry {
        private long bytesRead;
        private boolean causedUseOfZip64;
        private long dataStart;
        private final ZipArchiveEntry entry;
        private boolean hasWritten;
        private long localDataStart;

        static /* synthetic */ long access$314(CurrentEntry currentEntry, long j) {
            long j2 = currentEntry.bytesRead + j;
            currentEntry.bytesRead = j2;
            return j2;
        }

        private CurrentEntry(ZipArchiveEntry zipArchiveEntry) {
            this.localDataStart = 0;
            this.dataStart = 0;
            this.bytesRead = 0;
            this.causedUseOfZip64 = false;
            this.entry = zipArchiveEntry;
        }
    }

    public static final class UnicodeExtraFieldPolicy {
        public static final UnicodeExtraFieldPolicy ALWAYS = new UnicodeExtraFieldPolicy("always");
        public static final UnicodeExtraFieldPolicy NEVER = new UnicodeExtraFieldPolicy("never");
        public static final UnicodeExtraFieldPolicy NOT_ENCODEABLE = new UnicodeExtraFieldPolicy("not encodeable");
        private final String name;

        private UnicodeExtraFieldPolicy(String str) {
            this.name = str;
        }

        public String toString() {
            return this.name;
        }
    }

    public ZipArchiveOutputStream(OutputStream outputStream) {
        String str = "UTF8";
        this.encoding = str;
        this.zipEncoding = ZipEncodingHelper.getZipEncoding(str);
        this.def = new Deflater(this.level, true);
        this.buf = new byte[512];
        this.useUTF8Flag = true;
        this.fallbackToUTF8 = false;
        this.createUnicodeExtraFields = UnicodeExtraFieldPolicy.NEVER;
        this.hasUsedZip64 = false;
        this.zip64Mode = Zip64Mode.AsNeeded;
        this.out = outputStream;
        this.raf = null;
    }

    public ZipArchiveOutputStream(java.io.File r7) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r6.<init>();
        r0 = 0;
        r6.finished = r0;
        r1 = "";
        r6.comment = r1;
        r1 = -1;
        r6.level = r1;
        r6.hasCompressionLevelChanged = r0;
        r1 = 8;
        r6.method = r1;
        r1 = new java.util.LinkedList;
        r1.<init>();
        r6.entries = r1;
        r1 = new java.util.zip.CRC32;
        r1.<init>();
        r6.crc = r1;
        r1 = 0;
        r6.written = r1;
        r6.cdOffset = r1;
        r6.cdLength = r1;
        r3 = new java.util.HashMap;
        r3.<init>();
        r6.offsets = r3;
        r3 = "UTF8";
        r6.encoding = r3;
        r3 = org.apache.commons.compress.archivers.zip.ZipEncodingHelper.getZipEncoding(r3);
        r6.zipEncoding = r3;
        r3 = new java.util.zip.Deflater;
        r4 = r6.level;
        r5 = 1;
        r3.<init>(r4, r5);
        r6.def = r3;
        r3 = 512; // 0x200 float:7.175E-43 double:2.53E-321;
        r3 = new byte[r3];
        r6.buf = r3;
        r6.useUTF8Flag = r5;
        r6.fallbackToUTF8 = r0;
        r3 = org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.UnicodeExtraFieldPolicy.NEVER;
        r6.createUnicodeExtraFields = r3;
        r6.hasUsedZip64 = r0;
        r0 = org.apache.commons.compress.archivers.zip.Zip64Mode.AsNeeded;
        r6.zip64Mode = r0;
        r0 = 0;
        r3 = new java.io.RandomAccessFile;	 Catch:{ IOException -> 0x0064 }
        r4 = "rw";	 Catch:{ IOException -> 0x0064 }
        r3.<init>(r7, r4);	 Catch:{ IOException -> 0x0064 }
        r3.setLength(r1);	 Catch:{ IOException -> 0x0065 }
        goto L_0x006f;
    L_0x0064:
        r3 = r0;
    L_0x0065:
        org.apache.commons.compress.utils.IOUtils.closeQuietly(r3);
        r1 = new java.io.FileOutputStream;
        r1.<init>(r7);
        r3 = r0;
        r0 = r1;
    L_0x006f:
        r6.out = r0;
        r6.raf = r3;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.<init>(java.io.File):void");
    }

    public boolean isSeekable() {
        return this.raf != null;
    }

    public void setEncoding(String str) {
        this.encoding = str;
        this.zipEncoding = ZipEncodingHelper.getZipEncoding(str);
        if (this.useUTF8Flag && ZipEncodingHelper.isUTF8(str) == null) {
            this.useUTF8Flag = null;
        }
    }

    public String getEncoding() {
        return this.encoding;
    }

    public void setUseLanguageEncodingFlag(boolean z) {
        z = z && ZipEncodingHelper.isUTF8(this.encoding);
        this.useUTF8Flag = z;
    }

    public void setCreateUnicodeExtraFields(UnicodeExtraFieldPolicy unicodeExtraFieldPolicy) {
        this.createUnicodeExtraFields = unicodeExtraFieldPolicy;
    }

    public void setFallbackToUTF8(boolean z) {
        this.fallbackToUTF8 = z;
    }

    public void setUseZip64(Zip64Mode zip64Mode) {
        this.zip64Mode = zip64Mode;
    }

    public void finish() throws IOException {
        if (this.finished) {
            throw new IOException("This archive has already been finished");
        } else if (this.entry == null) {
            this.cdOffset = this.written;
            for (ZipArchiveEntry writeCentralFileHeader : this.entries) {
                writeCentralFileHeader(writeCentralFileHeader);
            }
            this.cdLength = this.written - this.cdOffset;
            writeZip64CentralDirectory();
            writeCentralDirectoryEnd();
            this.offsets.clear();
            this.entries.clear();
            this.def.end();
            this.finished = true;
        } else {
            throw new IOException("This archive contains unclosed entries.");
        }
    }

    public void closeArchiveEntry() throws IOException {
        if (this.finished) {
            throw new IOException("Stream has already been finished");
        }
        CurrentEntry currentEntry = this.entry;
        if (currentEntry != null) {
            if (!currentEntry.hasWritten) {
                write(EMPTY, 0, 0);
            }
            flushDeflater();
            Zip64Mode effectiveZip64Mode = getEffectiveZip64Mode(this.entry.entry);
            long access$200 = this.written - this.entry.dataStart;
            long value = this.crc.getValue();
            this.crc.reset();
            boolean handleSizesAndCrc = handleSizesAndCrc(access$200, value, effectiveZip64Mode);
            if (this.raf != null) {
                rewriteSizesAndCrc(handleSizesAndCrc);
            }
            writeDataDescriptor(this.entry.entry);
            this.entry = null;
            return;
        }
        throw new IOException("No current entry to close");
    }

    private void flushDeflater() throws IOException {
        if (this.entry.entry.getMethod() == 8) {
            this.def.finish();
            while (!this.def.finished()) {
                deflate();
            }
        }
    }

    private boolean handleSizesAndCrc(long j, long j2, Zip64Mode zip64Mode) throws ZipException {
        if (this.entry.entry.getMethod() == 8) {
            this.entry.entry.setSize(this.entry.bytesRead);
            this.entry.entry.setCompressedSize(j);
            this.entry.entry.setCrc(j2);
            this.def.reset();
        } else if (this.raf == null) {
            String str = " instead of ";
            String str2 = ": ";
            if (this.entry.entry.getCrc() != j2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("bad CRC checksum for entry ");
                stringBuilder.append(this.entry.entry.getName());
                stringBuilder.append(str2);
                stringBuilder.append(Long.toHexString(this.entry.entry.getCrc()));
                stringBuilder.append(str);
                stringBuilder.append(Long.toHexString(j2));
                throw new ZipException(stringBuilder.toString());
            } else if (this.entry.entry.getSize() != j) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("bad size for entry ");
                stringBuilder2.append(this.entry.entry.getName());
                stringBuilder2.append(str2);
                stringBuilder2.append(this.entry.entry.getSize());
                stringBuilder2.append(str);
                stringBuilder2.append(j);
                throw new ZipException(stringBuilder2.toString());
            }
        } else {
            this.entry.entry.setSize(j);
            this.entry.entry.setCompressedSize(j);
            this.entry.entry.setCrc(j2);
        }
        if (zip64Mode != Zip64Mode.Always && this.entry.entry.getSize() < BodyPartID.bodyIdMax) {
            if (this.entry.entry.getCompressedSize() < BodyPartID.bodyIdMax) {
                j = null;
                if (j != null) {
                    if (zip64Mode != Zip64Mode.Never) {
                        throw new Zip64RequiredException(Zip64RequiredException.getEntryTooBigMessage(this.entry.entry));
                    }
                }
                return j;
            }
        }
        j = 1;
        if (j != null) {
            if (zip64Mode != Zip64Mode.Never) {
                throw new Zip64RequiredException(Zip64RequiredException.getEntryTooBigMessage(this.entry.entry));
            }
        }
        return j;
    }

    private void rewriteSizesAndCrc(boolean z) throws IOException {
        long filePointer = this.raf.getFilePointer();
        this.raf.seek(this.entry.localDataStart);
        writeOut(ZipLong.getBytes(this.entry.entry.getCrc()));
        if (hasZip64Extra(this.entry.entry)) {
            if (z) {
                writeOut(ZipLong.ZIP64_MAGIC.getBytes());
                writeOut(ZipLong.ZIP64_MAGIC.getBytes());
                if (hasZip64Extra(this.entry.entry)) {
                    this.raf.seek((((this.entry.localDataStart + 12) + 4) + ((long) getName(this.entry.entry).limit())) + 4);
                    writeOut(ZipEightByteInteger.getBytes(this.entry.entry.getSize()));
                    writeOut(ZipEightByteInteger.getBytes(this.entry.entry.getCompressedSize()));
                    if (!z) {
                        this.raf.seek(this.entry.localDataStart - 10);
                        writeOut(ZipShort.getBytes(true));
                        this.entry.entry.removeExtraField(Zip64ExtendedInformationExtraField.HEADER_ID);
                        this.entry.entry.setExtra();
                        if (this.entry.causedUseOfZip64) {
                            this.hasUsedZip64 = false;
                        }
                    }
                }
                this.raf.seek(filePointer);
            }
        }
        writeOut(ZipLong.getBytes(this.entry.entry.getCompressedSize()));
        writeOut(ZipLong.getBytes(this.entry.entry.getSize()));
        if (hasZip64Extra(this.entry.entry)) {
            this.raf.seek((((this.entry.localDataStart + 12) + 4) + ((long) getName(this.entry.entry).limit())) + 4);
            writeOut(ZipEightByteInteger.getBytes(this.entry.entry.getSize()));
            writeOut(ZipEightByteInteger.getBytes(this.entry.entry.getCompressedSize()));
            if (z) {
                this.raf.seek(this.entry.localDataStart - 10);
                writeOut(ZipShort.getBytes(true));
                this.entry.entry.removeExtraField(Zip64ExtendedInformationExtraField.HEADER_ID);
                this.entry.entry.setExtra();
                if (this.entry.causedUseOfZip64) {
                    this.hasUsedZip64 = false;
                }
            }
        }
        this.raf.seek(filePointer);
    }

    public void putArchiveEntry(ArchiveEntry archiveEntry) throws IOException {
        if (this.finished) {
            throw new IOException("Stream has already been finished");
        }
        if (this.entry != null) {
            closeArchiveEntry();
        }
        this.entry = new CurrentEntry((ZipArchiveEntry) archiveEntry);
        this.entries.add(this.entry.entry);
        setDefaults(this.entry.entry);
        archiveEntry = getEffectiveZip64Mode(this.entry.entry);
        validateSizeInformation(archiveEntry);
        if (shouldAddZip64Extra(this.entry.entry, archiveEntry) != null) {
            archiveEntry = getZip64Extra(this.entry.entry);
            ZipEightByteInteger zipEightByteInteger = ZipEightByteInteger.ZERO;
            if (this.entry.entry.getMethod() == 0 && this.entry.entry.getSize() != -1) {
                zipEightByteInteger = new ZipEightByteInteger(this.entry.entry.getSize());
            }
            archiveEntry.setSize(zipEightByteInteger);
            archiveEntry.setCompressedSize(zipEightByteInteger);
            this.entry.entry.setExtra();
        }
        if (this.entry.entry.getMethod() == 8 && this.hasCompressionLevelChanged != null) {
            this.def.setLevel(this.level);
            this.hasCompressionLevelChanged = null;
        }
        writeLocalFileHeader(this.entry.entry);
    }

    private void setDefaults(ZipArchiveEntry zipArchiveEntry) {
        if (zipArchiveEntry.getMethod() == -1) {
            zipArchiveEntry.setMethod(this.method);
        }
        if (zipArchiveEntry.getTime() == -1) {
            zipArchiveEntry.setTime(System.currentTimeMillis());
        }
    }

    private void validateSizeInformation(Zip64Mode zip64Mode) throws ZipException {
        if (this.entry.entry.getMethod() == 0 && this.raf == null) {
            if (this.entry.entry.getSize() == -1) {
                throw new ZipException("uncompressed size is required for STORED method when not writing to a file");
            } else if (this.entry.entry.getCrc() != -1) {
                this.entry.entry.setCompressedSize(this.entry.entry.getSize());
            } else {
                throw new ZipException("crc checksum is required for STORED method when not writing to a file");
            }
        }
        if ((this.entry.entry.getSize() >= BodyPartID.bodyIdMax || this.entry.entry.getCompressedSize() >= BodyPartID.bodyIdMax) && zip64Mode == Zip64Mode.Never) {
            throw new Zip64RequiredException(Zip64RequiredException.getEntryTooBigMessage(this.entry.entry));
        }
    }

    private boolean shouldAddZip64Extra(ZipArchiveEntry zipArchiveEntry, Zip64Mode zip64Mode) {
        if (zip64Mode != Zip64Mode.Always && zipArchiveEntry.getSize() < BodyPartID.bodyIdMax && zipArchiveEntry.getCompressedSize() < BodyPartID.bodyIdMax) {
            if (zipArchiveEntry.getSize() != -1 || this.raf == null || zip64Mode == Zip64Mode.Never) {
                return null;
            }
        }
        return true;
    }

    public void setComment(String str) {
        this.comment = str;
    }

    public void setLevel(int i) {
        if (i < -1 || i > 9) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid compression level: ");
            stringBuilder.append(i);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        this.hasCompressionLevelChanged = this.level != i;
        this.level = i;
    }

    public void setMethod(int i) {
        this.method = i;
    }

    public boolean canWriteEntryData(ArchiveEntry archiveEntry) {
        if (!(archiveEntry instanceof ZipArchiveEntry)) {
            return false;
        }
        ZipArchiveEntry zipArchiveEntry = (ZipArchiveEntry) archiveEntry;
        if (zipArchiveEntry.getMethod() == ZipMethod.IMPLODING.getCode() || zipArchiveEntry.getMethod() == ZipMethod.UNSHRINKING.getCode() || ZipUtil.canHandleEntryData(zipArchiveEntry) == null) {
            return false;
        }
        return true;
    }

    public void write(byte[] bArr, int i, int i2) throws IOException {
        CurrentEntry currentEntry = this.entry;
        if (currentEntry != null) {
            ZipUtil.checkRequestedFeatures(currentEntry.entry);
            this.entry.hasWritten = true;
            if (this.entry.entry.getMethod() == 8) {
                writeDeflated(bArr, i, i2);
            } else {
                writeOut(bArr, i, i2);
                this.written += (long) i2;
            }
            this.crc.update(bArr, i, i2);
            count(i2);
            return;
        }
        throw new IllegalStateException("No current entry");
    }

    private void writeDeflated(byte[] bArr, int i, int i2) throws IOException {
        if (i2 > 0 && !this.def.finished()) {
            CurrentEntry.access$314(this.entry, (long) i2);
            if (i2 <= 8192) {
                this.def.setInput(bArr, i, i2);
                deflateUntilInputIsNeeded();
                return;
            }
            int i3 = i2 / 8192;
            for (int i4 = 0; i4 < i3; i4++) {
                this.def.setInput(bArr, (i4 * 8192) + i, 8192);
                deflateUntilInputIsNeeded();
            }
            i3 *= 8192;
            if (i3 < i2) {
                this.def.setInput(bArr, i + i3, i2 - i3);
                deflateUntilInputIsNeeded();
            }
        }
    }

    public void close() throws IOException {
        if (!this.finished) {
            finish();
        }
        destroy();
    }

    public void flush() throws IOException {
        OutputStream outputStream = this.out;
        if (outputStream != null) {
            outputStream.flush();
        }
    }

    protected final void deflate() throws IOException {
        Deflater deflater = this.def;
        byte[] bArr = this.buf;
        int deflate = deflater.deflate(bArr, 0, bArr.length);
        if (deflate > 0) {
            writeOut(this.buf, 0, deflate);
            this.written += (long) deflate;
        }
    }

    protected void writeLocalFileHeader(ZipArchiveEntry zipArchiveEntry) throws IOException {
        boolean canEncode = this.zipEncoding.canEncode(zipArchiveEntry.getName());
        ByteBuffer name = getName(zipArchiveEntry);
        if (this.createUnicodeExtraFields != UnicodeExtraFieldPolicy.NEVER) {
            addUnicodeExtraFields(zipArchiveEntry, canEncode, name);
        }
        this.offsets.put(zipArchiveEntry, Long.valueOf(this.written));
        writeOut(LFH_SIG);
        this.written += 4;
        int method = zipArchiveEntry.getMethod();
        canEncode = !canEncode && this.fallbackToUTF8;
        writeVersionNeededToExtractAndGeneralPurposeBits(method, canEncode, hasZip64Extra(zipArchiveEntry));
        this.written += 4;
        writeOut(ZipShort.getBytes(method));
        this.written += 2;
        writeOut(ZipUtil.toDosTime(zipArchiveEntry.getTime()));
        this.written += 4;
        this.entry.localDataStart = this.written;
        if (method != 8) {
            if (this.raf == null) {
                writeOut(ZipLong.getBytes(zipArchiveEntry.getCrc()));
                byte[] bytes = ZipLong.ZIP64_MAGIC.getBytes();
                if (!hasZip64Extra(zipArchiveEntry)) {
                    bytes = ZipLong.getBytes(zipArchiveEntry.getSize());
                }
                writeOut(bytes);
                writeOut(bytes);
                this.written += 12;
                writeOut(ZipShort.getBytes(name.limit()));
                this.written += 2;
                zipArchiveEntry = zipArchiveEntry.getLocalFileDataExtra();
                writeOut(ZipShort.getBytes(zipArchiveEntry.length));
                this.written += 2;
                writeOut(name.array(), name.arrayOffset(), name.limit() - name.position());
                this.written += (long) name.limit();
                writeOut(zipArchiveEntry);
                this.written += (long) zipArchiveEntry.length;
                this.entry.dataStart = this.written;
            }
        }
        writeOut(LZERO);
        if (hasZip64Extra(this.entry.entry)) {
            writeOut(ZipLong.ZIP64_MAGIC.getBytes());
            writeOut(ZipLong.ZIP64_MAGIC.getBytes());
        } else {
            writeOut(LZERO);
            writeOut(LZERO);
        }
        this.written += 12;
        writeOut(ZipShort.getBytes(name.limit()));
        this.written += 2;
        zipArchiveEntry = zipArchiveEntry.getLocalFileDataExtra();
        writeOut(ZipShort.getBytes(zipArchiveEntry.length));
        this.written += 2;
        writeOut(name.array(), name.arrayOffset(), name.limit() - name.position());
        this.written += (long) name.limit();
        writeOut(zipArchiveEntry);
        this.written += (long) zipArchiveEntry.length;
        this.entry.dataStart = this.written;
    }

    private void addUnicodeExtraFields(ZipArchiveEntry zipArchiveEntry, boolean z, ByteBuffer byteBuffer) throws IOException {
        if (this.createUnicodeExtraFields == UnicodeExtraFieldPolicy.ALWAYS || !z) {
            zipArchiveEntry.addExtraField(new UnicodePathExtraField(zipArchiveEntry.getName(), byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit() - byteBuffer.position()));
        }
        z = zipArchiveEntry.getComment();
        if (z && "".equals(z) == null) {
            byteBuffer = this.zipEncoding.canEncode(z);
            if (this.createUnicodeExtraFields == UnicodeExtraFieldPolicy.ALWAYS || byteBuffer == null) {
                byteBuffer = getEntryEncoding(zipArchiveEntry).encode(z);
                zipArchiveEntry.addExtraField(new UnicodeCommentExtraField(z, byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit() - byteBuffer.position()));
            }
        }
    }

    protected void writeDataDescriptor(ZipArchiveEntry zipArchiveEntry) throws IOException {
        if (zipArchiveEntry.getMethod() != 8) {
            return;
        }
        if (this.raf == null) {
            writeOut(DD_SIG);
            writeOut(ZipLong.getBytes(zipArchiveEntry.getCrc()));
            int i = 4;
            if (hasZip64Extra(zipArchiveEntry)) {
                writeOut(ZipEightByteInteger.getBytes(zipArchiveEntry.getCompressedSize()));
                writeOut(ZipEightByteInteger.getBytes(zipArchiveEntry.getSize()));
                i = 8;
            } else {
                writeOut(ZipLong.getBytes(zipArchiveEntry.getCompressedSize()));
                writeOut(ZipLong.getBytes(zipArchiveEntry.getSize()));
            }
            this.written += (long) ((i * 2) + 8);
        }
    }

    protected void writeCentralFileHeader(ZipArchiveEntry zipArchiveEntry) throws IOException {
        boolean z;
        int method;
        ByteBuffer name;
        byte[] centralDirectoryExtra;
        String comment;
        ByteBuffer encode;
        writeOut(CFH_SIG);
        this.written += 4;
        long longValue = ((Long) this.offsets.get(zipArchiveEntry)).longValue();
        boolean z2 = false;
        if (!hasZip64Extra(zipArchiveEntry) && zipArchiveEntry.getCompressedSize() < BodyPartID.bodyIdMax && zipArchiveEntry.getSize() < BodyPartID.bodyIdMax) {
            if (longValue < BodyPartID.bodyIdMax) {
                z = false;
                if (z) {
                    if (this.zip64Mode != Zip64Mode.Never) {
                        throw new Zip64RequiredException("archive's size exceeds the limit of 4GByte.");
                    }
                }
                handleZip64Extra(zipArchiveEntry, longValue, z);
                writeOut(ZipShort.getBytes((zipArchiveEntry.getPlatform() << 8) | (this.hasUsedZip64 ? 20 : 45)));
                this.written += 2;
                method = zipArchiveEntry.getMethod();
                if (!this.zipEncoding.canEncode(zipArchiveEntry.getName()) && this.fallbackToUTF8) {
                    z2 = true;
                }
                writeVersionNeededToExtractAndGeneralPurposeBits(method, z2, z);
                this.written += 4;
                writeOut(ZipShort.getBytes(method));
                this.written += 2;
                writeOut(ZipUtil.toDosTime(zipArchiveEntry.getTime()));
                this.written += 4;
                writeOut(ZipLong.getBytes(zipArchiveEntry.getCrc()));
                if (zipArchiveEntry.getCompressedSize() < BodyPartID.bodyIdMax) {
                    if (zipArchiveEntry.getSize() >= BodyPartID.bodyIdMax) {
                        writeOut(ZipLong.getBytes(zipArchiveEntry.getCompressedSize()));
                        writeOut(ZipLong.getBytes(zipArchiveEntry.getSize()));
                        this.written += 12;
                        name = getName(zipArchiveEntry);
                        writeOut(ZipShort.getBytes(name.limit()));
                        this.written += 2;
                        centralDirectoryExtra = zipArchiveEntry.getCentralDirectoryExtra();
                        writeOut(ZipShort.getBytes(centralDirectoryExtra.length));
                        this.written += 2;
                        comment = zipArchiveEntry.getComment();
                        if (comment == null) {
                            comment = "";
                        }
                        encode = getEntryEncoding(zipArchiveEntry).encode(comment);
                        writeOut(ZipShort.getBytes(encode.limit()));
                        this.written += 2;
                        writeOut(ZERO);
                        this.written += 2;
                        writeOut(ZipShort.getBytes(zipArchiveEntry.getInternalAttributes()));
                        this.written += 2;
                        writeOut(ZipLong.getBytes(zipArchiveEntry.getExternalAttributes()));
                        this.written += 4;
                        writeOut(ZipLong.getBytes(Math.min(longValue, BodyPartID.bodyIdMax)));
                        this.written += 4;
                        writeOut(name.array(), name.arrayOffset(), name.limit() - name.position());
                        this.written += (long) name.limit();
                        writeOut(centralDirectoryExtra);
                        this.written += (long) centralDirectoryExtra.length;
                        writeOut(encode.array(), encode.arrayOffset(), encode.limit() - encode.position());
                        this.written += (long) encode.limit();
                    }
                }
                writeOut(ZipLong.ZIP64_MAGIC.getBytes());
                writeOut(ZipLong.ZIP64_MAGIC.getBytes());
                this.written += 12;
                name = getName(zipArchiveEntry);
                writeOut(ZipShort.getBytes(name.limit()));
                this.written += 2;
                centralDirectoryExtra = zipArchiveEntry.getCentralDirectoryExtra();
                writeOut(ZipShort.getBytes(centralDirectoryExtra.length));
                this.written += 2;
                comment = zipArchiveEntry.getComment();
                if (comment == null) {
                    comment = "";
                }
                encode = getEntryEncoding(zipArchiveEntry).encode(comment);
                writeOut(ZipShort.getBytes(encode.limit()));
                this.written += 2;
                writeOut(ZERO);
                this.written += 2;
                writeOut(ZipShort.getBytes(zipArchiveEntry.getInternalAttributes()));
                this.written += 2;
                writeOut(ZipLong.getBytes(zipArchiveEntry.getExternalAttributes()));
                this.written += 4;
                writeOut(ZipLong.getBytes(Math.min(longValue, BodyPartID.bodyIdMax)));
                this.written += 4;
                writeOut(name.array(), name.arrayOffset(), name.limit() - name.position());
                this.written += (long) name.limit();
                writeOut(centralDirectoryExtra);
                this.written += (long) centralDirectoryExtra.length;
                writeOut(encode.array(), encode.arrayOffset(), encode.limit() - encode.position());
                this.written += (long) encode.limit();
            }
        }
        z = true;
        if (z) {
            if (this.zip64Mode != Zip64Mode.Never) {
                throw new Zip64RequiredException("archive's size exceeds the limit of 4GByte.");
            }
        }
        handleZip64Extra(zipArchiveEntry, longValue, z);
        if (this.hasUsedZip64) {
        }
        writeOut(ZipShort.getBytes((zipArchiveEntry.getPlatform() << 8) | (this.hasUsedZip64 ? 20 : 45)));
        this.written += 2;
        method = zipArchiveEntry.getMethod();
        z2 = true;
        writeVersionNeededToExtractAndGeneralPurposeBits(method, z2, z);
        this.written += 4;
        writeOut(ZipShort.getBytes(method));
        this.written += 2;
        writeOut(ZipUtil.toDosTime(zipArchiveEntry.getTime()));
        this.written += 4;
        writeOut(ZipLong.getBytes(zipArchiveEntry.getCrc()));
        if (zipArchiveEntry.getCompressedSize() < BodyPartID.bodyIdMax) {
            if (zipArchiveEntry.getSize() >= BodyPartID.bodyIdMax) {
                writeOut(ZipLong.getBytes(zipArchiveEntry.getCompressedSize()));
                writeOut(ZipLong.getBytes(zipArchiveEntry.getSize()));
                this.written += 12;
                name = getName(zipArchiveEntry);
                writeOut(ZipShort.getBytes(name.limit()));
                this.written += 2;
                centralDirectoryExtra = zipArchiveEntry.getCentralDirectoryExtra();
                writeOut(ZipShort.getBytes(centralDirectoryExtra.length));
                this.written += 2;
                comment = zipArchiveEntry.getComment();
                if (comment == null) {
                    comment = "";
                }
                encode = getEntryEncoding(zipArchiveEntry).encode(comment);
                writeOut(ZipShort.getBytes(encode.limit()));
                this.written += 2;
                writeOut(ZERO);
                this.written += 2;
                writeOut(ZipShort.getBytes(zipArchiveEntry.getInternalAttributes()));
                this.written += 2;
                writeOut(ZipLong.getBytes(zipArchiveEntry.getExternalAttributes()));
                this.written += 4;
                writeOut(ZipLong.getBytes(Math.min(longValue, BodyPartID.bodyIdMax)));
                this.written += 4;
                writeOut(name.array(), name.arrayOffset(), name.limit() - name.position());
                this.written += (long) name.limit();
                writeOut(centralDirectoryExtra);
                this.written += (long) centralDirectoryExtra.length;
                writeOut(encode.array(), encode.arrayOffset(), encode.limit() - encode.position());
                this.written += (long) encode.limit();
            }
        }
        writeOut(ZipLong.ZIP64_MAGIC.getBytes());
        writeOut(ZipLong.ZIP64_MAGIC.getBytes());
        this.written += 12;
        name = getName(zipArchiveEntry);
        writeOut(ZipShort.getBytes(name.limit()));
        this.written += 2;
        centralDirectoryExtra = zipArchiveEntry.getCentralDirectoryExtra();
        writeOut(ZipShort.getBytes(centralDirectoryExtra.length));
        this.written += 2;
        comment = zipArchiveEntry.getComment();
        if (comment == null) {
            comment = "";
        }
        encode = getEntryEncoding(zipArchiveEntry).encode(comment);
        writeOut(ZipShort.getBytes(encode.limit()));
        this.written += 2;
        writeOut(ZERO);
        this.written += 2;
        writeOut(ZipShort.getBytes(zipArchiveEntry.getInternalAttributes()));
        this.written += 2;
        writeOut(ZipLong.getBytes(zipArchiveEntry.getExternalAttributes()));
        this.written += 4;
        writeOut(ZipLong.getBytes(Math.min(longValue, BodyPartID.bodyIdMax)));
        this.written += 4;
        writeOut(name.array(), name.arrayOffset(), name.limit() - name.position());
        this.written += (long) name.limit();
        writeOut(centralDirectoryExtra);
        this.written += (long) centralDirectoryExtra.length;
        writeOut(encode.array(), encode.arrayOffset(), encode.limit() - encode.position());
        this.written += (long) encode.limit();
    }

    private void handleZip64Extra(ZipArchiveEntry zipArchiveEntry, long j, boolean z) {
        if (z) {
            z = getZip64Extra(zipArchiveEntry);
            if (zipArchiveEntry.getCompressedSize() < BodyPartID.bodyIdMax) {
                if (zipArchiveEntry.getSize() < BodyPartID.bodyIdMax) {
                    z.setCompressedSize(null);
                    z.setSize(null);
                    if (j >= BodyPartID.bodyIdMax) {
                        z.setRelativeHeaderOffset(new ZipEightByteInteger(j));
                    }
                    zipArchiveEntry.setExtra();
                }
            }
            z.setCompressedSize(new ZipEightByteInteger(zipArchiveEntry.getCompressedSize()));
            z.setSize(new ZipEightByteInteger(zipArchiveEntry.getSize()));
            if (j >= BodyPartID.bodyIdMax) {
                z.setRelativeHeaderOffset(new ZipEightByteInteger(j));
            }
            zipArchiveEntry.setExtra();
        }
    }

    protected void writeCentralDirectoryEnd() throws IOException {
        writeOut(EOCD_SIG);
        writeOut(ZERO);
        writeOut(ZERO);
        int size = this.entries.size();
        if (size > 65535) {
            if (this.zip64Mode == Zip64Mode.Never) {
                throw new Zip64RequiredException("archive contains more than 65535 entries.");
            }
        }
        if (this.cdOffset > BodyPartID.bodyIdMax) {
            if (this.zip64Mode == Zip64Mode.Never) {
                throw new Zip64RequiredException("archive's size exceeds the limit of 4GByte.");
            }
        }
        byte[] bytes = ZipShort.getBytes(Math.min(size, 65535));
        writeOut(bytes);
        writeOut(bytes);
        writeOut(ZipLong.getBytes(Math.min(this.cdLength, BodyPartID.bodyIdMax)));
        writeOut(ZipLong.getBytes(Math.min(this.cdOffset, BodyPartID.bodyIdMax)));
        ByteBuffer encode = this.zipEncoding.encode(this.comment);
        writeOut(ZipShort.getBytes(encode.limit()));
        writeOut(encode.array(), encode.arrayOffset(), encode.limit() - encode.position());
    }

    protected void writeZip64CentralDirectory() throws IOException {
        if (this.zip64Mode != Zip64Mode.Never) {
            if (!this.hasUsedZip64 && (this.cdOffset >= BodyPartID.bodyIdMax || this.cdLength >= BodyPartID.bodyIdMax || this.entries.size() >= 65535)) {
                this.hasUsedZip64 = true;
            }
            if (this.hasUsedZip64) {
                long j = this.written;
                writeOut(ZIP64_EOCD_SIG);
                writeOut(ZipEightByteInteger.getBytes(44));
                writeOut(ZipShort.getBytes(45));
                writeOut(ZipShort.getBytes(45));
                writeOut(LZERO);
                writeOut(LZERO);
                byte[] bytes = ZipEightByteInteger.getBytes((long) this.entries.size());
                writeOut(bytes);
                writeOut(bytes);
                writeOut(ZipEightByteInteger.getBytes(this.cdLength));
                writeOut(ZipEightByteInteger.getBytes(this.cdOffset));
                writeOut(ZIP64_EOCD_LOC_SIG);
                writeOut(LZERO);
                writeOut(ZipEightByteInteger.getBytes(j));
                writeOut(ONE);
            }
        }
    }

    protected final void writeOut(byte[] bArr) throws IOException {
        writeOut(bArr, 0, bArr.length);
    }

    protected final void writeOut(byte[] bArr, int i, int i2) throws IOException {
        RandomAccessFile randomAccessFile = this.raf;
        if (randomAccessFile != null) {
            randomAccessFile.write(bArr, i, i2);
        } else {
            this.out.write(bArr, i, i2);
        }
    }

    private void deflateUntilInputIsNeeded() throws IOException {
        while (!this.def.needsInput()) {
            deflate();
        }
    }

    private void writeVersionNeededToExtractAndGeneralPurposeBits(int i, boolean z, boolean z2) throws IOException {
        GeneralPurposeBit generalPurposeBit = new GeneralPurposeBit();
        if (!this.useUTF8Flag) {
            if (!z) {
                z = false;
                generalPurposeBit.useUTF8ForNames(z);
                if (i == true || this.raf != 0) {
                    i = 10;
                } else {
                    i = 20;
                    generalPurposeBit.useDataDescriptor(true);
                }
                if (z2) {
                    i = 45;
                }
                writeOut(ZipShort.getBytes(i));
                writeOut(generalPurposeBit.encode());
            }
        }
        z = true;
        generalPurposeBit.useUTF8ForNames(z);
        if (i == true) {
        }
        i = 10;
        if (z2) {
            i = 45;
        }
        writeOut(ZipShort.getBytes(i));
        writeOut(generalPurposeBit.encode());
    }

    public ArchiveEntry createArchiveEntry(File file, String str) throws IOException {
        if (!this.finished) {
            return new ZipArchiveEntry(file, str);
        }
        throw new IOException("Stream has already been finished");
    }

    private Zip64ExtendedInformationExtraField getZip64Extra(ZipArchiveEntry zipArchiveEntry) {
        CurrentEntry currentEntry = this.entry;
        if (currentEntry != null) {
            currentEntry.causedUseOfZip64 = this.hasUsedZip64 ^ true;
        }
        this.hasUsedZip64 = true;
        Object obj = (Zip64ExtendedInformationExtraField) zipArchiveEntry.getExtraField(Zip64ExtendedInformationExtraField.HEADER_ID);
        if (obj == null) {
            obj = new Zip64ExtendedInformationExtraField();
        }
        zipArchiveEntry.addAsFirstExtraField(obj);
        return obj;
    }

    private boolean hasZip64Extra(ZipArchiveEntry zipArchiveEntry) {
        return zipArchiveEntry.getExtraField(Zip64ExtendedInformationExtraField.HEADER_ID) != null ? true : null;
    }

    private Zip64Mode getEffectiveZip64Mode(ZipArchiveEntry zipArchiveEntry) {
        if (this.zip64Mode == Zip64Mode.AsNeeded && this.raf == null && zipArchiveEntry.getMethod() == 8) {
            if (zipArchiveEntry.getSize() == -1) {
                return Zip64Mode.Never;
            }
        }
        return this.zip64Mode;
    }

    private ZipEncoding getEntryEncoding(ZipArchiveEntry zipArchiveEntry) {
        return (this.zipEncoding.canEncode(zipArchiveEntry.getName()) != null || this.fallbackToUTF8 == null) ? this.zipEncoding : ZipEncodingHelper.UTF8_ZIP_ENCODING;
    }

    private ByteBuffer getName(ZipArchiveEntry zipArchiveEntry) throws IOException {
        return getEntryEncoding(zipArchiveEntry).encode(zipArchiveEntry.getName());
    }

    void destroy() throws IOException {
        RandomAccessFile randomAccessFile = this.raf;
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
        OutputStream outputStream = this.out;
        if (outputStream != null) {
            outputStream.close();
        }
    }
}
