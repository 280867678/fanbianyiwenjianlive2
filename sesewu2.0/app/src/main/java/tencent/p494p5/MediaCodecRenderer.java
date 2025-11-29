package tencent.p494p5;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import com.umeng.commonsdk.proguard.TType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import tencent.p056b5.DrmSession;
import tencent.p056b5.ExoMediaCrypto;
import tencent.p056b5.FrameworkMediaCrypto;
import tencent.p494p5.MediaCodecAdapter;
import tencent.p494p5.MediaCodecUtil;
import tencent.p583s1.outline;
import tencent.p679v4.BaseRenderer;
import tencent.p679v4.ExoPlaybackException;
import tencent.p679v4.Format;
import tencent.p679v4.FormatHolder;
import tencent.p681v6.C5817h0;
import tencent.p741x4.MpegAudioUtil;
import tencent.p774y6.C6958m0;
import tencent.p774y6.NalUnitUtil;
import tencent.p774y6.TimedValueQueue;
import tencent.p803z4.CryptoInfo;
import tencent.p803z4.DecoderCounters;
import tencent.p803z4.DecoderInputBuffer;
import tencent.p803z4.DecoderReuseEvaluation;
import tencent.p804z5.SampleStream;

/* renamed from: tencent.p5.u */
/* loaded from: classes.dex */
public abstract class MediaCodecRenderer extends BaseRenderer {

    /* renamed from: Q0 */
    public static final byte[] f17018Q0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, TType.f4285m, 19, 32, 0, 0, 1, 101, -120, -124, TType.f4283k, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    /* renamed from: A */
    public Format f17019A;

    /* renamed from: A0 */
    public boolean f17020A0;

    /* renamed from: B */
    public DrmSession f17021B;

    /* renamed from: B0 */
    public boolean f17022B0;

    /* renamed from: C */
    public DrmSession f17023C;

    /* renamed from: D */
    public MediaCrypto f17025D;

    /* renamed from: E0 */
    public boolean f17027E0;

    /* renamed from: F0 */
    public boolean f17028F0;

    /* renamed from: G0 */
    public boolean f17029G0;

    /* renamed from: H0 */
    public boolean f17030H0;

    /* renamed from: I0 */
    public boolean f17031I0;

    /* renamed from: J0 */
    public boolean f17032J0;

    /* renamed from: K0 */
    public boolean f17033K0;

    /* renamed from: L0 */
    public ExoPlaybackException f17034L0;

    /* renamed from: M0 */
    public DecoderCounters f17035M0;

    /* renamed from: O */
    public boolean f17037O;

    /* renamed from: P0 */
    public int f17040P0;

    /* renamed from: S */
    public MediaCodecAdapter f17043S;

    /* renamed from: T */
    public Format f17044T;

    /* renamed from: U */
    public MediaFormat f17045U;

    /* renamed from: V */
    public boolean f17046V;

    /* renamed from: X */
    public ArrayDeque<MediaCodecInfo> f17048X;

    /* renamed from: Y */
    public C4287a f17049Y;

    /* renamed from: Z */
    public MediaCodecInfo f17050Z;

    /* renamed from: b0 */
    public boolean f17052b0;

    /* renamed from: c0 */
    public boolean f17053c0;

    /* renamed from: d0 */
    public boolean f17054d0;

    /* renamed from: e0 */
    public boolean f17055e0;

    /* renamed from: f0 */
    public boolean f17056f0;

    /* renamed from: g0 */
    public boolean f17057g0;

    /* renamed from: h0 */
    public boolean f17058h0;

    /* renamed from: i0 */
    public boolean f17059i0;

    /* renamed from: j0 */
    public boolean f17060j0;

    /* renamed from: k0 */
    public boolean f17061k0;

    /* renamed from: l */
    public final MediaCodecAdapter.AbstractC4285b f17062l;

    /* renamed from: l0 */
    public C2Mp3TimestampTracker f17063l0;

    /* renamed from: m */
    public final MediaCodecSelector f17064m;

    /* renamed from: n */
    public final boolean f17066n;

    /* renamed from: o */
    public final float f17068o;

    /* renamed from: p0 */
    public ByteBuffer f17071p0;

    /* renamed from: q0 */
    public boolean f17073q0;

    /* renamed from: r0 */
    public boolean f17075r0;

    /* renamed from: s */
    public final BatchBuffer f17076s;

    /* renamed from: s0 */
    public boolean f17077s0;

    /* renamed from: t0 */
    public boolean f17079t0;

    /* renamed from: u0 */
    public boolean f17081u0;

    /* renamed from: v0 */
    public boolean f17083v0;

    /* renamed from: z */
    public Format f17090z;

    /* renamed from: z0 */
    public boolean f17091z0;

    /* renamed from: p */
    public final DecoderInputBuffer f17070p = new DecoderInputBuffer(0);

    /* renamed from: q */
    public final DecoderInputBuffer f17072q = new DecoderInputBuffer(0);

    /* renamed from: r */
    public final DecoderInputBuffer f17074r = new DecoderInputBuffer(2);

    /* renamed from: t */
    public final TimedValueQueue<Format> f17078t = new TimedValueQueue<>();

    /* renamed from: u */
    public final ArrayList<Long> f17080u = new ArrayList<>();

    /* renamed from: v */
    public final MediaCodec.BufferInfo f17082v = new MediaCodec.BufferInfo();

    /* renamed from: Q */
    public float f17041Q = 1.0f;

    /* renamed from: R */
    public float f17042R = 1.0f;

    /* renamed from: P */
    public long f17039P = -9223372036854775807L;

    /* renamed from: w */
    public final long[] f17084w = new long[10];

    /* renamed from: x */
    public final long[] f17086x = new long[10];

    /* renamed from: y */
    public final long[] f17088y = new long[10];

    /* renamed from: N0 */
    public long f17036N0 = -9223372036854775807L;

    /* renamed from: O0 */
    public long f17038O0 = -9223372036854775807L;

    /* renamed from: W */
    public float f17047W = -1.0f;

    /* renamed from: a0 */
    public int f17051a0 = 0;

    /* renamed from: w0 */
    public int f17085w0 = 0;

    /* renamed from: n0 */
    public int f17067n0 = -1;

    /* renamed from: o0 */
    public int f17069o0 = -1;

    /* renamed from: m0 */
    public long f17065m0 = -9223372036854775807L;

