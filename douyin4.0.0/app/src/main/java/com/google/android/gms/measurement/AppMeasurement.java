package com.google.android.gms.measurement;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import androidx.p013b.ArrayMap;
import com.alipay.sdk.app.p114a.C1654b;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.measurement.internal.AbstractC4013gc;
import com.google.android.gms.measurement.internal.AbstractC4017gg;
import com.google.android.gms.measurement.internal.AbstractC4041hd;
import com.google.android.gms.measurement.internal.C3985fb;
import com.google.android.gms.measurement.internal.C4008fy;
import com.google.android.gms.measurement.internal.C4011ga;
import com.google.android.gms.measurement.internal.C4012gb;
import com.google.android.gms.measurement.internal.C4014gd;
import com.google.android.gms.measurement.internal.C4048hk;
import com.google.android.gms.measurement.internal.zzkj;
import com.google.android.gms.measurement.p219a.C3839a;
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

    /* renamed from: a */
    public static final String f22631a = "crash";
    @ShowFirstParty
    @KeepForSdk

    /* renamed from: b */
    public static final String f22632b = "fcm";
    @ShowFirstParty
    @KeepForSdk

    /* renamed from: c */
    public static final String f22633c = "fiam";

    /* renamed from: d */
    private static volatile AppMeasurement f22634d;

    /* renamed from: e */
    private final C3985fb f22635e;

    /* renamed from: f */
    private final AbstractC4041hd f22636f;

    /* renamed from: g */
    private final boolean f22637g;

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

        @KeepForSdk
        public ConditionalUserProperty(ConditionalUserProperty conditionalUserProperty) {
            C3156aa.m21635a(conditionalUserProperty);
            this.mAppId = conditionalUserProperty.mAppId;
            this.mOrigin = conditionalUserProperty.mOrigin;
            this.mCreationTimestamp = conditionalUserProperty.mCreationTimestamp;
            this.mName = conditionalUserProperty.mName;
            Object obj = conditionalUserProperty.mValue;
            if (obj != null) {
                this.mValue = C4048hk.m18720a(obj);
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
            C3156aa.m21635a(bundle);
            this.mAppId = (String) C4008fy.m18799a(bundle, C1654b.f11264at, String.class, null);
            this.mOrigin = (String) C4008fy.m18799a(bundle, "origin", String.class, null);
            this.mName = (String) C4008fy.m18799a(bundle, "name", String.class, null);
            this.mValue = C4008fy.m18799a(bundle, "value", Object.class, null);
            this.mTriggerEventName = (String) C4008fy.m18799a(bundle, C3839a.C3840a.f22652d, String.class, null);
            this.mTriggerTimeout = ((Long) C4008fy.m18799a(bundle, C3839a.C3840a.f22653e, Long.class, 0L)).longValue();
            this.mTimedOutEventName = (String) C4008fy.m18799a(bundle, C3839a.C3840a.f22654f, String.class, null);
            this.mTimedOutEventParams = (Bundle) C4008fy.m18799a(bundle, C3839a.C3840a.f22655g, Bundle.class, null);
            this.mTriggeredEventName = (String) C4008fy.m18799a(bundle, C3839a.C3840a.f22656h, String.class, null);
            this.mTriggeredEventParams = (Bundle) C4008fy.m18799a(bundle, C3839a.C3840a.f22657i, Bundle.class, null);
            this.mTimeToLive = ((Long) C4008fy.m18799a(bundle, C3839a.C3840a.f22658j, Long.class, 0L)).longValue();
            this.mExpiredEventName = (String) C4008fy.m18799a(bundle, C3839a.C3840a.f22659k, String.class, null);
            this.mExpiredEventParams = (Bundle) C4008fy.m18799a(bundle, C3839a.C3840a.f22660l, Bundle.class, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final Bundle m19165a() {
            Bundle bundle = new Bundle();
            String str = this.mAppId;
            if (str != null) {
                bundle.putString(C1654b.f11264at, str);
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
                C4008fy.m18800a(bundle, obj);
            }
            String str4 = this.mTriggerEventName;
            if (str4 != null) {
                bundle.putString(C3839a.C3840a.f22652d, str4);
            }
            bundle.putLong(C3839a.C3840a.f22653e, this.mTriggerTimeout);
            String str5 = this.mTimedOutEventName;
            if (str5 != null) {
                bundle.putString(C3839a.C3840a.f22654f, str5);
            }
            Bundle bundle2 = this.mTimedOutEventParams;
            if (bundle2 != null) {
                bundle.putBundle(C3839a.C3840a.f22655g, bundle2);
            }
            String str6 = this.mTriggeredEventName;
            if (str6 != null) {
                bundle.putString(C3839a.C3840a.f22656h, str6);
            }
            Bundle bundle3 = this.mTriggeredEventParams;
            if (bundle3 != null) {
                bundle.putBundle(C3839a.C3840a.f22657i, bundle3);
            }
            bundle.putLong(C3839a.C3840a.f22658j, this.mTimeToLive);
            String str7 = this.mExpiredEventName;
            if (str7 != null) {
                bundle.putString(C3839a.C3840a.f22659k, str7);
            }
            Bundle bundle4 = this.mExpiredEventParams;
            if (bundle4 != null) {
                bundle.putBundle(C3839a.C3840a.f22660l, bundle4);
            }
            bundle.putLong(C3839a.C3840a.f22661m, this.mCreationTimestamp);
            bundle.putBoolean(C3839a.C3840a.f22662n, this.mActive);
            bundle.putLong(C3839a.C3840a.f22663o, this.mTriggeredTimestamp);
            return bundle;
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: com.google.android.gms.measurement.AppMeasurement$a */
    /* loaded from: classes.dex */
    public static final class C3833a extends C4012gb {
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: a */
        public static final String f22638a = "_ae";
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: b */
        public static final String f22639b = "_ar";

        private C3833a() {
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: com.google.android.gms.measurement.AppMeasurement$b */
    /* loaded from: classes.dex */
    public interface AbstractC3834b extends AbstractC4013gc {
        @Override // com.google.android.gms.measurement.internal.AbstractC4013gc
        @ShowFirstParty
        @KeepForSdk
        @WorkerThread
        /* renamed from: a */
        void mo18790a(String str, String str2, Bundle bundle, long j);
    }

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: com.google.android.gms.measurement.AppMeasurement$c */
    /* loaded from: classes.dex */
    public interface AbstractC3835c extends AbstractC4017gg {
        @Override // com.google.android.gms.measurement.internal.AbstractC4017gg
        @ShowFirstParty
        @KeepForSdk
        @WorkerThread
        /* renamed from: a */
        void mo16818a(String str, String str2, Bundle bundle, long j);
    }

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: com.google.android.gms.measurement.AppMeasurement$d */
    /* loaded from: classes.dex */
    public static final class C3836d extends C4011ga {
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: a */
        public static final String f22640a = "fatal";
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: b */
        public static final String f22641b = "timestamp";
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: c */
        public static final String f22642c = "type";

        private C3836d() {
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: com.google.android.gms.measurement.AppMeasurement$e */
    /* loaded from: classes.dex */
    public static final class C3837e extends C4014gd {
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: a */
        public static final String f22643a = "_ln";

        private C3837e() {
        }
    }

    @Keep
    @Deprecated
    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    @ShowFirstParty
    @KeepForSdk
    public static AppMeasurement getInstance(Context context) {
        return m19179a(context, (String) null, (String) null);
    }

    @VisibleForTesting
    /* renamed from: a */
    private static AppMeasurement m19179a(Context context, String str, String str2) {
        if (f22634d == null) {
            synchronized (AppMeasurement.class) {
                if (f22634d == null) {
                    AbstractC4041hd b = m19172b(context, null);
                    if (b != null) {
                        f22634d = new AppMeasurement(b);
                    } else {
                        f22634d = new AppMeasurement(C3985fb.m18922a(context, null, null, null));
                    }
                }
            }
        }
        return f22634d;
    }

    /* renamed from: a */
    public static AppMeasurement m19180a(Context context, Bundle bundle) {
        if (f22634d == null) {
            synchronized (AppMeasurement.class) {
                if (f22634d == null) {
                    AbstractC4041hd b = m19172b(context, bundle);
                    if (b != null) {
                        f22634d = new AppMeasurement(b);
                    } else {
                        f22634d = new AppMeasurement(C3985fb.m18922a(context, null, null, bundle));
                    }
                }
            }
        }
        return f22634d;
    }

    /* renamed from: b */
    private static AbstractC4041hd m19172b(Context context, Bundle bundle) {
        try {
            try {
                return (AbstractC4041hd) Class.forName("com.google.firebase.analytics.FirebaseAnalytics").getDeclaredMethod("getScionFrontendApiImplementation", Context.class, Bundle.class).invoke(null, context, bundle);
            } catch (Exception unused) {
                return null;
            }
        } catch (ClassNotFoundException unused2) {
            return null;
        }
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: a */
    public void m19174a(boolean z) {
        if (this.f22637g) {
            this.f22636f.mo16863a(z);
        } else {
            this.f22635e.m18906h().m18753a(z);
        }
    }

    /* renamed from: b */
    public final void m19170b(boolean z) {
        if (this.f22637g) {
            this.f22636f.mo16858b(z);
        } else {
            this.f22635e.m18906h().m18742b(z);
        }
    }

    private AppMeasurement(C3985fb fbVar) {
        C3156aa.m21635a(fbVar);
        this.f22635e = fbVar;
        this.f22636f = null;
        this.f22637g = false;
    }

    private AppMeasurement(AbstractC4041hd hdVar) {
        C3156aa.m21635a(hdVar);
        this.f22636f = hdVar;
        this.f22635e = null;
        this.f22637g = true;
    }

    @ShowFirstParty
    @Keep
    public void logEventInternal(String str, String str2, Bundle bundle) {
        if (this.f22637g) {
            this.f22636f.mo16867a(str, str2, bundle);
        } else {
            this.f22635e.m18906h().m18763a(str, str2, bundle);
        }
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: a */
    public void m19176a(String str, String str2, Bundle bundle, long j) {
        if (this.f22637g) {
            this.f22636f.mo16866a(str, str2, bundle, j);
        } else {
            this.f22635e.m18906h().m18761a(str, str2, bundle, true, false, j);
        }
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: a */
    public void m19175a(String str, String str2, Object obj) {
        C3156aa.m21633a(str);
        if (this.f22637g) {
            this.f22636f.mo16865a(str, str2, obj);
        } else {
            this.f22635e.m18906h().m18759a(str, str2, obj, true);
        }
    }

    @ShowFirstParty
    @KeepForSdk
    @WorkerThread
    /* renamed from: c */
    public Map<String, Object> m19168c(boolean z) {
        if (this.f22637g) {
            return this.f22636f.mo16864a((String) null, (String) null, z);
        }
        List<zzkj> c = this.f22635e.m18906h().m18738c(z);
        ArrayMap aVar = new ArrayMap(c.size());
        for (zzkj zzkjVar : c) {
            aVar.put(zzkjVar.f23538a, zzkjVar.m18239a());
        }
        return aVar;
    }

    @ShowFirstParty
    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    public void m19178a(AbstractC3834b bVar) {
        if (this.f22637g) {
            this.f22636f.mo16871a(bVar);
        } else {
            this.f22635e.m18906h().m18773a(bVar);
        }
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: a */
    public void m19177a(AbstractC3835c cVar) {
        if (this.f22637g) {
            this.f22636f.mo16870a(cVar);
        } else {
            this.f22635e.m18906h().m18772a(cVar);
        }
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: b */
    public void m19171b(AbstractC3835c cVar) {
        if (this.f22637g) {
            this.f22636f.mo16861b(cVar);
        } else {
            this.f22635e.m18906h().m18749b(cVar);
        }
    }

    @Nullable
    @Keep
    public String getCurrentScreenName() {
        if (this.f22637g) {
            return this.f22636f.mo16874a();
        }
        return this.f22635e.m18906h().m18780J();
    }

    @Nullable
    @Keep
    public String getCurrentScreenClass() {
        if (this.f22637g) {
            return this.f22636f.mo16862b();
        }
        return this.f22635e.m18906h().m18779K();
    }

    @Nullable
    @Keep
    public String getAppInstanceId() {
        if (this.f22637g) {
            return this.f22636f.mo16857c();
        }
        return this.f22635e.m18906h().m18782H();
    }

    @Nullable
    @Keep
    public String getGmpAppId() {
        if (this.f22637g) {
            return this.f22636f.mo16855d();
        }
        return this.f22635e.m18906h().m18778L();
    }

    @Keep
    public long generateEventId() {
        if (this.f22637g) {
            return this.f22636f.mo16854e();
        }
        return this.f22635e.m18905i().m18463c();
    }

    @Keep
    public void beginAdUnitExposure(@NonNull @Size(min = 1) String str) {
        if (this.f22637g) {
            this.f22636f.mo16869a(str);
        } else {
            this.f22635e.m18893z().m18266a(str, this.f22635e.mo18249l().mo21030b());
        }
    }

    @Keep
    public void endAdUnitExposure(@NonNull @Size(min = 1) String str) {
        if (this.f22637g) {
            this.f22636f.mo16860b(str);
        } else {
            this.f22635e.m18893z().m18261b(str, this.f22635e.mo18249l().mo21030b());
        }
    }

    @ShowFirstParty
    @Keep
    @KeepForSdk
    public void setConditionalUserProperty(@NonNull ConditionalUserProperty conditionalUserProperty) {
        C3156aa.m21635a(conditionalUserProperty);
        if (this.f22637g) {
            this.f22636f.mo16872a(conditionalUserProperty.m19165a());
        } else {
            this.f22635e.m18906h().m18775a(conditionalUserProperty.m19165a());
        }
    }

    @VisibleForTesting
    @Keep
    protected void setConditionalUserPropertyAs(@NonNull ConditionalUserProperty conditionalUserProperty) {
        C3156aa.m21635a(conditionalUserProperty);
        if (!this.f22637g) {
            this.f22635e.m18906h().m18751b(conditionalUserProperty.m19165a());
            return;
        }
        throw new IllegalStateException("Unexpected call on client side");
    }

    @ShowFirstParty
    @Keep
    @KeepForSdk
    public void clearConditionalUserProperty(@NonNull @Size(max = 24, min = 1) String str, @Nullable String str2, @Nullable Bundle bundle) {
        if (this.f22637g) {
            this.f22636f.mo16859b(str, str2, bundle);
        } else {
            this.f22635e.m18906h().m18739c(str, str2, bundle);
        }
    }

    @VisibleForTesting
    @Keep
    protected void clearConditionalUserPropertyAs(@NonNull @Size(min = 1) String str, @NonNull @Size(max = 24, min = 1) String str2, @Nullable String str3, @Nullable Bundle bundle) {
        if (!this.f22637g) {
            this.f22635e.m18906h().m18756a(str, str2, str3, bundle);
            return;
        }
        throw new IllegalStateException("Unexpected call on client side");
    }

    @VisibleForTesting
    @Keep
    @WorkerThread
    protected Map<String, Object> getUserProperties(@Nullable String str, @Nullable @Size(max = 24, min = 1) String str2, boolean z) {
        if (this.f22637g) {
            return this.f22636f.mo16864a(str, str2, z);
        }
        return this.f22635e.m18906h().m18754a(str, str2, z);
    }

    @VisibleForTesting
    @Keep
    @WorkerThread
    protected Map<String, Object> getUserPropertiesAs(@NonNull @Size(min = 1) String str, @Nullable String str2, @Nullable @Size(max = 23, min = 1) String str3, boolean z) {
        if (!this.f22637g) {
            return this.f22635e.m18906h().m18755a(str, str2, str3, z);
        }
        throw new IllegalStateException("Unexpected call on client side");
    }

    @Keep
    @ShowFirstParty
    @KeepForSdk
    @WorkerThread
    public List<ConditionalUserProperty> getConditionalUserProperties(@Nullable String str, @Nullable @Size(max = 23, min = 1) String str2) {
        List<Bundle> list;
        if (this.f22637g) {
            list = this.f22636f.mo16868a(str, str2);
        } else {
            list = this.f22635e.m18906h().m18767a(str, str2);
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
        if (!this.f22637g) {
            ArrayList<Bundle> a = this.f22635e.m18906h().m18757a(str, str2, str3);
            int i = 0;
            ArrayList arrayList = new ArrayList(a == null ? 0 : a.size());
            ArrayList<Bundle> arrayList2 = a;
            int size = arrayList2.size();
            while (i < size) {
                Bundle bundle = arrayList2.get(i);
                i++;
                arrayList.add(new ConditionalUserProperty(bundle));
            }
            return arrayList;
        }
        throw new IllegalStateException("Unexpected call on client side");
    }

    @Keep
    @ShowFirstParty
    @KeepForSdk
    @WorkerThread
    public int getMaxUserProperties(@NonNull @Size(min = 1) String str) {
        if (this.f22637g) {
            return this.f22636f.mo16856c(str);
        }
        this.f22635e.m18906h();
        C3156aa.m21633a(str);
        return 25;
    }

    @KeepForSdk
    /* renamed from: a */
    public Boolean m19181a() {
        if (this.f22637g) {
            return (Boolean) this.f22636f.mo16873a(4);
        }
        return this.f22635e.m18906h().m18787C();
    }

    @KeepForSdk
    /* renamed from: b */
    public String m19173b() {
        if (this.f22637g) {
            return (String) this.f22636f.mo16873a(0);
        }
        return this.f22635e.m18906h().m18786D();
    }

    @KeepForSdk
    /* renamed from: c */
    public Long m19169c() {
        if (this.f22637g) {
            return (Long) this.f22636f.mo16873a(1);
        }
        return this.f22635e.m18906h().m18785E();
    }

    @KeepForSdk
    /* renamed from: d */
    public Integer m19167d() {
        if (this.f22637g) {
            return (Integer) this.f22636f.mo16873a(3);
        }
        return this.f22635e.m18906h().m18784F();
    }

    @KeepForSdk
    /* renamed from: e */
    public Double m19166e() {
        if (this.f22637g) {
            return (Double) this.f22636f.mo16873a(2);
        }
        return this.f22635e.m18906h().m18783G();
    }
}
