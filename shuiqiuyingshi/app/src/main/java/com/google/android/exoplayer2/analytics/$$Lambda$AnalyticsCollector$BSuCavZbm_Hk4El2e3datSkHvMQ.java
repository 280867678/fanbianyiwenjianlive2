package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;
import com.google.android.exoplayer2.util.MutableFlags;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.analytics.-$$Lambda$AnalyticsCollector$BSuCavZbm_Hk4El2e3datSkHvMQ  reason: invalid class name */
/* loaded from: classes7.dex */
public final /* synthetic */ class $$Lambda$AnalyticsCollector$BSuCavZbm_Hk4El2e3datSkHvMQ implements ListenerSet.IterationFinishedEvent {
    public static final /* synthetic */ $$Lambda$AnalyticsCollector$BSuCavZbm_Hk4El2e3datSkHvMQ INSTANCE = new $$Lambda$AnalyticsCollector$BSuCavZbm_Hk4El2e3datSkHvMQ();

    private /* synthetic */ $$Lambda$AnalyticsCollector$BSuCavZbm_Hk4El2e3datSkHvMQ() {
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.IterationFinishedEvent
    public final void invoke(Object obj, MutableFlags mutableFlags) {
        AnalyticsCollector.lambda$new$0((AnalyticsListener) obj, (AnalyticsListener.Events) mutableFlags);
    }
}
