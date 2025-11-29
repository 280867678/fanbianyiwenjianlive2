package com.google.android.exoplayer2.source.d0;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.e0.b;
import com.google.android.exoplayer2.e0.e;
import com.google.android.exoplayer2.e0.l;
import com.google.android.exoplayer2.source.d0.d;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.util.b0;
import java.io.IOException;

/* compiled from: InitializationChunk.java */
/* loaded from: classes.dex */
public final class k extends c {
    private final d i;
    private volatile int j;
    private volatile boolean k;

    public k(h hVar, DataSpec dataSpec, Format format, int i, @Nullable Object obj, d dVar) {
        super(hVar, dataSpec, 2, format, i, obj, C.f4435b, C.f4435b);
        this.i = dVar;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.c
    public void a() throws IOException, InterruptedException {
        DataSpec a2 = this.f5094a.a(this.j);
        try {
            b bVar = new b(this.h, a2.f5502c, this.h.a(a2));
            if (this.j == 0) {
                this.i.a((d.b) null, C.f4435b);
            }
            e eVar = this.i.o0;
            int i = 0;
            while (i == 0 && !this.k) {
                i = eVar.a(bVar, (l) null);
            }
            boolean z = true;
            if (i == 1) {
                z = false;
            }
            a.b(z);
            this.j = (int) (bVar.getPosition() - this.f5094a.f5502c);
        } finally {
            b0.a(this.h);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.c
    public void b() {
        this.k = true;
    }

    @Override // com.google.android.exoplayer2.source.d0.c
    public long c() {
        return this.j;
    }
}
