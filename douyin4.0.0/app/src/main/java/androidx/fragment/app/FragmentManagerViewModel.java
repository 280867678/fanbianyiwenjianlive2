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
    private static final ViewModelProvider.AbstractC0825b f6555a = new ViewModelProvider.AbstractC0825b() { // from class: androidx.fragment.app.j.1
        @Override // androidx.lifecycle.ViewModelProvider.AbstractC0825b
        @NonNull
        /* renamed from: a */
        public <T extends ViewModel> T mo37068a(@NonNull Class<T> cls) {
            return new FragmentManagerViewModel(true);
        }
    };

    /* renamed from: e */
    private final boolean f6559e;

    /* renamed from: b */
    private final HashSet<Fragment> f6556b = new HashSet<>();

    /* renamed from: c */
    private final HashMap<String, FragmentManagerViewModel> f6557c = new HashMap<>();

    /* renamed from: d */
    private final HashMap<String, ViewModelStore> f6558d = new HashMap<>();

    /* renamed from: f */
    private boolean f6560f = false;

    /* renamed from: g */
    private boolean f6561g = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: a */
    public static FragmentManagerViewModel m37543a(ViewModelStore vVar) {
        return (FragmentManagerViewModel) new ViewModelProvider(vVar, f6555a).m37111a(FragmentManagerViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FragmentManagerViewModel(boolean z) {
        this.f6559e = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.ViewModel
    /* renamed from: a */
    public void mo37079a() {
        if (FragmentManagerImpl.f6480c) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f6560f = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m37542b() {
        return this.f6560f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m37545a(@NonNull Fragment fragment) {
        return this.f6556b.add(fragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: c */
    public Collection<Fragment> m37540c() {
        return this.f6556b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m37541b(@NonNull Fragment fragment) {
        if (!this.f6556b.contains(fragment)) {
            return true;
        }
        if (this.f6559e) {
            return this.f6560f;
        }
        return !this.f6561g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m37539c(@NonNull Fragment fragment) {
        return this.f6556b.remove(fragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: d */
    public FragmentManagerViewModel m37537d(@NonNull Fragment fragment) {
        FragmentManagerViewModel jVar = this.f6557c.get(fragment.mWho);
        if (jVar != null) {
            return jVar;
        }
        FragmentManagerViewModel jVar2 = new FragmentManagerViewModel(this.f6559e);
        this.f6557c.put(fragment.mWho, jVar2);
        return jVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: e */
    public ViewModelStore m37536e(@NonNull Fragment fragment) {
        ViewModelStore vVar = this.f6558d.get(fragment.mWho);
        if (vVar != null) {
            return vVar;
        }
        ViewModelStore vVar2 = new ViewModelStore();
        this.f6558d.put(fragment.mWho, vVar2);
        return vVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m37535f(@NonNull Fragment fragment) {
        if (FragmentManagerImpl.f6480c) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        FragmentManagerViewModel jVar = this.f6557c.get(fragment.mWho);
        if (jVar != null) {
            jVar.mo37079a();
            this.f6557c.remove(fragment.mWho);
        }
        ViewModelStore vVar = this.f6558d.get(fragment.mWho);
        if (vVar != null) {
            vVar.m37104b();
            this.f6558d.remove(fragment.mWho);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    /* renamed from: a */
    public void m37544a(@Nullable FragmentManagerNonConfig iVar) {
        this.f6556b.clear();
        this.f6557c.clear();
        this.f6558d.clear();
        if (iVar != null) {
            Collection<Fragment> a = iVar.m37549a();
            if (a != null) {
                this.f6556b.addAll(a);
            }
            Map<String, FragmentManagerNonConfig> b = iVar.m37547b();
            if (b != null) {
                for (Map.Entry<String, FragmentManagerNonConfig> entry : b.entrySet()) {
                    FragmentManagerViewModel jVar = new FragmentManagerViewModel(this.f6559e);
                    jVar.m37544a(entry.getValue());
                    this.f6557c.put(entry.getKey(), jVar);
                }
            }
            Map<String, ViewModelStore> c = iVar.m37546c();
            if (c != null) {
                this.f6558d.putAll(c);
            }
        }
        this.f6561g = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    @Deprecated
    /* renamed from: d */
    public FragmentManagerNonConfig m37538d() {
        if (this.f6556b.isEmpty() && this.f6557c.isEmpty() && this.f6558d.isEmpty()) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, FragmentManagerViewModel> entry : this.f6557c.entrySet()) {
            FragmentManagerNonConfig d = entry.getValue().m37538d();
            if (d != null) {
                hashMap.put(entry.getKey(), d);
            }
        }
        this.f6561g = true;
        if (!this.f6556b.isEmpty() || !hashMap.isEmpty() || !this.f6558d.isEmpty()) {
            return new FragmentManagerNonConfig(new ArrayList(this.f6556b), hashMap, new HashMap(this.f6558d));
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
        return this.f6556b.equals(jVar.f6556b) && this.f6557c.equals(jVar.f6557c) && this.f6558d.equals(jVar.f6558d);
    }

    public int hashCode() {
        return (((this.f6556b.hashCode() * 31) + this.f6557c.hashCode()) * 31) + this.f6558d.hashCode();
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<Fragment> it = this.f6556b.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.f6557c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f6558d.keySet().iterator();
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
