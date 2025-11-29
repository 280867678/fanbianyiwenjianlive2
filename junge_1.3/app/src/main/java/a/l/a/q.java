package a.l.a;

import a.l.a.s;
import a.w.a.a;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

/* loaded from: classes.dex */
public abstract class q extends a {

    /* renamed from: b  reason: collision with root package name */
    public final j f1066b;

    /* renamed from: d  reason: collision with root package name */
    public s f1068d = null;

    /* renamed from: e  reason: collision with root package name */
    public Fragment f1069e = null;

    /* renamed from: c  reason: collision with root package name */
    public final int f1067c = 0;

    @Deprecated
    public q(j jVar) {
        this.f1066b = jVar;
    }

    public static String e(int i, long j) {
        return "android:switcher:" + i + ":" + j;
    }

    @Override // a.w.a.a
    public void a(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f1068d == null) {
            k kVar = (k) this.f1066b;
            kVar.getClass();
            this.f1068d = new a(kVar);
        }
        a aVar = (a) this.f1068d;
        aVar.getClass();
        k kVar2 = fragment.s;
        if (kVar2 == null || kVar2 == aVar.r) {
            aVar.b(new s.a(6, fragment));
            if (fragment == this.f1069e) {
                this.f1069e = null;
                return;
            }
            return;
        }
        StringBuilder i2 = b.a.a.a.a.i("Cannot detach Fragment attached to a different FragmentManager. Fragment ");
        i2.append(fragment.toString());
        i2.append(" is already attached to a FragmentManager.");
        throw new IllegalStateException(i2.toString());
    }

    /* JADX WARN: Finally extract failed */
    @Override // a.w.a.a
    public void b(ViewGroup viewGroup) {
        s sVar = this.f1068d;
        if (sVar != null) {
            a aVar = (a) sVar;
            if (!aVar.h) {
                aVar.i = false;
                k kVar = aVar.r;
                if (kVar.q != null && !kVar.x) {
                    kVar.R(true);
                    aVar.a(kVar.z, kVar.A);
                    kVar.f1023e = true;
                    try {
                        kVar.j0(kVar.z, kVar.A);
                        kVar.k();
                        kVar.s0();
                        kVar.O();
                        kVar.i();
                    } catch (Throwable th) {
                        kVar.k();
                        throw th;
                    }
                }
                this.f1068d = null;
                return;
            }
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
    }

    @Override // a.w.a.a
    public void d(ViewGroup viewGroup) {
        if (viewGroup.getId() == -1) {
            throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
        }
    }
}
