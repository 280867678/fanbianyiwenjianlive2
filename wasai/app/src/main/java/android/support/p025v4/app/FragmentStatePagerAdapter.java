package android.support.p025v4.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.support.p025v4.app.Fragment;
import android.support.p025v4.view.PagerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* renamed from: android.support.v4.app.p */
/* loaded from: classes.dex */
public abstract class FragmentStatePagerAdapter extends PagerAdapter {

    /* renamed from: a */
    private final FragmentManager f1760a;

    /* renamed from: b */
    private FragmentTransaction f1761b = null;

    /* renamed from: c */
    private ArrayList<Fragment.C0260d> f1762c = new ArrayList<>();

    /* renamed from: d */
    private ArrayList<Fragment> f1763d = new ArrayList<>();

    /* renamed from: e */
    private Fragment f1764e = null;

    /* renamed from: a */
    public abstract Fragment mo4300a(int i);

    public FragmentStatePagerAdapter(FragmentManager jVar) {
        this.f1760a = jVar;
    }

    @Override // android.support.p025v4.view.PagerAdapter
    public void startUpdate(ViewGroup viewGroup) {
        if (viewGroup.getId() == -1) {
            throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
        }
    }

    @Override // android.support.p025v4.view.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        Fragment.C0260d dVar;
        Fragment fVar;
        if (this.f1763d.size() > i && (fVar = this.f1763d.get(i)) != null) {
            return fVar;
        }
        if (this.f1761b == null) {
            this.f1761b = this.f1760a.mo24729a();
        }
        Fragment a = mo4300a(i);
        if (this.f1762c.size() > i && (dVar = this.f1762c.get(i)) != null) {
            a.setInitialSavedState(dVar);
        }
        while (this.f1763d.size() <= i) {
            this.f1763d.add(null);
        }
        a.setMenuVisibility(false);
        a.setUserVisibleHint(false);
        this.f1763d.set(i, a);
        this.f1761b.mo24605a(viewGroup.getId(), a);
        return a;
    }

    @Override // android.support.p025v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        Fragment fVar = (Fragment) obj;
        if (this.f1761b == null) {
            this.f1761b = this.f1760a.mo24729a();
        }
        while (this.f1762c.size() <= i) {
            this.f1762c.add(null);
        }
        this.f1762c.set(i, fVar.isAdded() ? this.f1760a.mo24715a(fVar) : null);
        this.f1763d.set(i, null);
        this.f1761b.mo24603a(fVar);
    }

    @Override // android.support.p025v4.view.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        Fragment fVar = (Fragment) obj;
        Fragment fVar2 = this.f1764e;
        if (fVar != fVar2) {
            if (fVar2 != null) {
                fVar2.setMenuVisibility(false);
                this.f1764e.setUserVisibleHint(false);
            }
            fVar.setMenuVisibility(true);
            fVar.setUserVisibleHint(true);
            this.f1764e = fVar;
        }
    }

    @Override // android.support.p025v4.view.PagerAdapter
    public void finishUpdate(ViewGroup viewGroup) {
        FragmentTransaction qVar = this.f1761b;
        if (qVar != null) {
            qVar.mo24594f();
            this.f1761b = null;
        }
    }

    @Override // android.support.p025v4.view.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // android.support.p025v4.view.PagerAdapter
    public Parcelable saveState() {
        Bundle bundle;
        if (this.f1762c.size() > 0) {
            bundle = new Bundle();
            Fragment.C0260d[] dVarArr = new Fragment.C0260d[this.f1762c.size()];
            this.f1762c.toArray(dVarArr);
            bundle.putParcelableArray("states", dVarArr);
        } else {
            bundle = null;
        }
        for (int i = 0; i < this.f1763d.size(); i++) {
            Fragment fVar = this.f1763d.get(i);
            if (fVar != null && fVar.isAdded()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.f1760a.mo24719a(bundle, "f" + i, fVar);
            }
        }
        return bundle;
    }

    @Override // android.support.p025v4.view.PagerAdapter
    public void restoreState(Parcelable parcelable, ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            this.f1762c.clear();
            this.f1763d.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    this.f1762c.add((Fragment.C0260d) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int parseInt = Integer.parseInt(str.substring(1));
                    Fragment a = this.f1760a.mo24720a(bundle, str);
                    if (a != null) {
                        while (this.f1763d.size() <= parseInt) {
                            this.f1763d.add(null);
                        }
                        a.setMenuVisibility(false);
                        this.f1763d.set(parseInt, a);
                    } else {
                        Log.w("FragmentStatePagerAdapt", "Bad fragment at key " + str);
                    }
                }
            }
        }
    }
}
