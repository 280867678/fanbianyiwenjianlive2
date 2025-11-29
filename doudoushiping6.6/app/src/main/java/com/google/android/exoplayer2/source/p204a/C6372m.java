package com.google.android.exoplayer2.source.p204a;

import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.C6091b;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6785j;
import com.google.android.exoplayer2.util.C6812ad;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.a.m */
/* loaded from: classes4.dex */
public final class C6372m extends AbstractC6356a {

    /* renamed from: k */
    private final int f19982k;

    /* renamed from: l */
    private final Format f19983l;

    /* renamed from: m */
    private volatile int f19984m;

    /* renamed from: n */
    private volatile boolean f19985n;

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC6741c
    /* renamed from: a */
    public void mo47858a() {
    }

    public C6372m(AbstractC6782h hVar, C6785j jVar, Format format, int i, Object obj, long j, long j2, long j3, int i2, Format format2) {
        super(hVar, jVar, format, i, obj, j, j2, C6011c.f17743b, j3);
        this.f19982k = i2;
        this.f19983l = format2;
    }

    @Override // com.google.android.exoplayer2.source.p204a.AbstractC6371l
    /* renamed from: g */
    public boolean mo49196g() {
        return this.f19985n;
    }

    @Override // com.google.android.exoplayer2.source.p204a.AbstractC6358c
    /* renamed from: e */
    public long mo49197e() {
        return this.f19984m;
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC6741c
    /* renamed from: b */
    public void mo47856b() throws IOException, InterruptedException {
        try {
            long a = this.f19923i.mo47849a(this.f19916b.m47904a(this.f19984m));
            if (a != -1) {
                a += this.f19984m;
            }
            C6091b bVar = new C6091b(this.f19923i, this.f19984m, a);
            C6357b c = m49626c();
            c.m49624a(0L);
            AbstractC6234o a2 = c.mo49618a(0, this.f19982k);
            a2.mo48808a(this.f19983l);
            for (int i = 0; i != -1; i = a2.mo48805a(bVar, Integer.MAX_VALUE, true)) {
                this.f19984m += i;
            }
            a2.mo48812a(this.f19921g, 1, this.f19984m, 0, null);
            C6812ad.m47782a(this.f19923i);
            this.f19985n = true;
        } catch (Throwable th) {
            C6812ad.m47782a(this.f19923i);
            throw th;
        }
    }
}
