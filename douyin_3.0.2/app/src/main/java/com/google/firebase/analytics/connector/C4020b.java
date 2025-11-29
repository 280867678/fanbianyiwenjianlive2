package com.google.firebase.analytics.connector;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.C4032b;
import com.google.firebase.C4034c;
import com.google.firebase.analytics.connector.AbstractC4016a;
import com.google.firebase.analytics.connector.internal.AbstractC4025a;
import com.google.firebase.analytics.connector.internal.C4027c;
import com.google.firebase.analytics.connector.internal.C4028d;
import com.google.firebase.analytics.connector.internal.C4029e;
import com.google.firebase.p211a.AbstractC4010d;
import com.google.firebase.p211a.C4007a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* renamed from: com.google.firebase.analytics.connector.b */
/* loaded from: classes.dex */
public class C4020b implements AbstractC4016a {

    /* renamed from: b */
    private static volatile AbstractC4016a f22957b;
    @VisibleForTesting

    /* renamed from: a */
    final Map<String, AbstractC4025a> f22958a = new ConcurrentHashMap();
    @VisibleForTesting

    /* renamed from: c */
    private final AppMeasurement f22959c;

    private C4020b(AppMeasurement appMeasurement) {
        C2793aa.m19050a(appMeasurement);
        this.f22959c = appMeasurement;
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    @KeepForSdk
    /* renamed from: a */
    public static AbstractC4016a m14262a(C4034c cVar, Context context, AbstractC4010d dVar) {
        C2793aa.m19050a(cVar);
        C2793aa.m19050a(context);
        C2793aa.m19050a(dVar);
        C2793aa.m19050a(context.getApplicationContext());
        if (f22957b == null) {
            synchronized (C4020b.class) {
                if (f22957b == null) {
                    Bundle bundle = new Bundle(1);
                    if (cVar.m14207g()) {
                        dVar.mo14124a(C4032b.class, ExecutorC4024e.f22963a, C4023d.f22962a);
                        bundle.putBoolean("dataCollectionDefaultEnabled", cVar.m14208f());
                    }
                    f22957b = new C4020b(AppMeasurement.m16595a(context, bundle));
                }
            }
        }
        return f22957b;
    }

    @KeepForSdk
    /* renamed from: a */
    public static AbstractC4016a m14267a() {
        return m14263a(C4034c.m14210d());
    }

    @KeepForSdk
    /* renamed from: a */
    public static AbstractC4016a m14263a(C4034c cVar) {
        return (AbstractC4016a) cVar.m14223a(AbstractC4016a.class);
    }

    @Override // com.google.firebase.analytics.connector.AbstractC4016a
    @KeepForSdk
    /* renamed from: a */
    public void mo14258a(@NonNull String str, @NonNull String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (C4028d.m14247a(str) && C4028d.m14246a(str2, bundle) && C4028d.m14244a(str, str2, bundle)) {
            this.f22959c.logEventInternal(str, str2, bundle);
        }
    }

    @Override // com.google.firebase.analytics.connector.AbstractC4016a
    @KeepForSdk
    /* renamed from: a */
    public void mo14257a(@NonNull String str, @NonNull String str2, Object obj) {
        if (C4028d.m14247a(str) && C4028d.m14245a(str, str2)) {
            this.f22959c.m16590a(str, str2, obj);
        }
    }

    @Override // com.google.firebase.analytics.connector.AbstractC4016a
    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    public Map<String, Object> mo14256a(boolean z) {
        return this.f22959c.m16583c(z);
    }

    @Override // com.google.firebase.analytics.connector.AbstractC4016a
    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    public AbstractC4016a.AbstractC4017a mo14260a(@NonNull final String str, AbstractC4016a.AbstractC4018b bVar) {
        AbstractC4025a aVar;
        C2793aa.m19050a(bVar);
        if (!C4028d.m14247a(str) || m14255b(str)) {
            return null;
        }
        AppMeasurement appMeasurement = this.f22959c;
        if ("fiam".equals(str)) {
            aVar = new C4027c(appMeasurement, bVar);
        } else {
            aVar = "crash".equals(str) ? new C4029e(appMeasurement, bVar) : null;
        }
        if (aVar == null) {
            return null;
        }
        this.f22958a.put(str, aVar);
        return new AbstractC4016a.AbstractC4017a() { // from class: com.google.firebase.analytics.connector.b.1
            @Override // com.google.firebase.analytics.connector.AbstractC4016a.AbstractC4017a
            /* renamed from: a */
            public void mo14253a() {
                if (C4020b.this.m14255b(str)) {
                    AbstractC4016a.AbstractC4018b a = C4020b.this.f22958a.get(str).mo14237a();
                    if (a != null) {
                        a.m14268a(0, null);
                    }
                    C4020b.this.f22958a.remove(str);
                }
            }

            @Override // com.google.firebase.analytics.connector.AbstractC4016a.AbstractC4017a
            @KeepForSdk
            /* renamed from: a */
            public void mo14252a(Set<String> set) {
                if (C4020b.this.m14255b(str) && str.equals("fiam") && set != null && !set.isEmpty()) {
                    C4020b.this.f22958a.get(str).mo14235a(set);
                }
            }

            @Override // com.google.firebase.analytics.connector.AbstractC4016a.AbstractC4017a
            @KeepForSdk
            /* renamed from: b */
            public void mo14251b() {
                if (C4020b.this.m14255b(str) && str.equals("fiam")) {
                    C4020b.this.f22958a.get(str).mo14234b();
                }
            }
        };
    }

    @Override // com.google.firebase.analytics.connector.AbstractC4016a
    @KeepForSdk
    /* renamed from: a */
    public void mo14265a(@NonNull AbstractC4016a.C4019c cVar) {
        if (C4028d.m14248a(cVar)) {
            this.f22959c.setConditionalUserProperty(C4028d.m14243b(cVar));
        }
    }

    @Override // com.google.firebase.analytics.connector.AbstractC4016a
    @KeepForSdk
    /* renamed from: b */
    public void mo14254b(@NonNull @Size(max = 24, min = 1) String str, @Nullable String str2, @Nullable Bundle bundle) {
        if (str2 == null || C4028d.m14246a(str2, bundle)) {
            this.f22959c.clearConditionalUserProperty(str, str2, bundle);
        }
    }

    @Override // com.google.firebase.analytics.connector.AbstractC4016a
    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    public List<AbstractC4016a.C4019c> mo14259a(@NonNull String str, @Nullable @Size(max = 23, min = 1) String str2) {
        ArrayList arrayList = new ArrayList();
        for (AppMeasurement.ConditionalUserProperty conditionalUserProperty : this.f22959c.getConditionalUserProperties(str, str2)) {
            arrayList.add(C4028d.m14249a(conditionalUserProperty));
        }
        return arrayList;
    }

    @Override // com.google.firebase.analytics.connector.AbstractC4016a
    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    public int mo14261a(@NonNull @Size(min = 1) String str) {
        return this.f22959c.getMaxUserProperties(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final boolean m14255b(@NonNull String str) {
        return !str.isEmpty() && this.f22958a.containsKey(str) && this.f22958a.get(str) != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static final /* synthetic */ void m14266a(C4007a aVar) {
        boolean z = ((C4032b) aVar.m14306b()).f22980a;
        synchronized (C4020b.class) {
            ((C4020b) f22957b).f22959c.m16585b(z);
        }
    }
}
