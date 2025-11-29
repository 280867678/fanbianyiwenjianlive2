package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.fragment.app.AbstractC0546j;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.bumptech.glide.ComponentCallbacks2C3474l;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class SupportRequestManagerFragment extends Fragment {

    /* renamed from: a */
    private final C3836a f14698a;

    /* renamed from: b */
    private final AbstractC3857q f14699b;

    /* renamed from: c */
    private final Set<SupportRequestManagerFragment> f14700c;

    /* renamed from: d */
    private SupportRequestManagerFragment f14701d;

    /* renamed from: e */
    private ComponentCallbacks2C3474l f14702e;

    /* renamed from: f */
    private Fragment f14703f;

    /* renamed from: com.bumptech.glide.manager.SupportRequestManagerFragment$a */
    /* loaded from: classes.dex */
    private class C3835a implements AbstractC3857q {
        C3835a() {
        }

        @Override // com.bumptech.glide.manager.AbstractC3857q
        /* renamed from: a */
        public Set<ComponentCallbacks2C3474l> mo13500a() {
            Set<SupportRequestManagerFragment> mo13494J = SupportRequestManagerFragment.this.mo13494J();
            HashSet hashSet = new HashSet(mo13494J.size());
            for (SupportRequestManagerFragment supportRequestManagerFragment : mo13494J) {
                if (supportRequestManagerFragment.mo13496M() != null) {
                    hashSet.add(supportRequestManagerFragment.mo13496M());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + SupportRequestManagerFragment.this + "}";
        }
    }

    public SupportRequestManagerFragment() {
        this(new C3836a());
    }

    @SuppressLint({"ValidFragment"})
    public SupportRequestManagerFragment(C3836a c3836a) {
        this.f14699b = new C3835a();
        this.f14700c = new HashSet();
        this.f14698a = c3836a;
    }

    /* renamed from: I */
    private void m16956I(SupportRequestManagerFragment supportRequestManagerFragment) {
        this.f14700c.add(supportRequestManagerFragment);
    }

    /* renamed from: L */
    private Fragment m16957L() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f14703f;
    }

    /* renamed from: O */
    private static AbstractC0546j m16958O(Fragment fragment) {
        while (fragment.getParentFragment() != null) {
            fragment = fragment.getParentFragment();
        }
        return fragment.getFragmentManager();
    }

    /* renamed from: P */
    private boolean m16959P(Fragment fragment) {
        Fragment m16957L = m16957L();
        while (true) {
            Fragment parentFragment = fragment.getParentFragment();
            if (parentFragment != null) {
                if (parentFragment.equals(m16957L)) {
                    return true;
                }
                fragment = fragment.getParentFragment();
            } else {
                return false;
            }
        }
    }

    /* renamed from: Q */
    private void m16960Q(Context context, AbstractC0546j abstractC0546j) {
        m16962U();
        SupportRequestManagerFragment mo13535s = ComponentCallbacks2C3418c.m15641d(context).mo12720l().mo13535s(abstractC0546j);
        this.f14701d = mo13535s;
        if (!equals(mo13535s)) {
            this.f14701d.m16956I(this);
        }
    }

    /* renamed from: R */
    private void m16961R(SupportRequestManagerFragment supportRequestManagerFragment) {
        this.f14700c.remove(supportRequestManagerFragment);
    }

    /* renamed from: U */
    private void m16962U() {
        SupportRequestManagerFragment supportRequestManagerFragment = this.f14701d;
        if (supportRequestManagerFragment != null) {
            supportRequestManagerFragment.m16961R(this);
            this.f14701d = null;
        }
    }

    /* renamed from: J */
    Set<SupportRequestManagerFragment> mo13494J() {
        SupportRequestManagerFragment supportRequestManagerFragment = this.f14701d;
        if (supportRequestManagerFragment == null) {
            return Collections.emptySet();
        }
        if (equals(supportRequestManagerFragment)) {
            return Collections.unmodifiableSet(this.f14700c);
        }
        HashSet hashSet = new HashSet();
        for (SupportRequestManagerFragment supportRequestManagerFragment2 : this.f14701d.mo13494J()) {
            if (m16959P(supportRequestManagerFragment2.m16957L())) {
                hashSet.add(supportRequestManagerFragment2);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: K */
    public C3836a mo13495K() {
        return this.f14698a;
    }

    /* renamed from: M */
    public ComponentCallbacks2C3474l mo13496M() {
        return this.f14702e;
    }

    /* renamed from: N */
    public AbstractC3857q mo13497N() {
        return this.f14699b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: S */
    public void mo13498S(Fragment fragment) {
        AbstractC0546j m16958O;
        this.f14703f = fragment;
        if (fragment == null || fragment.getContext() == null || (m16958O = m16958O(fragment)) == null) {
            return;
        }
        m16960Q(fragment.getContext(), m16958O);
    }

    /* renamed from: T */
    public void mo13499T(ComponentCallbacks2C3474l componentCallbacks2C3474l) {
        this.f14702e = componentCallbacks2C3474l;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        AbstractC0546j m16958O = m16958O(this);
        if (m16958O == null) {
            if (!Log.isLoggable("SupportRMFragment", 5)) {
                return;
            }
            Log.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
            return;
        }
        try {
            m16960Q(getContext(), m16958O);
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
        this.f14698a.mo13504c();
        m16962U();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f14703f = null;
        m16962U();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.f14698a.mo13505d();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.f14698a.mo13506e();
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + m16957L() + "}";
    }
}
