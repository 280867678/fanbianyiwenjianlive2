package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.extractor.ts.u;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.q;
import java.util.Collections;
import java.util.List;

/* compiled from: DvbSubtitleReader.java */
/* loaded from: classes.dex */
public final class f implements g {

    /* renamed from: a  reason: collision with root package name */
    private final List<u.a> f4844a;

    /* renamed from: b  reason: collision with root package name */
    private final o[] f4845b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f4846c;

    /* renamed from: d  reason: collision with root package name */
    private int f4847d;
    private int e;
    private long f;

    public f(List<u.a> list) {
        this.f4844a = list;
        this.f4845b = new o[list.size()];
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a() {
        this.f4846c = false;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void b() {
        if (this.f4846c) {
            for (o oVar : this.f4845b) {
                oVar.a(this.f, 1, this.e, 0, null);
            }
            this.f4846c = false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(g gVar, u.d dVar) {
        for (int i = 0; i < this.f4845b.length; i++) {
            u.a aVar = this.f4844a.get(i);
            dVar.a();
            o a2 = gVar.a(dVar.c(), 3);
            a2.a(Format.a(dVar.b(), n.j0, (String) null, -1, 0, Collections.singletonList(aVar.f4912c), aVar.f4910a, (DrmInitData) null));
            this.f4845b[i] = a2;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(long j, boolean z) {
        if (z) {
            this.f4846c = true;
            this.f = j;
            this.e = 0;
            this.f4847d = 2;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(q qVar) {
        o[] oVarArr;
        if (!this.f4846c) {
            return;
        }
        if (this.f4847d != 2 || a(qVar, 32)) {
            if (this.f4847d != 1 || a(qVar, 0)) {
                int c2 = qVar.c();
                int a2 = qVar.a();
                for (o oVar : this.f4845b) {
                    qVar.e(c2);
                    oVar.a(qVar, a2);
                }
                this.e += a2;
            }
        }
    }

    private boolean a(q qVar, int i) {
        if (qVar.a() == 0) {
            return false;
        }
        if (qVar.x() != i) {
            this.f4846c = false;
        }
        this.f4847d--;
        return this.f4846c;
    }
}
