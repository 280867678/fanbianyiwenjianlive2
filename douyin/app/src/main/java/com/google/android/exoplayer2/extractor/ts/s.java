package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.extractor.ts.u;
import com.google.android.exoplayer2.text.j.f;
import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.q;
import java.util.List;

/* compiled from: SeiReader.java */
/* loaded from: classes.dex */
final class s {

    /* renamed from: a  reason: collision with root package name */
    private final List<Format> f4905a;

    /* renamed from: b  reason: collision with root package name */
    private final o[] f4906b;

    public s(List<Format> list) {
        this.f4905a = list;
        this.f4906b = new o[list.size()];
    }

    public void a(g gVar, u.d dVar) {
        for (int i = 0; i < this.f4906b.length; i++) {
            dVar.a();
            o a2 = gVar.a(dVar.c(), 3);
            Format format = this.f4905a.get(i);
            String str = format.t0;
            boolean z = n.W.equals(str) || n.X.equals(str);
            a.a(z, "Invalid closed caption mime type provided: " + str);
            String str2 = format.o0;
            if (str2 == null) {
                str2 = dVar.b();
            }
            a2.a(Format.a(str2, str, (String) null, -1, format.L0, format.M0, format.N0, (DrmInitData) null));
            this.f4906b[i] = a2;
        }
    }

    public void a(long j, q qVar) {
        f.a(j, qVar, this.f4906b);
    }
}
