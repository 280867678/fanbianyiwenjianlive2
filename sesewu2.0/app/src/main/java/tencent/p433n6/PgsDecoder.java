package tencent.p433n6;

import android.graphics.Bitmap;
import androidx.recyclerview.widget.RecyclerView;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Objects;
import java.util.zip.Inflater;
import tencent.p340k6.Cue;
import tencent.p340k6.SimpleSubtitleDecoder;
import tencent.p340k6.Subtitle;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.n6.a */
/* loaded from: classes.dex */
public final class PgsDecoder extends SimpleSubtitleDecoder {

    /* renamed from: n */
    public final ParsableByteArray f14654n = new ParsableByteArray();

    /* renamed from: o */
    public final ParsableByteArray f14655o = new ParsableByteArray();

    /* renamed from: p */
    public final C3410a f14656p = new C3410a();

    /* renamed from: q */
    public Inflater f14657q;

    /* compiled from: PgsDecoder.java */
    /* renamed from: tencent.n6.a$a */
    /* loaded from: classes.dex */
    public static final class C3410a {

        /* renamed from: a */
        public final ParsableByteArray f14658a = new ParsableByteArray();

        /* renamed from: b */
        public final int[] f14659b = new int[256];

        /* renamed from: c */
        public boolean f14660c;

        /* renamed from: d */
        public int f14661d;

        /* renamed from: e */
        public int f14662e;

        /* renamed from: f */
        public int f14663f;

        /* renamed from: g */
        public int f14664g;

        /* renamed from: h */
        public int f14665h;

        /* renamed from: i */
        public int f14666i;

        /* renamed from: a */
        public void m6827a() {
            this.f14661d = 0;
            this.f14662e = 0;
            this.f14663f = 0;
            this.f14664g = 0;
            this.f14665h = 0;
            this.f14666i = 0;
            this.f14658a.m736A(0);
            this.f14660c = false;
        }
    }

