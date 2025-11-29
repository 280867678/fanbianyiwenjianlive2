package p013c.p017b.p018a.p019a;

import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoTimeoutException;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.util.ListenerSet;

/* compiled from: lambda */
/* renamed from: c.b.a.a.k */
/* loaded from: classes.dex */
public final /* synthetic */ class C0955k implements ListenerSet.Event {

    /* renamed from: a */
    public static final /* synthetic */ C0955k f6877a = new C0955k();

    private /* synthetic */ C0955k() {
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    /* renamed from: a */
    public final void mo25605a(Object obj) {
        ((Player.EventListener) obj).onPlayerError(ExoPlaybackException.m30726a(new ExoTimeoutException(1)));
    }
}
