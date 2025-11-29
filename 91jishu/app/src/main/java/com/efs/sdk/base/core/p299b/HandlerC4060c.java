package com.efs.sdk.base.core.p299b;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.efs.sdk.base.core.config.p301a.C4084c;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p299b.C4056a;
import com.efs.sdk.base.core.util.C4118a;
import com.efs.sdk.base.core.util.C4124b;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p307a.C4119a;
import com.efs.sdk.base.core.util.p307a.C4122d;
import java.io.File;

/* renamed from: com.efs.sdk.base.core.b.c */
/* loaded from: classes.dex */
public final class HandlerC4060c extends Handler implements Runnable {

    /* renamed from: a */
    public boolean f15169a;

    /* renamed from: com.efs.sdk.base.core.b.c$a */
    /* loaded from: classes.dex */
    static class C4061a {

        /* renamed from: a */
        private static final HandlerC4060c f15170a = new HandlerC4060c((byte) 0);
    }

    private HandlerC4060c() {
        super(C4119a.f15295a.getLooper());
        this.f15169a = true;
        sendEmptyMessageDelayed(2, 60000L);
    }

    /* synthetic */ HandlerC4060c(byte b) {
        this();
    }

    /* renamed from: a */
    public static HandlerC4060c m12670a() {
        return C4061a.f15170a;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what == 2) {
            C4122d.m12550a(this);
            return;
        }
        Log.m12563w("efs.cache", "disk listener not support command: " + message.what);
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4056a unused;
        unused = C4056a.C4058b.f15167a;
        File m12553f = C4118a.m12553f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (m12553f.exists()) {
            for (File file : C4124b.m12537d(m12553f)) {
                if (C4056a.m12675a(file.getName())) {
                    C4056a.m12673c(file);
                }
            }
        }
        C4084c m12636a = C4084c.m12636a();
        String str = "4194304";
        String str2 = m12636a.f15226d.f15221f.containsKey("disk_bytes") ? m12636a.f15226d.f15221f.get("disk_bytes") : str;
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        long parseLong = Long.parseLong(str);
        long m12538c = C4124b.m12538c(C4118a.m12553f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid())) + C4124b.m12538c(C4118a.m12555d(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()));
        boolean z = m12538c < parseLong;
        this.f15169a = z;
        if (!z) {
            Log.m12563w("efs.cache", "Cache Limited! curr " + m12538c + "byte, max " + parseLong + " byte.");
        }
        sendEmptyMessageDelayed(2, 600000L);
    }
}
