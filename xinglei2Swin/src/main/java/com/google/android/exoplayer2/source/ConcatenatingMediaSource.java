package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.PlayerMessage.Target;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.Timeline.Period;
import com.google.android.exoplayer2.Timeline.Window;
import com.google.android.exoplayer2.source.MediaSource.MediaPeriodId;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

public class ConcatenatingMediaSource extends CompositeMediaSource<ConcatenatingMediaSource$MediaSourceHolder> implements Target {
    private static final int MSG_ADD = 0;
    private static final int MSG_ADD_MULTIPLE = 1;
    private static final int MSG_CLEAR = 4;
    private static final int MSG_MOVE = 3;
    private static final int MSG_NOTIFY_LISTENER = 5;
    private static final int MSG_ON_COMPLETION = 6;
    private static final int MSG_REMOVE = 2;
    private final boolean isAtomic;
    private boolean listenerNotificationScheduled;
    private final Map<MediaPeriod, ConcatenatingMediaSource$MediaSourceHolder> mediaSourceByMediaPeriod;
    private final List<ConcatenatingMediaSource$MediaSourceHolder> mediaSourceHolders;
    private final List<ConcatenatingMediaSource$MediaSourceHolder> mediaSourcesPublic;
    private final List<ConcatenatingMediaSource$EventDispatcher> pendingOnCompletionActions;
    private int periodCount;
    private ExoPlayer player;
    private final ConcatenatingMediaSource$MediaSourceHolder query;
    private ShuffleOrder shuffleOrder;
    private final Window window;
    private int windowCount;

    private static final class ConcatenatedTimeline extends AbstractConcatenatedTimeline {
        private final HashMap<Object, Integer> childIndexByUid = new HashMap();
        private final int[] firstPeriodInChildIndices;
        private final int[] firstWindowInChildIndices;
        private final int periodCount;
        private final Timeline[] timelines;
        private final Object[] uids;
        private final int windowCount;

        public ConcatenatedTimeline(Collection<ConcatenatingMediaSource$MediaSourceHolder> collection, int i, int i2, ShuffleOrder shuffleOrder, boolean z) {
            super(z, shuffleOrder);
            this.windowCount = i;
            this.periodCount = i2;
            i = collection.size();
            this.firstPeriodInChildIndices = new int[i];
            this.firstWindowInChildIndices = new int[i];
            this.timelines = new Timeline[i];
            this.uids = new Object[i];
            i = 0;
            for (ConcatenatingMediaSource$MediaSourceHolder concatenatingMediaSource$MediaSourceHolder : collection) {
                this.timelines[i] = concatenatingMediaSource$MediaSourceHolder.timeline;
                this.firstPeriodInChildIndices[i] = concatenatingMediaSource$MediaSourceHolder.firstPeriodIndexInChild;
                this.firstWindowInChildIndices[i] = concatenatingMediaSource$MediaSourceHolder.firstWindowIndexInChild;
                shuffleOrder = this.uids;
                shuffleOrder[i] = concatenatingMediaSource$MediaSourceHolder.uid;
                z = i + 1;
                this.childIndexByUid.put(shuffleOrder[i], Integer.valueOf(i));
                boolean z2 = z;
            }
        }

        protected int getChildIndexByPeriodIndex(int i) {
            return Util.binarySearchFloor(this.firstPeriodInChildIndices, i + 1, false, false);
        }

        protected int getChildIndexByWindowIndex(int i) {
            return Util.binarySearchFloor(this.firstWindowInChildIndices, i + 1, false, false);
        }

        protected int getChildIndexByChildUid(Object obj) {
            Integer num = (Integer) this.childIndexByUid.get(obj);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        protected Timeline getTimelineByChildIndex(int i) {
            return this.timelines[i];
        }

        protected int getFirstPeriodIndexByChildIndex(int i) {
            return this.firstPeriodInChildIndices[i];
        }

        protected int getFirstWindowIndexByChildIndex(int i) {
            return this.firstWindowInChildIndices[i];
        }

        protected Object getChildUidByChildIndex(int i) {
            return this.uids[i];
        }

        public int getWindowCount() {
            return this.windowCount;
        }

        public int getPeriodCount() {
            return this.periodCount;
        }
    }

