package com.efs.sdk.base.core.config;

import android.content.Context;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.NetworkUtil;

/* renamed from: com.efs.sdk.base.core.config.b */
/* loaded from: classes.dex */
public final class C4068b {

    /* renamed from: a */
    public C4059a f15224a;

    /* renamed from: b */
    public Context f15225b;

    /* renamed from: com.efs.sdk.base.core.config.b$a */
    /* loaded from: classes.dex */
    public static class C4069a {

        /* renamed from: a */
        private static final C4068b f15226a = new C4068b((byte) 0);

        /* renamed from: a */
        public static /* synthetic */ C4068b m17815a() {
            return f15226a;
        }
    }

    private C4068b() {
        this.f15225b = ControllerCenter.getGlobalEnvStruct().mAppContext;
    }

    /* synthetic */ C4068b(byte b) {
        this();
    }

    /* renamed from: a */
    public final String mo14476a() {
        return this.f15224a.mo14463b("net", NetworkUtil.NETWORK_CLASS_DISCONNECTED).toString();
    }
}
