package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import b.b.a;
import c.c.a.a.d.b.e;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class s3 extends Fragment implements k {
    private static WeakHashMap<FragmentActivity, WeakReference<s3>> r0 = new WeakHashMap<>();
    private Map<String, LifecycleCallback> o0 = new a();
    private int p0 = 0;
    private Bundle q0;

    public static s3 a(FragmentActivity fragmentActivity) {
        s3 s3Var;
        WeakReference<s3> weakReference = r0.get(fragmentActivity);
        if (weakReference != null && (s3Var = weakReference.get()) != null) {
            return s3Var;
        }
        try {
            s3 s3Var2 = (s3) fragmentActivity.getSupportFragmentManager().a("SupportLifecycleFragmentImpl");
            if (s3Var2 == null || s3Var2.isRemoving()) {
                s3Var2 = new s3();
                fragmentActivity.getSupportFragmentManager().a().a(s3Var2, "SupportLifecycleFragmentImpl").g();
            }
            r0.put(fragmentActivity, new WeakReference<>(s3Var2));
            return s3Var2;
        } catch (ClassCastException e) {
            throw new IllegalStateException("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
        }
    }

    @Override // com.google.android.gms.common.api.internal.k
    public final /* synthetic */ Activity d() {
        return getActivity();
    }

    @Override // androidx.fragment.app.Fragment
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

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (LifecycleCallback lifecycleCallback : this.o0.values()) {
            lifecycleCallback.a(i, i2, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.p0 = 1;
        this.q0 = bundle;
        for (Map.Entry<String, LifecycleCallback> entry : this.o0.entrySet()) {
            entry.getValue().a(bundle != null ? bundle.getBundle(entry.getKey()) : null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.p0 = 5;
        for (LifecycleCallback lifecycleCallback : this.o0.values()) {
            lifecycleCallback.b();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.p0 = 3;
        for (LifecycleCallback lifecycleCallback : this.o0.values()) {
            lifecycleCallback.c();
        }
    }

    @Override // androidx.fragment.app.Fragment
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

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.p0 = 2;
        for (LifecycleCallback lifecycleCallback : this.o0.values()) {
            lifecycleCallback.d();
        }
    }

    @Override // androidx.fragment.app.Fragment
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
                new e(Looper.getMainLooper()).post(new t3(this, lifecycleCallback, str));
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
