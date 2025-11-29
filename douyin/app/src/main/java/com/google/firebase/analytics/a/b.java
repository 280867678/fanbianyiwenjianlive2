package com.google.firebase.analytics.a;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.analytics.a.a;
import com.google.firebase.analytics.connector.internal.c;
import com.google.firebase.analytics.connector.internal.e;
import com.google.firebase.d;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* loaded from: classes.dex */
public class b implements com.google.firebase.analytics.a.a {

    /* renamed from: c  reason: collision with root package name */
    private static volatile com.google.firebase.analytics.a.a f6999c;
    @VisibleForTesting

    /* renamed from: a  reason: collision with root package name */
    private final AppMeasurement f7000a;
    @VisibleForTesting

    /* renamed from: b  reason: collision with root package name */
    final Map<String, com.google.firebase.analytics.connector.internal.a> f7001b = new ConcurrentHashMap();

    private b(AppMeasurement appMeasurement) {
        a0.a(appMeasurement);
        this.f7000a = appMeasurement;
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    @KeepForSdk
    public static com.google.firebase.analytics.a.a a(d dVar, Context context, com.google.firebase.i.d dVar2) {
        a0.a(dVar);
        a0.a(context);
        a0.a(dVar2);
        a0.a(context.getApplicationContext());
        if (f6999c == null) {
            synchronized (b.class) {
                if (f6999c == null) {
                    Bundle bundle = new Bundle(1);
                    if (dVar.g()) {
                        dVar2.a(com.google.firebase.b.class, e.o0, d.f7004a);
                        bundle.putBoolean("dataCollectionDefaultEnabled", dVar.f());
                    }
                    f6999c = new b(AppMeasurement.a(context, bundle));
                }
            }
        }
        return f6999c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean b(@NonNull String str) {
        return !str.isEmpty() && this.f7001b.containsKey(str) && this.f7001b.get(str) != null;
    }

    @Override // com.google.firebase.analytics.a.a
    @KeepForSdk
    public void clearConditionalUserProperty(@NonNull @Size(max = 24, min = 1) String str, @Nullable String str2, @Nullable Bundle bundle) {
        if (str2 == null || com.google.firebase.analytics.connector.internal.d.a(str2, bundle)) {
            this.f7000a.clearConditionalUserProperty(str, str2, bundle);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
    /* loaded from: classes.dex */
    class a implements a.AbstractC0241a {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ String f7002a;

        a(String str) {
            this.f7002a = str;
        }

        @Override // com.google.firebase.analytics.a.a.AbstractC0241a
        @KeepForSdk
        public void a(Set<String> set) {
            if (b.this.b(this.f7002a) && this.f7002a.equals("fiam") && set != null && !set.isEmpty()) {
                b.this.f7001b.get(this.f7002a).a(set);
            }
        }

        @Override // com.google.firebase.analytics.a.a.AbstractC0241a
        public void b() {
            if (b.this.b(this.f7002a)) {
                a.b zza = b.this.f7001b.get(this.f7002a).zza();
                if (zza != null) {
                    zza.a(0, null);
                }
                b.this.f7001b.remove(this.f7002a);
            }
        }

        @Override // com.google.firebase.analytics.a.a.AbstractC0241a
        @KeepForSdk
        public void a() {
            if (b.this.b(this.f7002a) && this.f7002a.equals("fiam")) {
                b.this.f7001b.get(this.f7002a).zzb();
            }
        }
    }

    @KeepForSdk
    public static com.google.firebase.analytics.a.a a() {
        return a(d.l());
    }

    @KeepForSdk
    public static com.google.firebase.analytics.a.a a(d dVar) {
        return (com.google.firebase.analytics.a.a) dVar.a(com.google.firebase.analytics.a.a.class);
    }

    @Override // com.google.firebase.analytics.a.a
    @KeepForSdk
    public void a(@NonNull String str, @NonNull String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (com.google.firebase.analytics.connector.internal.d.a(str) && com.google.firebase.analytics.connector.internal.d.a(str2, bundle) && com.google.firebase.analytics.connector.internal.d.a(str, str2, bundle)) {
            this.f7000a.logEventInternal(str, str2, bundle);
        }
    }

    @Override // com.google.firebase.analytics.a.a
    @KeepForSdk
    public void a(@NonNull String str, @NonNull String str2, Object obj) {
        if (com.google.firebase.analytics.connector.internal.d.a(str) && com.google.firebase.analytics.connector.internal.d.a(str, str2)) {
            this.f7000a.a(str, str2, obj);
        }
    }

    @Override // com.google.firebase.analytics.a.a
    @KeepForSdk
    @WorkerThread
    public Map<String, Object> a(boolean z) {
        return this.f7000a.a(z);
    }

    @Override // com.google.firebase.analytics.a.a
    @KeepForSdk
    @WorkerThread
    public a.AbstractC0241a a(@NonNull String str, a.b bVar) {
        com.google.firebase.analytics.connector.internal.a aVar;
        a0.a(bVar);
        if (!com.google.firebase.analytics.connector.internal.d.a(str) || b(str)) {
            return null;
        }
        AppMeasurement appMeasurement = this.f7000a;
        if ("fiam".equals(str)) {
            aVar = new c(appMeasurement, bVar);
        } else {
            aVar = "crash".equals(str) ? new e(appMeasurement, bVar) : null;
        }
        if (aVar == null) {
            return null;
        }
        this.f7001b.put(str, aVar);
        return new a(str);
    }

    @Override // com.google.firebase.analytics.a.a
    @KeepForSdk
    public void a(@NonNull a.c cVar) {
        if (com.google.firebase.analytics.connector.internal.d.a(cVar)) {
            this.f7000a.setConditionalUserProperty(com.google.firebase.analytics.connector.internal.d.b(cVar));
        }
    }

    @Override // com.google.firebase.analytics.a.a
    @KeepForSdk
    @WorkerThread
    public List<a.c> a(@NonNull String str, @Nullable @Size(max = 23, min = 1) String str2) {
        ArrayList arrayList = new ArrayList();
        for (AppMeasurement.ConditionalUserProperty conditionalUserProperty : this.f7000a.getConditionalUserProperties(str, str2)) {
            arrayList.add(com.google.firebase.analytics.connector.internal.d.a(conditionalUserProperty));
        }
        return arrayList;
    }

    @Override // com.google.firebase.analytics.a.a
    @KeepForSdk
    @WorkerThread
    public int a(@NonNull @Size(min = 1) String str) {
        return this.f7000a.getMaxUserProperties(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void a(com.google.firebase.i.a aVar) {
        boolean z = ((com.google.firebase.b) aVar.a()).f7021a;
        synchronized (b.class) {
            ((b) f6999c).f7000a.c(z);
        }
    }
}
