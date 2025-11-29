package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.text.cea.Cea608Decoder;
import com.google.android.exoplayer2.util.r70;
import com.tencent.smtt.export.external.interfaces.ISelectionInterface;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Source;
import okio.Timeout;

/* loaded from: classes6.dex */
public final class v70 implements Closeable {
    public static final Logger OooO0oo = Logger.getLogger(s70.class.getName());
    public final BufferedSource OooO0Oo;
    public final boolean OooO0o;
    public final OooO00o OooO0o0;
    public final r70.OooO00o OooO0oO;

    /* loaded from: classes6.dex */
    public static final class OooO00o implements Source {
        public short OooO;
        public final BufferedSource OooO0Oo;
        public byte OooO0o;
        public int OooO0o0;
        public int OooO0oO;
        public int OooO0oo;

        public OooO00o(BufferedSource bufferedSource) {
            this.OooO0Oo = bufferedSource;
        }

        public final void OooO00o() throws IOException {
            int i = this.OooO0oO;
            int OooOO0o = v70.OooOO0o(this.OooO0Oo);
            this.OooO0oo = OooOO0o;
            this.OooO0o0 = OooOO0o;
            byte readByte = (byte) (this.OooO0Oo.readByte() & 255);
            this.OooO0o = (byte) (this.OooO0Oo.readByte() & 255);
            if (v70.OooO0oo.isLoggable(Level.FINE)) {
                v70.OooO0oo.fine(s70.OooO0O0(true, this.OooO0oO, this.OooO0o0, readByte, this.OooO0o));
            }
            int readInt = this.OooO0Oo.readInt() & Integer.MAX_VALUE;
            this.OooO0oO = readInt;
            if (readByte != 9) {
                s70.OooO0Oo("%s != TYPE_CONTINUATION", Byte.valueOf(readByte));
                throw null;
            } else if (readInt != i) {
                s70.OooO0Oo("TYPE_CONTINUATION streamId changed", new Object[0]);
                throw null;
            }
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // okio.Source
        public long read(Buffer buffer, long j) throws IOException {
            while (true) {
                int i = this.OooO0oo;
                if (i == 0) {
                    this.OooO0Oo.skip(this.OooO);
                    this.OooO = (short) 0;
                    if ((this.OooO0o & 4) != 0) {
                        return -1L;
                    }
                    OooO00o();
                } else {
                    long read = this.OooO0Oo.read(buffer, Math.min(j, i));
                    if (read == -1) {
                        return -1L;
                    }
                    this.OooO0oo = (int) (this.OooO0oo - read);
                    return read;
                }
            }
        }

        @Override // okio.Source
        public Timeout timeout() {
            return this.OooO0Oo.timeout();
        }
    }

    /* loaded from: classes6.dex */
    public interface OooO0O0 {
        void OooO(int i, int i2, List<q70> list) throws IOException;

        void OooO00o();

        void OooO0O0(boolean z, a80 a80Var);

        void OooO0OO(boolean z, int i, int i2, List<q70> list);

        void OooO0Oo(int i, long j);

        void OooO0o(boolean z, int i, int i2);

        void OooO0o0(boolean z, int i, BufferedSource bufferedSource, int i2) throws IOException;

        void OooO0oO(int i, int i2, int i3, boolean z);

        void OooO0oo(int i, p70 p70Var);

        void OooOO0(int i, p70 p70Var, ByteString byteString);
    }

    public v70(BufferedSource bufferedSource, boolean z) {
        this.OooO0Oo = bufferedSource;
        this.OooO0o = z;
        OooO00o oooO00o = new OooO00o(bufferedSource);
        this.OooO0o0 = oooO00o;
        this.OooO0oO = new r70.OooO00o(4096, oooO00o);
    }

