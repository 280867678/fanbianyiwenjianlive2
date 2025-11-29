package org.apache.commons.compress.compressors.gzip;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import org.apache.commons.compress.compressors.CompressorInputStream;

public class GzipCompressorInputStream extends CompressorInputStream {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int FCOMMENT = 16;
    private static final int FEXTRA = 4;
    private static final int FHCRC = 2;
    private static final int FNAME = 8;
    private static final int FRESERVED = 224;
    private final byte[] buf;
    private int bufUsed;
    private final CRC32 crc;
    private final boolean decompressConcatenated;
    private boolean endReached;
    private final InputStream in;
    private Inflater inf;
    private int memberSize;
    private final byte[] oneByte;
    private final GzipParameters parameters;

    static {
        Class cls = GzipCompressorInputStream.class;
    }

    public GzipCompressorInputStream(InputStream inputStream) throws IOException {
        this(inputStream, false);
    }

    public GzipCompressorInputStream(InputStream inputStream, boolean z) throws IOException {
        this.buf = new byte[8192];
        this.bufUsed = 0;
        this.inf = new Inflater(true);
        this.crc = new CRC32();
        this.endReached = false;
        this.oneByte = new byte[1];
        this.parameters = new GzipParameters();
        if (inputStream.markSupported()) {
            this.in = inputStream;
        } else {
            this.in = new BufferedInputStream(inputStream);
        }
        this.decompressConcatenated = z;
        init(true);
    }

    public GzipParameters getMetaData() {
        return this.parameters;
    }

    private boolean init(boolean z) throws IOException {
        int read = this.in.read();
        int read2 = this.in.read();
        if (read == -1 && !z) {
            return false;
        }
        if (read == 31) {
            if (read2 == 139) {
                z = new DataInputStream(this.in);
                read = z.readUnsignedByte();
                if (read == 8) {
                    read = z.readUnsignedByte();
                    if ((read & 224) == 0) {
                        this.parameters.setModificationTime((long) (readLittleEndianInt(z) * 1000));
                        int readUnsignedByte = z.readUnsignedByte();
                        if (readUnsignedByte == 2) {
                            this.parameters.setCompressionLevel(9);
                        } else if (readUnsignedByte == 4) {
                            this.parameters.setCompressionLevel(1);
                        }
                        this.parameters.setOperatingSystem(z.readUnsignedByte());
                        if ((read & 4) != 0) {
                            read2 = (z.readUnsignedByte() << 8) | z.readUnsignedByte();
                            while (true) {
                                readUnsignedByte = read2 - 1;
                                if (read2 <= 0) {
                                    break;
                                }
                                z.readUnsignedByte();
                                read2 = readUnsignedByte;
                            }
                        }
                        String str = "ISO-8859-1";
                        if ((read & 8) != 0) {
                            this.parameters.setFilename(new String(readToNull(z), str));
                        }
                        if ((read & 16) != 0) {
                            this.parameters.setComment(new String(readToNull(z), str));
                        }
                        if ((read & 2) != 0) {
                            z.readShort();
                        }
                        this.inf.reset();
                        this.crc.reset();
                        this.memberSize = 0;
                        return true;
                    }
                    throw new IOException("Reserved flags are set in the .gz header");
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unsupported compression method ");
                stringBuilder.append(read);
                stringBuilder.append(" in the .gz header");
                throw new IOException(stringBuilder.toString());
            }
        }
        throw new IOException(z ? "Input is not in the .gz format" : "Garbage after a valid .gz stream");
    }

    private byte[] readToNull(DataInputStream dataInputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int readUnsignedByte = dataInputStream.readUnsignedByte();
            if (readUnsignedByte == 0) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(readUnsignedByte);
        }
    }

    private int readLittleEndianInt(DataInputStream dataInputStream) throws IOException {
        return (dataInputStream.readUnsignedByte() << 24) | ((dataInputStream.readUnsignedByte() | (dataInputStream.readUnsignedByte() << 8)) | (dataInputStream.readUnsignedByte() << 16));
    }

    public int read() throws IOException {
        return read(this.oneByte, 0, 1) == -1 ? -1 : this.oneByte[0] & 255;
    }

