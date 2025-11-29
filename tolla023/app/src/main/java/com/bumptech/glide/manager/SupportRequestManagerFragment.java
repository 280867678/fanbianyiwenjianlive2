package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.bumptech.glide.ComponentCallbacks2C3565l;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class SupportRequestManagerFragment extends Fragment {

    /* renamed from: a */
    private final C3927a f14877a;

    /* renamed from: b */
    private final AbstractC3948q f14878b;

    /* renamed from: c */
    private final Set<SupportRequestManagerFragment> f14879c;

    /* renamed from: d */
    private SupportRequestManagerFragment f14880d;

    /* renamed from: e */
    private ComponentCallbacks2C3565l f14881e;

    /* renamed from: f */
    private Fragment f14882f;

    /* renamed from: com.bumptech.glide.manager.SupportRequestManagerFragment$a */
    /* loaded from: classes.dex */
    private class C3926a implements AbstractC3948q {
        C3926a() {
        }

        @Override // com.bumptech.glide.manager.AbstractC3948q
        /* renamed from: a */
        public Set<ComponentCallbacks2C3565l> mo14179a() {
            Set<SupportRequestManagerFragment> m14237M = SupportRequestManagerFragment.this.m14237M();
            HashSet hashSet = new HashSet(m14237M.size());
            for (SupportRequestManagerFragment supportRequestManagerFragment : m14237M) {
                if (supportRequestManagerFragment.m14234Q() != null) {
                    hashSet.add(supportRequestManagerFragment.m14234Q());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + SupportRequestManagerFragment.this + "}";
        }
    }

    public SupportRequestManagerFragment() {
        this(new C3927a());
    }

    @SuppressLint({"ValidFragment"})
    public SupportRequestManagerFragment(C3927a c3927a) {
        this.f14878b = new C3926a();
        this.f14879c = new HashSet();
        this.f14877a = c3927a;
    }

    /* renamed from: L */
    private void m14238L(SupportRequestManagerFragment supportRequestManagerFragment) {
        this.f14879c.add(supportRequestManagerFragment);
    }

    /* renamed from: P */
    private Fragment m14235P() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f14882f;
    }

    /* renamed from: T */
    private static AbstractC0557j m14232T(Fragment fragment) {
        while (fragment.getParentFragment() != null) {
            fragment = fragment.getParentFragment();
        }
        return fragment.getFragmentManager();
    }

    /* renamed from: U */
    private boolean m14231U(Fragment fragment) {
        Fragment m14235P = m14235P();
        while (true) {
            Fragment parentFragment = fragment.getParentFragment();
            if (parentFragment != null) {
                if (parentFragment.equals(m14235P)) {
                    return true;
                }
                fragment = fragment.getParentFragment();
            } else {
                return false;
            }
        }
    }

    /* renamed from: V */
    private void m14230V(Context context, AbstractC0557j abstractC0557j) {
        m14226Z();
        SupportRequestManagerFragment m14184s = ComponentCallbacks2C3509c.m15100d(context).m15092l().m14184s(abstractC0557j);
        this.f14880d = m14184s;
        if (!equals(m14184s)) {
            this.f14880d.m14238L(this);
        }
    }

    /* renamed from: W */
    private void m14229W(SupportRequestManagerFragment supportRequestManagerFragment) {
        this.f14879c.remove(supportRequestManagerFragment);
    }

    /* renamed from: Z */
    private void m14226Z() {
        SupportRequestManagerFragment supportRequestManagerFragment = this.f14880d;
        if (supportRequestManagerFragment != null) {
            supportRequestManagerFragment.m14229W(this);
            this.f14880d = null;
        }
    }

    /* renamed from: M */
    Set<SupportRequestManagerFragment> m14237M() {
        SupportRequestManagerFragment supportRequestManagerFragment = this.f14880d;
        if (supportRequestManagerFragment == null) {
            return Collections.emptySet();
        }
        if (equals(supportRequestManagerFragment)) {
            return Collections.unmodifiableSet(this.f14879c);
        }
        HashSet hashSet = new HashSet();
        for (SupportRequestManagerFragment supportRequestManagerFragment2 : this.f14880d.m14237M()) {
            if (m14231U(supportRequestManagerFragment2.m14235P())) {
                hashSet.add(supportRequestManagerFragment2);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: O */
    public C3927a m14236O() {
        return this.f14877a;
    }

    /* renamed from: Q */
    public ComponentCallbacks2C3565l m14234Q() {
        return this.f14881e;
    }

    /* renamed from: S */
    public AbstractC3948q m14233S() {
        return this.f14878b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: X */
    public void m14228X(Fragment fragment) {
        AbstractC0557j m14232T;
        this.f14882f = fragment;
        if (fragment == null || fragment.getContext() == null || (m14232T = m14232T(fragment)) == null) {
            return;
        }
        m14230V(fragment.getContext(), m14232T);
    }

    /* renamed from: Y */
    public void m14227Y(ComponentCallbacks2C3565l componentCallbacks2C3565l) {
        this.f14881e = componentCallbacks2C3565l;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        AbstractC0557j m14232T = m14232T(this);
        if (m14232T == null) {
            if (!Log.isLoggable("SupportRMFragment", 5)) {
                return;
            }
            Log.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
            return;
        }
        try {
            m14230V(getContext(), m14232T);
        } catch (IllegalStateException e) {
            if (!Log.isLoggable("SupportRMFragment", 5)) {
                return;
            }
            Log.w("SupportRMFragment", "Unable to register fragment with root", e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f14877a.m14225c();
        m14226Z();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f14882f = null;
        m14226Z();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.f14877a.m14224d();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.f14877a.m14223e();
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + m14235P() + "}";
    }
}
