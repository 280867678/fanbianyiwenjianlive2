package com.efs.sdk.base.core.p306f;

import com.efs.sdk.base.core.controller.ControllerCenter;

/* renamed from: com.efs.sdk.base.core.f.f */
/* loaded from: classes.dex */
public final class C4114f {

    /* renamed from: a */
    public C4111c f15283a;

    /* renamed from: b */
    public ControllerCenter f15284b;

    /* renamed from: c */
    public HandlerC4112d f15285c;

    /* renamed from: d */
    public HandlerC4116g f15286d;

    /* renamed from: com.efs.sdk.base.core.f.f$a */
    /* loaded from: classes.dex */
    public static class C4115a {

        /* renamed from: a */
        private static final C4114f f15287a = new C4114f((byte) 0);

        /* renamed from: a */
        public static /* synthetic */ C4114f m12583a() {
            return f15287a;
        }
    }

    private C4114f() {
        this.f15283a = new C4111c();
        this.f15285c = new HandlerC4112d();
        this.f15286d = new HandlerC4116g();
    }

    /* synthetic */ C4114f(byte b) {
        this();
    }

    /* renamed from: a */
    public final C4110b m12585a(String str, int i) {
        C4110b c4110b = new C4110b("efs_core", str, this.f15283a.f15277c);
        c4110b.put("cver", Integer.valueOf(i));
        return c4110b;
    }

    /* renamed from: a */
    public final void m12587a(int i) {
        ControllerCenter controllerCenter = this.f15284b;
        if (controllerCenter != null) {
            controllerCenter.send(m12585a("flow_limit", i));
        }
    }

    /* renamed from: a */
    public final void m12586a(int i, String str) {
        if (this.f15284b != null || ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
            C4110b m12585a = m12585a("flow_limit_type", i);
            m12585a.put("code", str);
            this.f15284b.send(m12585a);
        }
    }

    /* renamed from: a */
    public final void m12584a(String str, String str2, String str3) {
        this.f15286d.m12581a(str, str2, str3);
    }
}
