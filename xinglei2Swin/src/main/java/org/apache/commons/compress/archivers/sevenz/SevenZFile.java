package org.apache.commons.compress.archivers.sevenz;

import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.BitSet;
import java.util.LinkedList;
import java.util.zip.CRC32;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.utils.BoundedInputStream;
import org.apache.commons.compress.utils.CRC32VerifyingInputStream;
import org.apache.commons.compress.utils.CharsetNames;
import org.apache.commons.compress.utils.IOUtils;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.crypto.signers.PSSSigner;

public class SevenZFile implements Closeable {
    static final int SIGNATURE_HEADER_SIZE = 32;
    static final byte[] sevenZSignature = new byte[]{TarConstants.LF_CONTIG, (byte) 122, PSSSigner.TRAILER_IMPLICIT, (byte) -81, (byte) 39, (byte) 28};
    private final Archive archive;
    private int currentEntryIndex;
    private InputStream currentEntryInputStream;
    private int currentFolderIndex;
    private InputStream currentFolderInputStream;
    private RandomAccessFile file;
    private byte[] password;

    public SevenZFile(File file, byte[] bArr) throws IOException {
        this.currentEntryIndex = -1;
        this.currentFolderIndex = -1;
        this.currentFolderInputStream = null;
        this.currentEntryInputStream = null;
        this.file = new RandomAccessFile(file, "r");
        try {
            this.archive = readHeaders(bArr);
            if (bArr != null) {
                this.password = new byte[bArr.length];
                System.arraycopy(bArr, 0, this.password, 0, bArr.length);
                return;
            }
            this.password = null;
        } catch (Throwable th) {
            this.file.close();
        }
    }

    public SevenZFile(File file) throws IOException {
        this(file, null);
    }

