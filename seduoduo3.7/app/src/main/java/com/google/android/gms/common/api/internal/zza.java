package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import androidx.collection.ArrayMap;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class zza extends Fragment implements LifecycleFragment {

    /* renamed from: a */
    public static WeakHashMap<Activity, WeakReference<zza>> f19918a = new WeakHashMap<>();

    /* renamed from: b */
    public Map<String, LifecycleCallback> f19919b = new ArrayMap();

    /* renamed from: c */
    public int f19920c = 0;

    /* renamed from: d */
    public Bundle f19921d;

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (LifecycleCallback lifecycleCallback : this.f19919b.values()) {
            lifecycleCallback.m24944a(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (LifecycleCallback lifecycleCallback : this.f19919b.values()) {
            lifecycleCallback.m24946a(i, i2, intent);
        }
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f19920c = 1;
        this.f19921d = bundle;
        for (Map.Entry<String, LifecycleCallback> entry : this.f19919b.entrySet()) {
            entry.getValue().m24945a(bundle != null ? bundle.getBundle(entry.getKey()) : null);
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f19920c = 5;
        for (LifecycleCallback lifecycleCallback : this.f19919b.values()) {
            lifecycleCallback.m24947a();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f19920c = 3;
        for (LifecycleCallback lifecycleCallback : this.f19919b.values()) {
            lifecycleCallback.m24943b();
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle != null) {
            for (Map.Entry<String, LifecycleCallback> entry : this.f19919b.entrySet()) {
                Bundle bundle2 = new Bundle();
                entry.getValue().m24942b(bundle2);
                bundle.putBundle(entry.getKey(), bundle2);
            }
        }
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f19920c = 2;
        for (LifecycleCallback lifecycleCallback : this.f19919b.values()) {
            lifecycleCallback.m24941c();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f19920c = 4;
        for (LifecycleCallback lifecycleCallback : this.f19919b.values()) {
            lifecycleCallback.mo21831d();
        }
    }
}
