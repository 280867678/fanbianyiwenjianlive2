package org.apache.commons.compress.archivers.dump;

import com.seven.movie.common.utils.IOUtils;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Stack;
import org.apache.commons.compress.archivers.ArchiveException;
import org.apache.commons.compress.archivers.ArchiveInputStream;
import org.apache.commons.compress.archivers.dump.DumpArchiveConstants.SEGMENT_TYPE;
import org.apache.commons.compress.archivers.zip.ZipEncoding;
import org.apache.commons.compress.archivers.zip.ZipEncodingHelper;

public class DumpArchiveInputStream extends ArchiveInputStream {
    private DumpArchiveEntry active;
    private byte[] blockBuffer;
    private final ZipEncoding encoding;
    private long entryOffset;
    private long entrySize;
    private long filepos;
    private boolean hasHitEOF;
    private boolean isClosed;
    private final Map<Integer, Dirent> names;
    private final Map<Integer, DumpArchiveEntry> pending;
    private Queue<DumpArchiveEntry> queue;
    protected TapeInputStream raw;
    private final byte[] readBuf;
    private int readIdx;
    private int recordOffset;
    private DumpArchiveSummary summary;

    public DumpArchiveInputStream(InputStream inputStream) throws ArchiveException {
        this(inputStream, null);
    }

    public DumpArchiveInputStream(InputStream inputStream, String str) throws ArchiveException {
        this.readBuf = new byte[1024];
        this.names = new HashMap();
        this.pending = new HashMap();
        this.raw = new TapeInputStream(inputStream);
        this.hasHitEOF = null;
        this.encoding = ZipEncodingHelper.getZipEncoding(str);
        try {
            inputStream = this.raw.readRecord();
            if (DumpArchiveUtil.verify(inputStream) != null) {
                this.summary = new DumpArchiveSummary(inputStream, this.encoding);
                this.raw.resetBlockSize(this.summary.getNTRec(), this.summary.isCompressed());
                this.blockBuffer = new byte[4096];
                readCLRI();
                readBITS();
                this.names.put(Integer.valueOf(2), new Dirent(2, 2, 4, "."));
                this.queue = new PriorityQueue(10, new Comparator<DumpArchiveEntry>() {
                    public int compare(DumpArchiveEntry dumpArchiveEntry, DumpArchiveEntry dumpArchiveEntry2) {
                        if (dumpArchiveEntry.getOriginalName() != null) {
                            if (dumpArchiveEntry2.getOriginalName() != null) {
                                return dumpArchiveEntry.getOriginalName().compareTo(dumpArchiveEntry2.getOriginalName());
                            }
                        }
                        return Integer.MAX_VALUE;
                    }
                });
                return;
            }
            throw new UnrecognizedFormatException();
        } catch (InputStream inputStream2) {
            throw new ArchiveException(inputStream2.getMessage(), inputStream2);
        }
    }

    @Deprecated
    public int getCount() {
        return (int) getBytesRead();
    }

    public long getBytesRead() {
        return this.raw.getBytesRead();
    }

    public DumpArchiveSummary getSummary() {
        return this.summary;
    }

    private void readCLRI() throws IOException {
        byte[] readRecord = this.raw.readRecord();
        if (DumpArchiveUtil.verify(readRecord)) {
            this.active = DumpArchiveEntry.parse(readRecord);
            if (SEGMENT_TYPE.CLRI != this.active.getHeaderType()) {
                throw new InvalidFormatException();
            } else if (this.raw.skip((long) (this.active.getHeaderCount() * 1024)) != -1) {
                this.readIdx = this.active.getHeaderCount();
                return;
            } else {
                throw new EOFException();
            }
        }
        throw new InvalidFormatException();
    }

    private void readBITS() throws IOException {
        byte[] readRecord = this.raw.readRecord();
        if (DumpArchiveUtil.verify(readRecord)) {
            this.active = DumpArchiveEntry.parse(readRecord);
            if (SEGMENT_TYPE.BITS != this.active.getHeaderType()) {
                throw new InvalidFormatException();
            } else if (this.raw.skip((long) (this.active.getHeaderCount() * 1024)) != -1) {
                this.readIdx = this.active.getHeaderCount();
                return;
            } else {
                throw new EOFException();
            }
        }
        throw new InvalidFormatException();
    }

    public DumpArchiveEntry getNextDumpEntry() throws IOException {
        return getNextEntry();
    }

