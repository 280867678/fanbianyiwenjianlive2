package tencent.p251ha;

import tencent.p188f9.FirebaseApp;
import tencent.p189fa.HeartBeatController;
import tencent.p312j9.ComponentContainer;
import tencent.p312j9.ComponentFactory;
import tencent.p312j9.RestrictedComponentContainer;

/* compiled from: lambda */
/* renamed from: tencent.ha.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C2245c implements ComponentFactory {

    /* renamed from: a */
    public static final /* synthetic */ C2245c f10173a = new C2245c();

    @Override // tencent.p312j9.ComponentFactory
    /* renamed from: a */
    public final Object mo6791a(ComponentContainer oVar) {
        RestrictedComponentContainer e0Var = (RestrictedComponentContainer) oVar;
        return new FirebaseInstallations((FirebaseApp) e0Var.mo7753a(FirebaseApp.class), e0Var.mo7751c(HeartBeatController.class));
    }
}