    private static final class DeferredTimeline extends ForwardingTimeline {
        private static final Object DUMMY_ID = new Object();
        private static final DummyTimeline dummyTimeline = new DummyTimeline();
        private static final Period period = new Period();
        private final Object replacedId;

        public DeferredTimeline() {
            this(dummyTimeline, null);
        }

        private DeferredTimeline(Timeline timeline, Object obj) {
            super(timeline);
            this.replacedId = obj;
        }

        public DeferredTimeline cloneWithNewTimeline(Timeline timeline) {
            Object obj = (this.replacedId != null || timeline.getPeriodCount() <= 0) ? this.replacedId : timeline.getPeriod(0, period, true).uid;
            return new DeferredTimeline(timeline, obj);
        }

        public Timeline getTimeline() {
            return this.timeline;
        }

        public Period getPeriod(int i, Period period, boolean z) {
            this.timeline.getPeriod(i, period, z);
            if (Util.areEqual(period.uid, this.replacedId) != 0) {
                period.uid = DUMMY_ID;
            }
            return period;
        }

        public int getIndexOfPeriod(Object obj) {
            Timeline timeline = this.timeline;
            if (DUMMY_ID.equals(obj)) {
                obj = this.replacedId;
            }
            return timeline.getIndexOfPeriod(obj);
        }
    }

    private static final class DummyTimeline extends Timeline {
        public int getIndexOfPeriod(Object obj) {
            return obj == null ? 0 : -1;
        }

        public int getPeriodCount() {
            return 1;
        }

        public int getWindowCount() {
            return 1;
        }

        private DummyTimeline() {
        }

        public Window getWindow(int i, Window window, boolean z, long j) {
            long j2 = 0;
            if (j > 0) {
                j2 = C.TIME_UNSET;
            }
            return window.set(null, C.TIME_UNSET, C.TIME_UNSET, false, true, j2, C.TIME_UNSET, 0, 0, 0);
        }

        public Period getPeriod(int i, Period period, boolean z) {
            return period.set(null, null, 0, C.TIME_UNSET, 0);
        }
    }

    public ConcatenatingMediaSource() {
        this(false, new ShuffleOrder$DefaultShuffleOrder(0));
    }

    public ConcatenatingMediaSource(boolean z) {
        this(z, new ShuffleOrder$DefaultShuffleOrder(0));
    }

    public ConcatenatingMediaSource(boolean z, ShuffleOrder shuffleOrder) {
        this(z, shuffleOrder, new MediaSource[0]);
    }

    public ConcatenatingMediaSource(MediaSource... mediaSourceArr) {
        this(false, mediaSourceArr);
    }

    public ConcatenatingMediaSource(boolean z, MediaSource... mediaSourceArr) {
        this(z, new ShuffleOrder$DefaultShuffleOrder(0), mediaSourceArr);
    }

    public ConcatenatingMediaSource(boolean z, ShuffleOrder shuffleOrder, MediaSource... mediaSourceArr) {
        for (Object checkNotNull : mediaSourceArr) {
            Assertions.checkNotNull(checkNotNull);
        }
        if (shuffleOrder.getLength() > 0) {
            shuffleOrder = shuffleOrder.cloneAndClear();
        }
        this.shuffleOrder = shuffleOrder;
        this.mediaSourceByMediaPeriod = new IdentityHashMap();
        this.mediaSourcesPublic = new ArrayList();
        this.mediaSourceHolders = new ArrayList();
        this.pendingOnCompletionActions = new ArrayList();
        this.query = new ConcatenatingMediaSource$MediaSourceHolder(null);
        this.isAtomic = z;
        this.window = new Window();
        addMediaSources(Arrays.asList(mediaSourceArr));
    }

    public final synchronized void addMediaSource(MediaSource mediaSource) {
        addMediaSource(this.mediaSourcesPublic.size(), mediaSource, null);
    }

    public final synchronized void addMediaSource(MediaSource mediaSource, @Nullable Runnable runnable) {
        addMediaSource(this.mediaSourcesPublic.size(), mediaSource, runnable);
    }

