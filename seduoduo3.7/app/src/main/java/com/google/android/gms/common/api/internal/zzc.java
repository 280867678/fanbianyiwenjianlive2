package com.google.android.gms.common.api.internal;

import android.content.Intent;
import android.os.Bundle;
import androidx.collection.ArrayMap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class zzc extends Fragment implements LifecycleFragment {

    /* renamed from: ba */
    public static WeakHashMap<FragmentActivity, WeakReference<zzc>> f19925ba = new WeakHashMap<>();

    /* renamed from: ca */
    public Map<String, LifecycleCallback> f19926ca = new ArrayMap();

    /* renamed from: da */
    public int f19927da = 0;

    /* renamed from: ea */
    public Bundle f19928ea;

    @Override // androidx.fragment.app.Fragment
    /* renamed from: a */
    public final void mo24938a(int i, int i2, Intent intent) {
        super.mo24938a(i, i2, intent);
        for (LifecycleCallback lifecycleCallback : this.f19926ca.values()) {
            lifecycleCallback.m24946a(i, i2, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: c */
    public final void mo362c(Bundle bundle) {
        super.mo362c(bundle);
        this.f19927da = 1;
        this.f19928ea = bundle;
        for (Map.Entry<String, LifecycleCallback> entry : this.f19926ca.entrySet()) {
            entry.getValue().m24945a(bundle != null ? bundle.getBundle(entry.getKey()) : null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: e */
    public final void mo14763e(Bundle bundle) {
        super.mo14763e(bundle);
        if (bundle != null) {
            for (Map.Entry<String, LifecycleCallback> entry : this.f19926ca.entrySet()) {
                Bundle bundle2 = new Bundle();
                entry.getValue().m24942b(bundle2);
                bundle.putBundle(entry.getKey(), bundle2);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: ja */
    public final void mo10742ja() {
        super.mo10742ja();
        this.f19927da = 5;
        for (LifecycleCallback lifecycleCallback : this.f19926ca.values()) {
            lifecycleCallback.m24947a();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: oa */
    public final void mo360oa() {
        super.mo360oa();
        this.f19927da = 3;
        for (LifecycleCallback lifecycleCallback : this.f19926ca.values()) {
            lifecycleCallback.m24943b();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: pa */
    public final void mo20962pa() {
        super.mo20962pa();
        this.f19927da = 2;
        for (LifecycleCallback lifecycleCallback : this.f19926ca.values()) {
            lifecycleCallback.m24941c();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: qa */
    public final void mo19477qa() {
        super.mo19477qa();
        this.f19927da = 4;
        for (LifecycleCallback lifecycleCallback : this.f19926ca.values()) {
            lifecycleCallback.mo21831d();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: a */
    public final void mo24936a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.mo24936a(str, fileDescriptor, printWriter, strArr);
        for (LifecycleCallback lifecycleCallback : this.f19926ca.values()) {
            lifecycleCallback.m24944a(str, fileDescriptor, printWriter, strArr);
        }
    }
}
