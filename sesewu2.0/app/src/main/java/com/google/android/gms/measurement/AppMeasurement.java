package com.google.android.gms.measurement;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p465o7.C3788i1;
import tencent.p558r7.AbstractC4916m7;
import tencent.p558r7.C4866i5;
import tencent.p589s7.AbstractC5259c;
import tencent.p589s7.C5257a;
import tencent.p589s7.C5258b;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
@Deprecated
/* loaded from: classes.dex */
public class AppMeasurement {

    /* renamed from: b */
    public static volatile AppMeasurement f1930b;

    /* renamed from: a */
    public final AbstractC5259c f1931a;

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
    /* loaded from: classes.dex */
    public static class ConditionalUserProperty {
        @Keep
        public boolean mActive;
        @Keep
        public String mAppId;
        @Keep
        public long mCreationTimestamp;
        @Keep
        public String mExpiredEventName;
        @Keep
        public Bundle mExpiredEventParams;
        @Keep
        public String mName;
        @Keep
        public String mOrigin;
        @Keep
        public long mTimeToLive;
        @Keep
        public String mTimedOutEventName;
        @Keep
        public Bundle mTimedOutEventParams;
        @Keep
        public String mTriggerEventName;
        @Keep
        public long mTriggerTimeout;
        @Keep
        public String mTriggeredEventName;
        @Keep
        public Bundle mTriggeredEventParams;
        @Keep
        public long mTriggeredTimestamp;
        @Keep
        public Object mValue;

        public ConditionalUserProperty() {
        }

