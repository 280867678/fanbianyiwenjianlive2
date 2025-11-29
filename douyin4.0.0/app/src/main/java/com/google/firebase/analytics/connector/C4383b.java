package com.google.firebase.analytics.connector;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.C4395b;
import com.google.firebase.C4397c;
import com.google.firebase.analytics.connector.AbstractC4379a;
import com.google.firebase.analytics.connector.internal.AbstractC4388a;
import com.google.firebase.analytics.connector.internal.C4390c;
import com.google.firebase.analytics.connector.internal.C4391d;
import com.google.firebase.analytics.connector.internal.C4392e;
import com.google.firebase.p231a.AbstractC4373d;
import com.google.firebase.p231a.C4370a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* renamed from: com.google.firebase.analytics.connector.b */
/* loaded from: classes2.dex */
public class C4383b implements AbstractC4379a {

    /* renamed from: b */
    private static volatile AbstractC4379a f24983b;
    @VisibleForTesting

    /* renamed from: a */
    final Map<String, AbstractC4388a> f24984a = new ConcurrentHashMap();
    @VisibleForTesting

    /* renamed from: c */
    private final AppMeasurement f24985c;

    private C4383b(AppMeasurement appMeasurement) {
        C3156aa.m21635a(appMeasurement);
        this.f24985c = appMeasurement;
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    @KeepForSdk
    /* renamed from: a */
    public static AbstractC4379a m16847a(C4397c cVar, Context context, AbstractC4373d dVar) {
        C3156aa.m21635a(cVar);
        C3156aa.m21635a(context);
        C3156aa.m21635a(dVar);
        C3156aa.m21635a(context.getApplicationContext());
        if (f24983b == null) {
            synchronized (C4383b.class) {
                if (f24983b == null) {
                    Bundle bundle = new Bundle(1);
                    if (cVar.m16792g()) {
                        dVar.mo16709a(C4395b.class, ExecutorC4387e.f24989a, C4386d.f24988a);
                        bundle.putBoolean("dataCollectionDefaultEnabled", cVar.m16793f());
                    }
                    f24983b = new C4383b(AppMeasurement.m19180a(context, bundle));
                }
            }
        }
        return f24983b;
    }

    @KeepForSdk
    /* renamed from: a */
    public static AbstractC4379a m16852a() {
        return m16848a(C4397c.m16795d());
    }

    @KeepForSdk
    /* renamed from: a */
    public static AbstractC4379a m16848a(C4397c cVar) {
        return (AbstractC4379a) cVar.m16808a(AbstractC4379a.class);
    }

    @Override // com.google.firebase.analytics.connector.AbstractC4379a
    @KeepForSdk
    /* renamed from: a */
    public void mo16843a(@NonNull String str, @NonNull String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (C4391d.m16832a(str) && C4391d.m16831a(str2, bundle) && C4391d.m16829a(str, str2, bundle)) {
            this.f24985c.logEventInternal(str, str2, bundle);
        }
    }

    @Override // com.google.firebase.analytics.connector.AbstractC4379a
    @KeepForSdk
    /* renamed from: a */
    public void mo16842a(@NonNull String str, @NonNull String str2, Object obj) {
        if (C4391d.m16832a(str) && C4391d.m16830a(str, str2)) {
            this.f24985c.m19175a(str, str2, obj);
        }
    }

    @Override // com.google.firebase.analytics.connector.AbstractC4379a
    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    public Map<String, Object> mo16841a(boolean z) {
        return this.f24985c.m19168c(z);
    }

    @Override // com.google.firebase.analytics.connector.AbstractC4379a
    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    public AbstractC4379a.AbstractC4380a mo16845a(@NonNull final String str, AbstractC4379a.AbstractC4381b bVar) {
        AbstractC4388a aVar;
        C3156aa.m21635a(bVar);
        if (!C4391d.m16832a(str) || m16840b(str)) {
            return null;
        }
        AppMeasurement appMeasurement = this.f24985c;
        if ("fiam".equals(str)) {
            aVar = new C4390c(appMeasurement, bVar);
        } else {
            aVar = "crash".equals(str) ? new C4392e(appMeasurement, bVar) : null;
        }
        if (aVar == null) {
            return null;
        }
        this.f24984a.put(str, aVar);
        return new AbstractC4379a.AbstractC4380a() { // from class: com.google.firebase.analytics.connector.b.1
            @Override // com.google.firebase.analytics.connector.AbstractC4379a.AbstractC4380a
            /* renamed from: a */
            public void mo16838a() {
                if (C4383b.this.m16840b(str)) {
                    AbstractC4379a.AbstractC4381b a = C4383b.this.f24984a.get(str).mo16822a();
                    if (a != null) {
                        a.m16853a(0, null);
                    }
                    C4383b.this.f24984a.remove(str);
                }
            }

            @Override // com.google.firebase.analytics.connector.AbstractC4379a.AbstractC4380a
            @KeepForSdk
            /* renamed from: a */
            public void mo16837a(Set<String> set) {
                if (C4383b.this.m16840b(str) && str.equals("fiam") && set != null && !set.isEmpty()) {
                    C4383b.this.f24984a.get(str).mo16820a(set);
                }
            }

            @Override // com.google.firebase.analytics.connector.AbstractC4379a.AbstractC4380a
            @KeepForSdk
            /* renamed from: b */
            public void mo16836b() {
                if (C4383b.this.m16840b(str) && str.equals("fiam")) {
                    C4383b.this.f24984a.get(str).mo16819b();
                }
            }
        };
    }

    @Override // com.google.firebase.analytics.connector.AbstractC4379a
    @KeepForSdk
    /* renamed from: a */
    public void mo16850a(@NonNull AbstractC4379a.C4382c cVar) {
        if (C4391d.m16833a(cVar)) {
            this.f24985c.setConditionalUserProperty(C4391d.m16828b(cVar));
        }
    }

    @Override // com.google.firebase.analytics.connector.AbstractC4379a
    @KeepForSdk
    /* renamed from: b */
    public void mo16839b(@NonNull @Size(max = 24, min = 1) String str, @Nullable String str2, @Nullable Bundle bundle) {
        if (str2 == null || C4391d.m16831a(str2, bundle)) {
            this.f24985c.clearConditionalUserProperty(str, str2, bundle);
        }
    }

    @Override // com.google.firebase.analytics.connector.AbstractC4379a
    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    public List<AbstractC4379a.C4382c> mo16844a(@NonNull String str, @Nullable @Size(max = 23, min = 1) String str2) {
        ArrayList arrayList = new ArrayList();
        for (AppMeasurement.ConditionalUserProperty conditionalUserProperty : this.f24985c.getConditionalUserProperties(str, str2)) {
            arrayList.add(C4391d.m16834a(conditionalUserProperty));
        }
        return arrayList;
    }

    @Override // com.google.firebase.analytics.connector.AbstractC4379a
    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    public int mo16846a(@NonNull @Size(min = 1) String str) {
        return this.f24985c.getMaxUserProperties(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final boolean m16840b(@NonNull String str) {
        return !str.isEmpty() && this.f24984a.containsKey(str) && this.f24984a.get(str) != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static final /* synthetic */ void m16851a(C4370a aVar) {
        boolean z = ((C4395b) aVar.m16891b()).f25006a;
        synchronized (C4383b.class) {
            ((C4383b) f24983b).f24985c.m19170b(z);
        }
    }
}
