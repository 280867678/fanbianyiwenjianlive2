package com.google.android.exoplayer2.source;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.util.Assertions;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.exoplayer2.source.c */
/* loaded from: classes.dex */
public abstract class BaseMediaSource implements MediaSource {

    /* renamed from: a */
    private final ArrayList<MediaSource.AbstractC2368b> f15940a = new ArrayList<>(1);

    /* renamed from: b */
    private final MediaSourceEventListener.C2383a f15941b = new MediaSourceEventListener.C2383a();

    /* renamed from: c */
    private ExoPlayer f15942c;

    /* renamed from: d */
    private Timeline f15943d;

    /* renamed from: e */
    private Object f15944e;

    /* renamed from: a */
    protected abstract void mo21506a();

    /* renamed from: a */
    protected abstract void mo21505a(ExoPlayer hVar, boolean z);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m22092a(Timeline acVar, @Nullable Object obj) {
        this.f15943d = acVar;
        this.f15944e = obj;
        Iterator<MediaSource.AbstractC2368b> it = this.f15940a.iterator();
        while (it.hasNext()) {
            it.next().mo21545a(this, acVar, obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final MediaSourceEventListener.C2383a m22091a(@Nullable MediaSource.C2367a aVar) {
        return this.f15941b.m21448a(0, aVar, 0L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final MediaSourceEventListener.C2383a m22090a(MediaSource.C2367a aVar, long j) {
        Assertions.m20402a(aVar != null);
        return this.f15941b.m21448a(0, aVar, j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final MediaSourceEventListener.C2383a m22093a(int i, @Nullable MediaSource.C2367a aVar, long j) {
        return this.f15941b.m21448a(i, aVar, j);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public final void mo21551a(Handler handler, MediaSourceEventListener tVar) {
        this.f15941b.m21446a(handler, tVar);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public final void mo21548a(MediaSourceEventListener tVar) {
        this.f15941b.m21441a(tVar);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public final void mo21550a(ExoPlayer hVar, boolean z, MediaSource.AbstractC2368b bVar) {
        ExoPlayer hVar2 = this.f15942c;
        Assertions.m20402a(hVar2 == null || hVar2 == hVar);
        this.f15940a.add(bVar);
        if (this.f15942c == null) {
            this.f15942c = hVar;
            mo21505a(hVar, z);
            return;
        }
        Timeline acVar = this.f15943d;
        if (acVar != null) {
            bVar.mo21545a(this, acVar, this.f15944e);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public final void mo21549a(MediaSource.AbstractC2368b bVar) {
        this.f15940a.remove(bVar);
        if (this.f15940a.isEmpty()) {
            this.f15942c = null;
            this.f15943d = null;
            this.f15944e = null;
            mo21506a();
        }
    }
}
