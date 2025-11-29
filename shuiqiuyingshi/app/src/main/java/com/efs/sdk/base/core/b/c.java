package com.efs.sdk.base.core.b;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.efs.sdk.base.core.b.a;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.concurrent.WorkThreadUtil;
import java.io.File;

/* loaded from: classes7.dex */
public final class c extends Handler implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public boolean f1169a;

    /* synthetic */ c(byte b2) {
        this();
    }

    private c() {
        super(com.efs.sdk.base.core.util.concurrent.a.f1245a.getLooper());
        this.f1169a = true;
        sendEmptyMessageDelayed(2, 60000L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes7.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final c f1170a = new c((byte) 0);
    }

    public static c a() {
        return a.f1170a;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what != 2) {
            Log.w("efs.cache", "disk listener not support command: " + message.what);
            return;
        }
        WorkThreadUtil.submit(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.efs.sdk.base.core.b.a unused;
        unused = a.b.f1167a;
        File f = com.efs.sdk.base.core.util.a.f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (f.exists()) {
            for (File file : com.efs.sdk.base.core.util.b.d(f)) {
                if (com.efs.sdk.base.core.b.a.a(file.getName())) {
                    com.efs.sdk.base.core.b.a.c(file);
                }
            }
        }
        com.efs.sdk.base.core.config.a.c a2 = com.efs.sdk.base.core.config.a.c.a();
        String str = "4194304";
        String str2 = a2.d.f.containsKey("disk_bytes") ? a2.d.f.get("disk_bytes") : str;
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        long parseLong = Long.parseLong(str);
        long c = com.efs.sdk.base.core.util.b.c(com.efs.sdk.base.core.util.a.f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid())) + com.efs.sdk.base.core.util.b.c(com.efs.sdk.base.core.util.a.d(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()));
        boolean z = c < parseLong;
        this.f1169a = z;
        if (!z) {
            Log.w("efs.cache", "Cache Limited! curr " + c + "byte, max " + parseLong + " byte.");
        }
        sendEmptyMessageDelayed(2, TTAdConstant.AD_MAX_EVENT_TIME);
    }
}
