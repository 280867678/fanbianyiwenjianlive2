package com.efs.sdk.base.core.config;

import android.content.Context;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.NetworkUtil;

/* loaded from: classes7.dex */
public final class b {

    /* renamed from: a */
    public com.efs.sdk.base.core.config.a f1200a;

    /* renamed from: b */
    public Context f1201b;

    /* synthetic */ b(byte b2) {
        this();
    }

    private b() {
        this.f1201b = ControllerCenter.getGlobalEnvStruct().mAppContext;
    }

    /* loaded from: classes7.dex */
    public static class a {

        /* renamed from: a */
        private static final b f1202a = new b((byte) 0);

        public static /* synthetic */ b a() {
            return f1202a;
        }
    }

    public final String a() {
        return this.f1200a.b("net", NetworkUtil.NETWORK_CLASS_DISCONNECTED).toString();
    }
}
