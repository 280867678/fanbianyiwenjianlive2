package com.google.android.exoplayer2.extractor.ts;

import android.util.Log;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.extractor.ts.u;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.q;

/* compiled from: Id3Reader.java */
/* loaded from: classes.dex */
public final class k implements g {
    private static final String g = "Id3Reader";
    private static final int h = 10;

    /* renamed from: a  reason: collision with root package name */
    private final q f4876a = new q(10);

    /* renamed from: b  reason: collision with root package name */
    private o f4877b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f4878c;

    /* renamed from: d  reason: collision with root package name */
    private long f4879d;
    private int e;
    private int f;

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a() {
        this.f4878c = false;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void b() {
        int i;
        if (this.f4878c && (i = this.e) != 0 && this.f == i) {
            this.f4877b.a(this.f4879d, 1, i, 0, null);
            this.f4878c = false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(g gVar, u.d dVar) {
        dVar.a();
        this.f4877b = gVar.a(dVar.c(), 4);
        this.f4877b.a(Format.a(dVar.b(), n.V, (String) null, -1, (DrmInitData) null));
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(long j, boolean z) {
        if (z) {
            this.f4878c = true;
            this.f4879d = j;
            this.e = 0;
            this.f = 0;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(q qVar) {
        if (this.f4878c) {
            int a2 = qVar.a();
            int i = this.f;
            if (i < 10) {
                int min = Math.min(a2, 10 - i);
                System.arraycopy(qVar.f5683a, qVar.c(), this.f4876a.f5683a, this.f, min);
                if (this.f + min == 10) {
                    this.f4876a.e(0);
                    if (73 == this.f4876a.x() && 68 == this.f4876a.x() && 51 == this.f4876a.x()) {
                        this.f4876a.f(3);
                        this.e = this.f4876a.w() + 10;
                    } else {
                        Log.w(g, "Discarding invalid ID3 tag");
                        this.f4878c = false;
                        return;
                    }
                }
            }
            int min2 = Math.min(a2, this.e - this.f);
            this.f4877b.a(qVar, min2);
            this.f += min2;
        }
    }
}
