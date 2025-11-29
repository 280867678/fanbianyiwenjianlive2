package com.google.android.exoplayer2.source.hls.playlist;

import com.google.android.exoplayer2.offline.FilterableManifest;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.playlist.c */
/* loaded from: classes.dex */
public abstract class HlsPlaylist implements FilterableManifest<HlsPlaylist, RenditionKey> {

    /* renamed from: r */
    public final String f16502r;

    /* renamed from: s */
    public final List<String> f16503s;

    /* JADX INFO: Access modifiers changed from: protected */
    public HlsPlaylist(String str, List<String> list) {
        this.f16502r = str;
        this.f16503s = Collections.unmodifiableList(list);
    }
}
