package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.AbstractC0626s;
import androidx.lifecycle.C0627t;
import androidx.lifecycle.C0633u;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.fragment.app.m */
/* loaded from: classes.dex */
public final class C0560m extends AbstractC0626s {

    /* renamed from: c */
    private static final C0627t.AbstractC0629b f3144c = new C0561a();

    /* renamed from: g */
    private final boolean f3148g;

    /* renamed from: d */
    private final HashMap<String, Fragment> f3145d = new HashMap<>();

    /* renamed from: e */
    private final HashMap<String, C0560m> f3146e = new HashMap<>();

    /* renamed from: f */
    private final HashMap<String, C0633u> f3147f = new HashMap<>();

    /* renamed from: h */
    private boolean f3149h = false;

    /* renamed from: i */
    private boolean f3150i = false;

    /* renamed from: androidx.fragment.app.m$a */
    /* loaded from: classes.dex */
    static class C0561a implements C0627t.AbstractC0629b {
        C0561a() {
        }

        @Override // androidx.lifecycle.C0627t.AbstractC0629b
        /* renamed from: a */
        public <T extends AbstractC0626s> T mo3413a(Class<T> cls) {
            return new C0560m(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0560m(boolean z) {
        this.f3148g = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public static C0560m m3055j(C0633u c0633u) {
        return (C0560m) new C0627t(c0633u, f3144c).mo3617a(C0560m.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.AbstractC0626s
    /* renamed from: d */
    public void mo3400d() {
        if (AbstractC0546j.m2962r0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f3149h = true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0560m.class != obj.getClass()) {
            return false;
        }
        C0560m c0560m = (C0560m) obj;
        return this.f3145d.equals(c0560m.f3145d) && this.f3146e.equals(c0560m.f3146e) && this.f3147f.equals(c0560m.f3147f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean mo3402f(Fragment fragment) {
        if (this.f3145d.containsKey(fragment.mWho)) {
            return false;
        }
        this.f3145d.put(fragment.mWho, fragment);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void mo3403g(Fragment fragment) {
        if (AbstractC0546j.m2962r0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        C0560m c0560m = this.f3146e.get(fragment.mWho);
        if (c0560m != null) {
            c0560m.mo3400d();
            this.f3146e.remove(fragment.mWho);
        }
        C0633u c0633u = this.f3147f.get(fragment.mWho);
        if (c0633u != null) {
            c0633u.mo3619a();
            this.f3147f.remove(fragment.mWho);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public Fragment mo3404h(String str) {
        return this.f3145d.get(str);
    }

    public int hashCode() {
        return (((this.f3145d.hashCode() * 31) + this.f3146e.hashCode()) * 31) + this.f3147f.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public C0560m mo3406i(Fragment fragment) {
        C0560m c0560m = this.f3146e.get(fragment.mWho);
        if (c0560m == null) {
            C0560m c0560m2 = new C0560m(this.f3148g);
            this.f3146e.put(fragment.mWho, c0560m2);
            return c0560m2;
        }
        return c0560m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public Collection<Fragment> mo3407k() {
        return this.f3145d.values();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public C0633u mo3408l(Fragment fragment) {
        C0633u c0633u = this.f3147f.get(fragment.mWho);
        if (c0633u == null) {
            C0633u c0633u2 = new C0633u();
            this.f3147f.put(fragment.mWho, c0633u2);
            return c0633u2;
        }
        return c0633u;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public boolean mo3409m() {
        return this.f3149h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public boolean mo3410n(Fragment fragment) {
        return this.f3145d.remove(fragment.mWho) != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public boolean mo3411o(Fragment fragment) {
        if (!this.f3145d.containsKey(fragment.mWho)) {
            return true;
        }
        return this.f3148g ? this.f3149h : !this.f3150i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<Fragment> it = this.f3145d.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.f3146e.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f3147f.keySet().iterator();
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