    public final synchronized void addMediaSource(int i, MediaSource mediaSource) {
        addMediaSource(i, mediaSource, null);
    }

    public final synchronized void addMediaSource(int i, MediaSource mediaSource, @Nullable Runnable runnable) {
        Assertions.checkNotNull(mediaSource);
        ConcatenatingMediaSource$MediaSourceHolder concatenatingMediaSource$MediaSourceHolder = new ConcatenatingMediaSource$MediaSourceHolder(mediaSource);
        this.mediaSourcesPublic.add(i, concatenatingMediaSource$MediaSourceHolder);
        if (this.player != null) {
            this.player.createMessage(this).setType(0).setPayload(new ConcatenatingMediaSource$MessageData(i, concatenatingMediaSource$MediaSourceHolder, runnable)).send();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    public final synchronized void addMediaSources(Collection<MediaSource> collection) {
        addMediaSources(this.mediaSourcesPublic.size(), collection, null);
    }

    public final synchronized void addMediaSources(Collection<MediaSource> collection, @Nullable Runnable runnable) {
        addMediaSources(this.mediaSourcesPublic.size(), collection, runnable);
    }

    public final synchronized void addMediaSources(int i, Collection<MediaSource> collection) {
        addMediaSources(i, collection, null);
    }

    public final synchronized void addMediaSources(int i, Collection<MediaSource> collection, @Nullable Runnable runnable) {
        for (MediaSource checkNotNull : collection) {
            Assertions.checkNotNull(checkNotNull);
        }
        Collection arrayList = new ArrayList(collection.size());
        for (MediaSource concatenatingMediaSource$MediaSourceHolder : collection) {
            arrayList.add(new ConcatenatingMediaSource$MediaSourceHolder(concatenatingMediaSource$MediaSourceHolder));
        }
        this.mediaSourcesPublic.addAll(i, arrayList);
        if (this.player != null && collection.isEmpty() == null) {
            this.player.createMessage(this).setType(1).setPayload(new ConcatenatingMediaSource$MessageData(i, arrayList, runnable)).send();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    public final synchronized void removeMediaSource(int i) {
        removeMediaSource(i, null);
    }

    public final synchronized void removeMediaSource(int i, @Nullable Runnable runnable) {
        this.mediaSourcesPublic.remove(i);
        if (this.player != null) {
            this.player.createMessage(this).setType(2).setPayload(new ConcatenatingMediaSource$MessageData(i, null, runnable)).send();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    public final synchronized void moveMediaSource(int i, int i2) {
        moveMediaSource(i, i2, null);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void moveMediaSource(int r3, int r4, @androidx.annotation.Nullable java.lang.Runnable r5) {
        /*
        r2 = this;
        monitor-enter(r2);
        if (r3 != r4) goto L_0x0005;
    L_0x0003:
        monitor-exit(r2);
        return;
    L_0x0005:
        r0 = r2.mediaSourcesPublic;	 Catch:{ all -> 0x0037 }
        r1 = r2.mediaSourcesPublic;	 Catch:{ all -> 0x0037 }
        r1 = r1.remove(r3);	 Catch:{ all -> 0x0037 }
        r0.add(r4, r1);	 Catch:{ all -> 0x0037 }
        r0 = r2.player;	 Catch:{ all -> 0x0037 }
        if (r0 == 0) goto L_0x0030;
    L_0x0014:
        r0 = r2.player;	 Catch:{ all -> 0x0037 }
        r0 = r0.createMessage(r2);	 Catch:{ all -> 0x0037 }
        r1 = 3;
        r0 = r0.setType(r1);	 Catch:{ all -> 0x0037 }
        r1 = new com.google.android.exoplayer2.source.ConcatenatingMediaSource$MessageData;	 Catch:{ all -> 0x0037 }
        r4 = java.lang.Integer.valueOf(r4);	 Catch:{ all -> 0x0037 }
        r1.<init>(r3, r4, r5);	 Catch:{ all -> 0x0037 }
        r3 = r0.setPayload(r1);	 Catch:{ all -> 0x0037 }
        r3.send();	 Catch:{ all -> 0x0037 }
        goto L_0x0035;
    L_0x0030:
        if (r5 == 0) goto L_0x0035;
    L_0x0032:
        r5.run();	 Catch:{ all -> 0x0037 }
    L_0x0035:
        monitor-exit(r2);
        return;
    L_0x0037:
        r3 = move-exception;
        monitor-exit(r2);
        throw r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.ConcatenatingMediaSource.moveMediaSource(int, int, java.lang.Runnable):void");
    }

    public final synchronized void clear() {
        clear(null);
    }

    public final synchronized void clear(@Nullable Runnable runnable) {
        this.mediaSourcesPublic.clear();
        if (this.player != null) {
            this.player.createMessage(this).setType(4).setPayload(runnable != null ? new ConcatenatingMediaSource$EventDispatcher(runnable) : null).send();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    public final synchronized int getSize() {
        return this.mediaSourcesPublic.size();
    }

    public final synchronized MediaSource getMediaSource(int i) {
        return ((ConcatenatingMediaSource$MediaSourceHolder) this.mediaSourcesPublic.get(i)).mediaSource;
    }

    public final synchronized void prepareSourceInternal(ExoPlayer exoPlayer, boolean z) {
        super.prepareSourceInternal(exoPlayer, z);
        this.player = exoPlayer;
        if (this.mediaSourcesPublic.isEmpty() != null) {
            notifyListener();
        } else {
            this.shuffleOrder = this.shuffleOrder.cloneAndInsert(0, this.mediaSourcesPublic.size());
            addMediaSourcesInternal(0, this.mediaSourcesPublic);
            scheduleListenerNotification(null);
        }
    }

    public final MediaPeriod createPeriod(MediaPeriodId mediaPeriodId, Allocator allocator) {
        ConcatenatingMediaSource$MediaSourceHolder concatenatingMediaSource$MediaSourceHolder = (ConcatenatingMediaSource$MediaSourceHolder) this.mediaSourceHolders.get(findMediaSourceHolderByPeriodIndex(mediaPeriodId.periodIndex));
        MediaPeriod deferredMediaPeriod = new DeferredMediaPeriod(concatenatingMediaSource$MediaSourceHolder.mediaSource, mediaPeriodId.copyWithPeriodIndex(mediaPeriodId.periodIndex - concatenatingMediaSource$MediaSourceHolder.firstPeriodIndexInChild), allocator);
        this.mediaSourceByMediaPeriod.put(deferredMediaPeriod, concatenatingMediaSource$MediaSourceHolder);
        concatenatingMediaSource$MediaSourceHolder.activeMediaPeriods.add(deferredMediaPeriod);
        if (concatenatingMediaSource$MediaSourceHolder.isPrepared != null) {
            deferredMediaPeriod.createPeriod();
        }
        return deferredMediaPeriod;
    }

    public final void releasePeriod(MediaPeriod mediaPeriod) {
        ConcatenatingMediaSource$MediaSourceHolder concatenatingMediaSource$MediaSourceHolder = (ConcatenatingMediaSource$MediaSourceHolder) this.mediaSourceByMediaPeriod.remove(mediaPeriod);
        ((DeferredMediaPeriod) mediaPeriod).releasePeriod();
        concatenatingMediaSource$MediaSourceHolder.activeMediaPeriods.remove(mediaPeriod);
        if (concatenatingMediaSource$MediaSourceHolder.activeMediaPeriods.isEmpty() != null && concatenatingMediaSource$MediaSourceHolder.isRemoved != null) {
            releaseChildSource(concatenatingMediaSource$MediaSourceHolder);
        }
    }

    public final void releaseSourceInternal() {
        super.releaseSourceInternal();
        this.mediaSourceHolders.clear();
        this.player = null;
        this.shuffleOrder = this.shuffleOrder.cloneAndClear();
        this.windowCount = 0;
        this.periodCount = 0;
    }

    protected final void onChildSourceInfoRefreshed(ConcatenatingMediaSource$MediaSourceHolder concatenatingMediaSource$MediaSourceHolder, MediaSource mediaSource, Timeline timeline, @Nullable Object obj) {
        updateMediaSourceInternal(concatenatingMediaSource$MediaSourceHolder, timeline);
    }

    @Nullable
    protected MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(ConcatenatingMediaSource$MediaSourceHolder concatenatingMediaSource$MediaSourceHolder, MediaPeriodId mediaPeriodId) {
        for (int i = 0; i < concatenatingMediaSource$MediaSourceHolder.activeMediaPeriods.size(); i++) {
            if (((DeferredMediaPeriod) concatenatingMediaSource$MediaSourceHolder.activeMediaPeriods.get(i)).id.windowSequenceNumber == mediaPeriodId.windowSequenceNumber) {
                return mediaPeriodId.copyWithPeriodIndex(mediaPeriodId.periodIndex + concatenatingMediaSource$MediaSourceHolder.firstPeriodIndexInChild);
            }
        }
        return null;
    }

    protected int getWindowIndexForChildWindowIndex(ConcatenatingMediaSource$MediaSourceHolder concatenatingMediaSource$MediaSourceHolder, int i) {
        return i + concatenatingMediaSource$MediaSourceHolder.firstWindowIndexInChild;
    }

    public final void handleMessage(int i, Object obj) throws ExoPlaybackException {
        ConcatenatingMediaSource$MessageData concatenatingMediaSource$MessageData;
        switch (i) {
            case 0:
                concatenatingMediaSource$MessageData = (ConcatenatingMediaSource$MessageData) obj;
                this.shuffleOrder = this.shuffleOrder.cloneAndInsert(concatenatingMediaSource$MessageData.index, 1);
                addMediaSourceInternal(concatenatingMediaSource$MessageData.index, (ConcatenatingMediaSource$MediaSourceHolder) concatenatingMediaSource$MessageData.customData);
                scheduleListenerNotification(concatenatingMediaSource$MessageData.actionOnCompletion);
                return;
            case 1:
                concatenatingMediaSource$MessageData = (ConcatenatingMediaSource$MessageData) obj;
                this.shuffleOrder = this.shuffleOrder.cloneAndInsert(concatenatingMediaSource$MessageData.index, ((Collection) concatenatingMediaSource$MessageData.customData).size());
                addMediaSourcesInternal(concatenatingMediaSource$MessageData.index, (Collection) concatenatingMediaSource$MessageData.customData);
                scheduleListenerNotification(concatenatingMediaSource$MessageData.actionOnCompletion);
                return;
            case 2:
                concatenatingMediaSource$MessageData = (ConcatenatingMediaSource$MessageData) obj;
                this.shuffleOrder = this.shuffleOrder.cloneAndRemove(concatenatingMediaSource$MessageData.index);
                removeMediaSourceInternal(concatenatingMediaSource$MessageData.index);
                scheduleListenerNotification(concatenatingMediaSource$MessageData.actionOnCompletion);
                return;
            case 3:
                concatenatingMediaSource$MessageData = (ConcatenatingMediaSource$MessageData) obj;
                this.shuffleOrder = this.shuffleOrder.cloneAndRemove(concatenatingMediaSource$MessageData.index);
                this.shuffleOrder = this.shuffleOrder.cloneAndInsert(((Integer) concatenatingMediaSource$MessageData.customData).intValue(), 1);
                moveMediaSourceInternal(concatenatingMediaSource$MessageData.index, ((Integer) concatenatingMediaSource$MessageData.customData).intValue());
                scheduleListenerNotification(concatenatingMediaSource$MessageData.actionOnCompletion);
                return;
            case 4:
                clearInternal();
                scheduleListenerNotification((ConcatenatingMediaSource$EventDispatcher) obj);
                return;
            case 5:
                notifyListener();
                return;
            case 6:
                List list = (List) obj;
                for (i = 0; i < list.size(); i++) {
                    ((ConcatenatingMediaSource$EventDispatcher) list.get(i)).dispatchEvent();
                }
                return;
            default:
                throw new IllegalStateException();
        }
    }

    private void scheduleListenerNotification(@Nullable ConcatenatingMediaSource$EventDispatcher concatenatingMediaSource$EventDispatcher) {
        if (!this.listenerNotificationScheduled) {
            this.player.createMessage(this).setType(5).send();
            this.listenerNotificationScheduled = true;
        }
        if (concatenatingMediaSource$EventDispatcher != null) {
            this.pendingOnCompletionActions.add(concatenatingMediaSource$EventDispatcher);
        }
    }

    private void notifyListener() {
        this.listenerNotificationScheduled = false;
        List emptyList = this.pendingOnCompletionActions.isEmpty() ? Collections.emptyList() : new ArrayList(this.pendingOnCompletionActions);
        this.pendingOnCompletionActions.clear();
        refreshSourceInfo(new ConcatenatedTimeline(this.mediaSourceHolders, this.windowCount, this.periodCount, this.shuffleOrder, this.isAtomic), null);
        if (!emptyList.isEmpty()) {
            this.player.createMessage(this).setType(6).setPayload(emptyList).send();
        }
    }

    private void addMediaSourceInternal(int i, ConcatenatingMediaSource$MediaSourceHolder concatenatingMediaSource$MediaSourceHolder) {
        if (i > 0) {
            ConcatenatingMediaSource$MediaSourceHolder concatenatingMediaSource$MediaSourceHolder2 = (ConcatenatingMediaSource$MediaSourceHolder) this.mediaSourceHolders.get(i - 1);
            concatenatingMediaSource$MediaSourceHolder.reset(i, concatenatingMediaSource$MediaSourceHolder2.firstWindowIndexInChild + concatenatingMediaSource$MediaSourceHolder2.timeline.getWindowCount(), concatenatingMediaSource$MediaSourceHolder2.firstPeriodIndexInChild + concatenatingMediaSource$MediaSourceHolder2.timeline.getPeriodCount());
        } else {
            concatenatingMediaSource$MediaSourceHolder.reset(i, 0, 0);
        }
        correctOffsets(i, 1, concatenatingMediaSource$MediaSourceHolder.timeline.getWindowCount(), concatenatingMediaSource$MediaSourceHolder.timeline.getPeriodCount());
        this.mediaSourceHolders.add(i, concatenatingMediaSource$MediaSourceHolder);
        prepareChildSource(concatenatingMediaSource$MediaSourceHolder, concatenatingMediaSource$MediaSourceHolder.mediaSource);
    }

    private void addMediaSourcesInternal(int i, Collection<ConcatenatingMediaSource$MediaSourceHolder> collection) {
        for (ConcatenatingMediaSource$MediaSourceHolder addMediaSourceInternal : collection) {
            int i2 = i + 1;
            addMediaSourceInternal(i, addMediaSourceInternal);
            i = i2;
        }
    }

    private void updateMediaSourceInternal(ConcatenatingMediaSource$MediaSourceHolder concatenatingMediaSource$MediaSourceHolder, Timeline timeline) {
        if (concatenatingMediaSource$MediaSourceHolder != null) {
            ForwardingTimeline forwardingTimeline = concatenatingMediaSource$MediaSourceHolder.timeline;
            if (forwardingTimeline.getTimeline() != timeline) {
                int windowCount = timeline.getWindowCount() - forwardingTimeline.getWindowCount();
                int periodCount = timeline.getPeriodCount() - forwardingTimeline.getPeriodCount();
                int i = 0;
                if (!(windowCount == 0 && periodCount == 0)) {
                    correctOffsets(concatenatingMediaSource$MediaSourceHolder.childIndex + 1, 0, windowCount, periodCount);
                }
                concatenatingMediaSource$MediaSourceHolder.timeline = forwardingTimeline.cloneWithNewTimeline(timeline);
                if (!(concatenatingMediaSource$MediaSourceHolder.isPrepared || timeline.isEmpty())) {
                    timeline.getWindow(0, this.window);
                    long positionInFirstPeriodUs = this.window.getPositionInFirstPeriodUs() + this.window.getDefaultPositionUs();
                    while (i < concatenatingMediaSource$MediaSourceHolder.activeMediaPeriods.size()) {
                        DeferredMediaPeriod deferredMediaPeriod = (DeferredMediaPeriod) concatenatingMediaSource$MediaSourceHolder.activeMediaPeriods.get(i);
                        deferredMediaPeriod.setDefaultPreparePositionUs(positionInFirstPeriodUs);
                        deferredMediaPeriod.createPeriod();
                        i++;
                    }
                    concatenatingMediaSource$MediaSourceHolder.isPrepared = true;
                }
                scheduleListenerNotification(null);
                return;
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    private void clearInternal() {
        for (int size = this.mediaSourceHolders.size() - 1; size >= 0; size--) {
            removeMediaSourceInternal(size);
        }
    }

    private void removeMediaSourceInternal(int i) {
        ConcatenatingMediaSource$MediaSourceHolder concatenatingMediaSource$MediaSourceHolder = (ConcatenatingMediaSource$MediaSourceHolder) this.mediaSourceHolders.remove(i);
        ForwardingTimeline forwardingTimeline = concatenatingMediaSource$MediaSourceHolder.timeline;
        correctOffsets(i, -1, -forwardingTimeline.getWindowCount(), -forwardingTimeline.getPeriodCount());
        concatenatingMediaSource$MediaSourceHolder.isRemoved = true;
        if (concatenatingMediaSource$MediaSourceHolder.activeMediaPeriods.isEmpty() != 0) {
            releaseChildSource(concatenatingMediaSource$MediaSourceHolder);
        }
    }

    private void moveMediaSourceInternal(int i, int i2) {
        int min = Math.min(i, i2);
        int max = Math.max(i, i2);
        int i3 = ((ConcatenatingMediaSource$MediaSourceHolder) this.mediaSourceHolders.get(min)).firstWindowIndexInChild;
        int i4 = ((ConcatenatingMediaSource$MediaSourceHolder) this.mediaSourceHolders.get(min)).firstPeriodIndexInChild;
        List list = this.mediaSourceHolders;
        list.add(i2, list.remove(i));
        while (min <= max) {
            ConcatenatingMediaSource$MediaSourceHolder concatenatingMediaSource$MediaSourceHolder = (ConcatenatingMediaSource$MediaSourceHolder) this.mediaSourceHolders.get(min);
            concatenatingMediaSource$MediaSourceHolder.firstWindowIndexInChild = i3;
            concatenatingMediaSource$MediaSourceHolder.firstPeriodIndexInChild = i4;
            i3 += concatenatingMediaSource$MediaSourceHolder.timeline.getWindowCount();
            i4 += concatenatingMediaSource$MediaSourceHolder.timeline.getPeriodCount();
            min++;
        }
    }

    private void correctOffsets(int i, int i2, int i3, int i4) {
        this.windowCount += i3;
        this.periodCount += i4;
        while (i < this.mediaSourceHolders.size()) {
            ConcatenatingMediaSource$MediaSourceHolder concatenatingMediaSource$MediaSourceHolder = (ConcatenatingMediaSource$MediaSourceHolder) this.mediaSourceHolders.get(i);
            concatenatingMediaSource$MediaSourceHolder.childIndex += i2;
            concatenatingMediaSource$MediaSourceHolder = (ConcatenatingMediaSource$MediaSourceHolder) this.mediaSourceHolders.get(i);
            concatenatingMediaSource$MediaSourceHolder.firstWindowIndexInChild += i3;
            concatenatingMediaSource$MediaSourceHolder = (ConcatenatingMediaSource$MediaSourceHolder) this.mediaSourceHolders.get(i);
            concatenatingMediaSource$MediaSourceHolder.firstPeriodIndexInChild += i4;
            i++;
        }
    }

    private int findMediaSourceHolderByPeriodIndex(int i) {
        ConcatenatingMediaSource$MediaSourceHolder concatenatingMediaSource$MediaSourceHolder = this.query;
        concatenatingMediaSource$MediaSourceHolder.firstPeriodIndexInChild = i;
        int binarySearch = Collections.binarySearch(this.mediaSourceHolders, concatenatingMediaSource$MediaSourceHolder);
        if (binarySearch < 0) {
            return (-binarySearch) - 2;
        }
        while (binarySearch < this.mediaSourceHolders.size() - 1) {
            int i2 = binarySearch + 1;
            if (((ConcatenatingMediaSource$MediaSourceHolder) this.mediaSourceHolders.get(i2)).firstPeriodIndexInChild != i) {
                break;
            }
            binarySearch = i2;
        }
        return binarySearch;
    }
}
