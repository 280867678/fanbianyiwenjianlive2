package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.p013b.ArrayMap;
import com.google.android.gms.internal.p217b.HandlerC3397e;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: com.google.android.gms.common.api.internal.ds */
/* loaded from: classes.dex */
public final class C3054ds extends Fragment implements AbstractC3067k {

    /* renamed from: a */
    private static WeakHashMap<FragmentActivity, WeakReference<C3054ds>> f21194a = new WeakHashMap<>();

    /* renamed from: b */
    private Map<String, LifecycleCallback> f21195b = new ArrayMap();

    /* renamed from: c */
    private int f21196c = 0;

    /* renamed from: d */
    private Bundle f21197d;

    /* renamed from: a */
    public static C3054ds m22088a(FragmentActivity fragmentActivity) {
        C3054ds dsVar;
        WeakReference<C3054ds> weakReference = f21194a.get(fragmentActivity);
        if (weakReference != null && (dsVar = weakReference.get()) != null) {
            return dsVar;
        }
        try {
            C3054ds dsVar2 = (C3054ds) fragmentActivity.getSupportFragmentManager().mo37644a("SupportLifecycleFragmentImpl");
            if (dsVar2 == null || dsVar2.isRemoving()) {
                dsVar2 = new C3054ds();
                fragmentActivity.getSupportFragmentManager().mo37677a().m37523a(dsVar2, "SupportLifecycleFragmentImpl").mo37503h();
            }
            f21194a.put(fragmentActivity, new WeakReference<>(dsVar2));
            return dsVar2;
        } catch (ClassCastException e) {
            throw new IllegalStateException("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC3067k
    /* renamed from: a */
    public final <T extends LifecycleCallback> T mo21932a(String str, Class<T> cls) {
        return cls.cast(this.f21195b.get(str));
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC3067k
    /* renamed from: a */
    public final void mo21933a(String str, @NonNull LifecycleCallback lifecycleCallback) {
        if (!this.f21195b.containsKey(str)) {
            this.f21195b.put(str, lifecycleCallback);
            if (this.f21196c > 0) {
                new HandlerC3397e(Looper.getMainLooper()).post(new RunnableC3055dt(this, lifecycleCallback, str));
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
        return this.f21196c > 0;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC3067k
    /* renamed from: c */
    public final boolean mo21929c() {
        return this.f21196c >= 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f21196c = 1;
        this.f21197d = bundle;
        for (Map.Entry<String, LifecycleCallback> entry : this.f21195b.entrySet()) {
            entry.getValue().mo22166a(bundle != null ? bundle.getBundle(entry.getKey()) : null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f21196c = 2;
        for (LifecycleCallback lifecycleCallback : this.f21195b.values()) {
            lifecycleCallback.mo22163b();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f21196c = 3;
        for (LifecycleCallback lifecycleCallback : this.f21195b.values()) {
            lifecycleCallback.mo22331c();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (LifecycleCallback lifecycleCallback : this.f21195b.values()) {
            lifecycleCallback.mo22167a(i, i2, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle != null) {
            for (Map.Entry<String, LifecycleCallback> entry : this.f21195b.entrySet()) {
                Bundle bundle2 = new Bundle();
                entry.getValue().mo22162b(bundle2);
                bundle.putBundle(entry.getKey(), bundle2);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f21196c = 4;
        for (LifecycleCallback lifecycleCallback : this.f21195b.values()) {
            lifecycleCallback.mo18181d();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f21196c = 5;
        for (LifecycleCallback lifecycleCallback : this.f21195b.values()) {
            lifecycleCallback.mo22227e();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (LifecycleCallback lifecycleCallback : this.f21195b.values()) {
            lifecycleCallback.mo22173a(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC3067k
    /* renamed from: a */
    public final /* synthetic */ Activity mo21936a() {
        return getActivity();
    }
}
