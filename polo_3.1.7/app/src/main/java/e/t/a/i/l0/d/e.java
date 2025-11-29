package e.t.a.i.l0.d;

import android.app.Dialog;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import com.slzhibo.library.utils.permission.request.InvisibleFragment;
import e.t.a.i.l0.c.a;
import e.t.a.i.l0.c.b;
import e.t.a.i.l0.c.c;
import e.t.a.i.l0.c.d;
import java.util.HashSet;
import java.util.Set;

/* compiled from: PermissionBuilder.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public FragmentActivity f14025a;

    /* renamed from: b  reason: collision with root package name */
    public Fragment f14026b;

    /* renamed from: c  reason: collision with root package name */
    public Dialog f14027c;

    /* renamed from: d  reason: collision with root package name */
    public Set<String> f14028d;

    /* renamed from: e  reason: collision with root package name */
    public Set<String> f14029e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f14030f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f14031g = false;

    /* renamed from: h  reason: collision with root package name */
    public boolean f14032h = false;

    /* renamed from: i  reason: collision with root package name */
    public Set<String> f14033i = new HashSet();
    public Set<String> j = new HashSet();
    public Set<String> k = new HashSet();
    public Set<String> l = new HashSet();
    public Set<String> m = new HashSet();
    public d n;
    public a o;
    public b p;
    public c q;

    public e(FragmentActivity fragmentActivity, Fragment fragment, Set<String> set, boolean z, Set<String> set2) {
        this.f14025a = fragmentActivity;
        this.f14026b = fragment;
        if (fragmentActivity == null && fragment != null) {
            this.f14025a = fragment.getActivity();
        }
        this.f14028d = set;
        this.f14030f = z;
        this.f14029e = set2;
    }

    public void a(d dVar) {
        this.n = dVar;
        g gVar = new g();
        gVar.a(new h(this));
        gVar.a(new f(this));
        gVar.a();
    }

    public void a(Set<String> set, b bVar) {
        a().a(this, set, bVar);
    }

    public void a(b bVar) {
        a().a(this, bVar);
    }

    public final InvisibleFragment a() {
        FragmentManager fragmentManager;
        Fragment fragment = this.f14026b;
        if (fragment != null) {
            fragmentManager = fragment.getChildFragmentManager();
        } else {
            fragmentManager = this.f14025a.getSupportFragmentManager();
        }
        Fragment findFragmentByTag = fragmentManager.findFragmentByTag("InvisibleFragment");
        if (findFragmentByTag != null) {
            return (InvisibleFragment) findFragmentByTag;
        }
        InvisibleFragment invisibleFragment = new InvisibleFragment();
        fragmentManager.beginTransaction().add(invisibleFragment, "InvisibleFragment").commitNowAllowingStateLoss();
        return invisibleFragment;
    }
}
