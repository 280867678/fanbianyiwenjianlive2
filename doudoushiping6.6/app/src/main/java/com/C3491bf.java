package com;

import arm.rl;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.eclipse.jetty.http.AbstractC20557o;

/* compiled from: ۢۖۢۢۢۖۢۖۖۢۖۖۢۖۢۖۢۢۢۢۖۖۖۢۢۢۢۢۖۢ */
/* renamed from: com.bf */
/* loaded from: classes6.dex */
public final class C3491bf implements Closeable {

    /* renamed from: e */
    public static final Logger f10402e = Logger.getLogger(C8588oV.class.getName());

    /* renamed from: a */
    public final AbstractC2609al f10403a;

    /* renamed from: b */
    public final C3489bd f10404b;

    /* renamed from: c */
    public final boolean f10405c;

    /* renamed from: d */
    public final C8601oi f10406d;

    public C3491bf(AbstractC2609al alVar, boolean z) {
        this.f10403a = alVar;
        this.f10405c = z;
        C3489bd bdVar = new C3489bd(alVar);
        this.f10404b = bdVar;
        this.f10406d = new C8601oi(4096, bdVar);
    }

    /* renamed from: a */
    public static int m60325a(int i, byte b, short s) {
        if ((b & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        C8588oV.m42090b("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
        throw null;
    }

    /* renamed from: a */
    public static int m60323a(AbstractC2609al alVar) {
        return (alVar.readByte() & 255) | ((alVar.readByte() & 255) << 16) | ((alVar.readByte() & 255) << 8);
    }

    /* renamed from: a */
    public void m60322a(AbstractC3490be beVar) {
        if (!this.f10405c) {
            C3492bg c = this.f10403a.mo26137c(C8588oV.f27685a.size());
            if (f10402e.isLoggable(Level.FINE)) {
                f10402e.fine(C8600oh.m42072a("<< CONNECTION %s", c.hex()));
            }
            if (!C8588oV.f27685a.equals(c)) {
                C8588oV.m42090b("Expected a connection header but was %s", c.utf8());
                throw null;
            }
        } else if (!m60320a(true, beVar)) {
            C8588oV.m42090b("Required SETTINGS preface not received", new Object[0]);
            throw null;
        }
    }

    /* renamed from: a */
    public boolean m60320a(boolean z, AbstractC3490be beVar) {
        short s = 0;
        try {
            this.f10403a.mo26141b(9L);
            int a = m60323a(this.f10403a);
            if (a < 0 || a > 16384) {
                C8588oV.m42090b("FRAME_SIZE_ERROR: %s", Integer.valueOf(a));
                throw null;
            }
            byte readByte = (byte) (this.f10403a.readByte() & 255);
            if (!z || readByte == 4) {
                byte readByte2 = (byte) (this.f10403a.readByte() & 255);
                int readInt = this.f10403a.readInt() & Integer.MAX_VALUE;
                if (f10402e.isLoggable(Level.FINE)) {
                    f10402e.fine(C8588oV.m42091a(true, readInt, a, readByte, readByte2));
                }
                switch (readByte) {
                    case 0:
                        if (readInt != 0) {
                            boolean z2 = (readByte2 & 1) != 0;
                            if (!((readByte2 & AbstractC20557o.f63715b) != 0)) {
                                short readByte3 = (readByte2 & 8) != 0 ? (short) (this.f10403a.readByte() & 255) : (short) 0;
                                int a2 = m60325a(a, readByte2, readByte3);
                                AbstractC2609al alVar = this.f10403a;
                                C11387qT qTVar = (C11387qT) beVar;
                                if (qTVar.f38969c.m33693b(readInt)) {
                                    C11388qU qUVar = qTVar.f38969c;
                                    if (qUVar != null) {
                                        C13445tf tfVar = new C13445tf();
                                        long j = a2;
                                        alVar.mo26141b(j);
                                        alVar.mo26140b(tfVar, j);
                                        if (tfVar.f47023b == j) {
                                            qUVar.f38978h.execute(new C12157td(qUVar, "OkHttp %s Push Data[%s]", new Object[]{qUVar.f38974d, Integer.valueOf(readInt)}, readInt, tfVar, a2, z2));
                                        } else {
                                            throw new IOException(tfVar.f47023b + " != " + a2);
                                        }
                                    } else {
                                        throw null;
                                    }
                                } else {
                                    C3994co a3 = qTVar.f38969c.m33702a(readInt);
                                    if (a3 == null) {
                                        qTVar.f38969c.m33700a(readInt, EnumC8090mG.PROTOCOL_ERROR);
                                        alVar.skip(a2);
                                    } else {
                                        a3.f11688g.m57184a(alVar, a2);
                                        if (z2) {
                                            a3.m57161f();
                                        }
                                    }
                                }
                                this.f10403a.skip(readByte3);
                                break;
                            } else {
                                C8588oV.m42090b("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
                                throw null;
                            }
                        } else {
                            C8588oV.m42090b("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
                            throw null;
                        }
                    case 1:
                        if (readInt != 0) {
                            boolean z3 = (readByte2 & 1) != 0;
                            if ((readByte2 & 8) != 0) {
                                s = (short) (this.f10403a.readByte() & 255);
                            }
                            if ((readByte2 & AbstractC20557o.f63715b) != 0) {
                                m60321a(beVar, readInt);
                                a -= 5;
                            }
                            ((C11387qT) beVar).m33704a(z3, readInt, -1, m60324a(m60325a(a, readByte2, s), s, readByte2, readInt));
                            break;
                        } else {
                            C8588oV.m42090b("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
                            throw null;
                        }
                    case 2:
                        if (a != 5) {
                            C8588oV.m42090b("TYPE_PRIORITY length: %d != 5", Integer.valueOf(a));
                            throw null;
                        } else if (readInt != 0) {
                            m60321a(beVar, readInt);
                            break;
                        } else {
                            C8588oV.m42090b("TYPE_PRIORITY streamId == 0", new Object[0]);
                            throw null;
                        }
                    case 3:
                        if (a != 4) {
                            C8588oV.m42090b("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(a));
                            throw null;
                        } else if (readInt != 0) {
                            int readInt2 = this.f10403a.readInt();
                            EnumC8090mG fromHttp2 = EnumC8090mG.fromHttp2(readInt2);
                            if (fromHttp2 != null) {
                                C11387qT qTVar2 = (C11387qT) beVar;
                                if (qTVar2.f38969c.m33693b(readInt)) {
                                    C11388qU qUVar2 = qTVar2.f38969c;
                                    qUVar2.f38978h.execute(new C12071tN(qUVar2, "OkHttp %s Push Reset[%s]", new Object[]{qUVar2.f38974d, Integer.valueOf(readInt)}, readInt, fromHttp2));
                                    break;
                                } else {
                                    C3994co d = qTVar2.f38969c.m33691d(readInt);
                                    if (d != null) {
                                        d.m57164c(fromHttp2);
                                        break;
                                    }
                                }
                            } else {
                                C8588oV.m42090b("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(readInt2));
                                throw null;
                            }
                        } else {
                            C8588oV.m42090b("TYPE_RST_STREAM streamId == 0", new Object[0]);
                            throw null;
                        }
                        break;
                    case 4:
                        if (readInt != 0) {
                            C8588oV.m42090b("TYPE_SETTINGS streamId != 0", new Object[0]);
                            throw null;
                        } else if ((readByte2 & 1) != 0) {
                            if (a != 0) {
                                C8588oV.m42090b("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                                throw null;
                            } else if (((C11387qT) beVar) == null) {
                                throw null;
                            }
                        } else if (a % 6 == 0) {
                            C5198gc gcVar = new C5198gc();
                            for (int i = 0; i < a; i += 6) {
                                short readShort = this.f10403a.readShort();
                                int readInt3 = this.f10403a.readInt();
                                if (readShort != 2) {
                                    if (readShort == 3) {
                                        readShort = 4;
                                    } else if (readShort == 4) {
                                        readShort = 7;
                                        if (readInt3 < 0) {
                                            C8588oV.m42090b("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                                            throw null;
                                        }
                                    } else if (readShort == 5 && (readInt3 < 16384 || readInt3 > 16777215)) {
                                        C8588oV.m42090b("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(readInt3));
                                        throw null;
                                    }
                                } else if (!(readInt3 == 0 || readInt3 == 1)) {
                                    C8588oV.m42090b("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                                    throw null;
                                }
                                gcVar.m52360a(readShort, readInt3);
                            }
                            ((C11387qT) beVar).m33703a(false, gcVar);
                            break;
                        } else {
                            C8588oV.m42090b("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(a));
                            throw null;
                        }
                        break;
                    case 5:
                        if (readInt != 0) {
                            if ((readByte2 & 8) != 0) {
                                s = (short) (this.f10403a.readByte() & 255);
                            }
                            ((C11387qT) beVar).f38969c.m33699a(this.f10403a.readInt() & Integer.MAX_VALUE, m60324a(m60325a(a - 4, readByte2, s), s, readByte2, readInt));
                            break;
                        } else {
                            C8588oV.m42090b("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
                            throw null;
                        }
                    case 6:
                        if (a != 8) {
                            C8588oV.m42090b("TYPE_PING length != 8: %s", Integer.valueOf(a));
                            throw null;
                        } else if (readInt == 0) {
                            int readInt4 = this.f10403a.readInt();
                            int readInt5 = this.f10403a.readInt();
                            C11387qT qTVar3 = (C11387qT) beVar;
                            if (!((readByte2 & 1) != 0)) {
                                C11388qU qUVar3 = qTVar3.f38969c;
                                C11388qU.f38970t.execute(new C11470rx(qUVar3, "OkHttp %s ping %08x%08x", new Object[]{qUVar3.f38974d, Integer.valueOf(readInt4), Integer.valueOf(readInt5)}, true, readInt4, readInt5, null));
                                break;
                            } else {
                                C4549eC c = qTVar3.f38969c.m33692c(readInt4);
                                if (c != null) {
                                    if (c.f13251c == -1 && c.f13250b != -1) {
                                        c.f13251c = System.nanoTime();
                                        c.f13249a.countDown();
                                        break;
                                    } else {
                                        throw new IllegalStateException();
                                    }
                                }
                            }
                        } else {
                            C8588oV.m42090b("TYPE_PING streamId != 0", new Object[0]);
                            throw null;
                        }
                        break;
                    case 7:
                        if (a < 8) {
                            C8588oV.m42090b("TYPE_GOAWAY length < 8: %s", Integer.valueOf(a));
                            throw null;
                        } else if (readInt == 0) {
                            int readInt6 = this.f10403a.readInt();
                            int readInt7 = this.f10403a.readInt();
                            int i2 = a - 8;
                            EnumC8090mG fromHttp22 = EnumC8090mG.fromHttp2(readInt7);
                            if (fromHttp22 != null) {
                                C3492bg bgVar = C3492bg.EMPTY;
                                if (i2 > 0) {
                                    bgVar = this.f10403a.mo26137c(i2);
                                }
                                ((C11387qT) beVar).m33705a(readInt6, fromHttp22, bgVar);
                                break;
                            } else {
                                C8588oV.m42090b("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(readInt7));
                                throw null;
                            }
                        } else {
                            C8588oV.m42090b("TYPE_GOAWAY streamId != 0", new Object[0]);
                            throw null;
                        }
                    case 8:
                        if (a == 4) {
                            long readInt8 = this.f10403a.readInt() & 2147483647L;
                            if (readInt8 != 0) {
                                ((C11387qT) beVar).m33706a(readInt, readInt8);
                                break;
                            } else {
                                C8588oV.m42090b("windowSizeIncrement was 0", Long.valueOf(readInt8));
                                throw null;
                            }
                        } else {
                            C8588oV.m42090b("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(a));
                            throw null;
                        }
                    default:
                        this.f10403a.skip(a);
                        break;
                }
                return true;
            }
            C8588oV.m42090b("Expected a SETTINGS frame but was %s", Byte.valueOf(readByte));
            throw null;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f10403a.close();
    }

    /* renamed from: a */
    public final List<rl> m60324a(int i, short s, byte b, int i2) {
        C3489bd bdVar = this.f10404b;
        bdVar.f10400e = i;
        bdVar.f10397b = i;
        bdVar.f10401f = s;
        bdVar.f10398c = b;
        bdVar.f10399d = i2;
        C8601oi oiVar = this.f10406d;
        while (!oiVar.f27727b.mo26130g()) {
            int readByte = oiVar.f27727b.readByte() & 255;
            if (readByte == 128) {
                throw new IOException("index == 0");
            } else if ((readByte & 128) == 128) {
                int a = oiVar.m42059a(readByte, 127) - 1;
                if (a >= 0 && a <= C8603ok.f27743a.length + (-1)) {
                    oiVar.f27726a.add(C8603ok.f27743a[a]);
                } else {
                    int a2 = oiVar.m42060a(a - C8603ok.f27743a.length);
                    if (a2 >= 0) {
                        rl[] rlVarArr = oiVar.f27730e;
                        if (a2 <= rlVarArr.length - 1) {
                            oiVar.f27726a.add(rlVarArr[a2]);
                        }
                    }
                    StringBuilder a3 = C7565hQ.m44562a("Header index too large ");
                    a3.append(a + 1);
                    throw new IOException(a3.toString());
                }
            } else if (readByte == 64) {
                C3492bg b2 = oiVar.m42057b();
                C8603ok.m42048a(b2);
                oiVar.m42058a(-1, new C8564ny(b2, oiVar.m42057b()));
            } else if ((readByte & 64) == 64) {
                oiVar.m42058a(-1, new C8564ny(oiVar.m42055c(oiVar.m42059a(readByte, 63) - 1), oiVar.m42057b()));
            } else if ((readByte & 32) == 32) {
                int a4 = oiVar.m42059a(readByte, 31);
                oiVar.f27729d = a4;
                if (a4 < 0 || a4 > oiVar.f27728c) {
                    StringBuilder a5 = C7565hQ.m44562a("Invalid dynamic table size update ");
                    a5.append(oiVar.f27729d);
                    throw new IOException(a5.toString());
                }
                int i3 = oiVar.f27733h;
                if (a4 < i3) {
                    if (a4 == 0) {
                        oiVar.m42061a();
                    } else {
                        oiVar.m42056b(i3 - a4);
                    }
                }
            } else if (readByte == 16 || readByte == 0) {
                C3492bg b3 = oiVar.m42057b();
                C8603ok.m42048a(b3);
                oiVar.f27726a.add(new C8564ny(b3, oiVar.m42057b()));
            } else {
                oiVar.f27726a.add(new C8564ny(oiVar.m42055c(oiVar.m42059a(readByte, 15) - 1), oiVar.m42057b()));
            }
        }
        C8601oi oiVar2 = this.f10406d;
        if (oiVar2 != null) {
            ArrayList arrayList = new ArrayList(oiVar2.f27726a);
            oiVar2.f27726a.clear();
            return arrayList;
        }
        throw null;
    }

    /* renamed from: a */
    public final void m60321a(AbstractC3490be beVar, int i) {
        int readInt = this.f10403a.readInt() & Integer.MIN_VALUE;
        this.f10403a.readByte();
        if (((C11387qT) beVar) == null) {
            throw null;
        }
    }
}
