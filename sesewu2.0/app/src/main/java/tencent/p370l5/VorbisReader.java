package tencent.p370l5;

import android.util.Log;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import tencent.p120d5.C1493w;
import tencent.p120d5.C1494x;
import tencent.p120d5.VorbisBitArray;
import tencent.p120d5.VorbisUtil;
import tencent.p370l5.StreamReader;
import tencent.p583s1.outline;
import tencent.p676v1.C5708a;
import tencent.p679v4.Format;
import tencent.p679v4.ParserException;
import tencent.p681v6.C5817h0;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.l5.j */
/* loaded from: classes.dex */
public final class VorbisReader extends StreamReader {

    /* renamed from: n */
    public C3040a f13128n;

    /* renamed from: o */
    public int f13129o;

    /* renamed from: p */
    public boolean f13130p;

    /* renamed from: q */
    public C1494x f13131q;

    /* renamed from: r */
    public VorbisUtil f13132r;

    /* compiled from: VorbisReader.java */
    /* renamed from: tencent.l5.j$a */
    /* loaded from: classes.dex */
    public static final class C3040a {

        /* renamed from: a */
        public final C1494x f13133a;

        /* renamed from: b */
        public final byte[] f13134b;

        /* renamed from: c */
        public final C1493w[] f13135c;

        /* renamed from: d */
        public final int f13136d;

        public C3040a(C1494x xVar, VorbisUtil vVar, byte[] bArr, C1493w[] wVarArr, int i) {
            this.f13133a = xVar;
            this.f13134b = bArr;
            this.f13135c = wVarArr;
            this.f13136d = i;
        }
    }

    @Override // tencent.p370l5.StreamReader
    /* renamed from: b */
    public void mo7237b(long j) {
        this.f13119g = j;
        int i = 0;
        this.f13130p = j != 0;
        C1494x xVar = this.f13131q;
        if (xVar != null) {
            i = xVar.f7311e;
        }
        this.f13129o = i;
    }

