package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AbstractC0605e;
import androidx.viewpager.widget.AbstractC0817a;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.p */
/* loaded from: classes.dex */
public abstract class AbstractC0566p extends AbstractC0817a {

    /* renamed from: c */
    private final AbstractC0546j f3168c;

    /* renamed from: d */
    private final int f3169d;

    /* renamed from: e */
    private AbstractC0568r f3170e;

    /* renamed from: f */
    private ArrayList<Fragment.C0521g> f3171f;

    /* renamed from: g */
    private ArrayList<Fragment> f3172g;

    /* renamed from: h */
    private Fragment f3173h;

    /* renamed from: i */
    private boolean f3174i;

    @Deprecated
    public AbstractC0566p(AbstractC0546j abstractC0546j) {
        this(abstractC0546j, 0);
    }

    public AbstractC0566p(AbstractC0546j abstractC0546j, int i) {
        this.f3170e = null;
        this.f3171f = new ArrayList<>();
        this.f3172g = new ArrayList<>();
        this.f3173h = null;
        this.f3168c = abstractC0546j;
        this.f3169d = i;
    }

    @Override // androidx.viewpager.widget.AbstractC0817a
    /* renamed from: b */
    public void mo3440b(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f3170e == null) {
            this.f3170e = this.f3168c.mo3359i();
        }
        while (this.f3171f.size() <= i) {
            this.f3171f.add(null);
        }
        this.f3171f.set(i, fragment.isAdded() ? this.f3168c.mo3337T0(fragment) : null);
        this.f3172g.set(i, null);
        this.f3170e.mo3240p(fragment);
        if (fragment.equals(this.f3173h)) {
            this.f3173h = null;
        }
    }

    @Override // androidx.viewpager.widget.AbstractC0817a
    /* renamed from: d */
    public void mo3441d(ViewGroup viewGroup) {
        AbstractC0568r abstractC0568r = this.f3170e;
        if (abstractC0568r != null) {
            if (!this.f3174i) {
                try {
                    this.f3174i = true;
                    abstractC0568r.mo3236k();
                } finally {
                    this.f3174i = false;
                }
            }
            this.f3170e = null;
        }
    }

    @Override // androidx.viewpager.widget.AbstractC0817a
    /* renamed from: j */
    public Object mo3442j(ViewGroup viewGroup, int i) {
        Fragment.C0521g c0521g;
        Fragment fragment;
        if (this.f3172g.size() <= i || (fragment = this.f3172g.get(i)) == null) {
            if (this.f3170e == null) {
                this.f3170e = this.f3168c.mo3359i();
            }
            Fragment mo3448v = mo3448v(i);
            if (this.f3171f.size() > i && (c0521g = this.f3171f.get(i)) != null) {
                mo3448v.setInitialSavedState(c0521g);
            }
            while (this.f3172g.size() <= i) {
                this.f3172g.add(null);
            }
            mo3448v.setMenuVisibility(false);
            if (this.f3169d == 0) {
                mo3448v.setUserVisibleHint(false);
            }
            this.f3172g.set(i, mo3448v);
            this.f3170e.mo3469b(viewGroup.getId(), mo3448v);
            if (this.f3169d == 1) {
                this.f3170e.mo3241s(mo3448v, AbstractC0605e.EnumC0607b.STARTED);
            }
            return mo3448v;
        }
        return fragment;
    }

    @Override // androidx.viewpager.widget.AbstractC0817a
    /* renamed from: k */
    public boolean mo3443k(View view, Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // androidx.viewpager.widget.AbstractC0817a
    /* renamed from: n */
    public void mo3444n(Parcelable parcelable, ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            this.f3171f.clear();
            this.f3172g.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    this.f3171f.add((Fragment.C0521g) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int parseInt = Integer.parseInt(str.substring(1));
                    Fragment mo3353e0 = this.f3168c.mo3353e0(bundle, str);
                    if (mo3353e0 != null) {
                        while (this.f3172g.size() <= parseInt) {
                            this.f3172g.add(null);
                        }
                        mo3353e0.setMenuVisibility(false);
                        this.f3172g.set(parseInt, mo3353e0);
                    } else {
                        Log.w("FragmentStatePagerAdapt", "Bad fragment at key " + str);
                    }
                }
            }
        }
    }

    @Override // androidx.viewpager.widget.AbstractC0817a
    /* renamed from: o */
    public Parcelable mo3445o() {
        Bundle bundle;
        if (this.f3171f.size() > 0) {
            bundle = new Bundle();
            Fragment.C0521g[] c0521gArr = new Fragment.C0521g[this.f3171f.size()];
            this.f3171f.toArray(c0521gArr);
            bundle.putParcelableArray("states", c0521gArr);
        } else {
            bundle = null;
        }
        for (int i = 0; i < this.f3172g.size(); i++) {
            Fragment fragment = this.f3172g.get(i);
            if (fragment != null && fragment.isAdded()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.f3168c.mo3327K0(bundle, "f" + i, fragment);
            }
        }
        return bundle;
    }

    @Override // androidx.viewpager.widget.AbstractC0817a
    /* renamed from: q */
    public void mo3446q(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f3173h;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (this.f3169d == 1) {
                    if (this.f3170e == null) {
                        this.f3170e = this.f3168c.mo3359i();
                    }
                    this.f3170e.mo3241s(this.f3173h, AbstractC0605e.EnumC0607b.STARTED);
                } else {
                    this.f3173h.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (this.f3169d == 1) {
                if (this.f3170e == null) {
                    this.f3170e = this.f3168c.mo3359i();
                }
                this.f3170e.mo3241s(fragment, AbstractC0605e.EnumC0607b.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.f3173h = fragment;
        }
    }

    @Override // androidx.viewpager.widget.AbstractC0817a
    /* renamed from: t */
    public void mo3447t(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }

    /* renamed from: v */
    public abstract Fragment mo3448v(int i);
}
