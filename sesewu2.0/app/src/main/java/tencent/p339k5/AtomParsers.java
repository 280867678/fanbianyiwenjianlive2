package tencent.p339k5;

import android.util.Log;
import android.util.Pair;
import androidx.recyclerview.widget.RecyclerView;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import tencent.p339k5.Atom;
import tencent.p583s1.outline;
import tencent.p679v4.Format;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;
import tencent.p774y6.MimeTypes;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.k5.e */
/* loaded from: classes.dex */
public final class AtomParsers {

    /* renamed from: a */
    public static final byte[] f12416a = C6958m0.m649D("OpusHead");

    /* compiled from: AtomParsers.java */
    /* renamed from: tencent.k5.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC2834a {
        /* renamed from: a */
        int mo7484a();

        /* renamed from: b */
        int mo7483b();

        /* renamed from: c */
        int mo7482c();
    }

    /* compiled from: AtomParsers.java */
    /* renamed from: tencent.k5.e$b */
    /* loaded from: classes.dex */
    public static final class C2835b implements AbstractC2834a {

        /* renamed from: a */
        public final int f12417a;

        /* renamed from: b */
        public final int f12418b;

        /* renamed from: c */
        public final ParsableByteArray f12419c;

        public C2835b(Atom.C2833b bVar, Format y0Var) {
            ParsableByteArray b0Var = bVar.f12415b;
            this.f12419c = b0Var;
            b0Var.m732E(12);
            int w = b0Var.m708w();
            if ("audio/raw".equals(y0Var.f22205l)) {
                int x = C6958m0.m605x(y0Var.f22188A, y0Var.f22218y);
                if (w == 0 || w % x != 0) {
                    Log.w("AtomParsers", outline.m3607q(88, "Audio sample size mismatch. stsd sample size: ", x, ", stsz sample size: ", w));
                    w = x;
                }
            }
            this.f12417a = w == 0 ? -1 : w;
            this.f12418b = b0Var.m708w();
        }

        @Override // tencent.p339k5.AtomParsers.AbstractC2834a
        /* renamed from: a */
        public int mo7484a() {
            return this.f12417a;
        }

        @Override // tencent.p339k5.AtomParsers.AbstractC2834a
        /* renamed from: b */
        public int mo7483b() {
            return this.f12418b;
        }

        @Override // tencent.p339k5.AtomParsers.AbstractC2834a
        /* renamed from: c */
        public int mo7482c() {
            int i = this.f12417a;
            return i == -1 ? this.f12419c.m708w() : i;
        }
    }

    /* compiled from: AtomParsers.java */
    /* renamed from: tencent.k5.e$c */
    /* loaded from: classes.dex */
    public static final class C2836c implements AbstractC2834a {

        /* renamed from: a */
        public final ParsableByteArray f12420a;

        /* renamed from: b */
        public final int f12421b;

        /* renamed from: c */
        public final int f12422c;

        /* renamed from: d */
        public int f12423d;

        /* renamed from: e */
        public int f12424e;

        public C2836c(Atom.C2833b bVar) {
            ParsableByteArray b0Var = bVar.f12415b;
            this.f12420a = b0Var;
            b0Var.m732E(12);
            this.f12422c = b0Var.m708w() & NeuQuant.maxnetpos;
            this.f12421b = b0Var.m708w();
        }

        @Override // tencent.p339k5.AtomParsers.AbstractC2834a
        /* renamed from: a */
        public int mo7484a() {
            return -1;
        }

        @Override // tencent.p339k5.AtomParsers.AbstractC2834a
        /* renamed from: b */
        public int mo7483b() {
            return this.f12421b;
        }

        @Override // tencent.p339k5.AtomParsers.AbstractC2834a
        /* renamed from: c */
        public int mo7482c() {
            int i = this.f12422c;
            if (i == 8) {
                return this.f12420a.m711t();
            }
            if (i == 16) {
                return this.f12420a.m706y();
            }
            int i2 = this.f12423d;
            this.f12423d = i2 + 1;
            if (i2 % 2 != 0) {
                return this.f12424e & 15;
            }
            int t = this.f12420a.m711t();
            this.f12424e = t;
            return (t & 240) >> 4;
        }
    }

    /* renamed from: a */
    public static Pair<String, byte[]> m7489a(ParsableByteArray b0Var, int i) {
        b0Var.m732E(i + 8 + 4);
        b0Var.m731F(1);
        m7488b(b0Var);
        b0Var.m731F(2);
        int t = b0Var.m711t();
        if ((t & RecyclerView.AbstractC0155d0.FLAG_IGNORE) != 0) {
            b0Var.m731F(2);
        }
        if ((t & 64) != 0) {
            b0Var.m731F(b0Var.m706y());
        }
        if ((t & 32) != 0) {
            b0Var.m731F(2);
        }
        b0Var.m731F(1);
        m7488b(b0Var);
        String f = MimeTypes.m572f(b0Var.m711t());
        if ("audio/mpeg".equals(f) || "audio/vnd.dts".equals(f) || "audio/vnd.dts.hd".equals(f)) {
            return Pair.create(f, null);
        }
        b0Var.m731F(12);
        b0Var.m731F(1);
        int b = m7488b(b0Var);
        byte[] bArr = new byte[b];
        System.arraycopy(b0Var.f26283a, b0Var.f26284b, bArr, 0, b);
        b0Var.f26284b += b;
        return Pair.create(f, bArr);
    }

    /* renamed from: b */
    public static int m7488b(ParsableByteArray b0Var) {
        int t = b0Var.m711t();
        int i = t & 127;
        while ((t & RecyclerView.AbstractC0155d0.FLAG_IGNORE) == 128) {
            t = b0Var.m711t();
            i = (i << 7) | (t & 127);
        }
        return i;
    }

    /* renamed from: c */
    public static Pair<Integer, TrackEncryptionBox> m7487c(ParsableByteArray b0Var, int i, int i2) {
        Pair<Integer, TrackEncryptionBox> pair;
        Integer num;
        TrackEncryptionBox nVar;
        int i3;
        int i4;
        byte[] bArr;
        int i5 = b0Var.f26284b;
        while (i5 - i < i2) {
            b0Var.m732E(i5);
            int f = b0Var.m725f();
            C5817h0.m2424s(f > 0, "childAtomSize should be positive");
            if (b0Var.m725f() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                String str = null;
                Integer num2 = null;
                while (i6 - i5 < f) {
                    b0Var.m732E(i6);
                    int f2 = b0Var.m725f();
                    int f3 = b0Var.m725f();
                    if (f3 == 1718775137) {
                        num2 = Integer.valueOf(b0Var.m725f());
                    } else if (f3 == 1935894637) {
                        b0Var.m731F(4);
                        str = b0Var.m714q(4);
                    } else if (f3 == 1935894633) {
                        i8 = i6;
                        i7 = f2;
                    }
                    i6 += f2;
                }
                if ("cenc".equals(str) || "cbc1".equals(str) || "cens".equals(str) || "cbcs".equals(str)) {
                    C5817h0.m2416w(num2, "frma atom is mandatory");
                    C5817h0.m2424s(i8 != -1, "schi atom is mandatory");
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 >= i7) {
                            num = num2;
                            nVar = null;
                            break;
                        }
                        b0Var.m732E(i9);
                        int f4 = b0Var.m725f();
                        if (b0Var.m725f() == 1952804451) {
                            int f5 = (b0Var.m725f() >> 24) & NeuQuant.maxnetpos;
                            b0Var.m731F(1);
                            if (f5 == 0) {
                                b0Var.m731F(1);
                                i4 = 0;
                                i3 = 0;
                            } else {
                                int t = b0Var.m711t();
                                i3 = (t & 240) >> 4;
                                i4 = t & 15;
                            }
                            boolean z = b0Var.m711t() == 1;
                            int t2 = b0Var.m711t();
                            byte[] bArr2 = new byte[16];
                            System.arraycopy(b0Var.f26283a, b0Var.f26284b, bArr2, 0, 16);
                            b0Var.f26284b += 16;
                            if (!z || t2 != 0) {
                                bArr = null;
                            } else {
                                int t3 = b0Var.m711t();
                                byte[] bArr3 = new byte[t3];
                                System.arraycopy(b0Var.f26283a, b0Var.f26284b, bArr3, 0, t3);
                                b0Var.f26284b += t3;
                                bArr = bArr3;
                            }
                            num = num2;
                            nVar = new TrackEncryptionBox(z, str, t2, bArr2, i3, i4, bArr);
                        } else {
                            i9 += f4;
                        }
                    }
                    C5817h0.m2416w(nVar, "tenc atom is mandatory");
                    pair = Pair.create(num, nVar);
                } else {
                    pair = null;
                }
                if (pair != null) {
                    return pair;
                }
            }
            i5 += f;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d7  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static tencent.p339k5.TrackSampleTable m7486d(tencent.p339k5.Track r43, tencent.p339k5.Atom.C2832a r44, tencent.p120d5.GaplessInfoHolder r45) {
        /*
            Method dump skipped, instructions count: 1581
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p339k5.AtomParsers.m7486d(tencent.k5.m, tencent.k5.d$a, tencent.d5.n):tencent.k5.p");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x0a62  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x0ad2  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x0ae0  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x0aff  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x0b04  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x020a  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<tencent.p339k5.TrackSampleTable> m7485e(tencent.p339k5.Atom.C2832a r45, tencent.p120d5.GaplessInfoHolder r46, long r47, tencent.p056b5.DrmInitData r49, boolean r50, boolean r51, tencent.p060b9.Function<tencent.p339k5.Track, tencent.p339k5.Track> r52) {
        /*
            Method dump skipped, instructions count: 2871
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p339k5.AtomParsers.m7485e(tencent.k5.d$a, tencent.d5.n, long, tencent.b5.u, boolean, boolean, tencent.b9.d):java.util.List");
    }
}
