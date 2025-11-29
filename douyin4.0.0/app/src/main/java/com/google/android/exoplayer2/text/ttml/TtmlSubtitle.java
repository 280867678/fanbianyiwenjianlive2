package com.google.android.exoplayer2.text.ttml;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.C2855ab;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.text.ttml.e */
/* loaded from: classes.dex */
final class TtmlSubtitle implements Subtitle {

    /* renamed from: a */
    private final TtmlNode f19505a;

    /* renamed from: b */
    private final long[] f19506b;

    /* renamed from: c */
    private final Map<String, TtmlStyle> f19507c;

    /* renamed from: d */
    private final Map<String, TtmlRegion> f19508d;

    public TtmlSubtitle(TtmlNode bVar, Map<String, TtmlStyle> map, Map<String, TtmlRegion> map2) {
        this.f19505a = bVar;
        this.f19508d = map2;
        this.f19507c = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.f19506b = bVar.m23699b();
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo23605a(long j) {
        int b = C2855ab.m22923b(this.f19506b, j, false, false);
        if (b < this.f19506b.length) {
            return b;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public int mo23604b() {
        return this.f19506b.length;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public long mo23606a(int i) {
        return this.f19506b[i];
    }

    /* renamed from: a */
    TtmlNode m23692a() {
        return this.f19505a;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public List<Cue> mo23603b(long j) {
        return this.f19505a.m23708a(j, this.f19507c, this.f19508d);
    }

    /* renamed from: c */
    Map<String, TtmlStyle> m23691c() {
        return this.f19507c;
    }
}
