package com.huawei.hms.framework.network.grs.p323b.p325b;

import android.os.SystemClock;
import com.huawei.hms.framework.network.grs.p323b.C3293d;
import java.util.concurrent.Future;

/* renamed from: com.huawei.hms.framework.network.grs.b.b.b */
/* loaded from: classes.dex */
public class C3289b {

    /* renamed from: a */
    private Future<C3293d> f15682a;

    /* renamed from: b */
    private long f15683b = SystemClock.elapsedRealtime();

    public C3289b(Future<C3293d> future) {
        this.f15682a = future;
    }

    /* renamed from: a */
    public Future<C3293d> m8909a() {
        return this.f15682a;
    }

    /* renamed from: b */
    public boolean m8908b() {
        return SystemClock.elapsedRealtime() - this.f15683b <= 300000;
    }
}
