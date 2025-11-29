package com.seven.movie.hotfix.pack.axmleditor.decode;

import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

public final class IntReader implements Closeable {
    private boolean m_bigEndian;
    private int m_position;
    private InputStream m_stream;

    public IntReader(InputStream inputStream, boolean z) {
        reset(inputStream, z);
    }

    public final void reset(InputStream inputStream, boolean z) {
        this.m_stream = new BufferedInputStream(inputStream);
        this.m_bigEndian = z;
        this.m_position = null;
    }

    public final void close() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        r0 = r2.m_stream;
        if (r0 != 0) goto L_0x0005;
    L_0x0004:
        return;
    L_0x0005:
        r0.close();	 Catch:{ IOException -> 0x0008 }
    L_0x0008:
        r0 = 0;
        r1 = 0;
        r2.reset(r0, r1);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.hotfix.pack.axmleditor.decode.IntReader.close():void");
    }

    public final InputStream getStream() {
        return this.m_stream;
    }

    public final boolean isBigEndian() {
        return this.m_bigEndian;
    }

    public final void setBigEndian(boolean z) {
        this.m_bigEndian = z;
    }

    public final int readByte() throws IOException {
        return readInt(1);
    }

    public final int readShort() throws IOException {
        return readInt(2);
    }

    public final int readInt() throws IOException {
        return readInt(4);
    }

    public final int readInt(int i) throws IOException {
        if (i < 0 || i > 4) {
            throw new IllegalArgumentException();
        }
        int i2 = 0;
        int read;
        if (this.m_bigEndian) {
            i = (i - 1) * 8;
            while (i >= 0) {
                read = this.m_stream.read();
                if (read != -1) {
                    this.m_position++;
                    i2 |= read << i;
                    i -= 8;
                } else {
                    throw new EOFException();
                }
            }
            return i2;
        }
        i *= 8;
        read = 0;
        while (i2 != i) {
            int read2 = this.m_stream.read();
            if (read2 != -1) {
                this.m_position++;
                read |= read2 << i2;
                i2 += 8;
            } else {
                throw new EOFException();
            }
        }
        return read;
    }

    public final int[] readIntArray(int i) throws IOException {
        int[] iArr = new int[i];
        readIntArray(iArr, 0, i);
        return iArr;
    }

    public final void readIntArray(int[] iArr, int i, int i2) throws IOException {
        while (i2 > 0) {
            int i3 = i + 1;
            iArr[i] = readInt();
            i2--;
            i = i3;
        }
    }

    public final byte[] readByteArray(int i) throws IOException {
        byte[] bArr = new byte[i];
        int read = this.m_stream.read(bArr);
        this.m_position += read;
        if (read == i) {
            return bArr;
        }
        throw new EOFException();
    }

    public final void skip(int i) throws IOException {
        if (i > 0) {
            long j = (long) i;
            long skip = this.m_stream.skip(j);
            this.m_position = (int) (((long) this.m_position) + skip);
            if (skip != j) {
                throw new EOFException();
            }
        }
    }

    public final void skipInt() throws IOException {
        skip(4);
    }

    public final int available() throws IOException {
        return this.m_stream.available();
    }

    public final int getPosition() {
        return this.m_position;
    }
}
