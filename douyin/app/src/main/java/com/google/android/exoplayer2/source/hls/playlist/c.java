package com.google.android.exoplayer2.source.hls.playlist;

import com.google.android.exoplayer2.offline.f;
import java.util.Collections;
import java.util.List;

/* compiled from: HlsPlaylist.java */
/* loaded from: classes.dex */
public abstract class c implements f<c, RenditionKey> {

    /* renamed from: a  reason: collision with root package name */
    public final String f5256a;

    /* renamed from: b  reason: collision with root package name */
    public final List<String> f5257b;

    /* JADX INFO: Access modifiers changed from: protected */
    public c(String str, List<String> list) {
        this.f5256a = str;
        this.f5257b = Collections.unmodifiableList(list);
    }
}
