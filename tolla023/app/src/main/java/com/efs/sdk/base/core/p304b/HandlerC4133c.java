package com.efs.sdk.base.core.p304b;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.efs.sdk.base.core.config.p306a.C4157c;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p304b.C4129a;
import com.efs.sdk.base.core.util.C4191a;
import com.efs.sdk.base.core.util.C4197b;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p312a.C4192a;
import com.efs.sdk.base.core.util.p312a.C4195d;
import java.io.File;

/* renamed from: com.efs.sdk.base.core.b.c */
/* loaded from: classes.dex */
public final class HandlerC4133c extends Handler implements Runnable {

    /* renamed from: a */
    public boolean f15342a;

    /* renamed from: com.efs.sdk.base.core.b.c$a */
    /* loaded from: classes.dex */
    static class C4134a {

        /* renamed from: a */
        private static final HandlerC4133c f15343a = new HandlerC4133c((byte) 0);
    }

    private HandlerC4133c() {
        super(C4192a.f15468a.getLooper());
        this.f15342a = true;
        sendEmptyMessageDelayed(2, 60000L);
    }

    /* synthetic */ HandlerC4133c(byte b) {
        this();
    }

    /* renamed from: a */
    public static HandlerC4133c m13581a() {
        return C4134a.f15343a;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what == 2) {
            C4195d.m13461a(this);
            return;
        }
        Log.m13474w("efs.cache", "disk listener not support command: " + message.what);
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4129a unused;
        unused = C4129a.C4131b.f15340a;
        File m13464f = C4191a.m13464f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (m13464f.exists()) {
            for (File file : C4197b.m13448d(m13464f)) {
                if (C4129a.m13586a(file.getName())) {
                    C4129a.m13584c(file);
                }
            }
        }
        C4157c m13547a = C4157c.m13547a();
        String str = "4194304";
        String str2 = m13547a.f15399d.f15394f.containsKey("disk_bytes") ? m13547a.f15399d.f15394f.get("disk_bytes") : str;
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        long parseLong = Long.parseLong(str);
        long m13449c = C4197b.m13449c(C4191a.m13464f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid())) + C4197b.m13449c(C4191a.m13466d(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()));
        boolean z = m13449c < parseLong;
        this.f15342a = z;
        if (!z) {
            Log.m13474w("efs.cache", "Cache Limited! curr " + m13449c + "byte, max " + parseLong + " byte.");
        }
        sendEmptyMessageDelayed(2, 600000L);
    }
}
