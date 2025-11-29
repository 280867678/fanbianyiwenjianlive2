package com.p137d.p138a.p140b;

import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;

/* renamed from: com.d.a.b.d */
/* loaded from: classes2.dex */
public class C4328d {

    /* renamed from: A */
    boolean f12659A;

    /* renamed from: a */
    int f12660a;

    /* renamed from: b */
    int f12661b;

    /* renamed from: c */
    boolean f12662c;

    /* renamed from: d */
    int f12663d;

    /* renamed from: e */
    long f12664e;

    /* renamed from: f */
    long f12665f;

    /* renamed from: g */
    int f12666g;

    /* renamed from: i */
    int f12668i;

    /* renamed from: k */
    int f12670k;

    /* renamed from: m */
    int f12672m;

    /* renamed from: o */
    int f12674o;

    /* renamed from: q */
    int f12676q;

    /* renamed from: r */
    int f12677r;

    /* renamed from: s */
    int f12678s;

    /* renamed from: t */
    int f12679t;

    /* renamed from: u */
    boolean f12680u;

    /* renamed from: v */
    int f12681v;

    /* renamed from: x */
    boolean f12683x;

    /* renamed from: y */
    boolean f12684y;

    /* renamed from: z */
    boolean f12685z;

    /* renamed from: h */
    int f12667h = 15;

    /* renamed from: j */
    int f12669j = 63;

    /* renamed from: l */
    int f12671l = 63;

    /* renamed from: n */
    int f12673n = 31;

    /* renamed from: p */
    int f12675p = 31;

    /* renamed from: w */
    List<C4329a> f12682w = new ArrayList();

    /* renamed from: a */
    public void m56157a(ByteBuffer byteBuffer) {
        this.f12660a = C3928g.m57276f(byteBuffer);
        int f = C3928g.m57276f(byteBuffer);
        this.f12661b = (f & 192) >> 6;
        this.f12662c = (f & 32) > 0;
        this.f12663d = f & 31;
        this.f12664e = C3928g.m57280b(byteBuffer);
        this.f12665f = C3928g.m57268n(byteBuffer);
        this.f12683x = ((this.f12665f >> 44) & 8) > 0;
        this.f12684y = ((this.f12665f >> 44) & 4) > 0;
        this.f12685z = ((this.f12665f >> 44) & 2) > 0;
        this.f12659A = ((this.f12665f >> 44) & 1) > 0;
        this.f12665f &= 140737488355327L;
        this.f12666g = C3928g.m57276f(byteBuffer);
        int d = C3928g.m57278d(byteBuffer);
        this.f12667h = (61440 & d) >> 12;
        this.f12668i = d & 4095;
        int f2 = C3928g.m57276f(byteBuffer);
        this.f12669j = (f2 & 252) >> 2;
        this.f12670k = f2 & 3;
        int f3 = C3928g.m57276f(byteBuffer);
        this.f12671l = (f3 & 252) >> 2;
        this.f12672m = f3 & 3;
        int f4 = C3928g.m57276f(byteBuffer);
        this.f12673n = (f4 & 248) >> 3;
        this.f12674o = f4 & 7;
        int f5 = C3928g.m57276f(byteBuffer);
        this.f12675p = (f5 & 248) >> 3;
        this.f12676q = f5 & 7;
        this.f12677r = C3928g.m57278d(byteBuffer);
        int f6 = C3928g.m57276f(byteBuffer);
        this.f12678s = (f6 & 192) >> 6;
        this.f12679t = (f6 & 56) >> 3;
        this.f12680u = (f6 & 4) > 0;
        this.f12681v = f6 & 3;
        int f7 = C3928g.m57276f(byteBuffer);
        this.f12682w = new ArrayList();
        for (int i = 0; i < f7; i++) {
            C4329a aVar = new C4329a();
            int f8 = C3928g.m57276f(byteBuffer);
            aVar.f12686a = (f8 & 128) > 0;
            aVar.f12687b = (f8 & 64) > 0;
            aVar.f12688c = f8 & 63;
            int d2 = C3928g.m57278d(byteBuffer);
            aVar.f12689d = new ArrayList();
            for (int i2 = 0; i2 < d2; i2++) {
                byte[] bArr = new byte[C3928g.m57278d(byteBuffer)];
                byteBuffer.get(bArr);
                aVar.f12689d.add(bArr);
            }
            this.f12682w.add(aVar);
        }
    }

