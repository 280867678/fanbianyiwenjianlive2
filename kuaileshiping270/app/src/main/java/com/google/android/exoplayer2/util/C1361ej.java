package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener;
import com.google.android.exoplayer2.util.EventDispatcher;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.ej */
/* loaded from: classes6.dex */
public final /* synthetic */ class C1361ej implements EventDispatcher.Event {
    public static final /* synthetic */ C1361ej OooO00o = new C1361ej();

    private /* synthetic */ C1361ej() {
    }

    @Override // com.google.android.exoplayer2.util.EventDispatcher.Event
    public final void sendTo(Object obj) {
        ((DefaultDrmSessionEventListener) obj).onDrmKeysLoaded();
    }
}
