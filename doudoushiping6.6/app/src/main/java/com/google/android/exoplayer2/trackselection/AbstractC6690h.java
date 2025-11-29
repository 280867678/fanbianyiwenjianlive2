package com.google.android.exoplayer2.trackselection;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.AbstractC5951aa;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.TrackGroupArray;

/* renamed from: com.google.android.exoplayer2.trackselection.h */
/* loaded from: classes4.dex */
public abstract class AbstractC6690h {
    @AbstractC0209ag

    /* renamed from: a */
    private AbstractC6691a f21842a;

    /* renamed from: com.google.android.exoplayer2.trackselection.h$a */
    /* loaded from: classes4.dex */
    public interface AbstractC6691a {
        /* renamed from: c */
        void mo48315c();
    }

    /* renamed from: a */
    public abstract C6692i mo48317a(AbstractC5951aa[] aaVarArr, TrackGroupArray trackGroupArray) throws ExoPlaybackException;

    /* renamed from: a */
    public abstract void mo48318a(Object obj);

    /* renamed from: a */
    public final void m48319a(AbstractC6691a aVar) {
        this.f21842a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public final void m48316e() {
        AbstractC6691a aVar = this.f21842a;
        if (aVar != null) {
            aVar.mo48315c();
        }
    }
}
