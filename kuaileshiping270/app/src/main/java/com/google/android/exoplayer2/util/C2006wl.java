package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.wl */
/* loaded from: classes6.dex */
public final /* synthetic */ class C2006wl implements BufferSizeAdaptationBuilder.DynamicFormatFilter {
    public static final /* synthetic */ C2006wl OooO00o = new C2006wl();

    private /* synthetic */ C2006wl() {
    }

    @Override // com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder.DynamicFormatFilter
    public final boolean isFormatAllowed(Format format, int i, boolean z) {
        return BufferSizeAdaptationBuilder.OooO00o(format, i, z);
    }
}
