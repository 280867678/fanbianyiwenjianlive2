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
    public static final int f6570a = 0;

    /* renamed from: b */
    public static final int f6571b = 1;

    /* renamed from: e */
    private static final String f6572e = "FragmentStatePagerAdapt";

    /* renamed from: f */
    private static final boolean f6573f = false;

    /* renamed from: g */
    private final FragmentManager f6574g;

    /* renamed from: h */
    private final int f6575h;

    /* renamed from: i */
    private FragmentTransaction f6576i;

    /* renamed from: j */
    private ArrayList<Fragment.SavedState> f6577j;

    /* renamed from: k */
    private ArrayList<Fragment> f6578k;

    /* renamed from: l */
    private Fragment f6579l;

    @NonNull
    /* renamed from: a */
    public abstract Fragment mo6675a(int i);

    @Deprecated
    public FragmentStatePagerAdapter(@NonNull FragmentManager gVar) {
        this(gVar, 0);
    }

    public FragmentStatePagerAdapter(@NonNull FragmentManager gVar, int i) {
        this.f6576i = null;
        this.f6577j = new ArrayList<>();
        this.f6578k = new ArrayList<>();
        this.f6579l = null;
        this.f6574g = gVar;
        this.f6575h = i;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public void mo35084a(@NonNull ViewGroup viewGroup) {
        if (viewGroup.getId() == -1) {
            throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NonNull
    /* renamed from: a */
    public Object mo6277a(@NonNull ViewGroup viewGroup, int i) {
        Fragment.SavedState savedState;
        Fragment fragment;
        if (this.f6578k.size() > i && (fragment = this.f6578k.get(i)) != null) {
            return fragment;
        }
        if (this.f6576i == null) {
            this.f6576i = this.f6574g.mo37677a();
        }
        Fragment a = mo6675a(i);
        if (this.f6577j.size() > i && (savedState = this.f6577j.get(i)) != null) {
            a.setInitialSavedState(savedState);
        }
        while (this.f6578k.size() <= i) {
            this.f6578k.add(null);
        }
        a.setMenuVisibility(false);
        if (this.f6575h == 0) {
            a.setUserVisibleHint(false);
        }
        this.f6578k.set(i, a);
        this.f6576i.m37529a(viewGroup.getId(), a);
        if (this.f6575h == 1) {
            this.f6576i.mo37524a(a, Lifecycle.State.STARTED);
        }
        return a;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public void mo6276a(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f6576i == null) {
            this.f6576i = this.f6574g.mo37677a();
        }
        while (this.f6577j.size() <= i) {
            this.f6577j.add(null);
        }
        this.f6577j.set(i, fragment.isAdded() ? this.f6574g.mo37661a(fragment) : null);
        this.f6578k.set(i, null);
        this.f6576i.mo37525a(fragment);
        if (fragment == this.f6579l) {
            this.f6579l = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public void mo10087b(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f6579l;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (this.f6575h == 1) {
                    if (this.f6576i == null) {
                        this.f6576i = this.f6574g.mo37677a();
                    }
                    this.f6576i.mo37524a(this.f6579l, Lifecycle.State.STARTED);
                } else {
                    this.f6579l.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (this.f6575h == 1) {
                if (this.f6576i == null) {
                    this.f6576i = this.f6574g.mo37677a();
                }
                this.f6576i.mo37524a(fragment, Lifecycle.State.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.f6579l = fragment;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public void mo35080b(@NonNull ViewGroup viewGroup) {
        FragmentTransaction mVar = this.f6576i;
        if (mVar != null) {
            mVar.mo37501j();
            this.f6576i = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public boolean mo6278a(@NonNull View view, @NonNull Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    /* renamed from: a */
    public Parcelable mo35090a() {
        Bundle bundle;
        if (this.f6577j.size() > 0) {
            bundle = new Bundle();
            Fragment.SavedState[] savedStateArr = new Fragment.SavedState[this.f6577j.size()];
            this.f6577j.toArray(savedStateArr);
            bundle.putParcelableArray("states", savedStateArr);
        } else {
            bundle = null;
        }
        for (int i = 0; i < this.f6578k.size(); i++) {
            Fragment fragment = this.f6578k.get(i);
            if (fragment != null && fragment.isAdded()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.f6574g.mo37668a(bundle, "f" + i, fragment);
            }
        }
        return bundle;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public void mo35088a(@Nullable Parcelable parcelable, @Nullable ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            this.f6577j.clear();
            this.f6578k.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    this.f6577j.add((Fragment.SavedState) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int parseInt = Integer.parseInt(str.substring(1));
                    Fragment a = this.f6574g.mo37669a(bundle, str);
                    if (a != null) {
                        while (this.f6578k.size() <= parseInt) {
                            this.f6578k.add(null);
                        }
                        a.setMenuVisibility(false);
                        this.f6578k.set(parseInt, a);
                    } else {
                        Log.w(f6572e, "Bad fragment at key " + str);
                    }
                }
            }
        }
    }
}
