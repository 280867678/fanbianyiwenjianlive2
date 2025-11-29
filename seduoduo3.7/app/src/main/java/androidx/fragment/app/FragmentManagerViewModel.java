package androidx.fragment.app;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class FragmentManagerViewModel extends ViewModel {

    /* renamed from: c */
    public static final ViewModelProvider.Factory f4377c = new ViewModelProvider.Factory() { // from class: androidx.fragment.app.FragmentManagerViewModel.1
        @Override // androidx.lifecycle.ViewModelProvider.Factory
        @NonNull
        /* renamed from: a */
        public <T extends ViewModel> T mo38151a(@NonNull Class<T> cls) {
            return new FragmentManagerViewModel(true);
        }
    };

    /* renamed from: g */
    public final boolean f4381g;

    /* renamed from: d */
    public final HashMap<String, Fragment> f4378d = new HashMap<>();

    /* renamed from: e */
    public final HashMap<String, FragmentManagerViewModel> f4379e = new HashMap<>();

    /* renamed from: f */
    public final HashMap<String, ViewModelStore> f4380f = new HashMap<>();

    /* renamed from: h */
    public boolean f4382h = false;

    /* renamed from: i */
    public boolean f4383i = false;

    /* renamed from: j */
    public boolean f4384j = false;

    public FragmentManagerViewModel(boolean z) {
        this.f4381g = z;
    }

    @NonNull
    /* renamed from: a */
    public static FragmentManagerViewModel m38450a(ViewModelStore viewModelStore) {
        return (FragmentManagerViewModel) new ViewModelProvider(viewModelStore, f4377c).m38182a(FragmentManagerViewModel.class);
    }

    @Override // androidx.lifecycle.ViewModel
    /* renamed from: b */
    public void mo38153b() {
        if (FragmentManager.m38535c(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f4382h = true;
    }

    @NonNull
    /* renamed from: c */
    public Collection<Fragment> m38446c() {
        return new ArrayList(this.f4378d.values());
    }

    /* renamed from: d */
    public boolean m38444d() {
        return this.f4382h;
    }

    /* renamed from: e */
    public void m38442e(@NonNull Fragment fragment) {
        if (!this.f4384j) {
            if ((this.f4378d.remove(fragment.f4219g) != null) && FragmentManager.m38535c(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
            }
        } else if (FragmentManager.m38535c(2)) {
            Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || FragmentManagerViewModel.class != obj.getClass()) {
            return false;
        }
        FragmentManagerViewModel fragmentManagerViewModel = (FragmentManagerViewModel) obj;
        return this.f4378d.equals(fragmentManagerViewModel.f4378d) && this.f4379e.equals(fragmentManagerViewModel.f4379e) && this.f4380f.equals(fragmentManagerViewModel.f4380f);
    }

    /* renamed from: f */
    public boolean m38441f(@NonNull Fragment fragment) {
        if (!this.f4378d.containsKey(fragment.f4219g)) {
            return true;
        }
        if (this.f4381g) {
            return this.f4382h;
        }
        return !this.f4383i;
    }

    public int hashCode() {
        return (((this.f4378d.hashCode() * 31) + this.f4379e.hashCode()) * 31) + this.f4380f.hashCode();
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<Fragment> it = this.f4378d.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.f4379e.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f4380f.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }

    @NonNull
    /* renamed from: c */
    public FragmentManagerViewModel m38445c(@NonNull Fragment fragment) {
        FragmentManagerViewModel fragmentManagerViewModel = this.f4379e.get(fragment.f4219g);
        if (fragmentManagerViewModel != null) {
            return fragmentManagerViewModel;
        }
        FragmentManagerViewModel fragmentManagerViewModel2 = new FragmentManagerViewModel(this.f4381g);
        this.f4379e.put(fragment.f4219g, fragmentManagerViewModel2);
        return fragmentManagerViewModel2;
    }

    @NonNull
    /* renamed from: d */
    public ViewModelStore m38443d(@NonNull Fragment fragment) {
        ViewModelStore viewModelStore = this.f4380f.get(fragment.f4219g);
        if (viewModelStore != null) {
            return viewModelStore;
        }
        ViewModelStore viewModelStore2 = new ViewModelStore();
        this.f4380f.put(fragment.f4219g, viewModelStore2);
        return viewModelStore2;
    }

    /* renamed from: a */
    public void m38449a(boolean z) {
        this.f4384j = z;
    }

    /* renamed from: a */
    public void m38451a(@NonNull Fragment fragment) {
        if (this.f4384j) {
            if (FragmentManager.m38535c(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else if (!this.f4378d.containsKey(fragment.f4219g)) {
            this.f4378d.put(fragment.f4219g, fragment);
            if (FragmentManager.m38535c(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    @Nullable
    /* renamed from: b */
    public Fragment m38447b(String str) {
        return this.f4378d.get(str);
    }

    /* renamed from: b */
    public void m38448b(@NonNull Fragment fragment) {
        if (FragmentManager.m38535c(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        FragmentManagerViewModel fragmentManagerViewModel = this.f4379e.get(fragment.f4219g);
        if (fragmentManagerViewModel != null) {
            fragmentManagerViewModel.mo38153b();
            this.f4379e.remove(fragment.f4219g);
        }
        ViewModelStore viewModelStore = this.f4380f.get(fragment.f4219g);
        if (viewModelStore != null) {
            viewModelStore.m38176a();
            this.f4380f.remove(fragment.f4219g);
        }
    }
}
