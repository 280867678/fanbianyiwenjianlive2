package com.umeng.commonsdk.statistics.noise;

import android.content.Context;
import com.umeng.analytics.pro.C6817am;
import com.umeng.commonsdk.statistics.C7062a;
import com.umeng.commonsdk.statistics.common.C7073d;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.idtracking.Envelope;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.AbstractC7099d;
import com.umeng.commonsdk.statistics.internal.StatTracer;

/* loaded from: classes2.dex */
public class ImLatent implements AbstractC7099d {
    private static ImLatent instanse;
    private Context context;
    private StatTracer statTracer;
    private C7073d storeHelper;
    private final int _DEFAULT_HOURS = 360;
    private final int _DEFAULT_MIN_HOURS = 36;
    private final int _DEFAULT_MIN_LATENT = 1;
    private final int _DEFAULT_MAX_LATENT = 1800;
    private final long _ONE_HOURS_IN_MS = 3600000;
    private final long _360HOURS_IN_MS = 1296000000;
    private final long _36HOURS_IN_MS = 129600000;
    private final int LATENT_MAX = 1800000;
    private final int LATENT_WINDOW = 10;
    private long latentHour = 1296000000;
    private int latentWindow = 10;
    private long mDelay = 0;
    private long mElapsed = 0;
    private boolean mLatentActivite = false;
    private Object mLatentLock = new Object();

    private ImLatent(Context context, StatTracer statTracer) {
        this.context = context;
        this.storeHelper = C7073d.m3222a(context);
        this.statTracer = statTracer;
    }

    public static synchronized ImLatent getService(Context context, StatTracer statTracer) {
        ImLatent imLatent;
        synchronized (ImLatent.class) {
            if (instanse == null) {
                ImLatent imLatent2 = new ImLatent(context, statTracer);
                instanse = imLatent2;
                imLatent2.onImprintChanged(ImprintHandler.getImprintService(context).m3194c());
            }
            imLatent = instanse;
        }
        return imLatent;
    }

    public long getDelayTime() {
        long j;
        synchronized (this.mLatentLock) {
            j = this.mDelay;
        }
        return j;
    }

    public long getElapsedTime() {
        return this.mElapsed;
    }

    public boolean isLatentActivite() {
        boolean z;
        synchronized (this.mLatentLock) {
            z = this.mLatentActivite;
        }
        return z;
    }

    public void latentDeactivite() {
        synchronized (this.mLatentLock) {
            this.mLatentActivite = false;
        }
    }

    @Override // com.umeng.commonsdk.statistics.internal.AbstractC7099d
    public void onImprintChanged(ImprintHandler.C7077a c7077a) {
        int i = 360;
        int intValue = Integer.valueOf(c7077a.m3186a("latent_hours", String.valueOf(360))).intValue();
        if (intValue > 36) {
            i = intValue;
        }
        this.latentHour = i * 3600000;
        int intValue2 = Integer.valueOf(c7077a.m3186a(C6817am.f26908aR, "0")).intValue();
        if (intValue2 < 1 || intValue2 > 1800) {
            intValue2 = 0;
        }
        if (intValue2 == 0 && ((intValue2 = C7062a.f28715c) <= 0 || intValue2 > 1800000)) {
            intValue2 = 10;
        }
        this.latentWindow = intValue2;
    }

    public boolean shouldStartLatency() {
        if (!this.storeHelper.m3218c() && !this.statTracer.isFirstRequest()) {
            synchronized (this.mLatentLock) {
                if (this.mLatentActivite) {
                    return false;
                }
                long currentTimeMillis = System.currentTimeMillis() - this.statTracer.getLastReqTime();
                if (currentTimeMillis > this.latentHour) {
                    String signature = Envelope.getSignature(this.context);
                    synchronized (this.mLatentLock) {
                        this.mDelay = DataHelper.random(this.latentWindow, signature);
                        this.mElapsed = currentTimeMillis;
                        this.mLatentActivite = true;
                    }
                    return true;
                } else if (currentTimeMillis <= 129600000) {
                    return false;
                } else {
                    synchronized (this.mLatentLock) {
                        this.mDelay = 0L;
                        this.mElapsed = currentTimeMillis;
                        this.mLatentActivite = true;
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