    public int read(byte[] r11, int r12, int r13) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r10 = this;
        r0 = r10.endReached;
        r1 = -1;
        if (r0 == 0) goto L_0x0006;
    L_0x0005:
        return r1;
    L_0x0006:
        r0 = 0;
        r2 = r12;
        r12 = 0;
    L_0x0009:
        if (r13 <= 0) goto L_0x00de;
    L_0x000b:
        r3 = r10.inf;
        r3 = r3.needsInput();
        if (r3 == 0) goto L_0x0037;
    L_0x0013:
        r3 = r10.in;
        r4 = r10.buf;
        r4 = r4.length;
        r3.mark(r4);
        r3 = r10.in;
        r4 = r10.buf;
        r3 = r3.read(r4);
        r10.bufUsed = r3;
        r3 = r10.bufUsed;
        if (r3 == r1) goto L_0x0031;
    L_0x0029:
        r4 = r10.inf;
        r5 = r10.buf;
        r4.setInput(r5, r0, r3);
        goto L_0x0037;
    L_0x0031:
        r11 = new java.io.EOFException;
        r11.<init>();
        throw r11;
    L_0x0037:
        r3 = r10.inf;	 Catch:{ DataFormatException -> 0x00d6 }
        r3 = r3.inflate(r11, r2, r13);	 Catch:{ DataFormatException -> 0x00d6 }
        r4 = r10.crc;
        r4.update(r11, r2, r3);
        r4 = r10.memberSize;
        r4 = r4 + r3;
        r10.memberSize = r4;
        r2 = r2 + r3;
        r13 = r13 - r3;
        r12 = r12 + r3;
        r10.count(r3);
        r3 = r10.inf;
        r3 = r3.finished();
        if (r3 == 0) goto L_0x0009;
    L_0x0055:
        r3 = r10.in;
        r3.reset();
        r3 = r10.bufUsed;
        r4 = r10.inf;
        r4 = r4.getRemaining();
        r3 = r3 - r4;
        r4 = r10.in;
        r5 = (long) r3;
        r3 = r4.skip(r5);
        r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1));
        if (r7 != 0) goto L_0x00d0;
    L_0x006e:
        r10.bufUsed = r0;
        r3 = new java.io.DataInputStream;
        r4 = r10.in;
        r3.<init>(r4);
        r4 = 0;
        r5 = r4;
        r4 = 0;
    L_0x007b:
        r7 = 4;
        if (r4 >= r7) goto L_0x008a;
    L_0x007e:
        r7 = r3.readUnsignedByte();
        r7 = (long) r7;
        r9 = r4 * 8;
        r7 = r7 << r9;
        r5 = r5 | r7;
        r4 = r4 + 1;
        goto L_0x007b;
    L_0x008a:
        r4 = r10.crc;
        r8 = r4.getValue();
        r4 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1));
        if (r4 != 0) goto L_0x00c8;
    L_0x0094:
        r4 = 0;
        r5 = 0;
    L_0x0096:
        if (r4 >= r7) goto L_0x00a3;
    L_0x0098:
        r6 = r3.readUnsignedByte();
        r8 = r4 * 8;
        r6 = r6 << r8;
        r5 = r5 | r6;
        r4 = r4 + 1;
        goto L_0x0096;
    L_0x00a3:
        r3 = r10.memberSize;
        if (r5 != r3) goto L_0x00c0;
    L_0x00a7:
        r3 = r10.decompressConcatenated;
        if (r3 == 0) goto L_0x00b1;
    L_0x00ab:
        r3 = r10.init(r0);
        if (r3 != 0) goto L_0x0009;
    L_0x00b1:
        r11 = r10.inf;
        r11.end();
        r11 = 0;
        r10.inf = r11;
        r11 = 1;
        r10.endReached = r11;
        if (r12 != 0) goto L_0x00bf;
    L_0x00be:
        r12 = -1;
    L_0x00bf:
        return r12;
    L_0x00c0:
        r11 = new java.io.IOException;
        r12 = "Gzip-compressed data is corrupt(uncompressed size mismatch)";
        r11.<init>(r12);
        throw r11;
    L_0x00c8:
        r11 = new java.io.IOException;
        r12 = "Gzip-compressed data is corrupt (CRC32 error)";
        r11.<init>(r12);
        throw r11;
    L_0x00d0:
        r11 = new java.io.IOException;
        r11.<init>();
        throw r11;
    L_0x00d6:
        r11 = new java.io.IOException;
        r12 = "Gzip-compressed data is corrupt";
        r11.<init>(r12);
        throw r11;
    L_0x00de:
        return r12;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream.read(byte[], int, int):int");
    }

    public static boolean matches(byte[] bArr, int i) {
        return i >= 2 && bArr[0] == 31 && bArr[1] == -117;
    }

    public void close() throws IOException {
        Inflater inflater = this.inf;
        if (inflater != null) {
            inflater.end();
            this.inf = null;
        }
        InputStream inputStream = this.in;
        if (inputStream != System.in) {
            inputStream.close();
        }
    }
}
