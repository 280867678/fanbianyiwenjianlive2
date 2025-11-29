package org.apache.commons.compress.archivers.sevenz;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.zip.CRC32;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.utils.CharsetNames;
import org.apache.commons.compress.utils.CountingOutputStream;
import org.bouncycastle.asn1.cmc.BodyPartID;

public class SevenZOutputFile implements Closeable {
    private CountingOutputStream[] additionalCountingStreams;
    private final Map<SevenZArchiveEntry, long[]> additionalSizes = new HashMap();
    private final CRC32 compressedCrc32 = new CRC32();
    private Iterable<? extends SevenZMethodConfiguration> contentMethods = Collections.singletonList(new SevenZMethodConfiguration(SevenZMethod.LZMA2));
    private final CRC32 crc32 = new CRC32();
    private CountingOutputStream currentOutputStream;
    private final RandomAccessFile file;
    private long fileBytesWritten = 0;
    private final List<SevenZArchiveEntry> files = new ArrayList();
    private boolean finished = false;
    private int numNonEmptyStreams = 0;

    private class OutputStreamWrapper extends OutputStream {
        public void close() throws IOException {
        }

        public void flush() throws IOException {
        }

        private OutputStreamWrapper() {
        }

        public void write(int i) throws IOException {
            SevenZOutputFile.this.file.write(i);
            SevenZOutputFile.this.compressedCrc32.update(i);
            SevenZOutputFile.this.fileBytesWritten = 1 + SevenZOutputFile.this.fileBytesWritten;
        }

        public void write(byte[] bArr) throws IOException {
            write(bArr, 0, bArr.length);
        }

        public void write(byte[] bArr, int i, int i2) throws IOException {
            SevenZOutputFile.this.file.write(bArr, i, i2);
            SevenZOutputFile.this.compressedCrc32.update(bArr, i, i2);
            SevenZOutputFile.access$414(SevenZOutputFile.this, (long) i2);
        }
    }

    static /* synthetic */ long access$414(SevenZOutputFile sevenZOutputFile, long j) {
        long j2 = sevenZOutputFile.fileBytesWritten + j;
        sevenZOutputFile.fileBytesWritten = j2;
        return j2;
    }

    public SevenZOutputFile(File file) throws IOException {
        this.file = new RandomAccessFile(file, "rw");
        this.file.seek(32);
    }

    public void setContentCompression(SevenZMethod sevenZMethod) {
        setContentMethods(Collections.singletonList(new SevenZMethodConfiguration(sevenZMethod)));
    }

    public void setContentMethods(Iterable<? extends SevenZMethodConfiguration> iterable) {
        this.contentMethods = reverse(iterable);
    }

    public void close() throws IOException {
        if (!this.finished) {
            finish();
        }
        this.file.close();
    }

    public SevenZArchiveEntry createArchiveEntry(File file, String str) throws IOException {
        SevenZArchiveEntry sevenZArchiveEntry = new SevenZArchiveEntry();
        sevenZArchiveEntry.setDirectory(file.isDirectory());
        sevenZArchiveEntry.setName(str);
        sevenZArchiveEntry.setLastModifiedDate(new Date(file.lastModified()));
        return sevenZArchiveEntry;
    }

    public void putArchiveEntry(ArchiveEntry archiveEntry) throws IOException {
        this.files.add((SevenZArchiveEntry) archiveEntry);
    }

