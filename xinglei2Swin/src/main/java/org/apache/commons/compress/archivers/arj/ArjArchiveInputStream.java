package org.apache.commons.compress.archivers.arj;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.zip.CRC32;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.ArchiveException;
import org.apache.commons.compress.archivers.ArchiveInputStream;
import org.apache.commons.compress.utils.BoundedInputStream;
import org.apache.commons.compress.utils.CRC32VerifyingInputStream;
import org.apache.commons.compress.utils.IOUtils;
import org.bouncycastle.asn1.cmc.BodyPartID;

public class ArjArchiveInputStream extends ArchiveInputStream {
    private static final int ARJ_MAGIC_1 = 96;
    private static final int ARJ_MAGIC_2 = 234;
    private final String charsetName;
    private InputStream currentInputStream;
    private LocalFileHeader currentLocalFileHeader;
    private final DataInputStream in;
    private final MainHeader mainHeader;

    public ArjArchiveInputStream(InputStream inputStream, String str) throws ArchiveException {
        this.currentLocalFileHeader = null;
        this.currentInputStream = null;
        this.in = new DataInputStream(inputStream);
        this.charsetName = str;
        try {
            this.mainHeader = readMainHeader();
            if ((this.mainHeader.arjFlags & 1) != null) {
                throw new ArchiveException("Encrypted ARJ files are unsupported");
            } else if ((this.mainHeader.arjFlags & 4) != null) {
                throw new ArchiveException("Multi-volume ARJ files are unsupported");
            }
        } catch (InputStream inputStream2) {
            throw new ArchiveException(inputStream2.getMessage(), inputStream2);
        }
    }

    public ArjArchiveInputStream(InputStream inputStream) throws ArchiveException {
        this(inputStream, "CP437");
    }

    public void close() throws IOException {
        this.in.close();
    }

    private int read8(DataInputStream dataInputStream) throws IOException {
        dataInputStream = dataInputStream.readUnsignedByte();
        count(1);
        return dataInputStream;
    }

    private int read16(DataInputStream dataInputStream) throws IOException {
        dataInputStream = dataInputStream.readUnsignedShort();
        count(2);
        return Integer.reverseBytes(dataInputStream) >>> 16;
    }

    private int read32(DataInputStream dataInputStream) throws IOException {
        dataInputStream = dataInputStream.readInt();
        count(4);
        return Integer.reverseBytes(dataInputStream);
    }

