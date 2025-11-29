package com.google.android.exoplayer2.source.hls.playlist;

import com.google.android.exoplayer2.Format;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class HlsMasterPlaylist extends HlsPlaylist {
    public final List<HlsMasterPlaylist$HlsUrl> audios;
    public final Format muxedAudioFormat;
    public final List<Format> muxedCaptionFormats;
    public final List<HlsMasterPlaylist$HlsUrl> subtitles;
    public final List<HlsMasterPlaylist$HlsUrl> variants;

    public HlsMasterPlaylist(String str, List<String> list, List<HlsMasterPlaylist$HlsUrl> list2, List<HlsMasterPlaylist$HlsUrl> list3, List<HlsMasterPlaylist$HlsUrl> list4, Format format, List<Format> list5) {
        super(str, list);
        this.variants = Collections.unmodifiableList(list2);
        this.audios = Collections.unmodifiableList(list3);
        this.subtitles = Collections.unmodifiableList(list4);
        this.muxedAudioFormat = format;
        this.muxedCaptionFormats = list5 != null ? Collections.unmodifiableList(list5) : null;
    }

    public HlsMasterPlaylist copy(List<RenditionKey> list) {
        return new HlsMasterPlaylist(this.baseUri, this.tags, copyRenditionsList(this.variants, 0, list), copyRenditionsList(this.audios, 1, list), copyRenditionsList(this.subtitles, 2, list), this.muxedAudioFormat, this.muxedCaptionFormats);
    }

    public static HlsMasterPlaylist createSingleVariantMasterPlaylist(String str) {
        List singletonList = Collections.singletonList(HlsMasterPlaylist$HlsUrl.createMediaPlaylistHlsUrl(str));
        List emptyList = Collections.emptyList();
        return new HlsMasterPlaylist(null, Collections.emptyList(), singletonList, emptyList, emptyList, null, null);
    }

    private static List<HlsMasterPlaylist$HlsUrl> copyRenditionsList(List<HlsMasterPlaylist$HlsUrl> list, int i, List<RenditionKey> list2) {
        List<HlsMasterPlaylist$HlsUrl> arrayList = new ArrayList(list2.size());
        int i2 = 0;
        while (i2 < list.size()) {
            HlsMasterPlaylist$HlsUrl hlsMasterPlaylist$HlsUrl = (HlsMasterPlaylist$HlsUrl) list.get(i2);
            for (int i3 = 0; i3 < list2.size(); i3++) {
                RenditionKey renditionKey = (RenditionKey) list2.get(i3);
                if (renditionKey.type == i && renditionKey.trackIndex == i2) {
                    arrayList.add(hlsMasterPlaylist$HlsUrl);
                    break;
                }
            }
            i2++;
        }
        return arrayList;
    }
}
