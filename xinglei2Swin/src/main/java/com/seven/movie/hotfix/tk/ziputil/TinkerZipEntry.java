package com.seven.movie.hotfix.tk.ziputil;

import com.seven.movie.common.utils.IOUtils;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.zip.ZipException;
import org.bouncycastle.asn1.cmc.BodyPartID;

public class TinkerZipEntry implements ZipConstants, Cloneable {
    public static final int DEFLATED = 8;
    public static final int STORED = 0;
    String comment;
    long compressedSize = -1;
    int compressionMethod = -1;
    long crc = -1;
    long dataOffset = -1;
    byte[] extra;
    long localHeaderRelOffset = -1;
    int modDate = -1;
    String name;
    long size = -1;
    int time = -1;

    public TinkerZipEntry(String str, String str2, long j, long j2, long j3, int i, int i2, int i3, byte[] bArr, long j4, long j5) {
        this.name = str;
        this.comment = str2;
        this.crc = j;
        this.compressedSize = j2;
        this.size = j3;
        this.compressionMethod = i;
        this.time = i2;
        this.modDate = i3;
        this.extra = bArr;
        this.localHeaderRelOffset = j4;
        this.dataOffset = j5;
    }

    public TinkerZipEntry(String str) {
        if (str != null) {
            validateStringLength("Name", str);
            this.name = str;
            return;
        }
        throw new NullPointerException("name == null");
    }

    public TinkerZipEntry(TinkerZipEntry tinkerZipEntry) {
        this.name = tinkerZipEntry.name;
        this.comment = tinkerZipEntry.comment;
        this.time = tinkerZipEntry.time;
        this.size = tinkerZipEntry.size;
        this.compressedSize = tinkerZipEntry.compressedSize;
        this.crc = tinkerZipEntry.crc;
        this.compressionMethod = tinkerZipEntry.compressionMethod;
        this.modDate = tinkerZipEntry.modDate;
        this.extra = tinkerZipEntry.extra;
        this.localHeaderRelOffset = tinkerZipEntry.localHeaderRelOffset;
        this.dataOffset = tinkerZipEntry.dataOffset;
    }

    public TinkerZipEntry(TinkerZipEntry tinkerZipEntry, String str) {
        this.name = str;
        this.comment = tinkerZipEntry.comment;
        this.time = tinkerZipEntry.time;
        this.size = tinkerZipEntry.size;
        this.compressedSize = tinkerZipEntry.compressedSize;
        this.crc = tinkerZipEntry.crc;
        this.compressionMethod = tinkerZipEntry.compressionMethod;
        this.modDate = tinkerZipEntry.modDate;
        this.extra = tinkerZipEntry.extra;
        this.localHeaderRelOffset = tinkerZipEntry.localHeaderRelOffset;
        this.dataOffset = tinkerZipEntry.dataOffset;
    }

    TinkerZipEntry(byte[] bArr, InputStream inputStream, Charset charset, boolean z) throws IOException {
        Streams.readFully(inputStream, bArr, 0, bArr.length);
        bArr = HeapBufferIterator.iterator(bArr, 0, bArr.length, ByteOrder.LITTLE_ENDIAN);
        int readInt = bArr.readInt();
        if (((long) readInt) != ZipConstants.CENSIG) {
            TinkerZipFile.throwZipException("unknown", (long) inputStream.available(), "unknown", 0, "Central Directory Entry", readInt);
        }
        bArr.seek(true);
        z = bArr.readShort() & true;
        if ((z & 1) == 0) {
            if (z & 2048) {
                charset = Charset.forName("UTF-8");
            }
            this.compressionMethod = bArr.readShort() & true;
            this.time = bArr.readShort() & true;
            this.modDate = bArr.readShort() & true;
            this.crc = ((long) bArr.readInt()) & BodyPartID.bodyIdMax;
            this.compressedSize = ((long) bArr.readInt()) & BodyPartID.bodyIdMax;
            this.size = ((long) bArr.readInt()) & BodyPartID.bodyIdMax;
            z = bArr.readShort() & true;
            int readShort = bArr.readShort() & 65535;
            int readShort2 = 65535 & bArr.readShort();
            bArr.seek(42);
            this.localHeaderRelOffset = BodyPartID.bodyIdMax & ((long) bArr.readInt());
            bArr = new byte[z];
            Streams.readFully(inputStream, bArr, 0, bArr.length);
            if (containsNulByte(bArr)) {
                charset = new StringBuilder();
                charset.append("Filename contains NUL byte: ");
                charset.append(Arrays.toString(bArr));
                throw new ZipException(charset.toString());
            }
            this.name = new String(bArr, 0, bArr.length, charset);
            if (readShort > 0) {
                this.extra = new byte[readShort];
                Streams.readFully(inputStream, this.extra, 0, readShort);
            }
            if (readShort2 > 0) {
                bArr = new byte[readShort2];
                Streams.readFully(inputStream, bArr, 0, readShort2);
                this.comment = new String(bArr, 0, bArr.length, charset);
                return;
            }
            return;
        }
        inputStream = new StringBuilder();
        inputStream.append("Invalid General Purpose Bit Flag: ");
        inputStream.append(z);
        throw new ZipException(inputStream.toString());
    }

