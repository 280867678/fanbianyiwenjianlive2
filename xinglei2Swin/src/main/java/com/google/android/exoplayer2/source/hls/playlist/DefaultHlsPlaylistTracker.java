package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher;
import com.google.android.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.google.android.exoplayer2.source.hls.HlsDataSourceFactory;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PlaylistEventListener;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PlaylistResetException;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PlaylistStuckException;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PrimaryPlaylistListener;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.Loader$Callback;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.upstream.ParsingLoadable$Parser;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.UriUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;

public final class DefaultHlsPlaylistTracker implements HlsPlaylistTracker, Loader$Callback<ParsingLoadable<HlsPlaylist>> {
    private static final double PLAYLIST_STUCK_TARGET_DURATION_COEFFICIENT = 3.5d;
    private final HlsDataSourceFactory dataSourceFactory;
    private MediaSourceEventListener$EventDispatcher eventDispatcher;
    private Loader initialPlaylistLoader;
    private long initialStartTimeUs = 1;
    private boolean isLive;
    private final List<PlaylistEventListener> listeners = new ArrayList();
    private HlsMasterPlaylist masterPlaylist;
    private final int minRetryCount;
    private final IdentityHashMap<HlsMasterPlaylist$HlsUrl, MediaPlaylistBundle> playlistBundles = new IdentityHashMap();
    private final ParsingLoadable$Parser<HlsPlaylist> playlistParser;
    private Handler playlistRefreshHandler;
    private HlsMasterPlaylist$HlsUrl primaryHlsUrl;
    private PrimaryPlaylistListener primaryPlaylistListener;
    private HlsMediaPlaylist primaryUrlSnapshot;

    private final class MediaPlaylistBundle implements Loader$Callback<ParsingLoadable<HlsPlaylist>>, Runnable {
        private long blacklistUntilMs;
        private long earliestNextLoadTimeMs;
        private long lastSnapshotChangeMs;
        private long lastSnapshotLoadMs;
        private boolean loadPending;
        private final ParsingLoadable<HlsPlaylist> mediaPlaylistLoadable;
        private final Loader mediaPlaylistLoader = new Loader("DefaultHlsPlaylistTracker:MediaPlaylist");
        private IOException playlistError;
        private HlsMediaPlaylist playlistSnapshot;
        private final HlsMasterPlaylist$HlsUrl playlistUrl;

        public MediaPlaylistBundle(HlsMasterPlaylist$HlsUrl hlsMasterPlaylist$HlsUrl) {
            this.playlistUrl = hlsMasterPlaylist$HlsUrl;
            this.mediaPlaylistLoadable = new ParsingLoadable(DefaultHlsPlaylistTracker.this.dataSourceFactory.createDataSource(4), UriUtil.resolveToUri(DefaultHlsPlaylistTracker.this.masterPlaylist.baseUri, hlsMasterPlaylist$HlsUrl.url), 4, DefaultHlsPlaylistTracker.this.playlistParser);
        }