    /* renamed from: b */
    public void m56151b(ByteBuffer byteBuffer) {
        C3930i.m57254d(byteBuffer, this.f12660a);
        C3930i.m57254d(byteBuffer, (this.f12661b << 6) + (this.f12662c ? 32 : 0) + this.f12663d);
        C3930i.m57260b(byteBuffer, this.f12664e);
        long j = this.f12665f;
        if (this.f12683x) {
            j |= 140737488355328L;
        }
        if (this.f12684y) {
            j |= 70368744177664L;
        }
        if (this.f12685z) {
            j |= 35184372088832L;
        }
        if (this.f12659A) {
            j |= 17592186044416L;
        }
        C3930i.m57253d(byteBuffer, j);
        C3930i.m57254d(byteBuffer, this.f12666g);
        C3930i.m57261b(byteBuffer, (this.f12667h << 12) + this.f12668i);
        C3930i.m57254d(byteBuffer, (this.f12669j << 2) + this.f12670k);
        C3930i.m57254d(byteBuffer, (this.f12671l << 2) + this.f12672m);
        C3930i.m57254d(byteBuffer, (this.f12673n << 3) + this.f12674o);
        C3930i.m57254d(byteBuffer, (this.f12675p << 3) + this.f12676q);
        C3930i.m57261b(byteBuffer, this.f12677r);
        C3930i.m57254d(byteBuffer, (this.f12678s << 6) + (this.f12679t << 3) + (this.f12680u ? 4 : 0) + this.f12681v);
        C3930i.m57254d(byteBuffer, this.f12682w.size());
        for (C4329a aVar : this.f12682w) {
            C3930i.m57254d(byteBuffer, (aVar.f12686a ? 128 : 0) + (aVar.f12687b ? 64 : 0) + aVar.f12688c);
            C3930i.m57261b(byteBuffer, aVar.f12689d.size());
            for (byte[] bArr : aVar.f12689d) {
                C3930i.m57261b(byteBuffer, bArr.length);
                byteBuffer.put(bArr);
            }
        }
    }

    /* renamed from: a */
    public int m56160a() {
        int i = 23;
        for (C4329a aVar : this.f12682w) {
            i += 3;
            for (byte[] bArr : aVar.f12689d) {
                i = i + 2 + bArr.length;
            }
        }
        return i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C4328d dVar = (C4328d) obj;
        if (this.f12677r != dVar.f12677r || this.f12676q != dVar.f12676q || this.f12674o != dVar.f12674o || this.f12672m != dVar.f12672m || this.f12660a != dVar.f12660a || this.f12678s != dVar.f12678s || this.f12665f != dVar.f12665f || this.f12666g != dVar.f12666g || this.f12664e != dVar.f12664e || this.f12663d != dVar.f12663d || this.f12661b != dVar.f12661b || this.f12662c != dVar.f12662c || this.f12681v != dVar.f12681v || this.f12668i != dVar.f12668i || this.f12679t != dVar.f12679t || this.f12670k != dVar.f12670k || this.f12667h != dVar.f12667h || this.f12669j != dVar.f12669j || this.f12671l != dVar.f12671l || this.f12673n != dVar.f12673n || this.f12675p != dVar.f12675p || this.f12680u != dVar.f12680u) {
            return false;
        }
        List<C4329a> list = this.f12682w;
        return list == null ? dVar.f12682w == null : list.equals(dVar.f12682w);
    }

