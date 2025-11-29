package androidx.fragment.app;

import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager.widget.PagerAdapter;

/* renamed from: androidx.fragment.app.k */
/* loaded from: classes.dex */
public abstract class FragmentPagerAdapter extends PagerAdapter {
    @Deprecated

    /* renamed from: a */
    public static final int f6562a = 0;

    /* renamed from: b */
    public static final int f6563b = 1;

    /* renamed from: e */
    private static final String f6564e = "FragmentPagerAdapter";

    /* renamed from: f */
    private static final boolean f6565f = false;

    /* renamed from: g */
    private final FragmentManager f6566g;

    /* renamed from: h */
    private final int f6567h;

    /* renamed from: i */
    private FragmentTransaction f6568i;

    /* renamed from: j */
    private Fragment f6569j;

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    /* renamed from: a */
    public Parcelable mo35090a() {
        return null;
    }

    @NonNull
    /* renamed from: a */
    public abstract Fragment m37534a(int i);

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public void mo35088a(@Nullable Parcelable parcelable, @Nullable ClassLoader classLoader) {
    }

    /* renamed from: b */
    public long m37532b(int i) {
        return i;
    }

    @Deprecated
    public FragmentPagerAdapter(@NonNull FragmentManager gVar) {
        this(gVar, 0);
    }

    public FragmentPagerAdapter(@NonNull FragmentManager gVar, int i) {
        this.f6568i = null;
        this.f6569j = null;
        this.f6566g = gVar;
        this.f6567h = i;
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
        if (this.f6568i == null) {
            this.f6568i = this.f6566g.mo37677a();
        }
        long b = m37532b(i);
        Fragment a = this.f6566g.mo37644a(m37533a(viewGroup.getId(), b));
        if (a != null) {
            this.f6568i.m37505f(a);
        } else {
            a = m37534a(i);
            this.f6568i.m37528a(viewGroup.getId(), a, m37533a(viewGroup.getId(), b));
        }
        if (a != this.f6569j) {
            a.setMenuVisibility(false);
            if (this.f6567h == 1) {
                this.f6568i.mo37524a(a, Lifecycle.State.STARTED);
            } else {
                a.setUserVisibleHint(false);
            }
        }
        return a;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public void mo6276a(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f6568i == null) {
            this.f6568i = this.f6566g.mo37677a();
        }
        this.f6568i.mo37510d(fragment);
        if (fragment == this.f6569j) {
            this.f6569j = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public void mo10087b(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f6569j;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (this.f6567h == 1) {
                    if (this.f6568i == null) {
                        this.f6568i = this.f6566g.mo37677a();
                    }
                    this.f6568i.mo37524a(this.f6569j, Lifecycle.State.STARTED);
                } else {
                    this.f6569j.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (this.f6567h == 1) {
                if (this.f6568i == null) {
                    this.f6568i = this.f6566g.mo37677a();
                }
                this.f6568i.mo37524a(fragment, Lifecycle.State.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.f6569j = fragment;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public void mo35080b(@NonNull ViewGroup viewGroup) {
        FragmentTransaction mVar = this.f6568i;
        if (mVar != null) {
            mVar.mo37501j();
            this.f6568i = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public boolean mo6278a(@NonNull View view, @NonNull Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    /* renamed from: a */
    private static String m37533a(int i, long j) {
        return "android:switcher:" + i + ":" + j;
    }
}
