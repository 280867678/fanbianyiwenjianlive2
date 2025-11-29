package com.efs.sdk.base.core.p311f;

import com.efs.sdk.base.core.controller.ControllerCenter;

/* renamed from: com.efs.sdk.base.core.f.f */
/* loaded from: classes.dex */
public final class C4187f {

    /* renamed from: a */
    public C4184c f15456a;

    /* renamed from: b */
    public ControllerCenter f15457b;

    /* renamed from: c */
    public HandlerC4185d f15458c;

    /* renamed from: d */
    public HandlerC4189g f15459d;

    /* renamed from: com.efs.sdk.base.core.f.f$a */
    /* loaded from: classes.dex */
    public static class C4188a {

        /* renamed from: a */
        private static final C4187f f15460a = new C4187f((byte) 0);

        /* renamed from: a */
        public static /* synthetic */ C4187f m13494a() {
            return f15460a;
        }
    }

    private C4187f() {
        this.f15456a = new C4184c();
        this.f15458c = new HandlerC4185d();
        this.f15459d = new HandlerC4189g();
    }

    /* synthetic */ C4187f(byte b) {
        this();
    }

    /* renamed from: a */
    public final C4183b m13496a(String str, int i) {
        C4183b c4183b = new C4183b("efs_core", str, this.f15456a.f15450c);
        c4183b.put("cver", Integer.valueOf(i));
        return c4183b;
    }

    /* renamed from: a */
    public final void m13498a(int i) {
        ControllerCenter controllerCenter = this.f15457b;
        if (controllerCenter != null) {
            controllerCenter.send(m13496a("flow_limit", i));
        }
    }

    /* renamed from: a */
    public final void m13497a(int i, String str) {
        if (this.f15457b != null || ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
            C4183b m13496a = m13496a("flow_limit_type", i);
            m13496a.put("code", str);
            this.f15457b.send(m13496a);
        }
    }

    /* renamed from: a */
    public final void m13495a(String str, String str2, String str3) {
        this.f15459d.m13492a(str, str2, str3);
    }
}
