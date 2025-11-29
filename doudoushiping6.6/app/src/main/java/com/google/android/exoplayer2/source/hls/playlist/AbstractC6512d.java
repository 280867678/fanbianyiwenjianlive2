package com.google.android.exoplayer2.source.hls.playlist;

import com.google.android.exoplayer2.offline.AbstractC6328g;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.playlist.d */
/* loaded from: classes4.dex */
public abstract class AbstractC6512d implements AbstractC6328g<AbstractC6512d, C6515f> {

    /* renamed from: r */
    public final String f20646r;

    /* renamed from: s */
    public final List<String> f20647s;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC6512d(String str, List<String> list) {
        this.f20646r = str;
        this.f20647s = Collections.unmodifiableList(list);
    }
}
