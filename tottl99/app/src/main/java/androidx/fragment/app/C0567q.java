package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.fragment.app.q */
/* loaded from: classes.dex */
public class C0567q {

    /* renamed from: a */
    private final ArrayList<Fragment> f3175a = new ArrayList<>();

    /* renamed from: b */
    private final HashMap<String, C0564o> f3176b = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo3449a(Fragment fragment) {
        if (this.f3175a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f3175a) {
            this.f3175a.add(fragment);
        }
        fragment.mAdded = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo3450b() {
        this.f3176b.values().removeAll(Collections.singleton(null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean mo3451c(String str) {
        return this.f3176b.containsKey(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo3452d(int i) {
        Iterator<Fragment> it = this.f3175a.iterator();
        while (it.hasNext()) {
            C0564o c0564o = this.f3176b.get(it.next().mWho);
            if (c0564o != null) {
                c0564o.mo3437r(i);
            }
        }
        for (C0564o c0564o2 : this.f3176b.values()) {
            if (c0564o2 != null) {
                c0564o2.mo3437r(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void mo3453e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f3176b.isEmpty()) {
            printWriter.print(str);
            printWriter.print("Active Fragments:");
            for (C0564o c0564o : this.f3176b.values()) {
                printWriter.print(str);
                if (c0564o != null) {
                    Fragment mo3429i = c0564o.mo3429i();
                    printWriter.println(mo3429i);
                    mo3429i.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f3175a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size; i++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(this.f3175a.get(i).toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public Fragment mo3454f(String str) {
        C0564o c0564o = this.f3176b.get(str);
        if (c0564o != null) {
            return c0564o.mo3429i();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public Fragment mo3455g(int i) {
        for (int size = this.f3175a.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f3175a.get(size);
            if (fragment != null && fragment.mFragmentId == i) {
                return fragment;
            }
        }
        for (C0564o c0564o : this.f3176b.values()) {
            if (c0564o != null) {
                Fragment mo3429i = c0564o.mo3429i();
                if (mo3429i.mFragmentId == i) {
                    return mo3429i;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public Fragment mo3456h(String str) {
        if (str != null) {
            for (int size = this.f3175a.size() - 1; size >= 0; size--) {
                Fragment fragment = this.f3175a.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str != null) {
            for (C0564o c0564o : this.f3176b.values()) {
                if (c0564o != null) {
                    Fragment mo3429i = c0564o.mo3429i();
                    if (str.equals(mo3429i.mTag)) {
                        return mo3429i;
                    }
                }
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public Fragment mo3457i(String str) {
        Fragment findFragmentByWho;
        for (C0564o c0564o : this.f3176b.values()) {
            if (c0564o != null && (findFragmentByWho = c0564o.mo3429i().findFragmentByWho(str)) != null) {
                return findFragmentByWho;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public Fragment mo3458j(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        View view = fragment.mView;
        if (viewGroup != null && view != null) {
            for (int indexOf = this.f3175a.indexOf(fragment) - 1; indexOf >= 0; indexOf--) {
                Fragment fragment2 = this.f3175a.get(indexOf);
                if (fragment2.mContainer == viewGroup && fragment2.mView != null) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public List<Fragment> mo3459k() {
        ArrayList arrayList = new ArrayList();
        Iterator<C0564o> it = this.f3176b.values().iterator();
        while (it.hasNext()) {
            C0564o next = it.next();
            arrayList.add(next != null ? next.mo3429i() : null);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public C0564o mo3460l(String str) {
        return this.f3176b.get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public List<Fragment> mo3461m() {
        ArrayList arrayList;
        if (this.f3175a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f3175a) {
            arrayList = new ArrayList(this.f3175a);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public void mo3462n(C0564o c0564o) {
        this.f3176b.put(c0564o.mo3429i().mWho, c0564o);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public void mo3463o(C0564o c0564o) {
        Fragment mo3429i = c0564o.mo3429i();
        for (C0564o c0564o2 : this.f3176b.values()) {
            if (c0564o2 != null) {
                Fragment mo3429i2 = c0564o2.mo3429i();
                if (mo3429i.mWho.equals(mo3429i2.mTargetWho)) {
                    mo3429i2.mTarget = mo3429i;
                    mo3429i2.mTargetWho = null;
                }
            }
        }
        this.f3176b.put(mo3429i.mWho, null);
        String str = mo3429i.mTargetWho;
        if (str != null) {
            mo3429i.mTarget = mo3454f(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public void mo3464p(Fragment fragment) {
        synchronized (this.f3175a) {
            this.f3175a.remove(fragment);
        }
        fragment.mAdded = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public void mo3465q() {
        this.f3176b.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public void mo3466r(List<String> list) {
        this.f3175a.clear();
        if (list != null) {
            for (String str : list) {
                Fragment mo3454f = mo3454f(str);
                if (mo3454f == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (AbstractC0546j.m2962r0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + mo3454f);
                }
                mo3449a(mo3454f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public ArrayList<C0562n> mo3467s() {
        ArrayList<C0562n> arrayList = new ArrayList<>(this.f3176b.size());
        for (C0564o c0564o : this.f3176b.values()) {
            if (c0564o != null) {
                Fragment mo3429i = c0564o.mo3429i();
                C0562n mo3435p = c0564o.mo3435p();
                arrayList.add(mo3435p);
                if (AbstractC0546j.m2962r0(2)) {
                    Log.v("FragmentManager", "Saved state of " + mo3429i + ": " + mo3435p.f3163m);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t */
    public ArrayList<String> mo3468t() {
        synchronized (this.f3175a) {
            if (this.f3175a.isEmpty()) {
                return null;
            }
            ArrayList<String> arrayList = new ArrayList<>(this.f3175a.size());
            Iterator<Fragment> it = this.f3175a.iterator();
            while (it.hasNext()) {
                Fragment next = it.next();
                arrayList.add(next.mWho);
                if (AbstractC0546j.m2962r0(2)) {
                    Log.v("FragmentManager", "saveAllState: adding fragment (" + next.mWho + "): " + next);
                }
            }
            return arrayList;
        }
    }
}
