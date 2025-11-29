package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.p013b.ArrayMap;
import com.google.android.gms.internal.p197b.HandlerC3034e;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class zza extends Fragment implements AbstractC2704k {

    /* renamed from: a */
    private static WeakHashMap<Activity, WeakReference<zza>> f19252a = new WeakHashMap<>();

    /* renamed from: b */
    private Map<String, LifecycleCallback> f19253b = new ArrayMap();

    /* renamed from: c */
    private int f19254c = 0;

    /* renamed from: d */
    private Bundle f19255d;

    /* renamed from: a */
    public static zza m19350a(Activity activity) {
        zza zzaVar;
        WeakReference<zza> weakReference = f19252a.get(activity);
        if (weakReference != null && (zzaVar = weakReference.get()) != null) {
            return zzaVar;
        }
        try {
            zza zzaVar2 = (zza) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (zzaVar2 == null || zzaVar2.isRemoving()) {
                zzaVar2 = new zza();
                activity.getFragmentManager().beginTransaction().add(zzaVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            f19252a.put(activity, new WeakReference<>(zzaVar2));
            return zzaVar2;
        } catch (ClassCastException e) {
            throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2704k
    /* renamed from: a */
    public final <T extends LifecycleCallback> T mo19347a(String str, Class<T> cls) {
        return cls.cast(this.f19253b.get(str));
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2704k
    /* renamed from: a */
    public final void mo19348a(String str, @NonNull LifecycleCallback lifecycleCallback) {
        if (!this.f19253b.containsKey(str)) {
            this.f19253b.put(str, lifecycleCallback);
            if (this.f19254c > 0) {
                new HandlerC3034e(Looper.getMainLooper()).post(new RunnableC2690dr(this, lifecycleCallback, str));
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

    @Override // com.google.android.gms.common.api.internal.AbstractC2704k
    /* renamed from: b */
    public final boolean mo19346b() {
        return this.f19254c > 0;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2704k
    /* renamed from: c */
    public final boolean mo19344c() {
        return this.f19254c >= 2;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2704k
    /* renamed from: a */
    public final Activity mo19351a() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f19254c = 1;
        this.f19255d = bundle;
        for (Map.Entry<String, LifecycleCallback> entry : this.f19253b.entrySet()) {
            entry.getValue().mo19581a(bundle != null ? bundle.getBundle(entry.getKey()) : null);
        }
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f19254c = 2;
        for (LifecycleCallback lifecycleCallback : this.f19253b.values()) {
            lifecycleCallback.mo19578b();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f19254c = 3;
        for (LifecycleCallback lifecycleCallback : this.f19253b.values()) {
            lifecycleCallback.mo19746c();
        }
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (LifecycleCallback lifecycleCallback : this.f19253b.values()) {
            lifecycleCallback.mo19582a(i, i2, intent);
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle != null) {
            for (Map.Entry<String, LifecycleCallback> entry : this.f19253b.entrySet()) {
                Bundle bundle2 = new Bundle();
                entry.getValue().mo19577b(bundle2);
                bundle.putBundle(entry.getKey(), bundle2);
            }
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f19254c = 4;
        for (LifecycleCallback lifecycleCallback : this.f19253b.values()) {
            lifecycleCallback.mo15596d();
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f19254c = 5;
        for (LifecycleCallback lifecycleCallback : this.f19253b.values()) {
            lifecycleCallback.mo19642e();
        }
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (LifecycleCallback lifecycleCallback : this.f19253b.values()) {
            lifecycleCallback.mo19588a(str, fileDescriptor, printWriter, strArr);
        }
    }
}
