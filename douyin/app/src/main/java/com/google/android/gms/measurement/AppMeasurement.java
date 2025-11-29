package com.google.android.gms.measurement;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.measurement.a.a;
import com.google.android.gms.measurement.internal.a6;
import com.google.android.gms.measurement.internal.b5;
import com.google.android.gms.measurement.internal.b6;
import com.google.android.gms.measurement.internal.c6;
import com.google.android.gms.measurement.internal.d6;
import com.google.android.gms.measurement.internal.d7;
import com.google.android.gms.measurement.internal.g6;
import com.google.android.gms.measurement.internal.k7;
import com.google.android.gms.measurement.internal.y5;
import com.google.android.gms.measurement.internal.zzkj;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@ShowFirstParty
@KeepForSdk
@Deprecated
/* loaded from: classes.dex */
public class AppMeasurement {
    @ShowFirstParty
    @KeepForSdk

    /* renamed from: d  reason: collision with root package name */
    public static final String f6397d = "crash";
    @ShowFirstParty
    @KeepForSdk
    public static final String e = "fcm";
    @ShowFirstParty
    @KeepForSdk
    public static final String f = "fiam";
    private static volatile AppMeasurement g;

    /* renamed from: a  reason: collision with root package name */
    private final b5 f6398a;

    /* renamed from: b  reason: collision with root package name */
    private final d7 f6399b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f6400c;

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* loaded from: classes.dex */
    public static class ConditionalUserProperty {
        @ShowFirstParty
        @Keep
        @KeepForSdk
        public boolean mActive;
        @ShowFirstParty
        @Keep
        @KeepForSdk
        public String mAppId;
        @ShowFirstParty
        @Keep
        @KeepForSdk
        public long mCreationTimestamp;
        @Keep
        public String mExpiredEventName;
        @Keep
        public Bundle mExpiredEventParams;
        @ShowFirstParty
        @Keep
        @KeepForSdk
        public String mName;
        @ShowFirstParty
        @Keep
        @KeepForSdk
        public String mOrigin;
        @ShowFirstParty
        @Keep
        @KeepForSdk
        public long mTimeToLive;
        @Keep
        public String mTimedOutEventName;
        @Keep
        public Bundle mTimedOutEventParams;
        @ShowFirstParty
        @Keep
        @KeepForSdk
        public String mTriggerEventName;
        @ShowFirstParty
        @Keep
        @KeepForSdk
        public long mTriggerTimeout;
        @Keep
        public String mTriggeredEventName;
        @Keep
        public Bundle mTriggeredEventParams;
        @ShowFirstParty
        @Keep
        @KeepForSdk
        public long mTriggeredTimestamp;
        @ShowFirstParty
        @Keep
        @KeepForSdk
        public Object mValue;

        @KeepForSdk
        public ConditionalUserProperty() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Bundle a() {
            Bundle bundle = new Bundle();
            String str = this.mAppId;
            if (str != null) {
                bundle.putString(com.alipay.sdk.app.c.b.D0, str);
            }
            String str2 = this.mOrigin;
            if (str2 != null) {
                bundle.putString("origin", str2);
            }
            String str3 = this.mName;
            if (str3 != null) {
                bundle.putString("name", str3);
            }
            Object obj = this.mValue;
            if (obj != null) {
                y5.a(bundle, obj);
            }
            String str4 = this.mTriggerEventName;
            if (str4 != null) {
                bundle.putString(a.C0232a.f6412d, str4);
            }
            bundle.putLong(a.C0232a.e, this.mTriggerTimeout);
            String str5 = this.mTimedOutEventName;
            if (str5 != null) {
                bundle.putString(a.C0232a.f, str5);
            }
            Bundle bundle2 = this.mTimedOutEventParams;
            if (bundle2 != null) {
                bundle.putBundle(a.C0232a.g, bundle2);
            }
            String str6 = this.mTriggeredEventName;
            if (str6 != null) {
                bundle.putString(a.C0232a.h, str6);
            }
            Bundle bundle3 = this.mTriggeredEventParams;
            if (bundle3 != null) {
                bundle.putBundle(a.C0232a.i, bundle3);
            }
            bundle.putLong(a.C0232a.j, this.mTimeToLive);
            String str7 = this.mExpiredEventName;
            if (str7 != null) {
                bundle.putString(a.C0232a.k, str7);
            }
            Bundle bundle4 = this.mExpiredEventParams;
            if (bundle4 != null) {
                bundle.putBundle(a.C0232a.l, bundle4);
            }
            bundle.putLong(a.C0232a.m, this.mCreationTimestamp);
            bundle.putBoolean(a.C0232a.n, this.mActive);
            bundle.putLong(a.C0232a.o, this.mTriggeredTimestamp);
            return bundle;
        }

