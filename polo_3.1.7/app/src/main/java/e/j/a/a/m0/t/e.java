package e.j.a.a.m0.t;

import android.support.annotation.Nullable;
import android.support.v4.util.TimeUtils;
import android.util.Pair;
import android.util.SparseArray;
import com.alibaba.fastjson.asm.Opcodes;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.tencent.smtt.sdk.TbsListener;
import e.j.a.a.m0.g;
import e.j.a.a.m0.h;
import e.j.a.a.m0.i;
import e.j.a.a.m0.n;
import e.j.a.a.m0.o;
import e.j.a.a.m0.q;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.o;
import e.j.a.a.w0.p;
import e.j.a.a.w0.s;
import e.j.a.a.w0.v;
import io.agora.rtc.Constants;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/* compiled from: MatroskaExtractor.java */
/* loaded from: classes.dex */
public final class e implements g {
    public static final byte[] Z = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] a0 = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
    public static final byte[] b0 = i0.c("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    public static final byte[] c0 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
    public static final byte[] d0 = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
    public static final UUID e0 = new UUID(72057594037932032L, -9223371306706625679L);
    public long A;
    public p B;
    public p C;
    public boolean D;
    public int E;
    public long F;
    public long G;
    public int H;
    public int I;
    public int[] J;
    public int K;
    public int L;
    public int M;
    public int N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public byte S;
    public int T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public i Y;

    /* renamed from: a  reason: collision with root package name */
    public final e.j.a.a.m0.t.c f9291a;

    /* renamed from: b  reason: collision with root package name */
    public final g f9292b;

    /* renamed from: c  reason: collision with root package name */
    public final SparseArray<c> f9293c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f9294d;

    /* renamed from: e  reason: collision with root package name */
    public final v f9295e;

    /* renamed from: f  reason: collision with root package name */
    public final v f9296f;

    /* renamed from: g  reason: collision with root package name */
    public final v f9297g;

    /* renamed from: h  reason: collision with root package name */
    public final v f9298h;

    /* renamed from: i  reason: collision with root package name */
    public final v f9299i;
    public final v j;
    public final v k;
    public final v l;
    public final v m;
    public ByteBuffer n;
    public long o;
    public long p;
    public long q;
    public long r;
    public long s;
    public c t;
    public boolean u;
    public int v;
    public long w;
    public boolean x;
    public long y;
    public long z;

    /* compiled from: MatroskaExtractor.java */
    /* loaded from: classes.dex */
    public final class b implements e.j.a.a.m0.t.d {
        public b() {
        }

        @Override // e.j.a.a.m0.t.d
        public void a(int i2, long j, long j2) throws ParserException {
            e.this.a(i2, j, j2);
        }

        @Override // e.j.a.a.m0.t.d
        public int b(int i2) {
            switch (i2) {
                case 131:
                case 136:
                case Constants.ERR_PUBLISH_STREAM_NOT_FOUND /* 155 */:
                case Opcodes.IF_ICMPEQ /* 159 */:
                case 176:
                case 179:
                case 186:
                case TbsListener.ErrorCode.COPY_EXCEPTION /* 215 */:
                case TbsListener.ErrorCode.RENAME_FAIL /* 231 */:
                case TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID /* 241 */:
                case 251:
                case 16980:
                case 17029:
                case 17143:
                case 18401:
                case 18408:
                case 20529:
                case 20530:
                case 21420:
                case 21432:
                case 21680:
                case 21682:
                case 21690:
                case 21930:
                case 21945:
                case 21946:
                case 21947:
                case 21948:
                case 21949:
                case 22186:
                case 22203:
                case 25188:
                case 2352003:
                case 2807729:
                    return 2;
                case 134:
                case 17026:
                case 21358:
                case 2274716:
                    return 3;
                case 160:
                case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4 /* 174 */:
                case Opcodes.INVOKESPECIAL /* 183 */:
                case Opcodes.NEW /* 187 */:
                case TbsListener.ErrorCode.EXCEED_INCR_UPDATE /* 224 */:
                case 225:
                case 18407:
                case 19899:
                case 20532:
                case 20533:
                case 21936:
                case 21968:
                case 25152:
                case 28032:
                case 30320:
                case 290298740:
                case 357149030:
                case 374648427:
                case 408125543:
                case 440786851:
                case 475249515:
                case 524531317:
                    return 1;
                case 161:
                case 163:
                case 16981:
                case 18402:
                case 21419:
                case 25506:
                case 30322:
                    return 4;
                case Opcodes.PUTFIELD /* 181 */:
                case 17545:
                case 21969:
                case 21970:
                case 21971:
                case 21972:
                case 21973:
                case 21974:
                case 21975:
                case 21976:
                case 21977:
                case 21978:
                    return 5;
                default:
                    return 0;
            }
        }

        @Override // e.j.a.a.m0.t.d
        public boolean c(int i2) {
            return i2 == 357149030 || i2 == 524531317 || i2 == 475249515 || i2 == 374648427;
        }

        @Override // e.j.a.a.m0.t.d
        public void a(int i2) throws ParserException {
            e.this.a(i2);
        }

        @Override // e.j.a.a.m0.t.d
        public void a(int i2, long j) throws ParserException {
            e.this.a(i2, j);
        }

        @Override // e.j.a.a.m0.t.d
        public void a(int i2, double d2) throws ParserException {
            e.this.a(i2, d2);
        }

        @Override // e.j.a.a.m0.t.d
        public void a(int i2, String str) throws ParserException {
            e.this.a(i2, str);
        }

        @Override // e.j.a.a.m0.t.d
        public void a(int i2, int i3, h hVar) throws IOException, InterruptedException {
            e.this.a(i2, i3, hVar);
        }
    }

    /* compiled from: MatroskaExtractor.java */
    /* loaded from: classes.dex */
    public static final class c {
        public float A;
        public float B;
        public float C;
        public float D;
        public float E;
        public float F;
        public float G;
        public int H;
        public int I;
        public int J;
        public long K;
        public long L;
        @Nullable
        public d M;
        public boolean N;
        public boolean O;
        public String P;
        public q Q;
        public int R;

        /* renamed from: a  reason: collision with root package name */
        public String f9301a;

        /* renamed from: b  reason: collision with root package name */
        public String f9302b;

        /* renamed from: c  reason: collision with root package name */
        public int f9303c;

        /* renamed from: d  reason: collision with root package name */
        public int f9304d;

        /* renamed from: e  reason: collision with root package name */
        public int f9305e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f9306f;

        /* renamed from: g  reason: collision with root package name */
        public byte[] f9307g;

        /* renamed from: h  reason: collision with root package name */
        public q.a f9308h;

        /* renamed from: i  reason: collision with root package name */
        public byte[] f9309i;
        public DrmInitData j;
        public int k;
        public int l;
        public int m;
        public int n;
        public int o;
        public byte[] p;
        public int q;
        public boolean r;
        public int s;
        public int t;
        public int u;
        public int v;
        public int w;
        public float x;
        public float y;
        public float z;

        public c() {
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.n = -1;
            this.o = 0;
            this.p = null;
            this.q = -1;
            this.r = false;
            this.s = -1;
            this.t = -1;
            this.u = -1;
            this.v = 1000;
            this.w = 200;
            this.x = -1.0f;
            this.y = -1.0f;
            this.z = -1.0f;
            this.A = -1.0f;
            this.B = -1.0f;
            this.C = -1.0f;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = -1.0f;
            this.G = -1.0f;
            this.H = 1;
            this.I = -1;
            this.J = 8000;
            this.K = 0L;
            this.L = 0L;
            this.O = true;
            this.P = "eng";
        }

        public void b() {
            d dVar = this.M;
            if (dVar != null) {
                dVar.a(this);
            }
        }

        public void c() {
            d dVar = this.M;
            if (dVar != null) {
                dVar.a();
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:142:0x0320  */
        /* JADX WARN: Removed duplicated region for block: B:143:0x0322  */
        /* JADX WARN: Removed duplicated region for block: B:146:0x032a  */
        /* JADX WARN: Removed duplicated region for block: B:147:0x034f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a(e.j.a.a.m0.i r34, int r35) throws com.google.android.exoplayer2.ParserException {
            /*
                Method dump skipped, instructions count: 1352
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.m0.t.e.c.a(e.j.a.a.m0.i, int):void");
        }

        public static boolean b(v vVar) throws ParserException {
            try {
                int p = vVar.p();
                if (p == 1) {
                    return true;
                }
                if (p != 65534) {
                    return false;
                }
                vVar.e(24);
                if (vVar.q() == e.e0.getMostSignificantBits()) {
                    if (vVar.q() == e.e0.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing MS/ACM codec private");
            }
        }

        public final byte[] a() {
            if (this.x == -1.0f || this.y == -1.0f || this.z == -1.0f || this.A == -1.0f || this.B == -1.0f || this.C == -1.0f || this.D == -1.0f || this.E == -1.0f || this.F == -1.0f || this.G == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            wrap.put((byte) 0);
            wrap.putShort((short) ((this.x * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.y * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.z * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.A * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.B * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.C * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.D * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.E * 50000.0f) + 0.5f));
            wrap.putShort((short) (this.F + 0.5f));
            wrap.putShort((short) (this.G + 0.5f));
            wrap.putShort((short) this.v);
            wrap.putShort((short) this.w);
            return bArr;
        }

        public static Pair<String, List<byte[]>> a(v vVar) throws ParserException {
            try {
                vVar.f(16);
                long n = vVar.n();
                if (n == 1482049860) {
                    return new Pair<>("video/3gpp", null);
                }
                if (n == 826496599) {
                    byte[] bArr = vVar.f10906a;
                    for (int c2 = vVar.c() + 20; c2 < bArr.length - 4; c2++) {
                        if (bArr[c2] == 0 && bArr[c2 + 1] == 0 && bArr[c2 + 2] == 1 && bArr[c2 + 3] == 15) {
                            return new Pair<>("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArr, c2, bArr.length)));
                        }
                    }
                    throw new ParserException("Failed to find FourCC VC1 initialization data");
                }
                o.d("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair<>("video/x-unknown", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing FourCC private data");
            }
        }

        public static List<byte[]> a(byte[] bArr) throws ParserException {
            try {
                if (bArr[0] == 2) {
                    int i2 = 1;
                    int i3 = 0;
                    while (bArr[i2] == -1) {
                        i3 += 255;
                        i2++;
                    }
                    int i4 = i2 + 1;
                    int i5 = i3 + bArr[i2];
                    int i6 = 0;
                    while (bArr[i4] == -1) {
                        i6 += 255;
                        i4++;
                    }
                    int i7 = i4 + 1;
                    int i8 = i6 + bArr[i4];
                    if (bArr[i7] == 1) {
                        byte[] bArr2 = new byte[i5];
                        System.arraycopy(bArr, i7, bArr2, 0, i5);
                        int i9 = i7 + i5;
                        if (bArr[i9] == 3) {
                            int i10 = i9 + i8;
                            if (bArr[i10] == 5) {
                                byte[] bArr3 = new byte[bArr.length - i10];
                                System.arraycopy(bArr, i10, bArr3, 0, bArr.length - i10);
                                ArrayList arrayList = new ArrayList(2);
                                arrayList.add(bArr2);
                                arrayList.add(bArr3);
                                return arrayList;
                            }
                            throw new ParserException("Error parsing vorbis codec private");
                        }
                        throw new ParserException("Error parsing vorbis codec private");
                    }
                    throw new ParserException("Error parsing vorbis codec private");
                }
                throw new ParserException("Error parsing vorbis codec private");
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing vorbis codec private");
            }
        }
    }

    /* compiled from: MatroskaExtractor.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final byte[] f9310a = new byte[10];

        /* renamed from: b  reason: collision with root package name */
        public boolean f9311b;

        /* renamed from: c  reason: collision with root package name */
        public int f9312c;

        /* renamed from: d  reason: collision with root package name */
        public int f9313d;

        /* renamed from: e  reason: collision with root package name */
        public long f9314e;

        /* renamed from: f  reason: collision with root package name */
        public int f9315f;

        public void a() {
            this.f9311b = false;
        }

        public void a(h hVar, int i2, int i3) throws IOException, InterruptedException {
            if (!this.f9311b) {
                hVar.a(this.f9310a, 0, 10);
                hVar.c();
                if (e.j.a.a.i0.g.b(this.f9310a) != 0) {
                    this.f9311b = true;
                    this.f9312c = 0;
                } else {
                    return;
                }
            }
            if (this.f9312c == 0) {
                this.f9315f = i2;
                this.f9313d = 0;
            }
            this.f9313d += i3;
        }

        public void a(c cVar, long j) {
            if (this.f9311b) {
                int i2 = this.f9312c;
                this.f9312c = i2 + 1;
                if (i2 == 0) {
                    this.f9314e = j;
                }
                if (this.f9312c >= 16) {
                    cVar.Q.a(this.f9314e, this.f9315f, this.f9313d, 0, cVar.f9308h);
                    this.f9312c = 0;
                }
            }
        }

        public void a(c cVar) {
            if (this.f9311b && this.f9312c > 0) {
                cVar.Q.a(this.f9314e, this.f9315f, this.f9313d, 0, cVar.f9308h);
                this.f9312c = 0;
            }
        }
    }

    static {
        e.j.a.a.m0.t.a aVar = e.j.a.a.m0.t.a.f9281a;
    }

    public e() {
        this(0);
    }

    public static /* synthetic */ g[] e() {
        return new g[]{new e()};
    }

    @Override // e.j.a.a.m0.g
    public boolean a(h hVar) throws IOException, InterruptedException {
        return new f().b(hVar);
    }

    public final void b() {
        this.N = 0;
        this.V = 0;
        this.U = 0;
        this.O = false;
        this.P = false;
        this.R = false;
        this.T = 0;
        this.S = (byte) 0;
        this.Q = false;
        this.j.C();
    }

    @Override // e.j.a.a.m0.g
    public void release() {
    }

    public e(int i2) {
        this(new e.j.a.a.m0.t.b(), i2);
    }

    @Override // e.j.a.a.m0.g
    public void a(i iVar) {
        this.Y = iVar;
    }

    public e(e.j.a.a.m0.t.c cVar, int i2) {
        this.p = -1L;
        this.q = -9223372036854775807L;
        this.r = -9223372036854775807L;
        this.s = -9223372036854775807L;
        this.y = -1L;
        this.z = -1L;
        this.A = -9223372036854775807L;
        this.f9291a = cVar;
        this.f9291a.a(new b());
        this.f9294d = (i2 & 1) != 0 ? false : true;
        this.f9292b = new g();
        this.f9293c = new SparseArray<>();
        this.f9297g = new v(4);
        this.f9298h = new v(ByteBuffer.allocate(4).putInt(-1).array());
        this.f9299i = new v(4);
        this.f9295e = new v(s.f10886a);
        this.f9296f = new v(4);
        this.j = new v();
        this.k = new v();
        this.l = new v(8);
        this.m = new v();
    }

    @Override // e.j.a.a.m0.g
    public void a(long j, long j2) {
        this.A = -9223372036854775807L;
        this.E = 0;
        this.f9291a.reset();
        this.f9292b.b();
        b();
        for (int i2 = 0; i2 < this.f9293c.size(); i2++) {
            this.f9293c.valueAt(i2).c();
        }
    }

    @Override // e.j.a.a.m0.g
    public int a(h hVar, n nVar) throws IOException, InterruptedException {
        this.W = false;
        boolean z = true;
        while (z && !this.W) {
            z = this.f9291a.a(hVar);
            if (z && a(nVar, hVar.getPosition())) {
                return 1;
            }
        }
        if (z) {
            return 0;
        }
        for (int i2 = 0; i2 < this.f9293c.size(); i2++) {
            this.f9293c.valueAt(i2).b();
        }
        return -1;
    }

    public void a(int i2, long j, long j2) throws ParserException {
        if (i2 == 160) {
            this.X = false;
        } else if (i2 == 174) {
            this.t = new c();
        } else if (i2 == 187) {
            this.D = false;
        } else if (i2 == 19899) {
            this.v = -1;
            this.w = -1L;
        } else if (i2 == 20533) {
            this.t.f9306f = true;
        } else if (i2 == 21968) {
            this.t.r = true;
        } else if (i2 == 25152) {
        } else {
            if (i2 == 408125543) {
                long j3 = this.p;
                if (j3 == -1 || j3 == j) {
                    this.p = j;
                    this.o = j2;
                    return;
                }
                throw new ParserException("Multiple Segment elements not supported");
            } else if (i2 == 475249515) {
                this.B = new p();
                this.C = new p();
            } else if (i2 != 524531317 || this.u) {
            } else {
                if (!this.f9294d || this.y == -1) {
                    this.Y.a(new o.b(this.s));
                    this.u = true;
                    return;
                }
                this.x = true;
            }
        }
    }

    public void a(int i2) throws ParserException {
        if (i2 != 160) {
            if (i2 == 174) {
                if (a(this.t.f9302b)) {
                    c cVar = this.t;
                    cVar.a(this.Y, cVar.f9303c);
                    SparseArray<c> sparseArray = this.f9293c;
                    c cVar2 = this.t;
                    sparseArray.put(cVar2.f9303c, cVar2);
                }
                this.t = null;
            } else if (i2 == 19899) {
                int i3 = this.v;
                if (i3 != -1) {
                    long j = this.w;
                    if (j != -1) {
                        if (i3 == 475249515) {
                            this.y = j;
                            return;
                        }
                        return;
                    }
                }
                throw new ParserException("Mandatory element SeekID or SeekPosition not found");
            } else if (i2 == 25152) {
                c cVar3 = this.t;
                if (cVar3.f9306f) {
                    q.a aVar = cVar3.f9308h;
                    if (aVar != null) {
                        cVar3.j = new DrmInitData(new DrmInitData.SchemeData(e.j.a.a.d.f8878a, "video/webm", aVar.f9248b));
                        return;
                    }
                    throw new ParserException("Encrypted Track found but ContentEncKeyID was not found");
                }
            } else if (i2 == 28032) {
                c cVar4 = this.t;
                if (cVar4.f9306f && cVar4.f9307g != null) {
                    throw new ParserException("Combining encryption and compression is not supported");
                }
            } else if (i2 == 357149030) {
                if (this.q == -9223372036854775807L) {
                    this.q = 1000000L;
                }
                long j2 = this.r;
                if (j2 != -9223372036854775807L) {
                    this.s = a(j2);
                }
            } else if (i2 != 374648427) {
                if (i2 == 475249515 && !this.u) {
                    this.Y.a(a());
                    this.u = true;
                }
            } else if (this.f9293c.size() != 0) {
                this.Y.a();
            } else {
                throw new ParserException("No valid tracks were found");
            }
        } else if (this.E == 2) {
            if (!this.X) {
                this.M |= 1;
            }
            a(this.f9293c.get(this.K), this.F);
            this.E = 0;
        }
    }

    public void a(int i2, long j) throws ParserException {
        if (i2 != 20529) {
            if (i2 != 20530) {
                boolean z = false;
                switch (i2) {
                    case 131:
                        this.t.f9304d = (int) j;
                        return;
                    case 136:
                        c cVar = this.t;
                        if (j == 1) {
                            z = true;
                        }
                        cVar.O = z;
                        return;
                    case Constants.ERR_PUBLISH_STREAM_NOT_FOUND /* 155 */:
                        this.G = a(j);
                        return;
                    case Opcodes.IF_ICMPEQ /* 159 */:
                        this.t.H = (int) j;
                        return;
                    case 176:
                        this.t.k = (int) j;
                        return;
                    case 179:
                        this.B.a(a(j));
                        return;
                    case 186:
                        this.t.l = (int) j;
                        return;
                    case TbsListener.ErrorCode.COPY_EXCEPTION /* 215 */:
                        this.t.f9303c = (int) j;
                        return;
                    case TbsListener.ErrorCode.RENAME_FAIL /* 231 */:
                        this.A = a(j);
                        return;
                    case TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID /* 241 */:
                        if (!this.D) {
                            this.C.a(j);
                            this.D = true;
                            return;
                        }
                        return;
                    case 251:
                        this.X = true;
                        return;
                    case 16980:
                        if (j != 3) {
                            throw new ParserException("ContentCompAlgo " + j + " not supported");
                        }
                        return;
                    case 17029:
                        if (j < 1 || j > 2) {
                            throw new ParserException("DocTypeReadVersion " + j + " not supported");
                        }
                        return;
                    case 17143:
                        if (j != 1) {
                            throw new ParserException("EBMLReadVersion " + j + " not supported");
                        }
                        return;
                    case 18401:
                        if (j != 5) {
                            throw new ParserException("ContentEncAlgo " + j + " not supported");
                        }
                        return;
                    case 18408:
                        if (j != 1) {
                            throw new ParserException("AESSettingsCipherMode " + j + " not supported");
                        }
                        return;
                    case 21420:
                        this.w = j + this.p;
                        return;
                    case 21432:
                        int i3 = (int) j;
                        if (i3 == 0) {
                            this.t.q = 0;
                            return;
                        } else if (i3 == 1) {
                            this.t.q = 2;
                            return;
                        } else if (i3 == 3) {
                            this.t.q = 1;
                            return;
                        } else if (i3 == 15) {
                            this.t.q = 3;
                            return;
                        } else {
                            return;
                        }
                    case 21680:
                        this.t.m = (int) j;
                        return;
                    case 21682:
                        this.t.o = (int) j;
                        return;
                    case 21690:
                        this.t.n = (int) j;
                        return;
                    case 21930:
                        c cVar2 = this.t;
                        if (j == 1) {
                            z = true;
                        }
                        cVar2.N = z;
                        return;
                    case 22186:
                        this.t.K = j;
                        return;
                    case 22203:
                        this.t.L = j;
                        return;
                    case 25188:
                        this.t.I = (int) j;
                        return;
                    case 2352003:
                        this.t.f9305e = (int) j;
                        return;
                    case 2807729:
                        this.q = j;
                        return;
                    default:
                        switch (i2) {
                            case 21945:
                                int i4 = (int) j;
                                if (i4 == 1) {
                                    this.t.u = 2;
                                    return;
                                } else if (i4 == 2) {
                                    this.t.u = 1;
                                    return;
                                } else {
                                    return;
                                }
                            case 21946:
                                int i5 = (int) j;
                                if (i5 != 1) {
                                    if (i5 == 16) {
                                        this.t.t = 6;
                                        return;
                                    } else if (i5 == 18) {
                                        this.t.t = 7;
                                        return;
                                    } else if (!(i5 == 6 || i5 == 7)) {
                                        return;
                                    }
                                }
                                this.t.t = 3;
                                return;
                            case 21947:
                                c cVar3 = this.t;
                                cVar3.r = true;
                                int i6 = (int) j;
                                if (i6 == 1) {
                                    cVar3.s = 1;
                                    return;
                                } else if (i6 == 9) {
                                    cVar3.s = 6;
                                    return;
                                } else if (i6 == 4 || i6 == 5 || i6 == 6 || i6 == 7) {
                                    this.t.s = 2;
                                    return;
                                } else {
                                    return;
                                }
                            case 21948:
                                this.t.v = (int) j;
                                return;
                            case 21949:
                                this.t.w = (int) j;
                                return;
                            default:
                                return;
                        }
                }
            } else if (j != 1) {
                throw new ParserException("ContentEncodingScope " + j + " not supported");
            }
        } else if (j != 0) {
            throw new ParserException("ContentEncodingOrder " + j + " not supported");
        }
    }

    public void a(int i2, double d2) {
        if (i2 == 181) {
            this.t.J = (int) d2;
        } else if (i2 != 17545) {
            switch (i2) {
                case 21969:
                    this.t.x = (float) d2;
                    return;
                case 21970:
                    this.t.y = (float) d2;
                    return;
                case 21971:
                    this.t.z = (float) d2;
                    return;
                case 21972:
                    this.t.A = (float) d2;
                    return;
                case 21973:
                    this.t.B = (float) d2;
                    return;
                case 21974:
                    this.t.C = (float) d2;
                    return;
                case 21975:
                    this.t.D = (float) d2;
                    return;
                case 21976:
                    this.t.E = (float) d2;
                    return;
                case 21977:
                    this.t.F = (float) d2;
                    return;
                case 21978:
                    this.t.G = (float) d2;
                    return;
                default:
                    return;
            }
        } else {
            this.r = (long) d2;
        }
    }

    public void a(int i2, String str) throws ParserException {
        if (i2 == 134) {
            this.t.f9302b = str;
        } else if (i2 != 17026) {
            if (i2 == 21358) {
                this.t.f9301a = str;
            } else if (i2 == 2274716) {
                this.t.P = str;
            }
        } else if (!"webm".equals(str) && !"matroska".equals(str)) {
            throw new ParserException("DocType " + str + " not supported");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0200, code lost:
        throw new com.google.android.exoplayer2.ParserException("EBML lacing sample size out of range.");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r20, int r21, e.j.a.a.m0.h r22) throws java.io.IOException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 693
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.m0.t.e.a(int, int, e.j.a.a.m0.h):void");
    }

    public final void a(c cVar, long j) {
        d dVar = cVar.M;
        if (dVar != null) {
            dVar.a(cVar, j);
        } else {
            if ("S_TEXT/UTF8".equals(cVar.f9302b)) {
                a(cVar, "%02d:%02d:%02d,%03d", 19, 1000L, a0);
            } else if ("S_TEXT/ASS".equals(cVar.f9302b)) {
                a(cVar, "%01d:%02d:%02d:%02d", 21, 10000L, d0);
            }
            cVar.Q.a(j, this.M, this.V, 0, cVar.f9308h);
        }
        this.W = true;
        b();
    }

    public final void a(h hVar, int i2) throws IOException, InterruptedException {
        if (this.f9297g.d() < i2) {
            if (this.f9297g.b() < i2) {
                v vVar = this.f9297g;
                byte[] bArr = vVar.f10906a;
                vVar.a(Arrays.copyOf(bArr, Math.max(bArr.length * 2, i2)), this.f9297g.d());
            }
            v vVar2 = this.f9297g;
            hVar.readFully(vVar2.f10906a, vVar2.d(), i2 - this.f9297g.d());
            this.f9297g.d(i2);
        }
    }

    public final void a(h hVar, c cVar, int i2) throws IOException, InterruptedException {
        int i3;
        if ("S_TEXT/UTF8".equals(cVar.f9302b)) {
            a(hVar, Z, i2);
        } else if ("S_TEXT/ASS".equals(cVar.f9302b)) {
            a(hVar, c0, i2);
        } else {
            q qVar = cVar.Q;
            boolean z = true;
            if (!this.O) {
                if (cVar.f9306f) {
                    this.M &= -1073741825;
                    int i4 = 128;
                    if (!this.P) {
                        hVar.readFully(this.f9297g.f10906a, 0, 1);
                        this.N++;
                        byte[] bArr = this.f9297g.f10906a;
                        if ((bArr[0] & 128) != 128) {
                            this.S = bArr[0];
                            this.P = true;
                        } else {
                            throw new ParserException("Extension bit is set in signal byte");
                        }
                    }
                    if ((this.S & 1) == 1) {
                        boolean z2 = (this.S & 2) == 2;
                        this.M |= AntiCollisionHashMap.MAXIMUM_CAPACITY;
                        if (!this.Q) {
                            hVar.readFully(this.l.f10906a, 0, 8);
                            this.N += 8;
                            this.Q = true;
                            byte[] bArr2 = this.f9297g.f10906a;
                            if (!z2) {
                                i4 = 0;
                            }
                            bArr2[0] = (byte) (i4 | 8);
                            this.f9297g.e(0);
                            qVar.a(this.f9297g, 1);
                            this.V++;
                            this.l.e(0);
                            qVar.a(this.l, 8);
                            this.V += 8;
                        }
                        if (z2) {
                            if (!this.R) {
                                hVar.readFully(this.f9297g.f10906a, 0, 1);
                                this.N++;
                                this.f9297g.e(0);
                                this.T = this.f9297g.u();
                                this.R = true;
                            }
                            int i5 = this.T * 4;
                            this.f9297g.c(i5);
                            hVar.readFully(this.f9297g.f10906a, 0, i5);
                            this.N += i5;
                            short s = (short) ((this.T / 2) + 1);
                            int i6 = (s * 6) + 2;
                            ByteBuffer byteBuffer = this.n;
                            if (byteBuffer == null || byteBuffer.capacity() < i6) {
                                this.n = ByteBuffer.allocate(i6);
                            }
                            this.n.position(0);
                            this.n.putShort(s);
                            int i7 = 0;
                            int i8 = 0;
                            while (true) {
                                i3 = this.T;
                                if (i7 >= i3) {
                                    break;
                                }
                                int y = this.f9297g.y();
                                if (i7 % 2 == 0) {
                                    this.n.putShort((short) (y - i8));
                                } else {
                                    this.n.putInt(y - i8);
                                }
                                i7++;
                                i8 = y;
                            }
                            int i9 = (i2 - this.N) - i8;
                            if (i3 % 2 == 1) {
                                this.n.putInt(i9);
                            } else {
                                this.n.putShort((short) i9);
                                this.n.putInt(0);
                            }
                            this.m.a(this.n.array(), i6);
                            qVar.a(this.m, i6);
                            this.V += i6;
                        }
                    }
                } else {
                    byte[] bArr3 = cVar.f9307g;
                    if (bArr3 != null) {
                        this.j.a(bArr3, bArr3.length);
                    }
                }
                this.O = true;
            }
            int d2 = i2 + this.j.d();
            if (!"V_MPEG4/ISO/AVC".equals(cVar.f9302b) && !"V_MPEGH/ISO/HEVC".equals(cVar.f9302b)) {
                if (cVar.M != null) {
                    if (this.j.d() != 0) {
                        z = false;
                    }
                    e.j.a.a.w0.e.b(z);
                    cVar.M.a(hVar, this.M, d2);
                }
                while (true) {
                    int i10 = this.N;
                    if (i10 >= d2) {
                        break;
                    }
                    a(hVar, qVar, d2 - i10);
                }
            } else {
                byte[] bArr4 = this.f9296f.f10906a;
                bArr4[0] = 0;
                bArr4[1] = 0;
                bArr4[2] = 0;
                int i11 = cVar.R;
                int i12 = 4 - i11;
                while (this.N < d2) {
                    int i13 = this.U;
                    if (i13 == 0) {
                        a(hVar, bArr4, i12, i11);
                        this.f9296f.e(0);
                        this.U = this.f9296f.y();
                        this.f9295e.e(0);
                        qVar.a(this.f9295e, 4);
                        this.V += 4;
                    } else {
                        this.U = i13 - a(hVar, qVar, i13);
                    }
                }
            }
            if ("A_VORBIS".equals(cVar.f9302b)) {
                this.f9298h.e(0);
                qVar.a(this.f9298h, 4);
                this.V += 4;
            }
        }
    }

    public final void a(h hVar, byte[] bArr, int i2) throws IOException, InterruptedException {
        int length = bArr.length + i2;
        if (this.k.b() < length) {
            this.k.f10906a = Arrays.copyOf(bArr, length + i2);
        } else {
            System.arraycopy(bArr, 0, this.k.f10906a, 0, bArr.length);
        }
        hVar.readFully(this.k.f10906a, bArr.length, i2);
        this.k.c(length);
    }

    public final void a(c cVar, String str, int i2, long j, byte[] bArr) {
        a(this.k.f10906a, this.G, str, i2, j, bArr);
        q qVar = cVar.Q;
        v vVar = this.k;
        qVar.a(vVar, vVar.d());
        this.V += this.k.d();
    }

    public static void a(byte[] bArr, long j, String str, int i2, long j2, byte[] bArr2) {
        byte[] bArr3;
        byte[] bArr4;
        if (j == -9223372036854775807L) {
            bArr4 = bArr2;
            bArr3 = bArr4;
        } else {
            int i3 = (int) (j / 3600000000L);
            long j3 = j - ((i3 * TimeUtils.SECONDS_PER_HOUR) * 1000000);
            int i4 = (int) (j3 / 60000000);
            long j4 = j3 - ((i4 * 60) * 1000000);
            int i5 = (int) (j4 / 1000000);
            bArr3 = i0.c(String.format(Locale.US, str, Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf((int) ((j4 - (i5 * 1000000)) / j2))));
            bArr4 = bArr2;
        }
        System.arraycopy(bArr3, 0, bArr, i2, bArr4.length);
    }

    public final void a(h hVar, byte[] bArr, int i2, int i3) throws IOException, InterruptedException {
        int min = Math.min(i3, this.j.a());
        hVar.readFully(bArr, i2 + min, i3 - min);
        if (min > 0) {
            this.j.a(bArr, i2, min);
        }
        this.N += i3;
    }

    public final int a(h hVar, q qVar, int i2) throws IOException, InterruptedException {
        int i3;
        int a2 = this.j.a();
        if (a2 > 0) {
            i3 = Math.min(i2, a2);
            qVar.a(this.j, i3);
        } else {
            i3 = qVar.a(hVar, i2, false);
        }
        this.N += i3;
        this.V += i3;
        return i3;
    }

    public final e.j.a.a.m0.o a() {
        p pVar;
        p pVar2;
        if (this.p == -1 || this.s == -9223372036854775807L || (pVar = this.B) == null || pVar.a() == 0 || (pVar2 = this.C) == null || pVar2.a() != this.B.a()) {
            this.B = null;
            this.C = null;
            return new o.b(this.s);
        }
        int a2 = this.B.a();
        int[] iArr = new int[a2];
        long[] jArr = new long[a2];
        long[] jArr2 = new long[a2];
        long[] jArr3 = new long[a2];
        int i2 = 0;
        for (int i3 = 0; i3 < a2; i3++) {
            jArr3[i3] = this.B.a(i3);
            jArr[i3] = this.p + this.C.a(i3);
        }
        while (true) {
            int i4 = a2 - 1;
            if (i2 < i4) {
                int i5 = i2 + 1;
                iArr[i2] = (int) (jArr[i5] - jArr[i2]);
                jArr2[i2] = jArr3[i5] - jArr3[i2];
                i2 = i5;
            } else {
                iArr[i4] = (int) ((this.p + this.o) - jArr[i4]);
                jArr2[i4] = this.s - jArr3[i4];
                this.B = null;
                this.C = null;
                return new e.j.a.a.m0.b(iArr, jArr, jArr2, jArr3);
            }
        }
    }

    public final boolean a(n nVar, long j) {
        if (this.x) {
            this.z = j;
            nVar.f9239a = this.y;
            this.x = false;
            return true;
        }
        if (this.u) {
            long j2 = this.z;
            if (j2 != -1) {
                nVar.f9239a = j2;
                this.z = -1L;
                return true;
            }
        }
        return false;
    }

    public final long a(long j) throws ParserException {
        long j2 = this.q;
        if (j2 != -9223372036854775807L) {
            return i0.c(j, j2, 1000L);
        }
        throw new ParserException("Can't scale timecode prior to timecodeScale being set.");
    }

    public static boolean a(String str) {
        return "V_VP8".equals(str) || "V_VP9".equals(str) || "V_MPEG2".equals(str) || "V_MPEG4/ISO/SP".equals(str) || "V_MPEG4/ISO/ASP".equals(str) || "V_MPEG4/ISO/AP".equals(str) || "V_MPEG4/ISO/AVC".equals(str) || "V_MPEGH/ISO/HEVC".equals(str) || "V_MS/VFW/FOURCC".equals(str) || "V_THEORA".equals(str) || "A_OPUS".equals(str) || "A_VORBIS".equals(str) || "A_AAC".equals(str) || "A_MPEG/L2".equals(str) || "A_MPEG/L3".equals(str) || "A_AC3".equals(str) || "A_EAC3".equals(str) || "A_TRUEHD".equals(str) || "A_DTS".equals(str) || "A_DTS/EXPRESS".equals(str) || "A_DTS/LOSSLESS".equals(str) || "A_FLAC".equals(str) || "A_MS/ACM".equals(str) || "A_PCM/INT/LIT".equals(str) || "S_TEXT/UTF8".equals(str) || "S_TEXT/ASS".equals(str) || "S_VOBSUB".equals(str) || "S_HDMV/PGS".equals(str) || "S_DVBSUB".equals(str);
    }

    public static int[] a(int[] iArr, int i2) {
        if (iArr == null) {
            return new int[i2];
        }
        return iArr.length >= i2 ? iArr : new int[Math.max(iArr.length * 2, i2)];
    }
}
