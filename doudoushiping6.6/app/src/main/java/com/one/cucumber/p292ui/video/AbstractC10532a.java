package com.one.cucumber.p292ui.video;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;

/* renamed from: com.one.cucumber.ui.video.a */
/* loaded from: classes4.dex */
public abstract class AbstractC10532a {

    /* renamed from: a */
    private static final String f35793a = "AlertWakeLock";

    /* renamed from: b */
    private static PowerManager.WakeLock f35794b;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"InvalidWakeLockTag"})
    /* renamed from: a */
    public static PowerManager.WakeLock m36899a(Context context) {
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            return null;
        }
        return powerManager.newWakeLock(805306394, f35793a);
    }

    /* renamed from: b */
    public static void m36898b(Context context) {
        if (f35794b == null) {
            f35794b = m36899a(context);
            f35794b.acquire();
        }
    }

    /* renamed from: a */
    public static void m36900a() {
        PowerManager.WakeLock wakeLock = f35794b;
        if (wakeLock != null) {
            wakeLock.release();
            f35794b = null;
        }
    }
}
