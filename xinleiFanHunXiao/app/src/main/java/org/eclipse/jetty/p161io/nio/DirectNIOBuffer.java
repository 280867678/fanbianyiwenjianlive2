package org.eclipse.jetty.p161io.nio;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import org.eclipse.jetty.p161io.AbstractBuffer;
import org.eclipse.jetty.p161io.Buffer;
import org.eclipse.jetty.util.C10078IO;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

/* renamed from: org.eclipse.jetty.io.nio.DirectNIOBuffer */
/* loaded from: classes6.dex */
public class DirectNIOBuffer extends AbstractBuffer implements NIOBuffer {
    private static final Logger LOG = Log.getLogger(DirectNIOBuffer.class);
    protected final ByteBuffer _buf;
    private ReadableByteChannel _in;
    private InputStream _inStream;
    private WritableByteChannel _out;
    private OutputStream _outStream;

    @Override // org.eclipse.jetty.p161io.Buffer
    public byte[] array() {
        return null;
    }

    @Override // org.eclipse.jetty.p161io.nio.NIOBuffer
    public boolean isDirect() {
        return true;
    }

    public DirectNIOBuffer(int i) {
        super(2, false);
        this._buf = ByteBuffer.allocateDirect(i);
        this._buf.position(0);
        ByteBuffer byteBuffer = this._buf;
        byteBuffer.limit(byteBuffer.capacity());
    }

    public DirectNIOBuffer(ByteBuffer byteBuffer, boolean z) {
        super(z ? 0 : 2, false);
        if (byteBuffer.isDirect()) {
            this._buf = byteBuffer;
            setGetIndex(byteBuffer.position());
            setPutIndex(byteBuffer.limit());
            return;
        }
        throw new IllegalArgumentException();
    }

