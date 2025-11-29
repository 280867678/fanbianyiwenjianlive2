package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.p013b.ArrayMap;
import com.google.android.gms.internal.p197b.HandlerC3034e;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: com.google.android.gms.common.api.internal.ds */
/* loaded from: classes.dex */
public final class C2691ds extends Fragment implements AbstractC2704k {

    /* renamed from: a */
    private static WeakHashMap<FragmentActivity, WeakReference<C2691ds>> f19168a = new WeakHashMap<>();

    /* renamed from: b */
    private Map<String, LifecycleCallback> f19169b = new ArrayMap();

    /* renamed from: c */
    private int f19170c = 0;

    /* renamed from: d */
    private Bundle f19171d;

    /* renamed from: a */
    public static C2691ds m19503a(FragmentActivity fragmentActivity) {
        C2691ds dsVar;
        WeakReference<C2691ds> weakReference = f19168a.get(fragmentActivity);
        if (weakReference != null && (dsVar = weakReference.get()) != null) {
            return dsVar;
        }
        try {
            C2691ds dsVar2 = (C2691ds) fragmentActivity.getSupportFragmentManager().mo33966a("SupportLifecycleFragmentImpl");
            if (dsVar2 == null || dsVar2.isRemoving()) {
                dsVar2 = new C2691ds();
                fragmentActivity.getSupportFragmentManager().mo33999a().m33845a(dsVar2, "SupportLifecycleFragmentImpl").mo33825h();
            }
            f19168a.put(fragmentActivity, new WeakReference<>(dsVar2));
            return dsVar2;
        } catch (ClassCastException e) {
            throw new IllegalStateException("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2704k
    /* renamed from: a */
    public final <T extends LifecycleCallback> T mo19347a(String str, Class<T> cls) {
        return cls.cast(this.f19169b.get(str));
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2704k
    /* renamed from: a */
    public final void mo19348a(String str, @NonNull LifecycleCallback lifecycleCallback) {
        if (!this.f19169b.containsKey(str)) {
            this.f19169b.put(str, lifecycleCallback);
            if (this.f19170c > 0) {
                new HandlerC3034e(Looper.getMainLooper()).post(new RunnableC2692dt(this, lifecycleCallback, str));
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
        return this.f19170c > 0;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2704k
    /* renamed from: c */
    public final boolean mo19344c() {
        return this.f19170c >= 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f19170c = 1;
        this.f19171d = bundle;
        for (Map.Entry<String, LifecycleCallback> entry : this.f19169b.entrySet()) {
            entry.getValue().mo19581a(bundle != null ? bundle.getBundle(entry.getKey()) : null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f19170c = 2;
        for (LifecycleCallback lifecycleCallback : this.f19169b.values()) {
            lifecycleCallback.mo19578b();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f19170c = 3;
        for (LifecycleCallback lifecycleCallback : this.f19169b.values()) {
            lifecycleCallback.mo19746c();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (LifecycleCallback lifecycleCallback : this.f19169b.values()) {
            lifecycleCallback.mo19582a(i, i2, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle != null) {
            for (Map.Entry<String, LifecycleCallback> entry : this.f19169b.entrySet()) {
                Bundle bundle2 = new Bundle();
                entry.getValue().mo19577b(bundle2);
                bundle.putBundle(entry.getKey(), bundle2);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f19170c = 4;
        for (LifecycleCallback lifecycleCallback : this.f19169b.values()) {
            lifecycleCallback.mo15596d();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f19170c = 5;
        for (LifecycleCallback lifecycleCallback : this.f19169b.values()) {
            lifecycleCallback.mo19642e();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (LifecycleCallback lifecycleCallback : this.f19169b.values()) {
            lifecycleCallback.mo19588a(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2704k
    /* renamed from: a */
    public final /* synthetic */ Activity mo19351a() {
        return getActivity();
    }
}
