package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import com.google.android.exoplayer2.C5954ad;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.mp4.C6215d;
import com.google.android.exoplayer2.extractor.mp4.C6228i;
import com.google.android.exoplayer2.extractor.mp4.C6230j;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.p204a.AbstractC6358c;
import com.google.android.exoplayer2.source.p204a.AbstractC6371l;
import com.google.android.exoplayer2.source.p204a.C6359d;
import com.google.android.exoplayer2.source.p204a.C6362e;
import com.google.android.exoplayer2.source.p204a.C6367h;
import com.google.android.exoplayer2.source.p204a.C6368i;
import com.google.android.exoplayer2.source.smoothstreaming.AbstractC6552d;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.C6563a;
import com.google.android.exoplayer2.trackselection.AbstractC6687f;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.AbstractC6798s;
import com.google.android.exoplayer2.upstream.C6785j;
import com.google.android.exoplayer2.util.C6812ad;
import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.b */
/* loaded from: classes4.dex */
public class C6549b implements AbstractC6552d {

    /* renamed from: a */
    private final AbstractC6798s f20828a;

    /* renamed from: b */
    private final int f20829b;

    /* renamed from: c */
    private final AbstractC6687f f20830c;

    /* renamed from: d */
    private final C6359d[] f20831d;

    /* renamed from: e */
    private final AbstractC6782h f20832e;

    /* renamed from: f */
    private C6563a f20833f;

    /* renamed from: g */
    private int f20834g;

    /* renamed from: h */
    private IOException f20835h;

    @Override // com.google.android.exoplayer2.source.p204a.AbstractC6366g
    /* renamed from: a */
    public void mo48944a(AbstractC6358c cVar) {
    }

    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.b$a */
    /* loaded from: classes4.dex */
    public static final class C6550a implements AbstractC6552d.AbstractC6553a {

        /* renamed from: a */
        private final AbstractC6782h.AbstractC6783a f20836a;

        public C6550a(AbstractC6782h.AbstractC6783a aVar) {
            this.f20836a = aVar;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.AbstractC6552d.AbstractC6553a
        /* renamed from: a */
        public AbstractC6552d mo48940a(AbstractC6798s sVar, C6563a aVar, int i, AbstractC6687f fVar, C6230j[] jVarArr) {
            return new C6549b(sVar, aVar, i, fVar, this.f20836a.mo47852a(), jVarArr);
        }
    }

    public C6549b(AbstractC6798s sVar, C6563a aVar, int i, AbstractC6687f fVar, AbstractC6782h hVar, C6230j[] jVarArr) {
        this.f20828a = sVar;
        this.f20833f = aVar;
        this.f20829b = i;
        this.f20830c = fVar;
        this.f20832e = hVar;
        C6563a.C6565b bVar = aVar.f20959g[i];
        this.f20831d = new C6359d[fVar.mo48325g()];
        int i2 = 0;
        while (i2 < this.f20831d.length) {
            int b = fVar.mo48331b(i2);
            Format format = bVar.f20977j[b];
            int i3 = i2;
            this.f20831d[i3] = new C6359d(new C6215d(3, null, new C6228i(b, bVar.f20968a, bVar.f20970c, C6011c.f17743b, aVar.f20960h, format, 0, jVarArr, bVar.f20968a == 2 ? 4 : 0, null, null), null), bVar.f20968a, format);
            i2 = i3 + 1;
        }
    }

