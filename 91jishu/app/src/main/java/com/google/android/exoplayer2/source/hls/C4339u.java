package com.google.android.exoplayer2.source.hls;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1917j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C2059x;
import p063c.p118i.p119a.p120a.p154n2.p163v.C2393j;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2467m0;

/* renamed from: com.google.android.exoplayer2.source.hls.u */
/* loaded from: classes.dex */
public final class C4339u implements AbstractC1917j {

    /* renamed from: a */
    private static final Pattern f16341a = Pattern.compile("LOCAL:([^,]+)");

    /* renamed from: b */
    private static final Pattern f16342b = Pattern.compile("MPEGTS:(-?\\d+)");

    /* renamed from: c */
    private final String f16343c;

    /* renamed from: d */
    private final C2467m0 f16344d;

    /* renamed from: f */
    private AbstractC1962l f16346f;

    /* renamed from: h */
    private int f16348h;

    /* renamed from: e */
    private final C2437b0 f16345e = new C2437b0();

    /* renamed from: g */
    private byte[] f16347g = new byte[1024];

    public C4339u(String str, C2467m0 c2467m0) {
        this.f16343c = str;
        this.f16344d = c2467m0;
    }

    @RequiresNonNull({"output"})
    /* renamed from: a */
    private AbstractC1867b0 m11862a(long j) {
        AbstractC1867b0 mo11906f = this.f16346f.mo11906f(0, 3);
        mo11906f.mo11880e(new C2521v0.C2523b().m17007e0("text/vtt").m17021V(this.f16343c).m16999i0(j).m17038E());
        this.f16346f.mo11894o();
        return mo11906f;
    }

    @RequiresNonNull({"output"})
    /* renamed from: d */
    private void m11859d() {
        C2437b0 c2437b0 = new C2437b0(this.f16347g);
        C2393j.m17790e(c2437b0);
        long j = 0;
        long j2 = 0;
        for (String m17592p = c2437b0.m17592p(); !TextUtils.isEmpty(m17592p); m17592p = c2437b0.m17592p()) {
            if (m17592p.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher = f16341a.matcher(m17592p);
                if (!matcher.find()) {
                    throw new C1852h1(m17592p.length() != 0 ? "X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(m17592p) : new String("X-TIMESTAMP-MAP doesn't contain local timestamp: "));
                }
                Matcher matcher2 = f16342b.matcher(m17592p);
                if (!matcher2.find()) {
                    throw new C1852h1(m17592p.length() != 0 ? "X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(m17592p) : new String("X-TIMESTAMP-MAP doesn't contain media timestamp: "));
                }
                j2 = C2393j.m17791d((String) C2445f.m17560e(matcher.group(1)));
                j = C2467m0.m17483f(Long.parseLong((String) C2445f.m17560e(matcher2.group(1))));
            }
        }
        Matcher m17794a = C2393j.m17794a(c2437b0);
        if (m17794a == null) {
            m11862a(0L);
            return;
        }
        long m17791d = C2393j.m17791d((String) C2445f.m17560e(m17794a.group(1)));
        long m17487b = this.f16344d.m17487b(C2467m0.m17479j((j + m17791d) - j2));
        AbstractC1867b0 m11862a = m11862a(m17487b - m17791d);
        this.f16345e.m17611N(this.f16347g, this.f16348h);
        m11862a.mo11881c(this.f16345e, this.f16348h);
        m11862a.mo11875d(m17487b, 1, this.f16348h, 0, null);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: b */
    public void mo11861b(AbstractC1962l abstractC1962l) {
        this.f16346f = abstractC1962l;
        abstractC1962l.mo11902i(new AbstractC2060y.C2062b(-9223372036854775807L));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: c */
    public void mo11860c(long j, long j2) {
        throw new IllegalStateException();
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: e */
    public boolean mo11858e(AbstractC1928k abstractC1928k) {
        abstractC1928k.mo18897e(this.f16347g, 0, 6, false);
        this.f16345e.m17611N(this.f16347g, 6);
        if (C2393j.m17793b(this.f16345e)) {
            return true;
        }
        abstractC1928k.mo18897e(this.f16347g, 6, 3, false);
        this.f16345e.m17611N(this.f16347g, 9);
        return C2393j.m17793b(this.f16345e);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: g */
    public int mo11857g(AbstractC1928k abstractC1928k, C2059x c2059x) {
        C2445f.m17560e(this.f16346f);
        int mo18899b = (int) abstractC1928k.mo18899b();
        int i = this.f16348h;
        byte[] bArr = this.f16347g;
        if (i == bArr.length) {
            this.f16347g = Arrays.copyOf(bArr, ((mo18899b != -1 ? mo18899b : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f16347g;
        int i2 = this.f16348h;
        int read = abstractC1928k.read(bArr2, i2, bArr2.length - i2);
        if (read != -1) {
            int i3 = this.f16348h + read;
            this.f16348h = i3;
            if (mo18899b == -1 || i3 != mo18899b) {
                return 0;
            }
        }
        m11859d();
        return -1;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    public void release() {
    }
}
