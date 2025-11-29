package a.l.a;

import a.n.q;
import a.n.s;
import android.view.animation.Interpolator;
import androidx.fragment.app.Fragment;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class p extends a.n.p {

    /* renamed from: g  reason: collision with root package name */
    public static final q f1060g = new a();

    /* renamed from: e  reason: collision with root package name */
    public final boolean f1064e;

    /* renamed from: b  reason: collision with root package name */
    public final HashSet<Fragment> f1061b = new HashSet<>();

    /* renamed from: c  reason: collision with root package name */
    public final HashMap<String, p> f1062c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    public final HashMap<String, s> f1063d = new HashMap<>();

    /* renamed from: f  reason: collision with root package name */
    public boolean f1065f = false;

    /* loaded from: classes.dex */
    public static class a implements q {
        public <T extends a.n.p> T a(Class<T> cls) {
            return new p(true);
        }
    }

    public p(boolean z) {
        this.f1064e = z;
    }

    @Override // a.n.p
    public void a() {
        Interpolator interpolator = k.H;
        this.f1065f = true;
    }

    public boolean b(Fragment fragment) {
        if (this.f1061b.contains(fragment) && this.f1064e) {
            return this.f1065f;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        return this.f1061b.equals(pVar.f1061b) && this.f1062c.equals(pVar.f1062c) && this.f1063d.equals(pVar.f1063d);
    }

    public int hashCode() {
        int hashCode = this.f1062c.hashCode();
        return this.f1063d.hashCode() + ((hashCode + (this.f1061b.hashCode() * 31)) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<Fragment> it = this.f1061b.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.f1062c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f1063d.keySet().iterator();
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