    public void closeArchiveEntry() throws IOException {
        FilterOutputStream filterOutputStream = this.currentOutputStream;
        if (filterOutputStream != null) {
            filterOutputStream.flush();
            this.currentOutputStream.close();
        }
        List list = this.files;
        SevenZArchiveEntry sevenZArchiveEntry = (SevenZArchiveEntry) list.get(list.size() - 1);
        int i = 0;
        if (this.fileBytesWritten > 0) {
            sevenZArchiveEntry.setHasStream(true);
            this.numNonEmptyStreams++;
            sevenZArchiveEntry.setSize(this.currentOutputStream.getBytesWritten());
            sevenZArchiveEntry.setCompressedSize(this.fileBytesWritten);
            sevenZArchiveEntry.setCrcValue(this.crc32.getValue());
            sevenZArchiveEntry.setCompressedCrcValue(this.compressedCrc32.getValue());
            sevenZArchiveEntry.setHasCrc(true);
            CountingOutputStream[] countingOutputStreamArr = this.additionalCountingStreams;
            if (countingOutputStreamArr != null) {
                Object obj = new long[countingOutputStreamArr.length];
                while (true) {
                    CountingOutputStream[] countingOutputStreamArr2 = this.additionalCountingStreams;
                    if (i >= countingOutputStreamArr2.length) {
                        break;
                    }
                    obj[i] = countingOutputStreamArr2[i].getBytesWritten();
                    i++;
                }
                this.additionalSizes.put(sevenZArchiveEntry, obj);
            }
        } else {
            sevenZArchiveEntry.setHasStream(false);
            sevenZArchiveEntry.setSize(0);
            sevenZArchiveEntry.setCompressedSize(0);
            sevenZArchiveEntry.setHasCrc(false);
        }
        this.currentOutputStream = null;
        this.additionalCountingStreams = null;
        this.crc32.reset();
        this.compressedCrc32.reset();
        this.fileBytesWritten = 0;
    }

