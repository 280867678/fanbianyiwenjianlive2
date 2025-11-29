package com.google.android.exoplayer2.extractor.mp4;

import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.source.hls.d;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: Atom.java */
/* loaded from: classes.dex */
abstract class a {

    /* renamed from: b  reason: collision with root package name */
    public static final int f4784b = 8;

    /* renamed from: c  reason: collision with root package name */
    public static final int f4785c = 12;

    /* renamed from: d  reason: collision with root package name */
    public static final int f4786d = 16;
    public static final int e = 1;
    public static final int f = 0;

    /* renamed from: a  reason: collision with root package name */
    public final int f4787a;
    public static final int g = b0.d("ftyp");
    public static final int h = b0.d("avc1");
    public static final int i = b0.d("avc3");
    public static final int j = b0.d("hvc1");
    public static final int k = b0.d("hev1");
    public static final int l = b0.d("s263");
    public static final int m = b0.d("d263");
    public static final int n = b0.d("mdat");
    public static final int o = b0.d("mp4a");
    public static final int p = b0.d(d.e);
    public static final int q = b0.d("wave");
    public static final int r = b0.d("lpcm");
    public static final int s = b0.d("sowt");
    public static final int t = b0.d("ac-3");
    public static final int u = b0.d("dac3");
    public static final int v = b0.d("ec-3");
    public static final int w = b0.d("dec3");
    public static final int x = b0.d("dtsc");
    public static final int y = b0.d("dtsh");
    public static final int z = b0.d("dtsl");
    public static final int A = b0.d("dtse");
    public static final int B = b0.d("ddts");
    public static final int C = b0.d("tfdt");
    public static final int D = b0.d("tfhd");
    public static final int E = b0.d("trex");
    public static final int F = b0.d("trun");
    public static final int G = b0.d("sidx");
    public static final int H = b0.d("moov");
    public static final int I = b0.d("mvhd");
    public static final int J = b0.d("trak");
    public static final int K = b0.d("mdia");
    public static final int L = b0.d("minf");
    public static final int M = b0.d("stbl");
    public static final int N = b0.d("avcC");
    public static final int O = b0.d("hvcC");
    public static final int P = b0.d("esds");
    public static final int Q = b0.d("moof");
    public static final int R = b0.d("traf");
    public static final int S = b0.d("mvex");
    public static final int T = b0.d("mehd");
    public static final int U = b0.d("tkhd");
    public static final int V = b0.d("edts");
    public static final int W = b0.d("elst");
    public static final int X = b0.d("mdhd");
    public static final int Y = b0.d("hdlr");
    public static final int Z = b0.d("stsd");
    public static final int a0 = b0.d("pssh");
    public static final int b0 = b0.d("sinf");
    public static final int c0 = b0.d("schm");
    public static final int d0 = b0.d("schi");
    public static final int e0 = b0.d("tenc");
    public static final int f0 = b0.d("encv");
    public static final int g0 = b0.d("enca");
    public static final int h0 = b0.d("frma");
    public static final int i0 = b0.d("saiz");
    public static final int j0 = b0.d("saio");
    public static final int k0 = b0.d("sbgp");
    public static final int l0 = b0.d("sgpd");
    public static final int m0 = b0.d("uuid");
    public static final int n0 = b0.d("senc");
    public static final int o0 = b0.d("pasp");
    public static final int p0 = b0.d("TTML");
    public static final int q0 = b0.d("vmhd");
    public static final int r0 = b0.d("mp4v");
    public static final int s0 = b0.d("stts");
    public static final int t0 = b0.d("stss");
    public static final int u0 = b0.d("ctts");
    public static final int v0 = b0.d("stsc");
    public static final int w0 = b0.d("stsz");
    public static final int x0 = b0.d("stz2");
    public static final int y0 = b0.d("stco");
    public static final int z0 = b0.d("co64");
    public static final int A0 = b0.d("tx3g");
    public static final int B0 = b0.d("wvtt");
    public static final int C0 = b0.d("stpp");
    public static final int D0 = b0.d("c608");
    public static final int E0 = b0.d("samr");
    public static final int F0 = b0.d("sawb");
    public static final int G0 = b0.d("udta");
    public static final int H0 = b0.d("meta");
    public static final int I0 = b0.d("ilst");
    public static final int J0 = b0.d("mean");
    public static final int K0 = b0.d("name");
    public static final int L0 = b0.d("data");
    public static final int M0 = b0.d("emsg");
    public static final int N0 = b0.d("st3d");
    public static final int O0 = b0.d("sv3d");
    public static final int P0 = b0.d("proj");
    public static final int Q0 = b0.d("vp08");
    public static final int R0 = b0.d("vp09");
    public static final int S0 = b0.d("vpcC");
    public static final int T0 = b0.d("camm");
    public static final int U0 = b0.d("alac");

    /* compiled from: Atom.java */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static final class C0189a extends a {
        public final long V0;
        public final List<b> W0 = new ArrayList();
        public final List<C0189a> X0 = new ArrayList();

        public C0189a(int i, long j) {
            super(i);
            this.V0 = j;
        }

        public void a(b bVar) {
            this.W0.add(bVar);
        }

        public int d(int i) {
            int size = this.W0.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                if (this.W0.get(i3).f4787a == i) {
                    i2++;
                }
            }
            int size2 = this.X0.size();
            for (int i4 = 0; i4 < size2; i4++) {
                if (this.X0.get(i4).f4787a == i) {
                    i2++;
                }
            }
            return i2;
        }

        public C0189a e(int i) {
            int size = this.X0.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0189a aVar = this.X0.get(i2);
                if (aVar.f4787a == i) {
                    return aVar;
                }
            }
            return null;
        }

        public b f(int i) {
            int size = this.W0.size();
            for (int i2 = 0; i2 < size; i2++) {
                b bVar = this.W0.get(i2);
                if (bVar.f4787a == i) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.a
        public String toString() {
            return a.a(this.f4787a) + " leaves: " + Arrays.toString(this.W0.toArray()) + " containers: " + Arrays.toString(this.X0.toArray());
        }

        public void a(C0189a aVar) {
            this.X0.add(aVar);
        }
    }

    /* compiled from: Atom.java */
    /* loaded from: classes.dex */
    static final class b extends a {
        public final q V0;

        public b(int i, q qVar) {
            super(i);
            this.V0 = qVar;
        }
    }

    public a(int i2) {
        this.f4787a = i2;
    }

    public static String a(int i2) {
        return "" + ((char) ((i2 >> 24) & 255)) + ((char) ((i2 >> 16) & 255)) + ((char) ((i2 >> 8) & 255)) + ((char) (i2 & 255));
    }

    public static int b(int i2) {
        return i2 & ViewCompat.s;
    }

    public static int c(int i2) {
        return (i2 >> 24) & 255;
    }

    public String toString() {
        return a(this.f4787a);
    }
}
