package com.google.android.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.v;

/* compiled from: TrackSelector.java */
/* loaded from: classes.dex */
public abstract class h {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private a f5467a;

    /* compiled from: TrackSelector.java */
    /* loaded from: classes.dex */
    public interface a {
        void a();
    }

    public abstract i a(v[] vVarArr, TrackGroupArray trackGroupArray) throws ExoPlaybackException;

    public final void a(a aVar) {
        this.f5467a = aVar;
    }

    public abstract void a(Object obj);

    /* JADX INFO: Access modifiers changed from: protected */
    public final void a() {
        a aVar = this.f5467a;
        if (aVar != null) {
            aVar.a();
        }
    }
}
