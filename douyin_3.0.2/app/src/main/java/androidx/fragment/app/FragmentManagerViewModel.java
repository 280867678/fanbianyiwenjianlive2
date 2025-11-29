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
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.fragment.app.j */
/* loaded from: classes.dex */
public class FragmentManagerViewModel extends ViewModel {

    /* renamed from: a */
    private static final ViewModelProvider.AbstractC0698b f5108a = new ViewModelProvider.AbstractC0698b() { // from class: androidx.fragment.app.j.1
        @Override // androidx.lifecycle.ViewModelProvider.AbstractC0698b
        @NonNull
        /* renamed from: a */
        public <T extends ViewModel> T mo33370a(@NonNull Class<T> cls) {
            return new FragmentManagerViewModel(true);
        }
    };

    /* renamed from: e */
    private final boolean f5112e;

    /* renamed from: b */
    private final HashSet<Fragment> f5109b = new HashSet<>();

    /* renamed from: c */
    private final HashMap<String, FragmentManagerViewModel> f5110c = new HashMap<>();

    /* renamed from: d */
    private final HashMap<String, ViewModelStore> f5111d = new HashMap<>();

    /* renamed from: f */
    private boolean f5113f = false;

    /* renamed from: g */
    private boolean f5114g = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: a */
    public static FragmentManagerViewModel m33865a(ViewModelStore zVar) {
        return (FragmentManagerViewModel) new ViewModelProvider(zVar, f5108a).m33419a(FragmentManagerViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FragmentManagerViewModel(boolean z) {
        this.f5112e = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.ViewModel
    /* renamed from: a */
    public void mo33381a() {
        if (FragmentManagerImpl.f5033c) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f5113f = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m33864b() {
        return this.f5113f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m33867a(@NonNull Fragment fragment) {
        return this.f5109b.add(fragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: c */
    public Collection<Fragment> m33862c() {
        return this.f5109b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m33863b(@NonNull Fragment fragment) {
        if (!this.f5109b.contains(fragment)) {
            return true;
        }
        if (this.f5112e) {
            return this.f5113f;
        }
        return !this.f5114g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m33861c(@NonNull Fragment fragment) {
        return this.f5109b.remove(fragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: d */
    public FragmentManagerViewModel m33859d(@NonNull Fragment fragment) {
        FragmentManagerViewModel jVar = this.f5110c.get(fragment.mWho);
        if (jVar != null) {
            return jVar;
        }
        FragmentManagerViewModel jVar2 = new FragmentManagerViewModel(this.f5112e);
        this.f5110c.put(fragment.mWho, jVar2);
        return jVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: e */
    public ViewModelStore m33858e(@NonNull Fragment fragment) {
        ViewModelStore zVar = this.f5111d.get(fragment.mWho);
        if (zVar != null) {
            return zVar;
        }
        ViewModelStore zVar2 = new ViewModelStore();
        this.f5111d.put(fragment.mWho, zVar2);
        return zVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m33857f(@NonNull Fragment fragment) {
        if (FragmentManagerImpl.f5033c) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        FragmentManagerViewModel jVar = this.f5110c.get(fragment.mWho);
        if (jVar != null) {
            jVar.mo33381a();
            this.f5110c.remove(fragment.mWho);
        }
        ViewModelStore zVar = this.f5111d.get(fragment.mWho);
        if (zVar != null) {
            zVar.m33406b();
            this.f5111d.remove(fragment.mWho);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    /* renamed from: a */
    public void m33866a(@Nullable FragmentManagerNonConfig iVar) {
        this.f5109b.clear();
        this.f5110c.clear();
        this.f5111d.clear();
        if (iVar != null) {
            Collection<Fragment> a = iVar.m33871a();
            if (a != null) {
                this.f5109b.addAll(a);
            }
            Map<String, FragmentManagerNonConfig> b = iVar.m33869b();
            if (b != null) {
                for (Map.Entry<String, FragmentManagerNonConfig> entry : b.entrySet()) {
                    FragmentManagerViewModel jVar = new FragmentManagerViewModel(this.f5112e);
                    jVar.m33866a(entry.getValue());
                    this.f5110c.put(entry.getKey(), jVar);
                }
            }
            Map<String, ViewModelStore> c = iVar.m33868c();
            if (c != null) {
                this.f5111d.putAll(c);
            }
        }
        this.f5114g = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    @Deprecated
    /* renamed from: d */
    public FragmentManagerNonConfig m33860d() {
        if (this.f5109b.isEmpty() && this.f5110c.isEmpty() && this.f5111d.isEmpty()) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, FragmentManagerViewModel> entry : this.f5110c.entrySet()) {
            FragmentManagerNonConfig d = entry.getValue().m33860d();
            if (d != null) {
                hashMap.put(entry.getKey(), d);
            }
        }
        this.f5114g = true;
        if (!this.f5109b.isEmpty() || !hashMap.isEmpty() || !this.f5111d.isEmpty()) {
            return new FragmentManagerNonConfig(new ArrayList(this.f5109b), hashMap, new HashMap(this.f5111d));
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        FragmentManagerViewModel jVar = (FragmentManagerViewModel) obj;
        return this.f5109b.equals(jVar.f5109b) && this.f5110c.equals(jVar.f5110c) && this.f5111d.equals(jVar.f5111d);
    }

    public int hashCode() {
        return (((this.f5109b.hashCode() * 31) + this.f5110c.hashCode()) * 31) + this.f5111d.hashCode();
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<Fragment> it = this.f5109b.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.f5110c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f5111d.keySet().iterator();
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
