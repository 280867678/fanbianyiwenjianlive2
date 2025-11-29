package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener;
import com.google.android.exoplayer2.util.EventDispatcher;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.cj */
/* loaded from: classes6.dex */
public final /* synthetic */ class C1288cj implements EventDispatcher.Event {
    public static final /* synthetic */ C1288cj OooO00o = new C1288cj();

    private /* synthetic */ C1288cj() {
    }

    @Override // com.google.android.exoplayer2.util.EventDispatcher.Event
    public final void sendTo(Object obj) {
        ((DefaultDrmSessionEventListener) obj).onDrmSessionAcquired();
    }
}
