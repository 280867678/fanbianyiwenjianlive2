package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.drm.ExoMediaDrm;
import com.google.android.exoplayer2.drm.FrameworkMediaDrm;
import java.util.UUID;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.zi */
/* loaded from: classes6.dex */
public final /* synthetic */ class C2113zi implements ExoMediaDrm.Provider {
    public static final /* synthetic */ C2113zi OooO00o = new C2113zi();

    private /* synthetic */ C2113zi() {
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm.Provider
    public final ExoMediaDrm acquireExoMediaDrm(UUID uuid) {
        return FrameworkMediaDrm.OooO0OO(uuid);
    }
}
