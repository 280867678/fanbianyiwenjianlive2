package com.p137d.p138a.p140b;

import com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.d.a.b.h */
/* loaded from: classes2.dex */
public class C4333h extends AbstractC7412b {

    /* renamed from: a */
    public static final String f12699a = "tscl";

    /* renamed from: b */
    int f12700b;

    /* renamed from: c */
    int f12701c;

    /* renamed from: d */
    boolean f12702d;

    /* renamed from: e */
    int f12703e;

    /* renamed from: f */
    long f12704f;

    /* renamed from: g */
    long f12705g;

    /* renamed from: h */
    int f12706h;

    /* renamed from: i */
    int f12707i;

    /* renamed from: j */
    int f12708j;

    /* renamed from: k */
    int f12709k;

    /* renamed from: l */
    int f12710l;

    @Override // com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b
    /* renamed from: a */
    public String mo45296a() {
        return f12699a;
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b
    /* renamed from: f */
    public int mo45334f() {
        return 20;
    }

    /* renamed from: c */
    public int m56096c() {
        return this.f12700b;
    }

    /* renamed from: a */
    public void m56101a(int i) {
        this.f12700b = i;
    }

    /* renamed from: d */
    public int m56094d() {
        return this.f12701c;
    }

    /* renamed from: b */
    public void m56098b(int i) {
        this.f12701c = i;
    }

    /* renamed from: e */
    public boolean m56092e() {
        return this.f12702d;
    }

    /* renamed from: a */
    public void m56099a(boolean z) {
        this.f12702d = z;
    }

    /* renamed from: g */
    public int m56089g() {
        return this.f12703e;
    }

    /* renamed from: c */
    public void m56095c(int i) {
        this.f12703e = i;
    }

    /* renamed from: h */
    public long m56087h() {
        return this.f12704f;
    }

    /* renamed from: a */
    public void m56100a(long j) {
        this.f12704f = j;
    }

    /* renamed from: i */
    public long m56085i() {
        return this.f12705g;
    }

    /* renamed from: b */
    public void m56097b(long j) {
        this.f12705g = j;
    }

    /* renamed from: j */
    public int m56084j() {
        return this.f12706h;
    }

    /* renamed from: d */
    public void m56093d(int i) {
        this.f12706h = i;
    }

    /* renamed from: k */
    public int m56083k() {
        return this.f12707i;
    }

    /* renamed from: e */
    public void m56091e(int i) {
        this.f12707i = i;
    }

    /* renamed from: l */
    public int m56082l() {
        return this.f12708j;
    }

    /* renamed from: f */
    public void m56090f(int i) {
        this.f12708j = i;
    }

    /* renamed from: m */
    public int m56081m() {
        return this.f12709k;
    }

    /* renamed from: g */
    public void m56088g(int i) {
        this.f12709k = i;
    }

    /* renamed from: n */
    public int m56080n() {
        return this.f12710l;
    }

    /* renamed from: h */
    public void m56086h(int i) {
        this.f12710l = i;
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b
    /* renamed from: a */
    public void mo45295a(ByteBuffer byteBuffer) {
        this.f12700b = C3928g.m57276f(byteBuffer);
        int f = C3928g.m57276f(byteBuffer);
        this.f12701c = (f & 192) >> 6;
        this.f12702d = (f & 32) > 0;
        this.f12703e = f & 31;
        this.f12704f = C3928g.m57280b(byteBuffer);
        this.f12705g = C3928g.m57268n(byteBuffer);
        this.f12706h = C3928g.m57276f(byteBuffer);
        this.f12707i = C3928g.m57278d(byteBuffer);
        this.f12708j = C3928g.m57278d(byteBuffer);
        this.f12709k = C3928g.m57276f(byteBuffer);
        this.f12710l = C3928g.m57278d(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b
    /* renamed from: b */
    public ByteBuffer mo45292b() {
        ByteBuffer allocate = ByteBuffer.allocate(20);
        C3930i.m57254d(allocate, this.f12700b);
        C3930i.m57254d(allocate, (this.f12701c << 6) + (this.f12702d ? 32 : 0) + this.f12703e);
        C3930i.m57260b(allocate, this.f12704f);
        C3930i.m57253d(allocate, this.f12705g);
        C3930i.m57254d(allocate, this.f12706h);
        C3930i.m57261b(allocate, this.f12707i);
        C3930i.m57261b(allocate, this.f12708j);
        C3930i.m57254d(allocate, this.f12709k);
        C3930i.m57261b(allocate, this.f12710l);
        return (ByteBuffer) allocate.rewind();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C4333h hVar = (C4333h) obj;
        return this.f12700b == hVar.f12700b && this.f12708j == hVar.f12708j && this.f12710l == hVar.f12710l && this.f12709k == hVar.f12709k && this.f12707i == hVar.f12707i && this.f12705g == hVar.f12705g && this.f12706h == hVar.f12706h && this.f12704f == hVar.f12704f && this.f12703e == hVar.f12703e && this.f12701c == hVar.f12701c && this.f12702d == hVar.f12702d;
    }

    public int hashCode() {
        long j = this.f12704f;
        long j2 = this.f12705g;
        return (((((((((((((((((((this.f12700b * 31) + this.f12701c) * 31) + (this.f12702d ? 1 : 0)) * 31) + this.f12703e) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.f12706h) * 31) + this.f12707i) * 31) + this.f12708j) * 31) + this.f12709k) * 31) + this.f12710l;
    }

    public String toString() {
        return "TemporalLayerSampleGroup{temporalLayerId=" + this.f12700b + ", tlprofile_space=" + this.f12701c + ", tltier_flag=" + this.f12702d + ", tlprofile_idc=" + this.f12703e + ", tlprofile_compatibility_flags=" + this.f12704f + ", tlconstraint_indicator_flags=" + this.f12705g + ", tllevel_idc=" + this.f12706h + ", tlMaxBitRate=" + this.f12707i + ", tlAvgBitRate=" + this.f12708j + ", tlConstantFrameRate=" + this.f12709k + ", tlAvgFrameRate=" + this.f12710l + '}';
    }
}
