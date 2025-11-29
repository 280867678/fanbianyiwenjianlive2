package com.shizhefei.view.indicator;

import android.os.Bundle;
import android.os.Parcelable;
import android.support.p025v4.app.Fragment;
import android.support.p025v4.app.FragmentManager;
import android.support.p025v4.app.FragmentTransaction;
import android.support.p025v4.view.PagerAdapter;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.shizhefei.view.indicator.a */
/* loaded from: classes.dex */
public abstract class FragmentListPageAdapter extends PagerAdapter {

    /* renamed from: a */
    private final FragmentManager f17861a;

    /* renamed from: b */
    private FragmentTransaction f17862b = null;

    /* renamed from: c */
    private SparseArray<Fragment.C0260d> f17863c = new SparseArray<>();

    /* renamed from: d */
    private SparseArray<Fragment> f17864d = new SparseArray<>();

    /* renamed from: e */
    private Fragment f17865e = null;

    /* renamed from: a */
    public abstract Fragment mo6416a(int i);

    @Override // android.support.p025v4.view.PagerAdapter
    public void startUpdate(ViewGroup viewGroup) {
    }

    public FragmentListPageAdapter(FragmentManager jVar) {
        this.f17861a = jVar;
    }

    /* renamed from: b */
    public Fragment m6439b(int i) {
        return this.f17864d.get(i);
    }

    /* renamed from: a */
    public Fragment m6440a() {
        return this.f17865e;
    }

    @Override // android.support.p025v4.view.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        Fragment fVar = this.f17864d.get(i);
        if (fVar != null) {
            return fVar;
        }
        if (this.f17862b == null) {
            this.f17862b = this.f17861a.mo24729a();
        }
        Fragment a = mo6416a(i);
        Fragment.C0260d dVar = this.f17863c.get(i);
        if (dVar != null) {
            a.setInitialSavedState(dVar);
        }
        a.setMenuVisibility(false);
        a.setUserVisibleHint(false);
        this.f17864d.put(i, a);
        this.f17862b.mo24605a(viewGroup.getId(), a);
        return a;
    }

    @Override // android.support.p025v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        Fragment fVar = (Fragment) obj;
        if (this.f17862b == null) {
            this.f17862b = this.f17861a.mo24729a();
        }
        this.f17863c.put(i, this.f17861a.mo24715a(fVar));
        this.f17864d.remove(i);
        this.f17862b.mo24603a(fVar);
    }

    @Override // android.support.p025v4.view.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        Fragment fVar = (Fragment) obj;
        Fragment fVar2 = this.f17865e;
        if (fVar != fVar2) {
            if (fVar2 != null) {
                fVar2.setMenuVisibility(false);
                this.f17865e.setUserVisibleHint(false);
            }
            if (fVar != null) {
                fVar.setMenuVisibility(true);
                fVar.setUserVisibleHint(true);
            }
            this.f17865e = fVar;
        }
    }

    @Override // android.support.p025v4.view.PagerAdapter
    public void finishUpdate(ViewGroup viewGroup) {
        FragmentTransaction qVar = this.f17862b;
        if (qVar != null) {
            qVar.mo24596d();
            this.f17862b = null;
            this.f17861a.mo24688b();
        }
    }

    @Override // android.support.p025v4.view.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // android.support.p025v4.view.PagerAdapter
    public Parcelable saveState() {
        Bundle bundle;
        if (this.f17863c.size() > 0) {
            bundle = new Bundle();
            bundle.putSparseParcelableArray("states", this.f17863c.clone());
        } else {
            bundle = null;
        }
        int size = this.f17864d.size();
        for (int i = 0; i < size; i++) {
            int keyAt = this.f17864d.keyAt(i);
            Fragment valueAt = this.f17864d.valueAt(i);
            if (valueAt != null && valueAt.isAdded()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.f17861a.mo24719a(bundle, "f" + keyAt, valueAt);
            }
        }
        return bundle;
    }

    @Override // android.support.p025v4.view.PagerAdapter
    public void restoreState(Parcelable parcelable, ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            this.f17863c.clear();
            this.f17864d.clear();
            if (bundle.containsKey("states")) {
                this.f17863c = bundle.getSparseParcelableArray("states");
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int parseInt = Integer.parseInt(str.substring(1));
                    Fragment a = this.f17861a.mo24720a(bundle, str);
                    if (a != null) {
                        a.setMenuVisibility(false);
                        this.f17864d.put(parseInt, a);
                    }
                }
            }
        }
    }
}
