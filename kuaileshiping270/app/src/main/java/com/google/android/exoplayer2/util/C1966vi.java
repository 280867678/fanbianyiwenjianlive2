package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener;
import com.google.android.exoplayer2.util.EventDispatcher;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.vi */
/* loaded from: classes6.dex */
public final /* synthetic */ class C1966vi implements EventDispatcher.Event {
    public static final /* synthetic */ C1966vi OooO00o = new C1966vi();

    private /* synthetic */ C1966vi() {
    }

    @Override // com.google.android.exoplayer2.util.EventDispatcher.Event
    public final void sendTo(Object obj) {
        ((DefaultDrmSessionEventListener) obj).onDrmSessionReleased();
    }
}
