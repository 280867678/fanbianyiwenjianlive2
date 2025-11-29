package com.google.android.exoplayer2.source.dash.p205a;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.dash.AbstractC6449e;
import com.google.android.exoplayer2.source.dash.p205a.AbstractC6419j;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.a.h */
/* loaded from: classes4.dex */
public abstract class AbstractC6414h {

    /* renamed from: d_ */
    public static final long f20155d_ = -1;

    /* renamed from: b */
    public final String f20156b;

    /* renamed from: c */
    public final long f20157c;

    /* renamed from: d */
    public final Format f20158d;

    /* renamed from: e */
    public final String f20159e;

    /* renamed from: f */
    public final long f20160f;

    /* renamed from: g */
    public final List<C6410d> f20161g;

    /* renamed from: h */
    private final C6413g f20162h;

    /* renamed from: d */
    public abstract C6413g mo49438d();

    /* renamed from: e */
    public abstract AbstractC6449e mo49437e();

    /* renamed from: f */
    public abstract String mo49436f();

    /* renamed from: a */
    public static AbstractC6414h m49443a(String str, long j, Format format, String str2, AbstractC6419j jVar) {
        return m49442a(str, j, format, str2, jVar, null);
    }

    /* renamed from: a */
    public static AbstractC6414h m49442a(String str, long j, Format format, String str2, AbstractC6419j jVar, List<C6410d> list) {
        return m49441a(str, j, format, str2, jVar, list, null);
    }

    /* renamed from: a */
    public static AbstractC6414h m49441a(String str, long j, Format format, String str2, AbstractC6419j jVar, List<C6410d> list, String str3) {
        if (jVar instanceof AbstractC6419j.C6424e) {
            return new C6417b(str, j, format, str2, (AbstractC6419j.C6424e) jVar, list, str3, -1L);
        }
        if (jVar instanceof AbstractC6419j.AbstractC6420a) {
            return new C6416a(str, j, format, str2, (AbstractC6419j.AbstractC6420a) jVar, list);
        }
        throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
    }

    private AbstractC6414h(String str, long j, Format format, String str2, AbstractC6419j jVar, List<C6410d> list) {
        List<C6410d> list2;
        this.f20156b = str;
        this.f20157c = j;
        this.f20158d = format;
        this.f20159e = str2;
        if (list == null) {
            list2 = Collections.emptyList();
        } else {
            list2 = Collections.unmodifiableList(list);
        }
        this.f20161g = list2;
        this.f20162h = jVar.mo49428a(this);
        this.f20160f = jVar.m49434a();
    }

    /* renamed from: c */
    public C6413g m49440c() {
        return this.f20162h;
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.a.h$b */
    /* loaded from: classes4.dex */
    public static class C6417b extends AbstractC6414h {

        /* renamed from: h */
        public final Uri f20164h;

        /* renamed from: i */
        public final long f20165i;

        /* renamed from: j */
        private final String f20166j;

        /* renamed from: k */
        private final C6413g f20167k;

        /* renamed from: l */
        private final C6425k f20168l;

        /* renamed from: a */
        public static C6417b m49439a(String str, long j, Format format, String str2, long j2, long j3, long j4, long j5, List<C6410d> list, String str3, long j6) {
            return new C6417b(str, j, format, str2, new AbstractC6419j.C6424e(new C6413g(null, j2, (j3 - j2) + 1), 1L, 0L, j4, (j5 - j4) + 1), list, str3, j6);
        }

        public C6417b(String str, long j, Format format, String str2, AbstractC6419j.C6424e eVar, List<C6410d> list, String str3, long j2) {
            super(str, j, format, str2, eVar, list);
            String str4;
            this.f20164h = Uri.parse(str2);
            this.f20167k = eVar.m49425b();
            C6425k kVar = null;
            if (str3 != null) {
                str4 = str3;
            } else if (str != null) {
                str4 = str + "." + format.f17194c + "." + j;
            } else {
                str4 = null;
            }
            this.f20166j = str4;
            this.f20165i = j2;
            this.f20168l = this.f20167k == null ? new C6425k(new C6413g(null, 0L, j2)) : kVar;
        }

        @Override // com.google.android.exoplayer2.source.dash.p205a.AbstractC6414h
        /* renamed from: d */
        public C6413g mo49438d() {
            return this.f20167k;
        }

        @Override // com.google.android.exoplayer2.source.dash.p205a.AbstractC6414h
        /* renamed from: e */
        public AbstractC6449e mo49437e() {
            return this.f20168l;
        }

        @Override // com.google.android.exoplayer2.source.dash.p205a.AbstractC6414h
        /* renamed from: f */
        public String mo49436f() {
            return this.f20166j;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.a.h$a */
    /* loaded from: classes4.dex */
    public static class C6416a extends AbstractC6414h implements AbstractC6449e {

        /* renamed from: h */
        private final AbstractC6419j.AbstractC6420a f20163h;

        @Override // com.google.android.exoplayer2.source.dash.p205a.AbstractC6414h
        /* renamed from: d */
        public C6413g mo49438d() {
            return null;
        }

        @Override // com.google.android.exoplayer2.source.dash.p205a.AbstractC6414h
        /* renamed from: e */
        public AbstractC6449e mo49437e() {
            return this;
        }

        @Override // com.google.android.exoplayer2.source.dash.p205a.AbstractC6414h
        /* renamed from: f */
        public String mo49436f() {
            return null;
        }

        public C6416a(String str, long j, Format format, String str2, AbstractC6419j.AbstractC6420a aVar, List<C6410d> list) {
            super(str, j, format, str2, aVar, list);
            this.f20163h = aVar;
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC6449e
        /* renamed from: b */
        public C6413g mo49330b(long j) {
            return this.f20163h.mo49427a(this, j);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC6449e
        /* renamed from: a */
        public long mo49332a(long j, long j2) {
            return this.f20163h.m49432a(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC6449e
        /* renamed from: a */
        public long mo49333a(long j) {
            return this.f20163h.m49433a(j);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC6449e
        /* renamed from: b */
        public long mo49329b(long j, long j2) {
            return this.f20163h.m49430b(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC6449e
        /* renamed from: a */
        public long mo49334a() {
            return this.f20163h.m49431b();
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC6449e
        /* renamed from: c */
        public int mo49328c(long j) {
            return this.f20163h.mo49426b(j);
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC6449e
        /* renamed from: b */
        public boolean mo49331b() {
            return this.f20163h.mo49429c();
        }
    }
}
