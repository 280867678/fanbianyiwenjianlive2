package tencent.p405m9;

import android.os.Bundle;
import tencent.p374l9.Logger;

/* renamed from: tencent.m9.f */
/* loaded from: classes.dex */
public class UnavailableAnalyticsEventLogger implements AnalyticsEventLogger {
    @Override // tencent.p405m9.AnalyticsEventLogger
    /* renamed from: a */
    public void mo7055a(String str, Bundle bundle) {
        Logger.f13258a.m7187b("Skipping logging Crashlytics event to Firebase, no Firebase Analytics");
    }
}
