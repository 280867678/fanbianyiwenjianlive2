package com.google.android.exoplayer2.source;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import java.io.IOException;

/* loaded from: classes.dex */
public interface MediaSource {

    /* loaded from: classes.dex */
    public static final class MediaPeriodId extends com.google.android.exoplayer2.source.MediaPeriodId {
        public MediaPeriodId(Object obj) {
            super(obj);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriodId
        /* renamed from: a */
        public MediaPeriodId mo28166a(Object obj) {
            return new MediaPeriodId(super.mo28166a(obj));
        }

        public MediaPeriodId(Object obj, long j) {
            super(obj, j);
        }

        public MediaPeriodId(Object obj, long j, int i) {
            super(obj, j, i);
        }

        public MediaPeriodId(Object obj, int i, int i2, long j) {
            super(obj, i, i2, j);
        }

        public MediaPeriodId(com.google.android.exoplayer2.source.MediaPeriodId mediaPeriodId) {
            super(mediaPeriodId);
        }
    }

    /* loaded from: classes.dex */
    public interface MediaSourceCaller {
        /* renamed from: a */
        void mo28165a(MediaSource mediaSource, Timeline timeline);
    }

    /* renamed from: a */
    MediaItem mo12168a();

    /* renamed from: a */
    MediaPeriod mo12165a(MediaPeriodId mediaPeriodId, Allocator allocator, long j);

    /* renamed from: a */
    void mo28176a(Handler handler, DrmSessionEventListener drmSessionEventListener);

    /* renamed from: a */
    void mo28175a(Handler handler, MediaSourceEventListener mediaSourceEventListener);

    /* renamed from: a */
    void mo28174a(DrmSessionEventListener drmSessionEventListener);

    /* renamed from: a */
    void mo12166a(MediaPeriod mediaPeriod);

    /* renamed from: a */
    void mo28173a(MediaSourceCaller mediaSourceCaller);

    /* renamed from: a */
    void mo28172a(MediaSourceCaller mediaSourceCaller, @Nullable TransferListener transferListener);

    /* renamed from: a */
    void mo28171a(MediaSourceEventListener mediaSourceEventListener);

    /* renamed from: b */
    void mo12161b() throws IOException;

    /* renamed from: b */
    void mo28170b(MediaSourceCaller mediaSourceCaller);

    /* renamed from: c */
    void mo28168c(MediaSourceCaller mediaSourceCaller);

    /* renamed from: c */
    boolean mo28169c();

    @Nullable
    /* renamed from: d */
    Timeline mo28167d();
}
