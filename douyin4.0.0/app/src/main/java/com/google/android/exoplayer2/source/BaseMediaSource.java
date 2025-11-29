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
    private final ArrayList<MediaSource.AbstractC2730b> f17966a = new ArrayList<>(1);

    /* renamed from: b */
    private final MediaSourceEventListener.C2745a f17967b = new MediaSourceEventListener.C2745a();

    /* renamed from: c */
    private ExoPlayer f17968c;

    /* renamed from: d */
    private Timeline f17969d;

    /* renamed from: e */
    private Object f17970e;

    /* renamed from: a */
    protected abstract void mo24091a();

    /* renamed from: a */
    protected abstract void mo24090a(ExoPlayer hVar, boolean z);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m24677a(Timeline acVar, @Nullable Object obj) {
        this.f17969d = acVar;
        this.f17970e = obj;
        Iterator<MediaSource.AbstractC2730b> it = this.f17966a.iterator();
        while (it.hasNext()) {
            it.next().mo24130a(this, acVar, obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final MediaSourceEventListener.C2745a m24676a(@Nullable MediaSource.C2729a aVar) {
        return this.f17967b.m24033a(0, aVar, 0L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final MediaSourceEventListener.C2745a m24675a(MediaSource.C2729a aVar, long j) {
        Assertions.m22987a(aVar != null);
        return this.f17967b.m24033a(0, aVar, j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final MediaSourceEventListener.C2745a m24678a(int i, @Nullable MediaSource.C2729a aVar, long j) {
        return this.f17967b.m24033a(i, aVar, j);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public final void mo24136a(Handler handler, MediaSourceEventListener tVar) {
        this.f17967b.m24031a(handler, tVar);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public final void mo24133a(MediaSourceEventListener tVar) {
        this.f17967b.m24026a(tVar);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public final void mo24135a(ExoPlayer hVar, boolean z, MediaSource.AbstractC2730b bVar) {
        ExoPlayer hVar2 = this.f17968c;
        Assertions.m22987a(hVar2 == null || hVar2 == hVar);
        this.f17966a.add(bVar);
        if (this.f17968c == null) {
            this.f17968c = hVar;
            mo24090a(hVar, z);
            return;
        }
        Timeline acVar = this.f17969d;
        if (acVar != null) {
            bVar.mo24130a(this, acVar, this.f17970e);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public final void mo24134a(MediaSource.AbstractC2730b bVar) {
        this.f17966a.remove(bVar);
        if (this.f17966a.isEmpty()) {
            this.f17968c = null;
            this.f17969d = null;
            this.f17970e = null;
            mo24091a();
        }
    }
}
