package com.google.android.exoplayer2.source.dash.p324l;

import android.net.Uri;
import com.google.android.exoplayer2.source.dash.AbstractC4343f;
import com.google.android.exoplayer2.source.dash.p324l.AbstractC4368j;
import java.util.Collections;
import java.util.List;
import p063c.p120j.p121a.p122a.C2545v0;

/* renamed from: com.google.android.exoplayer2.source.dash.l.i */
/* loaded from: classes.dex */
public abstract class AbstractC4364i {

    /* renamed from: a */
    public final long f16273a;

    /* renamed from: b */
    public final C2545v0 f16274b;

    /* renamed from: c */
    public final String f16275c;

    /* renamed from: d */
    public final long f16276d;

    /* renamed from: e */
    public final List<C4359d> f16277e;

    /* renamed from: f */
    private final C4363h f16278f;

    /* renamed from: com.google.android.exoplayer2.source.dash.l.i$b */
    /* loaded from: classes.dex */
    public static class C4366b extends AbstractC4364i implements AbstractC4343f {

        /* renamed from: g */
        final AbstractC4368j.AbstractC4369a f16279g;

        public C4366b(long j, C2545v0 c2545v0, String str, AbstractC4368j.AbstractC4369a abstractC4369a, List<C4359d> list) {
            super(j, c2545v0, str, abstractC4369a, list);
            this.f16279g = abstractC4369a;
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4343f
        /* renamed from: a */
        public long mo12943a(long j) {
            return this.f16279g.m12949j(j);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4343f
        /* renamed from: b */
        public long mo12942b(long j, long j2) {
            return this.f16279g.m12951h(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4343f
        /* renamed from: c */
        public long mo12941c(long j, long j2) {
            return this.f16279g.m12954d(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4343f
        /* renamed from: d */
        public long mo12940d(long j, long j2) {
            return this.f16279g.m12952f(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4343f
        /* renamed from: e */
        public C4363h mo12939e(long j) {
            return this.f16279g.mo12945k(this, j);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4343f
        /* renamed from: f */
        public long mo12938f(long j, long j2) {
            return this.f16279g.m12950i(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4343f
        /* renamed from: g */
        public boolean mo12937g() {
            return this.f16279g.mo12948l();
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4343f
        /* renamed from: h */
        public long mo12936h() {
            return this.f16279g.m12953e();
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4343f
        /* renamed from: i */
        public int mo12935i(long j) {
            return this.f16279g.mo12946g(j);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4343f
        /* renamed from: j */
        public int mo12934j(long j, long j2) {
            return this.f16279g.m12955c(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.p324l.AbstractC4364i
        /* renamed from: k */
        public String mo12959k() {
            return null;
        }

        @Override // com.google.android.exoplayer2.source.dash.p324l.AbstractC4364i
        /* renamed from: l */
        public AbstractC4343f mo12958l() {
            return this;
        }

        @Override // com.google.android.exoplayer2.source.dash.p324l.AbstractC4364i
        /* renamed from: m */
        public C4363h mo12957m() {
            return null;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.l.i$c */
    /* loaded from: classes.dex */
    public static class C4367c extends AbstractC4364i {

        /* renamed from: g */
        public final Uri f16280g;

        /* renamed from: h */
        public final long f16281h;

        /* renamed from: i */
        private final String f16282i;

        /* renamed from: j */
        private final C4363h f16283j;

        /* renamed from: k */
        private final C4375l f16284k;

        public C4367c(long j, C2545v0 c2545v0, String str, AbstractC4368j.C4373e c4373e, List<C4359d> list, String str2, long j2) {
            super(j, c2545v0, str, c4373e, list);
            this.f16280g = Uri.parse(str);
            C4363h m12944c = c4373e.m12944c();
            this.f16283j = m12944c;
            this.f16282i = str2;
            this.f16281h = j2;
            this.f16284k = m12944c != null ? null : new C4375l(new C4363h(null, 0L, j2));
        }

        @Override // com.google.android.exoplayer2.source.dash.p324l.AbstractC4364i
        /* renamed from: k */
        public String mo12959k() {
            return this.f16282i;
        }

        @Override // com.google.android.exoplayer2.source.dash.p324l.AbstractC4364i
        /* renamed from: l */
        public AbstractC4343f mo12958l() {
            return this.f16284k;
        }

        @Override // com.google.android.exoplayer2.source.dash.p324l.AbstractC4364i
        /* renamed from: m */
        public C4363h mo12957m() {
            return this.f16283j;
        }
    }

    private AbstractC4364i(long j, C2545v0 c2545v0, String str, AbstractC4368j abstractC4368j, List<C4359d> list) {
        this.f16273a = j;
        this.f16274b = c2545v0;
        this.f16275c = str;
        this.f16277e = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
        this.f16278f = abstractC4368j.mo12947a(this);
        this.f16276d = abstractC4368j.m12956b();
    }

    /* renamed from: o */
    public static AbstractC4364i m12961o(long j, C2545v0 c2545v0, String str, AbstractC4368j abstractC4368j, List<C4359d> list) {
        return m12960p(j, c2545v0, str, abstractC4368j, list, null);
    }

    /* renamed from: p */
    public static AbstractC4364i m12960p(long j, C2545v0 c2545v0, String str, AbstractC4368j abstractC4368j, List<C4359d> list, String str2) {
        if (abstractC4368j instanceof AbstractC4368j.C4373e) {
            return new C4367c(j, c2545v0, str, (AbstractC4368j.C4373e) abstractC4368j, list, str2, -1L);
        }
        if (!(abstractC4368j instanceof AbstractC4368j.AbstractC4369a)) {
            throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
        }
        return new C4366b(j, c2545v0, str, (AbstractC4368j.AbstractC4369a) abstractC4368j, list);
    }

    /* renamed from: k */
    public abstract String mo12959k();

    /* renamed from: l */
    public abstract AbstractC4343f mo12958l();

    /* renamed from: m */
    public abstract C4363h mo12957m();

    /* renamed from: n */
    public C4363h m12962n() {
        return this.f16278f;
    }
}
