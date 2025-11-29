package com.google.android.exoplayer2.source.e0;

import android.net.Uri;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.mp4.Track;
import com.google.android.exoplayer2.extractor.mp4.g;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.d0.c;
import com.google.android.exoplayer2.source.d0.d;
import com.google.android.exoplayer2.source.d0.e;
import com.google.android.exoplayer2.source.d0.i;
import com.google.android.exoplayer2.source.d0.l;
import com.google.android.exoplayer2.source.e0.d;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.a;
import com.google.android.exoplayer2.trackselection.f;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.upstream.r;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.y;
import java.io.IOException;
import java.util.List;

/* compiled from: DefaultSsChunkSource.java */
/* loaded from: classes.dex */
public class b implements d {

    /* renamed from: a  reason: collision with root package name */
    private final r f5204a;

    /* renamed from: b  reason: collision with root package name */
    private final int f5205b;

    /* renamed from: c  reason: collision with root package name */
    private final f f5206c;

    /* renamed from: d  reason: collision with root package name */
    private final d[] f5207d;
    private final h e;
    private com.google.android.exoplayer2.source.smoothstreaming.manifest.a f;
    private int g;
    private IOException h;

    /* compiled from: DefaultSsChunkSource.java */
    /* loaded from: classes.dex */
    public static final class a implements d.a {

        /* renamed from: a  reason: collision with root package name */
        private final h.a f5208a;

        public a(h.a aVar) {
            this.f5208a = aVar;
        }

        @Override // com.google.android.exoplayer2.source.e0.d.a
        public d a(r rVar, com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar, int i, f fVar, g[] gVarArr) {
            return new b(rVar, aVar, i, fVar, this.f5208a.b(), gVarArr);
        }
    }

    public b(r rVar, com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar, int i, f fVar, h hVar, g[] gVarArr) {
        this.f5204a = rVar;
        this.f = aVar;
        this.f5205b = i;
        this.f5206c = fVar;
        this.e = hVar;
        a.b bVar = aVar.f[i];
        this.f5207d = new com.google.android.exoplayer2.source.d0.d[fVar.length()];
        for (int i2 = 0; i2 < this.f5207d.length; i2++) {
            int b2 = fVar.b(i2);
            Format format = bVar.j[b2];
            this.f5207d[i2] = new com.google.android.exoplayer2.source.d0.d(new FragmentedMp4Extractor(3, null, new Track(b2, bVar.f5296a, bVar.f5298c, C.f4435b, aVar.g, format, 0, gVarArr, bVar.f5296a == 2 ? 4 : 0, null, null), null), bVar.f5296a, format);
        }
    }

    @Override // com.google.android.exoplayer2.source.d0.g
    public long a(long j, y yVar) {
        a.b bVar = this.f.f[this.f5205b];
        int a2 = bVar.a(j);
        long b2 = bVar.b(a2);
        return b0.a(j, yVar, b2, (b2 >= j || a2 >= bVar.k + (-1)) ? b2 : bVar.b(a2 + 1));
    }

    @Override // com.google.android.exoplayer2.source.d0.g
    public void a(c cVar) {
    }

    @Override // com.google.android.exoplayer2.source.e0.d
    public void a(com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar) {
        a.b[] bVarArr = this.f.f;
        int i = this.f5205b;
        a.b bVar = bVarArr[i];
        int i2 = bVar.k;
        a.b bVar2 = aVar.f[i];
        if (i2 == 0 || bVar2.k == 0) {
            this.g += i2;
        } else {
            int i3 = i2 - 1;
            long b2 = bVar.b(i3) + bVar.a(i3);
            long b3 = bVar2.b(0);
            if (b2 <= b3) {
                this.g += i2;
            } else {
                this.g += bVar.a(b3);
            }
        }
        this.f = aVar;
    }

    @Override // com.google.android.exoplayer2.source.d0.g
    public void a() throws IOException {
        IOException iOException = this.h;
        if (iOException == null) {
            this.f5204a.a();
            return;
        }
        throw iOException;
    }

    @Override // com.google.android.exoplayer2.source.d0.g
    public int a(long j, List<? extends l> list) {
        if (this.h != null || this.f5206c.length() < 2) {
            return list.size();
        }
        return this.f5206c.a(j, list);
    }

    @Override // com.google.android.exoplayer2.source.d0.g
    public final void a(l lVar, long j, long j2, e eVar) {
        int i;
        if (this.h == null) {
            com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar = this.f;
            a.b bVar = aVar.f[this.f5205b];
            if (bVar.k == 0) {
                eVar.f5103b = !aVar.f5293d;
                return;
            }
            if (lVar == null) {
                i = bVar.a(j2);
            } else {
                i = (int) (lVar.e() - this.g);
                if (i < 0) {
                    this.h = new BehindLiveWindowException();
                    return;
                }
            }
            if (i >= bVar.k) {
                eVar.f5103b = !this.f.f5293d;
                return;
            }
            this.f5206c.a(j, j2 - j, a(j));
            long b2 = bVar.b(i);
            long a2 = b2 + bVar.a(i);
            long j3 = lVar == null ? j2 : C.f4435b;
            int i2 = i + this.g;
            int b3 = this.f5206c.b();
            eVar.f5102a = a(this.f5206c.f(), this.e, bVar.a(this.f5206c.b(b3), i), null, i2, b2, a2, j3, this.f5206c.g(), this.f5206c.h(), this.f5207d[b3]);
        }
    }

    @Override // com.google.android.exoplayer2.source.d0.g
    public boolean a(c cVar, boolean z, Exception exc) {
        if (z) {
            f fVar = this.f5206c;
            if (com.google.android.exoplayer2.source.d0.h.a(fVar, fVar.a(cVar.f5096c), exc)) {
                return true;
            }
        }
        return false;
    }

    private static l a(Format format, h hVar, Uri uri, String str, int i, long j, long j2, long j3, int i2, Object obj, com.google.android.exoplayer2.source.d0.d dVar) {
        return new i(hVar, new DataSpec(uri, 0L, -1L, str), format, i2, obj, j, j2, j3, i, 1, j, dVar);
    }

    private long a(long j) {
        com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar = this.f;
        if (!aVar.f5293d) {
            return C.f4435b;
        }
        a.b bVar = aVar.f[this.f5205b];
        int i = bVar.k - 1;
        return (bVar.b(i) + bVar.a(i)) - j;
    }
}
