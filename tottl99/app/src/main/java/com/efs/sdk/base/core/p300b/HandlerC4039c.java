package com.efs.sdk.base.core.p300b;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.efs.sdk.base.core.config.p302a.C4063c;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p300b.C4035a;
import com.efs.sdk.base.core.util.C4097a;
import com.efs.sdk.base.core.util.C4103b;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p308a.C4098a;
import com.efs.sdk.base.core.util.p308a.C4101d;
import java.io.File;

/* renamed from: com.efs.sdk.base.core.b.c */
/* loaded from: classes.dex */
public final class HandlerC4039c extends Handler implements Runnable {

    /* renamed from: a */
    public boolean f15158a;

    /* renamed from: com.efs.sdk.base.core.b.c$a */
    /* loaded from: classes.dex */
    static class C4040a {

        /* renamed from: a */
        private static final HandlerC4039c f15159a = new HandlerC4039c((byte) 0);
    }

    private HandlerC4039c() {
        super(C4098a.f15284a.getLooper());
        this.f15158a = true;
        sendEmptyMessageDelayed(2, 60000L);
    }

    /* synthetic */ HandlerC4039c(byte b) {
        this();
    }

    /* renamed from: a */
    public static HandlerC4039c m17746a() {
        return C4040a.f15159a;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what == 2) {
            C4101d.m17886a(this);
            return;
        }
        Log.m17872w("efs.cache", "disk listener not support command: " + message.what);
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4035a unused;
        unused = C4035a.C4037b.f15156a;
        File m17882f = C4097a.m17882f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (m17882f.exists()) {
            for (File file : C4103b.m17899d(m17882f)) {
                if (C4035a.m17739a(file.getName())) {
                    C4035a.m17741c(file);
                }
            }
        }
        C4063c m17791a = C4063c.m17791a();
        String str = "4194304";
        String str2 = m17791a.f15215d.f15210f.containsKey("disk_bytes") ? m17791a.f15215d.f15210f.get("disk_bytes") : str;
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        long parseLong = Long.parseLong(str);
        long m17898c = C4103b.m17898c(C4097a.m17882f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid())) + C4103b.m17898c(C4097a.m17880d(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()));
        boolean z = m17898c < parseLong;
        this.f15158a = z;
        if (!z) {
            Log.m17872w("efs.cache", "Cache Limited! curr " + m17898c + "byte, max " + parseLong + " byte.");
        }
        sendEmptyMessageDelayed(2, 600000L);
    }
}
