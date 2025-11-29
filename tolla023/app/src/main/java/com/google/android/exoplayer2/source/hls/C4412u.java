package com.google.android.exoplayer2.source.hls;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1941j;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p131i2.C2083x;
import p063c.p120j.p121a.p122a.p156n2.p165v.C2417j;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2491m0;

/* renamed from: com.google.android.exoplayer2.source.hls.u */
/* loaded from: classes.dex */
public final class C4412u implements AbstractC1941j {

    /* renamed from: a */
    private static final Pattern f16514a = Pattern.compile("LOCAL:([^,]+)");

    /* renamed from: b */
    private static final Pattern f16515b = Pattern.compile("MPEGTS:(-?\\d+)");

    /* renamed from: c */
    private final String f16516c;

    /* renamed from: d */
    private final C2491m0 f16517d;

    /* renamed from: f */
    private AbstractC1986l f16519f;

    /* renamed from: h */
    private int f16521h;

    /* renamed from: e */
    private final C2461b0 f16518e = new C2461b0();

    /* renamed from: g */
    private byte[] f16520g = new byte[1024];

    public C4412u(String str, C2491m0 c2491m0) {
        this.f16516c = str;
        this.f16517d = c2491m0;
    }

    @RequiresNonNull({"output"})
    /* renamed from: a */
    private AbstractC1891b0 m12772a(long j) {
        AbstractC1891b0 mo12816f = this.f16519f.mo12816f(0, 3);
        mo12816f.mo12790e(new C2545v0.C2547b().m18014e0("text/vtt").m18028V(this.f16516c).m18006i0(j).m18045E());
        this.f16519f.mo12804o();
        return mo12816f;
    }

    @RequiresNonNull({"output"})
    /* renamed from: d */
    private void m12769d() {
        C2461b0 c2461b0 = new C2461b0(this.f16520g);
        C2417j.m18797e(c2461b0);
        long j = 0;
        long j2 = 0;
        for (String m18599p = c2461b0.m18599p(); !TextUtils.isEmpty(m18599p); m18599p = c2461b0.m18599p()) {
            if (m18599p.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher = f16514a.matcher(m18599p);
                if (!matcher.find()) {
                    throw new C1876h1(m18599p.length() != 0 ? "X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(m18599p) : new String("X-TIMESTAMP-MAP doesn't contain local timestamp: "));
                }
                Matcher matcher2 = f16515b.matcher(m18599p);
                if (!matcher2.find()) {
                    throw new C1876h1(m18599p.length() != 0 ? "X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(m18599p) : new String("X-TIMESTAMP-MAP doesn't contain media timestamp: "));
                }
                j2 = C2417j.m18798d((String) C2469f.m18567e(matcher.group(1)));
                j = C2491m0.m18490f(Long.parseLong((String) C2469f.m18567e(matcher2.group(1))));
            }
        }
        Matcher m18801a = C2417j.m18801a(c2461b0);
        if (m18801a == null) {
            m12772a(0L);
            return;
        }
        long m18798d = C2417j.m18798d((String) C2469f.m18567e(m18801a.group(1)));
        long m18494b = this.f16517d.m18494b(C2491m0.m18486j((j + m18798d) - j2));
        AbstractC1891b0 m12772a = m12772a(m18494b - m18798d);
        this.f16518e.m18618N(this.f16520g, this.f16521h);
        m12772a.mo12791c(this.f16518e, this.f16521h);
        m12772a.mo12785d(m18494b, 1, this.f16521h, 0, null);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: b */
    public void mo12771b(AbstractC1986l abstractC1986l) {
        this.f16519f = abstractC1986l;
        abstractC1986l.mo12812i(new AbstractC2084y.C2086b(-9223372036854775807L));
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: c */
    public void mo12770c(long j, long j2) {
        throw new IllegalStateException();
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: e */
    public boolean mo12768e(AbstractC1952k abstractC1952k) {
        abstractC1952k.mo19904e(this.f16520g, 0, 6, false);
        this.f16518e.m18618N(this.f16520g, 6);
        if (C2417j.m18800b(this.f16518e)) {
            return true;
        }
        abstractC1952k.mo19904e(this.f16520g, 6, 3, false);
        this.f16518e.m18618N(this.f16520g, 9);
        return C2417j.m18800b(this.f16518e);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: g */
    public int mo12767g(AbstractC1952k abstractC1952k, C2083x c2083x) {
        C2469f.m18567e(this.f16519f);
        int mo19906b = (int) abstractC1952k.mo19906b();
        int i = this.f16521h;
        byte[] bArr = this.f16520g;
        if (i == bArr.length) {
            this.f16520g = Arrays.copyOf(bArr, ((mo19906b != -1 ? mo19906b : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f16520g;
        int i2 = this.f16521h;
        int read = abstractC1952k.read(bArr2, i2, bArr2.length - i2);
        if (read != -1) {
            int i3 = this.f16521h + read;
            this.f16521h = i3;
            if (mo19906b == -1 || i3 != mo19906b) {
                return 0;
            }
        }
        m12769d();
        return -1;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    public void release() {
    }
}
