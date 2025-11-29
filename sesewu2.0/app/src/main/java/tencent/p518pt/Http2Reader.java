package tencent.p518pt;

import androidx.recyclerview.widget.RecyclerView;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;
import tencent.p363kt.C3002e;
import tencent.p518pt.Hpack;
import tencent.p518pt.Http2Connection;
import tencent.p518pt.Http2Stream;
import tencent.p583s1.outline;
import tencent.p704vt.AbstractC5977y;
import tencent.p704vt.BufferedSource;
import tencent.p704vt.ByteString;
import tencent.p704vt.C5969f;
import tencent.p704vt.Timeout;

/* renamed from: tencent.pt.p */
/* loaded from: classes.dex */
public final class Http2Reader implements Closeable {

    /* renamed from: e */
    public static final Logger f17484e = Logger.getLogger(Http2.class.getName());

    /* renamed from: a */
    public final BufferedSource f17485a;

    /* renamed from: b */
    public final C4414a f17486b;

    /* renamed from: c */
    public final boolean f17487c;

    /* renamed from: d */
    public final Hpack.C4396a f17488d;

    /* compiled from: Http2Reader.java */
    /* renamed from: tencent.pt.p$a */
    /* loaded from: classes.dex */
    public static final class C4414a implements AbstractC5977y {

        /* renamed from: a */
        public final BufferedSource f17489a;

        /* renamed from: b */
        public int f17490b;

        /* renamed from: c */
        public byte f17491c;

        /* renamed from: d */
        public int f17492d;

        /* renamed from: e */
        public int f17493e;

        /* renamed from: f */
        public short f17494f;

        public C4414a(BufferedSource hVar) {
            this.f17489a = hVar;
        }

        @Override // tencent.p704vt.AbstractC5977y
        /* renamed from: L */
        public long mo2041L(C5969f fVar, long j) {
            int i;
            int readInt;
            do {
                int i2 = this.f17493e;
                if (i2 == 0) {
                    this.f17489a.mo2077a(this.f17494f);
                    this.f17494f = (short) 0;
                    if ((this.f17491c & 4) != 0) {
                        return -1L;
                    }
                    i = this.f17492d;
                    int T = Http2Reader.m4844T(this.f17489a);
                    this.f17493e = T;
                    this.f17490b = T;
                    byte readByte = (byte) (this.f17489a.readByte() & 255);
                    this.f17491c = (byte) (this.f17489a.readByte() & 255);
                    Logger logger = Http2Reader.f17484e;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(Http2.m4872a(true, this.f17492d, this.f17490b, readByte, this.f17491c));
                    }
                    readInt = this.f17489a.readInt() & Integer.MAX_VALUE;
                    this.f17492d = readInt;
                    if (readByte != 9) {
                        Http2.m4870c("%s != TYPE_CONTINUATION", Byte.valueOf(readByte));
                        throw null;
                    }
                } else {
                    long L = this.f17489a.mo2041L(fVar, Math.min(j, i2));
                    if (L == -1) {
                        return -1L;
                    }
                    this.f17493e = (int) (this.f17493e - L);
                    return L;
                }
            } while (readInt == i);
            Http2.m4870c("TYPE_CONTINUATION streamId changed", new Object[0]);
            throw null;
        }

