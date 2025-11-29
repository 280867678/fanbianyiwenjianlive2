package com.google.android.exoplayer2.extractor.mp4;

import android.support.v4.view.ViewCompat;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.google.android.exoplayer2.util.a0;
import com.google.android.exoplayer2.util.o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: Atom.java */
/* loaded from: classes.dex */
abstract class a {
    public final int a;
    public static final int b = a0.b("ftyp");
    public static final int c = a0.b("avc1");
    public static final int d = a0.b("avc3");
    public static final int e = a0.b("hvc1");
    public static final int f = a0.b("hev1");
    public static final int g = a0.b("s263");
    public static final int h = a0.b("d263");
    public static final int i = a0.b("mdat");
    public static final int j = a0.b("mp4a");
    public static final int k = a0.b(".mp3");
    public static final int l = a0.b("wave");
    public static final int m = a0.b("lpcm");
    public static final int n = a0.b("sowt");
    public static final int o = a0.b("ac-3");
    public static final int p = a0.b("dac3");

    /* renamed from: q  reason: collision with root package name */
    public static final int f53q = a0.b("ec-3");
    public static final int r = a0.b("dec3");
    public static final int s = a0.b("dtsc");
    public static final int t = a0.b("dtsh");
    public static final int u = a0.b("dtsl");
    public static final int v = a0.b("dtse");
    public static final int w = a0.b("ddts");
    public static final int x = a0.b("tfdt");
    public static final int y = a0.b("tfhd");
    public static final int z = a0.b("trex");
    public static final int A = a0.b("trun");
    public static final int B = a0.b("sidx");
    public static final int C = a0.b("moov");
    public static final int D = a0.b("mvhd");
    public static final int E = a0.b("trak");
    public static final int F = a0.b("mdia");
    public static final int G = a0.b("minf");
    public static final int H = a0.b("stbl");
    public static final int I = a0.b("avcC");
    public static final int J = a0.b("hvcC");
    public static final int K = a0.b("esds");
    public static final int L = a0.b("moof");
    public static final int M = a0.b("traf");
    public static final int N = a0.b("mvex");
    public static final int O = a0.b("mehd");
    public static final int P = a0.b("tkhd");
    public static final int Q = a0.b("edts");
    public static final int R = a0.b("elst");
    public static final int S = a0.b("mdhd");
    public static final int T = a0.b("hdlr");
    public static final int U = a0.b("stsd");
    public static final int V = a0.b("pssh");
    public static final int W = a0.b("sinf");
    public static final int X = a0.b("schm");
    public static final int Y = a0.b("schi");
    public static final int Z = a0.b("tenc");
    public static final int a0 = a0.b("encv");
    public static final int b0 = a0.b("enca");
    public static final int c0 = a0.b("frma");
    public static final int d0 = a0.b("saiz");
    public static final int e0 = a0.b("saio");
    public static final int f0 = a0.b("sbgp");
    public static final int g0 = a0.b("sgpd");
    public static final int h0 = a0.b("uuid");
    public static final int i0 = a0.b("senc");
    public static final int j0 = a0.b("pasp");
    public static final int k0 = a0.b("TTML");
    public static final int l0 = a0.b("mp4v");
    public static final int m0 = a0.b("stts");
    public static final int n0 = a0.b("stss");
    public static final int o0 = a0.b("ctts");
    public static final int p0 = a0.b("stsc");
    public static final int q0 = a0.b("stsz");
    public static final int r0 = a0.b("stz2");
    public static final int s0 = a0.b("stco");
    public static final int t0 = a0.b("co64");
    public static final int u0 = a0.b("tx3g");
    public static final int v0 = a0.b("wvtt");
    public static final int w0 = a0.b("stpp");
    public static final int x0 = a0.b("c608");
    public static final int y0 = a0.b("samr");
    public static final int z0 = a0.b("sawb");
    public static final int A0 = a0.b("udta");
    public static final int B0 = a0.b("meta");
    public static final int C0 = a0.b("ilst");
    public static final int D0 = a0.b("mean");
    public static final int E0 = a0.b("name");
    public static final int F0 = a0.b(JThirdPlatFormInterface.KEY_DATA);
    public static final int G0 = a0.b("emsg");
    public static final int H0 = a0.b("st3d");
    public static final int I0 = a0.b("sv3d");
    public static final int J0 = a0.b("proj");
    public static final int K0 = a0.b("vp08");
    public static final int L0 = a0.b("vp09");
    public static final int M0 = a0.b("vpcC");
    public static final int N0 = a0.b("camm");
    public static final int O0 = a0.b("alac");

    /* compiled from: Atom.java */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static final class C0058a extends a {
        public final long P0;
        public final List<b> Q0 = new ArrayList();
        public final List<C0058a> R0 = new ArrayList();

        public C0058a(int i, long j) {
            super(i);
            this.P0 = j;
        }

        public void a(b bVar) {
            this.Q0.add(bVar);
        }

        public C0058a d(int i) {
            int size = this.R0.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0058a aVar = this.R0.get(i2);
                if (aVar.a == i) {
                    return aVar;
                }
            }
            return null;
        }

        public b e(int i) {
            int size = this.Q0.size();
            for (int i2 = 0; i2 < size; i2++) {
                b bVar = this.Q0.get(i2);
                if (bVar.a == i) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.a
        public String toString() {
            return a.a(this.a) + " leaves: " + Arrays.toString(this.Q0.toArray()) + " containers: " + Arrays.toString(this.R0.toArray());
        }

        public void a(C0058a aVar) {
            this.R0.add(aVar);
        }
    }

    /* compiled from: Atom.java */
    /* loaded from: classes.dex */
    static final class b extends a {
        public final o P0;

        public b(int i, o oVar) {
            super(i);
            this.P0 = oVar;
        }
    }

    static {
        a0.b("vmhd");
    }

    public a(int i2) {
        this.a = i2;
    }

    public static String a(int i2) {
        return "" + ((char) ((i2 >> 24) & 255)) + ((char) ((i2 >> 16) & 255)) + ((char) ((i2 >> 8) & 255)) + ((char) (i2 & 255));
    }

    public static int b(int i2) {
        return i2 & ViewCompat.MEASURED_SIZE_MASK;
    }

    public static int c(int i2) {
        return (i2 >> 24) & 255;
    }

    public String toString() {
        return a(this.a);
    }
}