    public void write(int i) throws IOException {
        getCurrentOutputStream().write(i);
    }

    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (i2 > 0) {
            getCurrentOutputStream().write(bArr, i, i2);
        }
    }

    public void finish() throws IOException {
        if (this.finished) {
            throw new IOException("This archive has already been finished");
        }
        this.finished = true;
        long filePointer = this.file.getFilePointer();
        OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Object dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        writeHeader(dataOutputStream);
        dataOutputStream.flush();
        byte[] toByteArray = byteArrayOutputStream.toByteArray();
        this.file.write(toByteArray);
        CRC32 crc32 = new CRC32();
        this.file.seek(0);
        this.file.write(SevenZFile.sevenZSignature);
        this.file.write(0);
        this.file.write(2);
        OutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream2 = new DataOutputStream(byteArrayOutputStream2);
        dataOutputStream2.writeLong(Long.reverseBytes(filePointer - 32));
        dataOutputStream2.writeLong(Long.reverseBytes(BodyPartID.bodyIdMax & ((long) toByteArray.length)));
        crc32.reset();
        crc32.update(toByteArray);
        dataOutputStream2.writeInt(Integer.reverseBytes((int) crc32.getValue()));
        dataOutputStream2.flush();
        byte[] toByteArray2 = byteArrayOutputStream2.toByteArray();
        crc32.reset();
        crc32.update(toByteArray2);
        this.file.writeInt(Integer.reverseBytes((int) crc32.getValue()));
        this.file.write(toByteArray2);
    }

    private OutputStream getCurrentOutputStream() throws IOException {
        if (this.currentOutputStream == null) {
            this.currentOutputStream = setupFileOutputStream();
        }
        return this.currentOutputStream;
    }

    private CountingOutputStream setupFileOutputStream() throws IOException {
        if (this.files.isEmpty()) {
            throw new IllegalStateException("No current 7z entry");
        }
        OutputStream outputStreamWrapper = new OutputStreamWrapper();
        ArrayList arrayList = new ArrayList();
        List list = this.files;
        int i = 1;
        for (SevenZMethodConfiguration sevenZMethodConfiguration : getContentMethods((SevenZArchiveEntry) list.get(list.size() - 1))) {
            if (i == 0) {
                OutputStream countingOutputStream = new CountingOutputStream(outputStreamWrapper);
                arrayList.add(countingOutputStream);
                outputStreamWrapper = countingOutputStream;
            }
            outputStreamWrapper = Coders.addEncoder(outputStreamWrapper, sevenZMethodConfiguration.getMethod(), sevenZMethodConfiguration.getOptions());
            i = 0;
        }
        if (!arrayList.isEmpty()) {
            this.additionalCountingStreams = (CountingOutputStream[]) arrayList.toArray(new CountingOutputStream[arrayList.size()]);
        }
        return new CountingOutputStream(outputStreamWrapper) {
            public void write(int i) throws IOException {
                super.write(i);
                SevenZOutputFile.this.crc32.update(i);
            }

            public void write(byte[] bArr) throws IOException {
                super.write(bArr);
                SevenZOutputFile.this.crc32.update(bArr);
            }

            public void write(byte[] bArr, int i, int i2) throws IOException {
                super.write(bArr, i, i2);
                SevenZOutputFile.this.crc32.update(bArr, i, i2);
            }
        };
    }

    private Iterable<? extends SevenZMethodConfiguration> getContentMethods(SevenZArchiveEntry sevenZArchiveEntry) {
        sevenZArchiveEntry = sevenZArchiveEntry.getContentMethods();
        return sevenZArchiveEntry == null ? this.contentMethods : sevenZArchiveEntry;
    }

    private void writeHeader(DataOutput dataOutput) throws IOException {
        dataOutput.write(1);
        dataOutput.write(4);
        writeStreamsInfo(dataOutput);
        writeFilesInfo(dataOutput);
        dataOutput.write(0);
    }

    private void writeStreamsInfo(DataOutput dataOutput) throws IOException {
        if (this.numNonEmptyStreams > 0) {
            writePackInfo(dataOutput);
            writeUnpackInfo(dataOutput);
        }
        writeSubStreamsInfo(dataOutput);
        dataOutput.write(0);
    }

    private void writePackInfo(DataOutput dataOutput) throws IOException {
        dataOutput.write(6);
        writeUint64(dataOutput, 0);
        writeUint64(dataOutput, ((long) this.numNonEmptyStreams) & BodyPartID.bodyIdMax);
        dataOutput.write(9);
        for (SevenZArchiveEntry sevenZArchiveEntry : this.files) {
            if (sevenZArchiveEntry.hasStream()) {
                writeUint64(dataOutput, sevenZArchiveEntry.getCompressedSize());
            }
        }
        dataOutput.write(10);
        dataOutput.write(1);
        for (SevenZArchiveEntry sevenZArchiveEntry2 : this.files) {
            if (sevenZArchiveEntry2.hasStream()) {
                dataOutput.writeInt(Integer.reverseBytes((int) sevenZArchiveEntry2.getCompressedCrcValue()));
            }
        }
        dataOutput.write(0);
    }

    private void writeUnpackInfo(DataOutput dataOutput) throws IOException {
        dataOutput.write(7);
        dataOutput.write(11);
        writeUint64(dataOutput, (long) this.numNonEmptyStreams);
        dataOutput.write(0);
        for (SevenZArchiveEntry sevenZArchiveEntry : this.files) {
            if (sevenZArchiveEntry.hasStream()) {
                writeFolder(dataOutput, sevenZArchiveEntry);
            }
        }
        dataOutput.write(12);
        for (SevenZArchiveEntry sevenZArchiveEntry2 : this.files) {
            if (sevenZArchiveEntry2.hasStream()) {
                long[] jArr = (long[]) this.additionalSizes.get(sevenZArchiveEntry2);
                if (jArr != null) {
                    for (long writeUint64 : jArr) {
                        writeUint64(dataOutput, writeUint64);
                    }
                }
                writeUint64(dataOutput, sevenZArchiveEntry2.getSize());
            }
        }
        dataOutput.write(10);
        dataOutput.write(1);
        for (SevenZArchiveEntry sevenZArchiveEntry22 : this.files) {
            if (sevenZArchiveEntry22.hasStream()) {
                dataOutput.writeInt(Integer.reverseBytes((int) sevenZArchiveEntry22.getCrcValue()));
            }
        }
        dataOutput.write(0);
    }

    private void writeFolder(DataOutput dataOutput, SevenZArchiveEntry sevenZArchiveEntry) throws IOException {
        OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        int i2 = 0;
        for (SevenZMethodConfiguration writeSingleCodec : getContentMethods(sevenZArchiveEntry)) {
            i2++;
            writeSingleCodec(writeSingleCodec, byteArrayOutputStream);
        }
        writeUint64(dataOutput, (long) i2);
        dataOutput.write(byteArrayOutputStream.toByteArray());
        while (i < i2 - 1) {
            sevenZArchiveEntry = i + 1;
            writeUint64(dataOutput, (long) sevenZArchiveEntry);
            writeUint64(dataOutput, (long) i);
            i = sevenZArchiveEntry;
        }
    }

    private void writeSingleCodec(SevenZMethodConfiguration sevenZMethodConfiguration, OutputStream outputStream) throws IOException {
        byte[] id = sevenZMethodConfiguration.getMethod().getId();
        sevenZMethodConfiguration = Coders.findByMethod(sevenZMethodConfiguration.getMethod()).getOptionsAsProperties(sevenZMethodConfiguration.getOptions());
        int length = id.length;
        if (sevenZMethodConfiguration.length > 0) {
            length |= 32;
        }
        outputStream.write(length);
        outputStream.write(id);
        if (sevenZMethodConfiguration.length > 0) {
            outputStream.write(sevenZMethodConfiguration.length);
            outputStream.write(sevenZMethodConfiguration);
        }
    }

    private void writeSubStreamsInfo(DataOutput dataOutput) throws IOException {
        dataOutput.write(8);
        dataOutput.write(0);
    }

    private void writeFilesInfo(DataOutput dataOutput) throws IOException {
        dataOutput.write(5);
        writeUint64(dataOutput, (long) this.files.size());
        writeFileEmptyStreams(dataOutput);
        writeFileEmptyFiles(dataOutput);
        writeFileAntiItems(dataOutput);
        writeFileNames(dataOutput);
        writeFileCTimes(dataOutput);
        writeFileATimes(dataOutput);
        writeFileMTimes(dataOutput);
        writeFileWindowsAttributes(dataOutput);
        dataOutput.write(0);
    }

    private void writeFileEmptyStreams(DataOutput dataOutput) throws IOException {
        Object obj;
        Iterator it = this.files.iterator();
        do {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
        } while (((SevenZArchiveEntry) it.next()).hasStream());
        obj = 1;
        if (obj != null) {
            dataOutput.write(14);
            BitSet bitSet = new BitSet(this.files.size());
            for (int i = 0; i < this.files.size(); i++) {
                bitSet.set(i, ((SevenZArchiveEntry) this.files.get(i)).hasStream() ^ true);
            }
            OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Object dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            writeBits(dataOutputStream, bitSet, this.files.size());
            dataOutputStream.flush();
            byte[] toByteArray = byteArrayOutputStream.toByteArray();
            writeUint64(dataOutput, (long) toByteArray.length);
            dataOutput.write(toByteArray);
        }
    }

    private void writeFileEmptyFiles(DataOutput dataOutput) throws IOException {
        int i = 0;
        BitSet bitSet = new BitSet(0);
        int i2 = 0;
        int i3 = 0;
        while (i < this.files.size()) {
            if (!((SevenZArchiveEntry) this.files.get(i)).hasStream()) {
                boolean isDirectory = ((SevenZArchiveEntry) this.files.get(i)).isDirectory();
                int i4 = i3 + 1;
                bitSet.set(i3, isDirectory ^ 1);
                i2 |= isDirectory ^ 1;
                i3 = i4;
            }
            i++;
        }
        if (i2 != 0) {
            dataOutput.write(15);
            OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Object dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            writeBits(dataOutputStream, bitSet, i3);
            dataOutputStream.flush();
            byte[] toByteArray = byteArrayOutputStream.toByteArray();
            writeUint64(dataOutput, (long) toByteArray.length);
            dataOutput.write(toByteArray);
        }
    }

    private void writeFileAntiItems(DataOutput dataOutput) throws IOException {
        int i = 0;
        BitSet bitSet = new BitSet(0);
        int i2 = 0;
        int i3 = 0;
        while (i < this.files.size()) {
            if (!((SevenZArchiveEntry) this.files.get(i)).hasStream()) {
                boolean isAntiItem = ((SevenZArchiveEntry) this.files.get(i)).isAntiItem();
                int i4 = i3 + 1;
                bitSet.set(i3, isAntiItem);
                i2 |= isAntiItem;
                i3 = i4;
            }
            i++;
        }
        if (i2 != 0) {
            dataOutput.write(16);
            OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Object dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            writeBits(dataOutputStream, bitSet, i3);
            dataOutputStream.flush();
            byte[] toByteArray = byteArrayOutputStream.toByteArray();
            writeUint64(dataOutput, (long) toByteArray.length);
            dataOutput.write(toByteArray);
        }
    }

    private void writeFileNames(DataOutput dataOutput) throws IOException {
        dataOutput.write(17);
        OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.write(0);
        for (SevenZArchiveEntry name : this.files) {
            dataOutputStream.write(name.getName().getBytes(CharsetNames.UTF_16LE));
            dataOutputStream.writeShort(0);
        }
        dataOutputStream.flush();
        byte[] toByteArray = byteArrayOutputStream.toByteArray();
        writeUint64(dataOutput, (long) toByteArray.length);
        dataOutput.write(toByteArray);
    }

    private void writeFileCTimes(DataOutput dataOutput) throws IOException {
        int i = 0;
        for (SevenZArchiveEntry hasCreationDate : this.files) {
            if (hasCreationDate.getHasCreationDate()) {
                i++;
            }
        }
        if (i > 0) {
            dataOutput.write(18);
            OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            if (i != this.files.size()) {
                dataOutputStream.write(0);
                BitSet bitSet = new BitSet(this.files.size());
                for (int i2 = 0; i2 < this.files.size(); i2++) {
                    bitSet.set(i2, ((SevenZArchiveEntry) this.files.get(i2)).getHasCreationDate());
                }
                writeBits(dataOutputStream, bitSet, this.files.size());
            } else {
                dataOutputStream.write(1);
            }
            dataOutputStream.write(0);
            for (SevenZArchiveEntry sevenZArchiveEntry : this.files) {
                if (sevenZArchiveEntry.getHasCreationDate()) {
                    dataOutputStream.writeLong(Long.reverseBytes(SevenZArchiveEntry.javaTimeToNtfsTime(sevenZArchiveEntry.getCreationDate())));
                }
            }
            dataOutputStream.flush();
            byte[] toByteArray = byteArrayOutputStream.toByteArray();
            writeUint64(dataOutput, (long) toByteArray.length);
            dataOutput.write(toByteArray);
        }
    }

    private void writeFileATimes(DataOutput dataOutput) throws IOException {
        int i = 0;
        for (SevenZArchiveEntry hasAccessDate : this.files) {
            if (hasAccessDate.getHasAccessDate()) {
                i++;
            }
        }
        if (i > 0) {
            dataOutput.write(19);
            OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            if (i != this.files.size()) {
                dataOutputStream.write(0);
                BitSet bitSet = new BitSet(this.files.size());
                for (int i2 = 0; i2 < this.files.size(); i2++) {
                    bitSet.set(i2, ((SevenZArchiveEntry) this.files.get(i2)).getHasAccessDate());
                }
                writeBits(dataOutputStream, bitSet, this.files.size());
            } else {
                dataOutputStream.write(1);
            }
            dataOutputStream.write(0);
            for (SevenZArchiveEntry sevenZArchiveEntry : this.files) {
                if (sevenZArchiveEntry.getHasAccessDate()) {
                    dataOutputStream.writeLong(Long.reverseBytes(SevenZArchiveEntry.javaTimeToNtfsTime(sevenZArchiveEntry.getAccessDate())));
                }
            }
            dataOutputStream.flush();
            byte[] toByteArray = byteArrayOutputStream.toByteArray();
            writeUint64(dataOutput, (long) toByteArray.length);
            dataOutput.write(toByteArray);
        }
    }

    private void writeFileMTimes(DataOutput dataOutput) throws IOException {
        int i = 0;
        for (SevenZArchiveEntry hasLastModifiedDate : this.files) {
            if (hasLastModifiedDate.getHasLastModifiedDate()) {
                i++;
            }
        }
        if (i > 0) {
            dataOutput.write(20);
            OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            if (i != this.files.size()) {
                dataOutputStream.write(0);
                BitSet bitSet = new BitSet(this.files.size());
                for (int i2 = 0; i2 < this.files.size(); i2++) {
                    bitSet.set(i2, ((SevenZArchiveEntry) this.files.get(i2)).getHasLastModifiedDate());
                }
                writeBits(dataOutputStream, bitSet, this.files.size());
            } else {
                dataOutputStream.write(1);
            }
            dataOutputStream.write(0);
            for (SevenZArchiveEntry sevenZArchiveEntry : this.files) {
                if (sevenZArchiveEntry.getHasLastModifiedDate()) {
                    dataOutputStream.writeLong(Long.reverseBytes(SevenZArchiveEntry.javaTimeToNtfsTime(sevenZArchiveEntry.getLastModifiedDate())));
                }
            }
            dataOutputStream.flush();
            byte[] toByteArray = byteArrayOutputStream.toByteArray();
            writeUint64(dataOutput, (long) toByteArray.length);
            dataOutput.write(toByteArray);
        }
    }

    private void writeFileWindowsAttributes(DataOutput dataOutput) throws IOException {
        int i = 0;
        for (SevenZArchiveEntry hasWindowsAttributes : this.files) {
            if (hasWindowsAttributes.getHasWindowsAttributes()) {
                i++;
            }
        }
        if (i > 0) {
            dataOutput.write(21);
            OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            if (i != this.files.size()) {
                dataOutputStream.write(0);
                BitSet bitSet = new BitSet(this.files.size());
                for (int i2 = 0; i2 < this.files.size(); i2++) {
                    bitSet.set(i2, ((SevenZArchiveEntry) this.files.get(i2)).getHasWindowsAttributes());
                }
                writeBits(dataOutputStream, bitSet, this.files.size());
            } else {
                dataOutputStream.write(1);
            }
            dataOutputStream.write(0);
            for (SevenZArchiveEntry sevenZArchiveEntry : this.files) {
                if (sevenZArchiveEntry.getHasWindowsAttributes()) {
                    dataOutputStream.writeInt(Integer.reverseBytes(sevenZArchiveEntry.getWindowsAttributes()));
                }
            }
            dataOutputStream.flush();
            byte[] toByteArray = byteArrayOutputStream.toByteArray();
            writeUint64(dataOutput, (long) toByteArray.length);
            dataOutput.write(toByteArray);
        }
    }

    private void writeUint64(DataOutput dataOutput, long j) throws IOException {
        int i = 0;
        int i2 = 0;
        int i3 = 128;
        while (i < 8) {
            int i4 = i + 1;
            if (j < (1 << (i4 * 7))) {
                i2 = (int) (((long) i2) | (j >>> (i * 8)));
                break;
            }
            i2 |= i3;
            i3 >>>= 1;
            i = i4;
        }
        dataOutput.write(i2);
        while (i > 0) {
            dataOutput.write((int) (255 & j));
            j >>>= 8;
            i--;
        }
    }

    private void writeBits(DataOutput dataOutput, BitSet bitSet, int i) throws IOException {
        int i2 = 7;
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            i3 |= bitSet.get(i4) << i2;
            i2--;
            if (i2 < 0) {
                dataOutput.write(i3);
                i2 = 7;
                i3 = 0;
            }
        }
        if (i2 != 7) {
            dataOutput.write(i3);
        }
    }

    private static <T> Iterable<T> reverse(Iterable<T> iterable) {
        Iterable linkedList = new LinkedList();
        for (T addFirst : iterable) {
            linkedList.addFirst(addFirst);
        }
        return linkedList;
    }
}
