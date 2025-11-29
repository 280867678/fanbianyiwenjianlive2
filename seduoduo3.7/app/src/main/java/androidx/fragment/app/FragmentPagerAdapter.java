package androidx.fragment.app;

import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager.widget.PagerAdapter;

@Deprecated
/* loaded from: classes.dex */
public abstract class FragmentPagerAdapter extends PagerAdapter {

    /* renamed from: c */
    public final FragmentManager f4385c;

    /* renamed from: d */
    public final int f4386d;

    /* renamed from: e */
    public FragmentTransaction f4387e;

    /* renamed from: f */
    public Fragment f4388f;

    /* renamed from: g */
    public boolean f4389g;

    @Override // androidx.viewpager.widget.PagerAdapter
    @NonNull
    /* renamed from: a */
    public Object mo8667a(@NonNull ViewGroup viewGroup, int i) {
        if (this.f4387e == null) {
            this.f4387e = this.f4385c.m38549b();
        }
        long f = m38437f(i);
        Fragment c = this.f4385c.m38532c(m38439a(viewGroup.getId(), f));
        if (c != null) {
            this.f4387e.m38380a(c);
        } else {
            c = m38438e(i);
            this.f4387e.m38383a(viewGroup.getId(), c, m38439a(viewGroup.getId(), f));
        }
        if (c != this.f4388f) {
            c.m38712j(false);
            if (this.f4386d == 1) {
                this.f4387e.mo38379a(c, Lifecycle.State.STARTED);
            } else {
                c.mo14969m(false);
            }
        }
        return c;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public void mo36283a(@Nullable Parcelable parcelable, @Nullable ClassLoader classLoader) {
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    /* renamed from: b */
    public Parcelable mo36278b() {
        return null;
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
    public abstract Fragment m38438e(int i);

    /* renamed from: f */
    public long m38437f(int i) {
        return i;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public void mo36273b(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f4388f;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.m38712j(false);
                if (this.f4386d == 1) {
                    if (this.f4387e == null) {
                        this.f4387e = this.f4385c.m38549b();
                    }
                    this.f4387e.mo38379a(this.f4388f, Lifecycle.State.STARTED);
                } else {
                    this.f4388f.mo14969m(false);
                }
            }
            fragment.m38712j(true);
            if (this.f4386d == 1) {
                if (this.f4387e == null) {
                    this.f4387e = this.f4385c.m38549b();
                }
                this.f4387e.mo38379a(fragment, Lifecycle.State.RESUMED);
            } else {
                fragment.mo14969m(true);
            }
            this.f4388f = fragment;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public void mo8666a(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f4387e == null) {
            this.f4387e = this.f4385c.m38549b();
        }
        this.f4387e.mo38371b(fragment);
        if (fragment.equals(this.f4388f)) {
            this.f4388f = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public void mo36279a(@NonNull ViewGroup viewGroup) {
        FragmentTransaction fragmentTransaction = this.f4387e;
        if (fragmentTransaction != null) {
            if (!this.f4389g) {
                try {
                    this.f4389g = true;
                    fragmentTransaction.mo38368d();
                } finally {
                    this.f4389g = false;
                }
            }
            this.f4387e = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public boolean mo8668a(@NonNull View view, @NonNull Object obj) {
        return ((Fragment) obj).m38794R() == view;
    }

    /* renamed from: a */
    public static String m38439a(int i, long j) {
        return "android:switcher:" + i + ":" + j;
    }
}
