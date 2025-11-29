package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.alipay.sdk.util.C1705g;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.bumptech.glide.manager.n */
/* loaded from: classes.dex */
public class SupportRequestManagerFragment extends Fragment {

    /* renamed from: a */
    private static final String f14112a = "SupportRMFragment";

    /* renamed from: b */
    private final ActivityFragmentLifecycle f14113b;

    /* renamed from: c */
    private final RequestManagerTreeNode f14114c;

    /* renamed from: d */
    private final Set<SupportRequestManagerFragment> f14115d;
    @Nullable

    /* renamed from: e */
    private SupportRequestManagerFragment f14116e;
    @Nullable

    /* renamed from: f */
    private RequestManager f14117f;
    @Nullable

    /* renamed from: g */
    private Fragment f14118g;

    public SupportRequestManagerFragment() {
        this(new ActivityFragmentLifecycle());
    }

    @SuppressLint({"ValidFragment"})
    @VisibleForTesting
    public SupportRequestManagerFragment(@NonNull ActivityFragmentLifecycle aVar) {
        this.f14114c = new C2246a();
        this.f14115d = new HashSet();
        this.f14113b = aVar;
    }

    /* renamed from: a */
    public void m27601a(@Nullable RequestManager iVar) {
        this.f14117f = iVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: a */
    public ActivityFragmentLifecycle m27604a() {
        return this.f14113b;
    }

    @Nullable
    /* renamed from: b */
    public RequestManager m27599b() {
        return this.f14117f;
    }

    @NonNull
    /* renamed from: c */
    public RequestManagerTreeNode m27596c() {
        return this.f14114c;
    }

    /* renamed from: a */
    private void m27600a(SupportRequestManagerFragment nVar) {
        this.f14115d.add(nVar);
    }

    /* renamed from: b */
    private void m27597b(SupportRequestManagerFragment nVar) {
        this.f14115d.remove(nVar);
    }

    @NonNull
    /* renamed from: d */
    Set<SupportRequestManagerFragment> m27594d() {
        SupportRequestManagerFragment nVar = this.f14116e;
        if (nVar == null) {
            return Collections.emptySet();
        }
        if (equals(nVar)) {
            return Collections.unmodifiableSet(this.f14115d);
        }
        HashSet hashSet = new HashSet();
        for (SupportRequestManagerFragment nVar2 : this.f14116e.m27594d()) {
            if (m27595c(nVar2.m27593e())) {
                hashSet.add(nVar2);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m27602a(@Nullable Fragment fragment) {
        FragmentManager b;
        this.f14118g = fragment;
        if (fragment != null && fragment.getContext() != null && (b = m27598b(fragment)) != null) {
            m27603a(fragment.getContext(), b);
        }
    }

    @Nullable
    /* renamed from: b */
    private static FragmentManager m27598b(@NonNull Fragment fragment) {
        while (fragment.getParentFragment() != null) {
            fragment = fragment.getParentFragment();
        }
        return fragment.getFragmentManager();
    }

    @Nullable
    /* renamed from: e */
    private Fragment m27593e() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f14118g;
    }

    /* renamed from: c */
    private boolean m27595c(@NonNull Fragment fragment) {
        Fragment e = m27593e();
        while (true) {
            Fragment parentFragment = fragment.getParentFragment();
            if (parentFragment == null) {
                return false;
            }
            if (parentFragment.equals(e)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    /* renamed from: a */
    private void m27603a(@NonNull Context context, @NonNull FragmentManager gVar) {
        m27592f();
        this.f14116e = Glide.m28640b(context).m28628i().m27629a(context, gVar);
        if (!equals(this.f14116e)) {
            this.f14116e.m27600a(this);
        }
    }

    /* renamed from: f */
    private void m27592f() {
        SupportRequestManagerFragment nVar = this.f14116e;
        if (nVar != null) {
            nVar.m27597b(this);
            this.f14116e = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        FragmentManager b = m27598b((Fragment) this);
        if (b != null) {
            try {
                m27603a(getContext(), b);
            } catch (IllegalStateException e) {
                if (Log.isLoggable(f14112a, 5)) {
                    Log.w(f14112a, "Unable to register fragment with root", e);
                }
            }
        } else if (Log.isLoggable(f14112a, 5)) {
            Log.w(f14112a, "Unable to register fragment with root, ancestor detached");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f14118g = null;
        m27592f();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.f14113b.m27645a();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.f14113b.m27644b();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f14113b.m27643c();
        m27592f();
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + m27593e() + C1705g.f11538d;
    }

    /* compiled from: SupportRequestManagerFragment.java */
    /* renamed from: com.bumptech.glide.manager.n$a */
    /* loaded from: classes.dex */
    private class C2246a implements RequestManagerTreeNode {
        C2246a() {
        }

        @Override // com.bumptech.glide.manager.RequestManagerTreeNode
        @NonNull
        /* renamed from: a */
        public Set<RequestManager> mo27591a() {
            Set<SupportRequestManagerFragment> d = SupportRequestManagerFragment.this.m27594d();
            HashSet hashSet = new HashSet(d.size());
            for (SupportRequestManagerFragment nVar : d) {
                if (nVar.m27599b() != null) {
                    hashSet.add(nVar.m27599b());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + SupportRequestManagerFragment.this + C1705g.f11538d;
        }
    }
}
