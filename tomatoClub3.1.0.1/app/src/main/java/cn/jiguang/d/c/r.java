package cn.jiguang.d.c;

import java.io.EOFException;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;

/* loaded from: classes.dex */
public final class r extends a {
    private r(long j) {
        super(SocketChannel.open(), j);
    }

    private byte[] a(int i) {
        SocketChannel socketChannel = (SocketChannel) this.b.channel();
        byte[] bArr = new byte[i];
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        this.b.interestOps(1);
        int i2 = 0;
        while (i2 < i) {
            try {
                if (this.b.isReadable()) {
                    long read = socketChannel.read(wrap);
                    if (read >= 0) {
                        i2 += (int) read;
                        if (i2 < i && System.currentTimeMillis() > this.a) {
                            throw new SocketTimeoutException();
                        }
                    } else {
                        throw new EOFException();
                    }
                } else {
                    a.a(this.b, this.a);
                }
            } finally {
                if (this.b.isValid()) {
                    this.b.interestOps(0);
                }
            }
        }
        return bArr;
    }

    public static byte[] a(SocketAddress socketAddress, SocketAddress socketAddress2, byte[] bArr, long j) {
        r rVar = new r(j);
        try {
            SocketChannel socketChannel = (SocketChannel) rVar.b.channel();
            if (!socketChannel.connect(socketAddress2)) {
                rVar.b.interestOps(8);
                while (!socketChannel.finishConnect()) {
                    if (!rVar.b.isConnectable()) {
                        a.a(rVar.b, rVar.a);
                    }
                }
                if (rVar.b.isValid()) {
                    rVar.b.interestOps(0);
                }
            }
            SocketChannel socketChannel2 = (SocketChannel) rVar.b.channel();
            ByteBuffer[] byteBufferArr = {ByteBuffer.wrap(new byte[]{(byte) (bArr.length >>> 8), (byte) (bArr.length & 255)}), ByteBuffer.wrap(bArr)};
            rVar.b.interestOps(4);
            int i = 0;
            while (i < bArr.length + 2) {
                if (rVar.b.isWritable()) {
                    long write = socketChannel2.write(byteBufferArr);
                    if (write >= 0) {
                        i += (int) write;
                        if (i < bArr.length + 2 && System.currentTimeMillis() > rVar.a) {
                            throw new SocketTimeoutException();
                        }
                    } else {
                        throw new EOFException();
                    }
                } else {
                    a.a(rVar.b, rVar.a);
                }
            }
            if (rVar.b.isValid()) {
                rVar.b.interestOps(0);
            }
            byte[] a = rVar.a(2);
            byte[] a2 = rVar.a(((a[0] & 255) << 8) + (a[1] & 255));
            rVar.b.channel();
            return a2;
        } finally {
            rVar.a();
        }
    }
}
