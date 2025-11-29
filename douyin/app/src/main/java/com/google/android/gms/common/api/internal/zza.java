package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.NonNull;
import b.b.a;
import c.c.a.a.d.b.e;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class zza extends Fragment implements k {
    private static WeakHashMap<Activity, WeakReference<zza>> r0 = new WeakHashMap<>();
    private Map<String, LifecycleCallback> o0 = new a();
    private int p0 = 0;
    private Bundle q0;

    public static zza a(Activity activity) {
        zza zzaVar;
        WeakReference<zza> weakReference = r0.get(activity);
        if (weakReference != null && (zzaVar = weakReference.get()) != null) {
            return zzaVar;
        }
        try {
            zza zzaVar2 = (zza) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (zzaVar2 == null || zzaVar2.isRemoving()) {
                zzaVar2 = new zza();
                activity.getFragmentManager().beginTransaction().add(zzaVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            r0.put(activity, new WeakReference<>(zzaVar2));
            return zzaVar2;
        } catch (ClassCastException e) {
            throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
        }
    }

    @Override // com.google.android.gms.common.api.internal.k
    public final Activity d() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (LifecycleCallback lifecycleCallback : this.o0.values()) {
            lifecycleCallback.a(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.common.api.internal.k
    public final boolean g() {
        return this.p0 >= 2;
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (LifecycleCallback lifecycleCallback : this.o0.values()) {
            lifecycleCallback.a(i, i2, intent);
        }
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.p0 = 1;
        this.q0 = bundle;
        for (Map.Entry<String, LifecycleCallback> entry : this.o0.entrySet()) {
            entry.getValue().a(bundle != null ? bundle.getBundle(entry.getKey()) : null);
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.p0 = 5;
        for (LifecycleCallback lifecycleCallback : this.o0.values()) {
            lifecycleCallback.b();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        this.p0 = 3;
        for (LifecycleCallback lifecycleCallback : this.o0.values()) {
            lifecycleCallback.c();
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle != null) {
            for (Map.Entry<String, LifecycleCallback> entry : this.o0.entrySet()) {
                Bundle bundle2 = new Bundle();
                entry.getValue().b(bundle2);
                bundle.putBundle(entry.getKey(), bundle2);
            }
        }
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.p0 = 2;
        for (LifecycleCallback lifecycleCallback : this.o0.values()) {
            lifecycleCallback.d();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.p0 = 4;
        for (LifecycleCallback lifecycleCallback : this.o0.values()) {
            lifecycleCallback.e();
        }
    }

    @Override // com.google.android.gms.common.api.internal.k
    public final <T extends LifecycleCallback> T a(String str, Class<T> cls) {
        return cls.cast(this.o0.get(str));
    }

    @Override // com.google.android.gms.common.api.internal.k
    public final void a(String str, @NonNull LifecycleCallback lifecycleCallback) {
        if (!this.o0.containsKey(str)) {
            this.o0.put(str, lifecycleCallback);
            if (this.p0 > 0) {
                new e(Looper.getMainLooper()).post(new r3(this, lifecycleCallback, str));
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

    @Override // com.google.android.gms.common.api.internal.k
    public final boolean a() {
        return this.p0 > 0;
    }
}
