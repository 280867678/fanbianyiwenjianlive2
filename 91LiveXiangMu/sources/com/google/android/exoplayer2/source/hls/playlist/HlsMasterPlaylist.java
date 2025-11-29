package com.google.android.exoplayer2.source.hls.playlist;

import com.google.android.exoplayer2.Format;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class HlsMasterPlaylist extends HlsPlaylist {

    /* loaded from: classes3.dex */
    public static final class HlsUrl {
        public HlsUrl(String str, Format format) {
        }
    }

    public HlsMasterPlaylist(String str, List<String> list, List<HlsUrl> list2, List<HlsUrl> list3, List<HlsUrl> list4, Format format, List<Format> list5) {
        super(str, list);
        Collections.unmodifiableList(list2);
        Collections.unmodifiableList(list3);
        Collections.unmodifiableList(list4);
        if (list5 != null) {
            Collections.unmodifiableList(list5);
        }
    }
}
