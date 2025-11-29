package tencent.p437na;

import java.util.Set;
import tencent.p312j9.ComponentContainer;
import tencent.p312j9.ComponentFactory;
import tencent.p312j9.RestrictedComponentContainer;

/* compiled from: lambda */
/* renamed from: tencent.na.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C3427a implements ComponentFactory {

    /* renamed from: a */
    public static final /* synthetic */ C3427a f14745a = new C3427a();

    @Override // tencent.p312j9.ComponentFactory
    /* renamed from: a */
    public final Object mo6791a(ComponentContainer oVar) {
        Set b = ((RestrictedComponentContainer) oVar).mo7752b(LibraryVersion.class);
        GlobalLibraryVersionRegistrar eVar = GlobalLibraryVersionRegistrar.f14752b;
        if (eVar == null) {
            synchronized (GlobalLibraryVersionRegistrar.class) {
                eVar = GlobalLibraryVersionRegistrar.f14752b;
                if (eVar == null) {
                    eVar = new GlobalLibraryVersionRegistrar();
                    GlobalLibraryVersionRegistrar.f14752b = eVar;
                }
            }
        }
        return new DefaultUserAgentPublisher(b, eVar);
    }
}
