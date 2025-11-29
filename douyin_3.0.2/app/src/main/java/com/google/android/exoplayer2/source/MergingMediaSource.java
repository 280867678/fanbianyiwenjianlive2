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
    private static final int f15743a = -1;

    /* renamed from: b */
    private final MediaSource[] f15744b;

    /* renamed from: c */
    private final ArrayList<MediaSource> f15745c;

    /* renamed from: d */
    private final CompositeSequenceableLoaderFactory f15746d;

    /* renamed from: e */
    private Timeline f15747e;

    /* renamed from: f */
    private Object f15748f;

    /* renamed from: g */
    private int f15749g;

    /* renamed from: h */
    private IllegalMergeException f15750h;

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
        this.f15744b = sVarArr;
        this.f15746d = gVar;
        this.f15745c = new ArrayList<>(Arrays.asList(sVarArr));
        this.f15749g = -1;
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo21505a(ExoPlayer hVar, boolean z) {
        super.mo21505a(hVar, z);
        for (int i = 0; i < this.f15744b.length; i++) {
            m21849a((MergingMediaSource) Integer.valueOf(i), this.f15744b[i]);
        }
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo21498b() throws IOException {
        IllegalMergeException illegalMergeException = this.f15750h;
        if (illegalMergeException == null) {
            super.mo21498b();
            return;
        }
        throw illegalMergeException;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo21503a(MediaSource.C2367a aVar, Allocator bVar) {
        MediaPeriod[] rVarArr = new MediaPeriod[this.f15744b.length];
        for (int i = 0; i < rVarArr.length; i++) {
            rVarArr[i] = this.f15744b[i].mo21503a(aVar, bVar);
        }
        return new MergingMediaPeriod(this.f15746d, rVarArr);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo21504a(MediaPeriod rVar) {
        MergingMediaPeriod uVar = (MergingMediaPeriod) rVar;
        int i = 0;
        while (true) {
            MediaSource[] sVarArr = this.f15744b;
            if (i < sVarArr.length) {
                sVarArr[i].mo21504a(uVar.f16884a[i]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo21506a() {
        super.mo21506a();
        this.f15747e = null;
        this.f15748f = null;
        this.f15749g = -1;
        this.f15750h = null;
        this.f15745c.clear();
        Collections.addAll(this.f15745c, this.f15744b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo21564a(Integer num, MediaSource sVar, Timeline acVar, @Nullable Object obj) {
        if (this.f15750h == null) {
            this.f15750h = m22217a(acVar);
        }
        if (this.f15750h == null) {
            this.f15745c.remove(sVar);
            if (sVar == this.f15744b[0]) {
                this.f15747e = acVar;
                this.f15748f = obj;
            }
            if (this.f15745c.isEmpty()) {
                m22092a(this.f15747e, this.f15748f);
            }
        }
    }

    /* renamed from: a */
    private IllegalMergeException m22217a(Timeline acVar) {
        if (this.f15749g == -1) {
            this.f15749g = acVar.mo21556c();
            return null;
        } else if (acVar.mo21556c() != this.f15749g) {
            return new IllegalMergeException(0);
        } else {
            return null;
        }
    }
}