    public DumpArchiveEntry getNextEntry() throws IOException {
        if (!this.queue.isEmpty()) {
            return (DumpArchiveEntry) this.queue.remove();
        }
        DumpArchiveEntry dumpArchiveEntry = null;
        String str = dumpArchiveEntry;
        while (dumpArchiveEntry == null) {
            if (this.hasHitEOF) {
                return null;
            }
            while (this.readIdx < this.active.getHeaderCount()) {
                dumpArchiveEntry = this.active;
                int i = this.readIdx;
                this.readIdx = i + 1;
                if (!dumpArchiveEntry.isSparseRecord(i)) {
                    if (this.raw.skip(1024) == -1) {
                        throw new EOFException();
                    }
                }
            }
            this.readIdx = 0;
            this.filepos = this.raw.getBytesRead();
            byte[] readRecord = this.raw.readRecord();
            if (DumpArchiveUtil.verify(readRecord)) {
                this.active = DumpArchiveEntry.parse(readRecord);
                while (SEGMENT_TYPE.ADDR == this.active.getHeaderType()) {
                    if (this.raw.skip((long) ((this.active.getHeaderCount() - this.active.getHeaderHoles()) * 1024)) != -1) {
                        this.filepos = this.raw.getBytesRead();
                        readRecord = this.raw.readRecord();
                        if (DumpArchiveUtil.verify(readRecord)) {
                            this.active = DumpArchiveEntry.parse(readRecord);
                        } else {
                            throw new InvalidFormatException();
                        }
                    }
                    throw new EOFException();
                }
                if (SEGMENT_TYPE.END == this.active.getHeaderType()) {
                    this.hasHitEOF = true;
                    return null;
                }
                DumpArchiveEntry dumpArchiveEntry2 = this.active;
                if (dumpArchiveEntry2.isDirectory()) {
                    readDirectoryEntry(this.active);
                    this.entryOffset = 0;
                    this.entrySize = 0;
                    this.readIdx = this.active.getHeaderCount();
                } else {
                    this.entryOffset = 0;
                    this.entrySize = this.active.getEntrySize();
                    this.readIdx = 0;
                }
                this.recordOffset = this.readBuf.length;
                String path = getPath(dumpArchiveEntry2);
                if (path == null) {
                    dumpArchiveEntry2 = null;
                }
                DumpArchiveEntry dumpArchiveEntry3 = dumpArchiveEntry2;
                str = path;
                dumpArchiveEntry = dumpArchiveEntry3;
            } else {
                throw new InvalidFormatException();
            }
        }
        dumpArchiveEntry.setName(str);
        dumpArchiveEntry.setSimpleName(((Dirent) this.names.get(Integer.valueOf(dumpArchiveEntry.getIno()))).getName());
        dumpArchiveEntry.setOffset(this.filepos);
        return dumpArchiveEntry;
    }

    private void readDirectoryEntry(DumpArchiveEntry dumpArchiveEntry) throws IOException {
        long entrySize = dumpArchiveEntry.getEntrySize();
        Object obj = 1;
        while (true) {
            if (obj == null) {
                if (SEGMENT_TYPE.ADDR != dumpArchiveEntry.getHeaderType()) {
                    return;
                }
            }
            if (obj == null) {
                this.raw.readRecord();
            }
            if (!this.names.containsKey(Integer.valueOf(dumpArchiveEntry.getIno())) && SEGMENT_TYPE.INODE == dumpArchiveEntry.getHeaderType()) {
                this.pending.put(Integer.valueOf(dumpArchiveEntry.getIno()), dumpArchiveEntry);
            }
            int headerCount = dumpArchiveEntry.getHeaderCount() * 1024;
            if (this.blockBuffer.length < headerCount) {
                this.blockBuffer = new byte[headerCount];
            }
            if (this.raw.read(this.blockBuffer, 0, headerCount) == headerCount) {
                int i = 0;
                while (i < headerCount - 8 && ((long) i) < entrySize - 8) {
                    int convert32 = DumpArchiveUtil.convert32(this.blockBuffer, i);
                    int convert16 = DumpArchiveUtil.convert16(this.blockBuffer, i + 4);
                    byte[] bArr = this.blockBuffer;
                    byte b = bArr[i + 6];
                    String decode = DumpArchiveUtil.decode(this.encoding, bArr, i + 8, bArr[i + 7]);
                    if (!".".equals(decode)) {
                        if (!"..".equals(decode)) {
                            this.names.put(Integer.valueOf(convert32), new Dirent(convert32, dumpArchiveEntry.getIno(), b, decode));
                            for (Entry entry : this.pending.entrySet()) {
                                String path = getPath((DumpArchiveEntry) entry.getValue());
                                if (path != null) {
                                    ((DumpArchiveEntry) entry.getValue()).setName(path);
                                    ((DumpArchiveEntry) entry.getValue()).setSimpleName(((Dirent) this.names.get(entry.getKey())).getName());
                                    this.queue.add(entry.getValue());
                                }
                            }
                            for (DumpArchiveEntry ino : this.queue) {
                                this.pending.remove(Integer.valueOf(ino.getIno()));
                            }
                        }
                    }
                    i += convert16;
                }
                dumpArchiveEntry = this.raw.peek();
                if (DumpArchiveUtil.verify(dumpArchiveEntry)) {
                    dumpArchiveEntry = DumpArchiveEntry.parse(dumpArchiveEntry);
                    entrySize -= 1024;
                    obj = null;
                } else {
                    throw new InvalidFormatException();
                }
            }
            throw new EOFException();
        }
    }

