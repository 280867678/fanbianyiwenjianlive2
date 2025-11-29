package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AbstractC0618e;
import androidx.viewpager.widget.AbstractC0834a;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.p */
/* loaded from: classes.dex */
public abstract class AbstractC0577p extends AbstractC0834a {

    /* renamed from: c */
    private final AbstractC0557j f3169c;

    /* renamed from: d */
    private final int f3170d;

    /* renamed from: e */
    private AbstractC0579r f3171e;

    /* renamed from: f */
    private ArrayList<Fragment.C0532g> f3172f;

    /* renamed from: g */
    private ArrayList<Fragment> f3173g;

    /* renamed from: h */
    private Fragment f3174h;

    /* renamed from: i */
    private boolean f3175i;

    @Deprecated
    public AbstractC0577p(AbstractC0557j abstractC0557j) {
        this(abstractC0557j, 0);
    }

    public AbstractC0577p(AbstractC0557j abstractC0557j, int i) {
        this.f3171e = null;
        this.f3172f = new ArrayList<>();
        this.f3173g = new ArrayList<>();
        this.f3174h = null;
        this.f3169c = abstractC0557j;
        this.f3170d = i;
    }

    @Override // androidx.viewpager.widget.AbstractC0834a
    /* renamed from: b */
    public void mo4848b(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f3171e == null) {
            this.f3171e = this.f3169c.m24163i();
        }
        while (this.f3172f.size() <= i) {
            this.f3172f.add(null);
        }
        this.f3172f.set(i, fragment.isAdded() ? this.f3169c.m24195T0(fragment) : null);
        this.f3173g.set(i, null);
        this.f3171e.mo24050p(fragment);
        if (fragment.equals(this.f3174h)) {
            this.f3174h = null;
        }
    }

    @Override // androidx.viewpager.widget.AbstractC0834a
    /* renamed from: d */
    public void mo22839d(ViewGroup viewGroup) {
        AbstractC0579r abstractC0579r = this.f3171e;
        if (abstractC0579r != null) {
            if (!this.f3175i) {
                try {
                    this.f3175i = true;
                    abstractC0579r.mo24055k();
                } finally {
                    this.f3175i = false;
                }
            }
            this.f3171e = null;
        }
    }

    @Override // androidx.viewpager.widget.AbstractC0834a
    /* renamed from: j */
    public Object mo4845j(ViewGroup viewGroup, int i) {
        Fragment.C0532g c0532g;
        Fragment fragment;
        if (this.f3173g.size() <= i || (fragment = this.f3173g.get(i)) == null) {
            if (this.f3171e == null) {
                this.f3171e = this.f3169c.m24163i();
            }
            Fragment mo5361v = mo5361v(i);
            if (this.f3172f.size() > i && (c0532g = this.f3172f.get(i)) != null) {
                mo5361v.setInitialSavedState(c0532g);
            }
            while (this.f3173g.size() <= i) {
                this.f3173g.add(null);
            }
            mo5361v.setMenuVisibility(false);
            if (this.f3170d == 0) {
                mo5361v.setUserVisibleHint(false);
            }
            this.f3173g.set(i, mo5361v);
            this.f3171e.m24064b(viewGroup.getId(), mo5361v);
            if (this.f3170d == 1) {
                this.f3171e.mo24047s(mo5361v, AbstractC0618e.EnumC0620b.STARTED);
            }
            return mo5361v;
        }
        return fragment;
    }

    @Override // androidx.viewpager.widget.AbstractC0834a
    /* renamed from: k */
    public boolean mo4844k(View view, Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // androidx.viewpager.widget.AbstractC0834a
    /* renamed from: n */
    public void mo22834n(Parcelable parcelable, ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            this.f3172f.clear();
            this.f3173g.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    this.f3172f.add((Fragment.C0532g) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int parseInt = Integer.parseInt(str.substring(1));
                    Fragment m24170e0 = this.f3169c.m24170e0(bundle, str);
                    if (m24170e0 != null) {
                        while (this.f3173g.size() <= parseInt) {
                            this.f3173g.add(null);
                        }
                        m24170e0.setMenuVisibility(false);
                        this.f3173g.set(parseInt, m24170e0);
                    } else {
                        Log.w("FragmentStatePagerAdapt", "Bad fragment at key " + str);
                    }
                }
            }
        }
    }

    @Override // androidx.viewpager.widget.AbstractC0834a
    /* renamed from: o */
    public Parcelable mo22833o() {
        Bundle bundle;
        if (this.f3172f.size() > 0) {
            bundle = new Bundle();
            Fragment.C0532g[] c0532gArr = new Fragment.C0532g[this.f3172f.size()];
            this.f3172f.toArray(c0532gArr);
            bundle.putParcelableArray("states", c0532gArr);
        } else {
            bundle = null;
        }
        for (int i = 0; i < this.f3173g.size(); i++) {
            Fragment fragment = this.f3173g.get(i);
            if (fragment != null && fragment.isAdded()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.f3169c.m24213K0(bundle, "f" + i, fragment);
            }
        }
        return bundle;
    }

    @Override // androidx.viewpager.widget.AbstractC0834a
    /* renamed from: q */
    public void mo22831q(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f3174h;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (this.f3170d == 1) {
                    if (this.f3171e == null) {
                        this.f3171e = this.f3169c.m24163i();
                    }
                    this.f3171e.mo24047s(this.f3174h, AbstractC0618e.EnumC0620b.STARTED);
                } else {
                    this.f3174h.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (this.f3170d == 1) {
                if (this.f3171e == null) {
                    this.f3171e = this.f3169c.m24163i();
                }
                this.f3171e.mo24047s(fragment, AbstractC0618e.EnumC0620b.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.f3174h = fragment;
        }
    }

    @Override // androidx.viewpager.widget.AbstractC0834a
    /* renamed from: t */
    public void mo22828t(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }

    /* renamed from: v */
    public abstract Fragment mo5361v(int i);
}
