package com.google.android.exoplayer2.text.ttml;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.c;
import com.google.android.exoplayer2.util.b0;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: TtmlSubtitle.java */
/* loaded from: classes.dex */
final class e implements c {
    private final b o0;
    private final long[] p0;
    private final Map<String, TtmlStyle> q0;
    private final Map<String, c> r0;

    public e(b bVar, Map<String, TtmlStyle> map, Map<String, c> map2) {
        this.o0 = bVar;
        this.r0 = map2;
        this.q0 = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.p0 = bVar.b();
    }

    @Override // com.google.android.exoplayer2.text.c
    public int a(long j) {
        int a2 = b0.a(this.p0, j, false, false);
        if (a2 < this.p0.length) {
            return a2;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.c
    public List<Cue> b(long j) {
        return this.o0.a(j, this.q0, this.r0);
    }

    b c() {
        return this.o0;
    }

    Map<String, TtmlStyle> b() {
        return this.q0;
    }

    @Override // com.google.android.exoplayer2.text.c
    public int a() {
        return this.p0.length;
    }

    @Override // com.google.android.exoplayer2.text.c
    public long a(int i) {
        return this.p0[i];
    }
}