        @Override // tencent.p704vt.AbstractC5977y, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // tencent.p704vt.AbstractC5977y
        /* renamed from: d */
        public Timeout mo2040d() {
            return this.f17489a.mo2040d();
        }
    }

    /* compiled from: Http2Reader.java */
    /* renamed from: tencent.pt.p$b */
    /* loaded from: classes.dex */
    public interface AbstractC4415b {
    }

    public Http2Reader(BufferedSource hVar, boolean z) {
        this.f17485a = hVar;
        this.f17487c = z;
        C4414a aVar = new C4414a(hVar);
        this.f17486b = aVar;
        this.f17488d = new Hpack.C4396a(RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT, aVar);
    }

    /* renamed from: T */
    public static int m4844T(BufferedSource hVar) {
        return (hVar.readByte() & 255) | ((hVar.readByte() & 255) << 16) | ((hVar.readByte() & 255) << 8);
    }

    /* renamed from: b */
    public static int m4841b(int i, byte b, short s) {
        if ((b & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        Http2.m4870c("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
        throw null;
    }

    /* renamed from: Q */
    public final void m4846Q(AbstractC4415b bVar, int i, int i2) {
        Http2Stream[] qVarArr;
        if (i < 8) {
            Http2.m4870c("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i));
            throw null;
        } else if (i2 == 0) {
            int readInt = this.f17485a.readInt();
            int readInt2 = this.f17485a.readInt();
            int i3 = i - 8;
            if (ErrorCode.m4887a(readInt2) != null) {
                ByteString iVar = ByteString.f22793d;
                if (i3 > 0) {
                    iVar = this.f17485a.mo2068m(i3);
                }
                Http2Connection.C4405g gVar = (Http2Connection.C4405g) bVar;
                Objects.requireNonNull(gVar);
                iVar.mo2051o();
                synchronized (Http2Connection.this) {
                    qVarArr = (Http2Stream[]) Http2Connection.this.f17425c.values().toArray(new Http2Stream[Http2Connection.this.f17425c.size()]);
                    Http2Connection.this.f17429g = true;
                }
                for (Http2Stream qVar : qVarArr) {
                    if (qVar.f17497c > readInt && qVar.m4831g()) {
                        ErrorCode bVar2 = ErrorCode.REFUSED_STREAM;
                        synchronized (qVar) {
                            if (qVar.f17505k == null) {
                                qVar.f17505k = bVar2;
                                qVar.notifyAll();
                            }
                        }
                        Http2Connection.this.m4867T(qVar.f17497c);
                    }
                }
                return;
            }
            Http2.m4870c("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(readInt2));
            throw null;
        } else {
            Http2.m4870c("TYPE_GOAWAY streamId != 0", new Object[0]);
            throw null;
        }
    }

    /* renamed from: S */
    public final List<C4395c> m4845S(int i, short s, byte b, int i2) {
        C4414a aVar = this.f17486b;
        aVar.f17493e = i;
        aVar.f17490b = i;
        aVar.f17494f = s;
        aVar.f17491c = b;
        aVar.f17492d = i2;
        Hpack.C4396a aVar2 = this.f17488d;
        while (!aVar2.f17403b.mo2084A()) {
            int readByte = aVar2.f17403b.readByte() & 255;
            if (readByte == 128) {
                throw new IOException("index == 0");
            } else if ((readByte & RecyclerView.AbstractC0155d0.FLAG_IGNORE) == 128) {
                int g = aVar2.m4879g(readByte, 127) - 1;
                if (g >= 0 && g <= Hpack.f17400a.length - 1) {
                    aVar2.f17402a.add(Hpack.f17400a[g]);
                } else {
                    int b2 = aVar2.m4884b(g - Hpack.f17400a.length);
                    if (b2 >= 0) {
                        C4395c[] cVarArr = aVar2.f17406e;
                        if (b2 < cVarArr.length) {
                            aVar2.f17402a.add(cVarArr[b2]);
                        }
                    }
                    StringBuilder T = outline.m3646T("Header index too large ");
                    T.append(g + 1);
                    throw new IOException(T.toString());
                }
            } else if (readByte == 64) {
                ByteString f = aVar2.m4880f();
                Hpack.m4886a(f);
                aVar2.m4881e(-1, new C4395c(f, aVar2.m4880f()));
            } else if ((readByte & 64) == 64) {
                aVar2.m4881e(-1, new C4395c(aVar2.m4882d(aVar2.m4879g(readByte, 63) - 1), aVar2.m4880f()));
            } else if ((readByte & 32) == 32) {
                int g2 = aVar2.m4879g(readByte, 31);
                aVar2.f17405d = g2;
                if (g2 < 0 || g2 > aVar2.f17404c) {
                    StringBuilder T2 = outline.m3646T("Invalid dynamic table size update ");
                    T2.append(aVar2.f17405d);
                    throw new IOException(T2.toString());
                }
                int i3 = aVar2.f17409h;
                if (g2 < i3) {
                    if (g2 == 0) {
                        aVar2.m4885a();
                    } else {
                        aVar2.m4883c(i3 - g2);
                    }
                }
            } else if (readByte == 16 || readByte == 0) {
                ByteString f2 = aVar2.m4880f();
                Hpack.m4886a(f2);
                aVar2.f17402a.add(new C4395c(f2, aVar2.m4880f()));
            } else {
                aVar2.f17402a.add(new C4395c(aVar2.m4882d(aVar2.m4879g(readByte, 15) - 1), aVar2.m4880f()));
            }
        }
        Hpack.C4396a aVar3 = this.f17488d;
        Objects.requireNonNull(aVar3);
        ArrayList arrayList = new ArrayList(aVar3.f17402a);
        aVar3.f17402a.clear();
        return arrayList;
    }

    /* renamed from: W */
    public final void m4843W(AbstractC4415b bVar, int i, byte b, int i2) {
        boolean z = false;
        if (i != 8) {
            Http2.m4870c("TYPE_PING length != 8: %s", Integer.valueOf(i));
            throw null;
        } else if (i2 == 0) {
            int readInt = this.f17485a.readInt();
            int readInt2 = this.f17485a.readInt();
            if ((b & 1) != 0) {
                z = true;
            }
            Http2Connection.C4405g gVar = (Http2Connection.C4405g) bVar;
            Objects.requireNonNull(gVar);
            if (z) {
                synchronized (Http2Connection.this) {
                    try {
                        if (readInt == 1) {
                            Http2Connection.this.f17434l++;
                        } else if (readInt == 2) {
                            Http2Connection.this.f17436n++;
                        } else if (readInt == 3) {
                            Http2Connection fVar = Http2Connection.this;
                            fVar.f17437o++;
                            fVar.notifyAll();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            }
            try {
                Http2Connection fVar2 = Http2Connection.this;
                fVar2.f17430h.execute(new Http2Connection.C4404f(true, readInt, readInt2));
            } catch (RejectedExecutionException unused) {
            }
        } else {
            Http2.m4870c("TYPE_PING streamId != 0", new Object[0]);
            throw null;
        }
    }

    /* renamed from: a0 */
    public final void m4842a0(AbstractC4415b bVar, int i, byte b, int i2) {
        if (i2 != 0) {
            short readByte = (b & 8) != 0 ? (short) (this.f17485a.readByte() & 255) : (short) 0;
            int readInt = this.f17485a.readInt() & Integer.MAX_VALUE;
            List<C4395c> S = m4845S(m4841b(i - 4, b, readByte), readByte, b, i2);
            Http2Connection fVar = Http2Connection.this;
            synchronized (fVar) {
                if (fVar.f17446x.contains(Integer.valueOf(readInt))) {
                    fVar.m4861l0(readInt, ErrorCode.PROTOCOL_ERROR);
                    return;
                }
                fVar.f17446x.add(Integer.valueOf(readInt));
                try {
                    fVar.m4869Q(new C4407h(fVar, "OkHttp %s Push Request[%s]", new Object[]{fVar.f17426d, Integer.valueOf(readInt)}, readInt, S));
                } catch (RejectedExecutionException unused) {
                }
            }
        } else {
            Http2.m4870c("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
            throw null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f17485a.close();
    }

    /* renamed from: d0 */
    public final void m4840d0(AbstractC4415b bVar, int i, int i2) {
        if (i == 4) {
            long readInt = this.f17485a.readInt() & 2147483647L;
            int i3 = (readInt > 0L ? 1 : (readInt == 0L ? 0 : -1));
            if (i3 != 0) {
                Http2Connection.C4405g gVar = (Http2Connection.C4405g) bVar;
                if (i2 == 0) {
                    synchronized (Http2Connection.this) {
                        Http2Connection fVar = Http2Connection.this;
                        fVar.f17440r += readInt;
                        fVar.notifyAll();
                    }
                    return;
                }
                Http2Stream q = Http2Connection.this.m4859q(i2);
                if (q != null) {
                    synchronized (q) {
                        q.f17496b += readInt;
                        if (i3 > 0) {
                            q.notifyAll();
                        }
                    }
                    return;
                }
                return;
            }
            Http2.m4870c("windowSizeIncrement was 0", Long.valueOf(readInt));
            throw null;
        }
        Http2.m4870c("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i));
        throw null;
    }

    /* renamed from: q */
    public boolean m4839q(boolean z, AbstractC4415b bVar) {
        short s;
        boolean z2;
        boolean z3;
        long j;
        try {
            this.f17485a.mo2078Z(9L);
            int T = m4844T(this.f17485a);
            if (T < 0 || T > 16384) {
                Http2.m4870c("FRAME_SIZE_ERROR: %s", Integer.valueOf(T));
                throw null;
            }
            byte readByte = (byte) (this.f17485a.readByte() & 255);
            if (!z || readByte == 4) {
                byte readByte2 = (byte) (this.f17485a.readByte() & 255);
                int readInt = this.f17485a.readInt() & Integer.MAX_VALUE;
                Logger logger = f17484e;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(Http2.m4872a(true, readInt, T, readByte, readByte2));
                }
                switch (readByte) {
                    case 0:
                        if (readInt != 0) {
                            boolean z4 = (readByte2 & 1) != 0;
                            if (!((readByte2 & 32) != 0)) {
                                short readByte3 = (readByte2 & 8) != 0 ? (short) (this.f17485a.readByte() & 255) : (short) 0;
                                int b = m4841b(T, readByte2, readByte3);
                                BufferedSource hVar = this.f17485a;
                                Http2Connection.C4405g gVar = (Http2Connection.C4405g) bVar;
                                if (Http2Connection.this.m4868S(readInt)) {
                                    Http2Connection fVar = Http2Connection.this;
                                    Objects.requireNonNull(fVar);
                                    C5969f fVar2 = new C5969f();
                                    long j2 = b;
                                    hVar.mo2078Z(j2);
                                    hVar.mo2041L(fVar2, j2);
                                    if (fVar2.f22791b == j2) {
                                        fVar.m4869Q(new C4409j(fVar, "OkHttp %s Push Data[%s]", new Object[]{fVar.f17426d, Integer.valueOf(readInt)}, readInt, fVar2, b, z4));
                                    } else {
                                        throw new IOException(fVar2.f22791b + " != " + b);
                                    }
                                } else {
                                    Http2Stream q = Http2Connection.this.m4859q(readInt);
                                    if (q == null) {
                                        Http2Connection.this.m4861l0(readInt, ErrorCode.PROTOCOL_ERROR);
                                        long j3 = b;
                                        Http2Connection.this.m4865a0(j3);
                                        hVar.mo2077a(j3);
                                    } else {
                                        Http2Stream.C4417b bVar2 = q.f17501g;
                                        long j4 = b;
                                        Objects.requireNonNull(bVar2);
                                        while (true) {
                                            if (j4 > 0) {
                                                synchronized (Http2Stream.this) {
                                                    z2 = bVar2.f17514e;
                                                    s = readByte3;
                                                    z3 = bVar2.f17511b.f22791b + j4 > bVar2.f17512c;
                                                }
                                                if (z3) {
                                                    hVar.mo2077a(j4);
                                                    Http2Stream.this.m4833e(ErrorCode.FLOW_CONTROL_ERROR);
                                                } else if (z2) {
                                                    hVar.mo2077a(j4);
                                                } else {
                                                    long L = hVar.mo2041L(bVar2.f17510a, j4);
                                                    if (L != -1) {
                                                        j4 -= L;
                                                        synchronized (Http2Stream.this) {
                                                            if (bVar2.f17513d) {
                                                                C5969f fVar3 = bVar2.f17510a;
                                                                j = fVar3.f22791b;
                                                                fVar3.m2129b();
                                                            } else {
                                                                C5969f fVar4 = bVar2.f17511b;
                                                                boolean z5 = fVar4.f22791b == 0;
                                                                fVar4.mo2086k(bVar2.f17510a);
                                                                if (z5) {
                                                                    Http2Stream.this.notifyAll();
                                                                }
                                                                j = 0;
                                                            }
                                                        }
                                                        if (j > 0) {
                                                            bVar2.m4826b(j);
                                                        }
                                                        readByte3 = s;
                                                    } else {
                                                        throw new EOFException();
                                                    }
                                                }
                                            } else {
                                                s = readByte3;
                                            }
                                        }
                                        if (z4) {
                                            q.m4829i(C3002e.f12977c, true);
                                        }
                                        this.f17485a.mo2077a(s);
                                        return true;
                                    }
                                }
                                s = readByte3;
                                this.f17485a.mo2077a(s);
                                return true;
                            }
                            Http2.m4870c("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
                            throw null;
                        }
                        Http2.m4870c("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
                        throw null;
                    case 1:
                        if (readInt != 0) {
                            boolean z6 = (readByte2 & 1) != 0;
                            short readByte4 = (readByte2 & 8) != 0 ? (short) (this.f17485a.readByte() & 255) : (short) 0;
                            if ((readByte2 & 32) != 0) {
                                this.f17485a.readInt();
                                this.f17485a.readByte();
                                Objects.requireNonNull((Http2Connection.C4405g) bVar);
                                T -= 5;
                            }
                            List<C4395c> S = m4845S(m4841b(T, readByte2, readByte4), readByte4, readByte2, readInt);
                            Http2Connection.C4405g gVar2 = (Http2Connection.C4405g) bVar;
                            if (Http2Connection.this.m4868S(readInt)) {
                                Http2Connection fVar5 = Http2Connection.this;
                                Objects.requireNonNull(fVar5);
                                fVar5.m4869Q(new C4408i(fVar5, "OkHttp %s Push Headers[%s]", new Object[]{fVar5.f17426d, Integer.valueOf(readInt)}, readInt, S, z6));
                                return true;
                            }
                            synchronized (Http2Connection.this) {
                                Http2Stream q2 = Http2Connection.this.m4859q(readInt);
                                if (q2 == null) {
                                    Http2Connection fVar6 = Http2Connection.this;
                                    if (!fVar6.f17429g) {
                                        if (readInt > fVar6.f17427e) {
                                            if (readInt % 2 != fVar6.f17428f % 2) {
                                                Http2Stream qVar = new Http2Stream(readInt, Http2Connection.this, false, z6, C3002e.m7284x(S));
                                                Http2Connection fVar7 = Http2Connection.this;
                                                fVar7.f17427e = readInt;
                                                fVar7.f17425c.put(Integer.valueOf(readInt), qVar);
                                                Http2Connection.f17422y.execute(new C4411l(gVar2, "OkHttp %s stream %d", new Object[]{Http2Connection.this.f17426d, Integer.valueOf(readInt)}, qVar));
                                            }
                                        }
                                    }
                                } else {
                                    q2.m4829i(C3002e.m7284x(S), z6);
                                }
                            }
                            return true;
                        }
                        Http2.m4870c("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
                        throw null;
                    case 2:
                        if (T != 5) {
                            Http2.m4870c("TYPE_PRIORITY length: %d != 5", Integer.valueOf(T));
                            throw null;
                        } else if (readInt != 0) {
                            this.f17485a.readInt();
                            this.f17485a.readByte();
                            Objects.requireNonNull((Http2Connection.C4405g) bVar);
                            return true;
                        } else {
                            Http2.m4870c("TYPE_PRIORITY streamId == 0", new Object[0]);
                            throw null;
                        }
                    case 3:
                        if (T != 4) {
                            Http2.m4870c("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(T));
                            throw null;
                        } else if (readInt != 0) {
                            int readInt2 = this.f17485a.readInt();
                            ErrorCode a = ErrorCode.m4887a(readInt2);
                            if (a != null) {
                                Http2Connection.C4405g gVar3 = (Http2Connection.C4405g) bVar;
                                if (Http2Connection.this.m4868S(readInt)) {
                                    Http2Connection fVar8 = Http2Connection.this;
                                    fVar8.m4869Q(new C4410k(fVar8, "OkHttp %s Push Reset[%s]", new Object[]{fVar8.f17426d, Integer.valueOf(readInt)}, readInt, a));
                                } else {
                                    Http2Stream T2 = Http2Connection.this.m4867T(readInt);
                                    if (T2 != null) {
                                        synchronized (T2) {
                                            if (T2.f17505k == null) {
                                                T2.f17505k = a;
                                                T2.notifyAll();
                                            }
                                        }
                                    }
                                }
                                return true;
                            }
                            Http2.m4870c("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(readInt2));
                            throw null;
                        } else {
                            Http2.m4870c("TYPE_RST_STREAM streamId == 0", new Object[0]);
                            throw null;
                        }
                    case 4:
                        if (readInt != 0) {
                            Http2.m4870c("TYPE_SETTINGS streamId != 0", new Object[0]);
                            throw null;
                        } else if ((readByte2 & 1) != 0) {
                            if (T == 0) {
                                Objects.requireNonNull((Http2Connection.C4405g) bVar);
                                return true;
                            }
                            Http2.m4870c("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                            throw null;
                        } else if (T % 6 == 0) {
                            Settings uVar = new Settings();
                            for (int i = 0; i < T; i += 6) {
                                int readShort = this.f17485a.readShort() & 65535;
                                int readInt3 = this.f17485a.readInt();
                                if (readShort != 2) {
                                    if (readShort == 3) {
                                        readShort = 4;
                                    } else if (readShort == 4) {
                                        readShort = 7;
                                        if (readInt3 < 0) {
                                            Http2.m4870c("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                                            throw null;
                                        }
                                    } else if (readShort == 5 && (readInt3 < 16384 || readInt3 > 16777215)) {
                                        Http2.m4870c("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(readInt3));
                                        throw null;
                                    }
                                } else if (!(readInt3 == 0 || readInt3 == 1)) {
                                    Http2.m4870c("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                                    throw null;
                                }
                                uVar.m4814b(readShort, readInt3);
                            }
                            Http2Connection.C4405g gVar4 = (Http2Connection.C4405g) bVar;
                            Objects.requireNonNull(gVar4);
                            Http2Connection fVar9 = Http2Connection.this;
                            fVar9.f17430h.execute(new C4412m(gVar4, "OkHttp %s ACK Settings", new Object[]{fVar9.f17426d}, false, uVar));
                            return true;
                        } else {
                            Http2.m4870c("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(T));
                            throw null;
                        }
                    case 5:
                        m4842a0(bVar, T, readByte2, readInt);
                        return true;
                    case 6:
                        m4843W(bVar, T, readByte2, readInt);
                        return true;
                    case 7:
                        m4846Q(bVar, T, readInt);
                        return true;
                    case 8:
                        m4840d0(bVar, T, readInt);
                        return true;
                    default:
                        this.f17485a.mo2077a(T);
                        return true;
                }
            } else {
                Http2.m4870c("Expected a SETTINGS frame but was %s", Byte.valueOf(readByte));
                throw null;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    /* renamed from: s */
    public void m4838s(AbstractC4415b bVar) {
        if (!this.f17487c) {
            BufferedSource hVar = this.f17485a;
            ByteString iVar = Http2.f17418a;
            ByteString m = hVar.mo2068m(iVar.mo2051o());
            Logger logger = f17484e;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(C3002e.m7296l("<< CONNECTION %s", m.mo2054k()));
            }
            if (!iVar.equals(m)) {
                Http2.m4870c("Expected a connection header but was %s", m.mo2047s());
                throw null;
            }
        } else if (!m4839q(true, bVar)) {
            Http2.m4870c("Required SETTINGS preface not received", new Object[0]);
            throw null;
        }
    }
}
