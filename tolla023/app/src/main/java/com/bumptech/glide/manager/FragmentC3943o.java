package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.util.Log;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.bumptech.glide.ComponentCallbacks2C3565l;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Deprecated
/* renamed from: com.bumptech.glide.manager.o */
/* loaded from: classes.dex */
public class FragmentC3943o extends Fragment {

    /* renamed from: a */
    private final C3927a f14893a;

    /* renamed from: b */
    private final AbstractC3948q f14894b;

    /* renamed from: c */
    private final Set<FragmentC3943o> f14895c;

    /* renamed from: d */
    private ComponentCallbacks2C3565l f14896d;

    /* renamed from: e */
    private FragmentC3943o f14897e;

    /* renamed from: f */
    private Fragment f14898f;

    /* renamed from: com.bumptech.glide.manager.o$a */
    /* loaded from: classes.dex */
    private class C3944a implements AbstractC3948q {
        C3944a() {
        }

        @Override // com.bumptech.glide.manager.AbstractC3948q
        /* renamed from: a */
        public Set<ComponentCallbacks2C3565l> mo14179a() {
            Set<FragmentC3943o> m14213b = FragmentC3943o.this.m14213b();
            HashSet hashSet = new HashSet(m14213b.size());
            for (FragmentC3943o fragmentC3943o : m14213b) {
                if (fragmentC3943o.m14210e() != null) {
                    hashSet.add(fragmentC3943o.m14210e());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + FragmentC3943o.this + "}";
        }
    }

    public FragmentC3943o() {
        this(new C3927a());
    }

    @SuppressLint({"ValidFragment"})
    FragmentC3943o(C3927a c3927a) {
        this.f14894b = new C3944a();
        this.f14895c = new HashSet();
        this.f14893a = c3927a;
    }

    /* renamed from: a */
    private void m14214a(FragmentC3943o fragmentC3943o) {
        this.f14895c.add(fragmentC3943o);
    }

    @TargetApi(17)
    /* renamed from: d */
    private Fragment m14211d() {
        Fragment parentFragment = Build.VERSION.SDK_INT >= 17 ? getParentFragment() : null;
        return parentFragment != null ? parentFragment : this.f14898f;
    }

    @TargetApi(17)
    /* renamed from: g */
    private boolean m14208g(Fragment fragment) {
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
    private void m14207h(Activity activity) {
        m14203l();
        FragmentC3943o m14186q = ComponentCallbacks2C3509c.m15100d(activity).m15092l().m14186q(activity);
        this.f14897e = m14186q;
        if (!equals(m14186q)) {
            this.f14897e.m14214a(this);
        }
    }

    /* renamed from: i */
    private void m14206i(FragmentC3943o fragmentC3943o) {
        this.f14895c.remove(fragmentC3943o);
    }

    /* renamed from: l */
    private void m14203l() {
        FragmentC3943o fragmentC3943o = this.f14897e;
        if (fragmentC3943o != null) {
            fragmentC3943o.m14206i(this);
            this.f14897e = null;
        }
    }

    @TargetApi(17)
    /* renamed from: b */
    Set<FragmentC3943o> m14213b() {
        if (equals(this.f14897e)) {
            return Collections.unmodifiableSet(this.f14895c);
        }
        if (this.f14897e == null || Build.VERSION.SDK_INT < 17) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet();
        for (FragmentC3943o fragmentC3943o : this.f14897e.m14213b()) {
            if (m14208g(fragmentC3943o.getParentFragment())) {
                hashSet.add(fragmentC3943o);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public C3927a m14212c() {
        return this.f14893a;
    }

    /* renamed from: e */
    public ComponentCallbacks2C3565l m14210e() {
        return this.f14896d;
    }

    /* renamed from: f */
    public AbstractC3948q m14209f() {
        return this.f14894b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void m14205j(Fragment fragment) {
        this.f14898f = fragment;
        if (fragment == null || fragment.getActivity() == null) {
            return;
        }
        m14207h(fragment.getActivity());
    }

    /* renamed from: k */
    public void m14204k(ComponentCallbacks2C3565l componentCallbacks2C3565l) {
        this.f14896d = componentCallbacks2C3565l;
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            m14207h(activity);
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
        this.f14893a.m14225c();
        m14203l();
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        m14203l();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f14893a.m14224d();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f14893a.m14223e();
    }

    @Override // android.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + m14211d() + "}";
    }
}