    public void close() throws IOException {
        RandomAccessFile randomAccessFile = this.file;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } finally {
                this.file = null;
                byte[] bArr = this.password;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                this.password = null;
            }
        }
    }

    public SevenZArchiveEntry getNextEntry() throws IOException {
        int i = this.currentEntryIndex;
        SevenZArchiveEntry[] sevenZArchiveEntryArr = this.archive.files;
        if (i >= sevenZArchiveEntryArr.length - 1) {
            return null;
        }
        this.currentEntryIndex = i + 1;
        SevenZArchiveEntry sevenZArchiveEntry = sevenZArchiveEntryArr[this.currentEntryIndex];
        buildDecodingStream();
        return sevenZArchiveEntry;
    }

    private Archive readHeaders(byte[] bArr) throws IOException {
        byte[] bArr2 = new byte[6];
        this.file.readFully(bArr2);
        if (Arrays.equals(bArr2, sevenZSignature)) {
            byte readByte = this.file.readByte();
            byte readByte2 = this.file.readByte();
            if (readByte == (byte) 0) {
                StartHeader readStartHeader = readStartHeader(BodyPartID.bodyIdMax & ((long) Integer.reverseBytes(this.file.readInt())));
                long j = readStartHeader.nextHeaderSize;
                int i = (int) j;
                if (((long) i) == j) {
                    this.file.seek(readStartHeader.nextHeaderOffset + 32);
                    byte[] bArr3 = new byte[i];
                    this.file.readFully(bArr3);
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr3);
                    if (readStartHeader.nextHeaderCrc == crc32.getValue()) {
                        Object dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr3));
                        Archive archive = new Archive();
                        int readUnsignedByte = dataInputStream.readUnsignedByte();
                        if (readUnsignedByte == 23) {
                            dataInputStream = readEncodedHeader(dataInputStream, archive, bArr);
                            archive = new Archive();
                            readUnsignedByte = dataInputStream.readUnsignedByte();
                        }
                        if (readUnsignedByte == 1) {
                            readHeader(dataInputStream, archive);
                            dataInputStream.close();
                            return archive;
                        }
                        throw new IOException("Broken or unsupported archive: no Header");
                    }
                    throw new IOException("NextHeader CRC mismatch");
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("cannot handle nextHeaderSize ");
                stringBuilder.append(readStartHeader.nextHeaderSize);
                throw new IOException(stringBuilder.toString());
            }
            throw new IOException(String.format("Unsupported 7z version (%d,%d)", new Object[]{Byte.valueOf(readByte), Byte.valueOf(readByte2)}));
        }
        throw new IOException("Bad 7z signature");
    }

    private StartHeader readStartHeader(long j) throws IOException {
        StartHeader startHeader = new StartHeader();
        DataInputStream dataInputStream;
        try {
            dataInputStream = new DataInputStream(new CRC32VerifyingInputStream(new BoundedRandomAccessFileInputStream(this.file, 20), 20, j));
            try {
                startHeader.nextHeaderOffset = Long.reverseBytes(dataInputStream.readLong());
                startHeader.nextHeaderSize = Long.reverseBytes(dataInputStream.readLong());
                startHeader.nextHeaderCrc = BodyPartID.bodyIdMax & ((long) Integer.reverseBytes(dataInputStream.readInt()));
                dataInputStream.close();
                return startHeader;
            } catch (Throwable th) {
                j = th;
                if (dataInputStream != null) {
                    dataInputStream.close();
                }
                throw j;
            }
        } catch (Throwable th2) {
            j = th2;
            dataInputStream = null;
            if (dataInputStream != null) {
                dataInputStream.close();
            }
            throw j;
        }
    }

    private void readHeader(DataInput dataInput, Archive archive) throws IOException {
        int readUnsignedByte = dataInput.readUnsignedByte();
        if (readUnsignedByte == 2) {
            readArchiveProperties(dataInput);
            readUnsignedByte = dataInput.readUnsignedByte();
        }
        if (readUnsignedByte != 3) {
            if (readUnsignedByte == 4) {
                readStreamsInfo(dataInput, archive);
                readUnsignedByte = dataInput.readUnsignedByte();
            }
            if (readUnsignedByte == 5) {
                readFilesInfo(dataInput, archive);
                readUnsignedByte = dataInput.readUnsignedByte();
            }
            if (readUnsignedByte != 0) {
                throw new IOException("Badly terminated header");
            }
            return;
        }
        throw new IOException("Additional streams unsupported");
    }

    private void readArchiveProperties(DataInput dataInput) throws IOException {
        int readUnsignedByte = dataInput.readUnsignedByte();
        while (readUnsignedByte != 0) {
            dataInput.readFully(new byte[((int) readUint64(dataInput))]);
            readUnsignedByte = dataInput.readUnsignedByte();
        }
    }

    private DataInputStream readEncodedHeader(DataInputStream dataInputStream, Archive archive, byte[] bArr) throws IOException {
        readStreamsInfo(dataInputStream, archive);
        dataInputStream = archive.folders[0];
        this.file.seek((archive.packPos + 32) + 0);
        InputStream boundedRandomAccessFileInputStream = new BoundedRandomAccessFileInputStream(this.file, archive.packSizes[0]);
        InputStream inputStream = boundedRandomAccessFileInputStream;
        for (Coder coder : dataInputStream.getOrderedCoders()) {
            if (coder.numInStreams == 1 && coder.numOutStreams == 1) {
                inputStream = Coders.addDecoder(inputStream, coder, bArr);
            } else {
                throw new IOException("Multi input/output stream coders are not yet supported");
            }
        }
        if (dataInputStream.hasCrc != null) {
            Archive cRC32VerifyingInputStream = new CRC32VerifyingInputStream(inputStream, dataInputStream.getUnpackSize(), dataInputStream.crc);
        } else {
            archive = inputStream;
        }
        dataInputStream = new byte[((int) dataInputStream.getUnpackSize())];
        bArr = new DataInputStream(archive);
        try {
            bArr.readFully(dataInputStream);
            return new DataInputStream(new ByteArrayInputStream(dataInputStream));
        } finally {
            bArr.close();
        }
    }

    private void readStreamsInfo(DataInput dataInput, Archive archive) throws IOException {
        int readUnsignedByte = dataInput.readUnsignedByte();
        if (readUnsignedByte == 6) {
            readPackInfo(dataInput, archive);
            readUnsignedByte = dataInput.readUnsignedByte();
        }
        if (readUnsignedByte == 7) {
            readUnpackInfo(dataInput, archive);
            readUnsignedByte = dataInput.readUnsignedByte();
        } else {
            archive.folders = new Folder[0];
        }
        if (readUnsignedByte == 8) {
            readSubStreamsInfo(dataInput, archive);
            readUnsignedByte = dataInput.readUnsignedByte();
        }
        if (readUnsignedByte != 0) {
            throw new IOException("Badly terminated StreamsInfo");
        }
    }

    private void readPackInfo(DataInput dataInput, Archive archive) throws IOException {
        archive.packPos = readUint64(dataInput);
        long readUint64 = readUint64(dataInput);
        int readUnsignedByte = dataInput.readUnsignedByte();
        if (readUnsignedByte == 9) {
            archive.packSizes = new long[((int) readUint64)];
            readUnsignedByte = 0;
            while (true) {
                long[] jArr = archive.packSizes;
                if (readUnsignedByte >= jArr.length) {
                    break;
                }
                jArr[readUnsignedByte] = readUint64(dataInput);
                readUnsignedByte++;
            }
            readUnsignedByte = dataInput.readUnsignedByte();
        }
        if (readUnsignedByte == 10) {
            int i = (int) readUint64;
            archive.packCrcsDefined = readAllOrBits(dataInput, i);
            archive.packCrcs = new long[i];
            for (int i2 = 0; i2 < i; i2++) {
                if (archive.packCrcsDefined.get(i2)) {
                    archive.packCrcs[i2] = BodyPartID.bodyIdMax & ((long) Integer.reverseBytes(dataInput.readInt()));
                }
            }
            readUnsignedByte = dataInput.readUnsignedByte();
        }
        if (readUnsignedByte != 0) {
            archive = new StringBuilder();
            archive.append("Badly terminated PackInfo (");
            archive.append(readUnsignedByte);
            archive.append(")");
            throw new IOException(archive.toString());
        }
    }

    private void readUnpackInfo(DataInput dataInput, Archive archive) throws IOException {
        int readUnsignedByte = dataInput.readUnsignedByte();
        if (readUnsignedByte == 11) {
            int readUint64 = (int) readUint64(dataInput);
            Folder[] folderArr = new Folder[readUint64];
            archive.folders = folderArr;
            if (dataInput.readUnsignedByte() == null) {
                int i;
                for (i = 0; i < readUint64; i++) {
                    folderArr[i] = readFolder(dataInput);
                }
                i = dataInput.readUnsignedByte();
                if (i == 12) {
                    int i2;
                    for (Folder folder : folderArr) {
                        folder.unpackSizes = new long[((int) folder.totalOutputStreams)];
                        for (int i3 = 0; ((long) i3) < folder.totalOutputStreams; i3++) {
                            folder.unpackSizes[i3] = readUint64(dataInput);
                        }
                    }
                    i = dataInput.readUnsignedByte();
                    if (i == 10) {
                        BitSet readAllOrBits = readAllOrBits(dataInput, readUint64);
                        for (i2 = 0; i2 < readUint64; i2++) {
                            if (readAllOrBits.get(i2)) {
                                folderArr[i2].hasCrc = true;
                                folderArr[i2].crc = BodyPartID.bodyIdMax & ((long) Integer.reverseBytes(dataInput.readInt()));
                            } else {
                                folderArr[i2].hasCrc = null;
                            }
                        }
                        i = dataInput.readUnsignedByte();
                    }
                    if (i != 0) {
                        throw new IOException("Badly terminated UnpackInfo");
                    }
                    return;
                }
                archive = new StringBuilder();
                archive.append("Expected kCodersUnpackSize, got ");
                archive.append(i);
                throw new IOException(archive.toString());
            }
            throw new IOException("External unsupported");
        }
        archive = new StringBuilder();
        archive.append("Expected kFolder, got ");
        archive.append(readUnsignedByte);
        throw new IOException(archive.toString());
    }

    private void readSubStreamsInfo(DataInput dataInput, Archive archive) throws IOException {
        int i;
        int i2;
        Archive archive2 = archive;
        Folder[] folderArr = archive2.folders;
        int length = folderArr.length;
        int i3 = 0;
        while (true) {
            boolean z = true;
            if (i3 >= length) {
                break;
            }
            folderArr[i3].numUnpackSubStreams = 1;
            i3++;
        }
        int length2 = archive2.folders.length;
        length = dataInput.readUnsignedByte();
        if (length == 13) {
            i = 0;
            for (Folder folder : archive2.folders) {
                long readUint64 = readUint64(dataInput);
                folder.numUnpackSubStreams = (int) readUint64;
                i = (int) (((long) i) + readUint64);
            }
            length = dataInput.readUnsignedByte();
            length2 = i;
        }
        SubStreamsInfo subStreamsInfo = new SubStreamsInfo();
        subStreamsInfo.unpackSizes = new long[length2];
        subStreamsInfo.hasCrc = new BitSet(length2);
        subStreamsInfo.crcs = new long[length2];
        int i4 = 0;
        for (Folder folder2 : archive2.folders) {
            if (folder2.numUnpackSubStreams != 0) {
                long j = 0;
                if (length == 9) {
                    i2 = i4;
                    i4 = 0;
                    while (i4 < folder2.numUnpackSubStreams - 1) {
                        long readUint642 = readUint64(dataInput);
                        int i5 = i2 + 1;
                        subStreamsInfo.unpackSizes[i2] = readUint642;
                        j += readUint642;
                        i4++;
                        i2 = i5;
                    }
                    i4 = i2;
                }
                int i6 = i4 + 1;
                subStreamsInfo.unpackSizes[i4] = folder2.getUnpackSize() - j;
                i4 = i6;
            }
        }
        if (length == 9) {
            length = dataInput.readUnsignedByte();
        }
        i4 = 0;
        for (Folder folder3 : archive2.folders) {
            if (folder3.numUnpackSubStreams != 1 || !folder3.hasCrc) {
                i4 += folder3.numUnpackSubStreams;
            }
        }
        if (length == 10) {
            BitSet readAllOrBits = readAllOrBits(dataInput, i4);
            long[] jArr = new long[i4];
            for (i2 = 0; i2 < i4; i2++) {
                if (readAllOrBits.get(i2)) {
                    jArr[i2] = BodyPartID.bodyIdMax & ((long) Integer.reverseBytes(dataInput.readInt()));
                }
            }
            Folder[] folderArr2 = archive2.folders;
            i2 = folderArr2.length;
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            while (i7 < i2) {
                Folder folder4 = folderArr2[i7];
                if (folder4.numUnpackSubStreams == z && folder4.hasCrc) {
                    subStreamsInfo.hasCrc.set(i8, z);
                    subStreamsInfo.crcs[i8] = folder4.crc;
                    i8++;
                } else {
                    for (int i10 = 0; i10 < folder4.numUnpackSubStreams; i10++) {
                        subStreamsInfo.hasCrc.set(i8, readAllOrBits.get(i9));
                        subStreamsInfo.crcs[i8] = jArr[i9];
                        i8++;
                        i9++;
                    }
                }
                i7++;
                DataInput dataInput2 = dataInput;
                z = true;
            }
            length = dataInput.readUnsignedByte();
        } else {
            SevenZFile sevenZFile = this;
        }
        if (length == 0) {
            archive2.subStreamsInfo = subStreamsInfo;
            return;
        }
        throw new IOException("Badly terminated SubStreamsInfo");
    }

    private Folder readFolder(DataInput dataInput) throws IOException {
        DataInput dataInput2 = dataInput;
        Folder folder = new Folder();
        Coder[] coderArr = new Coder[((int) readUint64(dataInput))];
        int i = 0;
        long j = 0;
        long j2 = j;
        int i2 = 0;
        while (i2 < coderArr.length) {
            coderArr[i2] = new Coder();
            int readUnsignedByte = dataInput.readUnsignedByte();
            int i3 = readUnsignedByte & 15;
            Object obj = 1;
            Object obj2 = (readUnsignedByte & 16) == 0 ? 1 : null;
            Object obj3 = (readUnsignedByte & 32) != 0 ? 1 : null;
            if ((readUnsignedByte & 128) == 0) {
                obj = null;
            }
            coderArr[i2].decompressionMethodId = new byte[i3];
            dataInput2.readFully(coderArr[i2].decompressionMethodId);
            if (obj2 != null) {
                coderArr[i2].numInStreams = 1;
                coderArr[i2].numOutStreams = 1;
            } else {
                coderArr[i2].numInStreams = readUint64(dataInput);
                coderArr[i2].numOutStreams = readUint64(dataInput);
            }
            j += coderArr[i2].numInStreams;
            j2 += coderArr[i2].numOutStreams;
            if (obj3 != null) {
                coderArr[i2].properties = new byte[((int) readUint64(dataInput))];
                dataInput2.readFully(coderArr[i2].properties);
            }
            if (obj == null) {
                i2++;
            } else {
                throw new IOException("Alternative methods are unsupported, please report. The reference implementation doesn't support them either.");
            }
        }
        folder.coders = coderArr;
        folder.totalInputStreams = j;
        folder.totalOutputStreams = j2;
        if (j2 != 0) {
            j2--;
            BindPair[] bindPairArr = new BindPair[((int) j2)];
            for (int i4 = 0; i4 < bindPairArr.length; i4++) {
                bindPairArr[i4] = new BindPair();
                bindPairArr[i4].inIndex = readUint64(dataInput);
                bindPairArr[i4].outIndex = readUint64(dataInput);
            }
            folder.bindPairs = bindPairArr;
            if (j >= j2) {
                long j3 = j - j2;
                int i5 = (int) j3;
                long[] jArr = new long[i5];
                if (j3 == 1) {
                    int i6;
                    int i7 = 0;
                    while (true) {
                        i6 = (int) j;
                        if (i7 >= i6) {
                            break;
                        } else if (folder.findBindPairForInStream(i7) < 0) {
                            break;
                        } else {
                            i7++;
                        }
                    }
                    if (i7 != i6) {
                        jArr[0] = (long) i7;
                    } else {
                        throw new IOException("Couldn't find stream's bind pair index");
                    }
                }
                while (i < i5) {
                    jArr[i] = readUint64(dataInput);
                    i++;
                }
                folder.packedStreams = jArr;
                return folder;
            }
            throw new IOException("Total input streams can't be less than the number of bind pairs");
        }
        throw new IOException("Total output streams can't be 0");
    }

    private BitSet readAllOrBits(DataInput dataInput, int i) throws IOException {
        if (dataInput.readUnsignedByte() == 0) {
            return readBits(dataInput, i);
        }
        dataInput = new BitSet(i);
        for (int i2 = 0; i2 < i; i2++) {
            dataInput.set(i2, true);
        }
        return dataInput;
    }

    private BitSet readBits(DataInput dataInput, int i) throws IOException {
        BitSet bitSet = new BitSet(i);
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            if (i2 == 0) {
                i2 = 128;
                i3 = dataInput.readUnsignedByte();
            }
            bitSet.set(i4, (i3 & i2) != 0);
            i2 >>>= 1;
        }
        return bitSet;
    }

    private void readFilesInfo(DataInput dataInput, Archive archive) throws IOException {
        SevenZArchiveEntry[] sevenZArchiveEntryArr = new SevenZArchiveEntry[((int) readUint64(dataInput))];
        for (int i = 0; i < sevenZArchiveEntryArr.length; i++) {
            sevenZArchiveEntryArr[i] = new SevenZArchiveEntry();
        }
        BitSet bitSet = null;
        BitSet bitSet2 = null;
        BitSet bitSet3 = bitSet2;
        while (true) {
            int readUnsignedByte = dataInput.readUnsignedByte();
            int i2;
            if (readUnsignedByte == 0) {
                readUnsignedByte = 0;
                i2 = 0;
                for (dataInput = null; dataInput < sevenZArchiveEntryArr.length; dataInput++) {
                    boolean z;
                    SevenZArchiveEntry sevenZArchiveEntry = sevenZArchiveEntryArr[dataInput];
                    boolean z2 = true;
                    if (bitSet != null) {
                        if (bitSet.get(dataInput)) {
                            z = false;
                            sevenZArchiveEntry.setHasStream(z);
                            if (sevenZArchiveEntryArr[dataInput].hasStream()) {
                                sevenZArchiveEntry = sevenZArchiveEntryArr[dataInput];
                                if (bitSet2 == null) {
                                    if (!bitSet2.get(i2)) {
                                        z2 = false;
                                    }
                                }
                                sevenZArchiveEntry.setDirectory(z2);
                                sevenZArchiveEntryArr[dataInput].setAntiItem(bitSet3 != null ? false : bitSet3.get(i2));
                                sevenZArchiveEntryArr[dataInput].setHasCrc(false);
                                sevenZArchiveEntryArr[dataInput].setSize(0);
                                i2++;
                            } else {
                                sevenZArchiveEntryArr[dataInput].setDirectory(false);
                                sevenZArchiveEntryArr[dataInput].setAntiItem(false);
                                sevenZArchiveEntryArr[dataInput].setHasCrc(archive.subStreamsInfo.hasCrc.get(readUnsignedByte));
                                sevenZArchiveEntryArr[dataInput].setCrcValue(archive.subStreamsInfo.crcs[readUnsignedByte]);
                                sevenZArchiveEntryArr[dataInput].setSize(archive.subStreamsInfo.unpackSizes[readUnsignedByte]);
                                readUnsignedByte++;
                            }
                        }
                    }
                    z = true;
                    sevenZArchiveEntry.setHasStream(z);
                    if (sevenZArchiveEntryArr[dataInput].hasStream()) {
                        sevenZArchiveEntry = sevenZArchiveEntryArr[dataInput];
                        if (bitSet2 == null) {
                            if (!bitSet2.get(i2)) {
                                z2 = false;
                            }
                        }
                        sevenZArchiveEntry.setDirectory(z2);
                        if (bitSet3 != null) {
                        }
                        sevenZArchiveEntryArr[dataInput].setAntiItem(bitSet3 != null ? false : bitSet3.get(i2));
                        sevenZArchiveEntryArr[dataInput].setHasCrc(false);
                        sevenZArchiveEntryArr[dataInput].setSize(0);
                        i2++;
                    } else {
                        sevenZArchiveEntryArr[dataInput].setDirectory(false);
                        sevenZArchiveEntryArr[dataInput].setAntiItem(false);
                        sevenZArchiveEntryArr[dataInput].setHasCrc(archive.subStreamsInfo.hasCrc.get(readUnsignedByte));
                        sevenZArchiveEntryArr[dataInput].setCrcValue(archive.subStreamsInfo.crcs[readUnsignedByte]);
                        sevenZArchiveEntryArr[dataInput].setSize(archive.subStreamsInfo.unpackSizes[readUnsignedByte]);
                        readUnsignedByte++;
                    }
                }
                archive.files = sevenZArchiveEntryArr;
                calculateStreamMap(archive);
                return;
            }
            long readUint64 = readUint64(dataInput);
            String str = "Unimplemented";
            int i3;
            BitSet readAllOrBits;
            switch (readUnsignedByte) {
                case 14:
                    bitSet = readBits(dataInput, sevenZArchiveEntryArr.length);
                    break;
                case 15:
                    if (bitSet != null) {
                        bitSet2 = readBits(dataInput, bitSet.cardinality());
                        break;
                    }
                    throw new IOException("Header format error: kEmptyStream must appear before kEmptyFile");
                case 16:
                    if (bitSet != null) {
                        bitSet3 = readBits(dataInput, bitSet.cardinality());
                        break;
                    }
                    throw new IOException("Header format error: kEmptyStream must appear before kAnti");
                case 17:
                    if (dataInput.readUnsignedByte() == 0) {
                        readUint64--;
                        if ((1 & readUint64) == 0) {
                            byte[] bArr = new byte[((int) readUint64)];
                            dataInput.readFully(bArr);
                            i3 = 0;
                            int i4 = 0;
                            i2 = 0;
                            while (i3 < bArr.length) {
                                if (bArr[i3] == (byte) 0 && bArr[i3 + 1] == (byte) 0) {
                                    int i5 = i2 + 1;
                                    sevenZArchiveEntryArr[i2].setName(new String(bArr, i4, i3 - i4, CharsetNames.UTF_16LE));
                                    i4 = i3 + 2;
                                    i2 = i5;
                                }
                                i3 += 2;
                            }
                            if (i4 == bArr.length && i2 == sevenZArchiveEntryArr.length) {
                                break;
                            }
                            throw new IOException("Error parsing file names");
                        }
                        throw new IOException("File names length invalid");
                    }
                    throw new IOException("Not implemented");
                case 18:
                    readAllOrBits = readAllOrBits(dataInput, sevenZArchiveEntryArr.length);
                    if (dataInput.readUnsignedByte() == 0) {
                        for (i3 = 0; i3 < sevenZArchiveEntryArr.length; i3++) {
                            sevenZArchiveEntryArr[i3].setHasCreationDate(readAllOrBits.get(i3));
                            if (sevenZArchiveEntryArr[i3].getHasCreationDate()) {
                                sevenZArchiveEntryArr[i3].setCreationDate(Long.reverseBytes(dataInput.readLong()));
                            }
                        }
                        break;
                    }
                    throw new IOException(str);
                case 19:
                    readAllOrBits = readAllOrBits(dataInput, sevenZArchiveEntryArr.length);
                    if (dataInput.readUnsignedByte() == 0) {
                        for (i3 = 0; i3 < sevenZArchiveEntryArr.length; i3++) {
                            sevenZArchiveEntryArr[i3].setHasAccessDate(readAllOrBits.get(i3));
                            if (sevenZArchiveEntryArr[i3].getHasAccessDate()) {
                                sevenZArchiveEntryArr[i3].setAccessDate(Long.reverseBytes(dataInput.readLong()));
                            }
                        }
                        break;
                    }
                    throw new IOException(str);
                case 20:
                    readAllOrBits = readAllOrBits(dataInput, sevenZArchiveEntryArr.length);
                    if (dataInput.readUnsignedByte() == 0) {
                        for (i3 = 0; i3 < sevenZArchiveEntryArr.length; i3++) {
                            sevenZArchiveEntryArr[i3].setHasLastModifiedDate(readAllOrBits.get(i3));
                            if (sevenZArchiveEntryArr[i3].getHasLastModifiedDate()) {
                                sevenZArchiveEntryArr[i3].setLastModifiedDate(Long.reverseBytes(dataInput.readLong()));
                            }
                        }
                        break;
                    }
                    throw new IOException(str);
                case 21:
                    readAllOrBits = readAllOrBits(dataInput, sevenZArchiveEntryArr.length);
                    if (dataInput.readUnsignedByte() == 0) {
                        for (i3 = 0; i3 < sevenZArchiveEntryArr.length; i3++) {
                            sevenZArchiveEntryArr[i3].setHasWindowsAttributes(readAllOrBits.get(i3));
                            if (sevenZArchiveEntryArr[i3].getHasWindowsAttributes()) {
                                sevenZArchiveEntryArr[i3].setWindowsAttributes(Integer.reverseBytes(dataInput.readInt()));
                            }
                        }
                        break;
                    }
                    throw new IOException(str);
                case 24:
                    throw new IOException("kStartPos is unsupported, please report");
                case 25:
                    throw new IOException("kDummy is unsupported, please report");
                default:
                    archive = new StringBuilder();
                    archive.append("Unknown property ");
                    archive.append(readUnsignedByte);
                    throw new IOException(archive.toString());
            }
        }
    }

    private void calculateStreamMap(Archive archive) throws IOException {
        int i;
        StreamMap streamMap = new StreamMap();
        Folder[] folderArr = archive.folders;
        int length = folderArr != null ? folderArr.length : 0;
        streamMap.folderFirstPackStreamIndex = new int[length];
        int i2 = 0;
        for (i = 0; i < length; i++) {
            streamMap.folderFirstPackStreamIndex[i] = i2;
            i2 += archive.folders[i].packedStreams.length;
        }
        long[] jArr = archive.packSizes;
        int length2 = jArr != null ? jArr.length : 0;
        streamMap.packStreamOffsets = new long[length2];
        long j = 0;
        for (i = 0; i < length2; i++) {
            streamMap.packStreamOffsets[i] = j;
            j += archive.packSizes[i];
        }
        streamMap.folderFirstFileIndex = new int[length];
        streamMap.fileFolderIndex = new int[archive.files.length];
        length = 0;
        i = 0;
        i2 = 0;
        while (true) {
            SevenZArchiveEntry[] sevenZArchiveEntryArr = archive.files;
            if (length < sevenZArchiveEntryArr.length) {
                if (sevenZArchiveEntryArr[length].hasStream() || i != 0) {
                    if (i == 0) {
                        while (true) {
                            Folder[] folderArr2 = archive.folders;
                            if (i2 >= folderArr2.length) {
                                break;
                            }
                            streamMap.folderFirstFileIndex[i2] = length;
                            if (folderArr2[i2].numUnpackSubStreams > 0) {
                                break;
                            }
                            i2++;
                        }
                        if (i2 >= archive.folders.length) {
                            throw new IOException("Too few folders in archive");
                        }
                    }
                    streamMap.fileFolderIndex[length] = i2;
                    if (archive.files[length].hasStream()) {
                        i++;
                        if (i >= archive.folders[i2].numUnpackSubStreams) {
                            i2++;
                            i = 0;
                        }
                    }
                } else {
                    streamMap.fileFolderIndex[length] = -1;
                }
                length++;
            } else {
                archive.streamMap = streamMap;
                return;
            }
        }
    }

    private void buildDecodingStream() throws IOException {
        Archive archive = this.archive;
        int[] iArr = archive.streamMap.fileFolderIndex;
        int i = this.currentEntryIndex;
        int i2 = iArr[i];
        if (i2 < 0) {
            this.currentEntryInputStream = new BoundedInputStream(new ByteArrayInputStream(new byte[0]), 0);
            return;
        }
        SevenZArchiveEntry sevenZArchiveEntry = archive.files[i];
        if (this.currentFolderIndex == i2) {
            drainPreviousEntry();
            sevenZArchiveEntry.setContentMethods(this.archive.files[this.currentEntryIndex - 1].getContentMethods());
        } else {
            this.currentFolderIndex = i2;
            InputStream inputStream = this.currentFolderInputStream;
            if (inputStream != null) {
                inputStream.close();
                this.currentFolderInputStream = null;
            }
            Archive archive2 = this.archive;
            Folder folder = archive2.folders[i2];
            StreamMap streamMap = archive2.streamMap;
            int i3 = streamMap.folderFirstPackStreamIndex[i2];
            this.currentFolderInputStream = buildDecoderStack(folder, streamMap.packStreamOffsets[i3] + (archive2.packPos + 32), i3, sevenZArchiveEntry);
        }
        InputStream boundedInputStream = new BoundedInputStream(this.currentFolderInputStream, sevenZArchiveEntry.getSize());
        if (sevenZArchiveEntry.getHasCrc()) {
            this.currentEntryInputStream = new CRC32VerifyingInputStream(boundedInputStream, sevenZArchiveEntry.getSize(), sevenZArchiveEntry.getCrcValue());
        } else {
            this.currentEntryInputStream = boundedInputStream;
        }
    }

    private void drainPreviousEntry() throws IOException {
        InputStream inputStream = this.currentEntryInputStream;
        if (inputStream != null) {
            IOUtils.skip(inputStream, Long.MAX_VALUE);
            this.currentEntryInputStream.close();
            this.currentEntryInputStream = null;
        }
    }

    private InputStream buildDecoderStack(Folder folder, long j, int i, SevenZArchiveEntry sevenZArchiveEntry) throws IOException {
        this.file.seek(j);
        j = new BoundedRandomAccessFileInputStream(this.file, this.archive.packSizes[i]);
        Iterable linkedList = new LinkedList();
        InputStream inputStream = j;
        for (Coder coder : folder.getOrderedCoders()) {
            if (coder.numInStreams == 1 && coder.numOutStreams == 1) {
                SevenZMethod byId = SevenZMethod.byId(coder.decompressionMethodId);
                inputStream = Coders.addDecoder(inputStream, coder, this.password);
                linkedList.addFirst(new SevenZMethodConfiguration(byId, Coders.findByMethod(byId).getOptionsFromCoder(coder, inputStream)));
            } else {
                throw new IOException("Multi input/output stream coders are not yet supported");
            }
        }
        sevenZArchiveEntry.setContentMethods(linkedList);
        return folder.hasCrc != null ? new CRC32VerifyingInputStream(inputStream, folder.getUnpackSize(), folder.crc) : inputStream;
    }

    public int read() throws IOException {
        InputStream inputStream = this.currentEntryInputStream;
        if (inputStream != null) {
            return inputStream.read();
        }
        throw new IllegalStateException("No current 7z entry");
    }

    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        InputStream inputStream = this.currentEntryInputStream;
        if (inputStream != null) {
            return inputStream.read(bArr, i, i2);
        }
        throw new IllegalStateException("No current 7z entry");
    }

    private static long readUint64(DataInput dataInput) throws IOException {
        long readUnsignedByte = (long) dataInput.readUnsignedByte();
        int i = 128;
        long j = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            if ((((long) i) & readUnsignedByte) == 0) {
                return ((readUnsignedByte & ((long) (i - 1))) << (i2 * 8)) | j;
            }
            j |= ((long) dataInput.readUnsignedByte()) << (i2 * 8);
            i >>>= 1;
        }
        return j;
    }

    public static boolean matches(byte[] bArr, int i) {
        if (i < sevenZSignature.length) {
            return false;
        }
        i = 0;
        while (true) {
            byte[] bArr2 = sevenZSignature;
            if (i >= bArr2.length) {
                return 1;
            }
            if (bArr[i] != bArr2[i]) {
                return false;
            }
            i++;
        }
    }
}
