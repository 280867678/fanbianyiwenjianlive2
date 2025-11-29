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
    private AbstractC2801a f19725a;

    /* compiled from: TrackSelector.java */
    /* renamed from: com.google.android.exoplayer2.trackselection.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC2801a {
        /* renamed from: c */
        void mo23476c();
    }

    /* renamed from: a */
    public abstract TrackSelectorResult mo23478a(RendererCapabilities[] xVarArr, TrackGroupArray trackGroupArray) throws ExoPlaybackException;

    /* renamed from: a */
    public abstract void mo23479a(Object obj);

    /* renamed from: a */
    public final void m23480a(AbstractC2801a aVar) {
        this.f19725a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public final void m23477e() {
        AbstractC2801a aVar = this.f19725a;
        if (aVar != null) {
            aVar.mo23476c();
        }
    }
}