    /* renamed from: C0 */
    public long f17024C0 = -9223372036854775807L;

    /* renamed from: D0 */
    public long f17026D0 = -9223372036854775807L;

    /* renamed from: x0 */
    public int f17087x0 = 0;

    /* renamed from: y0 */
    public int f17089y0 = 0;

    public MediaCodecRenderer(int i, MediaCodecAdapter.AbstractC4285b bVar, MediaCodecSelector vVar, boolean z, float f) {
        super(i);
        this.f17062l = bVar;
        Objects.requireNonNull(vVar);
        this.f17064m = vVar;
        this.f17066n = z;
        this.f17068o = f;
        BatchBuffer pVar = new BatchBuffer();
        this.f17076s = pVar;
        pVar.m373p(0);
        pVar.f26955c.order(ByteOrder.nativeOrder());
    }

    /* renamed from: z0 */
    public static boolean m4983z0(Format y0Var) {
        Class<? extends ExoMediaCrypto> cls = y0Var.f22192O;
        return cls == null || FrameworkMediaCrypto.class.equals(cls);
    }

    /* renamed from: A0 */
    public final boolean m5007A0(Format y0Var) {
        if (!(C6958m0.f26345a < 23 || this.f17043S == null || this.f17089y0 == 3 || this.f21881e == 0)) {
            float f = this.f17042R;
            Format[] y0VarArr = this.f21883g;
            Objects.requireNonNull(y0VarArr);
            float V = mo149V(f, y0Var, y0VarArr);
            float f2 = this.f17047W;
            if (f2 == V) {
                return true;
            }
            if (V == -1.0f) {
                m5002N();
                return false;
            } else if (f2 == -1.0f && V <= this.f17068o) {
                return true;
            } else {
                Bundle bundle = new Bundle();
                bundle.putFloat("operating-rate", V);
                this.f17043S.mo4956j(bundle);
                this.f17047W = V;
            }
        }
        return true;
    }

    @Override // tencent.p679v4.BaseRenderer
    /* renamed from: B */
    public void mo176B() {
        this.f17090z = null;
        this.f17036N0 = -9223372036854775807L;
        this.f17038O0 = -9223372036854775807L;
        this.f17040P0 = 0;
        m4997S();
    }

    /* renamed from: B0 */
    public final void m5006B0() {
        try {
            this.f17025D.setMediaDrmSession(m4995X(this.f17023C).f5748b);
            m4986t0(this.f17023C);
            this.f17087x0 = 0;
            this.f17089y0 = 0;
        } catch (MediaCryptoException e) {
            throw m2800z(e, this.f17090z, false);
        }
    }

    /* renamed from: C0 */
    public final void m5005C0(long j) {
        boolean z;
        Format f;
        Format e = this.f17078t.m660e(j);
        if (e == null && this.f17046V) {
            TimedValueQueue<Format> k0Var = this.f17078t;
            synchronized (k0Var) {
                f = k0Var.f26336d == 0 ? null : k0Var.m659f();
            }
            e = f;
        }
        if (e != null) {
            this.f17019A = e;
            z = true;
        } else {
            z = false;
        }
        if (z || (this.f17046V && this.f17019A != null)) {
            mo139h0(this.f17019A, this.f17045U);
            this.f17046V = false;
        }
    }

    @Override // tencent.p679v4.BaseRenderer
    /* renamed from: D */
    public void mo174D(long j, boolean z) {
        int i;
        this.f17027E0 = false;
        this.f17028F0 = false;
        this.f17030H0 = false;
        if (this.f17077s0) {
            this.f17076s.mo375n();
            this.f17074r.mo375n();
            this.f17079t0 = false;
        } else if (m4997S()) {
            m4993b0();
        }
        TimedValueQueue<Format> k0Var = this.f17078t;
        synchronized (k0Var) {
            i = k0Var.f26336d;
        }
        if (i > 0) {
            this.f17029G0 = true;
        }
        this.f17078t.m663b();
        int i2 = this.f17040P0;
        if (i2 != 0) {
            this.f17038O0 = this.f17086x[i2 - 1];
            this.f17036N0 = this.f17084w[i2 - 1];
            this.f17040P0 = 0;
        }
    }

    @Override // tencent.p679v4.BaseRenderer
    /* renamed from: H */
    public void mo2803H(Format[] y0VarArr, long j, long j2) {
        boolean z = true;
        if (this.f17038O0 == -9223372036854775807L) {
            if (this.f17036N0 != -9223372036854775807L) {
                z = false;
            }
            C5817h0.m2426r(z);
            this.f17036N0 = j;
            this.f17038O0 = j2;
            return;
        }
        int i = this.f17040P0;
        long[] jArr = this.f17086x;
        if (i == jArr.length) {
            long j3 = jArr[i - 1];
            StringBuilder sb = new StringBuilder(65);
            sb.append("Too many stream changes, so dropping offset: ");
            sb.append(j3);
            Log.w("MediaCodecRenderer", sb.toString());
        } else {
            this.f17040P0 = i + 1;
        }
        long[] jArr2 = this.f17084w;
        int i2 = this.f17040P0;
        jArr2[i2 - 1] = j;
        this.f17086x[i2 - 1] = j2;
        this.f17088y[i2 - 1] = this.f17024C0;
    }

