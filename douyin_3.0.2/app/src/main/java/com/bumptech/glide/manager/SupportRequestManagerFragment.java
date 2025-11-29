package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.alipay.sdk.util.C1493g;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.bumptech.glide.manager.n */
/* loaded from: classes.dex */
public class SupportRequestManagerFragment extends Fragment {

    /* renamed from: a */
    private static final String f12368a = "SupportRMFragment";

    /* renamed from: b */
    private final ActivityFragmentLifecycle f12369b;

    /* renamed from: c */
    private final RequestManagerTreeNode f12370c;

    /* renamed from: d */
    private final Set<SupportRequestManagerFragment> f12371d;
    @Nullable

    /* renamed from: e */
    private SupportRequestManagerFragment f12372e;
    @Nullable

    /* renamed from: f */
    private RequestManager f12373f;
    @Nullable

    /* renamed from: g */
    private Fragment f12374g;

    public SupportRequestManagerFragment() {
        this(new ActivityFragmentLifecycle());
    }

    @SuppressLint({"ValidFragment"})
    @VisibleForTesting
    public SupportRequestManagerFragment(@NonNull ActivityFragmentLifecycle aVar) {
        this.f12370c = new C1961a();
        this.f12371d = new HashSet();
        this.f12369b = aVar;
    }

    /* renamed from: a */
    public void m24468a(@Nullable RequestManager iVar) {
        this.f12373f = iVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: a */
    public ActivityFragmentLifecycle m24471a() {
        return this.f12369b;
    }

    @Nullable
    /* renamed from: b */
    public RequestManager m24466b() {
        return this.f12373f;
    }

    @NonNull
    /* renamed from: c */
    public RequestManagerTreeNode m24463c() {
        return this.f12370c;
    }

    /* renamed from: a */
    private void m24467a(SupportRequestManagerFragment nVar) {
        this.f12371d.add(nVar);
    }

    /* renamed from: b */
    private void m24464b(SupportRequestManagerFragment nVar) {
        this.f12371d.remove(nVar);
    }

    @NonNull
    /* renamed from: d */
    Set<SupportRequestManagerFragment> m24461d() {
        SupportRequestManagerFragment nVar = this.f12372e;
        if (nVar == null) {
            return Collections.emptySet();
        }
        if (equals(nVar)) {
            return Collections.unmodifiableSet(this.f12371d);
        }
        HashSet hashSet = new HashSet();
        for (SupportRequestManagerFragment nVar2 : this.f12372e.m24461d()) {
            if (m24462c(nVar2.m24460e())) {
                hashSet.add(nVar2);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m24469a(@Nullable Fragment fragment) {
        FragmentManager b;
        this.f12374g = fragment;
        if (fragment != null && fragment.getContext() != null && (b = m24465b(fragment)) != null) {
            m24470a(fragment.getContext(), b);
        }
    }

    @Nullable
    /* renamed from: b */
    private static FragmentManager m24465b(@NonNull Fragment fragment) {
        while (fragment.getParentFragment() != null) {
            fragment = fragment.getParentFragment();
        }
        return fragment.getFragmentManager();
    }

    @Nullable
    /* renamed from: e */
    private Fragment m24460e() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f12374g;
    }

    /* renamed from: c */
    private boolean m24462c(@NonNull Fragment fragment) {
        Fragment e = m24460e();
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
    private void m24470a(@NonNull Context context, @NonNull FragmentManager gVar) {
        m24459f();
        this.f12372e = Glide.m25507b(context).m25495i().m24496a(context, gVar);
        if (!equals(this.f12372e)) {
            this.f12372e.m24467a(this);
        }
    }

    /* renamed from: f */
    private void m24459f() {
        SupportRequestManagerFragment nVar = this.f12372e;
        if (nVar != null) {
            nVar.m24464b(this);
            this.f12372e = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        FragmentManager b = m24465b((Fragment) this);
        if (b != null) {
            try {
                m24470a(getContext(), b);
            } catch (IllegalStateException e) {
                if (Log.isLoggable(f12368a, 5)) {
                    Log.w(f12368a, "Unable to register fragment with root", e);
                }
            }
        } else if (Log.isLoggable(f12368a, 5)) {
            Log.w(f12368a, "Unable to register fragment with root, ancestor detached");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f12374g = null;
        m24459f();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.f12369b.m24512a();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.f12369b.m24511b();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f12369b.m24510c();
        m24459f();
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + m24460e() + C1493g.f10008d;
    }

    /* compiled from: SupportRequestManagerFragment.java */
    /* renamed from: com.bumptech.glide.manager.n$a */
    /* loaded from: classes.dex */
    private class C1961a implements RequestManagerTreeNode {
        C1961a() {
        }

        @Override // com.bumptech.glide.manager.RequestManagerTreeNode
        @NonNull
        /* renamed from: a */
        public Set<RequestManager> mo24458a() {
            Set<SupportRequestManagerFragment> d = SupportRequestManagerFragment.this.m24461d();
            HashSet hashSet = new HashSet(d.size());
            for (SupportRequestManagerFragment nVar : d) {
                if (nVar.m24466b() != null) {
                    hashSet.add(nVar.m24466b());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + SupportRequestManagerFragment.this + C1493g.f10008d;
        }
    }
}
