package d.e.d.h1;

import android.os.Parcelable;
import android.support.v4.app.Fragment;
import android.support.v4.app.o;
import android.support.v4.app.t;
import android.support.v4.view.v;
import android.view.View;
import android.view.ViewGroup;
import com.duoduo.util.v0.a;

/* compiled from: FragmentPagerAdapterEx.java */
/* loaded from: classes.dex */
public abstract class i extends v {

    /* renamed from: d  reason: collision with root package name */
    private static final String f8669d = "FragmentPagerAdapter";

    /* renamed from: a  reason: collision with root package name */
    protected final o f8670a;

    /* renamed from: b  reason: collision with root package name */
    private t f8671b = null;

    /* renamed from: c  reason: collision with root package name */
    private Fragment f8672c = null;

    public i(o oVar) {
        this.f8670a = oVar;
    }

    public abstract Fragment a(int i2);

    /* JADX INFO: Access modifiers changed from: protected */
    public String a(long j2) {
        return "android:switcher:" + hashCode() + ":" + j2;
    }

    public long b(int i2) {
        return i2;
    }

    public void destroyItem(ViewGroup viewGroup, int i2, Object obj) {
        if (this.f8671b == null) {
            this.f8671b = this.f8670a.a();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Detaching item #");
        sb.append(b(i2));
        sb.append(": f=");
        sb.append(obj);
        sb.append(" v=");
        Fragment fragment = (Fragment) obj;
        sb.append(fragment.H());
        a.d(f8669d, sb.toString());
        this.f8671b.b(fragment);
    }

    public void finishUpdate(ViewGroup viewGroup) {
        t tVar = this.f8671b;
        if (tVar != null) {
            tVar.f();
            this.f8671b = null;
            this.f8670a.b();
        }
    }

    public Object instantiateItem(ViewGroup viewGroup, int i2) {
        if (this.f8671b == null) {
            this.f8671b = this.f8670a.a();
        }
        long b2 = b(i2);
        Fragment a2 = this.f8670a.a(a(b2));
        if (a2 != null) {
            a.d(f8669d, "Attaching item #" + b2 + ": f=" + a2);
            this.f8671b.a(a2);
        } else {
            a2 = a(i2);
            a.d(f8669d, "Adding item #" + b2 + ": f=" + a2);
            this.f8671b.a(viewGroup.getId(), a2, a(b2));
        }
        if (a2 != this.f8672c) {
            a2.j(false);
            a2.l(false);
        } else {
            a2.l(true);
        }
        return a2;
    }

    public boolean isViewFromObject(View view, Object obj) {
        return ((Fragment) obj).H() == view;
    }

    public void restoreState(Parcelable parcelable, ClassLoader classLoader) {
    }

    public Parcelable saveState() {
        return null;
    }

    public void setPrimaryItem(ViewGroup viewGroup, int i2, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f8672c;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.j(false);
                this.f8672c.l(false);
            }
            if (fragment != null) {
                fragment.j(true);
                fragment.l(true);
            }
            this.f8672c = fragment;
        }
    }

    public void startUpdate(ViewGroup viewGroup) {
    }
}
