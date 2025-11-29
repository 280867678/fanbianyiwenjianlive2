package com.efs.sdk.base.core.f;

import com.bytedance.sdk.openadsdk.api.plugin.PluginConstants;
import com.efs.sdk.base.core.controller.ControllerCenter;

/* loaded from: classes7.dex */
public final class f {

    /* renamed from: a */
    public c f1226a;

    /* renamed from: b */
    public ControllerCenter f1227b;
    public d c;
    public g d;

    /* synthetic */ f(byte b2) {
        this();
    }

    private f() {
        this.f1226a = new c();
        this.c = new d();
        this.d = new g();
    }

    /* loaded from: classes7.dex */
    public static class a {

        /* renamed from: a */
        private static final f f1228a = new f((byte) 0);

        public static /* synthetic */ f a() {
            return f1228a;
        }
    }

    public final void a(String str, String str2, String str3) {
        this.d.a(str, str2, str3);
    }

    public final void a(int i) {
        ControllerCenter controllerCenter = this.f1227b;
        if (controllerCenter != null) {
            controllerCenter.send(a("flow_limit", i));
        }
    }

    public final void a(int i, String str) {
        if (this.f1227b != null || ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
            b a2 = a("flow_limit_type", i);
            a2.put(PluginConstants.KEY_ERROR_CODE, str);
            this.f1227b.send(a2);
        }
    }

    public final b a(String str, int i) {
        b bVar = new b("efs_core", str, this.f1226a.c);
        bVar.put("cver", Integer.valueOf(i));
        return bVar;
    }
}
