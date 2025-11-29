package tencent.p332jt;

import java.util.concurrent.TimeUnit;
import tencent.p425mt.RealConnectionPool;

/* renamed from: tencent.jt.m */
/* loaded from: classes.dex */
public final class ConnectionPool {

    /* renamed from: a */
    public final RealConnectionPool f12230a = new RealConnectionPool(5, 5, TimeUnit.MINUTES);
}
