package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.r70;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okio.Buffer;
import okio.BufferedSink;

/* loaded from: classes6.dex */
public final class x70 implements Closeable {
    public static final Logger OooOO0 = Logger.getLogger(s70.class.getName());
    public final r70.OooO0O0 OooO;
    public final BufferedSink OooO0Oo;
    public final Buffer OooO0o;
    public final boolean OooO0o0;
    public int OooO0oO = 16384;
    public boolean OooO0oo;

    public x70(BufferedSink bufferedSink, boolean z) {
        this.OooO0Oo = bufferedSink;
        this.OooO0o0 = z;
        Buffer buffer = new Buffer();
        this.OooO0o = buffer;
        this.OooO = new r70.OooO0O0(buffer);
    }

    public static void OooOOoo(BufferedSink bufferedSink, int i) throws IOException {
        bufferedSink.writeByte((i >>> 16) & 255);
        bufferedSink.writeByte((i >>> 8) & 255);
        bufferedSink.writeByte(i & 255);
    }

    public synchronized void OooO00o(a80 a80Var) throws IOException {
        if (!this.OooO0oo) {
            this.OooO0oO = a80Var.OooO0o(this.OooO0oO);
            if (a80Var.OooO0OO() != -1) {
                this.OooO.OooO0o0(a80Var.OooO0OO());
            }
            OooO0o0(0, 0, (byte) 4, (byte) 1);
            this.OooO0Oo.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void OooO0O0() throws IOException {
        if (this.OooO0oo) {
            throw new IOException("closed");
        } else if (this.OooO0o0) {
            if (OooOO0.isLoggable(Level.FINE)) {
                OooOO0.fine(j60.OooOOOo(">> CONNECTION %s", s70.OooO00o.hex()));
            }
            this.OooO0Oo.write(s70.OooO00o.toByteArray());
            this.OooO0Oo.flush();
        }
    }

    public synchronized void OooO0OO(boolean z, int i, Buffer buffer, int i2) throws IOException {
        if (!this.OooO0oo) {
            byte b = 0;
            if (z) {
                b = (byte) 1;
            }
            OooO0Oo(i, b, buffer, i2);
        } else {
            throw new IOException("closed");
        }
    }

    public void OooO0Oo(int i, byte b, Buffer buffer, int i2) throws IOException {
        OooO0o0(i, i2, (byte) 0, b);
        if (i2 > 0) {
            this.OooO0Oo.write(buffer, i2);
        }
    }

    public void OooO0o0(int i, int i2, byte b, byte b2) throws IOException {
        if (OooOO0.isLoggable(Level.FINE)) {
            OooOO0.fine(s70.OooO0O0(false, i, i2, b, b2));
        }
        int i3 = this.OooO0oO;
        if (i2 > i3) {
            s70.OooO0OO("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
            throw null;
        } else if ((Integer.MIN_VALUE & i) == 0) {
            OooOOoo(this.OooO0Oo, i2);
            this.OooO0Oo.writeByte(b & 255);
            this.OooO0Oo.writeByte(b2 & 255);
            this.OooO0Oo.writeInt(i & Integer.MAX_VALUE);
        } else {
            s70.OooO0OO("reserved bit set: %s", Integer.valueOf(i));
            throw null;
        }
    }

    public synchronized void OooO0oo(int i, p70 p70Var, byte[] bArr) throws IOException {
        if (this.OooO0oo) {
            throw new IOException("closed");
        } else if (p70Var.OooO0Oo != -1) {
            OooO0o0(0, bArr.length + 8, (byte) 7, (byte) 0);
            this.OooO0Oo.writeInt(i);
            this.OooO0Oo.writeInt(p70Var.OooO0Oo);
            if (bArr.length > 0) {
                this.OooO0Oo.write(bArr);
            }
            this.OooO0Oo.flush();
        } else {
            s70.OooO0OO("errorCode.httpCode == -1", new Object[0]);
            throw null;
        }
    }

    public synchronized void OooOO0(boolean z, int i, List<q70> list) throws IOException {
        if (!this.OooO0oo) {
            this.OooO.OooO0oO(list);
            long size = this.OooO0o.size();
            int min = (int) Math.min(this.OooO0oO, size);
            long j = min;
            int i2 = (size > j ? 1 : (size == j ? 0 : -1));
            byte b = i2 == 0 ? (byte) 4 : (byte) 0;
            if (z) {
                b = (byte) (b | 1);
            }
            OooO0o0(i, min, (byte) 1, b);
            this.OooO0Oo.write(this.OooO0o, j);
            if (i2 > 0) {
                OooOOo(i, size - j);
            }
        } else {
            throw new IOException("closed");
        }
    }

    public int OooOO0o() {
        return this.OooO0oO;
    }

    public synchronized void OooOOO(int i, int i2, List<q70> list) throws IOException {
        if (!this.OooO0oo) {
            this.OooO.OooO0oO(list);
            long size = this.OooO0o.size();
            int min = (int) Math.min(this.OooO0oO - 4, size);
            long j = min;
            int i3 = (size > j ? 1 : (size == j ? 0 : -1));
            OooO0o0(i, min + 4, (byte) 5, i3 == 0 ? (byte) 4 : (byte) 0);
            this.OooO0Oo.writeInt(i2 & Integer.MAX_VALUE);
            this.OooO0Oo.write(this.OooO0o, j);
            if (i3 > 0) {
                OooOOo(i, size - j);
            }
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void OooOOO0(boolean z, int i, int i2) throws IOException {
        if (!this.OooO0oo) {
            OooO0o0(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
            this.OooO0Oo.writeInt(i);
            this.OooO0Oo.writeInt(i2);
            this.OooO0Oo.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void OooOOOO(int i, p70 p70Var) throws IOException {
        if (this.OooO0oo) {
            throw new IOException("closed");
        } else if (p70Var.OooO0Oo != -1) {
            OooO0o0(i, 4, (byte) 3, (byte) 0);
            this.OooO0Oo.writeInt(p70Var.OooO0Oo);
            this.OooO0Oo.flush();
        } else {
            throw new IllegalArgumentException();
        }
    }

    public synchronized void OooOOOo(a80 a80Var) throws IOException {
        if (!this.OooO0oo) {
            int i = 0;
            OooO0o0(0, a80Var.OooOO0() * 6, (byte) 4, (byte) 0);
            while (i < 10) {
                if (a80Var.OooO0oO(i)) {
                    this.OooO0Oo.writeShort(i == 4 ? 3 : i == 7 ? 4 : i);
                    this.OooO0Oo.writeInt(a80Var.OooO0O0(i));
                }
                i++;
            }
            this.OooO0Oo.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final void OooOOo(int i, long j) throws IOException {
        while (j > 0) {
            int min = (int) Math.min(this.OooO0oO, j);
            long j2 = min;
            j -= j2;
            OooO0o0(i, min, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
            this.OooO0Oo.write(this.OooO0o, j2);
        }
    }

    public synchronized void OooOOo0(int i, long j) throws IOException {
        if (this.OooO0oo) {
            throw new IOException("closed");
        } else if (j == 0 || j > 2147483647L) {
            s70.OooO0OO("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
            throw null;
        } else {
            OooO0o0(i, 4, (byte) 8, (byte) 0);
            this.OooO0Oo.writeInt((int) j);
            this.OooO0Oo.flush();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.OooO0oo = true;
        this.OooO0Oo.close();
    }

    public synchronized void flush() throws IOException {
        if (!this.OooO0oo) {
            this.OooO0Oo.flush();
        } else {
            throw new IOException("closed");
        }
    }
}
