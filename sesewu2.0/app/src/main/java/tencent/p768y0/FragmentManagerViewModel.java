package tencent.p768y0;

import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;
import tencent.p052b1.ViewModel;
import tencent.p052b1.ViewModelProvider;
import tencent.p052b1.ViewModelStore;

/* renamed from: tencent.y0.e0 */
/* loaded from: classes.dex */
public final class FragmentManagerViewModel extends ViewModel {

    /* renamed from: h */
    public static final ViewModelProvider f25900h = new C6875a();

    /* renamed from: e */
    public final boolean f25904e;

    /* renamed from: b */
    public final HashMap<String, Fragment> f25901b = new HashMap<>();

    /* renamed from: c */
    public final HashMap<String, FragmentManagerViewModel> f25902c = new HashMap<>();

    /* renamed from: d */
    public final HashMap<String, ViewModelStore> f25903d = new HashMap<>();

    /* renamed from: f */
    public boolean f25905f = false;

    /* renamed from: g */
    public boolean f25906g = false;

    /* compiled from: FragmentManagerViewModel.java */
    /* renamed from: tencent.y0.e0$a */
    /* loaded from: classes.dex */
    public class C6875a implements ViewModelProvider {
        /* renamed from: a */
        public <T extends ViewModel> T m1009a(Class<T> cls) {
            return new FragmentManagerViewModel(true);
        }
    }

    public FragmentManagerViewModel(boolean z) {
        this.f25904e = z;
    }

    @Override // tencent.p052b1.ViewModel
    /* renamed from: a */
    public void mo1012a() {
        if (FragmentManager.m1076P(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f25905f = true;
    }

    /* renamed from: b */
    public void m1011b(Fragment mVar) {
        if (!this.f25906g) {
            if ((this.f25901b.remove(mVar.f26012e) != null) && FragmentManager.m1076P(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Removed " + mVar);
            }
        } else if (FragmentManager.m1076P(2)) {
            Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
        }
    }

    /* renamed from: c */
    public boolean m1010c(Fragment mVar) {
        if (this.f25901b.containsKey(mVar.f26012e) && this.f25904e) {
            return this.f25905f;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || FragmentManagerViewModel.class != obj.getClass()) {
            return false;
        }
        FragmentManagerViewModel e0Var = (FragmentManagerViewModel) obj;
        return this.f25901b.equals(e0Var.f25901b) && this.f25902c.equals(e0Var.f25902c) && this.f25903d.equals(e0Var.f25903d);
    }

    public int hashCode() {
        int hashCode = this.f25902c.hashCode();
        return this.f25903d.hashCode() + ((hashCode + (this.f25901b.hashCode() * 31)) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<Fragment> it = this.f25901b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.f25902c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f25903d.keySet().iterator();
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
