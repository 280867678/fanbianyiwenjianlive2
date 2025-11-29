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
import com.alipay.sdk.app.p107a.C1442b;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.measurement.internal.AbstractC3650gc;
import com.google.android.gms.measurement.internal.AbstractC3654gg;
import com.google.android.gms.measurement.internal.AbstractC3678hd;
import com.google.android.gms.measurement.internal.C3622fb;
import com.google.android.gms.measurement.internal.C3645fy;
import com.google.android.gms.measurement.internal.C3648ga;
import com.google.android.gms.measurement.internal.C3649gb;
import com.google.android.gms.measurement.internal.C3651gd;
import com.google.android.gms.measurement.internal.C3685hk;
import com.google.android.gms.measurement.internal.zzkj;
import com.google.android.gms.measurement.p199a.C3476a;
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
    public static final String f20605a = "crash";
    @ShowFirstParty
    @KeepForSdk

    /* renamed from: b */
    public static final String f20606b = "fcm";
    @ShowFirstParty
    @KeepForSdk

    /* renamed from: c */
    public static final String f20607c = "fiam";

    /* renamed from: d */
    private static volatile AppMeasurement f20608d;

    /* renamed from: e */
    private final C3622fb f20609e;

    /* renamed from: f */
    private final AbstractC3678hd f20610f;

    /* renamed from: g */
    private final boolean f20611g;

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
            C2793aa.m19050a(conditionalUserProperty);
            this.mAppId = conditionalUserProperty.mAppId;
            this.mOrigin = conditionalUserProperty.mOrigin;
            this.mCreationTimestamp = conditionalUserProperty.mCreationTimestamp;
            this.mName = conditionalUserProperty.mName;
            Object obj = conditionalUserProperty.mValue;
            if (obj != null) {
                this.mValue = C3685hk.m16135a(obj);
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
            C2793aa.m19050a(bundle);
            this.mAppId = (String) C3645fy.m16214a(bundle, C1442b.f9734at, String.class, null);
            this.mOrigin = (String) C3645fy.m16214a(bundle, "origin", String.class, null);
            this.mName = (String) C3645fy.m16214a(bundle, "name", String.class, null);
            this.mValue = C3645fy.m16214a(bundle, "value", Object.class, null);
            this.mTriggerEventName = (String) C3645fy.m16214a(bundle, C3476a.C3477a.f20626d, String.class, null);
            this.mTriggerTimeout = ((Long) C3645fy.m16214a(bundle, C3476a.C3477a.f20627e, Long.class, 0L)).longValue();
            this.mTimedOutEventName = (String) C3645fy.m16214a(bundle, C3476a.C3477a.f20628f, String.class, null);
            this.mTimedOutEventParams = (Bundle) C3645fy.m16214a(bundle, C3476a.C3477a.f20629g, Bundle.class, null);
            this.mTriggeredEventName = (String) C3645fy.m16214a(bundle, C3476a.C3477a.f20630h, String.class, null);
            this.mTriggeredEventParams = (Bundle) C3645fy.m16214a(bundle, C3476a.C3477a.f20631i, Bundle.class, null);
            this.mTimeToLive = ((Long) C3645fy.m16214a(bundle, C3476a.C3477a.f20632j, Long.class, 0L)).longValue();
            this.mExpiredEventName = (String) C3645fy.m16214a(bundle, C3476a.C3477a.f20633k, String.class, null);
            this.mExpiredEventParams = (Bundle) C3645fy.m16214a(bundle, C3476a.C3477a.f20634l, Bundle.class, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final Bundle m16580a() {
            Bundle bundle = new Bundle();
            String str = this.mAppId;
            if (str != null) {
                bundle.putString(C1442b.f9734at, str);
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
                C3645fy.m16215a(bundle, obj);
            }
            String str4 = this.mTriggerEventName;
            if (str4 != null) {
                bundle.putString(C3476a.C3477a.f20626d, str4);
            }
            bundle.putLong(C3476a.C3477a.f20627e, this.mTriggerTimeout);
            String str5 = this.mTimedOutEventName;
            if (str5 != null) {
                bundle.putString(C3476a.C3477a.f20628f, str5);
            }
            Bundle bundle2 = this.mTimedOutEventParams;
            if (bundle2 != null) {
                bundle.putBundle(C3476a.C3477a.f20629g, bundle2);
            }
            String str6 = this.mTriggeredEventName;
            if (str6 != null) {
                bundle.putString(C3476a.C3477a.f20630h, str6);
            }
            Bundle bundle3 = this.mTriggeredEventParams;
            if (bundle3 != null) {
                bundle.putBundle(C3476a.C3477a.f20631i, bundle3);
            }
            bundle.putLong(C3476a.C3477a.f20632j, this.mTimeToLive);
            String str7 = this.mExpiredEventName;
            if (str7 != null) {
                bundle.putString(C3476a.C3477a.f20633k, str7);
            }
            Bundle bundle4 = this.mExpiredEventParams;
            if (bundle4 != null) {
                bundle.putBundle(C3476a.C3477a.f20634l, bundle4);
            }
            bundle.putLong(C3476a.C3477a.f20635m, this.mCreationTimestamp);
            bundle.putBoolean(C3476a.C3477a.f20636n, this.mActive);
            bundle.putLong(C3476a.C3477a.f20637o, this.mTriggeredTimestamp);
            return bundle;
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: com.google.android.gms.measurement.AppMeasurement$a */
    /* loaded from: classes.dex */
    public static final class C3470a extends C3649gb {
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: a */
        public static final String f20612a = "_ae";
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: b */
        public static final String f20613b = "_ar";

        private C3470a() {
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: com.google.android.gms.measurement.AppMeasurement$b */
    /* loaded from: classes.dex */
    public interface AbstractC3471b extends AbstractC3650gc {
        @Override // com.google.android.gms.measurement.internal.AbstractC3650gc
        @ShowFirstParty
        @KeepForSdk
        @WorkerThread
        /* renamed from: a */
        void mo16205a(String str, String str2, Bundle bundle, long j);
    }

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: com.google.android.gms.measurement.AppMeasurement$c */
    /* loaded from: classes.dex */
    public interface AbstractC3472c extends AbstractC3654gg {
        @Override // com.google.android.gms.measurement.internal.AbstractC3654gg
        @ShowFirstParty
        @KeepForSdk
        @WorkerThread
        /* renamed from: a */
        void mo14233a(String str, String str2, Bundle bundle, long j);
    }

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: com.google.android.gms.measurement.AppMeasurement$d */
    /* loaded from: classes.dex */
    public static final class C3473d extends C3648ga {
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: a */
        public static final String f20614a = "fatal";
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: b */
        public static final String f20615b = "timestamp";
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: c */
        public static final String f20616c = "type";

        private C3473d() {
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: com.google.android.gms.measurement.AppMeasurement$e */
    /* loaded from: classes.dex */
    public static final class C3474e extends C3651gd {
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: a */
        public static final String f20617a = "_ln";

        private C3474e() {
        }
    }

    @Keep
    @Deprecated
    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    @ShowFirstParty
    @KeepForSdk
    public static AppMeasurement getInstance(Context context) {
        return m16594a(context, (String) null, (String) null);
    }

    @VisibleForTesting
    /* renamed from: a */
    private static AppMeasurement m16594a(Context context, String str, String str2) {
        if (f20608d == null) {
            synchronized (AppMeasurement.class) {
                if (f20608d == null) {
                    AbstractC3678hd b = m16587b(context, null);
                    if (b != null) {
                        f20608d = new AppMeasurement(b);
                    } else {
                        f20608d = new AppMeasurement(C3622fb.m16337a(context, null, null, null));
                    }
                }
            }
        }
        return f20608d;
    }

    /* renamed from: a */
    public static AppMeasurement m16595a(Context context, Bundle bundle) {
        if (f20608d == null) {
            synchronized (AppMeasurement.class) {
                if (f20608d == null) {
                    AbstractC3678hd b = m16587b(context, bundle);
                    if (b != null) {
                        f20608d = new AppMeasurement(b);
                    } else {
                        f20608d = new AppMeasurement(C3622fb.m16337a(context, null, null, bundle));
                    }
                }
            }
        }
        return f20608d;
    }

    /* renamed from: b */
    private static AbstractC3678hd m16587b(Context context, Bundle bundle) {
        try {
            try {
                return (AbstractC3678hd) Class.forName("com.google.firebase.analytics.FirebaseAnalytics").getDeclaredMethod("getScionFrontendApiImplementation", Context.class, Bundle.class).invoke(null, context, bundle);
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
    public void m16589a(boolean z) {
        if (this.f20611g) {
            this.f20610f.mo14278a(z);
        } else {
            this.f20609e.m16321h().m16168a(z);
        }
    }

    /* renamed from: b */
    public final void m16585b(boolean z) {
        if (this.f20611g) {
            this.f20610f.mo14273b(z);
        } else {
            this.f20609e.m16321h().m16157b(z);
        }
    }

    private AppMeasurement(C3622fb fbVar) {
        C2793aa.m19050a(fbVar);
        this.f20609e = fbVar;
        this.f20610f = null;
        this.f20611g = false;
    }

    private AppMeasurement(AbstractC3678hd hdVar) {
        C2793aa.m19050a(hdVar);
        this.f20610f = hdVar;
        this.f20609e = null;
        this.f20611g = true;
    }

    @ShowFirstParty
    @Keep
    public void logEventInternal(String str, String str2, Bundle bundle) {
        if (this.f20611g) {
            this.f20610f.mo14282a(str, str2, bundle);
        } else {
            this.f20609e.m16321h().m16178a(str, str2, bundle);
        }
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: a */
    public void m16591a(String str, String str2, Bundle bundle, long j) {
        if (this.f20611g) {
            this.f20610f.mo14281a(str, str2, bundle, j);
        } else {
            this.f20609e.m16321h().m16176a(str, str2, bundle, true, false, j);
        }
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: a */
    public void m16590a(String str, String str2, Object obj) {
        C2793aa.m19048a(str);
        if (this.f20611g) {
            this.f20610f.mo14280a(str, str2, obj);
        } else {
            this.f20609e.m16321h().m16174a(str, str2, obj, true);
        }
    }

    @ShowFirstParty
    @KeepForSdk
    @WorkerThread
    /* renamed from: c */
    public Map<String, Object> m16583c(boolean z) {
        if (this.f20611g) {
            return this.f20610f.mo14279a((String) null, (String) null, z);
        }
        List<zzkj> c = this.f20609e.m16321h().m16153c(z);
        ArrayMap aVar = new ArrayMap(c.size());
        for (zzkj zzkjVar : c) {
            aVar.put(zzkjVar.f21512a, zzkjVar.m15654a());
        }
        return aVar;
    }

    @ShowFirstParty
    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    public void m16593a(AbstractC3471b bVar) {
        if (this.f20611g) {
            this.f20610f.mo14286a(bVar);
        } else {
            this.f20609e.m16321h().m16188a(bVar);
        }
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: a */
    public void m16592a(AbstractC3472c cVar) {
        if (this.f20611g) {
            this.f20610f.mo14285a(cVar);
        } else {
            this.f20609e.m16321h().m16187a(cVar);
        }
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: b */
    public void m16586b(AbstractC3472c cVar) {
        if (this.f20611g) {
            this.f20610f.mo14276b(cVar);
        } else {
            this.f20609e.m16321h().m16164b(cVar);
        }
    }

    @Nullable
    @Keep
    public String getCurrentScreenName() {
        if (this.f20611g) {
            return this.f20610f.mo14289a();
        }
        return this.f20609e.m16321h().m16195J();
    }

    @Nullable
    @Keep
    public String getCurrentScreenClass() {
        if (this.f20611g) {
            return this.f20610f.mo14277b();
        }
        return this.f20609e.m16321h().m16194K();
    }

    @Nullable
    @Keep
    public String getAppInstanceId() {
        if (this.f20611g) {
            return this.f20610f.mo14272c();
        }
        return this.f20609e.m16321h().m16197H();
    }

    @Nullable
    @Keep
    public String getGmpAppId() {
        if (this.f20611g) {
            return this.f20610f.mo14270d();
        }
        return this.f20609e.m16321h().m16193L();
    }

    @Keep
    public long generateEventId() {
        if (this.f20611g) {
            return this.f20610f.mo14269e();
        }
        return this.f20609e.m16320i().m15878c();
    }

    @Keep
    public void beginAdUnitExposure(@NonNull @Size(min = 1) String str) {
        if (this.f20611g) {
            this.f20610f.mo14284a(str);
        } else {
            this.f20609e.m16308z().m15680a(str, this.f20609e.mo15663l().mo18445b());
        }
    }

    @Keep
    public void endAdUnitExposure(@NonNull @Size(min = 1) String str) {
        if (this.f20611g) {
            this.f20610f.mo14275b(str);
        } else {
            this.f20609e.m16308z().m15675b(str, this.f20609e.mo15663l().mo18445b());
        }
    }

    @ShowFirstParty
    @Keep
    @KeepForSdk
    public void setConditionalUserProperty(@NonNull ConditionalUserProperty conditionalUserProperty) {
        C2793aa.m19050a(conditionalUserProperty);
        if (this.f20611g) {
            this.f20610f.mo14287a(conditionalUserProperty.m16580a());
        } else {
            this.f20609e.m16321h().m16190a(conditionalUserProperty.m16580a());
        }
    }

    @VisibleForTesting
    @Keep
    protected void setConditionalUserPropertyAs(@NonNull ConditionalUserProperty conditionalUserProperty) {
        C2793aa.m19050a(conditionalUserProperty);
        if (!this.f20611g) {
            this.f20609e.m16321h().m16166b(conditionalUserProperty.m16580a());
            return;
        }
        throw new IllegalStateException("Unexpected call on client side");
    }

    @ShowFirstParty
    @Keep
    @KeepForSdk
    public void clearConditionalUserProperty(@NonNull @Size(max = 24, min = 1) String str, @Nullable String str2, @Nullable Bundle bundle) {
        if (this.f20611g) {
            this.f20610f.mo14274b(str, str2, bundle);
        } else {
            this.f20609e.m16321h().m16154c(str, str2, bundle);
        }
    }

    @VisibleForTesting
    @Keep
    protected void clearConditionalUserPropertyAs(@NonNull @Size(min = 1) String str, @NonNull @Size(max = 24, min = 1) String str2, @Nullable String str3, @Nullable Bundle bundle) {
        if (!this.f20611g) {
            this.f20609e.m16321h().m16171a(str, str2, str3, bundle);
            return;
        }
        throw new IllegalStateException("Unexpected call on client side");
    }

    @VisibleForTesting
    @Keep
    @WorkerThread
    protected Map<String, Object> getUserProperties(@Nullable String str, @Nullable @Size(max = 24, min = 1) String str2, boolean z) {
        if (this.f20611g) {
            return this.f20610f.mo14279a(str, str2, z);
        }
        return this.f20609e.m16321h().m16169a(str, str2, z);
    }

    @VisibleForTesting
    @Keep
    @WorkerThread
    protected Map<String, Object> getUserPropertiesAs(@NonNull @Size(min = 1) String str, @Nullable String str2, @Nullable @Size(max = 23, min = 1) String str3, boolean z) {
        if (!this.f20611g) {
            return this.f20609e.m16321h().m16170a(str, str2, str3, z);
        }
        throw new IllegalStateException("Unexpected call on client side");
    }

    @Keep
    @ShowFirstParty
    @KeepForSdk
    @WorkerThread
    public List<ConditionalUserProperty> getConditionalUserProperties(@Nullable String str, @Nullable @Size(max = 23, min = 1) String str2) {
        List<Bundle> list;
        if (this.f20611g) {
            list = this.f20610f.mo14283a(str, str2);
        } else {
            list = this.f20609e.m16321h().m16182a(str, str2);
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
        if (!this.f20611g) {
            ArrayList<Bundle> a = this.f20609e.m16321h().m16172a(str, str2, str3);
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
        if (this.f20611g) {
            return this.f20610f.mo14271c(str);
        }
        this.f20609e.m16321h();
        C2793aa.m19048a(str);
        return 25;
    }

    @KeepForSdk
    /* renamed from: a */
    public Boolean m16596a() {
        if (this.f20611g) {
            return (Boolean) this.f20610f.mo14288a(4);
        }
        return this.f20609e.m16321h().m16202C();
    }

    @KeepForSdk
    /* renamed from: b */
    public String m16588b() {
        if (this.f20611g) {
            return (String) this.f20610f.mo14288a(0);
        }
        return this.f20609e.m16321h().m16201D();
    }

    @KeepForSdk
    /* renamed from: c */
    public Long m16584c() {
        if (this.f20611g) {
            return (Long) this.f20610f.mo14288a(1);
        }
        return this.f20609e.m16321h().m16200E();
    }

    @KeepForSdk
    /* renamed from: d */
    public Integer m16582d() {
        if (this.f20611g) {
            return (Integer) this.f20610f.mo14288a(3);
        }
        return this.f20609e.m16321h().m16199F();
    }

    @KeepForSdk
    /* renamed from: e */
    public Double m16581e() {
        if (this.f20611g) {
            return (Double) this.f20610f.mo14288a(2);
        }
        return this.f20609e.m16321h().m16198G();
    }
}
