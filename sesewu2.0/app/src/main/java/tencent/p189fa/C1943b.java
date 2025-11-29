package tencent.p189fa;

import android.content.Context;
import tencent.p188f9.FirebaseApp;
import tencent.p312j9.ComponentContainer;
import tencent.p312j9.ComponentFactory;
import tencent.p312j9.RestrictedComponentContainer;
import tencent.p437na.UserAgentPublisher;

/* compiled from: lambda */
/* renamed from: tencent.fa.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C1943b implements ComponentFactory {

    /* renamed from: a */
    public static final /* synthetic */ C1943b f9173a = new C1943b();

    @Override // tencent.p312j9.ComponentFactory
    /* renamed from: a */
    public final Object mo6791a(ComponentContainer oVar) {
        RestrictedComponentContainer e0Var = (RestrictedComponentContainer) oVar;
        return new DefaultHeartBeatController((Context) e0Var.mo7753a(Context.class), ((FirebaseApp) e0Var.mo7753a(FirebaseApp.class)).m8606c(), e0Var.mo7752b(HeartBeatConsumer.class), e0Var.mo7751c(UserAgentPublisher.class));
    }
}