    /* renamed from: J */
    public final boolean m5004J(long j, long j2) {
        C5817h0.m2426r(!this.f17028F0);
        boolean z = false;
        if (this.f17076s.m5017t()) {
            BatchBuffer pVar = this.f17076s;
            if (!mo134m0(j, j2, null, pVar.f26955c, this.f17069o0, 0, pVar.f17001j, pVar.f26957e, pVar.m378k(), this.f17076s.m377l(), this.f17019A)) {
                return false;
            }
            mo138i0(this.f17076s.f17000i);
            this.f17076s.mo375n();
            z = false;
        }
        if (this.f17027E0) {
            this.f17028F0 = true;
            return z;
        }
        if (this.f17079t0) {
            C5817h0.m2426r(this.f17076s.m5018s(this.f17074r));
            this.f17079t0 = z;
        }
        if (this.f17081u0) {
            if (this.f17076s.m5017t()) {
                return true;
            }
            m5003M();
            this.f17081u0 = z;
            m4993b0();
            if (!this.f17077s0) {
                return z;
            }
        }
        C5817h0.m2426r(!this.f17027E0);
        FormatHolder A = m2804A();
        this.f17074r.mo375n();
        while (true) {
            this.f17074r.mo375n();
            DecoderInputBuffer fVar = this.f17074r;
            int i = z ? 1 : 0;
            int i2 = z ? 1 : 0;
            int I = m2802I(A, fVar, i);
            if (I != -5) {
                if (I == -4) {
                    if (!this.f17074r.m377l()) {
                        if (this.f17029G0) {
                            Format y0Var = this.f17090z;
                            Objects.requireNonNull(y0Var);
                            this.f17019A = y0Var;
                            mo139h0(y0Var, null);
                            this.f17029G0 = z;
                        }
                        this.f17074r.m372q();
                        if (!this.f17076s.m5018s(this.f17074r)) {
                            this.f17079t0 = true;
                            break;
                        }
                    } else {
                        this.f17027E0 = true;
                        break;
                    }
                } else if (I != -3) {
                    throw new IllegalStateException();
                }
            } else {
                mo140g0(A);
                break;
            }
        }
        if (this.f17076s.m5017t()) {
            this.f17076s.m372q();
        }
        if (this.f17076s.m5017t() || this.f17027E0 || this.f17081u0) {
            return true;
        }
        boolean z2 = z ? 1 : 0;
        Object[] objArr = z ? 1 : 0;
        return z2;
    }

    /* renamed from: K */
    public abstract DecoderReuseEvaluation mo163K(MediaCodecInfo tVar, Format y0Var, Format y0Var2);

    /* renamed from: L */
    public MediaCodecDecoderException mo161L(Throwable th, MediaCodecInfo tVar) {
        return new MediaCodecDecoderException(th, tVar);
    }

    /* renamed from: M */
    public final void m5003M() {
        this.f17081u0 = false;
        this.f17076s.mo375n();
        this.f17074r.mo375n();
        this.f17079t0 = false;
        this.f17077s0 = false;
    }

    /* renamed from: N */
    public final void m5002N() {
        if (this.f17091z0) {
            this.f17087x0 = 1;
            this.f17089y0 = 3;
            return;
        }
        m4989o0();
        m4993b0();
    }

    @TargetApi(23)
    /* renamed from: O */
    public final boolean m5001O() {
        if (this.f17091z0) {
            this.f17087x0 = 1;
            if (this.f17053c0 || this.f17055e0) {
                this.f17089y0 = 3;
                return false;
            }
            this.f17089y0 = 2;
        } else {
            m5006B0();
        }
        return true;
    }

