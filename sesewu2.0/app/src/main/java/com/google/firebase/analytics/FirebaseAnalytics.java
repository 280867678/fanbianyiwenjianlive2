package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.umeng.commonsdk.proguard.UMSysLocationCache;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import tencent.p251ha.FirebaseInstallations;
import tencent.p281i9.C2388a;
import tencent.p465o7.C3863n1;
import tencent.p465o7.C3879o2;
import tencent.p558r7.AbstractC4916m7;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-api@@20.1.2 */
/* loaded from: classes.dex */
public final class FirebaseAnalytics {

    /* renamed from: b */
    public static volatile FirebaseAnalytics f2618b;

    /* renamed from: a */
    public final C3879o2 f2619a;

    public FirebaseAnalytics(C3879o2 o2Var) {
        Objects.requireNonNull(o2Var, "null reference");
        this.f2619a = o2Var;
    }

    @Keep
    public static FirebaseAnalytics getInstance(Context context) {
        if (f2618b == null) {
            synchronized (FirebaseAnalytics.class) {
                if (f2618b == null) {
                    f2618b = new FirebaseAnalytics(C3879o2.m5818d(context, null, null, null, null));
                }
            }
        }
        return f2618b;
    }

    @Keep
    public static AbstractC4916m7 getScionFrontendApiImplementation(Context context, Bundle bundle) {
        C3879o2 d = C3879o2.m5818d(context, null, null, null, bundle);
        if (d == null) {
            return null;
        }
        return new C2388a(d);
    }

    /* renamed from: a */
    public void m11633a(String str, Bundle bundle) {
        this.f2619a.m5820b(null, str, bundle, false, true, null);
    }

    @Keep
    public String getFirebaseInstanceId() {
        try {
            return (String) C5817h0.m2469c(FirebaseInstallations.m8312d().getId(), UMSysLocationCache.f4302d, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            throw new IllegalStateException(e);
        } catch (ExecutionException e2) {
            throw new IllegalStateException(e2.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Keep
    @Deprecated
    public void setCurrentScreen(Activity activity, String str, String str2) {
        C3879o2 o2Var = this.f2619a;
        Objects.requireNonNull(o2Var);
        o2Var.f15972c.execute(new C3863n1(o2Var, activity, str, str2));
    }
}
