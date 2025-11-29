package p013c.p017b.p018a.p019a.p020a;

import com.google.android.exoplayer2.analytics.AnalyticsCollector;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ExoFlags;
import com.google.android.exoplayer2.util.ListenerSet;

/* compiled from: lambda */
/* renamed from: c.b.a.a.a.z */
/* loaded from: classes.dex */
public final /* synthetic */ class C0836z implements ListenerSet.IterationFinishedEvent {

    /* renamed from: a */
    public static final /* synthetic */ C0836z f6694a = new C0836z();

    private /* synthetic */ C0836z() {
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.IterationFinishedEvent
    /* renamed from: a */
    public final void mo25604a(Object obj, ExoFlags exoFlags) {
        AnalyticsCollector.m30017a((AnalyticsListener) obj, exoFlags);
    }
}
