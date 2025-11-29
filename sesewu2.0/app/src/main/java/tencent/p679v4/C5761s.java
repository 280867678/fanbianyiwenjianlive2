package tencent.p679v4;

import tencent.p679v4.Player;
import tencent.p774y6.ListenerSet;

/* compiled from: lambda */
/* renamed from: tencent.v4.s */
/* loaded from: classes.dex */
public final /* synthetic */ class C5761s implements ListenerSet.AbstractC6964a {

    /* renamed from: a */
    public static final /* synthetic */ C5761s f22016a = new C5761s();

    @Override // tencent.p774y6.ListenerSet.AbstractC6964a
    /* renamed from: a */
    public final void mo588a(Object obj) {
        ((Player.AbstractC5751c) obj).onPlayerError(ExoPlaybackException.m2749b(new ExoTimeoutException(1)));
    }
}