    private String getPath(DumpArchiveEntry dumpArchiveEntry) {
        Stack stack = new Stack();
        int ino = dumpArchiveEntry.getIno();
        while (this.names.containsKey(Integer.valueOf(ino))) {
            Dirent dirent = (Dirent) this.names.get(Integer.valueOf(ino));
            stack.push(dirent.getName());
            if (dirent.getIno() == dirent.getParentIno()) {
                break;
            }
            ino = dirent.getParentIno();
        }
        stack.clear();
        if (stack.isEmpty()) {
            this.pending.put(Integer.valueOf(dumpArchiveEntry.getIno()), dumpArchiveEntry);
            return null;
        }
        dumpArchiveEntry = new StringBuilder((String) stack.pop());
        while (!stack.isEmpty()) {
            dumpArchiveEntry.append(IOUtils.DIR_SEPARATOR_UNIX);
            dumpArchiveEntry.append((String) stack.pop());
        }
        return dumpArchiveEntry.toString();
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (!(this.hasHitEOF || this.isClosed)) {
            long j = this.entryOffset;
            long j2 = this.entrySize;
            if (j < j2) {
                if (this.active != null) {
                    if (((long) i2) + j > j2) {
                        i2 = (int) (j2 - j);
                    }
                    int i3 = i;
                    i = 0;
                    while (i2 > 0) {
                        byte[] bArr2 = this.readBuf;
                        int length = bArr2.length;
                        int i4 = this.recordOffset;
                        int length2 = i2 > length - i4 ? bArr2.length - i4 : i2;
                        length = this.recordOffset;
                        i4 = length + length2;
                        Object obj = this.readBuf;
                        if (i4 <= obj.length) {
                            System.arraycopy(obj, length, bArr, i3, length2);
                            i += length2;
                            this.recordOffset += length2;
                            i2 -= length2;
                            i3 += length2;
                        }
                        if (i2 > 0) {
                            if (this.readIdx >= 512) {
                                bArr2 = this.raw.readRecord();
                                if (DumpArchiveUtil.verify(bArr2)) {
                                    this.active = DumpArchiveEntry.parse(bArr2);
                                    this.readIdx = 0;
                                } else {
                                    throw new InvalidFormatException();
                                }
                            }
                            DumpArchiveEntry dumpArchiveEntry = this.active;
                            length = this.readIdx;
                            this.readIdx = length + 1;
                            if (dumpArchiveEntry.isSparseRecord(length)) {
                                Arrays.fill(this.readBuf, (byte) 0);
                            } else {
                                TapeInputStream tapeInputStream = this.raw;
                                byte[] bArr3 = this.readBuf;
                                if (tapeInputStream.read(bArr3, 0, bArr3.length) != this.readBuf.length) {
                                    throw new EOFException();
                                }
                            }
                            this.recordOffset = 0;
                        }
                    }
                    this.entryOffset += (long) i;
                    return i;
                }
                throw new IllegalStateException("No current dump entry");
            }
        }
        return -1;
    }

    public void close() throws IOException {
        if (!this.isClosed) {
            this.isClosed = true;
            this.raw.close();
        }
    }

    public static boolean matches(byte[] bArr, int i) {
        boolean z = false;
        if (i < 32) {
            return false;
        }
        if (i >= 1024) {
            return DumpArchiveUtil.verify(bArr);
        }
        if (DumpArchiveConstants.NFS_MAGIC == DumpArchiveUtil.convert32(bArr, 24)) {
            z = true;
        }
        return z;
    }
}
