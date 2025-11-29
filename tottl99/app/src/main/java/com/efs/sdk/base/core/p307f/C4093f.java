package com.efs.sdk.base.core.p307f;

import com.efs.sdk.base.core.controller.ControllerCenter;

/* renamed from: com.efs.sdk.base.core.f.f */
/* loaded from: classes.dex */
public final class C4093f {

    /* renamed from: a */
    public C4090c f15272a;

    /* renamed from: b */
    public ControllerCenter f15273b;

    /* renamed from: c */
    public HandlerC4091d f15274c;

    /* renamed from: d */
    public HandlerC4095g f15275d;

    /* renamed from: com.efs.sdk.base.core.f.f$a */
    /* loaded from: classes.dex */
    public static class C4094a {

        /* renamed from: a */
        private static final C4093f f15276a = new C4093f((byte) 0);

        /* renamed from: a */
        public static /* synthetic */ C4093f m17852a() {
            return f15276a;
        }
    }

    private C4093f() {
        this.f15272a = new C4090c();
        this.f15274c = new HandlerC4091d();
        this.f15275d = new HandlerC4095g();
    }

    /* synthetic */ C4093f(byte b) {
        this();
    }

    /* renamed from: a */
    public final C4089b mo14509a(String str, int i) {
        C4089b c4089b = new C4089b("efs_core", str, this.f15272a.f15266c);
        c4089b.put("cver", Integer.valueOf(i));
        return c4089b;
    }

    /* renamed from: a */
    public final void mo14510a(int i) {
        ControllerCenter controllerCenter = this.f15273b;
        if (controllerCenter != null) {
            controllerCenter.send(mo14509a("flow_limit", i));
        }
    }

    /* renamed from: a */
    public final void mo14511a(int i, String str) {
        if (this.f15273b != null || ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
            C4089b mo14509a = mo14509a("flow_limit_type", i);
            mo14509a.put("code", str);
            this.f15273b.send(mo14509a);
        }
    }

    /* renamed from: a */
    public final void mo14512a(String str, String str2, String str3) {
        this.f15275d.mo14513a(str, str2, str3);
    }
}
