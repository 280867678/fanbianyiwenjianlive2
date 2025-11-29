package com.google.android.exoplayer2.source.dash.p320l;

import android.net.Uri;
import com.google.android.exoplayer2.source.dash.AbstractC4248f;
import com.google.android.exoplayer2.source.dash.p320l.AbstractC4273j;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.C2503v0;

/* renamed from: com.google.android.exoplayer2.source.dash.l.i */
/* loaded from: classes.dex */
public abstract class AbstractC4269i {

    /* renamed from: a */
    public final long f16087a;

    /* renamed from: b */
    public final C2503v0 f16088b;

    /* renamed from: c */
    public final String f16089c;

    /* renamed from: d */
    public final long f16090d;

    /* renamed from: e */
    public final List<C4264d> f16091e;

    /* renamed from: f */
    private final C4268h f16092f;

    /* renamed from: com.google.android.exoplayer2.source.dash.l.i$b */
    /* loaded from: classes.dex */
    public static class C4271b extends AbstractC4269i implements AbstractC4248f {

        /* renamed from: g */
        final AbstractC4273j.AbstractC4274a f16093g;

        public C4271b(long j, C2503v0 c2503v0, String str, AbstractC4273j.AbstractC4274a abstractC4274a, List<C4264d> list) {
            super(j, c2503v0, str, abstractC4274a, list);
            this.f16093g = abstractC4274a;
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4248f
        /* renamed from: a */
        public long mo15055a(long j) {
            return this.f16093g.mo15167j(j);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4248f
        /* renamed from: b */
        public long mo15056b(long j, long j2) {
            return this.f16093g.mo15165h(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4248f
        /* renamed from: c */
        public long mo15057c(long j, long j2) {
            return this.f16093g.mo15161d(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4248f
        /* renamed from: d */
        public long mo15058d(long j, long j2) {
            return this.f16093g.mo15163f(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4248f
        /* renamed from: e */
        public C4268h mo15059e(long j) {
            return this.f16093g.mo15168k(this, j);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4248f
        /* renamed from: f */
        public long mo15060f(long j, long j2) {
            return this.f16093g.mo15166i(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4248f
        /* renamed from: g */
        public boolean mo15061g() {
            return this.f16093g.mo15169l();
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4248f
        /* renamed from: h */
        public long mo15062h() {
            return this.f16093g.mo15162e();
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4248f
        /* renamed from: i */
        public int mo15063i(long j) {
            return this.f16093g.mo15164g(j);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4248f
        /* renamed from: j */
        public int mo15064j(long j, long j2) {
            return this.f16093g.mo15160c(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.p320l.AbstractC4269i
        /* renamed from: k */
        public String mo15154k() {
            return null;
        }

        @Override // com.google.android.exoplayer2.source.dash.p320l.AbstractC4269i
        /* renamed from: l */
        public AbstractC4248f mo15155l() {
            return this;
        }

        @Override // com.google.android.exoplayer2.source.dash.p320l.AbstractC4269i
        /* renamed from: m */
        public C4268h mo15156m() {
            return null;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.l.i$c */
    /* loaded from: classes.dex */
    public static class C4272c extends AbstractC4269i {

        /* renamed from: g */
        public final Uri f16094g;

        /* renamed from: h */
        public final long f16095h;

        /* renamed from: i */
        private final String f16096i;

        /* renamed from: j */
        private final C4268h f16097j;

        /* renamed from: k */
        private final C4280l f16098k;

        public C4272c(long j, C2503v0 c2503v0, String str, AbstractC4273j.C4278e c4278e, List<C4264d> list, String str2, long j2) {
            super(j, c2503v0, str, c4278e, list);
            this.f16094g = Uri.parse(str);
            C4268h mo15172c = c4278e.mo15172c();
            this.f16097j = mo15172c;
            this.f16096i = str2;
            this.f16095h = j2;
            this.f16098k = mo15172c != null ? null : new C4280l(new C4268h(null, 0L, j2));
        }

        @Override // com.google.android.exoplayer2.source.dash.p320l.AbstractC4269i
        /* renamed from: k */
        public String mo15154k() {
            return this.f16096i;
        }

        @Override // com.google.android.exoplayer2.source.dash.p320l.AbstractC4269i
        /* renamed from: l */
        public AbstractC4248f mo15155l() {
            return this.f16098k;
        }

        @Override // com.google.android.exoplayer2.source.dash.p320l.AbstractC4269i
        /* renamed from: m */
        public C4268h mo15156m() {
            return this.f16097j;
        }
    }

    private AbstractC4269i(long j, C2503v0 c2503v0, String str, AbstractC4273j abstractC4273j, List<C4264d> list) {
        this.f16087a = j;
        this.f16088b = c2503v0;
        this.f16089c = str;
        this.f16091e = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
        this.f16092f = abstractC4273j.mo15158a(this);
        this.f16090d = abstractC4273j.mo15159b();
    }

    /* renamed from: o */
    public static AbstractC4269i m18482o(long j, C2503v0 c2503v0, String str, AbstractC4273j abstractC4273j, List<C4264d> list) {
        return m18483p(j, c2503v0, str, abstractC4273j, list, null);
    }

    /* renamed from: p */
    public static AbstractC4269i m18483p(long j, C2503v0 c2503v0, String str, AbstractC4273j abstractC4273j, List<C4264d> list, String str2) {
        if (abstractC4273j instanceof AbstractC4273j.C4278e) {
            return new C4272c(j, c2503v0, str, (AbstractC4273j.C4278e) abstractC4273j, list, str2, -1L);
        }
        if (!(abstractC4273j instanceof AbstractC4273j.AbstractC4274a)) {
            throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
        }
        return new C4271b(j, c2503v0, str, (AbstractC4273j.AbstractC4274a) abstractC4273j, list);
    }

    /* renamed from: k */
    public abstract String mo15154k();

    /* renamed from: l */
    public abstract AbstractC4248f mo15155l();

    /* renamed from: m */
    public abstract C4268h mo15156m();

    /* renamed from: n */
    public C4268h mo15157n() {
        return this.f16092f;
    }
}
