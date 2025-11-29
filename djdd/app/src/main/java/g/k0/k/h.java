package g.k0.k;

import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import g.k0.k.d;
import h.c;
import h.e;
import h.f;
import h.y;
import h.z;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Http2Reader.java */
/* loaded from: classes.dex */
public final class h implements Closeable {

    /* renamed from: e  reason: collision with root package name */
    static final Logger f12175e = Logger.getLogger(e.class.getName());

    /* renamed from: a  reason: collision with root package name */
    private final e f12176a;

    /* renamed from: b  reason: collision with root package name */
    private final a f12177b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f12178c;

    /* renamed from: d  reason: collision with root package name */
    final d.a f12179d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Reader.java */
    /* loaded from: classes.dex */
    public static final class a implements y {

        /* renamed from: a  reason: collision with root package name */
        private final e f12180a;

        /* renamed from: b  reason: collision with root package name */
        int f12181b;

        /* renamed from: c  reason: collision with root package name */
        byte f12182c;

        /* renamed from: d  reason: collision with root package name */
        int f12183d;

        /* renamed from: e  reason: collision with root package name */
        int f12184e;

        /* renamed from: f  reason: collision with root package name */
        short f12185f;

        a(e eVar) {
            this.f12180a = eVar;
        }

        private void b() throws IOException {
            int i2 = this.f12183d;
            int a2 = h.a(this.f12180a);
            this.f12184e = a2;
            this.f12181b = a2;
            byte readByte = (byte) (this.f12180a.readByte() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
            this.f12182c = (byte) (this.f12180a.readByte() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
            if (h.f12175e.isLoggable(Level.FINE)) {
                h.f12175e.fine(e.a(true, this.f12183d, this.f12181b, readByte, this.f12182c));
            }
            this.f12183d = this.f12180a.readInt() & Integer.MAX_VALUE;
            if (readByte != 9) {
                throw e.b("%s != TYPE_CONTINUATION", Byte.valueOf(readByte));
            } else if (this.f12183d != i2) {
                throw e.b("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }

        @Override // h.y
        public z U() {
            return this.f12180a.U();
        }

        @Override // h.y
        public long c(c cVar, long j2) throws IOException {
            while (true) {
                int i2 = this.f12184e;
                if (i2 == 0) {
                    this.f12180a.skip(this.f12185f);
                    this.f12185f = (short) 0;
                    if ((this.f12182c & 4) != 0) {
                        return -1L;
                    }
                    b();
                } else {
                    long c2 = this.f12180a.c(cVar, Math.min(j2, i2));
                    if (c2 == -1) {
                        return -1L;
                    }
                    this.f12184e = (int) (this.f12184e - c2);
                    return c2;
                }
            }
        }

        @Override // h.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Reader.java */
    /* loaded from: classes.dex */
    public interface b {
        void a();

        void a(int i2, int i3, int i4, boolean z);

        void a(int i2, int i3, List<c> list) throws IOException;

        void a(int i2, long j2);

        void a(int i2, g.k0.k.b bVar);

        void a(int i2, g.k0.k.b bVar, f fVar);

        void a(int i2, String str, f fVar, String str2, int i3, long j2);

        void a(boolean z, int i2, int i3);

        void a(boolean z, int i2, int i3, List<c> list);

        void a(boolean z, int i2, e eVar, int i3) throws IOException;

        void a(boolean z, m mVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(e eVar, boolean z) {
        this.f12176a = eVar;
        this.f12178c = z;
        this.f12177b = new a(this.f12176a);
        this.f12179d = new d.a(com.heytap.mcssdk.n.d.MESSAGE_BASE, this.f12177b);
    }

    private void b(b bVar, int i2, byte b2, int i3) throws IOException {
        if (i2 < 8) {
            throw e.b("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i2));
        } else if (i3 == 0) {
            int readInt = this.f12176a.readInt();
            int readInt2 = this.f12176a.readInt();
            int i4 = i2 - 8;
            g.k0.k.b a2 = g.k0.k.b.a(readInt2);
            if (a2 != null) {
                f fVar = f.EMPTY;
                if (i4 > 0) {
                    fVar = this.f12176a.e(i4);
                }
                bVar.a(readInt, a2, fVar);
                return;
            }
            throw e.b("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(readInt2));
        } else {
            throw e.b("TYPE_GOAWAY streamId != 0", new Object[0]);
        }
    }

    private void c(b bVar, int i2, byte b2, int i3) throws IOException {
        short s = 0;
        if (i3 != 0) {
            boolean z = (b2 & 1) != 0;
            if ((b2 & 8) != 0) {
                s = (short) (this.f12176a.readByte() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
            }
            if ((b2 & 32) != 0) {
                a(bVar, i3);
                i2 -= 5;
            }
            bVar.a(z, i3, -1, a(a(i2, b2, s), s, b2, i3));
            return;
        }
        throw e.b("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
    }

    private void d(b bVar, int i2, byte b2, int i3) throws IOException {
        boolean z = false;
        if (i2 != 8) {
            throw e.b("TYPE_PING length != 8: %s", Integer.valueOf(i2));
        } else if (i3 == 0) {
            int readInt = this.f12176a.readInt();
            int readInt2 = this.f12176a.readInt();
            if ((b2 & 1) != 0) {
                z = true;
            }
            bVar.a(z, readInt, readInt2);
        } else {
            throw e.b("TYPE_PING streamId != 0", new Object[0]);
        }
    }

    private void e(b bVar, int i2, byte b2, int i3) throws IOException {
        if (i2 != 5) {
            throw e.b("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i2));
        } else if (i3 != 0) {
            a(bVar, i3);
        } else {
            throw e.b("TYPE_PRIORITY streamId == 0", new Object[0]);
        }
    }

    private void f(b bVar, int i2, byte b2, int i3) throws IOException {
        short s = 0;
        if (i3 != 0) {
            if ((b2 & 8) != 0) {
                s = (short) (this.f12176a.readByte() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
            }
            bVar.a(i3, this.f12176a.readInt() & Integer.MAX_VALUE, a(a(i2 - 4, b2, s), s, b2, i3));
            return;
        }
        throw e.b("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
    }

    private void g(b bVar, int i2, byte b2, int i3) throws IOException {
        if (i2 != 4) {
            throw e.b("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i2));
        } else if (i3 != 0) {
            int readInt = this.f12176a.readInt();
            g.k0.k.b a2 = g.k0.k.b.a(readInt);
            if (a2 != null) {
                bVar.a(i3, a2);
                return;
            }
            throw e.b("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(readInt));
        } else {
            throw e.b("TYPE_RST_STREAM streamId == 0", new Object[0]);
        }
    }

    private void h(b bVar, int i2, byte b2, int i3) throws IOException {
        if (i3 != 0) {
            throw e.b("TYPE_SETTINGS streamId != 0", new Object[0]);
        } else if ((b2 & 1) != 0) {
            if (i2 == 0) {
                bVar.a();
                return;
            }
            throw e.b("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
        } else if (i2 % 6 == 0) {
            m mVar = new m();
            for (int i4 = 0; i4 < i2; i4 += 6) {
                int readShort = this.f12176a.readShort() & 65535;
                int readInt = this.f12176a.readInt();
                switch (readShort) {
                    case 2:
                        if (!(readInt == 0 || readInt == 1)) {
                            throw e.b("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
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
                            throw e.b("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                        }
                    case 5:
                        if (readInt >= 16384 && readInt <= 16777215) {
                            break;
                        } else {
                            throw e.b("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(readInt));
                        }
                        break;
                }
                mVar.a(readShort, readInt);
            }
            bVar.a(false, mVar);
        } else {
            throw e.b("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i2));
        }
    }

    private void i(b bVar, int i2, byte b2, int i3) throws IOException {
        if (i2 == 4) {
            long readInt = this.f12176a.readInt() & 2147483647L;
            if (readInt != 0) {
                bVar.a(i3, readInt);
                return;
            }
            throw e.b("windowSizeIncrement was 0", Long.valueOf(readInt));
        }
        throw e.b("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i2));
    }

    public void a(b bVar) throws IOException {
        if (!this.f12178c) {
            f e2 = this.f12176a.e(e.f12098a.j());
            if (f12175e.isLoggable(Level.FINE)) {
                f12175e.fine(g.k0.c.a("<< CONNECTION %s", e2.d()));
            }
            if (!e.f12098a.equals(e2)) {
                throw e.b("Expected a connection header but was %s", e2.n());
            }
        } else if (!a(true, bVar)) {
            throw e.b("Required SETTINGS preface not received", new Object[0]);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f12176a.close();
    }

    public boolean a(boolean z, b bVar) throws IOException {
        try {
            this.f12176a.i(9L);
            int a2 = a(this.f12176a);
            if (a2 < 0 || a2 > 16384) {
                throw e.b("FRAME_SIZE_ERROR: %s", Integer.valueOf(a2));
            }
            byte readByte = (byte) (this.f12176a.readByte() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
            if (!z || readByte == 4) {
                byte readByte2 = (byte) (this.f12176a.readByte() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
                int readInt = this.f12176a.readInt() & Integer.MAX_VALUE;
                if (f12175e.isLoggable(Level.FINE)) {
                    f12175e.fine(e.a(true, readInt, a2, readByte, readByte2));
                }
                switch (readByte) {
                    case 0:
                        a(bVar, a2, readByte2, readInt);
                        break;
                    case 1:
                        c(bVar, a2, readByte2, readInt);
                        break;
                    case 2:
                        e(bVar, a2, readByte2, readInt);
                        break;
                    case 3:
                        g(bVar, a2, readByte2, readInt);
                        break;
                    case 4:
                        h(bVar, a2, readByte2, readInt);
                        break;
                    case 5:
                        f(bVar, a2, readByte2, readInt);
                        break;
                    case 6:
                        d(bVar, a2, readByte2, readInt);
                        break;
                    case 7:
                        b(bVar, a2, readByte2, readInt);
                        break;
                    case 8:
                        i(bVar, a2, readByte2, readInt);
                        break;
                    default:
                        this.f12176a.skip(a2);
                        break;
                }
                return true;
            }
            throw e.b("Expected a SETTINGS frame but was %s", Byte.valueOf(readByte));
        } catch (IOException unused) {
            return false;
        }
    }

    private List<c> a(int i2, short s, byte b2, int i3) throws IOException {
        a aVar = this.f12177b;
        aVar.f12184e = i2;
        aVar.f12181b = i2;
        aVar.f12185f = s;
        aVar.f12182c = b2;
        aVar.f12183d = i3;
        this.f12179d.d();
        return this.f12179d.a();
    }

    private void a(b bVar, int i2, byte b2, int i3) throws IOException {
        short s = 0;
        if (i3 != 0) {
            boolean z = true;
            boolean z2 = (b2 & 1) != 0;
            if ((b2 & 32) == 0) {
                z = false;
            }
            if (!z) {
                if ((b2 & 8) != 0) {
                    s = (short) (this.f12176a.readByte() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
                }
                bVar.a(z2, i3, this.f12176a, a(i2, b2, s));
                this.f12176a.skip(s);
                return;
            }
            throw e.b("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }
        throw e.b("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
    }

    private void a(b bVar, int i2) throws IOException {
        int readInt = this.f12176a.readInt();
        bVar.a(i2, readInt & Integer.MAX_VALUE, (this.f12176a.readByte() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) + 1, (Integer.MIN_VALUE & readInt) != 0);
    }

    static int a(e eVar) throws IOException {
        return (eVar.readByte() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) | ((eVar.readByte() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 16) | ((eVar.readByte() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 8);
    }

    static int a(int i2, byte b2, short s) throws IOException {
        if ((b2 & 8) != 0) {
            i2--;
        }
        if (s <= i2) {
            return (short) (i2 - s);
        }
        throw e.b("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i2));
    }
}
