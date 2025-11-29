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
    public static final int f5115a = 0;

    /* renamed from: b */
    public static final int f5116b = 1;

    /* renamed from: e */
    private static final String f5117e = "FragmentPagerAdapter";

    /* renamed from: f */
    private static final boolean f5118f = false;

    /* renamed from: g */
    private final FragmentManager f5119g;

    /* renamed from: h */
    private final int f5120h;

    /* renamed from: i */
    private FragmentTransaction f5121i;

    /* renamed from: j */
    private Fragment f5122j;

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    /* renamed from: a */
    public Parcelable mo31105a() {
        return null;
    }

    @NonNull
    /* renamed from: a */
    public abstract Fragment m33856a(int i);

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public void mo31103a(@Nullable Parcelable parcelable, @Nullable ClassLoader classLoader) {
    }

    /* renamed from: b */
    public long m33854b(int i) {
        return i;
    }

    @Deprecated
    public FragmentPagerAdapter(@NonNull FragmentManager gVar) {
        this(gVar, 0);
    }

    public FragmentPagerAdapter(@NonNull FragmentManager gVar, int i) {
        this.f5121i = null;
        this.f5122j = null;
        this.f5119g = gVar;
        this.f5120h = i;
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
        if (this.f5121i == null) {
            this.f5121i = this.f5119g.mo33999a();
        }
        long b = m33854b(i);
        Fragment a = this.f5119g.mo33966a(m33855a(viewGroup.getId(), b));
        if (a != null) {
            this.f5121i.m33827f(a);
        } else {
            a = m33856a(i);
            this.f5121i.m33850a(viewGroup.getId(), a, m33855a(viewGroup.getId(), b));
        }
        if (a != this.f5122j) {
            a.setMenuVisibility(false);
            if (this.f5120h == 1) {
                this.f5121i.mo33846a(a, Lifecycle.State.STARTED);
            } else {
                a.setUserVisibleHint(false);
            }
        }
        return a;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public void mo4052a(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f5121i == null) {
            this.f5121i = this.f5119g.mo33999a();
        }
        this.f5121i.mo33832d(fragment);
        if (fragment == this.f5122j) {
            this.f5122j = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public void mo8465b(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f5122j;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (this.f5120h == 1) {
                    if (this.f5121i == null) {
                        this.f5121i = this.f5119g.mo33999a();
                    }
                    this.f5121i.mo33846a(this.f5122j, Lifecycle.State.STARTED);
                } else {
                    this.f5122j.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (this.f5120h == 1) {
                if (this.f5121i == null) {
                    this.f5121i = this.f5119g.mo33999a();
                }
                this.f5121i.mo33846a(fragment, Lifecycle.State.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.f5122j = fragment;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public void mo31095b(@NonNull ViewGroup viewGroup) {
        FragmentTransaction mVar = this.f5121i;
        if (mVar != null) {
            mVar.mo33823j();
            this.f5121i = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public boolean mo4054a(@NonNull View view, @NonNull Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    /* renamed from: a */
    private static String m33855a(int i, long j) {
        return "android:switcher:" + i + ":" + j;
    }
}
