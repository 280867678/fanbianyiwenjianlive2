package com.google.android.exoplayer2.source.hls;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1899j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p129i2.C2041x;
import p063c.p118i.p119a.p120a.p154n2.p163v.C2375j;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2449m0;

/* renamed from: com.google.android.exoplayer2.source.hls.u */
/* loaded from: classes.dex */
public final class C4317u implements AbstractC1899j {

    /* renamed from: a */
    private static final Pattern f16328a = Pattern.compile("LOCAL:([^,]+)");

    /* renamed from: b */
    private static final Pattern f16329b = Pattern.compile("MPEGTS:(-?\\d+)");

    /* renamed from: c */
    private final String f16330c;

    /* renamed from: d */
    private final C2449m0 f16331d;

    /* renamed from: f */
    private AbstractC1944l f16333f;

    /* renamed from: h */
    private int f16335h;

    /* renamed from: e */
    private final C2419b0 f16332e = new C2419b0();

    /* renamed from: g */
    private byte[] f16334g = new byte[1024];

    public C4317u(String str, C2449m0 c2449m0) {
        this.f16330c = str;
        this.f16331d = c2449m0;
    }

    @RequiresNonNull({"output"})
    /* renamed from: a */
    private AbstractC1849b0 m18742a(long j) {
        AbstractC1849b0 mo7663f = this.f16333f.mo7663f(0, 3);
        mo7663f.mo7626e(new C2503v0.C2505b().mo9076e0("text/vtt").mo9067V(this.f16330c).mo9080i0(j).mo9050E());
        this.f16333f.mo7665o();
        return mo7663f;
    }

    @RequiresNonNull({"output"})
    /* renamed from: d */
    private void m18743d() {
        C2419b0 c2419b0 = new C2419b0(this.f16334g);
        C2375j.m11492e(c2419b0);
        long j = 0;
        long j2 = 0;
        for (String mo8882p = c2419b0.mo8882p(); !TextUtils.isEmpty(mo8882p); mo8882p = c2419b0.mo8882p()) {
            if (mo8882p.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher = f16328a.matcher(mo8882p);
                if (!matcher.find()) {
                    throw new C1834h1(mo8882p.length() != 0 ? "X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(mo8882p) : new String("X-TIMESTAMP-MAP doesn't contain local timestamp: "));
                }
                Matcher matcher2 = f16329b.matcher(mo8882p);
                if (!matcher2.find()) {
                    throw new C1834h1(mo8882p.length() != 0 ? "X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(mo8882p) : new String("X-TIMESTAMP-MAP doesn't contain media timestamp: "));
                }
                j2 = C2375j.m11491d((String) C2427f.m11766e(matcher.group(1)));
                j = C2449m0.m11861f(Long.parseLong((String) C2427f.m11766e(matcher2.group(1))));
            }
        }
        Matcher m11488a = C2375j.m11488a(c2419b0);
        if (m11488a == null) {
            m18742a(0L);
            return;
        }
        long m11491d = C2375j.m11491d((String) C2427f.m11766e(m11488a.group(1)));
        long mo8956b = this.f16331d.mo8956b(C2449m0.m11863j((j + m11491d) - j2));
        AbstractC1849b0 m18742a = m18742a(mo8956b - m11491d);
        this.f16332e.mo8863N(this.f16334g, this.f16335h);
        m18742a.mo7624c(this.f16332e, this.f16335h);
        m18742a.mo7625d(mo8956b, 1, this.f16335h, 0, null);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: b */
    public void mo7636b(AbstractC1944l abstractC1944l) {
        this.f16333f = abstractC1944l;
        abstractC1944l.mo7664i(new AbstractC2042y.C2044b(-9223372036854775807L));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: c */
    public void mo7637c(long j, long j2) {
        throw new IllegalStateException();
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: e */
    public boolean mo7638e(AbstractC1910k abstractC1910k) {
        abstractC1910k.mo7644e(this.f16334g, 0, 6, false);
        this.f16332e.mo8863N(this.f16334g, 6);
        if (C2375j.m11489b(this.f16332e)) {
            return true;
        }
        abstractC1910k.mo7644e(this.f16334g, 6, 3, false);
        this.f16332e.mo8863N(this.f16334g, 9);
        return C2375j.m11489b(this.f16332e);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: g */
    public int mo7639g(AbstractC1910k abstractC1910k, C2041x c2041x) {
        C2427f.m11766e(this.f16333f);
        int mo7642b = (int) abstractC1910k.mo7642b();
        int i = this.f16335h;
        byte[] bArr = this.f16334g;
        if (i == bArr.length) {
            this.f16334g = Arrays.copyOf(bArr, ((mo7642b != -1 ? mo7642b : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f16334g;
        int i2 = this.f16335h;
        int read = abstractC1910k.read(bArr2, i2, bArr2.length - i2);
        if (read != -1) {
            int i3 = this.f16335h + read;
            this.f16335h = i3;
            if (mo7642b == -1 || i3 != mo7642b) {
                return 0;
            }
        }
        m18743d();
        return -1;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    public void release() {
    }
}
