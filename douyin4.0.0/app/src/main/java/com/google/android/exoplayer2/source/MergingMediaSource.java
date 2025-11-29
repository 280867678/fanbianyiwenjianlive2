package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.upstream.Allocator;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes.dex */
public final class MergingMediaSource extends CompositeMediaSource<Integer> {

    /* renamed from: a */
    private static final int f17769a = -1;

    /* renamed from: b */
    private final MediaSource[] f17770b;

    /* renamed from: c */
    private final ArrayList<MediaSource> f17771c;

    /* renamed from: d */
    private final CompositeSequenceableLoaderFactory f17772d;

    /* renamed from: e */
    private Timeline f17773e;

    /* renamed from: f */
    private Object f17774f;

    /* renamed from: g */
    private int f17775g;

    /* renamed from: h */
    private IllegalMergeException f17776h;

    /* loaded from: classes.dex */
    public static final class IllegalMergeException extends IOException {
        public static final int REASON_PERIOD_COUNT_MISMATCH = 0;
        public final int reason;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface Reason {
        }

        public IllegalMergeException(int i) {
            this.reason = i;
        }
    }

    public MergingMediaSource(MediaSource... sVarArr) {
        this(new DefaultCompositeSequenceableLoaderFactory(), sVarArr);
    }

    public MergingMediaSource(CompositeSequenceableLoaderFactory gVar, MediaSource... sVarArr) {
        this.f17770b = sVarArr;
        this.f17772d = gVar;
        this.f17771c = new ArrayList<>(Arrays.asList(sVarArr));
        this.f17775g = -1;
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo24090a(ExoPlayer hVar, boolean z) {
        super.mo24090a(hVar, z);
        for (int i = 0; i < this.f17770b.length; i++) {
            m24434a((MergingMediaSource) Integer.valueOf(i), this.f17770b[i]);
        }
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo24083b() throws IOException {
        IllegalMergeException illegalMergeException = this.f17776h;
        if (illegalMergeException == null) {
            super.mo24083b();
            return;
        }
        throw illegalMergeException;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo24088a(MediaSource.C2729a aVar, Allocator bVar) {
        MediaPeriod[] rVarArr = new MediaPeriod[this.f17770b.length];
        for (int i = 0; i < rVarArr.length; i++) {
            rVarArr[i] = this.f17770b[i].mo24088a(aVar, bVar);
        }
        return new MergingMediaPeriod(this.f17772d, rVarArr);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo24089a(MediaPeriod rVar) {
        MergingMediaPeriod uVar = (MergingMediaPeriod) rVar;
        int i = 0;
        while (true) {
            MediaSource[] sVarArr = this.f17770b;
            if (i < sVarArr.length) {
                sVarArr[i].mo24089a(uVar.f18910a[i]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo24091a() {
        super.mo24091a();
        this.f17773e = null;
        this.f17774f = null;
        this.f17775g = -1;
        this.f17776h = null;
        this.f17771c.clear();
        Collections.addAll(this.f17771c, this.f17770b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo24149a(Integer num, MediaSource sVar, Timeline acVar, @Nullable Object obj) {
        if (this.f17776h == null) {
            this.f17776h = m24802a(acVar);
        }
        if (this.f17776h == null) {
            this.f17771c.remove(sVar);
            if (sVar == this.f17770b[0]) {
                this.f17773e = acVar;
                this.f17774f = obj;
            }
            if (this.f17771c.isEmpty()) {
                m24677a(this.f17773e, this.f17774f);
            }
        }
    }

    /* renamed from: a */
    private IllegalMergeException m24802a(Timeline acVar) {
        if (this.f17775g == -1) {
            this.f17775g = acVar.mo24141c();
            return null;
        } else if (acVar.mo24141c() != this.f17775g) {
            return new IllegalMergeException(0);
        } else {
            return null;
        }
    }
}
