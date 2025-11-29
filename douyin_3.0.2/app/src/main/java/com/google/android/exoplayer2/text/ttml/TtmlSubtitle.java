package com.google.android.exoplayer2.text.ttml;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.C2493ab;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.text.ttml.e */
/* loaded from: classes.dex */
final class TtmlSubtitle implements Subtitle {

    /* renamed from: a */
    private final TtmlNode f17479a;

    /* renamed from: b */
    private final long[] f17480b;

    /* renamed from: c */
    private final Map<String, TtmlStyle> f17481c;

    /* renamed from: d */
    private final Map<String, TtmlRegion> f17482d;

    public TtmlSubtitle(TtmlNode bVar, Map<String, TtmlStyle> map, Map<String, TtmlRegion> map2) {
        this.f17479a = bVar;
        this.f17482d = map2;
        this.f17481c = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.f17480b = bVar.m21114b();
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo21020a(long j) {
        int b = C2493ab.m20338b(this.f17480b, j, false, false);
        if (b < this.f17480b.length) {
            return b;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public int mo21019b() {
        return this.f17480b.length;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public long mo21021a(int i) {
        return this.f17480b[i];
    }

    /* renamed from: a */
    TtmlNode m21107a() {
        return this.f17479a;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public List<Cue> mo21018b(long j) {
        return this.f17479a.m21123a(j, this.f17481c, this.f17482d);
    }

    /* renamed from: c */
    Map<String, TtmlStyle> m21106c() {
        return this.f17481c;
    }
}