    public DirectNIOBuffer(File file) throws IOException {
        super(1, false);
        Throwable th;
        FileInputStream fileInputStream;
        FileChannel fileChannel = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                fileChannel = fileInputStream.getChannel();
                this._buf = fileChannel.map(FileChannel.MapMode.READ_ONLY, 0L, file.length());
                setGetIndex(0);
                setPutIndex((int) file.length());
                this._access = 0;
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException e) {
                        LOG.ignore(e);
                    }
                }
                C10078IO.close(fileInputStream);
            } catch (Throwable th2) {
                th = th2;
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException e2) {
                        LOG.ignore(e2);
                    }
                }
                C10078IO.close(fileInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    @Override // org.eclipse.jetty.p161io.Buffer
    public int capacity() {
        return this._buf.capacity();
    }

    @Override // org.eclipse.jetty.p161io.Buffer
    public byte peek(int i) {
        return this._buf.get(i);
    }

    @Override // org.eclipse.jetty.p161io.Buffer
    public int peek(int i, byte[] bArr, int i2, int i3) {
        if ((i + i3 > capacity() && (i3 = capacity() - i) == 0) || i3 < 0) {
            return -1;
        }
        try {
            this._buf.position(i);
            this._buf.get(bArr, i2, i3);
            return i3;
        } finally {
            this._buf.position(0);
        }
    }

    @Override // org.eclipse.jetty.p161io.Buffer
    public void poke(int i, byte b) {
        if (isReadOnly()) {
            throw new IllegalStateException("READONLY");
        } else if (i < 0) {
            throw new IllegalArgumentException("index<0: " + i + "<0");
        } else if (i <= capacity()) {
            this._buf.put(i, b);
        } else {
            throw new IllegalArgumentException("index>capacity(): " + i + ">" + capacity());
        }
    }

    @Override // org.eclipse.jetty.p161io.AbstractBuffer, org.eclipse.jetty.p161io.Buffer
    public int poke(int i, Buffer buffer) {
        if (!isReadOnly()) {
            byte[] array = buffer.array();
            if (array != null) {
                return poke(i, array, buffer.getIndex(), buffer.length());
            }
            Buffer buffer2 = buffer.buffer();
            if (!(buffer2 instanceof DirectNIOBuffer)) {
                return super.poke(i, buffer);
            }
            ByteBuffer byteBuffer = ((DirectNIOBuffer) buffer2)._buf;
            ByteBuffer byteBuffer2 = this._buf;
            if (byteBuffer == byteBuffer2) {
                byteBuffer = byteBuffer2.duplicate();
            }
            try {
                this._buf.position(i);
                int remaining = this._buf.remaining();
                int length = buffer.length();
                if (length <= remaining) {
                    remaining = length;
                }
                byteBuffer.position(buffer.getIndex());
                byteBuffer.limit(buffer.getIndex() + remaining);
                this._buf.put(byteBuffer);
                return remaining;
            } finally {
                this._buf.position(0);
                byteBuffer.limit(byteBuffer.capacity());
                byteBuffer.position(0);
            }
        } else {
            throw new IllegalStateException("READONLY");
        }
    }

    @Override // org.eclipse.jetty.p161io.AbstractBuffer, org.eclipse.jetty.p161io.Buffer
    public int poke(int i, byte[] bArr, int i2, int i3) {
        if (isReadOnly()) {
            throw new IllegalStateException("READONLY");
        } else if (i < 0) {
            throw new IllegalArgumentException("index<0: " + i + "<0");
        } else if (i + i3 <= capacity() || (i3 = capacity() - i) >= 0) {
            try {
                this._buf.position(i);
                int remaining = this._buf.remaining();
                if (i3 <= remaining) {
                    remaining = i3;
                }
                if (remaining > 0) {
                    this._buf.put(bArr, i2, remaining);
                }
                return remaining;
            } finally {
                this._buf.position(0);
            }
        } else {
            throw new IllegalArgumentException("index>capacity(): " + i + ">" + capacity());
        }
    }

    @Override // org.eclipse.jetty.p161io.nio.NIOBuffer
    public ByteBuffer getByteBuffer() {
        return this._buf;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
        r9._in = null;
        r9._inStream = r10;
     */
    @Override // org.eclipse.jetty.p161io.AbstractBuffer, org.eclipse.jetty.p161io.Buffer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int readFrom(java.io.InputStream r10, int r11) throws java.io.IOException {
        /*
            r9 = this;
            java.nio.channels.ReadableByteChannel r0 = r9._in
            if (r0 == 0) goto Le
            boolean r0 = r0.isOpen()
            if (r0 == 0) goto Le
            java.io.InputStream r0 = r9._inStream
            if (r10 == r0) goto L16
        Le:
            java.nio.channels.ReadableByteChannel r0 = java.nio.channels.Channels.newChannel(r10)
            r9._in = r0
            r9._inStream = r10
        L16:
            if (r11 < 0) goto L1e
            int r0 = r9.space()
            if (r11 <= r0) goto L22
        L1e:
            int r11 = r9.space()
        L22:
            int r0 = r9.putIndex()
            r1 = 0
            r3 = r11
            r2 = r0
            r0 = 0
            r4 = 0
            r5 = 0
        L2c:
            r6 = 0
            if (r0 >= r11) goto L87
            java.nio.ByteBuffer r5 = r9._buf     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L64
            r5.position(r2)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L64
            java.nio.ByteBuffer r5 = r9._buf     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L64
            int r7 = r2 + r3
            r5.limit(r7)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L64
            java.nio.channels.ReadableByteChannel r5 = r9._in     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L64
            java.nio.ByteBuffer r7 = r9._buf     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L64
            int r5 = r5.read(r7)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L64
            if (r5 >= 0) goto L4a
            r9._in = r6     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L64
            r9._inStream = r10     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L64
            goto L87
        L4a:
            if (r5 <= 0) goto L54
            int r2 = r2 + r5
            int r0 = r0 + r5
            int r3 = r3 - r5
            r9.setPutIndex(r2)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L64
            r4 = 0
            goto L5b
        L54:
            int r7 = r4 + 1
            r8 = 1
            if (r4 <= r8) goto L5a
            goto L87
        L5a:
            r4 = r7
        L5b:
            int r7 = r10.available()     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L64
            if (r7 > 0) goto L2c
            goto L87
        L62:
            r11 = move-exception
            goto L6a
        L64:
            r11 = move-exception
            r9._in = r6     // Catch: java.lang.Throwable -> L62
            r9._inStream = r10     // Catch: java.lang.Throwable -> L62
            throw r11     // Catch: java.lang.Throwable -> L62
        L6a:
            java.nio.channels.ReadableByteChannel r0 = r9._in
            if (r0 == 0) goto L78
            boolean r0 = r0.isOpen()
            if (r0 != 0) goto L78
            r9._in = r6
            r9._inStream = r10
        L78:
            java.nio.ByteBuffer r10 = r9._buf
            r10.position(r1)
            java.nio.ByteBuffer r10 = r9._buf
            int r0 = r10.capacity()
            r10.limit(r0)
            throw r11
        L87:
            if (r5 >= 0) goto La9
            if (r0 != 0) goto La9
            r11 = -1
            java.nio.channels.ReadableByteChannel r0 = r9._in
            if (r0 == 0) goto L9a
            boolean r0 = r0.isOpen()
            if (r0 != 0) goto L9a
            r9._in = r6
            r9._inStream = r10
        L9a:
            java.nio.ByteBuffer r10 = r9._buf
            r10.position(r1)
            java.nio.ByteBuffer r10 = r9._buf
            int r0 = r10.capacity()
            r10.limit(r0)
            return r11
        La9:
            java.nio.channels.ReadableByteChannel r11 = r9._in
            if (r11 == 0) goto Lb7
            boolean r11 = r11.isOpen()
            if (r11 != 0) goto Lb7
            r9._in = r6
            r9._inStream = r10
        Lb7:
            java.nio.ByteBuffer r10 = r9._buf
            r10.position(r1)
            java.nio.ByteBuffer r10 = r9._buf
            int r11 = r10.capacity()
            r10.limit(r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.p161io.nio.DirectNIOBuffer.readFrom(java.io.InputStream, int):int");
    }

    @Override // org.eclipse.jetty.p161io.AbstractBuffer, org.eclipse.jetty.p161io.Buffer
    public void writeTo(OutputStream outputStream) throws IOException {
        int write;
        WritableByteChannel writableByteChannel = this._out;
        if (writableByteChannel == null || !writableByteChannel.isOpen() || outputStream != this._outStream) {
            this._out = Channels.newChannel(outputStream);
            this._outStream = outputStream;
        }
        synchronized (this._buf) {
            loop0: while (true) {
                int i = 0;
                while (hasContent() && this._out.isOpen()) {
                    try {
                        this._buf.position(getIndex());
                        this._buf.limit(putIndex());
                        write = this._out.write(this._buf);
                        if (write < 0) {
                            break loop0;
                        } else if (write > 0) {
                            break;
                        } else {
                            i++;
                            if (i > 1) {
                                break loop0;
                            }
                        }
                    } catch (IOException e) {
                        this._out = null;
                        this._outStream = null;
                        throw e;
                    }
                }
                skip(write);
            }
            if (this._out != null && !this._out.isOpen()) {
                this._out = null;
                this._outStream = null;
            }
            this._buf.position(0);
            this._buf.limit(this._buf.capacity());
        }
    }
}
