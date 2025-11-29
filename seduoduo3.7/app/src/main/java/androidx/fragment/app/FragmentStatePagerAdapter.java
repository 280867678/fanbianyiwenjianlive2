package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager.widget.PagerAdapter;
import java.util.ArrayList;

@Deprecated
/* loaded from: classes.dex */
public abstract class FragmentStatePagerAdapter extends PagerAdapter {

    /* renamed from: c */
    public final FragmentManager f4410c;

    /* renamed from: d */
    public final int f4411d;

    /* renamed from: e */
    public FragmentTransaction f4412e;

    /* renamed from: f */
    public ArrayList<Fragment.SavedState> f4413f;

    /* renamed from: g */
    public ArrayList<Fragment> f4414g;

    /* renamed from: h */
    public Fragment f4415h;

    /* renamed from: i */
    public boolean f4416i;

    @Override // androidx.viewpager.widget.PagerAdapter
    @NonNull
    /* renamed from: a */
    public Object mo8667a(@NonNull ViewGroup viewGroup, int i) {
        Fragment.SavedState savedState;
        Fragment fragment;
        if (this.f4414g.size() > i && (fragment = this.f4414g.get(i)) != null) {
            return fragment;
        }
        if (this.f4412e == null) {
            this.f4412e = this.f4410c.m38549b();
        }
        Fragment e = mo31591e(i);
        if (this.f4413f.size() > i && (savedState = this.f4413f.get(i)) != null) {
            e.m38765a(savedState);
        }
        while (this.f4414g.size() <= i) {
            this.f4414g.add(null);
        }
        e.m38712j(false);
        if (this.f4411d == 0) {
            e.mo14969m(false);
        }
        this.f4414g.set(i, e);
        this.f4412e.m38384a(viewGroup.getId(), e);
        if (this.f4411d == 1) {
            this.f4412e.mo38379a(e, Lifecycle.State.STARTED);
        }
        return e;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public void mo36274b(@NonNull ViewGroup viewGroup) {
        if (viewGroup.getId() == -1) {
            throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
        }
    }

    @NonNull
    /* renamed from: e */
    public abstract Fragment mo31591e(int i);

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public void mo36273b(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f4415h;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.m38712j(false);
                if (this.f4411d == 1) {
                    if (this.f4412e == null) {
                        this.f4412e = this.f4410c.m38549b();
                    }
                    this.f4412e.mo38379a(this.f4415h, Lifecycle.State.STARTED);
                } else {
                    this.f4415h.mo14969m(false);
                }
            }
            fragment.m38712j(true);
            if (this.f4411d == 1) {
                if (this.f4412e == null) {
                    this.f4412e = this.f4410c.m38549b();
                }
                this.f4412e.mo38379a(fragment, Lifecycle.State.RESUMED);
            } else {
                fragment.mo14969m(true);
            }
            this.f4415h = fragment;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public void mo8666a(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f4412e == null) {
            this.f4412e = this.f4410c.m38549b();
        }
        while (this.f4413f.size() <= i) {
            this.f4413f.add(null);
        }
        this.f4413f.set(i, fragment.m38790V() ? this.f4410c.m38486w(fragment) : null);
        this.f4414g.set(i, null);
        this.f4412e.mo38369c(fragment);
        if (fragment.equals(this.f4415h)) {
            this.f4415h = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    /* renamed from: b */
    public Parcelable mo36278b() {
        Bundle bundle;
        if (this.f4413f.size() > 0) {
            bundle = new Bundle();
            Fragment.SavedState[] savedStateArr = new Fragment.SavedState[this.f4413f.size()];
            this.f4413f.toArray(savedStateArr);
            bundle.putParcelableArray("states", savedStateArr);
        } else {
            bundle = null;
        }
        for (int i = 0; i < this.f4414g.size(); i++) {
            Fragment fragment = this.f4414g.get(i);
            if (fragment != null && fragment.m38790V()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.f4410c.m38583a(bundle, "f" + i, fragment);
            }
        }
        return bundle;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public void mo36279a(@NonNull ViewGroup viewGroup) {
        FragmentTransaction fragmentTransaction = this.f4412e;
        if (fragmentTransaction != null) {
            if (!this.f4416i) {
                try {
                    this.f4416i = true;
                    fragmentTransaction.mo38368d();
                } finally {
                    this.f4416i = false;
                }
            }
            this.f4412e = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public boolean mo8668a(@NonNull View view, @NonNull Object obj) {
        return ((Fragment) obj).m38794R() == view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public void mo36283a(@Nullable Parcelable parcelable, @Nullable ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            this.f4413f.clear();
            this.f4414g.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    this.f4413f.add((Fragment.SavedState) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int parseInt = Integer.parseInt(str.substring(1));
                    Fragment a = this.f4410c.m38584a(bundle, str);
                    if (a != null) {
                        while (this.f4414g.size() <= parseInt) {
                            this.f4414g.add(null);
                        }
                        a.m38712j(false);
                        this.f4414g.set(parseInt, a);
                    } else {
                        Log.w("FragmentStatePagerAdapt", "Bad fragment at key " + str);
                    }
                }
            }
        }
    }
}
