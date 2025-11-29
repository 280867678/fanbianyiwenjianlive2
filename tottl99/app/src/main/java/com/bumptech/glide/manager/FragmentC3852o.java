package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.util.Log;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.bumptech.glide.ComponentCallbacks2C3474l;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Deprecated
/* renamed from: com.bumptech.glide.manager.o */
/* loaded from: classes.dex */
public class FragmentC3852o extends Fragment {

    /* renamed from: a */
    private final C3836a f14714a;

    /* renamed from: b */
    private final AbstractC3857q f14715b;

    /* renamed from: c */
    private final Set<FragmentC3852o> f14716c;

    /* renamed from: d */
    private ComponentCallbacks2C3474l f14717d;

    /* renamed from: e */
    private FragmentC3852o f14718e;

    /* renamed from: f */
    private Fragment f14719f;

    /* renamed from: com.bumptech.glide.manager.o$a */
    /* loaded from: classes.dex */
    private class C3853a implements AbstractC3857q {
        C3853a() {
        }

        @Override // com.bumptech.glide.manager.AbstractC3857q
        /* renamed from: a */
        public Set<ComponentCallbacks2C3474l> mo13500a() {
            Set<FragmentC3852o> mo13514b = FragmentC3852o.this.mo13514b();
            HashSet hashSet = new HashSet(mo13514b.size());
            for (FragmentC3852o fragmentC3852o : mo13514b) {
                if (fragmentC3852o.mo13516e() != null) {
                    hashSet.add(fragmentC3852o.mo13516e());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + FragmentC3852o.this + "}";
        }
    }

    public FragmentC3852o() {
        this(new C3836a());
    }

    @SuppressLint({"ValidFragment"})
    FragmentC3852o(C3836a c3836a) {
        this.f14715b = new C3853a();
        this.f14716c = new HashSet();
        this.f14714a = c3836a;
    }

    /* renamed from: a */
    private void m16996a(FragmentC3852o fragmentC3852o) {
        this.f14716c.add(fragmentC3852o);
    }

    @TargetApi(17)
    /* renamed from: d */
    private Fragment m16997d() {
        Fragment parentFragment = Build.VERSION.SDK_INT >= 17 ? getParentFragment() : null;
        return parentFragment != null ? parentFragment : this.f14719f;
    }

    @TargetApi(17)
    /* renamed from: g */
    private boolean m16998g(Fragment fragment) {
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
    private void m16999h(Activity activity) {
        m17001l();
        FragmentC3852o mo13534q = ComponentCallbacks2C3418c.m15641d(activity).mo12720l().mo13534q(activity);
        this.f14718e = mo13534q;
        if (!equals(mo13534q)) {
            this.f14718e.m16996a(this);
        }
    }

    /* renamed from: i */
    private void m17000i(FragmentC3852o fragmentC3852o) {
        this.f14716c.remove(fragmentC3852o);
    }

    /* renamed from: l */
    private void m17001l() {
        FragmentC3852o fragmentC3852o = this.f14718e;
        if (fragmentC3852o != null) {
            fragmentC3852o.m17000i(this);
            this.f14718e = null;
        }
    }

    @TargetApi(17)
    /* renamed from: b */
    Set<FragmentC3852o> mo13514b() {
        if (equals(this.f14718e)) {
            return Collections.unmodifiableSet(this.f14716c);
        }
        if (this.f14718e == null || Build.VERSION.SDK_INT < 17) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet();
        for (FragmentC3852o fragmentC3852o : this.f14718e.mo13514b()) {
            if (m16998g(fragmentC3852o.getParentFragment())) {
                hashSet.add(fragmentC3852o);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public C3836a mo13515c() {
        return this.f14714a;
    }

    /* renamed from: e */
    public ComponentCallbacks2C3474l mo13516e() {
        return this.f14717d;
    }

    /* renamed from: f */
    public AbstractC3857q mo13517f() {
        return this.f14715b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void mo13518j(Fragment fragment) {
        this.f14719f = fragment;
        if (fragment == null || fragment.getActivity() == null) {
            return;
        }
        m16999h(fragment.getActivity());
    }

    /* renamed from: k */
    public void mo13519k(ComponentCallbacks2C3474l componentCallbacks2C3474l) {
        this.f14717d = componentCallbacks2C3474l;
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            m16999h(activity);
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
        this.f14714a.mo13504c();
        m17001l();
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        m17001l();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f14714a.mo13505d();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f14714a.mo13506e();
    }

    @Override // android.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + m16997d() + "}";
    }
}
