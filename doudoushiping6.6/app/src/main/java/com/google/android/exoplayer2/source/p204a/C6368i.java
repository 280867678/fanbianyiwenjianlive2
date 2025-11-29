package com.google.android.exoplayer2.source.p204a;

import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.AbstractC6138e;
import com.google.android.exoplayer2.extractor.C6091b;
import com.google.android.exoplayer2.extractor.C6198l;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6785j;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.a.i */
/* loaded from: classes4.dex */
public class C6368i extends AbstractC6356a {

    /* renamed from: k */
    private final int f19968k;

    /* renamed from: l */
    private final long f19969l;

    /* renamed from: m */
    private final C6359d f19970m;

    /* renamed from: n */
    private volatile int f19971n;

    /* renamed from: o */
    private volatile boolean f19972o;

    /* renamed from: p */
    private volatile boolean f19973p;

    public C6368i(AbstractC6782h hVar, C6785j jVar, Format format, int i, Object obj, long j, long j2, long j3, long j4, int i2, long j5, C6359d dVar) {
        super(hVar, jVar, format, i, obj, j, j2, j3, j4);
        this.f19968k = i2;
        this.f19969l = j5;
        this.f19970m = dVar;
    }

    @Override // com.google.android.exoplayer2.source.p204a.AbstractC6371l
    /* renamed from: f */
    public long mo49585f() {
        return this.f19981j + this.f19968k;
    }

    @Override // com.google.android.exoplayer2.source.p204a.AbstractC6371l
    /* renamed from: g */
    public boolean mo49196g() {
        return this.f19973p;
    }

    @Override // com.google.android.exoplayer2.source.p204a.AbstractC6358c
    /* renamed from: e */
    public final long mo49197e() {
        return this.f19971n;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC6741c
    /* renamed from: a */
    public final void mo47858a() {
        this.f19972o = true;
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC6741c
    /* renamed from: b */
    public final void mo47856b() throws IOException, InterruptedException {
        C6785j a = this.f19916b.m47904a(this.f19971n);
        try {
            C6091b bVar = new C6091b(this.f19923i, a.f22353e, this.f19923i.mo47849a(a));
            if (this.f19971n == 0) {
                C6357b c = m49626c();
                c.m49624a(this.f19969l);
                this.f19970m.m49622a(c, this.f19910a == C6011c.f17743b ? 0L : this.f19910a - this.f19969l);
            }
            AbstractC6138e eVar = this.f19970m.f19924a;
            boolean z = false;
            int i = 0;
            while (i == 0 && !this.f19972o) {
                i = eVar.mo49130a(bVar, (C6198l) null);
            }
            if (i != 1) {
                z = true;
            }
            C6808a.m47822b(z);
            this.f19971n = (int) (bVar.mo50436c() - this.f19916b.f22353e);
            C6812ad.m47782a(this.f19923i);
            this.f19973p = true;
        } catch (Throwable th) {
            C6812ad.m47782a(this.f19923i);
            throw th;
        }
    }
}
