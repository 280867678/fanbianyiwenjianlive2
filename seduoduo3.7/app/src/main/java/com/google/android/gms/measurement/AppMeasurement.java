package com.google.android.gms.measurement;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzae;
import com.google.android.gms.measurement.internal.zzgb;
import com.google.android.gms.measurement.internal.zzgy;
import com.google.android.gms.measurement.internal.zzgz;
import com.google.android.gms.measurement.internal.zzha;
import com.google.android.gms.measurement.internal.zzhb;
import com.google.android.gms.measurement.internal.zzhc;
import com.google.android.gms.measurement.internal.zzhd;
import com.google.android.gms.measurement.internal.zzie;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
@ShowFirstParty
@KeepForSdk
@Deprecated
/* loaded from: classes.dex */
public class AppMeasurement {

    /* renamed from: a */
    public static volatile AppMeasurement f21044a;

    /* renamed from: b */
    public final zzgb f21045b;

    /* renamed from: c */
    public final zzie f21046c;

    /* renamed from: d */
    public final boolean f21047d;

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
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

        @VisibleForTesting
        /* renamed from: a */
        public final Bundle m22861a() {
            Bundle bundle = new Bundle();
            String str = this.mAppId;
            if (str != null) {
                bundle.putString("app_id", str);
            }
            String str2 = this.mOrigin;
            if (str2 != null) {
                bundle.putString("origin", str2);
            }
            String str3 = this.mName;
            if (str3 != null) {
                bundle.putString(VUserManagerService.TAG_NAME, str3);
            }
            Object obj = this.mValue;
            if (obj != null) {
                zzgz.m22330a(bundle, obj);
            }
            String str4 = this.mTriggerEventName;
            if (str4 != null) {
                bundle.putString("trigger_event_name", str4);
            }
            bundle.putLong("trigger_timeout", this.mTriggerTimeout);
            String str5 = this.mTimedOutEventName;
            if (str5 != null) {
                bundle.putString("timed_out_event_name", str5);
            }
            Bundle bundle2 = this.mTimedOutEventParams;
            if (bundle2 != null) {
                bundle.putBundle("timed_out_event_params", bundle2);
            }
            String str6 = this.mTriggeredEventName;
            if (str6 != null) {
                bundle.putString("triggered_event_name", str6);
            }
            Bundle bundle3 = this.mTriggeredEventParams;
            if (bundle3 != null) {
                bundle.putBundle("triggered_event_params", bundle3);
            }
            bundle.putLong("time_to_live", this.mTimeToLive);
            String str7 = this.mExpiredEventName;
            if (str7 != null) {
                bundle.putString("expired_event_name", str7);
            }
            Bundle bundle4 = this.mExpiredEventParams;
            if (bundle4 != null) {
                bundle.putBundle("expired_event_params", bundle4);
            }
            bundle.putLong("creation_timestamp", this.mCreationTimestamp);
            bundle.putBoolean("active", this.mActive);
            bundle.putLong("triggered_timestamp", this.mTriggeredTimestamp);
            return bundle;
        }

