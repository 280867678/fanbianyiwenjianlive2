package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.bumptech.glide.ComponentCallbacks2C3492l;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class SupportRequestManagerFragment extends Fragment {

    /* renamed from: a */
    private final C3854a f14704a;

    /* renamed from: b */
    private final AbstractC3875q f14705b;

    /* renamed from: c */
    private final Set<SupportRequestManagerFragment> f14706c;

    /* renamed from: d */
    private SupportRequestManagerFragment f14707d;

    /* renamed from: e */
    private ComponentCallbacks2C3492l f14708e;

    /* renamed from: f */
    private Fragment f14709f;

    /* renamed from: com.bumptech.glide.manager.SupportRequestManagerFragment$a */
    /* loaded from: classes.dex */
    private class C3853a implements AbstractC3875q {
        C3853a() {
        }

        @Override // com.bumptech.glide.manager.AbstractC3875q
        /* renamed from: a */
        public Set<ComponentCallbacks2C3492l> mo13268a() {
            Set<SupportRequestManagerFragment> m13326J = SupportRequestManagerFragment.this.m13326J();
            HashSet hashSet = new HashSet(m13326J.size());
            for (SupportRequestManagerFragment supportRequestManagerFragment : m13326J) {
                if (supportRequestManagerFragment.m13323M() != null) {
                    hashSet.add(supportRequestManagerFragment.m13323M());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + SupportRequestManagerFragment.this + "}";
        }
    }

    public SupportRequestManagerFragment() {
        this(new C3854a());
    }

    @SuppressLint({"ValidFragment"})
    public SupportRequestManagerFragment(C3854a c3854a) {
        this.f14705b = new C3853a();
        this.f14706c = new HashSet();
        this.f14704a = c3854a;
    }

    /* renamed from: I */
    private void m13327I(SupportRequestManagerFragment supportRequestManagerFragment) {
        this.f14706c.add(supportRequestManagerFragment);
    }

    /* renamed from: L */
    private Fragment m13324L() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f14709f;
    }

    /* renamed from: O */
    private static AbstractC0557j m13321O(Fragment fragment) {
        while (fragment.getParentFragment() != null) {
            fragment = fragment.getParentFragment();
        }
        return fragment.getFragmentManager();
    }

    /* renamed from: P */
    private boolean m13320P(Fragment fragment) {
        Fragment m13324L = m13324L();
        while (true) {
            Fragment parentFragment = fragment.getParentFragment();
            if (parentFragment != null) {
                if (parentFragment.equals(m13324L)) {
                    return true;
                }
                fragment = fragment.getParentFragment();
            } else {
                return false;
            }
        }
    }

    /* renamed from: Q */
    private void m13319Q(Context context, AbstractC0557j abstractC0557j) {
        m13315U();
        SupportRequestManagerFragment m13273s = ComponentCallbacks2C3436c.m14189d(context).m14181l().m13273s(abstractC0557j);
        this.f14707d = m13273s;
        if (!equals(m13273s)) {
            this.f14707d.m13327I(this);
        }
    }

    /* renamed from: R */
    private void m13318R(SupportRequestManagerFragment supportRequestManagerFragment) {
        this.f14706c.remove(supportRequestManagerFragment);
    }

    /* renamed from: U */
    private void m13315U() {
        SupportRequestManagerFragment supportRequestManagerFragment = this.f14707d;
        if (supportRequestManagerFragment != null) {
            supportRequestManagerFragment.m13318R(this);
            this.f14707d = null;
        }
    }

    /* renamed from: J */
    Set<SupportRequestManagerFragment> m13326J() {
        SupportRequestManagerFragment supportRequestManagerFragment = this.f14707d;
        if (supportRequestManagerFragment == null) {
            return Collections.emptySet();
        }
        if (equals(supportRequestManagerFragment)) {
            return Collections.unmodifiableSet(this.f14706c);
        }
        HashSet hashSet = new HashSet();
        for (SupportRequestManagerFragment supportRequestManagerFragment2 : this.f14707d.m13326J()) {
            if (m13320P(supportRequestManagerFragment2.m13324L())) {
                hashSet.add(supportRequestManagerFragment2);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: K */
    public C3854a m13325K() {
        return this.f14704a;
    }

    /* renamed from: M */
    public ComponentCallbacks2C3492l m13323M() {
        return this.f14708e;
    }

    /* renamed from: N */
    public AbstractC3875q m13322N() {
        return this.f14705b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: S */
    public void m13317S(Fragment fragment) {
        AbstractC0557j m13321O;
        this.f14709f = fragment;
        if (fragment == null || fragment.getContext() == null || (m13321O = m13321O(fragment)) == null) {
            return;
        }
        m13319Q(fragment.getContext(), m13321O);
    }

    /* renamed from: T */
    public void m13316T(ComponentCallbacks2C3492l componentCallbacks2C3492l) {
        this.f14708e = componentCallbacks2C3492l;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        AbstractC0557j m13321O = m13321O(this);
        if (m13321O == null) {
            if (!Log.isLoggable("SupportRMFragment", 5)) {
                return;
            }
            Log.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
            return;
        }
        try {
            m13319Q(getContext(), m13321O);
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
        this.f14704a.m13314c();
        m13315U();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f14709f = null;
        m13315U();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.f14704a.m13313d();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.f14704a.m13312e();
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + m13324L() + "}";
    }
}
