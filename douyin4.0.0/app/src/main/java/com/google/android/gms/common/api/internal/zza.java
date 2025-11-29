package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.p013b.ArrayMap;
import com.google.android.gms.internal.p217b.HandlerC3397e;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class zza extends Fragment implements AbstractC3067k {

    /* renamed from: a */
    private static WeakHashMap<Activity, WeakReference<zza>> f21278a = new WeakHashMap<>();

    /* renamed from: b */
    private Map<String, LifecycleCallback> f21279b = new ArrayMap();

    /* renamed from: c */
    private int f21280c = 0;

    /* renamed from: d */
    private Bundle f21281d;

    /* renamed from: a */
    public static zza m21935a(Activity activity) {
        zza zzaVar;
        WeakReference<zza> weakReference = f21278a.get(activity);
        if (weakReference != null && (zzaVar = weakReference.get()) != null) {
            return zzaVar;
        }
        try {
            zza zzaVar2 = (zza) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (zzaVar2 == null || zzaVar2.isRemoving()) {
                zzaVar2 = new zza();
                activity.getFragmentManager().beginTransaction().add(zzaVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            f21278a.put(activity, new WeakReference<>(zzaVar2));
            return zzaVar2;
        } catch (ClassCastException e) {
            throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC3067k
    /* renamed from: a */
    public final <T extends LifecycleCallback> T mo21932a(String str, Class<T> cls) {
        return cls.cast(this.f21279b.get(str));
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC3067k
    /* renamed from: a */
    public final void mo21933a(String str, @NonNull LifecycleCallback lifecycleCallback) {
        if (!this.f21279b.containsKey(str)) {
            this.f21279b.put(str, lifecycleCallback);
            if (this.f21280c > 0) {
                new HandlerC3397e(Looper.getMainLooper()).post(new RunnableC3053dr(this, lifecycleCallback, str));
                return;
            }
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 59);
        sb.append("LifecycleCallback with tag ");
        sb.append(str);
        sb.append(" already added to this fragment.");
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC3067k
    /* renamed from: b */
    public final boolean mo21931b() {
        return this.f21280c > 0;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC3067k
    /* renamed from: c */
    public final boolean mo21929c() {
        return this.f21280c >= 2;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC3067k
    /* renamed from: a */
    public final Activity mo21936a() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f21280c = 1;
        this.f21281d = bundle;
        for (Map.Entry<String, LifecycleCallback> entry : this.f21279b.entrySet()) {
            entry.getValue().mo22166a(bundle != null ? bundle.getBundle(entry.getKey()) : null);
        }
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f21280c = 2;
        for (LifecycleCallback lifecycleCallback : this.f21279b.values()) {
            lifecycleCallback.mo22163b();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f21280c = 3;
        for (LifecycleCallback lifecycleCallback : this.f21279b.values()) {
            lifecycleCallback.mo22331c();
        }
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (LifecycleCallback lifecycleCallback : this.f21279b.values()) {
            lifecycleCallback.mo22167a(i, i2, intent);
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle != null) {
            for (Map.Entry<String, LifecycleCallback> entry : this.f21279b.entrySet()) {
                Bundle bundle2 = new Bundle();
                entry.getValue().mo22162b(bundle2);
                bundle.putBundle(entry.getKey(), bundle2);
            }
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f21280c = 4;
        for (LifecycleCallback lifecycleCallback : this.f21279b.values()) {
            lifecycleCallback.mo18181d();
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f21280c = 5;
        for (LifecycleCallback lifecycleCallback : this.f21279b.values()) {
            lifecycleCallback.mo22227e();
        }
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (LifecycleCallback lifecycleCallback : this.f21279b.values()) {
            lifecycleCallback.mo22173a(str, fileDescriptor, printWriter, strArr);
        }
    }
}
