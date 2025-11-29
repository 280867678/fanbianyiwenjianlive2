package com.google.android.exoplayer2.source.p204a;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.AbstractC6138e;
import com.google.android.exoplayer2.extractor.C6091b;
import com.google.android.exoplayer2.extractor.C6198l;
import com.google.android.exoplayer2.source.p204a.C6359d;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6785j;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.a.k */
/* loaded from: classes4.dex */
public final class C6370k extends AbstractC6358c {

    /* renamed from: a */
    private final C6359d f19978a;

    /* renamed from: j */
    private volatile int f19979j;

    /* renamed from: k */
    private volatile boolean f19980k;

    public C6370k(AbstractC6782h hVar, C6785j jVar, Format format, int i, @AbstractC0209ag Object obj, C6359d dVar) {
        super(hVar, jVar, 2, format, i, obj, C6011c.f17743b, C6011c.f17743b);
        this.f19978a = dVar;
    }

    @Override // com.google.android.exoplayer2.source.p204a.AbstractC6358c
    /* renamed from: e */
    public long mo49197e() {
        return this.f19979j;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC6741c
    /* renamed from: a */
    public void mo47858a() {
        this.f19980k = true;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC6741c
    /* renamed from: b */
    public void mo47856b() throws IOException, InterruptedException {
        C6785j a = this.f19916b.m47904a(this.f19979j);
        try {
            C6091b bVar = new C6091b(this.f19923i, a.f22353e, this.f19923i.mo47849a(a));
            if (this.f19979j == 0) {
                this.f19978a.m49622a((C6359d.AbstractC6361b) null, C6011c.f17743b);
            }
            AbstractC6138e eVar = this.f19978a.f19924a;
            int i = 0;
            while (i == 0 && !this.f19980k) {
                i = eVar.mo49130a(bVar, (C6198l) null);
            }
            boolean z = true;
            if (i == 1) {
                z = false;
            }
            C6808a.m47822b(z);
            this.f19979j = (int) (bVar.mo50436c() - this.f19916b.f22353e);
        } finally {
            C6812ad.m47782a(this.f19923i);
        }
    }
}
