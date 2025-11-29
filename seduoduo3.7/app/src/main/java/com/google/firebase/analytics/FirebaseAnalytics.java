package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.internal.measurement.zzag;
import com.google.android.gms.measurement.internal.zzie;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.installations.FirebaseInstallations;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.5.0 */
/* loaded from: classes2.dex */
public final class FirebaseAnalytics {

    /* renamed from: a */
    public static volatile FirebaseAnalytics f26732a;

    /* renamed from: b */
    public final zzag f26733b;

    /* renamed from: c */
    public String f26734c;

    /* renamed from: d */
    public long f26735d;

    /* renamed from: e */
    public final Object f26736e = new Object();

    /* compiled from: com.google.android.gms:play-services-measurement-api@@17.5.0 */
    /* loaded from: classes2.dex */
    public static class Event {
    }

    /* compiled from: com.google.android.gms:play-services-measurement-api@@17.5.0 */
    /* loaded from: classes2.dex */
    public static class Param {
    }

    /* compiled from: com.google.android.gms:play-services-measurement-api@@17.5.0 */
    /* loaded from: classes2.dex */
    public static class UserProperty {
    }

    public FirebaseAnalytics(zzag zzagVar) {
        Preconditions.m24858a(zzagVar);
        this.f26733b = zzagVar;
    }

    @NonNull
    @Keep
    public static FirebaseAnalytics getInstance(@NonNull Context context) {
        if (f26732a == null) {
            synchronized (FirebaseAnalytics.class) {
                if (f26732a == null) {
                    f26732a = new FirebaseAnalytics(zzag.m24622a(context));
                }
            }
        }
        return f26732a;
    }

    @Keep
    public static zzie getScionFrontendApiImplementation(Context context, Bundle bundle) {
        zzag a = zzag.m24620a(context, (String) null, (String) null, (String) null, bundle);
        if (a == null) {
            return null;
        }
        return new zzb(a);
    }

    /* renamed from: a */
    public final void m16660a(@NonNull @Size(max = 40, min = 1) String str, @Nullable Bundle bundle) {
        this.f26733b.m24607a(str, bundle);
    }

    @Keep
    public final String getFirebaseInstanceId() {
        try {
            return (String) Tasks.m21882a(FirebaseInstallations.m15580f().getId(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            throw new IllegalStateException(e);
        } catch (ExecutionException e2) {
            throw new IllegalStateException(e2.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Keep
    @MainThread
    @Deprecated
    public final void setCurrentScreen(@NonNull Activity activity, @Nullable @Size(max = 36, min = 1) String str, @Nullable @Size(max = 36, min = 1) String str2) {
        this.f26733b.m24623a(activity, str, str2);
    }

    /* renamed from: a */
    public final void m16661a(String str) {
        synchronized (this.f26736e) {
            this.f26734c = str;
            this.f26735d = DefaultClock.m24754d().mo24757a();
        }
    }

    /* renamed from: a */
    public final String m16664a() {
        synchronized (this.f26736e) {
            if (Math.abs(DefaultClock.m24754d().mo24757a() - this.f26735d) >= 1000) {
                return null;
            }
            return this.f26734c;
        }
    }
}
