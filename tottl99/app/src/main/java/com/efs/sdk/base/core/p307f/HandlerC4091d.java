package com.efs.sdk.base.core.p307f;

import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p307f.C4093f;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.efs.sdk.base.core.f.d */
/* loaded from: classes.dex */
public final class HandlerC4091d extends AbstractHandlerC4088a {

    /* renamed from: c */
    private AtomicInteger f15268c = new AtomicInteger(0);

    /* renamed from: d */
    private AtomicInteger f15269d = new AtomicInteger(0);

    /* renamed from: b */
    public AtomicInteger f15267b = new AtomicInteger(0);

    /* renamed from: e */
    private AtomicInteger f15270e = new AtomicInteger(0);

    /* renamed from: f */
    private AtomicInteger f15271f = new AtomicInteger(0);

    @Override // com.efs.sdk.base.core.p307f.AbstractHandlerC4088a
    /* renamed from: a */
    public final void mo14498a() {
        C4093f c4093f;
        if ((this.f15268c.get() == 0 && this.f15269d.get() == 0 && this.f15267b.get() == 0 && this.f15271f.get() == 0 && this.f15270e.get() == 0) || this.f15259a == null || !ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
            return;
        }
        ControllerCenter controllerCenter = this.f15259a;
        int i = this.f15268c.get();
        int i2 = this.f15269d.get();
        int i3 = this.f15267b.get();
        int i4 = this.f15271f.get();
        int i5 = this.f15270e.get();
        c4093f = C4093f.C4094a.f15276a;
        C4089b c4089b = new C4089b("efs_core", "lf_st", c4093f.f15272a.f15266c);
        c4089b.put("create_cnt", Integer.valueOf(i));
        c4089b.put("cache_cnt", Integer.valueOf(i2));
        c4089b.put("req_cnt", Integer.valueOf(i3));
        c4089b.put("err_cnt", Integer.valueOf(i4));
        c4089b.put("expire_cnt", Integer.valueOf(i5));
        this.f15268c.addAndGet(i * (-1));
        this.f15269d.addAndGet(i2 * (-1));
        this.f15267b.addAndGet(i3 * (-1));
        this.f15271f.addAndGet(i4 * (-1));
        this.f15270e.addAndGet(i5 * (-1));
        controllerCenter.send(c4089b);
    }

    /* renamed from: b */
    public final void mo14505b() {
        this.f15268c.incrementAndGet();
    }

    /* renamed from: c */
    public final void mo14506c() {
        this.f15269d.incrementAndGet();
    }

    /* renamed from: d */
    public final void mo14507d() {
        this.f15270e.incrementAndGet();
    }

    /* renamed from: e */
    public final void mo14508e() {
        this.f15271f.incrementAndGet();
    }
}