        public HlsMediaPlaylist getPlaylistSnapshot() {
            return this.playlistSnapshot;
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean isSnapshotValid() {
            /*
            r10 = this;
            r0 = r10.playlistSnapshot;
            r1 = 0;
            if (r0 != 0) goto L_0x0006;
        L_0x0005:
            return r1;
        L_0x0006:
            r2 = android.os.SystemClock.elapsedRealtime();
            r4 = 30000; // 0x7530 float:4.2039E-41 double:1.4822E-319;
            r0 = r10.playlistSnapshot;
            r6 = r0.durationUs;
            r6 = com.google.android.exoplayer2.C.usToMs(r6);
            r4 = java.lang.Math.max(r4, r6);
            r0 = r10.playlistSnapshot;
            r6 = r0.hasEndTag;
            r7 = 1;
            if (r6 != 0) goto L_0x002d;
        L_0x001f:
            r0 = r0.playlistType;
            r6 = 2;
            if (r0 == r6) goto L_0x002d;
        L_0x0024:
            if (r0 == r7) goto L_0x002d;
        L_0x0026:
            r8 = r10.lastSnapshotLoadMs;
            r8 = r8 + r4;
            r0 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1));
            if (r0 <= 0) goto L_0x002e;
        L_0x002d:
            r1 = 1;
        L_0x002e:
            return r1;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.MediaPlaylistBundle.isSnapshotValid():boolean");
        }

        public void release() {
            this.mediaPlaylistLoader.release();
        }

        public void loadPlaylist() {
            this.blacklistUntilMs = 0;
            if (!this.loadPending) {
                if (!this.mediaPlaylistLoader.isLoading()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime < this.earliestNextLoadTimeMs) {
                        this.loadPending = true;
                        DefaultHlsPlaylistTracker.this.playlistRefreshHandler.postDelayed(this, this.earliestNextLoadTimeMs - elapsedRealtime);
                        return;
                    }
                    loadPlaylistImmediately();
                }
            }
        }

        public void maybeThrowPlaylistRefreshError() throws IOException {
            this.mediaPlaylistLoader.maybeThrowError();
            IOException iOException = this.playlistError;
            if (iOException != null) {
                throw iOException;
            }
        }

        public void onLoadCompleted(ParsingLoadable<HlsPlaylist> parsingLoadable, long j, long j2) {
            HlsPlaylist hlsPlaylist = (HlsPlaylist) parsingLoadable.getResult();
            if (hlsPlaylist instanceof HlsMediaPlaylist) {
                processLoadedPlaylist((HlsMediaPlaylist) hlsPlaylist);
                DefaultHlsPlaylistTracker.this.eventDispatcher.loadCompleted(parsingLoadable.dataSpec, 4, j, j2, parsingLoadable.bytesLoaded());
                return;
            }
            this.playlistError = new ParserException("Loaded playlist has unexpected type.");
        }

        public void onLoadCanceled(ParsingLoadable<HlsPlaylist> parsingLoadable, long j, long j2, boolean z) {
            DefaultHlsPlaylistTracker.this.eventDispatcher.loadCanceled(parsingLoadable.dataSpec, 4, j, j2, parsingLoadable.bytesLoaded());
        }

        public int onLoadError(ParsingLoadable<HlsPlaylist> parsingLoadable, long j, long j2, IOException iOException) {
            int i;
            boolean z = iOException instanceof ParserException;
            DefaultHlsPlaylistTracker.this.eventDispatcher.loadError(parsingLoadable.dataSpec, 4, j, j2, parsingLoadable.bytesLoaded(), iOException, z);
            boolean shouldBlacklist = ChunkedTrackBlacklistUtil.shouldBlacklist(iOException);
            int i2 = 0;
            if (!DefaultHlsPlaylistTracker.this.notifyPlaylistError(this.playlistUrl, shouldBlacklist)) {
                if (shouldBlacklist) {
                    i = 0;
                    if (z) {
                        return 3;
                    }
                    if (shouldBlacklist) {
                        i |= blacklistPlaylist();
                    }
                    if (i != 0) {
                        i2 = 2;
                    }
                    return i2;
                }
            }
            i = 1;
            if (z) {
                return 3;
            }
            if (shouldBlacklist) {
                i |= blacklistPlaylist();
            }
            if (i != 0) {
                i2 = 2;
            }
            return i2;
        }

        public void run() {
            this.loadPending = false;
            loadPlaylistImmediately();
        }

        private void loadPlaylistImmediately() {
            long startLoading = this.mediaPlaylistLoader.startLoading(this.mediaPlaylistLoadable, this, DefaultHlsPlaylistTracker.this.minRetryCount);
            MediaSourceEventListener$EventDispatcher access$700 = DefaultHlsPlaylistTracker.this.eventDispatcher;
            ParsingLoadable parsingLoadable = this.mediaPlaylistLoadable;
            access$700.loadStarted(parsingLoadable.dataSpec, parsingLoadable.type, startLoading);
        }

        private void processLoadedPlaylist(HlsMediaPlaylist hlsMediaPlaylist) {
            long size;
            HlsMediaPlaylist hlsMediaPlaylist2 = this.playlistSnapshot;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.lastSnapshotLoadMs = elapsedRealtime;
            this.playlistSnapshot = DefaultHlsPlaylistTracker.this.getLatestPlaylistSnapshot(hlsMediaPlaylist2, hlsMediaPlaylist);
            HlsMediaPlaylist hlsMediaPlaylist3 = this.playlistSnapshot;
            if (hlsMediaPlaylist3 != hlsMediaPlaylist2) {
                this.playlistError = null;
                this.lastSnapshotChangeMs = elapsedRealtime;
                DefaultHlsPlaylistTracker.this.onPlaylistUpdated(this.playlistUrl, hlsMediaPlaylist3);
            } else if (!hlsMediaPlaylist3.hasEndTag) {
                size = hlsMediaPlaylist.mediaSequence + ((long) hlsMediaPlaylist.segments.size());
                hlsMediaPlaylist = this.playlistSnapshot;
                if (size < hlsMediaPlaylist.mediaSequence) {
                    this.playlistError = new PlaylistResetException(this.playlistUrl.url);
                    DefaultHlsPlaylistTracker.this.notifyPlaylistError(this.playlistUrl, false);
                } else {
                    double d = (double) (elapsedRealtime - this.lastSnapshotChangeMs);
                    double usToMs = (double) C.usToMs(hlsMediaPlaylist.targetDurationUs);
                    Double.isNaN(usToMs);
                    if (d > usToMs * DefaultHlsPlaylistTracker.PLAYLIST_STUCK_TARGET_DURATION_COEFFICIENT) {
                        this.playlistError = new PlaylistStuckException(this.playlistUrl.url);
                        DefaultHlsPlaylistTracker.this.notifyPlaylistError(this.playlistUrl, true);
                        blacklistPlaylist();
                    }
                }
            }
            hlsMediaPlaylist = this.playlistSnapshot;
            size = hlsMediaPlaylist.targetDurationUs;
            if (hlsMediaPlaylist == hlsMediaPlaylist2) {
                size /= 2;
            }
            this.earliestNextLoadTimeMs = elapsedRealtime + C.usToMs(size);
            if (this.playlistUrl == DefaultHlsPlaylistTracker.this.primaryHlsUrl && this.playlistSnapshot.hasEndTag == null) {
                loadPlaylist();
            }
        }

        private boolean blacklistPlaylist() {
            this.blacklistUntilMs = SystemClock.elapsedRealtime() + 60000;
            return DefaultHlsPlaylistTracker.this.primaryHlsUrl == this.playlistUrl && !DefaultHlsPlaylistTracker.this.maybeSelectNewPrimaryUrl();
        }
    }

    public DefaultHlsPlaylistTracker(HlsDataSourceFactory hlsDataSourceFactory, int i, ParsingLoadable$Parser<HlsPlaylist> parsingLoadable$Parser) {
        this.dataSourceFactory = hlsDataSourceFactory;
        this.minRetryCount = i;
        this.playlistParser = parsingLoadable$Parser;
    }

    public void start(Uri uri, MediaSourceEventListener$EventDispatcher mediaSourceEventListener$EventDispatcher, PrimaryPlaylistListener primaryPlaylistListener) {
        this.playlistRefreshHandler = new Handler();
        this.eventDispatcher = mediaSourceEventListener$EventDispatcher;
        this.primaryPlaylistListener = primaryPlaylistListener;
        primaryPlaylistListener = new ParsingLoadable(this.dataSourceFactory.createDataSource(4), uri, 4, this.playlistParser);
        Assertions.checkState(this.initialPlaylistLoader == null ? true : null);
        this.initialPlaylistLoader = new Loader("DefaultHlsPlaylistTracker:MasterPlaylist");
        mediaSourceEventListener$EventDispatcher.loadStarted(primaryPlaylistListener.dataSpec, primaryPlaylistListener.type, this.initialPlaylistLoader.startLoading(primaryPlaylistListener, this, this.minRetryCount));
    }

    public void stop() {
        this.primaryHlsUrl = null;
        this.primaryUrlSnapshot = null;
        this.masterPlaylist = null;
        this.initialStartTimeUs = C.TIME_UNSET;
        this.initialPlaylistLoader.release();
        this.initialPlaylistLoader = null;
        for (MediaPlaylistBundle release : this.playlistBundles.values()) {
            release.release();
        }
        this.playlistRefreshHandler.removeCallbacksAndMessages(null);
        this.playlistRefreshHandler = null;
        this.playlistBundles.clear();
    }

    public void addListener(PlaylistEventListener playlistEventListener) {
        this.listeners.add(playlistEventListener);
    }

    public void removeListener(PlaylistEventListener playlistEventListener) {
        this.listeners.remove(playlistEventListener);
    }

    public HlsMasterPlaylist getMasterPlaylist() {
        return this.masterPlaylist;
    }

    public HlsMediaPlaylist getPlaylistSnapshot(HlsMasterPlaylist$HlsUrl hlsMasterPlaylist$HlsUrl) {
        HlsMediaPlaylist playlistSnapshot = ((MediaPlaylistBundle) this.playlistBundles.get(hlsMasterPlaylist$HlsUrl)).getPlaylistSnapshot();
        if (playlistSnapshot != null) {
            maybeSetPrimaryUrl(hlsMasterPlaylist$HlsUrl);
        }
        return playlistSnapshot;
    }

    public long getInitialStartTimeUs() {
        return this.initialStartTimeUs;
    }

    public boolean isSnapshotValid(HlsMasterPlaylist$HlsUrl hlsMasterPlaylist$HlsUrl) {
        return ((MediaPlaylistBundle) this.playlistBundles.get(hlsMasterPlaylist$HlsUrl)).isSnapshotValid();
    }

    public void maybeThrowPrimaryPlaylistRefreshError() throws IOException {
        Loader loader = this.initialPlaylistLoader;
        if (loader != null) {
            loader.maybeThrowError();
        }
        HlsMasterPlaylist$HlsUrl hlsMasterPlaylist$HlsUrl = this.primaryHlsUrl;
        if (hlsMasterPlaylist$HlsUrl != null) {
            maybeThrowPlaylistRefreshError(hlsMasterPlaylist$HlsUrl);
        }
    }

    public void maybeThrowPlaylistRefreshError(HlsMasterPlaylist$HlsUrl hlsMasterPlaylist$HlsUrl) throws IOException {
        ((MediaPlaylistBundle) this.playlistBundles.get(hlsMasterPlaylist$HlsUrl)).maybeThrowPlaylistRefreshError();
    }

    public void refreshPlaylist(HlsMasterPlaylist$HlsUrl hlsMasterPlaylist$HlsUrl) {
        ((MediaPlaylistBundle) this.playlistBundles.get(hlsMasterPlaylist$HlsUrl)).loadPlaylist();
    }

    public boolean isLive() {
        return this.isLive;
    }

    public void onLoadCompleted(ParsingLoadable<HlsPlaylist> parsingLoadable, long j, long j2) {
        HlsMasterPlaylist createSingleVariantMasterPlaylist;
        DefaultHlsPlaylistTracker defaultHlsPlaylistTracker = this;
        HlsPlaylist hlsPlaylist = (HlsPlaylist) parsingLoadable.getResult();
        boolean z = hlsPlaylist instanceof HlsMediaPlaylist;
        if (z) {
            createSingleVariantMasterPlaylist = HlsMasterPlaylist.createSingleVariantMasterPlaylist(hlsPlaylist.baseUri);
        } else {
            createSingleVariantMasterPlaylist = (HlsMasterPlaylist) hlsPlaylist;
        }
        defaultHlsPlaylistTracker.masterPlaylist = createSingleVariantMasterPlaylist;
        defaultHlsPlaylistTracker.primaryHlsUrl = (HlsMasterPlaylist$HlsUrl) createSingleVariantMasterPlaylist.variants.get(0);
        List arrayList = new ArrayList();
        arrayList.addAll(createSingleVariantMasterPlaylist.variants);
        arrayList.addAll(createSingleVariantMasterPlaylist.audios);
        arrayList.addAll(createSingleVariantMasterPlaylist.subtitles);
        createBundles(arrayList);
        MediaPlaylistBundle mediaPlaylistBundle = (MediaPlaylistBundle) defaultHlsPlaylistTracker.playlistBundles.get(defaultHlsPlaylistTracker.primaryHlsUrl);
        if (z) {
            mediaPlaylistBundle.processLoadedPlaylist((HlsMediaPlaylist) hlsPlaylist);
        } else {
            mediaPlaylistBundle.loadPlaylist();
        }
        defaultHlsPlaylistTracker.eventDispatcher.loadCompleted(parsingLoadable.dataSpec, 4, j, j2, parsingLoadable.bytesLoaded());
    }

    public void onLoadCanceled(ParsingLoadable<HlsPlaylist> parsingLoadable, long j, long j2, boolean z) {
        this.eventDispatcher.loadCanceled(parsingLoadable.dataSpec, 4, j, j2, parsingLoadable.bytesLoaded());
    }

    public int onLoadError(ParsingLoadable<HlsPlaylist> parsingLoadable, long j, long j2, IOException iOException) {
        IOException iOException2 = iOException;
        boolean z = iOException2 instanceof ParserException;
        this.eventDispatcher.loadError(parsingLoadable.dataSpec, 4, j, j2, parsingLoadable.bytesLoaded(), iOException2, z);
        return z ? 3 : 0;
    }

    private boolean maybeSelectNewPrimaryUrl() {
        List list = this.masterPlaylist.variants;
        int size = list.size();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < size; i++) {
            MediaPlaylistBundle mediaPlaylistBundle = (MediaPlaylistBundle) this.playlistBundles.get(list.get(i));
            if (elapsedRealtime > mediaPlaylistBundle.blacklistUntilMs) {
                this.primaryHlsUrl = mediaPlaylistBundle.playlistUrl;
                mediaPlaylistBundle.loadPlaylist();
                return true;
            }
        }
        return false;
    }

    private void maybeSetPrimaryUrl(HlsMasterPlaylist$HlsUrl hlsMasterPlaylist$HlsUrl) {
        if (hlsMasterPlaylist$HlsUrl != this.primaryHlsUrl && this.masterPlaylist.variants.contains(hlsMasterPlaylist$HlsUrl)) {
            HlsMediaPlaylist hlsMediaPlaylist = this.primaryUrlSnapshot;
            if (hlsMediaPlaylist == null || !hlsMediaPlaylist.hasEndTag) {
                this.primaryHlsUrl = hlsMasterPlaylist$HlsUrl;
                ((MediaPlaylistBundle) this.playlistBundles.get(this.primaryHlsUrl)).loadPlaylist();
            }
        }
    }

    private void createBundles(List<HlsMasterPlaylist$HlsUrl> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            HlsMasterPlaylist$HlsUrl hlsMasterPlaylist$HlsUrl = (HlsMasterPlaylist$HlsUrl) list.get(i);
            this.playlistBundles.put(hlsMasterPlaylist$HlsUrl, new MediaPlaylistBundle(hlsMasterPlaylist$HlsUrl));
        }
    }

    private void onPlaylistUpdated(HlsMasterPlaylist$HlsUrl hlsMasterPlaylist$HlsUrl, HlsMediaPlaylist hlsMediaPlaylist) {
        if (hlsMasterPlaylist$HlsUrl == this.primaryHlsUrl) {
            if (this.primaryUrlSnapshot == null) {
                this.isLive = hlsMediaPlaylist.hasEndTag ^ 1;
                this.initialStartTimeUs = hlsMediaPlaylist.startTimeUs;
            }
            this.primaryUrlSnapshot = hlsMediaPlaylist;
            this.primaryPlaylistListener.onPrimaryPlaylistRefreshed(hlsMediaPlaylist);
        }
        HlsMediaPlaylist size = this.listeners.size();
        for (hlsMediaPlaylist = null; hlsMediaPlaylist < size; hlsMediaPlaylist++) {
            ((PlaylistEventListener) this.listeners.get(hlsMediaPlaylist)).onPlaylistChanged();
        }
    }

    private boolean notifyPlaylistError(HlsMasterPlaylist$HlsUrl hlsMasterPlaylist$HlsUrl, boolean z) {
        boolean z2 = false;
        for (int i = 0; i < this.listeners.size(); i++) {
            z2 |= ((PlaylistEventListener) this.listeners.get(i)).onPlaylistError(hlsMasterPlaylist$HlsUrl, z) ^ 1;
        }
        return z2;
    }

    private HlsMediaPlaylist getLatestPlaylistSnapshot(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        if (hlsMediaPlaylist2.isNewerThan(hlsMediaPlaylist)) {
            return hlsMediaPlaylist2.copyWith(getLoadedPlaylistStartTimeUs(hlsMediaPlaylist, hlsMediaPlaylist2), getLoadedPlaylistDiscontinuitySequence(hlsMediaPlaylist, hlsMediaPlaylist2));
        }
        if (hlsMediaPlaylist2.hasEndTag != null) {
            hlsMediaPlaylist = hlsMediaPlaylist.copyWithEndTag();
        }
        return hlsMediaPlaylist;
    }

    private long getLoadedPlaylistStartTimeUs(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        if (hlsMediaPlaylist2.hasProgramDateTime) {
            return hlsMediaPlaylist2.startTimeUs;
        }
        HlsMediaPlaylist hlsMediaPlaylist3 = this.primaryUrlSnapshot;
        long j = hlsMediaPlaylist3 != null ? hlsMediaPlaylist3.startTimeUs : 0;
        if (hlsMediaPlaylist == null) {
            return j;
        }
        int size = hlsMediaPlaylist.segments.size();
        HlsMediaPlaylist$Segment firstOldOverlappingSegment = getFirstOldOverlappingSegment(hlsMediaPlaylist, hlsMediaPlaylist2);
        if (firstOldOverlappingSegment != null) {
            return hlsMediaPlaylist.startTimeUs + firstOldOverlappingSegment.relativeStartTimeUs;
        }
        return ((long) size) == hlsMediaPlaylist2.mediaSequence - hlsMediaPlaylist.mediaSequence ? hlsMediaPlaylist.getEndTimeUs() : j;
    }

    private int getLoadedPlaylistDiscontinuitySequence(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        if (hlsMediaPlaylist2.hasDiscontinuitySequence) {
            return hlsMediaPlaylist2.discontinuitySequence;
        }
        HlsMediaPlaylist hlsMediaPlaylist3 = this.primaryUrlSnapshot;
        int i = hlsMediaPlaylist3 != null ? hlsMediaPlaylist3.discontinuitySequence : 0;
        if (hlsMediaPlaylist == null) {
            return i;
        }
        HlsMediaPlaylist$Segment firstOldOverlappingSegment = getFirstOldOverlappingSegment(hlsMediaPlaylist, hlsMediaPlaylist2);
        return firstOldOverlappingSegment != null ? (hlsMediaPlaylist.discontinuitySequence + firstOldOverlappingSegment.relativeDiscontinuitySequence) - ((HlsMediaPlaylist$Segment) hlsMediaPlaylist2.segments.get(0)).relativeDiscontinuitySequence : i;
    }

    private static HlsMediaPlaylist$Segment getFirstOldOverlappingSegment(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        hlsMediaPlaylist2 = (int) (hlsMediaPlaylist2.mediaSequence - hlsMediaPlaylist.mediaSequence);
        hlsMediaPlaylist = hlsMediaPlaylist.segments;
        return hlsMediaPlaylist2 < hlsMediaPlaylist.size() ? (HlsMediaPlaylist$Segment) hlsMediaPlaylist.get(hlsMediaPlaylist2) : null;
    }
}
