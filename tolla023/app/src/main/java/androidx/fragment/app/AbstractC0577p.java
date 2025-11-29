package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AbstractC0618e;
import androidx.viewpager.widget.AbstractC0842a;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.p */
/* loaded from: classes.dex */
public abstract class AbstractC0577p extends AbstractC0842a {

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

    @Override // androidx.viewpager.widget.AbstractC0842a
    /* renamed from: b */
    public void mo4975b(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f3171e == null) {
            this.f3171e = this.f3169c.m25198i();
        }
        while (this.f3172f.size() <= i) {
            this.f3172f.add(null);
        }
        this.f3172f.set(i, fragment.isAdded() ? this.f3169c.m25230T0(fragment) : null);
        this.f3173g.set(i, null);
        this.f3171e.mo25085p(fragment);
        if (fragment.equals(this.f3174h)) {
            this.f3174h = null;
        }
    }

    @Override // androidx.viewpager.widget.AbstractC0842a
    /* renamed from: d */
    public void mo23884d(ViewGroup viewGroup) {
        AbstractC0579r abstractC0579r = this.f3171e;
        if (abstractC0579r != null) {
            if (!this.f3175i) {
                try {
                    this.f3175i = true;
                    abstractC0579r.mo25090k();
                } finally {
                    this.f3175i = false;
                }
            }
            this.f3171e = null;
        }
    }

    @Override // androidx.viewpager.widget.AbstractC0842a
    /* renamed from: j */
    public Object mo4972j(ViewGroup viewGroup, int i) {
        Fragment.C0532g c0532g;
        Fragment fragment;
        if (this.f3173g.size() <= i || (fragment = this.f3173g.get(i)) == null) {
            if (this.f3171e == null) {
                this.f3171e = this.f3169c.m25198i();
            }
            Fragment mo5492v = mo5492v(i);
            if (this.f3172f.size() > i && (c0532g = this.f3172f.get(i)) != null) {
                mo5492v.setInitialSavedState(c0532g);
            }
            while (this.f3173g.size() <= i) {
                this.f3173g.add(null);
            }
            mo5492v.setMenuVisibility(false);
            if (this.f3170d == 0) {
                mo5492v.setUserVisibleHint(false);
            }
            this.f3173g.set(i, mo5492v);
            this.f3171e.m25099b(viewGroup.getId(), mo5492v);
            if (this.f3170d == 1) {
                this.f3171e.mo25082s(mo5492v, AbstractC0618e.EnumC0620b.STARTED);
            }
            return mo5492v;
        }
        return fragment;
    }

    @Override // androidx.viewpager.widget.AbstractC0842a
    /* renamed from: k */
    public boolean mo4971k(View view, Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // androidx.viewpager.widget.AbstractC0842a
    /* renamed from: n */
    public void mo23879n(Parcelable parcelable, ClassLoader classLoader) {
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
                    Fragment m25205e0 = this.f3169c.m25205e0(bundle, str);
                    if (m25205e0 != null) {
                        while (this.f3173g.size() <= parseInt) {
                            this.f3173g.add(null);
                        }
                        m25205e0.setMenuVisibility(false);
                        this.f3173g.set(parseInt, m25205e0);
                    } else {
                        Log.w("FragmentStatePagerAdapt", "Bad fragment at key " + str);
                    }
                }
            }
        }
    }

    @Override // androidx.viewpager.widget.AbstractC0842a
    /* renamed from: o */
    public Parcelable mo23878o() {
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
                this.f3169c.m25248K0(bundle, "f" + i, fragment);
            }
        }
        return bundle;
    }

    @Override // androidx.viewpager.widget.AbstractC0842a
    /* renamed from: q */
    public void mo23876q(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f3174h;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (this.f3170d == 1) {
                    if (this.f3171e == null) {
                        this.f3171e = this.f3169c.m25198i();
                    }
                    this.f3171e.mo25082s(this.f3174h, AbstractC0618e.EnumC0620b.STARTED);
                } else {
                    this.f3174h.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (this.f3170d == 1) {
                if (this.f3171e == null) {
                    this.f3171e = this.f3169c.m25198i();
                }
                this.f3171e.mo25082s(fragment, AbstractC0618e.EnumC0620b.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.f3174h = fragment;
        }
    }

    @Override // androidx.viewpager.widget.AbstractC0842a
    /* renamed from: t */
    public void mo23873t(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }

    /* renamed from: v */
    public abstract Fragment mo5492v(int i);
}
