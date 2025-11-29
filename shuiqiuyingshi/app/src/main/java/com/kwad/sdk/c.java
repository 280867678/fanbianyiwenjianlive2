package com.kwad.sdk;

import android.content.Context;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.model.SDKInitMsg;
import com.kwad.sdk.core.report.k;
import com.kwai.adclient.kscommerciallogger.model.d;
import java.util.Random;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static Boolean f3121a;

    /* renamed from: b  reason: collision with root package name */
    private static int f3122b;

    public static void a(Context context, long j) {
        if (a(context)) {
            return;
        }
        long j2 = -1;
        if (j > 0) {
            j2 = System.currentTimeMillis() - j;
        }
        f3122b++;
        k.a(ILoggerReporter.Category.APM_LOG, com.kwai.adclient.kscommerciallogger.model.a.i, new SDKInitMsg(context).setLaunchIntervalTime(j2).setInitCount(f3122b).setInitStatus(0).toJson());
    }

    public static void a(Context context, d dVar, String str) {
        if (a(context)) {
            return;
        }
        k.a(ILoggerReporter.Category.ERROR_LOG, dVar, new SDKInitMsg(context).setInitCount(f3122b).setErrorReason(str).setInitStatus(2).toJson());
    }

    private static boolean a(Context context) {
        if (f3121a == null) {
            f3121a = Boolean.valueOf(com.kwad.sdk.core.config.d.d(context) > new Random().nextFloat());
        }
        return !f3121a.booleanValue();
    }

    public static void b(Context context, long j) {
        if (a(context)) {
            return;
        }
        k.a(ILoggerReporter.Category.APM_LOG, com.kwai.adclient.kscommerciallogger.model.a.i, new SDKInitMsg(context).setTotalDurationTime(j).setInitCount(f3122b).setInitStatus(1).toJson());
    }
}