        public ConditionalUserProperty(Bundle bundle) {
            Objects.requireNonNull(bundle, "null reference");
            this.mAppId = (String) C5817h0.m2415w0(bundle, "app_id", String.class, null);
            this.mOrigin = (String) C5817h0.m2415w0(bundle, "origin", String.class, null);
            this.mName = (String) C5817h0.m2415w0(bundle, "name", String.class, null);
            this.mValue = C5817h0.m2415w0(bundle, "value", Object.class, null);
            this.mTriggerEventName = (String) C5817h0.m2415w0(bundle, "trigger_event_name", String.class, null);
            this.mTriggerTimeout = ((Long) C5817h0.m2415w0(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            this.mTimedOutEventName = (String) C5817h0.m2415w0(bundle, "timed_out_event_name", String.class, null);
            this.mTimedOutEventParams = (Bundle) C5817h0.m2415w0(bundle, "timed_out_event_params", Bundle.class, null);
            this.mTriggeredEventName = (String) C5817h0.m2415w0(bundle, "triggered_event_name", String.class, null);
            this.mTriggeredEventParams = (Bundle) C5817h0.m2415w0(bundle, "triggered_event_params", Bundle.class, null);
            this.mTimeToLive = ((Long) C5817h0.m2415w0(bundle, "time_to_live", Long.class, 0L)).longValue();
            this.mExpiredEventName = (String) C5817h0.m2415w0(bundle, "expired_event_name", String.class, null);
            this.mExpiredEventParams = (Bundle) C5817h0.m2415w0(bundle, "expired_event_params", Bundle.class, null);
            this.mActive = ((Boolean) C5817h0.m2415w0(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            this.mCreationTimestamp = ((Long) C5817h0.m2415w0(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            this.mTriggeredTimestamp = ((Long) C5817h0.m2415w0(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
        }
    }

    public AppMeasurement(C4866i5 i5Var) {
        this.f1931a = new C5257a(i5Var);
    }

    @Keep
    @Deprecated
    public static AppMeasurement getInstance(Context context) {
        AbstractC4916m7 m7Var;
        if (f1930b == null) {
            synchronized (AppMeasurement.class) {
                if (f1930b == null) {
                    try {
                        m7Var = (AbstractC4916m7) Class.forName("com.google.firebase.analytics.FirebaseAnalytics").getDeclaredMethod("getScionFrontendApiImplementation", Context.class, Bundle.class).invoke(null, context, null);
                    } catch (ClassNotFoundException | Exception unused) {
                        m7Var = null;
                    }
                    if (m7Var != null) {
                        f1930b = new AppMeasurement(m7Var);
                    } else {
                        f1930b = new AppMeasurement(C4866i5.m4157u(context, new C3788i1(0L, 0L, true, null, null, null, null, null), null));
                    }
                }
            }
        }
        return f1930b;
    }

    @Keep
    public void beginAdUnitExposure(String str) {
        this.f1931a.mo3579a(str);
    }

    @Keep
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        this.f1931a.mo3577c(str, str2, bundle);
    }

    @Keep
    public void endAdUnitExposure(String str) {
        this.f1931a.mo3573g(str);
    }

    @Keep
    public long generateEventId() {
        return this.f1931a.mo3576d();
    }

    @Keep
    public String getAppInstanceId() {
        return this.f1931a.mo3578b();
    }

    @Keep
    public List<ConditionalUserProperty> getConditionalUserProperties(String str, String str2) {
        List<Bundle> e = this.f1931a.mo3575e(str, str2);
        ArrayList arrayList = new ArrayList(e == null ? 0 : e.size());
        for (Bundle bundle : e) {
            arrayList.add(new ConditionalUserProperty(bundle));
        }
        return arrayList;
    }

    @Keep
    public String getCurrentScreenClass() {
        return this.f1931a.mo3572h();
    }

    @Keep
    public String getCurrentScreenName() {
        return this.f1931a.mo3570j();
    }

    @Keep
    public String getGmpAppId() {
        return this.f1931a.mo3568l();
    }

    @Keep
    public int getMaxUserProperties(String str) {
        return this.f1931a.mo3571i(str);
    }

    @Keep
    public Map<String, Object> getUserProperties(String str, String str2, boolean z) {
        return this.f1931a.mo3574f(str, str2, z);
    }

    @Keep
    public void logEventInternal(String str, String str2, Bundle bundle) {
        this.f1931a.mo3567m(str, str2, bundle);
    }

    @Keep
    public void setConditionalUserProperty(ConditionalUserProperty conditionalUserProperty) {
        Objects.requireNonNull(conditionalUserProperty, "null reference");
        AbstractC5259c cVar = this.f1931a;
        Bundle bundle = new Bundle();
        String str = conditionalUserProperty.mAppId;
        if (str != null) {
            bundle.putString("app_id", str);
        }
        String str2 = conditionalUserProperty.mOrigin;
        if (str2 != null) {
            bundle.putString("origin", str2);
        }
        String str3 = conditionalUserProperty.mName;
        if (str3 != null) {
            bundle.putString("name", str3);
        }
        Object obj = conditionalUserProperty.mValue;
        if (obj != null) {
            C5817h0.m2510I0(bundle, obj);
        }
        String str4 = conditionalUserProperty.mTriggerEventName;
        if (str4 != null) {
            bundle.putString("trigger_event_name", str4);
        }
        bundle.putLong("trigger_timeout", conditionalUserProperty.mTriggerTimeout);
        String str5 = conditionalUserProperty.mTimedOutEventName;
        if (str5 != null) {
            bundle.putString("timed_out_event_name", str5);
        }
        Bundle bundle2 = conditionalUserProperty.mTimedOutEventParams;
        if (bundle2 != null) {
            bundle.putBundle("timed_out_event_params", bundle2);
        }
        String str6 = conditionalUserProperty.mTriggeredEventName;
        if (str6 != null) {
            bundle.putString("triggered_event_name", str6);
        }
        Bundle bundle3 = conditionalUserProperty.mTriggeredEventParams;
        if (bundle3 != null) {
            bundle.putBundle("triggered_event_params", bundle3);
        }
        bundle.putLong("time_to_live", conditionalUserProperty.mTimeToLive);
        String str7 = conditionalUserProperty.mExpiredEventName;
        if (str7 != null) {
            bundle.putString("expired_event_name", str7);
        }
        Bundle bundle4 = conditionalUserProperty.mExpiredEventParams;
        if (bundle4 != null) {
            bundle.putBundle("expired_event_params", bundle4);
        }
        bundle.putLong("creation_timestamp", conditionalUserProperty.mCreationTimestamp);
        bundle.putBoolean("active", conditionalUserProperty.mActive);
        bundle.putLong("triggered_timestamp", conditionalUserProperty.mTriggeredTimestamp);
        cVar.mo3569k(bundle);
    }

    public AppMeasurement(AbstractC4916m7 m7Var) {
        this.f1931a = new C5258b(m7Var);
    }
}
