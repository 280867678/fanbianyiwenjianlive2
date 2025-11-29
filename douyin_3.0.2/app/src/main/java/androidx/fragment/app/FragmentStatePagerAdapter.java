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

/* renamed from: androidx.fragment.app.l */
/* loaded from: classes.dex */
public abstract class FragmentStatePagerAdapter extends PagerAdapter {
    @Deprecated

    /* renamed from: a */
    public static final int f5123a = 0;

    /* renamed from: b */
    public static final int f5124b = 1;

    /* renamed from: e */
    private static final String f5125e = "FragmentStatePagerAdapt";

    /* renamed from: f */
    private static final boolean f5126f = false;

    /* renamed from: g */
    private final FragmentManager f5127g;

    /* renamed from: h */
    private final int f5128h;

    /* renamed from: i */
    private FragmentTransaction f5129i;

    /* renamed from: j */
    private ArrayList<Fragment.SavedState> f5130j;

    /* renamed from: k */
    private ArrayList<Fragment> f5131k;

    /* renamed from: l */
    private Fragment f5132l;

    @NonNull
    /* renamed from: a */
    public abstract Fragment mo6500a(int i);

    @Deprecated
    public FragmentStatePagerAdapter(@NonNull FragmentManager gVar) {
        this(gVar, 0);
    }

    public FragmentStatePagerAdapter(@NonNull FragmentManager gVar, int i) {
        this.f5129i = null;
        this.f5130j = new ArrayList<>();
        this.f5131k = new ArrayList<>();
        this.f5132l = null;
        this.f5127g = gVar;
        this.f5128h = i;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public void mo31099a(@NonNull ViewGroup viewGroup) {
        if (viewGroup.getId() == -1) {
            throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NonNull
    /* renamed from: a */
    public Object mo4053a(@NonNull ViewGroup viewGroup, int i) {
        Fragment.SavedState savedState;
        Fragment fragment;
        if (this.f5131k.size() > i && (fragment = this.f5131k.get(i)) != null) {
            return fragment;
        }
        if (this.f5129i == null) {
            this.f5129i = this.f5127g.mo33999a();
        }
        Fragment a = mo6500a(i);
        if (this.f5130j.size() > i && (savedState = this.f5130j.get(i)) != null) {
            a.setInitialSavedState(savedState);
        }
        while (this.f5131k.size() <= i) {
            this.f5131k.add(null);
        }
        a.setMenuVisibility(false);
        if (this.f5128h == 0) {
            a.setUserVisibleHint(false);
        }
        this.f5131k.set(i, a);
        this.f5129i.m33851a(viewGroup.getId(), a);
        if (this.f5128h == 1) {
            this.f5129i.mo33846a(a, Lifecycle.State.STARTED);
        }
        return a;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public void mo4052a(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f5129i == null) {
            this.f5129i = this.f5127g.mo33999a();
        }
        while (this.f5130j.size() <= i) {
            this.f5130j.add(null);
        }
        this.f5130j.set(i, fragment.isAdded() ? this.f5127g.mo33983a(fragment) : null);
        this.f5131k.set(i, null);
        this.f5129i.mo33847a(fragment);
        if (fragment == this.f5132l) {
            this.f5132l = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public void mo8465b(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f5132l;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (this.f5128h == 1) {
                    if (this.f5129i == null) {
                        this.f5129i = this.f5127g.mo33999a();
                    }
                    this.f5129i.mo33846a(this.f5132l, Lifecycle.State.STARTED);
                } else {
                    this.f5132l.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (this.f5128h == 1) {
                if (this.f5129i == null) {
                    this.f5129i = this.f5127g.mo33999a();
                }
                this.f5129i.mo33846a(fragment, Lifecycle.State.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.f5132l = fragment;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public void mo31095b(@NonNull ViewGroup viewGroup) {
        FragmentTransaction mVar = this.f5129i;
        if (mVar != null) {
            mVar.mo33823j();
            this.f5129i = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public boolean mo4054a(@NonNull View view, @NonNull Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    /* renamed from: a */
    public Parcelable mo31105a() {
        Bundle bundle;
        if (this.f5130j.size() > 0) {
            bundle = new Bundle();
            Fragment.SavedState[] savedStateArr = new Fragment.SavedState[this.f5130j.size()];
            this.f5130j.toArray(savedStateArr);
            bundle.putParcelableArray("states", savedStateArr);
        } else {
            bundle = null;
        }
        for (int i = 0; i < this.f5131k.size(); i++) {
            Fragment fragment = this.f5131k.get(i);
            if (fragment != null && fragment.isAdded()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.f5127g.mo33990a(bundle, "f" + i, fragment);
            }
        }
        return bundle;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public void mo31103a(@Nullable Parcelable parcelable, @Nullable ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            this.f5130j.clear();
            this.f5131k.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    this.f5130j.add((Fragment.SavedState) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int parseInt = Integer.parseInt(str.substring(1));
                    Fragment a = this.f5127g.mo33991a(bundle, str);
                    if (a != null) {
                        while (this.f5131k.size() <= parseInt) {
                            this.f5131k.add(null);
                        }
                        a.setMenuVisibility(false);
                        this.f5131k.set(parseInt, a);
                    } else {
                        Log.w(f5125e, "Bad fragment at key " + str);
                    }
                }
            }
        }
    }
}
