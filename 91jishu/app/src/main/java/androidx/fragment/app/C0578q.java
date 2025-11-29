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
public class C0578q {

    /* renamed from: a */
    private final ArrayList<Fragment> f3176a = new ArrayList<>();

    /* renamed from: b */
    private final HashMap<String, C0575o> f3177b = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m24084a(Fragment fragment) {
        if (this.f3176a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f3176a) {
            this.f3176a.add(fragment);
        }
        fragment.mAdded = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m24083b() {
        this.f3177b.values().removeAll(Collections.singleton(null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m24082c(String str) {
        return this.f3177b.containsKey(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m24081d(int i) {
        Iterator<Fragment> it = this.f3176a.iterator();
        while (it.hasNext()) {
            C0575o c0575o = this.f3177b.get(it.next().mWho);
            if (c0575o != null) {
                c0575o.m24087r(i);
            }
        }
        for (C0575o c0575o2 : this.f3177b.values()) {
            if (c0575o2 != null) {
                c0575o2.m24087r(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m24080e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f3177b.isEmpty()) {
            printWriter.print(str);
            printWriter.print("Active Fragments:");
            for (C0575o c0575o : this.f3177b.values()) {
                printWriter.print(str);
                if (c0575o != null) {
                    Fragment m24096i = c0575o.m24096i();
                    printWriter.println(m24096i);
                    m24096i.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f3176a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size; i++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(this.f3176a.get(i).toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public Fragment m24079f(String str) {
        C0575o c0575o = this.f3177b.get(str);
        if (c0575o != null) {
            return c0575o.m24096i();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public Fragment m24078g(int i) {
        for (int size = this.f3176a.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f3176a.get(size);
            if (fragment != null && fragment.mFragmentId == i) {
                return fragment;
            }
        }
        for (C0575o c0575o : this.f3177b.values()) {
            if (c0575o != null) {
                Fragment m24096i = c0575o.m24096i();
                if (m24096i.mFragmentId == i) {
                    return m24096i;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public Fragment m24077h(String str) {
        if (str != null) {
            for (int size = this.f3176a.size() - 1; size >= 0; size--) {
                Fragment fragment = this.f3176a.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str != null) {
            for (C0575o c0575o : this.f3177b.values()) {
                if (c0575o != null) {
                    Fragment m24096i = c0575o.m24096i();
                    if (str.equals(m24096i.mTag)) {
                        return m24096i;
                    }
                }
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public Fragment m24076i(String str) {
        Fragment findFragmentByWho;
        for (C0575o c0575o : this.f3177b.values()) {
            if (c0575o != null && (findFragmentByWho = c0575o.m24096i().findFragmentByWho(str)) != null) {
                return findFragmentByWho;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public Fragment m24075j(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        View view = fragment.mView;
        if (viewGroup != null && view != null) {
            for (int indexOf = this.f3176a.indexOf(fragment) - 1; indexOf >= 0; indexOf--) {
                Fragment fragment2 = this.f3176a.get(indexOf);
                if (fragment2.mContainer == viewGroup && fragment2.mView != null) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public List<Fragment> m24074k() {
        ArrayList arrayList = new ArrayList();
        Iterator<C0575o> it = this.f3177b.values().iterator();
        while (it.hasNext()) {
            C0575o next = it.next();
            arrayList.add(next != null ? next.m24096i() : null);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public C0575o m24073l(String str) {
        return this.f3177b.get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public List<Fragment> m24072m() {
        ArrayList arrayList;
        if (this.f3176a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f3176a) {
            arrayList = new ArrayList(this.f3176a);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public void m24071n(C0575o c0575o) {
        this.f3177b.put(c0575o.m24096i().mWho, c0575o);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public void m24070o(C0575o c0575o) {
        Fragment m24096i = c0575o.m24096i();
        for (C0575o c0575o2 : this.f3177b.values()) {
            if (c0575o2 != null) {
                Fragment m24096i2 = c0575o2.m24096i();
                if (m24096i.mWho.equals(m24096i2.mTargetWho)) {
                    m24096i2.mTarget = m24096i;
                    m24096i2.mTargetWho = null;
                }
            }
        }
        this.f3177b.put(m24096i.mWho, null);
        String str = m24096i.mTargetWho;
        if (str != null) {
            m24096i.mTarget = m24079f(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public void m24069p(Fragment fragment) {
        synchronized (this.f3176a) {
            this.f3176a.remove(fragment);
        }
        fragment.mAdded = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public void m24068q() {
        this.f3177b.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public void m24067r(List<String> list) {
        this.f3176a.clear();
        if (list != null) {
            for (String str : list) {
                Fragment m24079f = m24079f(str);
                if (m24079f == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (AbstractC0557j.m24144r0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + m24079f);
                }
                m24084a(m24079f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public ArrayList<C0573n> m24066s() {
        ArrayList<C0573n> arrayList = new ArrayList<>(this.f3177b.size());
        for (C0575o c0575o : this.f3177b.values()) {
            if (c0575o != null) {
                Fragment m24096i = c0575o.m24096i();
                C0573n m24089p = c0575o.m24089p();
                arrayList.add(m24089p);
                if (AbstractC0557j.m24144r0(2)) {
                    Log.v("FragmentManager", "Saved state of " + m24096i + ": " + m24089p.f3164m);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t */
    public ArrayList<String> m24065t() {
        synchronized (this.f3176a) {
            if (this.f3176a.isEmpty()) {
                return null;
            }
            ArrayList<String> arrayList = new ArrayList<>(this.f3176a.size());
            Iterator<Fragment> it = this.f3176a.iterator();
            while (it.hasNext()) {
                Fragment next = it.next();
                arrayList.add(next.mWho);
                if (AbstractC0557j.m24144r0(2)) {
                    Log.v("FragmentManager", "saveAllState: adding fragment (" + next.mWho + "): " + next);
                }
            }
            return arrayList;
        }
    }
}
