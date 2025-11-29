package e.j.a.a.m0.v;

import android.support.annotation.Nullable;
import android.support.v4.view.ViewCompat;
import com.lzy.okgo.cache.CacheEntity;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: Atom.java */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    public final int f9356a;

    /* renamed from: b  reason: collision with root package name */
    public static final int f9348b = i0.b("ftyp");

    /* renamed from: c  reason: collision with root package name */
    public static final int f9349c = i0.b("avc1");

    /* renamed from: d  reason: collision with root package name */
    public static final int f9350d = i0.b("avc3");

    /* renamed from: e  reason: collision with root package name */
    public static final int f9351e = i0.b("hvc1");

    /* renamed from: f  reason: collision with root package name */
    public static final int f9352f = i0.b("hev1");

    /* renamed from: g  reason: collision with root package name */
    public static final int f9353g = i0.b("s263");

    /* renamed from: h  reason: collision with root package name */
    public static final int f9354h = i0.b("d263");

    /* renamed from: i  reason: collision with root package name */
    public static final int f9355i = i0.b("mdat");
    public static final int j = i0.b("mp4a");
    public static final int k = i0.b(".mp3");
    public static final int l = i0.b("wave");
    public static final int m = i0.b("lpcm");
    public static final int n = i0.b("sowt");
    public static final int o = i0.b("ac-3");
    public static final int p = i0.b("dac3");
    public static final int q = i0.b("ec-3");
    public static final int r = i0.b("dec3");
    public static final int s = i0.b("dtsc");
    public static final int t = i0.b("dtsh");
    public static final int u = i0.b("dtsl");
    public static final int v = i0.b("dtse");
    public static final int w = i0.b("ddts");
    public static final int x = i0.b("tfdt");
    public static final int y = i0.b("tfhd");
    public static final int z = i0.b("trex");
    public static final int A = i0.b("trun");
    public static final int B = i0.b("sidx");
    public static final int C = i0.b("moov");
    public static final int D = i0.b("mvhd");
    public static final int E = i0.b("trak");
    public static final int F = i0.b("mdia");
    public static final int G = i0.b("minf");
    public static final int H = i0.b("stbl");
    public static final int I = i0.b("avcC");
    public static final int J = i0.b("hvcC");
    public static final int K = i0.b("esds");
    public static final int L = i0.b("moof");
    public static final int M = i0.b("traf");
    public static final int N = i0.b("mvex");
    public static final int O = i0.b("mehd");
    public static final int P = i0.b("tkhd");
    public static final int Q = i0.b("edts");
    public static final int R = i0.b("elst");
    public static final int S = i0.b("mdhd");
    public static final int T = i0.b("hdlr");
    public static final int U = i0.b("stsd");
    public static final int V = i0.b("pssh");
    public static final int W = i0.b("sinf");
    public static final int X = i0.b("schm");
    public static final int Y = i0.b("schi");
    public static final int Z = i0.b("tenc");
    public static final int a0 = i0.b("encv");
    public static final int b0 = i0.b("enca");
    public static final int c0 = i0.b("frma");
    public static final int d0 = i0.b("saiz");
    public static final int e0 = i0.b("saio");
    public static final int f0 = i0.b("sbgp");
    public static final int g0 = i0.b("sgpd");
    public static final int h0 = i0.b("uuid");
    public static final int i0 = i0.b("senc");
    public static final int j0 = i0.b("pasp");
    public static final int k0 = i0.b("TTML");
    public static final int l0 = i0.b("mp4v");
    public static final int m0 = i0.b("stts");
    public static final int n0 = i0.b("stss");
    public static final int o0 = i0.b("ctts");
    public static final int p0 = i0.b("stsc");
    public static final int q0 = i0.b("stsz");
    public static final int r0 = i0.b("stz2");
    public static final int s0 = i0.b("stco");
    public static final int t0 = i0.b("co64");
    public static final int u0 = i0.b("tx3g");
    public static final int v0 = i0.b("wvtt");
    public static final int w0 = i0.b("stpp");
    public static final int x0 = i0.b("c608");
    public static final int y0 = i0.b("samr");
    public static final int z0 = i0.b("sawb");
    public static final int A0 = i0.b("udta");
    public static final int B0 = i0.b("meta");
    public static final int C0 = i0.b("ilst");
    public static final int D0 = i0.b("mean");
    public static final int E0 = i0.b("name");
    public static final int F0 = i0.b(CacheEntity.DATA);
    public static final int G0 = i0.b("emsg");
    public static final int H0 = i0.b("st3d");
    public static final int I0 = i0.b("sv3d");
    public static final int J0 = i0.b("proj");
    public static final int K0 = i0.b("vp08");
    public static final int L0 = i0.b("vp09");
    public static final int M0 = i0.b("vpcC");
    public static final int N0 = i0.b("camm");
    public static final int O0 = i0.b("alac");
    public static final int P0 = i0.b("alaw");
    public static final int Q0 = i0.b("ulaw");
    public static final int R0 = i0.b("Opus");
    public static final int S0 = i0.b("dOps");
    public static final int T0 = i0.b("fLaC");
    public static final int U0 = i0.b("dfLa");

    /* compiled from: Atom.java */
    /* loaded from: classes.dex */
    public static final class a extends c {
        public final long V0;
        public final List<b> W0 = new ArrayList();
        public final List<a> X0 = new ArrayList();

        public a(int i2, long j) {
            super(i2);
            this.V0 = j;
        }

        public void a(b bVar) {
            this.W0.add(bVar);
        }

        @Nullable
        public a d(int i2) {
            int size = this.X0.size();
            for (int i3 = 0; i3 < size; i3++) {
                a aVar = this.X0.get(i3);
                if (aVar.f9356a == i2) {
                    return aVar;
                }
            }
            return null;
        }

        @Nullable
        public b e(int i2) {
            int size = this.W0.size();
            for (int i3 = 0; i3 < size; i3++) {
                b bVar = this.W0.get(i3);
                if (bVar.f9356a == i2) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // e.j.a.a.m0.v.c
        public String toString() {
            return c.a(this.f9356a) + " leaves: " + Arrays.toString(this.W0.toArray()) + " containers: " + Arrays.toString(this.X0.toArray());
        }

        public void a(a aVar) {
            this.X0.add(aVar);
        }
    }

    /* compiled from: Atom.java */
    /* loaded from: classes.dex */
    public static final class b extends c {
        public final v V0;

        public b(int i2, v vVar) {
            super(i2);
            this.V0 = vVar;
        }
    }

    static {
        i0.b("vmhd");
    }

    public c(int i2) {
        this.f9356a = i2;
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
        return a(this.f9356a);
    }
}