    public static int OooO00o(int i, byte b, short s) throws IOException {
        if ((b & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        s70.OooO0Oo("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
        throw null;
    }

    public static int OooOO0o(BufferedSource bufferedSource) throws IOException {
        return (bufferedSource.readByte() & 255) | ((bufferedSource.readByte() & 255) << 16) | ((bufferedSource.readByte() & 255) << 8);
    }

    public boolean OooO0O0(boolean z, OooO0O0 oooO0O0) throws IOException {
        try {
            this.OooO0Oo.require(9L);
            int OooOO0o = OooOO0o(this.OooO0Oo);
            if (OooOO0o < 0 || OooOO0o > 16384) {
                s70.OooO0Oo("FRAME_SIZE_ERROR: %s", Integer.valueOf(OooOO0o));
                throw null;
            }
            byte readByte = (byte) (this.OooO0Oo.readByte() & 255);
            if (!z || readByte == 4) {
                byte readByte2 = (byte) (this.OooO0Oo.readByte() & 255);
                int readInt = this.OooO0Oo.readInt() & Integer.MAX_VALUE;
                if (OooO0oo.isLoggable(Level.FINE)) {
                    OooO0oo.fine(s70.OooO0O0(true, readInt, OooOO0o, readByte, readByte2));
                }
                switch (readByte) {
                    case 0:
                        OooO0Oo(oooO0O0, OooOO0o, readByte2, readInt);
                        break;
                    case 1:
                        OooOO0(oooO0O0, OooOO0o, readByte2, readInt);
                        break;
                    case 2:
                        OooOOOO(oooO0O0, OooOO0o, readByte2, readInt);
                        break;
                    case 3:
                        OooOOo0(oooO0O0, OooOO0o, readByte2, readInt);
                        break;
                    case 4:
                        OooOOo(oooO0O0, OooOO0o, readByte2, readInt);
                        break;
                    case 5:
                        OooOOOo(oooO0O0, OooOO0o, readByte2, readInt);
                        break;
                    case 6:
                        OooOOO0(oooO0O0, OooOO0o, readByte2, readInt);
                        break;
                    case 7:
                        OooO0o0(oooO0O0, OooOO0o, readByte2, readInt);
                        break;
                    case 8:
                        OooOOoo(oooO0O0, OooOO0o, readByte2, readInt);
                        break;
                    default:
                        this.OooO0Oo.skip(OooOO0o);
                        break;
                }
                return true;
            }
            s70.OooO0Oo("Expected a SETTINGS frame but was %s", Byte.valueOf(readByte));
            throw null;
        } catch (EOFException unused) {
            return false;
        }
    }

    public void OooO0OO(OooO0O0 oooO0O0) throws IOException {
        if (!this.OooO0o) {
            ByteString readByteString = this.OooO0Oo.readByteString(s70.OooO00o.size());
            if (OooO0oo.isLoggable(Level.FINE)) {
                OooO0oo.fine(j60.OooOOOo("<< CONNECTION %s", readByteString.hex()));
            }
            if (!s70.OooO00o.equals(readByteString)) {
                s70.OooO0Oo("Expected a connection header but was %s", readByteString.utf8());
                throw null;
            }
        } else if (!OooO0O0(true, oooO0O0)) {
            s70.OooO0Oo("Required SETTINGS preface not received", new Object[0]);
            throw null;
        }
    }

    public final void OooO0Oo(OooO0O0 oooO0O0, int i, byte b, int i2) throws IOException {
        short s = 0;
        if (i2 != 0) {
            boolean z = true;
            boolean z2 = (b & 1) != 0;
            if ((b & Cea608Decoder.CTRL_RESUME_CAPTION_LOADING) == 0) {
                z = false;
            }
            if (!z) {
                if ((b & 8) != 0) {
                    s = (short) (this.OooO0Oo.readByte() & 255);
                }
                oooO0O0.OooO0o0(z2, i2, this.OooO0Oo, OooO00o(i, b, s));
                this.OooO0Oo.skip(s);
                return;
            }
            s70.OooO0Oo("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
            throw null;
        }
        s70.OooO0Oo("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
        throw null;
    }

    public final void OooO0o0(OooO0O0 oooO0O0, int i, byte b, int i2) throws IOException {
        if (i < 8) {
            s70.OooO0Oo("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i));
            throw null;
        } else if (i2 == 0) {
            int readInt = this.OooO0Oo.readInt();
            int readInt2 = this.OooO0Oo.readInt();
            int i3 = i - 8;
            p70 OooO00o2 = p70.OooO00o(readInt2);
            if (OooO00o2 != null) {
                ByteString byteString = ByteString.EMPTY;
                if (i3 > 0) {
                    byteString = this.OooO0Oo.readByteString(i3);
                }
                oooO0O0.OooOO0(readInt, OooO00o2, byteString);
                return;
            }
            s70.OooO0Oo("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(readInt2));
            throw null;
        } else {
            s70.OooO0Oo("TYPE_GOAWAY streamId != 0", new Object[0]);
            throw null;
        }
    }

    public final List<q70> OooO0oo(int i, short s, byte b, int i2) throws IOException {
        OooO00o oooO00o = this.OooO0o0;
        oooO00o.OooO0oo = i;
        oooO00o.OooO0o0 = i;
        oooO00o.OooO = s;
        oooO00o.OooO0o = b;
        oooO00o.OooO0oO = i2;
        this.OooO0oO.OooOO0O();
        return this.OooO0oO.OooO0o0();
    }

    public final void OooOO0(OooO0O0 oooO0O0, int i, byte b, int i2) throws IOException {
        short s = 0;
        if (i2 != 0) {
            boolean z = (b & 1) != 0;
            if ((b & 8) != 0) {
                s = (short) (this.OooO0Oo.readByte() & 255);
            }
            if ((b & Cea608Decoder.CTRL_RESUME_CAPTION_LOADING) != 0) {
                OooOOO(oooO0O0, i2);
                i -= 5;
            }
            oooO0O0.OooO0OO(z, i2, -1, OooO0oo(OooO00o(i, b, s), s, b, i2));
            return;
        }
        s70.OooO0Oo("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
        throw null;
    }

    public final void OooOOO(OooO0O0 oooO0O0, int i) throws IOException {
        int readInt = this.OooO0Oo.readInt();
        oooO0O0.OooO0oO(i, readInt & Integer.MAX_VALUE, (this.OooO0Oo.readByte() & 255) + 1, (Integer.MIN_VALUE & readInt) != 0);
    }

    public final void OooOOO0(OooO0O0 oooO0O0, int i, byte b, int i2) throws IOException {
        boolean z = false;
        if (i != 8) {
            s70.OooO0Oo("TYPE_PING length != 8: %s", Integer.valueOf(i));
            throw null;
        } else if (i2 == 0) {
            int readInt = this.OooO0Oo.readInt();
            int readInt2 = this.OooO0Oo.readInt();
            if ((b & 1) != 0) {
                z = true;
            }
            oooO0O0.OooO0o(z, readInt, readInt2);
        } else {
            s70.OooO0Oo("TYPE_PING streamId != 0", new Object[0]);
            throw null;
        }
    }

    public final void OooOOOO(OooO0O0 oooO0O0, int i, byte b, int i2) throws IOException {
        if (i != 5) {
            s70.OooO0Oo("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i));
            throw null;
        } else if (i2 != 0) {
            OooOOO(oooO0O0, i2);
        } else {
            s70.OooO0Oo("TYPE_PRIORITY streamId == 0", new Object[0]);
            throw null;
        }
    }

    public final void OooOOOo(OooO0O0 oooO0O0, int i, byte b, int i2) throws IOException {
        short s = 0;
        if (i2 != 0) {
            if ((b & 8) != 0) {
                s = (short) (this.OooO0Oo.readByte() & 255);
            }
            oooO0O0.OooO(i2, this.OooO0Oo.readInt() & Integer.MAX_VALUE, OooO0oo(OooO00o(i - 4, b, s), s, b, i2));
            return;
        }
        s70.OooO0Oo("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        throw null;
    }

    public final void OooOOo(OooO0O0 oooO0O0, int i, byte b, int i2) throws IOException {
        if (i2 != 0) {
            s70.OooO0Oo("TYPE_SETTINGS streamId != 0", new Object[0]);
            throw null;
        } else if ((b & 1) != 0) {
            if (i == 0) {
                oooO0O0.OooO00o();
            } else {
                s70.OooO0Oo("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                throw null;
            }
        } else if (i % 6 == 0) {
            a80 a80Var = new a80();
            for (int i3 = 0; i3 < i; i3 += 6) {
                int readShort = this.OooO0Oo.readShort() & ISelectionInterface.HELD_NOTHING;
                int readInt = this.OooO0Oo.readInt();
                if (readShort != 2) {
                    if (readShort == 3) {
                        readShort = 4;
                    } else if (readShort == 4) {
                        readShort = 7;
                        if (readInt < 0) {
                            s70.OooO0Oo("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                            throw null;
                        }
                    } else if (readShort == 5 && (readInt < 16384 || readInt > 16777215)) {
                        s70.OooO0Oo("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(readInt));
                        throw null;
                    }
                } else if (!(readInt == 0 || readInt == 1)) {
                    s70.OooO0Oo("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                    throw null;
                }
                a80Var.OooO(readShort, readInt);
            }
            oooO0O0.OooO0O0(false, a80Var);
        } else {
            s70.OooO0Oo("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i));
            throw null;
        }
    }

    public final void OooOOo0(OooO0O0 oooO0O0, int i, byte b, int i2) throws IOException {
        if (i != 4) {
            s70.OooO0Oo("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i));
            throw null;
        } else if (i2 != 0) {
            int readInt = this.OooO0Oo.readInt();
            p70 OooO00o2 = p70.OooO00o(readInt);
            if (OooO00o2 != null) {
                oooO0O0.OooO0oo(i2, OooO00o2);
            } else {
                s70.OooO0Oo("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(readInt));
                throw null;
            }
        } else {
            s70.OooO0Oo("TYPE_RST_STREAM streamId == 0", new Object[0]);
            throw null;
        }
    }

    public final void OooOOoo(OooO0O0 oooO0O0, int i, byte b, int i2) throws IOException {
        if (i == 4) {
            long readInt = this.OooO0Oo.readInt() & 2147483647L;
            if (readInt != 0) {
                oooO0O0.OooO0Oo(i2, readInt);
            } else {
                s70.OooO0Oo("windowSizeIncrement was 0", Long.valueOf(readInt));
                throw null;
            }
        } else {
            s70.OooO0Oo("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i));
            throw null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.OooO0Oo.close();
    }
}
