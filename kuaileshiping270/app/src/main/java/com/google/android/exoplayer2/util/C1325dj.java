package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener;
import com.google.android.exoplayer2.util.EventDispatcher;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.dj */
/* loaded from: classes6.dex */
public final /* synthetic */ class C1325dj implements EventDispatcher.Event {
    public static final /* synthetic */ C1325dj OooO00o = new C1325dj();

    private /* synthetic */ C1325dj() {
    }

    @Override // com.google.android.exoplayer2.util.EventDispatcher.Event
    public final void sendTo(Object obj) {
        ((DefaultDrmSessionEventListener) obj).onDrmKeysRestored();
    }
}
