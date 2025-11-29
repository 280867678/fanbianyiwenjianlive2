package com.google.android.exoplayer2.source.hls.offline;

import android.net.Uri;
import com.google.android.exoplayer2.offline.DownloaderConstructorHelper;
import com.google.android.exoplayer2.offline.SegmentDownloader;
import com.google.android.exoplayer2.offline.SegmentDownloader$Segment;
import com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$HlsUrl;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser;
import com.google.android.exoplayer2.source.hls.playlist.RenditionKey;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.UriUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public final class HlsDownloader extends SegmentDownloader<HlsPlaylist, RenditionKey> {
    public HlsDownloader(Uri uri, List<RenditionKey> list, DownloaderConstructorHelper downloaderConstructorHelper) {
        super(uri, list, downloaderConstructorHelper);
    }

    protected HlsPlaylist getManifest(DataSource dataSource, Uri uri) throws IOException {
        return loadManifest(dataSource, uri);
    }

    protected List<SegmentDownloader$Segment> getSegments(DataSource dataSource, HlsPlaylist hlsPlaylist, boolean z) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (hlsPlaylist instanceof HlsMasterPlaylist) {
            HlsMasterPlaylist hlsMasterPlaylist = (HlsMasterPlaylist) hlsPlaylist;
            addResolvedUris(hlsMasterPlaylist.baseUri, hlsMasterPlaylist.variants, arrayList);
            addResolvedUris(hlsMasterPlaylist.baseUri, hlsMasterPlaylist.audios, arrayList);
            addResolvedUris(hlsMasterPlaylist.baseUri, hlsMasterPlaylist.subtitles, arrayList);
        } else {
            arrayList.add(Uri.parse(hlsPlaylist.baseUri));
        }
        hlsPlaylist = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            try {
                HlsMediaPlaylist hlsMediaPlaylist = (HlsMediaPlaylist) loadManifest(dataSource, uri);
                hlsPlaylist.add(new SegmentDownloader$Segment(hlsMediaPlaylist.startTimeUs, new DataSpec(uri)));
                HlsMediaPlaylist$Segment hlsMediaPlaylist$Segment = null;
                List list = hlsMediaPlaylist.segments;
                for (int i = 0; i < list.size(); i++) {
                    HlsMediaPlaylist$Segment hlsMediaPlaylist$Segment2 = (HlsMediaPlaylist$Segment) list.get(i);
                    HlsMediaPlaylist$Segment hlsMediaPlaylist$Segment3 = hlsMediaPlaylist$Segment2.initializationSegment;
                    if (!(hlsMediaPlaylist$Segment3 == null || hlsMediaPlaylist$Segment3 == r2)) {
                        addSegment(hlsPlaylist, hlsMediaPlaylist, hlsMediaPlaylist$Segment3, hashSet);
                        hlsMediaPlaylist$Segment = hlsMediaPlaylist$Segment3;
                    }
                    addSegment(hlsPlaylist, hlsMediaPlaylist, hlsMediaPlaylist$Segment2, hashSet);
                }
            } catch (IOException e) {
                if (z) {
                    hlsPlaylist.add(new SegmentDownloader$Segment(0, new DataSpec(uri)));
                } else {
                    throw e;
                }
            }
        }
        return hlsPlaylist;
    }

    private static HlsPlaylist loadManifest(DataSource dataSource, Uri uri) throws IOException {
        ParsingLoadable parsingLoadable = new ParsingLoadable(dataSource, uri, 4, new HlsPlaylistParser());
        parsingLoadable.load();
        return (HlsPlaylist) parsingLoadable.getResult();
    }

    private static void addSegment(ArrayList<SegmentDownloader$Segment> arrayList, HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist$Segment hlsMediaPlaylist$Segment, HashSet<Uri> hashSet) {
        long j = hlsMediaPlaylist.startTimeUs + hlsMediaPlaylist$Segment.relativeStartTimeUs;
        String str = hlsMediaPlaylist$Segment.fullSegmentEncryptionKeyUri;
        if (str != null) {
            Uri resolveToUri = UriUtil.resolveToUri(hlsMediaPlaylist.baseUri, str);
            if (hashSet.add(resolveToUri) != null) {
                arrayList.add(new SegmentDownloader$Segment(j, new DataSpec(resolveToUri)));
            }
        }
        arrayList.add(new SegmentDownloader$Segment(j, new DataSpec(UriUtil.resolveToUri(hlsMediaPlaylist.baseUri, hlsMediaPlaylist$Segment.url), hlsMediaPlaylist$Segment.byterangeOffset, hlsMediaPlaylist$Segment.byterangeLength, null)));
    }

    private static void addResolvedUris(String str, List<HlsMasterPlaylist$HlsUrl> list, List<Uri> list2) {
        for (int i = 0; i < list.size(); i++) {
            list2.add(UriUtil.resolveToUri(str, ((HlsMasterPlaylist$HlsUrl) list.get(i)).url));
        }
    }
}