        @VisibleForTesting
        public ConditionalUserProperty(@NonNull Bundle bundle) {
            Preconditions.m24858a(bundle);
            this.mAppId = (String) zzgz.m22329a(bundle, "app_id", String.class, null);
            this.mOrigin = (String) zzgz.m22329a(bundle, "origin", String.class, null);
            this.mName = (String) zzgz.m22329a(bundle, VUserManagerService.TAG_NAME, String.class, null);
            this.mValue = zzgz.m22329a(bundle, "value", Object.class, null);
            this.mTriggerEventName = (String) zzgz.m22329a(bundle, "trigger_event_name", String.class, null);
            this.mTriggerTimeout = ((Long) zzgz.m22329a(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            this.mTimedOutEventName = (String) zzgz.m22329a(bundle, "timed_out_event_name", String.class, null);
            this.mTimedOutEventParams = (Bundle) zzgz.m22329a(bundle, "timed_out_event_params", Bundle.class, null);
            this.mTriggeredEventName = (String) zzgz.m22329a(bundle, "triggered_event_name", String.class, null);
            this.mTriggeredEventParams = (Bundle) zzgz.m22329a(bundle, "triggered_event_params", Bundle.class, null);
            this.mTimeToLive = ((Long) zzgz.m22329a(bundle, "time_to_live", Long.class, 0L)).longValue();
            this.mExpiredEventName = (String) zzgz.m22329a(bundle, "expired_event_name", String.class, null);
            this.mExpiredEventParams = (Bundle) zzgz.m22329a(bundle, "expired_event_params", Bundle.class, null);
            this.mActive = ((Boolean) zzgz.m22329a(bundle, "active", Boolean.class, false)).booleanValue();
            this.mCreationTimestamp = ((Long) zzgz.m22329a(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            this.mTriggeredTimestamp = ((Long) zzgz.m22329a(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
    @ShowFirstParty
    @KeepForSdk
    /* loaded from: classes.dex */
    public static final class Event extends zzgy {
    }

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
    @ShowFirstParty
    @KeepForSdk
    /* loaded from: classes.dex */
    public interface EventInterceptor extends zzhd {
    }

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
    @ShowFirstParty
    @KeepForSdk
    /* loaded from: classes.dex */
    public interface OnEventListener extends zzhc {
    }

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
    @ShowFirstParty
    @KeepForSdk
    /* loaded from: classes.dex */
    public static final class Param extends zzhb {
    }

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
    @ShowFirstParty
    @KeepForSdk
    /* loaded from: classes.dex */
    public static final class UserProperty extends zzha {
    }

    public AppMeasurement(zzgb zzgbVar) {
        Preconditions.m24858a(zzgbVar);
        this.f21045b = zzgbVar;
        this.f21046c = null;
        this.f21047d = false;
    }

    @VisibleForTesting
    /* renamed from: a */
    public static AppMeasurement m22862a(Context context, String str, String str2) {
        if (f21044a == null) {
            synchronized (AppMeasurement.class) {
                if (f21044a == null) {
                    zzie a = m22863a(context, null);
                    if (a != null) {
                        f21044a = new AppMeasurement(a);
                    } else {
                        f21044a = new AppMeasurement(zzgb.m22400a(context, new zzae(0L, 0L, true, null, null, null, null), null));
                    }
                }
            }
        }
        return f21044a;
    }

    @Keep
    @Deprecated
    @ShowFirstParty
    @KeepForSdk
    public static AppMeasurement getInstance(Context context) {
        return m22862a(context, null, null);
    }

    @Keep
    public void beginAdUnitExposure(@NonNull @Size(min = 1) String str) {
        if (this.f21047d) {
            this.f21046c.mo16643a(str);
        } else {
            this.f21045b.m22402G().m22849a(str, this.f21045b.mo22132a().mo24757a());
        }
    }

    @ShowFirstParty
    @Keep
    @KeepForSdk
    public void clearConditionalUserProperty(@NonNull @Size(max = 24, min = 1) String str, @Nullable String str2, @Nullable Bundle bundle) {
        if (this.f21047d) {
            this.f21046c.mo16641a(str, str2, bundle);
        } else {
            this.f21045b.m22374t().m22276c(str, str2, bundle);
        }
    }

    @VisibleForTesting
    @Keep
    public void clearConditionalUserPropertyAs(@NonNull @Size(min = 1) String str, @NonNull @Size(max = 24, min = 1) String str2, @Nullable String str3, @Nullable Bundle bundle) {
        if (!this.f21047d) {
            this.f21045b.m22374t().m22288a(str, str2, str3, bundle);
            return;
        }
        throw new IllegalStateException("Unexpected call on client side");
    }

    @Keep
    public void endAdUnitExposure(@NonNull @Size(min = 1) String str) {
        if (this.f21047d) {
            this.f21046c.mo16636c(str);
        } else {
            this.f21045b.m22402G().m22845b(str, this.f21045b.mo22132a().mo24757a());
        }
    }

    @Keep
    public long generateEventId() {
        if (this.f21047d) {
            return this.f21046c.mo16632o();
        }
        return this.f21045b.m22373u().m21962s();
    }

    @Nullable
    @Keep
    public String getAppInstanceId() {
        if (this.f21047d) {
            return this.f21046c.mo16634m();
        }
        return this.f21045b.m22374t().m22319G();
    }

    @Keep
    @ShowFirstParty
    @KeepForSdk
    @WorkerThread
    public List<ConditionalUserProperty> getConditionalUserProperties(@Nullable String str, @Nullable @Size(max = 23, min = 1) String str2) {
        List<Bundle> list;
        if (this.f21047d) {
            list = this.f21046c.mo16642a(str, str2);
        } else {
            list = this.f21045b.m22374t().m22298a(str, str2);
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
    public List<ConditionalUserProperty> getConditionalUserPropertiesAs(@NonNull @Size(min = 1) String str, @Nullable String str2, @Nullable @Size(max = 23, min = 1) String str3) {
        if (!this.f21047d) {
            ArrayList<Bundle> a = this.f21045b.m22374t().m22289a(str, str2, str3);
            int i = 0;
            ArrayList arrayList = new ArrayList(a == null ? 0 : a.size());
            int size = a.size();
            while (i < size) {
                Bundle bundle = a.get(i);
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
        if (this.f21047d) {
            return this.f21046c.mo16635l();
        }
        return this.f21045b.m22374t().m22316J();
    }

    @Nullable
    @Keep
    public String getCurrentScreenName() {
        if (this.f21047d) {
            return this.f21046c.mo16639b();
        }
        return this.f21045b.m22374t().m22317I();
    }

    @Nullable
    @Keep
    public String getGmpAppId() {
        if (this.f21047d) {
            return this.f21046c.mo16633n();
        }
        return this.f21045b.m22374t().m22315K();
    }

    @Keep
    @ShowFirstParty
    @KeepForSdk
    @WorkerThread
    public int getMaxUserProperties(@NonNull @Size(min = 1) String str) {
        if (this.f21047d) {
            return this.f21046c.mo16638b(str);
        }
        this.f21045b.m22374t();
        Preconditions.m24851b(str);
        return 25;
    }

    @VisibleForTesting
    @Keep
    @WorkerThread
    public Map<String, Object> getUserProperties(@Nullable String str, @Nullable @Size(max = 24, min = 1) String str2, boolean z) {
        if (this.f21047d) {
            return this.f21046c.mo16640a(str, str2, z);
        }
        return this.f21045b.m22374t().m22286a(str, str2, z);
    }

    @VisibleForTesting
    @Keep
    @WorkerThread
    public Map<String, Object> getUserPropertiesAs(@NonNull @Size(min = 1) String str, @Nullable String str2, @Nullable @Size(max = 23, min = 1) String str3, boolean z) {
        if (!this.f21047d) {
            return this.f21045b.m22374t().m22287a(str, str2, str3, z);
        }
        throw new IllegalStateException("Unexpected call on client side");
    }

    @ShowFirstParty
    @Keep
    public void logEventInternal(String str, String str2, Bundle bundle) {
        if (this.f21047d) {
            this.f21046c.mo16637b(str, str2, bundle);
        } else {
            this.f21045b.m22374t().m22294a(str, str2, bundle);
        }
    }

    @ShowFirstParty
    @Keep
    @KeepForSdk
    public void setConditionalUserProperty(@NonNull ConditionalUserProperty conditionalUserProperty) {
        Preconditions.m24858a(conditionalUserProperty);
        if (this.f21047d) {
            this.f21046c.mo16644a(conditionalUserProperty.m22861a());
        } else {
            this.f21045b.m22374t().m22312a(conditionalUserProperty.m22861a());
        }
    }

    @VisibleForTesting
    @Keep
    public void setConditionalUserPropertyAs(@NonNull ConditionalUserProperty conditionalUserProperty) {
        Preconditions.m24858a(conditionalUserProperty);
        if (!this.f21047d) {
            this.f21045b.m22374t().m22285b(conditionalUserProperty.m22861a());
            return;
        }
        throw new IllegalStateException("Unexpected call on client side");
    }

    public AppMeasurement(zzie zzieVar) {
        Preconditions.m24858a(zzieVar);
        this.f21046c = zzieVar;
        this.f21045b = null;
        this.f21047d = true;
    }

    /* renamed from: a */
    public static zzie m22863a(Context context, Bundle bundle) {
        try {
            return (zzie) Class.forName("com.google.firebase.analytics.FirebaseAnalytics").getDeclaredMethod("getScionFrontendApiImplementation", Context.class, Bundle.class).invoke(null, context, null);
        } catch (ClassNotFoundException | Exception unused) {
            return null;
        }
    }
}
