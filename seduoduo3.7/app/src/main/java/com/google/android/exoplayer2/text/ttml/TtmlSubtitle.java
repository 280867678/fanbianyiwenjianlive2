package com.google.android.exoplayer2.text.ttml;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Util;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class TtmlSubtitle implements Subtitle {

    /* renamed from: a */
    public final TtmlNode f18349a;

    /* renamed from: b */
    public final long[] f18350b;

    /* renamed from: c */
    public final Map<String, TtmlStyle> f18351c;

    /* renamed from: d */
    public final Map<String, TtmlRegion> f18352d;

    /* renamed from: e */
    public final Map<String, String> f18353e;

    public TtmlSubtitle(TtmlNode ttmlNode, Map<String, TtmlStyle> map, Map<String, TtmlRegion> map2, Map<String, String> map3) {
        this.f18349a = ttmlNode;
        this.f18352d = map2;
        this.f18353e = map3;
        this.f18351c = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.f18350b = ttmlNode.m26752b();
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo26614a(long j) {
        int a = Util.m25314a(this.f18350b, j, false, false);
        if (a < this.f18350b.length) {
            return a;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public List<Cue> mo26612b(long j) {
        return this.f18349a.m26761a(j, this.f18351c, this.f18352d, this.f18353e);
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo26616a() {
        return this.f18350b.length;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public long mo26615a(int i) {
        return this.f18350b[i];
    }
}