    private static boolean containsNulByte(byte[] bArr) {
        for (byte b : bArr) {
            if (b == (byte) 0) {
                return 1;
            }
        }
        return false;
    }

    private static void validateStringLength(String str, String str2) {
        str2 = str2.getBytes(Charset.forName("UTF-8"));
        if (str2.length > 65535) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(" too long: ");
            stringBuilder.append(str2.length);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }

    public String getComment() {
        return this.comment;
    }

    public void setComment(String str) {
        if (str == null) {
            this.comment = null;
            return;
        }
        validateStringLength("Comment", str);
        this.comment = str;
    }

    public long getCompressedSize() {
        return this.compressedSize;
    }

    public void setCompressedSize(long j) {
        this.compressedSize = j;
    }

    public long getCrc() {
        return this.crc;
    }

    public void setCrc(long j) {
        if (j < 0 || j > BodyPartID.bodyIdMax) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Bad CRC32: ");
            stringBuilder.append(j);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        this.crc = j;
    }

    public byte[] getExtra() {
        return this.extra;
    }

    public void setExtra(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length > 65535) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Extra data too long: ");
                stringBuilder.append(bArr.length);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        this.extra = bArr;
    }

    public int getMethod() {
        return this.compressionMethod;
    }

    public void setMethod(int i) {
        if (i != 0) {
            if (i != 8) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Bad method: ");
                stringBuilder.append(i);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        this.compressionMethod = i;
    }

    public String getName() {
        return this.name;
    }

    public long getSize() {
        return this.size;
    }

    public void setSize(long j) {
        if (j >= 0) {
            this.size = j;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Bad size: ");
        stringBuilder.append(j);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public long getTime() {
        if (this.time == -1) {
            return -1;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(14, 0);
        int i = this.modDate;
        int i2 = ((i >> 9) & 127) + 1980;
        int i3 = ((i >> 5) & 15) - 1;
        int i4 = i & 31;
        i = this.time;
        gregorianCalendar.set(i2, i3, i4, (i >> 11) & 31, (i >> 5) & 63, (i & 31) << 1);
        return gregorianCalendar.getTime().getTime();
    }

    public void setTime(long j) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(new Date(j));
        if (gregorianCalendar.get(1) < 1980) {
            this.modDate = 33;
            this.time = 0;
            return;
        }
        this.modDate = gregorianCalendar.get(5);
        this.modDate = ((gregorianCalendar.get(2) + 1) << 5) | this.modDate;
        this.modDate = ((gregorianCalendar.get(1) - 1980) << 9) | this.modDate;
        this.time = gregorianCalendar.get(13) >> 1;
        this.time = (gregorianCalendar.get(12) << 5) | this.time;
        this.time = (gregorianCalendar.get(11) << 11) | this.time;
    }

    public boolean isDirectory() {
        String str = this.name;
        return str.charAt(str.length() - 1) == IOUtils.DIR_SEPARATOR_UNIX;
    }

    public long getDataOffset() {
        return this.dataOffset;
    }

    public void setDataOffset(long j) {
        this.dataOffset = j;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("name:");
        stringBuilder.append(this.name);
        stringBuffer.append(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("\ncomment:");
        stringBuilder.append(this.comment);
        stringBuffer.append(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("\ntime:");
        stringBuilder.append(this.time);
        stringBuffer.append(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("\nsize:");
        stringBuilder.append(this.size);
        stringBuffer.append(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("\ncompressedSize:");
        stringBuilder.append(this.compressedSize);
        stringBuffer.append(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("\ncrc:");
        stringBuilder.append(this.crc);
        stringBuffer.append(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("\ncompressionMethod:");
        stringBuilder.append(this.compressionMethod);
        stringBuffer.append(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("\nmodDate:");
        stringBuilder.append(this.modDate);
        stringBuffer.append(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("\nextra length:");
        stringBuilder.append(this.extra.length);
        stringBuffer.append(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("\nlocalHeaderRelOffset:");
        stringBuilder.append(this.localHeaderRelOffset);
        stringBuffer.append(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("\ndataOffset:");
        stringBuilder.append(this.dataOffset);
        stringBuffer.append(stringBuilder.toString());
        return stringBuffer.toString();
    }

    public Object clone() {
        try {
            TinkerZipEntry tinkerZipEntry = (TinkerZipEntry) super.clone();
            tinkerZipEntry.extra = this.extra != null ? (byte[]) this.extra.clone() : null;
            return tinkerZipEntry;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj instanceof TinkerZipEntry) {
            return this.name.equals(((TinkerZipEntry) obj).name);
        }
        return null;
    }
}
