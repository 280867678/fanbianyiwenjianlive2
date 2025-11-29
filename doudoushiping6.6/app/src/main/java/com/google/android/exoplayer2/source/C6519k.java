package com.google.android.exoplayer2.source;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.C5954ad;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.source.AbstractC6539r;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.trackselection.AbstractC6687f;
import com.google.android.exoplayer2.upstream.AbstractC6750b;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.k */
/* loaded from: classes4.dex */
public final class C6519k implements AbstractC6539r, AbstractC6539r.AbstractC6540a {

    /* renamed from: a */
    public final AbstractC6541s f20716a;

    /* renamed from: b */
    public final AbstractC6541s.C6542a f20717b;

    /* renamed from: c */
    private final AbstractC6750b f20718c;

    /* renamed from: d */
    private AbstractC6539r f20719d;

    /* renamed from: e */
    private AbstractC6539r.AbstractC6540a f20720e;

    /* renamed from: f */
    private long f20721f;
    @AbstractC0209ag

    /* renamed from: g */
    private AbstractC6520a f20722g;

    /* renamed from: h */
    private boolean f20723h;

    /* renamed from: i */
    private long f20724i = C6011c.f17743b;

    /* renamed from: com.google.android.exoplayer2.source.k$a */
    /* loaded from: classes4.dex */
    public interface AbstractC6520a {
        /* renamed from: a */
        void mo49042a(AbstractC6541s.C6542a aVar, IOException iOException);
    }

    public C6519k(AbstractC6541s sVar, AbstractC6541s.C6542a aVar, AbstractC6750b bVar) {
        this.f20717b = aVar;
        this.f20718c = bVar;
        this.f20716a = sVar;
    }

    /* renamed from: a */
    public void m49047a(AbstractC6520a aVar) {
        this.f20722g = aVar;
    }

    /* renamed from: d */
    public void m49045d(long j) {
        if (this.f20721f == 0 && j != 0) {
            this.f20724i = j;
            this.f20721f = j;
        }
    }

    /* renamed from: f */
    public void m49044f() {
        this.f20719d = this.f20716a.mo48928a(this.f20717b, this.f20718c);
        if (this.f20720e != null) {
            this.f20719d.mo48850a(this, this.f20721f);
        }
    }

    /* renamed from: g */
    public void m49043g() {
        AbstractC6539r rVar = this.f20719d;
        if (rVar != null) {
            this.f20716a.mo48929a(rVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public void mo48850a(AbstractC6539r.AbstractC6540a aVar, long j) {
        this.f20720e = aVar;
        this.f20721f = j;
        AbstractC6539r rVar = this.f20719d;
        if (rVar != null) {
            rVar.mo48850a(this, j);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: w_ */
    public void mo48843w_() throws IOException {
        try {
            if (this.f20719d != null) {
                this.f20719d.mo48843w_();
            } else {
                this.f20716a.mo48923b();
            }
        } catch (IOException e) {
            AbstractC6520a aVar = this.f20722g;
            if (aVar == null) {
                throw e;
            } else if (!this.f20723h) {
                this.f20723h = true;
                aVar.mo49042a(this.f20717b, e);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: b */
    public TrackGroupArray mo48847b() {
        return this.f20719d.mo48847b();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public long mo48848a(AbstractC6687f[] fVarArr, boolean[] zArr, AbstractC6588x[] xVarArr, boolean[] zArr2, long j) {
        long j2;
        long j3 = this.f20724i;
        if (j3 == C6011c.f17743b || j != 0) {
            j2 = j;
        } else {
            this.f20724i = C6011c.f17743b;
            j2 = j3;
        }
        return this.f20719d.mo48848a(fVarArr, zArr, xVarArr, zArr2, j2);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public void mo48851a(long j, boolean z) {
        this.f20719d.mo48851a(j, z);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: c */
    public long mo48844c() {
        return this.f20719d.mo48844c();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: d */
    public long mo48769d() {
        return this.f20719d.mo48769d();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: b */
    public long mo48846b(long j) {
        return this.f20719d.mo48846b(j);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public long mo48852a(long j, C5954ad adVar) {
        return this.f20719d.mo48852a(j, adVar);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: e */
    public long mo48768e() {
        return this.f20719d.mo48768e();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: a */
    public void mo48771a(long j) {
        this.f20719d.mo48771a(j);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: c */
    public boolean mo48770c(long j) {
        AbstractC6539r rVar = this.f20719d;
        return rVar != null && rVar.mo48770c(j);
    }

    /* renamed from: b */
    public void mo48767a(AbstractC6539r rVar) {
        this.f20720e.mo48767a((AbstractC6539r.AbstractC6540a) this);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.source.AbstractC6539r.AbstractC6540a
    /* renamed from: a */
    public void mo48849a(AbstractC6539r rVar) {
        this.f20720e.mo48849a((AbstractC6539r) this);
    }
}
