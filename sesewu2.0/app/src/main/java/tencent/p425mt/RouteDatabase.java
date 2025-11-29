package tencent.p425mt;

import java.util.LinkedHashSet;
import java.util.Set;
import tencent.p332jt.Route;

/* renamed from: tencent.mt.h */
/* loaded from: classes.dex */
public final class RouteDatabase {

    /* renamed from: a */
    public final Set<Route> f14048a = new LinkedHashSet();

    /* renamed from: a */
    public synchronized void m6955a(Route l0Var) {
        this.f14048a.remove(l0Var);
    }
}
