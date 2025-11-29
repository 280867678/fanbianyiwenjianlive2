package org.eclipse.jetty.p144io.nio;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SocketChannel;
import org.eclipse.jetty.p144io.Buffer;
import org.eclipse.jetty.p144io.EndPoint;
import org.eclipse.jetty.util.StringUtil;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

/* renamed from: org.eclipse.jetty.io.nio.ChannelEndPoint */
/* loaded from: classes12.dex */
public class ChannelEndPoint implements EndPoint {
    private static final Logger LOG = Log.getLogger(ChannelEndPoint.class);
    protected final ByteChannel _channel;
    protected final ByteBuffer[] _gather2;
    private volatile boolean _ishut;
    protected final InetSocketAddress _local;
    protected volatile int _maxIdleTime;
    private volatile boolean _oshut;
    protected final InetSocketAddress _remote;
    protected final Socket _socket;

    @Override // org.eclipse.jetty.p144io.EndPoint
    public boolean blockReadable(long j) throws IOException {
        return true;
    }

    @Override // org.eclipse.jetty.p144io.EndPoint
    public boolean blockWritable(long j) throws IOException {
        return true;
    }

    @Override // org.eclipse.jetty.p144io.EndPoint
    public void flush() throws IOException {
    }

    public ChannelEndPoint(ByteChannel byteChannel) throws IOException {
        this._gather2 = new ByteBuffer[2];
        this._channel = byteChannel;
        this._socket = byteChannel instanceof SocketChannel ? ((SocketChannel) byteChannel).socket() : null;
        Socket socket = this._socket;
        if (socket != null) {
            this._local = (InetSocketAddress) socket.getLocalSocketAddress();
            this._remote = (InetSocketAddress) this._socket.getRemoteSocketAddress();
            this._maxIdleTime = this._socket.getSoTimeout();
            return;
        }
        this._remote = null;
        this._local = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ChannelEndPoint(ByteChannel byteChannel, int i) throws IOException {
        this._gather2 = new ByteBuffer[2];
        this._channel = byteChannel;
        this._maxIdleTime = i;
        this._socket = byteChannel instanceof SocketChannel ? ((SocketChannel) byteChannel).socket() : null;
        Socket socket = this._socket;
        if (socket != null) {
            this._local = (InetSocketAddress) socket.getLocalSocketAddress();
            this._remote = (InetSocketAddress) this._socket.getRemoteSocketAddress();
            this._socket.setSoTimeout(this._maxIdleTime);
            return;
        }
        this._remote = null;
        this._local = null;
    }

    @Override // org.eclipse.jetty.p144io.EndPoint
    public boolean isBlocking() {
        ByteChannel byteChannel = this._channel;
        return !(byteChannel instanceof SelectableChannel) || ((SelectableChannel) byteChannel).isBlocking();
    }

    @Override // org.eclipse.jetty.p144io.EndPoint
    public boolean isOpen() {
        return this._channel.isOpen();
    }

    protected final void shutdownChannelInput() throws IOException {
        Socket socket;
        LOG.debug("ishut {}", this);
        this._ishut = true;
        if (this._channel.isOpen() && (socket = this._socket) != null) {
            try {
                try {
                    if (!socket.isInputShutdown()) {
                        this._socket.shutdownInput();
                    }
                    if (!this._oshut) {
                        return;
                    }
                } catch (SocketException e) {
                    LOG.debug(e.toString(), new Object[0]);
                    LOG.ignore(e);
                    if (!this._oshut) {
                        return;
                    }
                }
                close();
            } catch (Throwable th) {
                if (this._oshut) {
                    close();
                }
                throw th;
            }
        }
    }

    @Override // org.eclipse.jetty.p144io.EndPoint
    public void shutdownInput() throws IOException {
        shutdownChannelInput();
    }

    protected final void shutdownChannelOutput() throws IOException {
        Socket socket;
        LOG.debug("oshut {}", this);
        this._oshut = true;
        if (this._channel.isOpen() && (socket = this._socket) != null) {
            try {
                try {
                    if (!socket.isOutputShutdown()) {
                        this._socket.shutdownOutput();
                    }
                    if (!this._ishut) {
                        return;
                    }
                } catch (SocketException e) {
                    LOG.debug(e.toString(), new Object[0]);
                    LOG.ignore(e);
                    if (!this._ishut) {
                        return;
                    }
                }
                close();
            } catch (Throwable th) {
                if (this._ishut) {
                    close();
                }
                throw th;
            }
        }
    }

    @Override // org.eclipse.jetty.p144io.EndPoint
    public void shutdownOutput() throws IOException {
        shutdownChannelOutput();
    }

    @Override // org.eclipse.jetty.p144io.EndPoint
    public boolean isOutputShutdown() {
        Socket socket;
        return this._oshut || !this._channel.isOpen() || ((socket = this._socket) != null && socket.isOutputShutdown());
    }

    @Override // org.eclipse.jetty.p144io.EndPoint
    public boolean isInputShutdown() {
        Socket socket;
        return this._ishut || !this._channel.isOpen() || ((socket = this._socket) != null && socket.isInputShutdown());
    }

    @Override // org.eclipse.jetty.p144io.EndPoint
    public void close() throws IOException {
        LOG.debug("close {}", this);
        this._channel.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
        if (r3 >= 0) goto L_0x004d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
        if (isOpen() == false) goto L_0x004d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
        if (isInputShutdown() != false) goto L_0x003f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
        shutdownInput();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
        if (isOutputShutdown() == false) goto L_0x004d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
        r5._channel.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
        r6 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0083, code lost:
        return r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0075 A[Catch: Exception -> 0x007b, TRY_LEAVE, TryCatch #1 {Exception -> 0x007b, blocks: (B:33:0x006d, B:35:0x0075), top: B:43:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    @Override // org.eclipse.jetty.p144io.EndPoint
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int fill(Buffer buffer) throws IOException {
        IOException e;
        int i;
        if (this._ishut) {
            return -1;
        }
        Buffer buffer2 = buffer.buffer();
        if (buffer2 instanceof NIOBuffer) {
            ByteBuffer byteBuffer = ((NIOBuffer) buffer2).getByteBuffer();
            try {
                try {
                    synchronized (byteBuffer) {
                        byteBuffer.position(buffer.putIndex());
                        i = this._channel.read(byteBuffer);
                        try {
                            buffer.setPutIndex(byteBuffer.position());
                            byteBuffer.position(0);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (IOException e2) {
                    e = e2;
                    i = 0;
                }
                try {
                    throw th;
                } catch (IOException e3) {
                    e = e3;
                    i = i;
                    LOG.debug("Exception while filling", e);
                    try {
                        if (this._channel.isOpen()) {
                            this._channel.close();
                        }
                    } catch (Exception e4) {
                        LOG.ignore(e4);
                    }
                    if (i > 0) {
                        return -1;
                    }
                    throw e;
                }
            }
        } else {
            throw new IOException("Not Implemented");
        }
    }

    @Override // org.eclipse.jetty.p144io.EndPoint
    public int flush(Buffer buffer) throws IOException {
        int i;
        Buffer buffer2 = buffer.buffer();
        if (buffer2 instanceof NIOBuffer) {
            ByteBuffer asReadOnlyBuffer = ((NIOBuffer) buffer2).getByteBuffer().asReadOnlyBuffer();
            asReadOnlyBuffer.position(buffer.getIndex());
            asReadOnlyBuffer.limit(buffer.putIndex());
            i = this._channel.write(asReadOnlyBuffer);
            if (i > 0) {
                buffer.skip(i);
            }
        } else if (buffer2 instanceof RandomAccessFileBuffer) {
            i = ((RandomAccessFileBuffer) buffer2).writeTo(this._channel, buffer.getIndex(), buffer.length());
            if (i > 0) {
                buffer.skip(i);
            }
        } else if (buffer.array() != null) {
            i = this._channel.write(ByteBuffer.wrap(buffer.array(), buffer.getIndex(), buffer.length()));
            if (i > 0) {
                buffer.skip(i);
            }
        } else {
            throw new IOException("Not Implemented");
        }
        return i;
    }

    @Override // org.eclipse.jetty.p144io.EndPoint
    public int flush(Buffer buffer, Buffer buffer2, Buffer buffer3) throws IOException {
        Buffer buffer4 = null;
        Buffer buffer5 = buffer == null ? null : buffer.buffer();
        if (buffer2 != null) {
            buffer4 = buffer2.buffer();
        }
        if ((this._channel instanceof GatheringByteChannel) && buffer != null && buffer.length() != 0 && (buffer5 instanceof NIOBuffer) && buffer2 != null && buffer2.length() != 0 && (buffer4 instanceof NIOBuffer)) {
            return gatheringFlush(buffer, ((NIOBuffer) buffer5).getByteBuffer(), buffer2, ((NIOBuffer) buffer4).getByteBuffer());
        }
        int flush = (buffer == null || buffer.length() <= 0) ? 0 : flush(buffer);
        if ((buffer == null || buffer.length() == 0) && buffer2 != null && buffer2.length() > 0) {
            flush += flush(buffer2);
        }
        return ((buffer == null || buffer.length() == 0) && (buffer2 == null || buffer2.length() == 0) && buffer3 != null && buffer3.length() > 0) ? flush(buffer3) + flush : flush;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int gatheringFlush(Buffer buffer, ByteBuffer byteBuffer, Buffer buffer2, ByteBuffer byteBuffer2) throws IOException {
        int write;
        synchronized (this) {
            ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            asReadOnlyBuffer.position(buffer.getIndex());
            asReadOnlyBuffer.limit(buffer.putIndex());
            ByteBuffer asReadOnlyBuffer2 = byteBuffer2.asReadOnlyBuffer();
            asReadOnlyBuffer2.position(buffer2.getIndex());
            asReadOnlyBuffer2.limit(buffer2.putIndex());
            this._gather2[0] = asReadOnlyBuffer;
            this._gather2[1] = asReadOnlyBuffer2;
            write = (int) ((GatheringByteChannel) this._channel).write(this._gather2);
            int length = buffer.length();
            if (write > length) {
                buffer.clear();
                buffer2.skip(write - length);
            } else if (write > 0) {
                buffer.skip(write);
            }
        }
        return write;
    }

    public ByteChannel getChannel() {
        return this._channel;
    }

    @Override // org.eclipse.jetty.p144io.EndPoint
    public String getLocalAddr() {
        if (this._socket == null) {
            return null;
        }
        InetSocketAddress inetSocketAddress = this._local;
        return (inetSocketAddress == null || inetSocketAddress.getAddress() == null || this._local.getAddress().isAnyLocalAddress()) ? StringUtil.ALL_INTERFACES : this._local.getAddress().getHostAddress();
    }

    @Override // org.eclipse.jetty.p144io.EndPoint
    public String getLocalHost() {
        if (this._socket == null) {
            return null;
        }
        InetSocketAddress inetSocketAddress = this._local;
        return (inetSocketAddress == null || inetSocketAddress.getAddress() == null || this._local.getAddress().isAnyLocalAddress()) ? StringUtil.ALL_INTERFACES : this._local.getAddress().getCanonicalHostName();
    }

    @Override // org.eclipse.jetty.p144io.EndPoint
    public int getLocalPort() {
        if (this._socket == null) {
            return 0;
        }
        InetSocketAddress inetSocketAddress = this._local;
        if (inetSocketAddress == null) {
            return -1;
        }
        return inetSocketAddress.getPort();
    }

    @Override // org.eclipse.jetty.p144io.EndPoint
    public String getRemoteAddr() {
        InetSocketAddress inetSocketAddress;
        if (this._socket == null || (inetSocketAddress = this._remote) == null) {
            return null;
        }
        return inetSocketAddress.getAddress().getHostAddress();
    }

    @Override // org.eclipse.jetty.p144io.EndPoint
    public String getRemoteHost() {
        InetSocketAddress inetSocketAddress;
        if (this._socket == null || (inetSocketAddress = this._remote) == null) {
            return null;
        }
        return inetSocketAddress.getAddress().getCanonicalHostName();
    }

    @Override // org.eclipse.jetty.p144io.EndPoint
    public int getRemotePort() {
        if (this._socket == null) {
            return 0;
        }
        InetSocketAddress inetSocketAddress = this._remote;
        if (inetSocketAddress == null) {
            return -1;
        }
        return inetSocketAddress.getPort();
    }

    @Override // org.eclipse.jetty.p144io.EndPoint
    public Object getTransport() {
        return this._channel;
    }

    @Override // org.eclipse.jetty.p144io.EndPoint
    public int getMaxIdleTime() {
        return this._maxIdleTime;
    }

    @Override // org.eclipse.jetty.p144io.EndPoint
    public void setMaxIdleTime(int i) throws IOException {
        if (!(this._socket == null || i == this._maxIdleTime)) {
            this._socket.setSoTimeout(i > 0 ? i : 0);
        }
        this._maxIdleTime = i;
    }
}