    public PgsDecoder() {
        super("PgsDecoder");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // tencent.p340k6.SimpleSubtitleDecoder
    /* renamed from: j */
    public Subtitle mo3397j(byte[] bArr, int i, boolean z) {
        int i2;
        Cue bVar;
        ParsableByteArray b0Var;
        ParsableByteArray b0Var2;
        int i3;
        int i4;
        int v;
        PgsDecoder aVar = this;
        ParsableByteArray b0Var3 = aVar.f14654n;
        b0Var3.f26283a = bArr;
        b0Var3.f26285c = i;
        int i5 = 0;
        b0Var3.f26284b = 0;
        if (b0Var3.m730a() > 0 && b0Var3.m728c() == 120) {
            if (aVar.f14657q == null) {
                aVar.f14657q = new Inflater();
            }
            if (C6958m0.m647F(b0Var3, aVar.f14655o, aVar.f14657q)) {
                ParsableByteArray b0Var4 = aVar.f14655o;
                b0Var3.m734C(b0Var4.f26283a, b0Var4.f26285c);
            }
        }
        aVar.f14656p.m6827a();
        ArrayList arrayList = new ArrayList();
        while (aVar.f14654n.m730a() >= 3) {
            ParsableByteArray b0Var5 = aVar.f14654n;
            C3410a aVar2 = aVar.f14656p;
            int i6 = b0Var5.f26285c;
            int t = b0Var5.m711t();
            int y = b0Var5.m706y();
            int i7 = b0Var5.f26284b + y;
            if (i7 > i6) {
                b0Var5.m732E(i6);
                i2 = i5;
                bVar = null;
            } else {
                if (t != 128) {
                    switch (t) {
                        case 20:
                            Objects.requireNonNull(aVar2);
                            if (y % 5 == 2) {
                                b0Var5.m731F(2);
                                Arrays.fill(aVar2.f14659b, i5);
                                int i8 = y / 5;
                                for (int i9 = i5; i9 < i8; i9++) {
                                    int t2 = b0Var5.m711t();
                                    int t3 = b0Var5.m711t();
                                    int t4 = b0Var5.m711t();
                                    int t5 = b0Var5.m711t();
                                    int t6 = b0Var5.m711t();
                                    double d = t3;
                                    b0Var5 = b0Var5;
                                    double d2 = t4 - 128;
                                    arrayList = arrayList;
                                    double d3 = t5 - 128;
                                    aVar2.f14659b[t2] = (C6958m0.m620i((int) ((1.402d * d2) + d), 0, NeuQuant.maxnetpos) << 16) | (t6 << 24) | (C6958m0.m620i((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, NeuQuant.maxnetpos) << 8) | C6958m0.m620i((int) ((d3 * 1.772d) + d), 0, NeuQuant.maxnetpos);
                                }
                                b0Var = b0Var5;
                                aVar2.f14660c = true;
                                break;
                            }
                            b0Var = b0Var5;
                            break;
                        case 21:
                            Objects.requireNonNull(aVar2);
                            if (y >= 4) {
                                b0Var5.m731F(3);
                                int i10 = y - 4;
                                if (((b0Var5.m711t() & RecyclerView.AbstractC0155d0.FLAG_IGNORE) != 0 ? 1 : i5) != 0) {
                                    if (i10 >= 7 && (v = b0Var5.m709v()) >= 4) {
                                        aVar2.f14665h = b0Var5.m706y();
                                        aVar2.f14666i = b0Var5.m706y();
                                        aVar2.f14658a.m736A(v - 4);
                                        i10 -= 7;
                                    }
                                }
                                ParsableByteArray b0Var6 = aVar2.f14658a;
                                int i11 = b0Var6.f26284b;
                                int i12 = b0Var6.f26285c;
                                if (i11 < i12 && i10 > 0) {
                                    int min = Math.min(i10, i12 - i11);
                                    b0Var5.m726e(aVar2.f14658a.f26283a, i11, min);
                                    aVar2.f14658a.m732E(i11 + min);
                                }
                            }
                            b0Var = b0Var5;
                            break;
                        case 22:
                            Objects.requireNonNull(aVar2);
                            if (y >= 19) {
                                aVar2.f14661d = b0Var5.m706y();
                                aVar2.f14662e = b0Var5.m706y();
                                b0Var5.m731F(11);
                                aVar2.f14663f = b0Var5.m706y();
                                aVar2.f14664g = b0Var5.m706y();
                            }
                            b0Var = b0Var5;
                            break;
                        default:
                            b0Var = b0Var5;
                            break;
                    }
                    bVar = null;
                    i2 = 0;
                } else {
                    b0Var = b0Var5;
                    if (aVar2.f14661d == 0 || aVar2.f14662e == 0 || aVar2.f14665h == 0 || aVar2.f14666i == 0 || (i3 = (b0Var2 = aVar2.f14658a).f26285c) == 0 || b0Var2.f26284b != i3 || !aVar2.f14660c) {
                        i2 = 0;
                        bVar = null;
                    } else {
                        i2 = 0;
                        b0Var2.m732E(0);
                        int i13 = aVar2.f14665h * aVar2.f14666i;
                        int[] iArr = new int[i13];
                        int i14 = 0;
                        while (i14 < i13) {
                            int t7 = aVar2.f14658a.m711t();
                            if (t7 != 0) {
                                i4 = i14 + 1;
                                iArr[i14] = aVar2.f14659b[t7];
                            } else {
                                int t8 = aVar2.f14658a.m711t();
                                if (t8 != 0) {
                                    i4 = ((t8 & 64) == 0 ? t8 & 63 : ((t8 & 63) << 8) | aVar2.f14658a.m711t()) + i14;
                                    Arrays.fill(iArr, i14, i4, (t8 & RecyclerView.AbstractC0155d0.FLAG_IGNORE) == 0 ? 0 : aVar2.f14659b[aVar2.f14658a.m711t()]);
                                }
                            }
                            i14 = i4;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr, aVar2.f14665h, aVar2.f14666i, Bitmap.Config.ARGB_8888);
                        float f = aVar2.f14661d;
                        float f2 = aVar2.f14662e;
                        bVar = new Cue(null, null, null, createBitmap, aVar2.f14664g / f2, 0, 0, aVar2.f14663f / f, 0, Integer.MIN_VALUE, -3.4028235E38f, aVar2.f14665h / f, aVar2.f14666i / f2, false, -16777216, Integer.MIN_VALUE, 0.0f, null);
                    }
                    aVar2.m6827a();
                }
                b0Var.m732E(i7);
            }
            ArrayList arrayList2 = arrayList;
            if (bVar != null) {
                arrayList2.add(bVar);
            }
            arrayList = arrayList2;
            i5 = i2;
            aVar = this;
        }
        return new PgsSubtitle(Collections.unmodifiableList(arrayList));
    }
}
