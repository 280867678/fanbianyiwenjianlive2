package io.fabric.sdk.android.services.p462b;

import android.content.Context;
import io.fabric.sdk.android.services.common.CommonUtils;

/* renamed from: io.fabric.sdk.android.services.b.n */
/* loaded from: classes.dex */
public class RunnableC17598n implements Runnable {

    /* renamed from: a */
    private final Context f55835a;

    /* renamed from: b */
    private final AbstractC17594j f55836b;

    public RunnableC17598n(Context context, AbstractC17594j jVar) {
        this.f55835a = context;
        this.f55836b = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            CommonUtils.m17914a(this.f55835a, "Performing time based file roll over.");
            if (!this.f55836b.mo17954c()) {
                this.f55836b.mo17952e();
            }
        } catch (Exception e) {
            CommonUtils.m17912a(this.f55835a, "Failed to roll over file", e);
        }
    }
}
