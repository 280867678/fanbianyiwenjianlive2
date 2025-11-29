package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import com.alipay.sdk.util.g;
import com.bumptech.glide.c;
import com.bumptech.glide.i;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: SupportRequestManagerFragment.java */
/* loaded from: classes.dex */
public class n extends Fragment {
    private static final String u0 = "SupportRMFragment";
    private final com.bumptech.glide.manager.a o0;
    private final l p0;
    private final Set<n> q0;
    @Nullable
    private n r0;
    @Nullable
    private i s0;
    @Nullable
    private Fragment t0;

    /* compiled from: SupportRequestManagerFragment.java */
    /* loaded from: classes.dex */
    private class a implements l {
        a() {
        }

        @Override // com.bumptech.glide.manager.l
        @NonNull
        public Set<i> a() {
            Set<n> h = n.this.h();
            HashSet hashSet = new HashSet(h.size());
            for (n nVar : h) {
                if (nVar.j() != null) {
                    hashSet.add(nVar.j());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + n.this + g.f3195d;
        }
    }

    public n() {
        this(new com.bumptech.glide.manager.a());
    }

    private void b(n nVar) {
        this.q0.remove(nVar);
    }

    private boolean c(@NonNull Fragment fragment) {
        Fragment l = l();
        while (true) {
            Fragment parentFragment = fragment.getParentFragment();
            if (parentFragment == null) {
                return false;
            }
            if (parentFragment.equals(l)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    @Nullable
    private Fragment l() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.t0;
    }

    private void m() {
        n nVar = this.r0;
        if (nVar != null) {
            nVar.b(this);
            this.r0 = null;
        }
    }

    public void a(@Nullable i iVar) {
        this.s0 = iVar;
    }

    @NonNull
    Set<n> h() {
        n nVar = this.r0;
        if (nVar == null) {
            return Collections.emptySet();
        }
        if (equals(nVar)) {
            return Collections.unmodifiableSet(this.q0);
        }
        HashSet hashSet = new HashSet();
        for (n nVar2 : this.r0.h()) {
            if (c(nVar2.l())) {
                hashSet.add(nVar2);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    public com.bumptech.glide.manager.a i() {
        return this.o0;
    }

    @Nullable
    public i j() {
        return this.s0;
    }

    @NonNull
    public l k() {
        return this.p0;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        androidx.fragment.app.g b2 = b((Fragment) this);
        if (b2 != null) {
            try {
                a(getContext(), b2);
            } catch (IllegalStateException e) {
                if (Log.isLoggable(u0, 5)) {
                    Log.w(u0, "Unable to register fragment with root", e);
                }
            }
        } else if (Log.isLoggable(u0, 5)) {
            Log.w(u0, "Unable to register fragment with root, ancestor detached");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.o0.a();
        m();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.t0 = null;
        m();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.o0.b();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.o0.c();
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + l() + g.f3195d;
    }

    @SuppressLint({"ValidFragment"})
    @VisibleForTesting
    public n(@NonNull com.bumptech.glide.manager.a aVar) {
        this.p0 = new a();
        this.q0 = new HashSet();
        this.o0 = aVar;
    }

    private void a(n nVar) {
        this.q0.add(nVar);
    }

    @Nullable
    private static androidx.fragment.app.g b(@NonNull Fragment fragment) {
        while (fragment.getParentFragment() != null) {
            fragment = fragment.getParentFragment();
        }
        return fragment.getFragmentManager();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(@Nullable Fragment fragment) {
        androidx.fragment.app.g b2;
        this.t0 = fragment;
        if (fragment != null && fragment.getContext() != null && (b2 = b(fragment)) != null) {
            a(fragment.getContext(), b2);
        }
    }

    private void a(@NonNull Context context, @NonNull androidx.fragment.app.g gVar) {
        m();
        this.r0 = c.a(context).i().a(context, gVar);
        if (!equals(this.r0)) {
            this.r0.a(this);
        }
    }
}