    /* renamed from: P */
    public final boolean m5000P(long j, long j2) {
        boolean z;
        boolean z2;
        boolean z3;
        MediaCodecAdapter rVar;
        ByteBuffer byteBuffer;
        int i;
        MediaCodec.BufferInfo bufferInfo;
        int i2;
        boolean z4;
        if (!(this.f17069o0 >= 0)) {
            if (!this.f17056f0 || !this.f17020A0) {
                i2 = this.f17043S.mo4965a(this.f17082v);
            } else {
                try {
                    i2 = this.f17043S.mo4965a(this.f17082v);
                } catch (IllegalStateException unused) {
                    m4991l0();
                    if (this.f17028F0) {
                        m4989o0();
                    }
                    return false;
                }
            }
            if (i2 < 0) {
                if (i2 == -2) {
                    this.f17022B0 = true;
                    MediaFormat f = this.f17043S.mo4960f();
                    if (this.f17051a0 != 0 && f.getInteger("width") == 32 && f.getInteger("height") == 32) {
                        this.f17060j0 = true;
                    } else {
                        if (this.f17058h0) {
                            f.setInteger("channel-count", 1);
                        }
                        this.f17045U = f;
                        this.f17046V = true;
                    }
                    return true;
                }
                if (this.f17061k0 && (this.f17027E0 || this.f17087x0 == 2)) {
                    m4991l0();
                }
                return false;
            } else if (this.f17060j0) {
                this.f17060j0 = false;
                this.f17043S.mo4963c(i2, false);
                return true;
            } else {
                MediaCodec.BufferInfo bufferInfo2 = this.f17082v;
                if (bufferInfo2.size != 0 || (bufferInfo2.flags & 4) == 0) {
                    this.f17069o0 = i2;
                    ByteBuffer k = this.f17043S.mo4955k(i2);
                    this.f17071p0 = k;
                    if (k != null) {
                        k.position(this.f17082v.offset);
                        ByteBuffer byteBuffer2 = this.f17071p0;
                        MediaCodec.BufferInfo bufferInfo3 = this.f17082v;
                        byteBuffer2.limit(bufferInfo3.offset + bufferInfo3.size);
                    }
                    if (this.f17057g0) {
                        MediaCodec.BufferInfo bufferInfo4 = this.f17082v;
                        if (bufferInfo4.presentationTimeUs == 0 && (bufferInfo4.flags & 4) != 0) {
                            long j3 = this.f17024C0;
                            if (j3 != -9223372036854775807L) {
                                bufferInfo4.presentationTimeUs = j3;
                            }
                        }
                    }
                    long j4 = this.f17082v.presentationTimeUs;
                    int size = this.f17080u.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size) {
                            z4 = false;
                            break;
                        } else if (this.f17080u.get(i3).longValue() == j4) {
                            this.f17080u.remove(i3);
                            z4 = true;
                            break;
                        } else {
                            i3++;
                        }
                    }
                    this.f17073q0 = z4;
                    long j5 = this.f17026D0;
                    long j6 = this.f17082v.presentationTimeUs;
                    this.f17075r0 = j5 == j6;
                    m5005C0(j6);
                } else {
                    m4991l0();
                    return false;
                }
            }
        }
        if (!this.f17056f0 || !this.f17020A0) {
            z = false;
            z2 = true;
            MediaCodecAdapter rVar2 = this.f17043S;
            ByteBuffer byteBuffer3 = this.f17071p0;
            int i4 = this.f17069o0;
            MediaCodec.BufferInfo bufferInfo5 = this.f17082v;
            z3 = mo134m0(j, j2, rVar2, byteBuffer3, i4, bufferInfo5.flags, 1, bufferInfo5.presentationTimeUs, this.f17073q0, this.f17075r0, this.f17019A);
        } else {
            try {
                rVar = this.f17043S;
                byteBuffer = this.f17071p0;
                i = this.f17069o0;
                bufferInfo = this.f17082v;
                z = false;
                z2 = true;
            } catch (IllegalStateException unused2) {
                z = false;
            }
            try {
                z3 = mo134m0(j, j2, rVar, byteBuffer, i, bufferInfo.flags, 1, bufferInfo.presentationTimeUs, this.f17073q0, this.f17075r0, this.f17019A);
            } catch (IllegalStateException unused3) {
                m4991l0();
                if (this.f17028F0) {
                    m4989o0();
                }
                return z;
            }
        }
        if (z3) {
            mo138i0(this.f17082v.presentationTimeUs);
            boolean z5 = (this.f17082v.flags & 4) != 0 ? z2 : z;
            this.f17069o0 = -1;
            this.f17071p0 = null;
            if (!z5) {
                return z2;
            }
            m4991l0();
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* renamed from: Q */
    public final boolean m4999Q() {
        MediaCodecAdapter rVar = this.f17043S;
        boolean z = 0;
        if (rVar == null || this.f17087x0 == 2 || this.f17027E0) {
            return false;
        }
        if (this.f17067n0 < 0) {
            int m = rVar.mo4953m();
            this.f17067n0 = m;
            if (m < 0) {
                return false;
            }
            this.f17072q.f26955c = this.f17043S.mo4959g(m);
            this.f17072q.mo375n();
        }
        if (this.f17087x0 == 1) {
            if (!this.f17061k0) {
                this.f17020A0 = true;
                this.f17043S.mo4957i(this.f17067n0, 0, 0, 0L, 4);
                m4987s0();
            }
            this.f17087x0 = 2;
            return false;
        } else if (this.f17059i0) {
            this.f17059i0 = false;
            ByteBuffer byteBuffer = this.f17072q.f26955c;
            byte[] bArr = f17018Q0;
            byteBuffer.put(bArr);
            this.f17043S.mo4957i(this.f17067n0, 0, bArr.length, 0L, 0);
            m4987s0();
            this.f17091z0 = true;
            return true;
        } else {
            if (this.f17085w0 == 1) {
                for (int i = 0; i < this.f17044T.f22207n.size(); i++) {
                    this.f17072q.f26955c.put(this.f17044T.f22207n.get(i));
                }
                this.f17085w0 = 2;
            }
            int position = this.f17072q.f26955c.position();
            FormatHolder A = m2804A();
            try {
                int I = m2802I(A, this.f17072q, 0);
                if (mo2744i()) {
                    this.f17026D0 = this.f17024C0;
                }
                if (I == -3) {
                    return false;
                }
                if (I == -5) {
                    if (this.f17085w0 == 2) {
                        this.f17072q.mo375n();
                        this.f17085w0 = 1;
                    }
                    mo140g0(A);
                    return true;
                } else if (this.f17072q.m377l()) {
                    if (this.f17085w0 == 2) {
                        this.f17072q.mo375n();
                        this.f17085w0 = 1;
                    }
                    this.f17027E0 = true;
                    if (!this.f17091z0) {
                        m4991l0();
                        return false;
                    }
                    try {
                        if (!this.f17061k0) {
                            this.f17020A0 = true;
                            this.f17043S.mo4957i(this.f17067n0, 0, 0, 0L, 4);
                            m4987s0();
                        }
                        return false;
                    } catch (MediaCodec.CryptoException e) {
                        throw m2800z(e, this.f17090z, false);
                    }
                } else if (this.f17091z0 || this.f17072q.m376m()) {
                    boolean r = this.f17072q.m371r();
                    if (r) {
                        CryptoInfo bVar = this.f17072q.f26954b;
                        Objects.requireNonNull(bVar);
                        if (position != 0) {
                            if (bVar.f26934d == null) {
                                int[] iArr = new int[1];
                                bVar.f26934d = iArr;
                                bVar.f26939i.numBytesOfClearData = iArr;
                            }
                            int[] iArr2 = bVar.f26934d;
                            iArr2[0] = iArr2[0] + position;
                        }
                    }
                    if (this.f17052b0 && !r) {
                        ByteBuffer byteBuffer2 = this.f17072q.f26955c;
                        byte[] bArr2 = NalUnitUtil.f26397a;
                        int position2 = byteBuffer2.position();
                        int i2 = 0;
                        int i3 = 0;
                        while (true) {
                            int i4 = i2 + 1;
                            if (i4 >= position2) {
                                byteBuffer2.clear();
                                break;
                            }
                            int i5 = byteBuffer2.get(i2) & 255;
                            if (i3 == 3) {
                                if (i5 == 1 && (byteBuffer2.get(i4) & 31) == 7) {
                                    ByteBuffer duplicate = byteBuffer2.duplicate();
                                    duplicate.position(i2 - 3);
                                    duplicate.limit(position2);
                                    byteBuffer2.position(0);
                                    byteBuffer2.put(duplicate);
                                    break;
                                }
                            } else if (i5 == 0) {
                                i3++;
                            }
                            if (i5 != 0) {
                                i3 = 0;
                            }
                            i2 = i4;
                        }
                        if (this.f17072q.f26955c.position() == 0) {
                            return true;
                        }
                        this.f17052b0 = false;
                    }
                    DecoderInputBuffer fVar = this.f17072q;
                    long j = fVar.f26957e;
                    C2Mp3TimestampTracker qVar = this.f17063l0;
                    if (qVar != null) {
                        Format y0Var = this.f17090z;
                        if (!qVar.f17005c) {
                            ByteBuffer byteBuffer3 = fVar.f26955c;
                            Objects.requireNonNull(byteBuffer3);
                            int i6 = 0;
                            for (int i7 = 0; i7 < 4; i7++) {
                                i6 = (i6 << 8) | (byteBuffer3.get(i7) & 255);
                            }
                            int d = MpegAudioUtil.m1449d(i6);
                            if (d == -1) {
                                qVar.f17005c = true;
                                Log.w("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
                                j = fVar.f26957e;
                            } else {
                                long j2 = qVar.f17003a;
                                if (j2 == 0) {
                                    long j3 = fVar.f26957e;
                                    qVar.f17004b = j3;
                                    qVar.f17003a = d - 529;
                                    j = j3;
                                } else {
                                    qVar.f17003a = j2 + d;
                                    j = qVar.f17004b + ((1000000 * j2) / y0Var.f22219z);
                                }
                            }
                        }
                    }
                    long j4 = j;
                    if (this.f17072q.m378k()) {
                        this.f17080u.add(Long.valueOf(j4));
                    }
                    if (this.f17029G0) {
                        this.f17078t.m664a(j4, this.f17090z);
                        this.f17029G0 = false;
                    }
                    if (this.f17063l0 != null) {
                        this.f17024C0 = Math.max(this.f17024C0, this.f17072q.f26957e);
                    } else {
                        this.f17024C0 = Math.max(this.f17024C0, j4);
                    }
                    this.f17072q.m372q();
                    if (this.f17072q.m379j()) {
                        mo146Z(this.f17072q);
                    }
                    mo136k0(this.f17072q);
                    try {
                        if (r) {
                            this.f17043S.mo4962d(this.f17067n0, 0, this.f17072q.f26954b, j4, 0);
                        } else {
                            this.f17043S.mo4957i(this.f17067n0, 0, this.f17072q.f26955c.limit(), j4, 0);
                        }
                        m4987s0();
                        this.f17091z0 = true;
                        this.f17085w0 = 0;
                        DecoderCounters dVar = this.f17035M0;
                        z = dVar.f26945c + 1;
                        dVar.f26945c = z;
                        return true;
                    } catch (MediaCodec.CryptoException e2) {
                        throw m2800z(e2, this.f17090z, z);
                    }
                } else {
                    this.f17072q.mo375n();
                    if (this.f17085w0 == 2) {
                        this.f17085w0 = 1;
                    }
                    return true;
                }
            } catch (DecoderInputBuffer.C7126a e3) {
                mo145d0(e3);
                throw m2800z(mo161L(e3, this.f17050Z), this.f17090z, false);
            }
        }
    }

    /* renamed from: R */
    public final void m4998R() {
        try {
            this.f17043S.flush();
        } finally {
            mo133q0();
        }
    }

    /* renamed from: S */
    public boolean m4997S() {
        if (this.f17043S == null) {
            return false;
        }
        if (this.f17089y0 == 3 || this.f17053c0 || ((this.f17054d0 && !this.f17022B0) || (this.f17055e0 && this.f17020A0))) {
            m4989o0();
            return true;
        }
        m4998R();
        return false;
    }

    /* renamed from: T */
    public final List<MediaCodecInfo> m4996T(boolean z) {
        List<MediaCodecInfo> W = mo148W(this.f17064m, this.f17090z, z);
        if (W.isEmpty() && z) {
            W = mo148W(this.f17064m, this.f17090z, false);
            if (!W.isEmpty()) {
                String str = this.f17090z.f22205l;
                String valueOf = String.valueOf(W);
                StringBuilder R = outline.m3648R(valueOf.length() + outline.m3657I(str, 99), "Drm session requires secure decoder for ", str, ", but no secure decoder available. Trying to proceed with ", valueOf);
                R.append(".");
                Log.w("MediaCodecRenderer", R.toString());
            }
        }
        return W;
    }

    /* renamed from: U */
    public boolean mo151U() {
        return false;
    }

    /* renamed from: V */
    public abstract float mo149V(float f, Format y0Var, Format[] y0VarArr);

    /* renamed from: W */
    public abstract List<MediaCodecInfo> mo148W(MediaCodecSelector vVar, Format y0Var, boolean z);

    /* renamed from: X */
    public final FrameworkMediaCrypto m4995X(DrmSession vVar) {
        ExoMediaCrypto e = vVar.mo9760e();
        if (e == null || (e instanceof FrameworkMediaCrypto)) {
            return (FrameworkMediaCrypto) e;
        }
        String valueOf = String.valueOf(e);
        StringBuilder sb = new StringBuilder(valueOf.length() + 42);
        sb.append("Expecting FrameworkMediaCrypto but found: ");
        sb.append(valueOf);
        throw m2800z(new IllegalArgumentException(sb.toString()), this.f17090z, false);
    }

    /* renamed from: Y */
    public abstract MediaCodecAdapter.C4284a mo147Y(MediaCodecInfo tVar, Format y0Var, MediaCrypto mediaCrypto, float f);

    /* renamed from: Z */
    public void mo146Z(DecoderInputBuffer fVar) {
    }

    @Override // tencent.p679v4.Renderer
    /* renamed from: a */
    public boolean mo1457a() {
        return this.f17028F0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x0161, code lost:
        if ("stvm8".equals(r4) == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0171, code lost:
        if ("OMX.amlogic.avc.decoder.awesome.secure".equals(r1) == false) goto L91;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0102 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x017a  */
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4994a0(tencent.p494p5.MediaCodecInfo r17, android.media.MediaCrypto r18) {
        /*
            Method dump skipped, instructions count: 619
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p494p5.MediaCodecRenderer.m4994a0(tencent.p5.t, android.media.MediaCrypto):void");
    }

    /* renamed from: b0 */
    public final void m4993b0() {
        Format y0Var;
        if (this.f17043S == null && !this.f17077s0 && (y0Var = this.f17090z) != null) {
            if (this.f17023C != null || !mo1454x0(y0Var)) {
                m4986t0(this.f17023C);
                String str = this.f17090z.f22205l;
                DrmSession vVar = this.f17021B;
                if (vVar != null) {
                    if (this.f17025D == null) {
                        FrameworkMediaCrypto X = m4995X(vVar);
                        if (X != null) {
                            try {
                                MediaCrypto mediaCrypto = new MediaCrypto(X.f5747a, X.f5748b);
                                this.f17025D = mediaCrypto;
                                this.f17037O = !X.f5749c && mediaCrypto.requiresSecureDecoderComponent(str);
                            } catch (MediaCryptoException e) {
                                throw m2800z(e, this.f17090z, false);
                            }
                        } else if (this.f17021B.mo9759f() == null) {
                            return;
                        }
                    }
                    if (FrameworkMediaCrypto.f5746d) {
                        int state = this.f17021B.getState();
                        if (state == 1) {
                            throw m2801y(this.f17021B.mo9759f(), this.f17090z);
                        } else if (state != 4) {
                            return;
                        }
                    }
                }
                try {
                    m4992c0(this.f17025D, this.f17037O);
                } catch (C4287a e2) {
                    throw m2800z(e2, this.f17090z, false);
                }
            } else {
                Format y0Var2 = this.f17090z;
                m5003M();
                String str2 = y0Var2.f22205l;
                if ("audio/mp4a-latm".equals(str2) || "audio/mpeg".equals(str2) || "audio/opus".equals(str2)) {
                    BatchBuffer pVar = this.f17076s;
                    Objects.requireNonNull(pVar);
                    C5817h0.m2460f(true);
                    pVar.f17002k = 32;
                } else {
                    BatchBuffer pVar2 = this.f17076s;
                    Objects.requireNonNull(pVar2);
                    C5817h0.m2460f(true);
                    pVar2.f17002k = 1;
                }
                this.f17077s0 = true;
            }
        }
    }

    @Override // tencent.p679v4.RendererCapabilities
    /* renamed from: c */
    public final int mo2716c(Format y0Var) {
        try {
            return mo130y0(this.f17064m, y0Var);
        } catch (MediaCodecUtil.C4290c e) {
            throw m2801y(e, y0Var);
        }
    }

    /* renamed from: c0 */
    public final void m4992c0(MediaCrypto mediaCrypto, boolean z) {
        if (this.f17048X == null) {
            try {
                List<MediaCodecInfo> T = m4996T(z);
                ArrayDeque<MediaCodecInfo> arrayDeque = new ArrayDeque<>();
                this.f17048X = arrayDeque;
                if (this.f17066n) {
                    arrayDeque.addAll(T);
                } else if (!T.isEmpty()) {
                    this.f17048X.add(T.get(0));
                }
                this.f17049Y = null;
            } catch (MediaCodecUtil.C4290c e) {
                throw new C4287a(this.f17090z, e, z, -49998);
            }
        }
        if (!this.f17048X.isEmpty()) {
            while (this.f17043S == null) {
                MediaCodecInfo peekFirst = this.f17048X.peekFirst();
                if (mo132w0(peekFirst)) {
                    try {
                        m4994a0(peekFirst, mediaCrypto);
                    } catch (Exception e2) {
                        String valueOf = String.valueOf(peekFirst);
                        StringBuilder sb = new StringBuilder(valueOf.length() + 30);
                        sb.append("Failed to initialize decoder: ");
                        sb.append(valueOf);
                        tencent.p774y6.Log.m583d("MediaCodecRenderer", sb.toString(), e2);
                        this.f17048X.removeFirst();
                        Format y0Var = this.f17090z;
                        String str = peekFirst.f17011a;
                        String valueOf2 = String.valueOf(y0Var);
                        StringBuilder sb2 = new StringBuilder(valueOf2.length() + String.valueOf(str).length() + 23);
                        sb2.append("Decoder init failed: ");
                        sb2.append(str);
                        sb2.append(", ");
                        sb2.append(valueOf2);
                        C4287a aVar = new C4287a(sb2.toString(), e2, y0Var.f22205l, z, peekFirst, (C6958m0.f26345a < 21 || !(e2 instanceof MediaCodec.CodecException)) ? null : ((MediaCodec.CodecException) e2).getDiagnosticInfo(), null);
                        C4287a aVar2 = this.f17049Y;
                        if (aVar2 == null) {
                            this.f17049Y = aVar;
                        } else {
                            this.f17049Y = new C4287a(aVar2.getMessage(), aVar2.getCause(), aVar2.mimeType, aVar2.secureDecoderRequired, aVar2.codecInfo, aVar2.diagnosticInfo, aVar);
                        }
                        if (this.f17048X.isEmpty()) {
                            throw this.f17049Y;
                        }
                    }
                } else {
                    return;
                }
            }
            this.f17048X = null;
            return;
        }
        throw new C4287a(this.f17090z, null, z, -49999);
    }

    /* renamed from: d0 */
    public abstract void mo145d0(Exception exc);

    /* renamed from: e0 */
    public abstract void mo144e0(String str, long j, long j2);

    /* renamed from: f0 */
    public abstract void mo142f0(String str);

    @Override // tencent.p679v4.Renderer
    /* renamed from: g */
    public boolean mo141g() {
        boolean z;
        if (this.f17090z != null) {
            if (mo2744i()) {
                z = this.f21886j;
            } else {
                SampleStream l0Var = this.f21882f;
                Objects.requireNonNull(l0Var);
                z = l0Var.mo233g();
            }
            if (z) {
                return true;
            }
            if (this.f17069o0 >= 0) {
                return true;
            }
            if (this.f17065m0 != -9223372036854775807L && SystemClock.elapsedRealtime() < this.f17065m0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x007f, code lost:
        if (r5 == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
        if (m5001O() == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00fd, code lost:
        if (m5001O() == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0110, code lost:
        if (m5001O() == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0128, code lost:
        if (r0 == false) goto L96;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0133  */
    /* renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public tencent.p803z4.DecoderReuseEvaluation mo140g0(tencent.p679v4.FormatHolder r12) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p494p5.MediaCodecRenderer.mo140g0(tencent.v4.z0):tencent.z4.g");
    }

    /* renamed from: h0 */
    public abstract void mo139h0(Format y0Var, MediaFormat mediaFormat);

    /* renamed from: i0 */
    public void mo138i0(long j) {
        while (true) {
            int i = this.f17040P0;
            if (i != 0 && j >= this.f17088y[0]) {
                long[] jArr = this.f17084w;
                this.f17036N0 = jArr[0];
                this.f17038O0 = this.f17086x[0];
                int i2 = i - 1;
                this.f17040P0 = i2;
                System.arraycopy(jArr, 1, jArr, 0, i2);
                long[] jArr2 = this.f17086x;
                System.arraycopy(jArr2, 1, jArr2, 0, this.f17040P0);
                long[] jArr3 = this.f17088y;
                System.arraycopy(jArr3, 1, jArr3, 0, this.f17040P0);
                mo137j0();
            } else {
                return;
            }
        }
    }

    /* renamed from: j0 */
    public abstract void mo137j0();

    @Override // tencent.p679v4.BaseRenderer, tencent.p679v4.RendererCapabilities
    /* renamed from: k */
    public final int mo2715k() {
        return 8;
    }

    /* renamed from: k0 */
    public abstract void mo136k0(DecoderInputBuffer fVar);

    /* JADX WARN: Removed duplicated region for block: B:55:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cd  */
    @Override // tencent.p679v4.Renderer
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo2742l(long r6, long r8) {
        /*
            r5 = this;
            boolean r0 = r5.f17030H0
            r1 = 0
            if (r0 == 0) goto La
            r5.f17030H0 = r1
            r5.m4991l0()
        La:
            tencent.v4.r0 r0 = r5.f17034L0
            if (r0 != 0) goto Lce
            r0 = 1
            boolean r2 = r5.f17028F0     // Catch: java.lang.IllegalStateException -> L80
            if (r2 == 0) goto L17
            r5.mo1456p0()     // Catch: java.lang.IllegalStateException -> L80
            return
        L17:
            tencent.v4.y0 r2 = r5.f17090z     // Catch: java.lang.IllegalStateException -> L80
            if (r2 != 0) goto L23
            r2 = 2
            boolean r2 = r5.m4990n0(r2)     // Catch: java.lang.IllegalStateException -> L80
            if (r2 != 0) goto L23
            return
        L23:
            r5.m4993b0()     // Catch: java.lang.IllegalStateException -> L80
            boolean r2 = r5.f17077s0     // Catch: java.lang.IllegalStateException -> L80
            if (r2 == 0) goto L3a
            java.lang.String r2 = "bypassRender"
            tencent.p681v6.C5817h0.m2466d(r2)     // Catch: java.lang.IllegalStateException -> L80
        L2f:
            boolean r2 = r5.m5004J(r6, r8)     // Catch: java.lang.IllegalStateException -> L80
            if (r2 == 0) goto L36
            goto L2f
        L36:
            tencent.p681v6.C5817h0.m2519E()     // Catch: java.lang.IllegalStateException -> L80
            goto L7b
        L3a:
            tencent.p5.r r2 = r5.f17043S     // Catch: java.lang.IllegalStateException -> L80
            if (r2 == 0) goto L65
            long r2 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.IllegalStateException -> L80
            java.lang.String r4 = "drainAndFeed"
            tencent.p681v6.C5817h0.m2466d(r4)     // Catch: java.lang.IllegalStateException -> L80
        L47:
            boolean r4 = r5.m5000P(r6, r8)     // Catch: java.lang.IllegalStateException -> L80
            if (r4 == 0) goto L54
            boolean r4 = r5.m4984v0(r2)     // Catch: java.lang.IllegalStateException -> L80
            if (r4 == 0) goto L54
            goto L47
        L54:
            boolean r6 = r5.m4999Q()     // Catch: java.lang.IllegalStateException -> L80
            if (r6 == 0) goto L61
            boolean r6 = r5.m4984v0(r2)     // Catch: java.lang.IllegalStateException -> L80
            if (r6 == 0) goto L61
            goto L54
        L61:
            tencent.p681v6.C5817h0.m2519E()     // Catch: java.lang.IllegalStateException -> L80
            goto L7b
        L65:
            tencent.z4.d r8 = r5.f17035M0     // Catch: java.lang.IllegalStateException -> L80
            int r9 = r8.f26946d     // Catch: java.lang.IllegalStateException -> L80
            tencent.z5.l0 r2 = r5.f21882f     // Catch: java.lang.IllegalStateException -> L80
            java.util.Objects.requireNonNull(r2)     // Catch: java.lang.IllegalStateException -> L80
            long r3 = r5.f21884h     // Catch: java.lang.IllegalStateException -> L80
            long r6 = r6 - r3
            int r6 = r2.mo231q(r6)     // Catch: java.lang.IllegalStateException -> L80
            int r9 = r9 + r6
            r8.f26946d = r9     // Catch: java.lang.IllegalStateException -> L80
            r5.m4990n0(r0)     // Catch: java.lang.IllegalStateException -> L80
        L7b:
            tencent.z4.d r6 = r5.f17035M0     // Catch: java.lang.IllegalStateException -> L80
            monitor-enter(r6)     // Catch: java.lang.IllegalStateException -> L80
            monitor-exit(r6)     // Catch: java.lang.IllegalStateException -> L80
            return
        L80:
            r6 = move-exception
            int r7 = tencent.p774y6.C6958m0.f26345a
            r8 = 21
            if (r7 < r8) goto L8c
            boolean r9 = r6 instanceof android.media.MediaCodec.CodecException
            if (r9 == 0) goto L8c
            goto La1
        L8c:
            java.lang.StackTraceElement[] r9 = r6.getStackTrace()
            int r2 = r9.length
            if (r2 <= 0) goto La3
            r9 = r9[r1]
            java.lang.String r9 = r9.getClassName()
            java.lang.String r2 = "android.media.MediaCodec"
            boolean r9 = r9.equals(r2)
            if (r9 == 0) goto La3
        La1:
            r9 = r0
            goto La4
        La3:
            r9 = r1
        La4:
            if (r9 == 0) goto Lcd
            r5.mo145d0(r6)
            if (r7 < r8) goto Lbb
            boolean r7 = r6 instanceof android.media.MediaCodec.CodecException
            if (r7 == 0) goto Lb7
            r7 = r6
            android.media.MediaCodec$CodecException r7 = (android.media.MediaCodec.CodecException) r7
            boolean r7 = r7.isRecoverable()
            goto Lb8
        Lb7:
            r7 = r1
        Lb8:
            if (r7 == 0) goto Lbb
            r1 = r0
        Lbb:
            if (r1 == 0) goto Lc0
            r5.m4989o0()
        Lc0:
            tencent.p5.t r7 = r5.f17050Z
            tencent.p5.s r6 = r5.mo161L(r6, r7)
            tencent.v4.y0 r7 = r5.f17090z
            tencent.v4.r0 r6 = r5.m2800z(r6, r7, r1)
            throw r6
        Lcd:
            throw r6
        Lce:
            r6 = 0
            r5.f17034L0 = r6
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p494p5.MediaCodecRenderer.mo2742l(long, long):void");
    }

    @TargetApi(23)
    /* renamed from: l0 */
    public final void m4991l0() {
        int i = this.f17089y0;
        if (i == 1) {
            m4998R();
        } else if (i == 2) {
            m4998R();
            m5006B0();
        } else if (i != 3) {
            this.f17028F0 = true;
            mo1456p0();
        } else {
            m4989o0();
            m4993b0();
        }
    }

    /* renamed from: m0 */
    public abstract boolean mo134m0(long j, long j2, MediaCodecAdapter rVar, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, Format y0Var);

    /* renamed from: n0 */
    public final boolean m4990n0(int i) {
        FormatHolder A = m2804A();
        this.f17070p.mo375n();
        int I = m2802I(A, this.f17070p, i | 4);
        if (I == -5) {
            mo140g0(A);
            return true;
        } else if (I != -4 || !this.f17070p.m377l()) {
            return false;
        } else {
            this.f17027E0 = true;
            m4991l0();
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.media.MediaCrypto, tencent.b5.v] */
    /* renamed from: o0 */
    public void m4989o0() {
        try {
            MediaCodecAdapter rVar = this.f17043S;
            if (rVar != null) {
                rVar.release();
                this.f17035M0.f26944b++;
                mo142f0(this.f17050Z.f17011a);
            }
            this.f17043S = null;
            try {
                MediaCrypto mediaCrypto = this.f17025D;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.f17043S = null;
            try {
                MediaCrypto mediaCrypto2 = this.f17025D;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    /* renamed from: p0 */
    public void mo1456p0() {
    }

    /* renamed from: q0 */
    public void mo133q0() {
        m4987s0();
        this.f17069o0 = -1;
        this.f17071p0 = null;
        this.f17065m0 = -9223372036854775807L;
        this.f17020A0 = false;
        this.f17091z0 = false;
        this.f17059i0 = false;
        this.f17060j0 = false;
        this.f17073q0 = false;
        this.f17075r0 = false;
        this.f17080u.clear();
        this.f17024C0 = -9223372036854775807L;
        this.f17026D0 = -9223372036854775807L;
        C2Mp3TimestampTracker qVar = this.f17063l0;
        if (qVar != null) {
            qVar.f17003a = 0L;
            qVar.f17004b = 0L;
            qVar.f17005c = false;
        }
        this.f17087x0 = 0;
        this.f17089y0 = 0;
        this.f17085w0 = this.f17083v0 ? 1 : 0;
    }

    /* renamed from: r0 */
    public void m4988r0() {
        mo133q0();
        this.f17034L0 = null;
        this.f17063l0 = null;
        this.f17048X = null;
        this.f17050Z = null;
        this.f17044T = null;
        this.f17045U = null;
        this.f17046V = false;
        this.f17022B0 = false;
        this.f17047W = -1.0f;
        this.f17051a0 = 0;
        this.f17052b0 = false;
        this.f17053c0 = false;
        this.f17054d0 = false;
        this.f17055e0 = false;
        this.f17056f0 = false;
        this.f17057g0 = false;
        this.f17058h0 = false;
        this.f17061k0 = false;
        this.f17083v0 = false;
        this.f17085w0 = 0;
        this.f17037O = false;
    }

    /* renamed from: s0 */
    public final void m4987s0() {
        this.f17067n0 = -1;
        this.f17072q.f26955c = null;
    }

    /* renamed from: t0 */
    public final void m4986t0(DrmSession vVar) {
        DrmSession vVar2 = this.f17021B;
        if (vVar2 != vVar) {
            if (vVar != null) {
                vVar.mo9763b(null);
            }
            if (vVar2 != null) {
                vVar2.mo9762c(null);
            }
        }
        this.f17021B = vVar;
    }

    /* renamed from: u0 */
    public final void m4985u0(DrmSession vVar) {
        DrmSession vVar2 = this.f17023C;
        if (vVar2 != vVar) {
            if (vVar != null) {
                vVar.mo9763b(null);
            }
            if (vVar2 != null) {
                vVar2.mo9762c(null);
            }
        }
        this.f17023C = vVar;
    }

    /* renamed from: v0 */
    public final boolean m4984v0(long j) {
        return this.f17039P == -9223372036854775807L || SystemClock.elapsedRealtime() - j < this.f17039P;
    }

    /* renamed from: w0 */
    public boolean mo132w0(MediaCodecInfo tVar) {
        return true;
    }

    @Override // tencent.p679v4.Renderer
    /* renamed from: x */
    public void mo131x(float f, float f2) {
        this.f17041Q = f;
        this.f17042R = f2;
        m5007A0(this.f17044T);
    }

    /* renamed from: x0 */
    public boolean mo1454x0(Format y0Var) {
        return false;
    }

    /* renamed from: y0 */
    public abstract int mo130y0(MediaCodecSelector vVar, Format y0Var);

    /* compiled from: MediaCodecRenderer.java */
    /* renamed from: tencent.p5.u$a */
    /* loaded from: classes.dex */
    public static class C4287a extends Exception {
        public final MediaCodecInfo codecInfo;
        public final String diagnosticInfo;
        public final C4287a fallbackDecoderInitializationException;
        public final String mimeType;
        public final boolean secureDecoderRequired;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public C4287a(tencent.p679v4.Format r12, java.lang.Throwable r13, boolean r14, int r15) {
            /*
                r11 = this;
                java.lang.String r0 = java.lang.String.valueOf(r12)
                int r1 = r0.length()
                int r1 = r1 + 36
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>(r1)
                java.lang.String r1 = "Decoder init failed: ["
                r2.append(r1)
                r2.append(r15)
                java.lang.String r1 = "], "
                r2.append(r1)
                r2.append(r0)
                java.lang.String r4 = r2.toString()
                java.lang.String r6 = r12.f22205l
                if (r15 >= 0) goto L2a
                java.lang.String r12 = "neg_"
                goto L2c
            L2a:
                java.lang.String r12 = ""
            L2c:
                int r15 = java.lang.Math.abs(r15)
                int r0 = r12.length()
                int r0 = r0 + 71
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>(r0)
                java.lang.String r0 = "com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_"
                r1.append(r0)
                r1.append(r12)
                r1.append(r15)
                java.lang.String r9 = r1.toString()
                r10 = 0
                r8 = 0
                r3 = r11
                r5 = r13
                r7 = r14
                r3.<init>(r4, r5, r6, r7, r8, r9, r10)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p494p5.MediaCodecRenderer.C4287a.<init>(tencent.v4.y0, java.lang.Throwable, boolean, int):void");
        }

        public C4287a(String str, Throwable th, String str2, boolean z, MediaCodecInfo tVar, String str3, C4287a aVar) {
            super(str, th);
            this.mimeType = str2;
            this.secureDecoderRequired = z;
            this.codecInfo = tVar;
            this.diagnosticInfo = str3;
            this.fallbackDecoderInitializationException = aVar;
        }
    }
}