        @KeepForSdk
        public ConditionalUserProperty(ConditionalUserProperty conditionalUserProperty) {
            a0.a(conditionalUserProperty);
            this.mAppId = conditionalUserProperty.mAppId;
            this.mOrigin = conditionalUserProperty.mOrigin;
            this.mCreationTimestamp = conditionalUserProperty.mCreationTimestamp;
            this.mName = conditionalUserProperty.mName;
            Object obj = conditionalUserProperty.mValue;
            if (obj != null) {
                this.mValue = k7.a(obj);
                if (this.mValue == null) {
                    this.mValue = conditionalUserProperty.mValue;
                }
            }
            this.mActive = conditionalUserProperty.mActive;
            this.mTriggerEventName = conditionalUserProperty.mTriggerEventName;
            this.mTriggerTimeout = conditionalUserProperty.mTriggerTimeout;
            this.mTimedOutEventName = conditionalUserProperty.mTimedOutEventName;
            Bundle bundle = conditionalUserProperty.mTimedOutEventParams;
            if (bundle != null) {
                this.mTimedOutEventParams = new Bundle(bundle);
            }
            this.mTriggeredEventName = conditionalUserProperty.mTriggeredEventName;
            Bundle bundle2 = conditionalUserProperty.mTriggeredEventParams;
            if (bundle2 != null) {
                this.mTriggeredEventParams = new Bundle(bundle2);
            }
            this.mTriggeredTimestamp = conditionalUserProperty.mTriggeredTimestamp;
            this.mTimeToLive = conditionalUserProperty.mTimeToLive;
            this.mExpiredEventName = conditionalUserProperty.mExpiredEventName;
            Bundle bundle3 = conditionalUserProperty.mExpiredEventParams;
            if (bundle3 != null) {
                this.mExpiredEventParams = new Bundle(bundle3);
            }
        }

