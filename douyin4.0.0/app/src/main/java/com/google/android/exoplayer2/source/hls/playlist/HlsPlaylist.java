package com.google.android.exoplayer2.source.hls.playlist;

import com.google.android.exoplayer2.offline.FilterableManifest;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.playlist.c */
/* loaded from: classes.dex */
public abstract class HlsPlaylist implements FilterableManifest<HlsPlaylist, RenditionKey> {

    /* renamed from: r */
    public final String f18528r;

    /* renamed from: s */
    public final List<String> f18529s;

    /* JADX INFO: Access modifiers changed from: protected */
    public HlsPlaylist(String str, List<String> list) {
        this.f18528r = str;
        this.f18529s = Collections.unmodifiableList(list);
    }
}
