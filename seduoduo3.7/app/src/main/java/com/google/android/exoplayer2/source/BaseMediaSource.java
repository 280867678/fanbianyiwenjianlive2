package com.google.android.exoplayer2.source;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class BaseMediaSource implements MediaSource {

    /* renamed from: a */
    public final ArrayList<MediaSource.MediaSourceCaller> f16498a = new ArrayList<>(1);

    /* renamed from: b */
    public final HashSet<MediaSource.MediaSourceCaller> f16499b = new HashSet<>(1);

    /* renamed from: c */
    public final MediaSourceEventListener.EventDispatcher f16500c = new MediaSourceEventListener.EventDispatcher();

    /* renamed from: d */
    public final DrmSessionEventListener.EventDispatcher f16501d = new DrmSessionEventListener.EventDispatcher();
    @Nullable

    /* renamed from: e */
    public Looper f16502e;
    @Nullable

    /* renamed from: f */
    public Timeline f16503f;

    /* renamed from: a */
    public final void m28272a(Timeline timeline) {
        this.f16503f = timeline;
        Iterator<MediaSource.MediaSourceCaller> it = this.f16498a.iterator();
        while (it.hasNext()) {
            it.next().mo28165a(this, timeline);
        }
    }

    /* renamed from: a */
    public abstract void mo12162a(@Nullable TransferListener transferListener);

    /* renamed from: b */
    public final MediaSourceEventListener.EventDispatcher m28269b(@Nullable MediaSource.MediaPeriodId mediaPeriodId) {
        return this.f16500c.m28162a(0, mediaPeriodId, 0L);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: c */
    public final void mo28168c(MediaSource.MediaSourceCaller mediaSourceCaller) {
        boolean z = !this.f16499b.isEmpty();
        this.f16499b.remove(mediaSourceCaller);
        if (z && this.f16499b.isEmpty()) {
            mo28226e();
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: c */
    public /* synthetic */ boolean mo28169c() {
        return p013c.p017b.p018a.p019a.p040j.MediaSource.m35946b(this);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    @Nullable
    /* renamed from: d */
    public /* synthetic */ Timeline mo28167d() {
        return p013c.p017b.p018a.p019a.p040j.MediaSource.m35947a(this);
    }

    /* renamed from: e */
    public void mo28226e() {
    }

    /* renamed from: f */
    public void mo28224f() {
    }

    /* renamed from: g */
    public final boolean m28268g() {
        return !this.f16499b.isEmpty();
    }

    /* renamed from: h */
    public abstract void mo12158h();

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public final void mo28170b(MediaSource.MediaSourceCaller mediaSourceCaller) {
        Assertions.m25717a(this.f16502e);
        boolean isEmpty = this.f16499b.isEmpty();
        this.f16499b.add(mediaSourceCaller);
        if (isEmpty) {
            mo28224f();
        }
    }

    /* renamed from: a */
    public final MediaSourceEventListener.EventDispatcher m28270a(MediaSource.MediaPeriodId mediaPeriodId, long j) {
        Assertions.m25717a(mediaPeriodId);
        return this.f16500c.m28162a(0, mediaPeriodId, j);
    }

    /* renamed from: a */
    public final MediaSourceEventListener.EventDispatcher m28273a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, long j) {
        return this.f16500c.m28162a(i, mediaPeriodId, j);
    }

    /* renamed from: a */
    public final DrmSessionEventListener.EventDispatcher m28271a(@Nullable MediaSource.MediaPeriodId mediaPeriodId) {
        return this.f16501d.m29481a(0, mediaPeriodId);
    }

    /* renamed from: a */
    public final DrmSessionEventListener.EventDispatcher m28274a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
        return this.f16501d.m29481a(i, mediaPeriodId);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public final void mo28175a(Handler handler, MediaSourceEventListener mediaSourceEventListener) {
        Assertions.m25717a(handler);
        Assertions.m25717a(mediaSourceEventListener);
        this.f16500c.m28160a(handler, mediaSourceEventListener);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public final void mo28171a(MediaSourceEventListener mediaSourceEventListener) {
        this.f16500c.m28152a(mediaSourceEventListener);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public final void mo28176a(Handler handler, DrmSessionEventListener drmSessionEventListener) {
        Assertions.m25717a(handler);
        Assertions.m25717a(drmSessionEventListener);
        this.f16501d.m29480a(handler, drmSessionEventListener);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public final void mo28174a(DrmSessionEventListener drmSessionEventListener) {
        this.f16501d.m29469e(drmSessionEventListener);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public final void mo28172a(MediaSource.MediaSourceCaller mediaSourceCaller, @Nullable TransferListener transferListener) {
        Looper myLooper = Looper.myLooper();
        Looper looper = this.f16502e;
        Assertions.m25714a(looper == null || looper == myLooper);
        Timeline timeline = this.f16503f;
        this.f16498a.add(mediaSourceCaller);
        if (this.f16502e == null) {
            this.f16502e = myLooper;
            this.f16499b.add(mediaSourceCaller);
            mo12162a(transferListener);
        } else if (timeline != null) {
            mo28170b(mediaSourceCaller);
            mediaSourceCaller.mo28165a(this, timeline);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public final void mo28173a(MediaSource.MediaSourceCaller mediaSourceCaller) {
        this.f16498a.remove(mediaSourceCaller);
        if (this.f16498a.isEmpty()) {
            this.f16502e = null;
            this.f16503f = null;
            this.f16499b.clear();
            mo12158h();
            return;
        }
        mo28168c(mediaSourceCaller);
    }
}