        private ConditionalUserProperty(@NonNull Bundle bundle) {
            a0.a(bundle);
            this.mAppId = (String) y5.a(bundle, com.alipay.sdk.app.c.b.D0, String.class, null);
            this.mOrigin = (String) y5.a(bundle, "origin", String.class, null);
            this.mName = (String) y5.a(bundle, "name", String.class, null);
            this.mValue = y5.a(bundle, "value", Object.class, null);
            this.mTriggerEventName = (String) y5.a(bundle, a.C0232a.f6412d, String.class, null);
            this.mTriggerTimeout = ((Long) y5.a(bundle, a.C0232a.e, Long.class, 0L)).longValue();
            this.mTimedOutEventName = (String) y5.a(bundle, a.C0232a.f, String.class, null);
            this.mTimedOutEventParams = (Bundle) y5.a(bundle, a.C0232a.g, Bundle.class, null);
            this.mTriggeredEventName = (String) y5.a(bundle, a.C0232a.h, String.class, null);
            this.mTriggeredEventParams = (Bundle) y5.a(bundle, a.C0232a.i, Bundle.class, null);
            this.mTimeToLive = ((Long) y5.a(bundle, a.C0232a.j, Long.class, 0L)).longValue();
            this.mExpiredEventName = (String) y5.a(bundle, a.C0232a.k, String.class, null);
            this.mExpiredEventParams = (Bundle) y5.a(bundle, a.C0232a.l, Bundle.class, null);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* loaded from: classes.dex */
    public static final class a extends b6 {
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: c  reason: collision with root package name */
        public static final String f6401c = "_ae";
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: d  reason: collision with root package name */
        public static final String f6402d = "_ar";

        private a() {
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* loaded from: classes.dex */
    public interface b extends c6 {
        @Override // com.google.android.gms.measurement.internal.c6
        @ShowFirstParty
        @KeepForSdk
        @WorkerThread
        void a(String str, String str2, Bundle bundle, long j);
    }

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* loaded from: classes.dex */
    public interface c extends g6 {
        @Override // com.google.android.gms.measurement.internal.g6
        @ShowFirstParty
        @KeepForSdk
        @WorkerThread
        void a(String str, String str2, Bundle bundle, long j);
    }

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* loaded from: classes.dex */
    public static final class d extends a6 {
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: c  reason: collision with root package name */
        public static final String f6403c = "fatal";
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: d  reason: collision with root package name */
        public static final String f6404d = "timestamp";
        @ShowFirstParty
        @KeepForSdk
        public static final String e = "type";

        private d() {
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* loaded from: classes.dex */
    public static final class e extends d6 {
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: c  reason: collision with root package name */
        public static final String f6405c = "_ln";

        private e() {
        }
    }

    private AppMeasurement(b5 b5Var) {
        a0.a(b5Var);
        this.f6398a = b5Var;
        this.f6399b = null;
        this.f6400c = false;
    }

    @VisibleForTesting
    private static AppMeasurement a(Context context, String str, String str2) {
        if (g == null) {
            synchronized (AppMeasurement.class) {
                if (g == null) {
                    d7 b2 = b(context, null);
                    if (b2 != null) {
                        g = new AppMeasurement(b2);
                    } else {
                        g = new AppMeasurement(b5.a(context, null, null, null));
                    }
                }
            }
        }
        return g;
    }

    private static d7 b(Context context, Bundle bundle) {
        try {
            return (d7) Class.forName("com.google.firebase.analytics.FirebaseAnalytics").getDeclaredMethod("getScionFrontendApiImplementation", Context.class, Bundle.class).invoke(null, context, bundle);
        } catch (ClassNotFoundException | Exception unused) {
            return null;
        }
    }

    @Keep
    @Deprecated
    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    @ShowFirstParty
    @KeepForSdk
    public static AppMeasurement getInstance(Context context) {
        return a(context, (String) null, (String) null);
    }

    @Keep
    public void beginAdUnitExposure(@NonNull @Size(min = 1) String str) {
        if (this.f6400c) {
            this.f6399b.a(str);
        } else {
            this.f6398a.H().a(str, this.f6398a.l().a());
        }
    }

    public final void c(boolean z) {
        if (this.f6400c) {
            this.f6399b.b(z);
        } else {
            this.f6398a.u().b(z);
        }
    }

    @ShowFirstParty
    @Keep
    @KeepForSdk
    public void clearConditionalUserProperty(@NonNull @Size(max = 24, min = 1) String str, @Nullable String str2, @Nullable Bundle bundle) {
        if (this.f6400c) {
            this.f6399b.a(str, str2, bundle);
        } else {
            this.f6398a.u().c(str, str2, bundle);
        }
    }

    @VisibleForTesting
    @Keep
    protected void clearConditionalUserPropertyAs(@NonNull @Size(min = 1) String str, @NonNull @Size(max = 24, min = 1) String str2, @Nullable String str3, @Nullable Bundle bundle) {
        if (!this.f6400c) {
            this.f6398a.u().a(str, str2, str3, bundle);
            return;
        }
        throw new IllegalStateException("Unexpected call on client side");
    }

    @KeepForSdk
    public Long d() {
        if (this.f6400c) {
            return (Long) this.f6399b.zza(1);
        }
        return this.f6398a.u().E();
    }

    @KeepForSdk
    public String e() {
        if (this.f6400c) {
            return (String) this.f6399b.zza(0);
        }
        return this.f6398a.u().D();
    }

    @Keep
    public void endAdUnitExposure(@NonNull @Size(min = 1) String str) {
        if (this.f6400c) {
            this.f6399b.c(str);
        } else {
            this.f6398a.H().b(str, this.f6398a.l().a());
        }
    }

    @Keep
    public long generateEventId() {
        if (this.f6400c) {
            return this.f6399b.e();
        }
        return this.f6398a.v().u();
    }

    @Nullable
    @Keep
    public String getAppInstanceId() {
        if (this.f6400c) {
            return this.f6399b.c();
        }
        return this.f6398a.u().H();
    }

    @Keep
    @ShowFirstParty
    @KeepForSdk
    @WorkerThread
    public List<ConditionalUserProperty> getConditionalUserProperties(@Nullable String str, @Nullable @Size(max = 23, min = 1) String str2) {
        List<Bundle> list;
        if (this.f6400c) {
            list = this.f6399b.a(str, str2);
        } else {
            list = this.f6398a.u().a(str, str2);
        }
        ArrayList arrayList = new ArrayList(list == null ? 0 : list.size());
        for (Bundle bundle : list) {
            arrayList.add(new ConditionalUserProperty(bundle));
        }
        return arrayList;
    }

    @VisibleForTesting
    @Keep
    @WorkerThread
    protected List<ConditionalUserProperty> getConditionalUserPropertiesAs(@NonNull @Size(min = 1) String str, @Nullable String str2, @Nullable @Size(max = 23, min = 1) String str3) {
        if (!this.f6400c) {
            ArrayList<Bundle> a2 = this.f6398a.u().a(str, str2, str3);
            int i = 0;
            ArrayList arrayList = new ArrayList(a2 == null ? 0 : a2.size());
            int size = a2.size();
            while (i < size) {
                Bundle bundle = a2.get(i);
                i++;
                arrayList.add(new ConditionalUserProperty(bundle));
            }
            return arrayList;
        }
        throw new IllegalStateException("Unexpected call on client side");
    }

    @Nullable
    @Keep
    public String getCurrentScreenClass() {
        if (this.f6400c) {
            return this.f6399b.zzb();
        }
        return this.f6398a.u().K();
    }

    @Nullable
    @Keep
    public String getCurrentScreenName() {
        if (this.f6400c) {
            return this.f6399b.zza();
        }
        return this.f6398a.u().J();
    }

    @Nullable
    @Keep
    public String getGmpAppId() {
        if (this.f6400c) {
            return this.f6399b.d();
        }
        return this.f6398a.u().L();
    }

    @Keep
    @ShowFirstParty
    @KeepForSdk
    @WorkerThread
    public int getMaxUserProperties(@NonNull @Size(min = 1) String str) {
        if (this.f6400c) {
            return this.f6399b.b(str);
        }
        this.f6398a.u();
        a0.b(str);
        return 25;
    }

    @VisibleForTesting
    @Keep
    @WorkerThread
    protected Map<String, Object> getUserProperties(@Nullable String str, @Nullable @Size(max = 24, min = 1) String str2, boolean z) {
        if (this.f6400c) {
            return this.f6399b.a(str, str2, z);
        }
        return this.f6398a.u().a(str, str2, z);
    }

    @VisibleForTesting
    @Keep
    @WorkerThread
    protected Map<String, Object> getUserPropertiesAs(@NonNull @Size(min = 1) String str, @Nullable String str2, @Nullable @Size(max = 23, min = 1) String str3, boolean z) {
        if (!this.f6400c) {
            return this.f6398a.u().a(str, str2, str3, z);
        }
        throw new IllegalStateException("Unexpected call on client side");
    }

    @ShowFirstParty
    @Keep
    public void logEventInternal(String str, String str2, Bundle bundle) {
        if (this.f6400c) {
            this.f6399b.b(str, str2, bundle);
        } else {
            this.f6398a.u().a(str, str2, bundle);
        }
    }

    @ShowFirstParty
    @Keep
    @KeepForSdk
    public void setConditionalUserProperty(@NonNull ConditionalUserProperty conditionalUserProperty) {
        a0.a(conditionalUserProperty);
        if (this.f6400c) {
            this.f6399b.b(conditionalUserProperty.a());
        } else {
            this.f6398a.u().a(conditionalUserProperty.a());
        }
    }

    @VisibleForTesting
    @Keep
    protected void setConditionalUserPropertyAs(@NonNull ConditionalUserProperty conditionalUserProperty) {
        a0.a(conditionalUserProperty);
        if (!this.f6400c) {
            this.f6398a.u().b(conditionalUserProperty.a());
            return;
        }
        throw new IllegalStateException("Unexpected call on client side");
    }

    @KeepForSdk
    public Integer c() {
        if (this.f6400c) {
            return (Integer) this.f6399b.zza(3);
        }
        return this.f6398a.u().F();
    }

    private AppMeasurement(d7 d7Var) {
        a0.a(d7Var);
        this.f6399b = d7Var;
        this.f6398a = null;
        this.f6400c = true;
    }

    @KeepForSdk
    @Deprecated
    public void b(boolean z) {
        if (this.f6400c) {
            this.f6399b.a(z);
        } else {
            this.f6398a.u().a(z);
        }
    }

    @ShowFirstParty
    @KeepForSdk
    public void b(c cVar) {
        if (this.f6400c) {
            this.f6399b.a(cVar);
        } else {
            this.f6398a.u().b(cVar);
        }
    }

    public static AppMeasurement a(Context context, Bundle bundle) {
        if (g == null) {
            synchronized (AppMeasurement.class) {
                if (g == null) {
                    d7 b2 = b(context, bundle);
                    if (b2 != null) {
                        g = new AppMeasurement(b2);
                    } else {
                        g = new AppMeasurement(b5.a(context, null, null, bundle));
                    }
                }
            }
        }
        return g;
    }

    @KeepForSdk
    public Double b() {
        if (this.f6400c) {
            return (Double) this.f6399b.zza(2);
        }
        return this.f6398a.u().G();
    }

    @ShowFirstParty
    @KeepForSdk
    public void a(String str, String str2, Bundle bundle, long j) {
        if (this.f6400c) {
            this.f6399b.a(str, str2, bundle, j);
        } else {
            this.f6398a.u().a(str, str2, bundle, true, false, j);
        }
    }

    @ShowFirstParty
    @KeepForSdk
    public void a(String str, String str2, Object obj) {
        a0.b(str);
        if (this.f6400c) {
            this.f6399b.a(str, str2, obj);
        } else {
            this.f6398a.u().a(str, str2, obj, true);
        }
    }

    @ShowFirstParty
    @KeepForSdk
    @WorkerThread
    public Map<String, Object> a(boolean z) {
        if (this.f6400c) {
            return this.f6399b.a((String) null, (String) null, z);
        }
        List<zzkj> c2 = this.f6398a.u().c(z);
        b.b.a aVar = new b.b.a(c2.size());
        for (zzkj zzkjVar : c2) {
            aVar.put(zzkjVar.p0, zzkjVar.zza());
        }
        return aVar;
    }

    @ShowFirstParty
    @KeepForSdk
    @WorkerThread
    public void a(b bVar) {
        if (this.f6400c) {
            this.f6399b.a(bVar);
        } else {
            this.f6398a.u().a(bVar);
        }
    }

    @ShowFirstParty
    @KeepForSdk
    public void a(c cVar) {
        if (this.f6400c) {
            this.f6399b.b(cVar);
        } else {
            this.f6398a.u().a(cVar);
        }
    }

    @KeepForSdk
    public Boolean a() {
        if (this.f6400c) {
            return (Boolean) this.f6399b.zza(4);
        }
        return this.f6398a.u().C();
    }
}