    @Override // com.google.android.exoplayer2.source.p204a.AbstractC6366g
    /* renamed from: a */
    public long mo48947a(long j, C5954ad adVar) {
        C6563a.C6565b bVar = this.f20833f.f20959g[this.f20829b];
        int a = bVar.m48881a(j);
        long a2 = bVar.m48883a(a);
        return C6812ad.m47793a(j, adVar, a2, (a2 >= j || a >= bVar.f20978k + (-1)) ? a2 : bVar.m48883a(a + 1));
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.AbstractC6552d
    /* renamed from: a */
    public void mo48941a(C6563a aVar) {
        C6563a.C6565b bVar = this.f20833f.f20959g[this.f20829b];
        int i = bVar.f20978k;
        C6563a.C6565b bVar2 = aVar.f20959g[this.f20829b];
        if (i == 0 || bVar2.f20978k == 0) {
            this.f20834g += i;
        } else {
            int i2 = i - 1;
            long a = bVar2.m48883a(0);
            if (bVar.m48883a(i2) + bVar.m48879b(i2) <= a) {
                this.f20834g += i;
            } else {
                this.f20834g += bVar.m48881a(a);
            }
        }
        this.f20833f = aVar;
    }

    @Override // com.google.android.exoplayer2.source.p204a.AbstractC6366g
    /* renamed from: a */
    public void mo48949a() throws IOException {
        IOException iOException = this.f20835h;
        if (iOException == null) {
            this.f20828a.mo47860a();
            return;
        }
        throw iOException;
    }

    @Override // com.google.android.exoplayer2.source.p204a.AbstractC6366g
    /* renamed from: a */
    public int mo48946a(long j, List<? extends AbstractC6371l> list) {
        if (this.f20835h != null || this.f20830c.mo48325g() < 2) {
            return list.size();
        }
        return this.f20830c.mo48334a(j, list);
    }

    @Override // com.google.android.exoplayer2.source.p204a.AbstractC6366g
    /* renamed from: a */
    public final void mo48942a(AbstractC6371l lVar, long j, long j2, C6362e eVar) {
        int i;
        if (this.f20835h == null) {
            C6563a.C6565b bVar = this.f20833f.f20959g[this.f20829b];
            if (bVar.f20978k == 0) {
                eVar.f19938b = !this.f20833f.f20957e;
                return;
            }
            if (lVar == null) {
                i = bVar.m48881a(j2);
            } else {
                i = (int) (lVar.mo49585f() - this.f20834g);
                if (i < 0) {
                    this.f20835h = new BehindLiveWindowException();
                    return;
                }
            }
            int i2 = i;
            if (i2 >= bVar.f20978k) {
                eVar.f19938b = !this.f20833f.f20957e;
                return;
            }
            this.f20830c.mo48335a(j, j2 - j, m48948a(j));
            long a = bVar.m48883a(i2);
            long b = a + bVar.m48879b(i2);
            long j3 = lVar == null ? j2 : C6011c.f17743b;
            int i3 = i2 + this.f20834g;
            int a2 = this.f20830c.mo48339a();
            eVar.f19937a = m48945a(this.f20830c.mo48324h(), this.f20832e, bVar.m48882a(this.f20830c.mo48331b(a2), i2), null, i3, a, b, j3, this.f20830c.mo48332b(), this.f20830c.mo48330c(), this.f20831d[a2]);
        }
    }

    @Override // com.google.android.exoplayer2.source.p204a.AbstractC6366g
    /* renamed from: a */
    public boolean mo48943a(AbstractC6358c cVar, boolean z, Exception exc) {
        if (z) {
            AbstractC6687f fVar = this.f20830c;
            if (C6367h.m49590a(fVar, fVar.mo48333a(cVar.f19918d), exc)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static AbstractC6371l m48945a(Format format, AbstractC6782h hVar, Uri uri, String str, int i, long j, long j2, long j3, int i2, Object obj, C6359d dVar) {
        return new C6368i(hVar, new C6785j(uri, 0L, -1L, str), format, i2, obj, j, j2, j3, i, 1, j, dVar);
    }

    /* renamed from: a */
    private long m48948a(long j) {
        if (!this.f20833f.f20957e) {
            return C6011c.f17743b;
        }
        C6563a.C6565b bVar = this.f20833f.f20959g[this.f20829b];
        int i = bVar.f20978k - 1;
        return (bVar.m48883a(i) + bVar.m48879b(i)) - j;
    }
}