    private String readString(DataInputStream dataInputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int readUnsignedByte = dataInputStream.readUnsignedByte();
            if (readUnsignedByte == 0) {
                break;
            }
            byteArrayOutputStream.write(readUnsignedByte);
        }
        if (this.charsetName != null) {
            return new String(byteArrayOutputStream.toByteArray(), this.charsetName);
        }
        return new String(byteArrayOutputStream.toByteArray());
    }

    private void readFully(DataInputStream dataInputStream, byte[] bArr) throws IOException {
        dataInputStream.readFully(bArr);
        count(bArr.length);
    }

    private byte[] readHeader() throws IOException {
        byte[] bArr = null;
        Object obj = null;
        do {
            int read8 = read8(this.in);
            while (true) {
                int read82 = read8(this.in);
                if (read8 == 96) {
                    break;
                } else if (read82 == 234) {
                    break;
                } else {
                    read8 = read82;
                }
            }
            read8 = read16(this.in);
            if (read8 == 0) {
                return null;
            }
            if (read8 <= 2600) {
                bArr = new byte[read8];
                readFully(this.in, bArr);
                long read32 = ((long) read32(this.in)) & BodyPartID.bodyIdMax;
                CRC32 crc32 = new CRC32();
                crc32.update(bArr);
                if (read32 == crc32.getValue()) {
                    obj = 1;
                    continue;
                } else {
                    continue;
                }
            }
        } while (obj == null);
        return bArr;
    }

    private MainHeader readMainHeader() throws IOException {
        byte[] readHeader = readHeader();
        if (readHeader != null) {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(readHeader));
            int readUnsignedByte = dataInputStream.readUnsignedByte();
            byte[] bArr = new byte[(readUnsignedByte - 1)];
            dataInputStream.readFully(bArr);
            DataInputStream dataInputStream2 = new DataInputStream(new ByteArrayInputStream(bArr));
            MainHeader mainHeader = new MainHeader();
            mainHeader.archiverVersionNumber = dataInputStream2.readUnsignedByte();
            mainHeader.minVersionToExtract = dataInputStream2.readUnsignedByte();
            mainHeader.hostOS = dataInputStream2.readUnsignedByte();
            mainHeader.arjFlags = dataInputStream2.readUnsignedByte();
            mainHeader.securityVersion = dataInputStream2.readUnsignedByte();
            mainHeader.fileType = dataInputStream2.readUnsignedByte();
            mainHeader.reserved = dataInputStream2.readUnsignedByte();
            mainHeader.dateTimeCreated = read32(dataInputStream2);
            mainHeader.dateTimeModified = read32(dataInputStream2);
            mainHeader.archiveSize = ((long) read32(dataInputStream2)) & BodyPartID.bodyIdMax;
            mainHeader.securityEnvelopeFilePosition = read32(dataInputStream2);
            mainHeader.fileSpecPosition = read16(dataInputStream2);
            mainHeader.securityEnvelopeLength = read16(dataInputStream2);
            pushedBackBytes(20);
            mainHeader.encryptionVersion = dataInputStream2.readUnsignedByte();
            mainHeader.lastChapter = dataInputStream2.readUnsignedByte();
            if (readUnsignedByte >= 33) {
                mainHeader.arjProtectionFactor = dataInputStream2.readUnsignedByte();
                mainHeader.arjFlags2 = dataInputStream2.readUnsignedByte();
                dataInputStream2.readUnsignedByte();
                dataInputStream2.readUnsignedByte();
            }
            mainHeader.name = readString(dataInputStream);
            mainHeader.comment = readString(dataInputStream);
            readUnsignedByte = read16(this.in);
            if (readUnsignedByte > 0) {
                mainHeader.extendedHeaderBytes = new byte[readUnsignedByte];
                readFully(this.in, mainHeader.extendedHeaderBytes);
                long read32 = ((long) read32(this.in)) & BodyPartID.bodyIdMax;
                CRC32 crc32 = new CRC32();
                crc32.update(mainHeader.extendedHeaderBytes);
                if (read32 != crc32.getValue()) {
                    throw new IOException("Extended header CRC32 verification failure");
                }
            }
            return mainHeader;
        }
        throw new IOException("Archive ends without any headers");
    }

    private LocalFileHeader readLocalFileHeader() throws IOException {
        byte[] readHeader = readHeader();
        if (readHeader == null) {
            return null;
        }
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(readHeader));
        int readUnsignedByte = dataInputStream.readUnsignedByte();
        byte[] bArr = new byte[(readUnsignedByte - 1)];
        dataInputStream.readFully(bArr);
        DataInputStream dataInputStream2 = new DataInputStream(new ByteArrayInputStream(bArr));
        LocalFileHeader localFileHeader = new LocalFileHeader();
        localFileHeader.archiverVersionNumber = dataInputStream2.readUnsignedByte();
        localFileHeader.minVersionToExtract = dataInputStream2.readUnsignedByte();
        localFileHeader.hostOS = dataInputStream2.readUnsignedByte();
        localFileHeader.arjFlags = dataInputStream2.readUnsignedByte();
        localFileHeader.method = dataInputStream2.readUnsignedByte();
        localFileHeader.fileType = dataInputStream2.readUnsignedByte();
        localFileHeader.reserved = dataInputStream2.readUnsignedByte();
        localFileHeader.dateTimeModified = read32(dataInputStream2);
        localFileHeader.compressedSize = ((long) read32(dataInputStream2)) & BodyPartID.bodyIdMax;
        localFileHeader.originalSize = ((long) read32(dataInputStream2)) & BodyPartID.bodyIdMax;
        localFileHeader.originalCrc32 = ((long) read32(dataInputStream2)) & BodyPartID.bodyIdMax;
        localFileHeader.fileSpecPosition = read16(dataInputStream2);
        localFileHeader.fileAccessMode = read16(dataInputStream2);
        pushedBackBytes(20);
        localFileHeader.firstChapter = dataInputStream2.readUnsignedByte();
        localFileHeader.lastChapter = dataInputStream2.readUnsignedByte();
        readExtraData(readUnsignedByte, dataInputStream2, localFileHeader);
        localFileHeader.name = readString(dataInputStream);
        localFileHeader.comment = readString(dataInputStream);
        ArrayList arrayList = new ArrayList();
        while (true) {
            int read16 = read16(this.in);
            if (read16 > 0) {
                Object obj = new byte[read16];
                readFully(this.in, obj);
                long read32 = ((long) read32(this.in)) & BodyPartID.bodyIdMax;
                CRC32 crc32 = new CRC32();
                crc32.update(obj);
                if (read32 == crc32.getValue()) {
                    arrayList.add(obj);
                } else {
                    throw new IOException("Extended header CRC32 verification failure");
                }
            }
            localFileHeader.extendedHeaders = (byte[][]) arrayList.toArray(new byte[arrayList.size()][]);
            return localFileHeader;
        }
    }

    private void readExtraData(int i, DataInputStream dataInputStream, LocalFileHeader localFileHeader) throws IOException {
        if (i >= 33) {
            localFileHeader.extendedFilePosition = read32(dataInputStream);
            if (i >= 45) {
                localFileHeader.dateTimeAccessed = read32(dataInputStream);
                localFileHeader.dateTimeCreated = read32(dataInputStream);
                localFileHeader.originalSizeEvenForVolumes = read32(dataInputStream);
                pushedBackBytes(12);
            }
            pushedBackBytes(4);
        }
    }

    public static boolean matches(byte[] bArr, int i) {
        return i >= 2 && (bArr[0] & 255) == 96 && (bArr[1] & 255) == 234;
    }

    public String getArchiveName() {
        return this.mainHeader.name;
    }

    public String getArchiveComment() {
        return this.mainHeader.comment;
    }

    public ArjArchiveEntry getNextEntry() throws IOException {
        InputStream inputStream = this.currentInputStream;
        if (inputStream != null) {
            IOUtils.skip(inputStream, Long.MAX_VALUE);
            this.currentInputStream.close();
            this.currentLocalFileHeader = null;
            this.currentInputStream = null;
        }
        this.currentLocalFileHeader = readLocalFileHeader();
        LocalFileHeader localFileHeader = this.currentLocalFileHeader;
        if (localFileHeader != null) {
            this.currentInputStream = new BoundedInputStream(this.in, localFileHeader.compressedSize);
            localFileHeader = this.currentLocalFileHeader;
            if (localFileHeader.method == 0) {
                this.currentInputStream = new CRC32VerifyingInputStream(this.currentInputStream, localFileHeader.originalSize, localFileHeader.originalCrc32);
            }
            return new ArjArchiveEntry(this.currentLocalFileHeader);
        }
        this.currentInputStream = null;
        return null;
    }

    public boolean canReadEntryData(ArchiveEntry archiveEntry) {
        return ((archiveEntry instanceof ArjArchiveEntry) && ((ArjArchiveEntry) archiveEntry).getMethod() == null) ? true : null;
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        LocalFileHeader localFileHeader = this.currentLocalFileHeader;
        if (localFileHeader == null) {
            throw new IllegalStateException("No current arj entry");
        } else if (localFileHeader.method == 0) {
            return this.currentInputStream.read(bArr, i, i2);
        } else {
            i = new StringBuilder();
            i.append("Unsupported compression method ");
            i.append(this.currentLocalFileHeader.method);
            throw new IOException(i.toString());
        }
    }
}
