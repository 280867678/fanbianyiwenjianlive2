package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.util.Log;
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.bumptech.glide.ComponentCallbacks2C3492l;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Deprecated
/* renamed from: com.bumptech.glide.manager.o */
/* loaded from: classes.dex */
public class FragmentC3870o extends Fragment {

    /* renamed from: a */
    private final C3854a f14720a;

    /* renamed from: b */
    private final AbstractC3875q f14721b;

    /* renamed from: c */
    private final Set<FragmentC3870o> f14722c;

    /* renamed from: d */
    private ComponentCallbacks2C3492l f14723d;

    /* renamed from: e */
    private FragmentC3870o f14724e;

    /* renamed from: f */
    private Fragment f14725f;

    /* renamed from: com.bumptech.glide.manager.o$a */
    /* loaded from: classes.dex */
    private class C3871a implements AbstractC3875q {
        C3871a() {
        }

        @Override // com.bumptech.glide.manager.AbstractC3875q
        /* renamed from: a */
        public Set<ComponentCallbacks2C3492l> mo13268a() {
            Set<FragmentC3870o> m13302b = FragmentC3870o.this.m13302b();
            HashSet hashSet = new HashSet(m13302b.size());
            for (FragmentC3870o fragmentC3870o : m13302b) {
                if (fragmentC3870o.m13299e() != null) {
                    hashSet.add(fragmentC3870o.m13299e());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + FragmentC3870o.this + "}";
        }
    }

    public FragmentC3870o() {
        this(new C3854a());
    }

    @SuppressLint({"ValidFragment"})
    FragmentC3870o(C3854a c3854a) {
        this.f14721b = new C3871a();
        this.f14722c = new HashSet();
        this.f14720a = c3854a;
    }

    /* renamed from: a */
    private void m13303a(FragmentC3870o fragmentC3870o) {
        this.f14722c.add(fragmentC3870o);
    }

    @TargetApi(17)
    /* renamed from: d */
    private Fragment m13300d() {
        Fragment parentFragment = Build.VERSION.SDK_INT >= 17 ? getParentFragment() : null;
        return parentFragment != null ? parentFragment : this.f14725f;
    }

    @TargetApi(17)
    /* renamed from: g */
    private boolean m13297g(Fragment fragment) {
        Fragment parentFragment = getParentFragment();
        while (true) {
            Fragment parentFragment2 = fragment.getParentFragment();
            if (parentFragment2 != null) {
                if (parentFragment2.equals(parentFragment)) {
                    return true;
                }
                fragment = fragment.getParentFragment();
            } else {
                return false;
            }
        }
    }

    /* renamed from: h */
    private void m13296h(Activity activity) {
        m13292l();
        FragmentC3870o m13275q = ComponentCallbacks2C3436c.m14189d(activity).m14181l().m13275q(activity);
        this.f14724e = m13275q;
        if (!equals(m13275q)) {
            this.f14724e.m13303a(this);
        }
    }

    /* renamed from: i */
    private void m13295i(FragmentC3870o fragmentC3870o) {
        this.f14722c.remove(fragmentC3870o);
    }

    /* renamed from: l */
    private void m13292l() {
        FragmentC3870o fragmentC3870o = this.f14724e;
        if (fragmentC3870o != null) {
            fragmentC3870o.m13295i(this);
            this.f14724e = null;
        }
    }

    @TargetApi(17)
    /* renamed from: b */
    Set<FragmentC3870o> m13302b() {
        if (equals(this.f14724e)) {
            return Collections.unmodifiableSet(this.f14722c);
        }
        if (this.f14724e == null || Build.VERSION.SDK_INT < 17) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet();
        for (FragmentC3870o fragmentC3870o : this.f14724e.m13302b()) {
            if (m13297g(fragmentC3870o.getParentFragment())) {
                hashSet.add(fragmentC3870o);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public C3854a m13301c() {
        return this.f14720a;
    }

    /* renamed from: e */
    public ComponentCallbacks2C3492l m13299e() {
        return this.f14723d;
    }

    /* renamed from: f */
    public AbstractC3875q m13298f() {
        return this.f14721b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void m13294j(Fragment fragment) {
        this.f14725f = fragment;
        if (fragment == null || fragment.getActivity() == null) {
            return;
        }
        m13296h(fragment.getActivity());
    }

    /* renamed from: k */
    public void m13293k(ComponentCallbacks2C3492l componentCallbacks2C3492l) {
        this.f14723d = componentCallbacks2C3492l;
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            m13296h(activity);
        } catch (IllegalStateException e) {
            if (!Log.isLoggable("RMFragment", 5)) {
                return;
            }
            Log.w("RMFragment", "Unable to register fragment with root", e);
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f14720a.m13314c();
        m13292l();
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        m13292l();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f14720a.m13313d();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f14720a.m13312e();
    }

    @Override // android.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + m13300d() + "}";
    }
}
