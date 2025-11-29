package com.google.android.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.source.TrackGroupArray;

/* renamed from: com.google.android.exoplayer2.trackselection.h */
/* loaded from: classes.dex */
public abstract class TrackSelector {
    @Nullable

    /* renamed from: a */
    private AbstractC2439a f17699a;

    /* compiled from: TrackSelector.java */
    /* renamed from: com.google.android.exoplayer2.trackselection.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC2439a {
        /* renamed from: c */
        void mo20891c();
    }

    /* renamed from: a */
    public abstract TrackSelectorResult mo20893a(RendererCapabilities[] xVarArr, TrackGroupArray trackGroupArray) throws ExoPlaybackException;

    /* renamed from: a */
    public abstract void mo20894a(Object obj);

    /* renamed from: a */
    public final void m20895a(AbstractC2439a aVar) {
        this.f17699a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public final void m20892e() {
        AbstractC2439a aVar = this.f17699a;
        if (aVar != null) {
            aVar.mo20891c();
        }
    }
}
