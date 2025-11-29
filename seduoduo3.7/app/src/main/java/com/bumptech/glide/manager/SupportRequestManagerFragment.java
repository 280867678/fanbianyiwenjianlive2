package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class SupportRequestManagerFragment extends Fragment {

    /* renamed from: ba */
    public final ActivityFragmentLifecycle f12146ba;

    /* renamed from: ca */
    public final RequestManagerTreeNode f12147ca;

    /* renamed from: da */
    public final Set<SupportRequestManagerFragment> f12148da;
    @Nullable

    /* renamed from: ea */
    public SupportRequestManagerFragment f12149ea;
    @Nullable

    /* renamed from: fa */
    public RequestManager f12150fa;
    @Nullable

    /* renamed from: ga */
    public Fragment f12151ga;

    /* loaded from: classes.dex */
    private class SupportFragmentRequestManagerTreeNode implements RequestManagerTreeNode {
        public SupportFragmentRequestManagerTreeNode() {
        }

        @Override // com.bumptech.glide.manager.RequestManagerTreeNode
        @NonNull
        /* renamed from: a */
        public Set<RequestManager> mo32304a() {
            Set<SupportRequestManagerFragment> Ia = SupportRequestManagerFragment.this.m32317Ia();
            HashSet hashSet = new HashSet(Ia.size());
            for (SupportRequestManagerFragment supportRequestManagerFragment : Ia) {
                if (supportRequestManagerFragment.m32314La() != null) {
                    hashSet.add(supportRequestManagerFragment.m32314La());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + SupportRequestManagerFragment.this + "}";
        }
    }

    public SupportRequestManagerFragment() {
        this(new ActivityFragmentLifecycle());
    }

    @NonNull
    /* renamed from: Ia */
    public Set<SupportRequestManagerFragment> m32317Ia() {
        SupportRequestManagerFragment supportRequestManagerFragment = this.f12149ea;
        if (supportRequestManagerFragment == null) {
            return Collections.emptySet();
        }
        if (equals(supportRequestManagerFragment)) {
            return Collections.unmodifiableSet(this.f12148da);
        }
        HashSet hashSet = new HashSet();
        for (SupportRequestManagerFragment supportRequestManagerFragment2 : this.f12149ea.m32317Ia()) {
            if (m32306c(supportRequestManagerFragment2.m32315Ka())) {
                hashSet.add(supportRequestManagerFragment2);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @NonNull
    /* renamed from: Ja */
    public ActivityFragmentLifecycle m32316Ja() {
        return this.f12146ba;
    }

    @Nullable
    /* renamed from: Ka */
    public final Fragment m32315Ka() {
        Fragment z = m38682z();
        return z != null ? z : this.f12151ga;
    }

    @Nullable
    /* renamed from: La */
    public RequestManager m32314La() {
        return this.f12150fa;
    }

    @NonNull
    /* renamed from: Ma */
    public RequestManagerTreeNode m32313Ma() {
        return this.f12147ca;
    }

    /* renamed from: Na */
    public final void m32312Na() {
        SupportRequestManagerFragment supportRequestManagerFragment = this.f12149ea;
        if (supportRequestManagerFragment != null) {
            supportRequestManagerFragment.m32307b(this);
            this.f12149ea = null;
        }
    }

    /* renamed from: a */
    public void m32310a(@Nullable RequestManager requestManager) {
        this.f12150fa = requestManager;
    }

    /* renamed from: b */
    public final void m32307b(SupportRequestManagerFragment supportRequestManagerFragment) {
        this.f12148da.remove(supportRequestManagerFragment);
    }

    /* renamed from: c */
    public final boolean m32306c(@NonNull Fragment fragment) {
        Fragment Ka = m32315Ka();
        while (true) {
            Fragment z = fragment.m38682z();
            if (z == null) {
                return false;
            }
            if (z.equals(Ka)) {
                return true;
            }
            fragment = fragment.m38682z();
        }
    }

    /* renamed from: d */
    public void m32305d(@Nullable Fragment fragment) {
        FragmentManager b;
        this.f12151ga = fragment;
        if (fragment != null && fragment.m38707l() != null && (b = m32308b(fragment)) != null) {
            m32311a(fragment.m38707l(), b);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: ja */
    public void mo10742ja() {
        super.mo10742ja();
        this.f12146ba.m32363a();
        m32312Na();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: ma */
    public void mo9091ma() {
        super.mo9091ma();
        this.f12151ga = null;
        m32312Na();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: pa */
    public void mo20962pa() {
        super.mo20962pa();
        this.f12146ba.m32362b();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: qa */
    public void mo19477qa() {
        super.mo19477qa();
        this.f12146ba.m32361c();
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + m32315Ka() + "}";
    }

    @SuppressLint({"ValidFragment"})
    @VisibleForTesting
    public SupportRequestManagerFragment(@NonNull ActivityFragmentLifecycle activityFragmentLifecycle) {
        this.f12147ca = new SupportFragmentRequestManagerTreeNode();
        this.f12148da = new HashSet();
        this.f12146ba = activityFragmentLifecycle;
    }

    @Nullable
    /* renamed from: b */
    public static FragmentManager m32308b(@NonNull Fragment fragment) {
        while (fragment.m38682z() != null) {
            fragment = fragment.m38682z();
        }
        return fragment.m38694t();
    }

    /* renamed from: a */
    public final void m32309a(SupportRequestManagerFragment supportRequestManagerFragment) {
        this.f12148da.add(supportRequestManagerFragment);
    }

    /* renamed from: a */
    public final void m32311a(@NonNull Context context, @NonNull FragmentManager fragmentManager) {
        m32312Na();
        this.f12149ea = Glide.m33215a(context).m33197h().m32333a(fragmentManager);
        if (!equals(this.f12149ea)) {
            this.f12149ea.m32309a(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: a */
    public void mo9105a(Context context) {
        super.mo9105a(context);
        FragmentManager b = m32308b((Fragment) this);
        if (b != null) {
            try {
                m32311a(m38707l(), b);
            } catch (IllegalStateException e) {
                if (Log.isLoggable("SupportRMFragment", 5)) {
                    Log.w("SupportRMFragment", "Unable to register fragment with root", e);
                }
            }
        } else if (Log.isLoggable("SupportRMFragment", 5)) {
            Log.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
        }
    }
}
