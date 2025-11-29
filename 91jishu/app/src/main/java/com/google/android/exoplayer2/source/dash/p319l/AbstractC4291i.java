package com.google.android.exoplayer2.source.dash.p319l;

import android.net.Uri;
import com.google.android.exoplayer2.source.dash.AbstractC4270f;
import com.google.android.exoplayer2.source.dash.p319l.AbstractC4295j;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.C2521v0;

/* renamed from: com.google.android.exoplayer2.source.dash.l.i */
/* loaded from: classes.dex */
public abstract class AbstractC4291i {

    /* renamed from: a */
    public final long f16100a;

    /* renamed from: b */
    public final C2521v0 f16101b;

    /* renamed from: c */
    public final String f16102c;

    /* renamed from: d */
    public final long f16103d;

    /* renamed from: e */
    public final List<C4286d> f16104e;

    /* renamed from: f */
    private final C4290h f16105f;

    /* renamed from: com.google.android.exoplayer2.source.dash.l.i$b */
    /* loaded from: classes.dex */
    public static class C4293b extends AbstractC4291i implements AbstractC4270f {

        /* renamed from: g */
        final AbstractC4295j.AbstractC4296a f16106g;

        public C4293b(long j, C2521v0 c2521v0, String str, AbstractC4295j.AbstractC4296a abstractC4296a, List<C4286d> list) {
            super(j, c2521v0, str, abstractC4296a, list);
            this.f16106g = abstractC4296a;
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4270f
        /* renamed from: a */
        public long mo12033a(long j) {
            return this.f16106g.m12039j(j);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4270f
        /* renamed from: b */
        public long mo12032b(long j, long j2) {
            return this.f16106g.m12041h(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4270f
        /* renamed from: c */
        public long mo12031c(long j, long j2) {
            return this.f16106g.m12044d(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4270f
        /* renamed from: d */
        public long mo12030d(long j, long j2) {
            return this.f16106g.m12042f(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4270f
        /* renamed from: e */
        public C4290h mo12029e(long j) {
            return this.f16106g.mo12035k(this, j);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4270f
        /* renamed from: f */
        public long mo12028f(long j, long j2) {
            return this.f16106g.m12040i(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4270f
        /* renamed from: g */
        public boolean mo12027g() {
            return this.f16106g.mo12038l();
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4270f
        /* renamed from: h */
        public long mo12026h() {
            return this.f16106g.m12043e();
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4270f
        /* renamed from: i */
        public int mo12025i(long j) {
            return this.f16106g.mo12036g(j);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4270f
        /* renamed from: j */
        public int mo12024j(long j, long j2) {
            return this.f16106g.m12045c(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.p319l.AbstractC4291i
        /* renamed from: k */
        public String mo12049k() {
            return null;
        }

        @Override // com.google.android.exoplayer2.source.dash.p319l.AbstractC4291i
        /* renamed from: l */
        public AbstractC4270f mo12048l() {
            return this;
        }

        @Override // com.google.android.exoplayer2.source.dash.p319l.AbstractC4291i
        /* renamed from: m */
        public C4290h mo12047m() {
            return null;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.l.i$c */
    /* loaded from: classes.dex */
    public static class C4294c extends AbstractC4291i {

        /* renamed from: g */
        public final Uri f16107g;

        /* renamed from: h */
        public final long f16108h;

        /* renamed from: i */
        private final String f16109i;

        /* renamed from: j */
        private final C4290h f16110j;

        /* renamed from: k */
        private final C4302l f16111k;

        public C4294c(long j, C2521v0 c2521v0, String str, AbstractC4295j.C4300e c4300e, List<C4286d> list, String str2, long j2) {
            super(j, c2521v0, str, c4300e, list);
            this.f16107g = Uri.parse(str);
            C4290h m12034c = c4300e.m12034c();
            this.f16110j = m12034c;
            this.f16109i = str2;
            this.f16108h = j2;
            this.f16111k = m12034c != null ? null : new C4302l(new C4290h(null, 0L, j2));
        }

        @Override // com.google.android.exoplayer2.source.dash.p319l.AbstractC4291i
        /* renamed from: k */
        public String mo12049k() {
            return this.f16109i;
        }

        @Override // com.google.android.exoplayer2.source.dash.p319l.AbstractC4291i
        /* renamed from: l */
        public AbstractC4270f mo12048l() {
            return this.f16111k;
        }

        @Override // com.google.android.exoplayer2.source.dash.p319l.AbstractC4291i
        /* renamed from: m */
        public C4290h mo12047m() {
            return this.f16110j;
        }
    }

    private AbstractC4291i(long j, C2521v0 c2521v0, String str, AbstractC4295j abstractC4295j, List<C4286d> list) {
        this.f16100a = j;
        this.f16101b = c2521v0;
        this.f16102c = str;
        this.f16104e = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
        this.f16105f = abstractC4295j.mo12037a(this);
        this.f16103d = abstractC4295j.m12046b();
    }

    /* renamed from: o */
    public static AbstractC4291i m12051o(long j, C2521v0 c2521v0, String str, AbstractC4295j abstractC4295j, List<C4286d> list) {
        return m12050p(j, c2521v0, str, abstractC4295j, list, null);
    }

    /* renamed from: p */
    public static AbstractC4291i m12050p(long j, C2521v0 c2521v0, String str, AbstractC4295j abstractC4295j, List<C4286d> list, String str2) {
        if (abstractC4295j instanceof AbstractC4295j.C4300e) {
            return new C4294c(j, c2521v0, str, (AbstractC4295j.C4300e) abstractC4295j, list, str2, -1L);
        }
        if (!(abstractC4295j instanceof AbstractC4295j.AbstractC4296a)) {
            throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
        }
        return new C4293b(j, c2521v0, str, (AbstractC4295j.AbstractC4296a) abstractC4295j, list);
    }

    /* renamed from: k */
    public abstract String mo12049k();

    /* renamed from: l */
    public abstract AbstractC4270f mo12048l();

    /* renamed from: m */
    public abstract C4290h mo12047m();

    /* renamed from: n */
    public C4290h m12052n() {
        return this.f16105f;
    }
}
