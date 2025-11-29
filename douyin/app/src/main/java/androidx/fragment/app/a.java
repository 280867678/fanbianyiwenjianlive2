package androidx.fragment.app;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.i.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.g;
import androidx.fragment.app.h;
import androidx.fragment.app.m;
import androidx.lifecycle.Lifecycle;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BackStackRecord.java */
/* loaded from: classes.dex */
public final class a extends m implements g.a, h.k {
    static final String N = "FragmentManager";
    final h K;
    boolean L;
    int M = -1;

    public a(h hVar) {
        this.K = hVar;
    }

    public void a(String str, PrintWriter printWriter) {
        a(str, printWriter, true);
    }

    @Override // androidx.fragment.app.g.a
    @Nullable
    public CharSequence b() {
        if (this.k != 0) {
            return this.K.F0.c().getText(this.k);
        }
        return this.l;
    }

    @Override // androidx.fragment.app.g.a
    public int c() {
        return this.m;
    }

    @Override // androidx.fragment.app.g.a
    public int d() {
        return this.k;
    }

    @Override // androidx.fragment.app.g.a
    @Nullable
    public CharSequence e() {
        if (this.m != 0) {
            return this.K.F0.c().getText(this.m);
        }
        return this.n;
    }

    @Override // androidx.fragment.app.m
    @NonNull
    public m f(@NonNull Fragment fragment) {
        h hVar = fragment.mFragmentManager;
        if (hVar == null || hVar == this.K) {
            return super.f(fragment);
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.m
    public int g() {
        return c(true);
    }

    @Override // androidx.fragment.app.g.a
    @Nullable
    public String getName() {
        return this.j;
    }

    @Override // androidx.fragment.app.m
    public void h() {
        j();
        this.K.b((h.k) this, false);
    }

    @Override // androidx.fragment.app.m
    public void i() {
        j();
        this.K.b((h.k) this, true);
    }

    @Override // androidx.fragment.app.m
    public boolean l() {
        return this.f1302a.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m() {
        int size = this.f1302a.size();
        for (int i = 0; i < size; i++) {
            m.a aVar = this.f1302a.get(i);
            Fragment fragment = aVar.f1307b;
            if (fragment != null) {
                fragment.setNextTransition(this.f, this.g);
            }
            switch (aVar.f1306a) {
                case 1:
                    fragment.setNextAnim(aVar.f1308c);
                    this.K.a(fragment, false);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f1306a);
                case 3:
                    fragment.setNextAnim(aVar.f1309d);
                    this.K.p(fragment);
                    break;
                case 4:
                    fragment.setNextAnim(aVar.f1309d);
                    this.K.i(fragment);
                    break;
                case 5:
                    fragment.setNextAnim(aVar.f1308c);
                    this.K.u(fragment);
                    break;
                case 6:
                    fragment.setNextAnim(aVar.f1309d);
                    this.K.e(fragment);
                    break;
                case 7:
                    fragment.setNextAnim(aVar.f1308c);
                    this.K.c(fragment);
                    break;
                case 8:
                    this.K.t(fragment);
                    break;
                case 9:
                    this.K.t(null);
                    break;
                case 10:
                    this.K.a(fragment, aVar.h);
                    break;
            }
            if (!(this.q || aVar.f1306a == 1 || fragment == null)) {
                this.K.m(fragment);
            }
        }
        if (!this.q) {
            h hVar = this.K;
            hVar.a(hVar.E0, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean n() {
        for (int i = 0; i < this.f1302a.size(); i++) {
            if (b(this.f1302a.get(i))) {
                return true;
            }
        }
        return false;
    }

    public void o() {
        if (this.r != null) {
            for (int i = 0; i < this.r.size(); i++) {
                this.r.get(i).run();
            }
            this.r = null;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.M >= 0) {
            sb.append(" #");
            sb.append(this.M);
        }
        if (this.j != null) {
            sb.append(" ");
            sb.append(this.j);
        }
        sb.append(com.alipay.sdk.util.g.f3195d);
        return sb.toString();
    }

    public void a(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.j);
            printWriter.print(" mIndex=");
            printWriter.print(this.M);
            printWriter.print(" mCommitted=");
            printWriter.println(this.L);
            if (this.f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f));
                printWriter.print(" mTransitionStyle=#");
                printWriter.println(Integer.toHexString(this.g));
            }
            if (!(this.f1303b == 0 && this.f1304c == 0)) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1303b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1304c));
            }
            if (!(this.f1305d == 0 && this.e == 0)) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1305d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (!(this.k == 0 && this.l == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.k));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.l);
            }
            if (!(this.m == 0 && this.n == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.m));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.n);
            }
        }
        if (!this.f1302a.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = this.f1302a.size();
            for (int i = 0; i < size; i++) {
                m.a aVar = this.f1302a.get(i);
                switch (aVar.f1306a) {
                    case 0:
                        str2 = "NULL";
                        break;
                    case 1:
                        str2 = "ADD";
                        break;
                    case 2:
                        str2 = "REPLACE";
                        break;
                    case 3:
                        str2 = "REMOVE";
                        break;
                    case 4:
                        str2 = "HIDE";
                        break;
                    case 5:
                        str2 = "SHOW";
                        break;
                    case 6:
                        str2 = "DETACH";
                        break;
                    case 7:
                        str2 = "ATTACH";
                        break;
                    case 8:
                        str2 = "SET_PRIMARY_NAV";
                        break;
                    case 9:
                        str2 = "UNSET_PRIMARY_NAV";
                        break;
                    case 10:
                        str2 = "OP_SET_MAX_LIFECYCLE";
                        break;
                    default:
                        str2 = "cmd=" + aVar.f1306a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(aVar.f1307b);
                if (z) {
                    if (!(aVar.f1308c == 0 && aVar.f1309d == 0)) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.f1308c));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.f1309d));
                    }
                    if (aVar.e != 0 || aVar.f != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.e));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.f));
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.m
    @NonNull
    public m c(@NonNull Fragment fragment) {
        h hVar = fragment.mFragmentManager;
        if (hVar == null || hVar == this.K) {
            return super.c(fragment);
        }
        throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.m
    @NonNull
    public m d(@NonNull Fragment fragment) {
        h hVar = fragment.mFragmentManager;
        if (hVar == null || hVar == this.K) {
            return super.d(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.m
    @NonNull
    public m b(@NonNull Fragment fragment) {
        h hVar = fragment.mFragmentManager;
        if (hVar == null || hVar == this.K) {
            return super.b(fragment);
        }
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.m
    @NonNull
    public m e(@Nullable Fragment fragment) {
        h hVar;
        if (fragment == null || (hVar = fragment.mFragmentManager) == null || hVar == this.K) {
            return super.e(fragment);
        }
        throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.m
    public int f() {
        return c(false);
    }

    int c(boolean z) {
        if (!this.L) {
            if (h.W0) {
                Log.v(N, "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new d(N));
                a("  ", printWriter);
                printWriter.close();
            }
            this.L = true;
            if (this.h) {
                this.M = this.K.b(this);
            } else {
                this.M = -1;
            }
            this.K.a(this, z);
            return this.M;
        }
        throw new IllegalStateException("commit already called");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(boolean z) {
        for (int size = this.f1302a.size() - 1; size >= 0; size--) {
            m.a aVar = this.f1302a.get(size);
            Fragment fragment = aVar.f1307b;
            if (fragment != null) {
                fragment.setNextTransition(h.f(this.f), this.g);
            }
            switch (aVar.f1306a) {
                case 1:
                    fragment.setNextAnim(aVar.f);
                    this.K.p(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f1306a);
                case 3:
                    fragment.setNextAnim(aVar.e);
                    this.K.a(fragment, false);
                    break;
                case 4:
                    fragment.setNextAnim(aVar.e);
                    this.K.u(fragment);
                    break;
                case 5:
                    fragment.setNextAnim(aVar.f);
                    this.K.i(fragment);
                    break;
                case 6:
                    fragment.setNextAnim(aVar.e);
                    this.K.c(fragment);
                    break;
                case 7:
                    fragment.setNextAnim(aVar.f);
                    this.K.e(fragment);
                    break;
                case 8:
                    this.K.t(null);
                    break;
                case 9:
                    this.K.t(fragment);
                    break;
                case 10:
                    this.K.a(fragment, aVar.g);
                    break;
            }
            if (!(this.q || aVar.f1306a == 3 || fragment == null)) {
                this.K.m(fragment);
            }
        }
        if (!this.q && z) {
            h hVar = this.K;
            hVar.a(hVar.E0, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean f(int i) {
        int size = this.f1302a.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment fragment = this.f1302a.get(i2).f1307b;
            int i3 = fragment != null ? fragment.mContainerId : 0;
            if (i3 != 0 && i3 == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment b(ArrayList<Fragment> arrayList, Fragment fragment) {
        for (int size = this.f1302a.size() - 1; size >= 0; size--) {
            m.a aVar = this.f1302a.get(size);
            int i = aVar.f1306a;
            if (i != 1) {
                if (i != 3) {
                    switch (i) {
                        case 8:
                            fragment = null;
                            break;
                        case 9:
                            fragment = aVar.f1307b;
                            break;
                        case 10:
                            aVar.h = aVar.g;
                            break;
                    }
                }
                arrayList.add(aVar.f1307b);
            }
            arrayList.remove(aVar.f1307b);
        }
        return fragment;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(int i) {
        m.a aVar;
        if (this.h) {
            if (h.W0) {
                Log.v(N, "Bump nesting in " + this + " by " + i);
            }
            int size = this.f1302a.size();
            for (int i2 = 0; i2 < size; i2++) {
                Fragment fragment = this.f1302a.get(i2).f1307b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i;
                    if (h.W0) {
                        Log.v(N, "Bump nesting of " + aVar.f1307b + " to " + aVar.f1307b.mBackStackNesting);
                    }
                }
            }
        }
    }

    private static boolean b(m.a aVar) {
        Fragment fragment = aVar.f1307b;
        return fragment != null && fragment.mAdded && fragment.mView != null && !fragment.mDetached && !fragment.mHidden && fragment.isPostponed();
    }

    @Override // androidx.fragment.app.g.a
    public int a() {
        return this.M;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.fragment.app.m
    public void a(int i, Fragment fragment, @Nullable String str, int i2) {
        super.a(i, fragment, str, i2);
        fragment.mFragmentManager = this.K;
    }

    @Override // androidx.fragment.app.m
    @NonNull
    public m a(@NonNull Fragment fragment, @NonNull Lifecycle.State state) {
        if (fragment.mFragmentManager != this.K) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + this.K);
        } else if (state.isAtLeast(Lifecycle.State.CREATED)) {
            return super.a(fragment, state);
        } else {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle below " + Lifecycle.State.CREATED);
        }
    }

    @Override // androidx.fragment.app.h.k
    public boolean a(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        if (h.W0) {
            Log.v(N, "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(false);
        if (!this.h) {
            return true;
        }
        this.K.a(this);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(ArrayList<a> arrayList, int i, int i2) {
        if (i2 == i) {
            return false;
        }
        int size = this.f1302a.size();
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            Fragment fragment = this.f1302a.get(i4).f1307b;
            int i5 = fragment != null ? fragment.mContainerId : 0;
            if (!(i5 == 0 || i5 == i3)) {
                for (int i6 = i; i6 < i2; i6++) {
                    a aVar = arrayList.get(i6);
                    int size2 = aVar.f1302a.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        Fragment fragment2 = aVar.f1302a.get(i7).f1307b;
                        if ((fragment2 != null ? fragment2.mContainerId : 0) == i5) {
                            return true;
                        }
                    }
                }
                i3 = i5;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment a(ArrayList<Fragment> arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i = 0;
        while (i < this.f1302a.size()) {
            m.a aVar = this.f1302a.get(i);
            int i2 = aVar.f1306a;
            if (i2 != 1) {
                if (i2 == 2) {
                    Fragment fragment3 = aVar.f1307b;
                    int i3 = fragment3.mContainerId;
                    Fragment fragment4 = fragment2;
                    i = i;
                    boolean z = false;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        Fragment fragment5 = arrayList.get(size);
                        if (fragment5.mContainerId == i3) {
                            if (fragment5 == fragment3) {
                                z = true;
                            } else {
                                if (fragment5 == fragment4) {
                                    this.f1302a.add(i, new m.a(9, fragment5));
                                    i++;
                                    fragment4 = null;
                                }
                                m.a aVar2 = new m.a(3, fragment5);
                                aVar2.f1308c = aVar.f1308c;
                                aVar2.e = aVar.e;
                                aVar2.f1309d = aVar.f1309d;
                                aVar2.f = aVar.f;
                                this.f1302a.add(i, aVar2);
                                arrayList.remove(fragment5);
                                i++;
                            }
                        }
                    }
                    if (z) {
                        this.f1302a.remove(i);
                        i--;
                    } else {
                        aVar.f1306a = 1;
                        arrayList.add(fragment3);
                    }
                    fragment2 = fragment4;
                } else if (i2 == 3 || i2 == 6) {
                    arrayList.remove(aVar.f1307b);
                    Fragment fragment6 = aVar.f1307b;
                    if (fragment6 == fragment2) {
                        this.f1302a.add(i, new m.a(9, fragment6));
                        i++;
                        fragment2 = null;
                    }
                } else if (i2 != 7) {
                    if (i2 == 8) {
                        this.f1302a.add(i, new m.a(9, fragment2));
                        i++;
                        fragment2 = aVar.f1307b;
                    }
                }
                i++;
            }
            arrayList.add(aVar.f1307b);
            i++;
        }
        return fragment2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Fragment.e eVar) {
        for (int i = 0; i < this.f1302a.size(); i++) {
            m.a aVar = this.f1302a.get(i);
            if (b(aVar)) {
                aVar.f1307b.setOnStartEnterTransitionListener(eVar);
            }
        }
    }
}
