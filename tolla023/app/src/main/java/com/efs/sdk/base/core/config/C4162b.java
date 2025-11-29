package com.efs.sdk.base.core.config;

import android.content.Context;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.NetworkUtil;

/* renamed from: com.efs.sdk.base.core.config.b */
/* loaded from: classes.dex */
public final class C4162b {

    /* renamed from: a */
    public C4153a f15408a;

    /* renamed from: b */
    public Context f15409b;

    /* renamed from: com.efs.sdk.base.core.config.b$a */
    /* loaded from: classes.dex */
    public static class C4163a {

        /* renamed from: a */
        private static final C4162b f15410a = new C4162b((byte) 0);

        /* renamed from: a */
        public static /* synthetic */ C4162b m13523a() {
            return f15410a;
        }
    }

    private C4162b() {
        this.f15409b = ControllerCenter.getGlobalEnvStruct().mAppContext;
    }

    /* synthetic */ C4162b(byte b) {
        this();
    }

    /* renamed from: a */
    public final String m13524a() {
        return this.f15408a.m13552b("net", NetworkUtil.NETWORK_CLASS_DISCONNECTED).toString();
    }
}
