package com.seven.movie.hotfix.pack.axmleditor.decode;

import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class IntWriter implements Closeable {
    private ByteBuffer intBB = ByteBuffer.allocate(4);
    private boolean m_bigEndian;
    private int m_position;
    private OutputStream m_stream;
    private ByteBuffer shortBB = ByteBuffer.allocate(2);

    public IntWriter(OutputStream outputStream, boolean z) {
        reset(outputStream, z);
    }

    public final void reset(OutputStream outputStream, boolean z) {
        this.m_stream = outputStream;
        this.m_bigEndian = z;
        this.m_position = null;
        outputStream = this.m_bigEndian != null ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN;
        this.shortBB.order(outputStream);
        this.intBB.order(outputStream);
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
        r0.flush();	 Catch:{ IOException -> 0x000d }
        r0 = r2.m_stream;	 Catch:{ IOException -> 0x000d }
        r0.close();	 Catch:{ IOException -> 0x000d }
    L_0x000d:
        r0 = 0;
        r1 = 0;
        r2.reset(r0, r1);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.hotfix.pack.axmleditor.decode.IntWriter.close():void");
    }

    public final OutputStream getStream() {
        return this.m_stream;
    }

    public final boolean isBigEndian() {
        return this.m_bigEndian;
    }

    public final void setBigEndian(boolean z) {
        this.m_bigEndian = z;
    }

    public final void writeByte(byte b) throws IOException {
        this.m_stream.write(b);
        this.m_position++;
    }

    public final int writeShort(short s) throws IOException {
        this.shortBB.clear();
        this.shortBB.putShort(s);
        this.m_stream.write(this.shortBB.array());
        this.m_position += (short) 2;
        return 2;
    }

    public final int writeInt(int i) throws IOException {
        this.intBB.clear();
        this.intBB.putInt(i);
        this.m_stream.write(this.intBB.array());
        this.m_position += 4;
        return 4;
    }

    public final void writeIntArray(int[] iArr) throws IOException {
        for (int writeInt : iArr) {
            writeInt(writeInt);
        }
    }

    public final void writeIntArray(int[] iArr, int i, int i2) throws IOException {
        i2 += i;
        while (i < i2) {
            writeInt(i);
            i++;
        }
    }

    public final int writeByteArray(byte[] bArr) throws IOException {
        this.m_stream.write(bArr);
        this.m_position += bArr.length;
        return bArr.length;
    }

    public final void skip(int i, byte b) throws IOException {
        for (int i2 = 0; i2 < i; i2++) {
            this.m_stream.write(b);
        }
        this.m_position += i;
    }

    public final void skipIntFFFF() throws IOException {
        writeInt(Integer.MAX_VALUE);
    }

    public final void skipInt0000() throws IOException {
        writeInt(0);
    }

    public final int getPosition() {
        return this.m_position;
    }
}
