package com.efs.sdk.base.core.p306f;

import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p306f.C4114f;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.efs.sdk.base.core.f.d */
/* loaded from: classes.dex */
public final class HandlerC4112d extends AbstractHandlerC4109a {

    /* renamed from: c */
    private AtomicInteger f15279c = new AtomicInteger(0);

    /* renamed from: d */
    private AtomicInteger f15280d = new AtomicInteger(0);

    /* renamed from: b */
    public AtomicInteger f15278b = new AtomicInteger(0);

    /* renamed from: e */
    private AtomicInteger f15281e = new AtomicInteger(0);

    /* renamed from: f */
    private AtomicInteger f15282f = new AtomicInteger(0);

    @Override // com.efs.sdk.base.core.p306f.AbstractHandlerC4109a
    /* renamed from: a */
    public final void mo12582a() {
        C4114f c4114f;
        if ((this.f15279c.get() == 0 && this.f15280d.get() == 0 && this.f15278b.get() == 0 && this.f15282f.get() == 0 && this.f15281e.get() == 0) || this.f15270a == null || !ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
            return;
        }
        ControllerCenter controllerCenter = this.f15270a;
        int i = this.f15279c.get();
        int i2 = this.f15280d.get();
        int i3 = this.f15278b.get();
        int i4 = this.f15282f.get();
        int i5 = this.f15281e.get();
        c4114f = C4114f.C4115a.f15287a;
        C4110b c4110b = new C4110b("efs_core", "lf_st", c4114f.f15283a.f15277c);
        c4110b.put("create_cnt", Integer.valueOf(i));
        c4110b.put("cache_cnt", Integer.valueOf(i2));
        c4110b.put("req_cnt", Integer.valueOf(i3));
        c4110b.put("err_cnt", Integer.valueOf(i4));
        c4110b.put("expire_cnt", Integer.valueOf(i5));
        this.f15279c.addAndGet(i * (-1));
        this.f15280d.addAndGet(i2 * (-1));
        this.f15278b.addAndGet(i3 * (-1));
        this.f15282f.addAndGet(i4 * (-1));
        this.f15281e.addAndGet(i5 * (-1));
        controllerCenter.send(c4110b);
    }

    /* renamed from: b */
    public final void m12593b() {
        this.f15279c.incrementAndGet();
    }

    /* renamed from: c */
    public final void m12592c() {
        this.f15280d.incrementAndGet();
    }

    /* renamed from: d */
    public final void m12591d() {
        this.f15281e.incrementAndGet();
    }

    /* renamed from: e */
    public final void m12590e() {
        this.f15282f.incrementAndGet();
    }
}
