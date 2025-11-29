package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class FragmentStore {

    /* renamed from: a */
    public final ArrayList<Fragment> f4417a = new ArrayList<>();

    /* renamed from: b */
    public final HashMap<String, FragmentStateManager> f4418b = new HashMap<>();

    /* renamed from: c */
    public FragmentManagerViewModel f4419c;

    /* renamed from: a */
    public void m38409a(@NonNull FragmentManagerViewModel fragmentManagerViewModel) {
        this.f4419c = fragmentManagerViewModel;
    }

    /* renamed from: b */
    public void m38401b(@NonNull FragmentStateManager fragmentStateManager) {
        Fragment k = fragmentStateManager.m38422k();
        if (k.f4189C) {
            this.f4419c.m38442e(k);
        }
        if (this.f4418b.put(k.f4219g, null) != null && FragmentManager.m38535c(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + k);
        }
    }

    /* renamed from: c */
    public void m38398c(@NonNull Fragment fragment) {
        synchronized (this.f4417a) {
            this.f4417a.remove(fragment);
        }
        fragment.f4225m = false;
    }

    @NonNull
    /* renamed from: d */
    public List<Fragment> m38396d() {
        ArrayList arrayList;
        if (this.f4417a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f4417a) {
            arrayList = new ArrayList(this.f4417a);
        }
        return arrayList;
    }

    /* renamed from: e */
    public FragmentManagerViewModel m38394e() {
        return this.f4419c;
    }

    /* renamed from: f */
    public void m38392f() {
        Iterator<Fragment> it = this.f4417a.iterator();
        while (it.hasNext()) {
            FragmentStateManager fragmentStateManager = this.f4418b.get(it.next().f4219g);
            if (fragmentStateManager != null) {
                fragmentStateManager.m38421l();
            }
        }
        for (FragmentStateManager fragmentStateManager2 : this.f4418b.values()) {
            if (fragmentStateManager2 != null) {
                fragmentStateManager2.m38421l();
                Fragment k = fragmentStateManager2.m38422k();
                if (k.f4226n && !k.m38786Z()) {
                    m38401b(fragmentStateManager2);
                }
            }
        }
    }

    /* renamed from: g */
    public void m38391g() {
        this.f4418b.clear();
    }

    @NonNull
    /* renamed from: h */
    public ArrayList<FragmentState> m38390h() {
        ArrayList<FragmentState> arrayList = new ArrayList<>(this.f4418b.size());
        for (FragmentStateManager fragmentStateManager : this.f4418b.values()) {
            if (fragmentStateManager != null) {
                Fragment k = fragmentStateManager.m38422k();
                FragmentState q = fragmentStateManager.m38416q();
                arrayList.add(q);
                if (FragmentManager.m38535c(2)) {
                    Log.v("FragmentManager", "Saved state of " + k + ": " + q.f4402m);
                }
            }
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: i */
    public ArrayList<String> m38389i() {
        synchronized (this.f4417a) {
            if (this.f4417a.isEmpty()) {
                return null;
            }
            ArrayList<String> arrayList = new ArrayList<>(this.f4417a.size());
            Iterator<Fragment> it = this.f4417a.iterator();
            while (it.hasNext()) {
                Fragment next = it.next();
                arrayList.add(next.f4219g);
                if (FragmentManager.m38535c(2)) {
                    Log.v("FragmentManager", "saveAllState: adding fragment (" + next.f4219g + "): " + next);
                }
            }
            return arrayList;
        }
    }

    /* renamed from: a */
    public void m38405a(@Nullable List<String> list) {
        this.f4417a.clear();
        if (list != null) {
            for (String str : list) {
                Fragment b = m38400b(str);
                if (b != null) {
                    if (FragmentManager.m38535c(2)) {
                        Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + b);
                    }
                    m38410a(b);
                } else {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
            }
        }
    }

    @Nullable
    /* renamed from: e */
    public FragmentStateManager m38393e(@NonNull String str) {
        return this.f4418b.get(str);
    }

    @NonNull
    /* renamed from: c */
    public List<Fragment> m38399c() {
        ArrayList arrayList = new ArrayList();
        for (FragmentStateManager fragmentStateManager : this.f4418b.values()) {
            if (fragmentStateManager != null) {
                arrayList.add(fragmentStateManager.m38422k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: d */
    public Fragment m38395d(@NonNull String str) {
        Fragment b;
        for (FragmentStateManager fragmentStateManager : this.f4418b.values()) {
            if (!(fragmentStateManager == null || (b = fragmentStateManager.m38422k().m38750b(str)) == null)) {
                return b;
            }
        }
        return null;
    }

    @NonNull
    /* renamed from: b */
    public List<FragmentStateManager> m38404b() {
        ArrayList arrayList = new ArrayList();
        for (FragmentStateManager fragmentStateManager : this.f4418b.values()) {
            if (fragmentStateManager != null) {
                arrayList.add(fragmentStateManager);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m38408a(@NonNull FragmentStateManager fragmentStateManager) {
        Fragment k = fragmentStateManager.m38422k();
        if (!m38407a(k.f4219g)) {
            this.f4418b.put(k.f4219g, fragmentStateManager);
            if (k.f4190D) {
                if (k.f4189C) {
                    this.f4419c.m38451a(k);
                } else {
                    this.f4419c.m38442e(k);
                }
                k.f4190D = false;
            }
            if (FragmentManager.m38535c(2)) {
                Log.v("FragmentManager", "Added fragment to active set " + k);
            }
        }
    }

    @Nullable
    /* renamed from: b */
    public Fragment m38403b(@IdRes int i) {
        for (int size = this.f4417a.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f4417a.get(size);
            if (fragment != null && fragment.f4236x == i) {
                return fragment;
            }
        }
        for (FragmentStateManager fragmentStateManager : this.f4418b.values()) {
            if (fragmentStateManager != null) {
                Fragment k = fragmentStateManager.m38422k();
                if (k.f4236x == i) {
                    return k;
                }
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: c */
    public Fragment m38397c(@Nullable String str) {
        if (str != null) {
            for (int size = this.f4417a.size() - 1; size >= 0; size--) {
                Fragment fragment = this.f4417a.get(size);
                if (fragment != null && str.equals(fragment.f4238z)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (FragmentStateManager fragmentStateManager : this.f4418b.values()) {
            if (fragmentStateManager != null) {
                Fragment k = fragmentStateManager.m38422k();
                if (str.equals(k.f4238z)) {
                    return k;
                }
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: b */
    public Fragment m38400b(@NonNull String str) {
        FragmentStateManager fragmentStateManager = this.f4418b.get(str);
        if (fragmentStateManager != null) {
            return fragmentStateManager.m38422k();
        }
        return null;
    }

    /* renamed from: b */
    public int m38402b(@NonNull Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.f4194H;
        if (viewGroup == null) {
            return -1;
        }
        int indexOf = this.f4417a.indexOf(fragment);
        for (int i = indexOf - 1; i >= 0; i--) {
            Fragment fragment2 = this.f4417a.get(i);
            if (fragment2.f4194H == viewGroup && (view2 = fragment2.f4195I) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            indexOf++;
            if (indexOf >= this.f4417a.size()) {
                return -1;
            }
            Fragment fragment3 = this.f4417a.get(indexOf);
            if (fragment3.f4194H == viewGroup && (view = fragment3.f4195I) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    /* renamed from: a */
    public void m38410a(@NonNull Fragment fragment) {
        if (!this.f4417a.contains(fragment)) {
            synchronized (this.f4417a) {
                this.f4417a.add(fragment);
            }
            fragment.f4225m = true;
            return;
        }
        throw new IllegalStateException("Fragment already added: " + fragment);
    }

    /* renamed from: a */
    public void m38411a(int i) {
        for (FragmentStateManager fragmentStateManager : this.f4418b.values()) {
            if (fragmentStateManager != null) {
                fragmentStateManager.m38434a(i);
            }
        }
    }

    /* renamed from: a */
    public void m38412a() {
        this.f4418b.values().removeAll(Collections.singleton(null));
    }

    /* renamed from: a */
    public boolean m38407a(@NonNull String str) {
        return this.f4418b.get(str) != null;
    }

    /* renamed from: a */
    public void m38406a(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
        String str2 = str + "    ";
        if (!this.f4418b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (FragmentStateManager fragmentStateManager : this.f4418b.values()) {
                printWriter.print(str);
                if (fragmentStateManager != null) {
                    Fragment k = fragmentStateManager.m38422k();
                    printWriter.println(k);
                    k.mo24936a(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f4417a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size; i++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(this.f4417a.get(i).toString());
            }
        }
    }
}
