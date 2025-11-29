package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.AbstractC0639s;
import androidx.lifecycle.C0640t;
import androidx.lifecycle.C0646u;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.fragment.app.m */
/* loaded from: classes.dex */
public final class C0571m extends AbstractC0639s {

    /* renamed from: c */
    private static final C0640t.AbstractC0642b f3145c = new C0572a();

    /* renamed from: g */
    private final boolean f3149g;

    /* renamed from: d */
    private final HashMap<String, Fragment> f3146d = new HashMap<>();

    /* renamed from: e */
    private final HashMap<String, C0571m> f3147e = new HashMap<>();

    /* renamed from: f */
    private final HashMap<String, C0646u> f3148f = new HashMap<>();

    /* renamed from: h */
    private boolean f3150h = false;

    /* renamed from: i */
    private boolean f3151i = false;

    /* renamed from: androidx.fragment.app.m$a */
    /* loaded from: classes.dex */
    static class C0572a implements C0640t.AbstractC0642b {
        C0572a() {
        }

        @Override // androidx.lifecycle.C0640t.AbstractC0642b
        /* renamed from: a */
        public <T extends AbstractC0639s> T mo21204a(Class<T> cls) {
            return new C0571m(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0571m(boolean z) {
        this.f3149g = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public static C0571m m24112j(C0646u c0646u) {
        return (C0571m) new C0640t(c0646u, f3145c).m23919a(C0571m.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.AbstractC0639s
    /* renamed from: d */
    public void mo21208d() {
        if (AbstractC0557j.m24144r0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f3150h = true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0571m.class != obj.getClass()) {
            return false;
        }
        C0571m c0571m = (C0571m) obj;
        return this.f3146d.equals(c0571m.f3146d) && this.f3147e.equals(c0571m.f3147e) && this.f3148f.equals(c0571m.f3148f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m24116f(Fragment fragment) {
        if (this.f3146d.containsKey(fragment.mWho)) {
            return false;
        }
        this.f3146d.put(fragment.mWho, fragment);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m24115g(Fragment fragment) {
        if (AbstractC0557j.m24144r0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        C0571m c0571m = this.f3147e.get(fragment.mWho);
        if (c0571m != null) {
            c0571m.mo21208d();
            this.f3147e.remove(fragment.mWho);
        }
        C0646u c0646u = this.f3148f.get(fragment.mWho);
        if (c0646u != null) {
            c0646u.m23914a();
            this.f3148f.remove(fragment.mWho);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public Fragment m24114h(String str) {
        return this.f3146d.get(str);
    }

    public int hashCode() {
        return (((this.f3146d.hashCode() * 31) + this.f3147e.hashCode()) * 31) + this.f3148f.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public C0571m m24113i(Fragment fragment) {
        C0571m c0571m = this.f3147e.get(fragment.mWho);
        if (c0571m == null) {
            C0571m c0571m2 = new C0571m(this.f3149g);
            this.f3147e.put(fragment.mWho, c0571m2);
            return c0571m2;
        }
        return c0571m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public Collection<Fragment> m24111k() {
        return this.f3146d.values();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public C0646u m24110l(Fragment fragment) {
        C0646u c0646u = this.f3148f.get(fragment.mWho);
        if (c0646u == null) {
            C0646u c0646u2 = new C0646u();
            this.f3148f.put(fragment.mWho, c0646u2);
            return c0646u2;
        }
        return c0646u;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public boolean m24109m() {
        return this.f3150h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public boolean m24108n(Fragment fragment) {
        return this.f3146d.remove(fragment.mWho) != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public boolean m24107o(Fragment fragment) {
        if (!this.f3146d.containsKey(fragment.mWho)) {
            return true;
        }
        return this.f3149g ? this.f3150h : !this.f3151i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<Fragment> it = this.f3146d.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.f3147e.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f3148f.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
