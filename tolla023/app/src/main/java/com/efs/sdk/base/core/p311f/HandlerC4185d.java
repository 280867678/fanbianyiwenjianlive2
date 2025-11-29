package com.efs.sdk.base.core.p311f;

import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p311f.C4187f;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.efs.sdk.base.core.f.d */
/* loaded from: classes.dex */
public final class HandlerC4185d extends AbstractHandlerC4182a {

    /* renamed from: c */
    private AtomicInteger f15452c = new AtomicInteger(0);

    /* renamed from: d */
    private AtomicInteger f15453d = new AtomicInteger(0);

    /* renamed from: b */
    public AtomicInteger f15451b = new AtomicInteger(0);

    /* renamed from: e */
    private AtomicInteger f15454e = new AtomicInteger(0);

    /* renamed from: f */
    private AtomicInteger f15455f = new AtomicInteger(0);

    @Override // com.efs.sdk.base.core.p311f.AbstractHandlerC4182a
    /* renamed from: a */
    public final void mo13493a() {
        C4187f c4187f;
        if ((this.f15452c.get() == 0 && this.f15453d.get() == 0 && this.f15451b.get() == 0 && this.f15455f.get() == 0 && this.f15454e.get() == 0) || this.f15443a == null || !ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
            return;
        }
        ControllerCenter controllerCenter = this.f15443a;
        int i = this.f15452c.get();
        int i2 = this.f15453d.get();
        int i3 = this.f15451b.get();
        int i4 = this.f15455f.get();
        int i5 = this.f15454e.get();
        c4187f = C4187f.C4188a.f15460a;
        C4183b c4183b = new C4183b("efs_core", "lf_st", c4187f.f15456a.f15450c);
        c4183b.put("create_cnt", Integer.valueOf(i));
        c4183b.put("cache_cnt", Integer.valueOf(i2));
        c4183b.put("req_cnt", Integer.valueOf(i3));
        c4183b.put("err_cnt", Integer.valueOf(i4));
        c4183b.put("expire_cnt", Integer.valueOf(i5));
        this.f15452c.addAndGet(i * (-1));
        this.f15453d.addAndGet(i2 * (-1));
        this.f15451b.addAndGet(i3 * (-1));
        this.f15455f.addAndGet(i4 * (-1));
        this.f15454e.addAndGet(i5 * (-1));
        controllerCenter.send(c4183b);
    }

    /* renamed from: b */
    public final void m13504b() {
        this.f15452c.incrementAndGet();
    }

    /* renamed from: c */
    public final void m13503c() {
        this.f15453d.incrementAndGet();
    }

    /* renamed from: d */
    public final void m13502d() {
        this.f15454e.incrementAndGet();
    }

    /* renamed from: e */
    public final void m13501e() {
        this.f15455f.incrementAndGet();
    }
}
