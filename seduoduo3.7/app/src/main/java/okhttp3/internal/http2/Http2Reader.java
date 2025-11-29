package okhttp3.internal.http2;

import com.tencent.smtt.export.external.interfaces.ISelectionInterface;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Hpack;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Source;
import okio.Timeout;

/* loaded from: classes3.dex */
public final class Http2Reader implements Closeable {

    /* renamed from: a */
    public static final Logger f42013a = Logger.getLogger(Http2.class.getName());

    /* renamed from: b */
    public final BufferedSource f42014b;

    /* renamed from: c */
    public final ContinuationSource f42015c;

    /* renamed from: d */
    public final boolean f42016d;

    /* renamed from: e */
    public final Hpack.Reader f42017e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static final class ContinuationSource implements Source {

        /* renamed from: a */
        public final BufferedSource f42018a;

        /* renamed from: b */
        public int f42019b;

        /* renamed from: c */
        public byte f42020c;

        /* renamed from: d */
        public int f42021d;

        /* renamed from: e */
        public int f42022e;

        /* renamed from: f */
        public short f42023f;

        public ContinuationSource(BufferedSource bufferedSource) {
            this.f42018a = bufferedSource;
        }

        /* renamed from: a */
        public final void m2723a() throws IOException {
            int i = this.f42021d;
            int a = Http2Reader.m2733a(this.f42018a);
            this.f42022e = a;
            this.f42019b = a;
            byte readByte = (byte) (this.f42018a.readByte() & 255);
            this.f42020c = (byte) (this.f42018a.readByte() & 255);
            if (Http2Reader.f42013a.isLoggable(Level.FINE)) {
                Http2Reader.f42013a.fine(Http2.m2794a(true, this.f42021d, this.f42019b, readByte, this.f42020c));
            }
            this.f42021d = this.f42018a.readInt() & Integer.MAX_VALUE;
            if (readByte != 9) {
                Http2.m2793b("%s != TYPE_CONTINUATION", Byte.valueOf(readByte));
                throw null;
            } else if (this.f42021d != i) {
                Http2.m2793b("TYPE_CONTINUATION streamId changed", new Object[0]);
                throw null;
            }
        }

        @Override // okio.Source
        /* renamed from: c */
        public long mo225c(Buffer buffer, long j) throws IOException {
            while (true) {
                int i = this.f42022e;
                if (i == 0) {
                    this.f42018a.skip(this.f42023f);
                    this.f42023f = (short) 0;
                    if ((this.f42020c & 4) != 0) {
                        return -1L;
                    }
                    m2723a();
                } else {
                    long c = this.f42018a.mo225c(buffer, Math.min(j, i));
                    if (c == -1) {
                        return -1L;
                    }
                    this.f42022e = (int) (this.f42022e - c);
                    return c;
                }
            }
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // okio.Source
        /* renamed from: l */
        public Timeout mo2428l() {
            return this.f42018a.mo2428l();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public interface Handler {
        /* renamed from: a */
        void mo2722a();

        /* renamed from: a */
        void mo2721a(int i, int i2, int i3, boolean z);

        /* renamed from: a */
        void mo2720a(int i, int i2, List<Header> list) throws IOException;

        /* renamed from: a */
        void mo2719a(int i, long j);

        /* renamed from: a */
        void mo2718a(int i, ErrorCode errorCode);

        /* renamed from: a */
        void mo2717a(int i, ErrorCode errorCode, ByteString byteString);

        /* renamed from: a */
        void mo2716a(boolean z, int i, int i2);

        /* renamed from: a */
        void mo2715a(boolean z, int i, int i2, List<Header> list);

        /* renamed from: a */
        void mo2714a(boolean z, int i, BufferedSource bufferedSource, int i2) throws IOException;

        /* renamed from: a */
        void mo2713a(boolean z, Settings settings);
    }

    public Http2Reader(BufferedSource bufferedSource, boolean z) {
        this.f42014b = bufferedSource;
        this.f42016d = z;
        this.f42015c = new ContinuationSource(this.f42014b);
        this.f42017e = new Hpack.Reader(4096, this.f42015c);
    }

    /* renamed from: a */
    public void m2736a(Handler handler) throws IOException {
        if (!this.f42016d) {
            ByteString i = this.f42014b.mo2467i(Http2.f41944a.mo2435h());
            if (f42013a.isLoggable(Level.FINE)) {
                f42013a.fine(Util.m3060a("<< CONNECTION %s", i.mo2439d()));
            }
            if (!Http2.f41944a.equals(i)) {
                Http2.m2793b("Expected a connection header but was %s", i.mo2432p());
                throw null;
            }
        } else if (!m2732a(true, handler)) {
            Http2.m2793b("Required SETTINGS preface not received", new Object[0]);
            throw null;
        }
    }

    /* renamed from: b */
    public final void m2731b(Handler handler, int i, byte b, int i2) throws IOException {
        if (i < 8) {
            Http2.m2793b("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i));
            throw null;
        } else if (i2 == 0) {
            int readInt = this.f42014b.readInt();
            int readInt2 = this.f42014b.readInt();
            int i3 = i - 8;
            ErrorCode a = ErrorCode.m2824a(readInt2);
            if (a != null) {
                ByteString byteString = ByteString.f42184b;
                if (i3 > 0) {
                    byteString = this.f42014b.mo2467i(i3);
                }
                handler.mo2717a(readInt, a, byteString);
                return;
            }
            Http2.m2793b("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(readInt2));
            throw null;
        } else {
            Http2.m2793b("TYPE_GOAWAY streamId != 0", new Object[0]);
            throw null;
        }
    }

    /* renamed from: c */
    public final void m2730c(Handler handler, int i, byte b, int i2) throws IOException {
        short s = 0;
        if (i2 != 0) {
            boolean z = (b & 1) != 0;
            if ((b & 8) != 0) {
                s = (short) (this.f42014b.readByte() & 255);
            }
            if ((b & 32) != 0) {
                m2735a(handler, i2);
                i -= 5;
            }
            handler.mo2715a(z, i2, -1, m2737a(m2738a(i, b, s), s, b, i2));
            return;
        }
        Http2.m2793b("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f42014b.close();
    }

    /* renamed from: d */
    public final void m2729d(Handler handler, int i, byte b, int i2) throws IOException {
        boolean z = false;
        if (i != 8) {
            Http2.m2793b("TYPE_PING length != 8: %s", Integer.valueOf(i));
            throw null;
        } else if (i2 == 0) {
            int readInt = this.f42014b.readInt();
            int readInt2 = this.f42014b.readInt();
            if ((b & 1) != 0) {
                z = true;
            }
            handler.mo2716a(z, readInt, readInt2);
        } else {
            Http2.m2793b("TYPE_PING streamId != 0", new Object[0]);
            throw null;
        }
    }

    /* renamed from: e */
    public final void m2728e(Handler handler, int i, byte b, int i2) throws IOException {
        if (i != 5) {
            Http2.m2793b("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i));
            throw null;
        } else if (i2 != 0) {
            m2735a(handler, i2);
        } else {
            Http2.m2793b("TYPE_PRIORITY streamId == 0", new Object[0]);
            throw null;
        }
    }

    /* renamed from: f */
    public final void m2727f(Handler handler, int i, byte b, int i2) throws IOException {
        short s = 0;
        if (i2 != 0) {
            if ((b & 8) != 0) {
                s = (short) (this.f42014b.readByte() & 255);
            }
            handler.mo2720a(i2, this.f42014b.readInt() & Integer.MAX_VALUE, m2737a(m2738a(i - 4, b, s), s, b, i2));
            return;
        }
        Http2.m2793b("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        throw null;
    }

    /* renamed from: g */
    public final void m2726g(Handler handler, int i, byte b, int i2) throws IOException {
        if (i != 4) {
            Http2.m2793b("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i));
            throw null;
        } else if (i2 != 0) {
            int readInt = this.f42014b.readInt();
            ErrorCode a = ErrorCode.m2824a(readInt);
            if (a != null) {
                handler.mo2718a(i2, a);
            } else {
                Http2.m2793b("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(readInt));
                throw null;
            }
        } else {
            Http2.m2793b("TYPE_RST_STREAM streamId == 0", new Object[0]);
            throw null;
        }
    }

    /* renamed from: h */
    public final void m2725h(Handler handler, int i, byte b, int i2) throws IOException {
        if (i2 != 0) {
            Http2.m2793b("TYPE_SETTINGS streamId != 0", new Object[0]);
            throw null;
        } else if ((b & 1) != 0) {
            if (i == 0) {
                handler.mo2722a();
            } else {
                Http2.m2793b("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                throw null;
            }
        } else if (i % 6 == 0) {
            Settings settings = new Settings();
            for (int i3 = 0; i3 < i; i3 += 6) {
                int readShort = this.f42014b.readShort() & ISelectionInterface.HELD_NOTHING;
                int readInt = this.f42014b.readInt();
                switch (readShort) {
                    case 2:
                        if (!(readInt == 0 || readInt == 1)) {
                            Http2.m2793b("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                            throw null;
                        }
                        break;
                    case 3:
                        readShort = 4;
                        break;
                    case 4:
                        readShort = 7;
                        if (readInt >= 0) {
                            break;
                        } else {
                            Http2.m2793b("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                            throw null;
                        }
                    case 5:
                        if (readInt >= 16384 && readInt <= 16777215) {
                            break;
                        } else {
                            Http2.m2793b("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(readInt));
                            throw null;
                        }
                        break;
                }
                settings.m2662a(readShort, readInt);
            }
            handler.mo2713a(false, settings);
        } else {
            Http2.m2793b("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i));
            throw null;
        }
    }

    /* renamed from: i */
    public final void m2724i(Handler handler, int i, byte b, int i2) throws IOException {
        if (i == 4) {
            long readInt = this.f42014b.readInt() & 2147483647L;
            if (readInt != 0) {
                handler.mo2719a(i2, readInt);
            } else {
                Http2.m2793b("windowSizeIncrement was 0", Long.valueOf(readInt));
                throw null;
            }
        } else {
            Http2.m2793b("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i));
            throw null;
        }
    }

    /* renamed from: a */
    public boolean m2732a(boolean z, Handler handler) throws IOException {
        try {
            this.f42014b.mo2468h(9L);
            int a = m2733a(this.f42014b);
            if (a < 0 || a > 16384) {
                Http2.m2793b("FRAME_SIZE_ERROR: %s", Integer.valueOf(a));
                throw null;
            }
            byte readByte = (byte) (this.f42014b.readByte() & 255);
            if (!z || readByte == 4) {
                byte readByte2 = (byte) (this.f42014b.readByte() & 255);
                int readInt = this.f42014b.readInt() & Integer.MAX_VALUE;
                if (f42013a.isLoggable(Level.FINE)) {
                    f42013a.fine(Http2.m2794a(true, readInt, a, readByte, readByte2));
                }
                switch (readByte) {
                    case 0:
                        m2734a(handler, a, readByte2, readInt);
                        break;
                    case 1:
                        m2730c(handler, a, readByte2, readInt);
                        break;
                    case 2:
                        m2728e(handler, a, readByte2, readInt);
                        break;
                    case 3:
                        m2726g(handler, a, readByte2, readInt);
                        break;
                    case 4:
                        m2725h(handler, a, readByte2, readInt);
                        break;
                    case 5:
                        m2727f(handler, a, readByte2, readInt);
                        break;
                    case 6:
                        m2729d(handler, a, readByte2, readInt);
                        break;
                    case 7:
                        m2731b(handler, a, readByte2, readInt);
                        break;
                    case 8:
                        m2724i(handler, a, readByte2, readInt);
                        break;
                    default:
                        this.f42014b.skip(a);
                        break;
                }
                return true;
            }
            Http2.m2793b("Expected a SETTINGS frame but was %s", Byte.valueOf(readByte));
            throw null;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public final List<Header> m2737a(int i, short s, byte b, int i2) throws IOException {
        ContinuationSource continuationSource = this.f42015c;
        continuationSource.f42022e = i;
        continuationSource.f42019b = i;
        continuationSource.f42023f = s;
        continuationSource.f42020c = b;
        continuationSource.f42021d = i2;
        this.f42017e.m2809f();
        return this.f42017e.m2815c();
    }

    /* renamed from: a */
    public final void m2734a(Handler handler, int i, byte b, int i2) throws IOException {
        short s = 0;
        if (i2 != 0) {
            boolean z = true;
            boolean z2 = (b & 1) != 0;
            if ((b & 32) == 0) {
                z = false;
            }
            if (!z) {
                if ((b & 8) != 0) {
                    s = (short) (this.f42014b.readByte() & 255);
                }
                handler.mo2714a(z2, i2, this.f42014b, m2738a(i, b, s));
                this.f42014b.skip(s);
                return;
            }
            Http2.m2793b("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
            throw null;
        }
        Http2.m2793b("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
        throw null;
    }

    /* renamed from: a */
    public final void m2735a(Handler handler, int i) throws IOException {
        int readInt = this.f42014b.readInt();
        handler.mo2721a(i, readInt & Integer.MAX_VALUE, (this.f42014b.readByte() & 255) + 1, (Integer.MIN_VALUE & readInt) != 0);
    }

    /* renamed from: a */
    public static int m2733a(BufferedSource bufferedSource) throws IOException {
        return (bufferedSource.readByte() & 255) | ((bufferedSource.readByte() & 255) << 16) | ((bufferedSource.readByte() & 255) << 8);
    }

    /* renamed from: a */
    public static int m2738a(int i, byte b, short s) throws IOException {
        if ((b & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        Http2.m2793b("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
        throw null;
    }
}