    public int hashCode() {
        long j = this.f12664e;
        long j2 = this.f12665f;
        int i = ((((((((((((((((((((((((((((((((((((((((((this.f12660a * 31) + this.f12661b) * 31) + (this.f12662c ? 1 : 0)) * 31) + this.f12663d) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.f12666g) * 31) + this.f12667h) * 31) + this.f12668i) * 31) + this.f12669j) * 31) + this.f12670k) * 31) + this.f12671l) * 31) + this.f12672m) * 31) + this.f12673n) * 31) + this.f12674o) * 31) + this.f12675p) * 31) + this.f12676q) * 31) + this.f12677r) * 31) + this.f12678s) * 31) + this.f12679t) * 31) + (this.f12680u ? 1 : 0)) * 31) + this.f12681v) * 31;
        List<C4329a> list = this.f12682w;
        return i + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String str;
        String str2;
        String str3;
        String str4;
        StringBuilder sb = new StringBuilder();
        sb.append("HEVCDecoderConfigurationRecord{configurationVersion=");
        sb.append(this.f12660a);
        sb.append(", general_profile_space=");
        sb.append(this.f12661b);
        sb.append(", general_tier_flag=");
        sb.append(this.f12662c);
        sb.append(", general_profile_idc=");
        sb.append(this.f12663d);
        sb.append(", general_profile_compatibility_flags=");
        sb.append(this.f12664e);
        sb.append(", general_constraint_indicator_flags=");
        sb.append(this.f12665f);
        sb.append(", general_level_idc=");
        sb.append(this.f12666g);
        String str5 = "";
        if (this.f12667h != 15) {
            str = ", reserved1=" + this.f12667h;
        } else {
            str = str5;
        }
        sb.append(str);
        sb.append(", min_spatial_segmentation_idc=");
        sb.append(this.f12668i);
        if (this.f12669j != 63) {
            str2 = ", reserved2=" + this.f12669j;
        } else {
            str2 = str5;
        }
        sb.append(str2);
        sb.append(", parallelismType=");
        sb.append(this.f12670k);
        if (this.f12671l != 63) {
            str3 = ", reserved3=" + this.f12671l;
        } else {
            str3 = str5;
        }
        sb.append(str3);
        sb.append(", chromaFormat=");
        sb.append(this.f12672m);
        if (this.f12673n != 31) {
            str4 = ", reserved4=" + this.f12673n;
        } else {
            str4 = str5;
        }
        sb.append(str4);
        sb.append(", bitDepthLumaMinus8=");
        sb.append(this.f12674o);
        if (this.f12675p != 31) {
            str5 = ", reserved5=" + this.f12675p;
        }
        sb.append(str5);
        sb.append(", bitDepthChromaMinus8=");
        sb.append(this.f12676q);
        sb.append(", avgFrameRate=");
        sb.append(this.f12677r);
        sb.append(", constantFrameRate=");
        sb.append(this.f12678s);
        sb.append(", numTemporalLayers=");
        sb.append(this.f12679t);
        sb.append(", temporalIdNested=");
        sb.append(this.f12680u);
        sb.append(", lengthSizeMinusOne=");
        sb.append(this.f12681v);
        sb.append(", arrays=");
        sb.append(this.f12682w);
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: b */
    public int m56154b() {
        return this.f12660a;
    }

    /* renamed from: a */
    public void m56159a(int i) {
        this.f12660a = i;
    }

    /* renamed from: c */
    public int m56149c() {
        return this.f12661b;
    }

    /* renamed from: b */
    public void m56153b(int i) {
        this.f12661b = i;
    }

    /* renamed from: d */
    public boolean m56146d() {
        return this.f12662c;
    }

    /* renamed from: a */
    public void m56155a(boolean z) {
        this.f12662c = z;
    }

    /* renamed from: e */
    public int m56143e() {
        return this.f12663d;
    }

    /* renamed from: c */
    public void m56148c(int i) {
        this.f12663d = i;
    }

    /* renamed from: f */
    public long m56140f() {
        return this.f12664e;
    }

    /* renamed from: a */
    public void m56158a(long j) {
        this.f12664e = j;
    }

    /* renamed from: g */
    public long m56137g() {
        return this.f12665f;
    }

    /* renamed from: b */
    public void m56152b(long j) {
        this.f12665f = j;
    }

    /* renamed from: h */
    public int m56135h() {
        return this.f12666g;
    }

    /* renamed from: d */
    public void m56145d(int i) {
        this.f12666g = i;
    }

    /* renamed from: i */
    public int m56133i() {
        return this.f12668i;
    }

    /* renamed from: e */
    public void m56142e(int i) {
        this.f12668i = i;
    }

    /* renamed from: j */
    public int m56131j() {
        return this.f12670k;
    }

    /* renamed from: f */
    public void m56139f(int i) {
        this.f12670k = i;
    }

    /* renamed from: k */
    public int m56129k() {
        return this.f12672m;
    }

    /* renamed from: g */
    public void m56136g(int i) {
        this.f12672m = i;
    }

    /* renamed from: l */
    public int m56127l() {
        return this.f12674o;
    }

    /* renamed from: h */
    public void m56134h(int i) {
        this.f12674o = i;
    }

    /* renamed from: m */
    public int m56125m() {
        return this.f12676q;
    }

    /* renamed from: i */
    public void m56132i(int i) {
        this.f12676q = i;
    }

    /* renamed from: n */
    public int m56123n() {
        return this.f12677r;
    }

    /* renamed from: j */
    public void m56130j(int i) {
        this.f12677r = i;
    }

    /* renamed from: o */
    public int m56122o() {
        return this.f12679t;
    }

    /* renamed from: k */
    public void m56128k(int i) {
        this.f12679t = i;
    }

    /* renamed from: p */
    public int m56121p() {
        return this.f12681v;
    }

    /* renamed from: l */
    public void m56126l(int i) {
        this.f12681v = i;
    }

    /* renamed from: q */
    public boolean m56120q() {
        return this.f12680u;
    }

    /* renamed from: b */
    public void m56150b(boolean z) {
        this.f12680u = z;
    }

    /* renamed from: r */
    public int m56119r() {
        return this.f12678s;
    }

    /* renamed from: m */
    public void m56124m(int i) {
        this.f12678s = i;
    }

    /* renamed from: s */
    public List<C4329a> m56118s() {
        return this.f12682w;
    }

    /* renamed from: a */
    public void m56156a(List<C4329a> list) {
        this.f12682w = list;
    }

    /* renamed from: t */
    public boolean m56117t() {
        return this.f12683x;
    }

    /* renamed from: c */
    public void m56147c(boolean z) {
        this.f12683x = z;
    }

    /* renamed from: u */
    public boolean m56116u() {
        return this.f12684y;
    }

    /* renamed from: d */
    public void m56144d(boolean z) {
        this.f12684y = z;
    }

    /* renamed from: v */
    public boolean m56115v() {
        return this.f12685z;
    }

    /* renamed from: e */
    public void m56141e(boolean z) {
        this.f12685z = z;
    }

    /* renamed from: w */
    public boolean m56114w() {
        return this.f12659A;
    }

    /* renamed from: f */
    public void m56138f(boolean z) {
        this.f12659A = z;
    }

    /* renamed from: com.d.a.b.d$a */
    /* loaded from: classes2.dex */
    public static class C4329a {

        /* renamed from: a */
        public boolean f12686a;

        /* renamed from: b */
        public boolean f12687b;

        /* renamed from: c */
        public int f12688c;

        /* renamed from: d */
        public List<byte[]> f12689d;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C4329a aVar = (C4329a) obj;
            if (this.f12686a != aVar.f12686a || this.f12688c != aVar.f12688c || this.f12687b != aVar.f12687b) {
                return false;
            }
            ListIterator<byte[]> listIterator = this.f12689d.listIterator();
            ListIterator<byte[]> listIterator2 = aVar.f12689d.listIterator();
            while (listIterator.hasNext() && listIterator2.hasNext()) {
                byte[] next = listIterator.next();
                byte[] next2 = listIterator2.next();
                if (next == null) {
                    if (next2 != null) {
                        return false;
                    }
                } else if (!Arrays.equals(next, next2)) {
                    return false;
                }
            }
            return !listIterator.hasNext() && !listIterator2.hasNext();
        }

        public int hashCode() {
            int i = (((((this.f12686a ? 1 : 0) * 31) + (this.f12687b ? 1 : 0)) * 31) + this.f12688c) * 31;
            List<byte[]> list = this.f12689d;
            return i + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            return "Array{nal_unit_type=" + this.f12688c + ", reserved=" + this.f12687b + ", array_completeness=" + this.f12686a + ", num_nals=" + this.f12689d.size() + '}';
        }
    }
}