    @Override // tencent.p370l5.StreamReader
    /* renamed from: c */
    public long mo7236c(ParsableByteArray b0Var) {
        int i;
        byte[] bArr = b0Var.f26283a;
        int i2 = 0;
        if ((bArr[0] & 1) == 1) {
            return -1L;
        }
        byte b = bArr[0];
        C3040a aVar = this.f13128n;
        C5817h0.m2418v(aVar);
        C3040a aVar2 = aVar;
        if (!aVar2.f13135c[(b >> 1) & (NeuQuant.maxnetpos >>> (8 - aVar2.f13136d))].f7306a) {
            i = aVar2.f13133a.f7311e;
        } else {
            i = aVar2.f13133a.f7312f;
        }
        if (this.f13130p) {
            i2 = (this.f13129o + i) / 4;
        }
        long j = i2;
        byte[] bArr2 = b0Var.f26283a;
        int length = bArr2.length;
        int i3 = b0Var.f26285c + 4;
        if (length < i3) {
            b0Var.m735B(Arrays.copyOf(bArr2, i3));
        } else {
            b0Var.m733D(i3);
        }
        byte[] bArr3 = b0Var.f26283a;
        int i4 = b0Var.f26285c;
        bArr3[i4 - 4] = (byte) (j & 255);
        bArr3[i4 - 3] = (byte) ((j >>> 8) & 255);
        bArr3[i4 - 2] = (byte) ((j >>> 16) & 255);
        bArr3[i4 - 1] = (byte) ((j >>> 24) & 255);
        this.f13130p = true;
        this.f13129o = i;
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tencent.p370l5.StreamReader
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    /* renamed from: d */
    public boolean mo7235d(ParsableByteArray b0Var, long j, StreamReader.C3038b bVar) {
        C3040a aVar;
        boolean z;
        if (this.f13128n != null) {
            Objects.requireNonNull(bVar.f13126a);
            return false;
        }
        C1494x xVar = this.f13131q;
        int i = 1;
        if (xVar == null) {
            C5708a.m2929E0(1, b0Var, false);
            int k = b0Var.m720k();
            int t = b0Var.m711t();
            int k2 = b0Var.m720k();
            int h = b0Var.m723h();
            if (h <= 0) {
                h = -1;
            }
            int i2 = h;
            int h2 = b0Var.m723h();
            if (h2 <= 0) {
                h2 = -1;
            }
            int i3 = h2;
            int h3 = b0Var.m723h();
            if (h3 <= 0) {
                h3 = -1;
            }
            int i4 = h3;
            int t2 = b0Var.m711t();
            int pow = (int) Math.pow(2.0d, t2 & 15);
            int pow2 = (int) Math.pow(2.0d, (t2 & 240) >> 4);
            if ((b0Var.m711t() & 1) <= 0) {
                i = 0;
            }
            this.f13131q = new C1494x(k, t, k2, i2, i3, i4, pow, pow2, i, Arrays.copyOf(b0Var.f26283a, b0Var.f26285c));
        } else {
            VorbisUtil vVar = this.f13132r;
            if (vVar == null) {
                this.f13132r = C5708a.m2864v0(b0Var, true, true);
            } else {
                int i5 = b0Var.f26285c;
                byte[] bArr = new byte[i5];
                int i6 = 0;
                System.arraycopy(b0Var.f26283a, 0, bArr, 0, i5);
                int i7 = xVar.f7307a;
                int i8 = 5;
                C5708a.m2929E0(5, b0Var, false);
                int t3 = b0Var.m711t() + 1;
                VorbisBitArray uVar = new VorbisBitArray(b0Var.f26283a);
                uVar.m9208c(b0Var.f26284b * 8);
                while (i6 < t3) {
                    if (uVar.m9209b(24) == 5653314) {
                        int b = uVar.m9209b(16);
                        int b2 = uVar.m9209b(24);
                        long[] jArr = new long[b2];
                        long j2 = 0;
                        if (!uVar.m9210a()) {
                            boolean a = uVar.m9210a();
                            int i9 = 0;
                            while (i9 < b2) {
                                if (!a) {
                                    z = a;
                                    jArr[i9] = uVar.m9209b(i8) + 1;
                                } else if (uVar.m9210a()) {
                                    z = a;
                                    jArr[i9] = uVar.m9209b(i8) + 1;
                                } else {
                                    z = a;
                                    jArr[i9] = 0;
                                }
                                i9++;
                                i8 = 5;
                                a = z;
                            }
                        } else {
                            int b3 = uVar.m9209b(i8) + i;
                            int i10 = 0;
                            while (i10 < b2) {
                                int b4 = uVar.m9209b(C5708a.m2898e0(b2 - i10));
                                for (int i11 = 0; i11 < b4 && i10 < b2; i11++) {
                                    vVar = vVar;
                                    bArr = bArr;
                                    jArr[i10] = b3;
                                    i10++;
                                }
                                vVar = vVar;
                                bArr = bArr;
                                b3++;
                            }
                        }
                        vVar = vVar;
                        bArr = bArr;
                        int b5 = uVar.m9209b(4);
                        if (b5 <= 2) {
                            if (b5 == 1 || b5 == 2) {
                                uVar.m9208c(32);
                                uVar.m9208c(32);
                                int b6 = uVar.m9209b(4) + 1;
                                uVar.m9208c(1);
                                if (b5 != 1) {
                                    j2 = b2 * b;
                                } else if (b != 0) {
                                    j2 = (long) Math.floor(Math.pow(b2, 1.0d / b));
                                }
                                uVar.m9208c((int) (b6 * j2));
                            }
                            i6++;
                            i8 = 5;
                            i = 1;
                        } else {
                            throw new ParserException(outline.m3609p(53, "lookup type greater than 2 not decodable: ", b5));
                        }
                    } else {
                        throw new ParserException(outline.m3609p(66, "expected code book to start with [0x56, 0x43, 0x42] at ", (uVar.f7303c * 8) + uVar.f7304d));
                    }
                }
                VorbisUtil vVar2 = vVar;
                byte[] bArr2 = bArr;
                int i12 = 6;
                int b7 = uVar.m9209b(6) + 1;
                for (int i13 = 0; i13 < b7; i13++) {
                    if (uVar.m9209b(16) != 0) {
                        throw new ParserException("placeholder of time domain transforms not zeroed out");
                    }
                }
                int i14 = 1;
                int b8 = uVar.m9209b(6) + 1;
                int i15 = 0;
                while (true) {
                    int i16 = 3;
                    if (i15 < b8) {
                        int b9 = uVar.m9209b(16);
                        if (b9 == 0) {
                            int i17 = 8;
                            uVar.m9208c(8);
                            uVar.m9208c(16);
                            uVar.m9208c(16);
                            uVar.m9208c(6);
                            uVar.m9208c(8);
                            int b10 = uVar.m9209b(4) + 1;
                            int i18 = 0;
                            while (i18 < b10) {
                                uVar.m9208c(i17);
                                i18++;
                                i17 = 8;
                            }
                        } else if (b9 == i14) {
                            int b11 = uVar.m9209b(5);
                            int[] iArr = new int[b11];
                            int i19 = -1;
                            for (int i20 = 0; i20 < b11; i20++) {
                                iArr[i20] = uVar.m9209b(4);
                                if (iArr[i20] > i19) {
                                    i19 = iArr[i20];
                                }
                            }
                            int i21 = i19 + 1;
                            int[] iArr2 = new int[i21];
                            int i22 = 0;
                            while (i22 < i21) {
                                iArr2[i22] = uVar.m9209b(i16) + 1;
                                int b12 = uVar.m9209b(2);
                                int i23 = 8;
                                if (b12 > 0) {
                                    uVar.m9208c(8);
                                }
                                int i24 = 0;
                                for (int i25 = 1; i24 < (i25 << b12); i25 = 1) {
                                    uVar.m9208c(i23);
                                    i24++;
                                    i23 = 8;
                                }
                                i22++;
                                i16 = 3;
                            }
                            uVar.m9208c(2);
                            int b13 = uVar.m9209b(4);
                            int i26 = 0;
                            int i27 = 0;
                            for (int i28 = 0; i28 < b11; i28++) {
                                i26 += iArr2[iArr[i28]];
                                while (i27 < i26) {
                                    uVar.m9208c(b13);
                                    i27++;
                                }
                            }
                        } else {
                            throw new ParserException(outline.m3609p(52, "floor type greater than 1 not decodable: ", b9));
                        }
                        i15++;
                        i12 = 6;
                        i14 = 1;
                    } else {
                        int i29 = 1;
                        int b14 = uVar.m9209b(i12) + 1;
                        int i30 = 0;
                        while (i30 < b14) {
                            if (uVar.m9209b(16) <= 2) {
                                uVar.m9208c(24);
                                uVar.m9208c(24);
                                uVar.m9208c(24);
                                int b15 = uVar.m9209b(i12) + i29;
                                int i31 = 8;
                                uVar.m9208c(8);
                                int[] iArr3 = new int[b15];
                                for (int i32 = 0; i32 < b15; i32++) {
                                    iArr3[i32] = ((uVar.m9210a() ? uVar.m9209b(5) : 0) * 8) + uVar.m9209b(3);
                                }
                                int i33 = 0;
                                while (i33 < b15) {
                                    int i34 = 0;
                                    while (i34 < i31) {
                                        if ((iArr3[i33] & (1 << i34)) != 0) {
                                            uVar.m9208c(i31);
                                        }
                                        i34++;
                                        i31 = 8;
                                    }
                                    i33++;
                                    i31 = 8;
                                }
                                i30++;
                                i12 = 6;
                                i29 = 1;
                            } else {
                                throw new ParserException("residueType greater than 2 is not decodable");
                            }
                        }
                        int b16 = uVar.m9209b(i12) + 1;
                        for (int i35 = 0; i35 < b16; i35++) {
                            int b17 = uVar.m9209b(16);
                            if (b17 != 0) {
                                StringBuilder sb = new StringBuilder(52);
                                sb.append("mapping type other than 0 not supported: ");
                                sb.append(b17);
                                Log.e("VorbisUtil", sb.toString());
                            } else {
                                int b18 = uVar.m9210a() ? uVar.m9209b(4) + 1 : 1;
                                if (uVar.m9210a()) {
                                    int b19 = uVar.m9209b(8) + 1;
                                    for (int i36 = 0; i36 < b19; i36++) {
                                        int i37 = i7 - 1;
                                        uVar.m9208c(C5708a.m2898e0(i37));
                                        uVar.m9208c(C5708a.m2898e0(i37));
                                    }
                                }
                                if (uVar.m9209b(2) == 0) {
                                    if (b18 > 1) {
                                        for (int i38 = 0; i38 < i7; i38++) {
                                            uVar.m9208c(4);
                                        }
                                    }
                                    for (int i39 = 0; i39 < b18; i39++) {
                                        uVar.m9208c(8);
                                        uVar.m9208c(8);
                                        uVar.m9208c(8);
                                    }
                                } else {
                                    throw new ParserException("to reserved bits must be zero after mapping coupling steps");
                                }
                            }
                        }
                        int b20 = uVar.m9209b(6) + 1;
                        C1493w[] wVarArr = new C1493w[b20];
                        for (int i40 = 0; i40 < b20; i40++) {
                            wVarArr[i40] = new C1493w(uVar.m9210a(), uVar.m9209b(16), uVar.m9209b(16), uVar.m9209b(8));
                        }
                        if (uVar.m9210a()) {
                            aVar = new C3040a(xVar, vVar2, bArr2, wVarArr, C5708a.m2898e0(b20 - 1));
                        } else {
                            throw new ParserException("framing bit after modes not set as expected");
                        }
                    }
                }
            }
        }
        aVar = null;
        this.f13128n = aVar;
        if (aVar == null) {
            return true;
        }
        C1494x xVar2 = aVar.f13133a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(xVar2.f7313g);
        arrayList.add(aVar.f13134b);
        Format.C5784b bVar2 = new Format.C5784b();
        bVar2.f22234k = "audio/vorbis";
        bVar2.f22229f = xVar2.f7310d;
        bVar2.f22230g = xVar2.f7309c;
        bVar2.f22247x = xVar2.f7307a;
        bVar2.f22248y = xVar2.f7308b;
        bVar2.f22236m = arrayList;
        bVar.f13126a = bVar2.m2579a();
        return true;
    }

    @Override // tencent.p370l5.StreamReader
    /* renamed from: e */
    public void mo7234e(boolean z) {
        super.mo7234e(z);
        if (z) {
            this.f13128n = null;
            this.f13131q = null;
            this.f13132r = null;
        }
        this.f13129o = 0;
        this.f13130p = false;
    }
}
