package com.google.android.exoplayer2.source.hls.playlist;

import com.google.android.exoplayer2.offline.FilterableManifest;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class HlsPlaylist implements FilterableManifest<HlsPlaylist> {

    /* renamed from: a */
    public final String f17551a;

    /* renamed from: b */
    public final List<String> f17552b;

    /* renamed from: c */
    public final boolean f17553c;

    public HlsPlaylist(String str, List<String> list, boolean z) {
        this.f17551a = str;
        this.f17552b = Collections.unmodifiableList(list);
        this.f17553c = z;
    }
}
