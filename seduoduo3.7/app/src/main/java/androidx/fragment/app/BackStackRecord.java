package androidx.fragment.app;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import java.io.PrintWriter;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class BackStackRecord extends FragmentTransaction implements FragmentManager.BackStackEntry, FragmentManager.OpGenerator {

    /* renamed from: t */
    public final FragmentManager f4120t;

    /* renamed from: u */
    public boolean f4121u;

    /* renamed from: v */
    public int f4122v;

    public BackStackRecord(@NonNull FragmentManager fragmentManager) {
        super(fragmentManager.m38483y(), fragmentManager.m38606B() != null ? fragmentManager.m38606B().m38628c().getClassLoader() : null);
        this.f4122v = -1;
        this.f4120t = fragmentManager;
    }

    /* renamed from: a */
    public void m38865a(String str, PrintWriter printWriter) {
        m38864a(str, printWriter, true);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    @NonNull
    /* renamed from: b */
    public FragmentTransaction mo38371b(@NonNull Fragment fragment) {
        FragmentManager fragmentManager = fragment.f4232t;
        if (fragmentManager == null || fragmentManager == this.f4120t) {
            super.mo38371b(fragment);
            return this;
        }
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.FragmentTransaction
    @NonNull
    /* renamed from: c */
    public FragmentTransaction mo38369c(@NonNull Fragment fragment) {
        FragmentManager fragmentManager = fragment.f4232t;
        if (fragmentManager == null || fragmentManager == this.f4120t) {
            super.mo38369c(fragment);
            return this;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* renamed from: d */
    public void mo38368d() {
        m38367e();
        this.f4120t.m38542b((FragmentManager.OpGenerator) this, true);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* renamed from: f */
    public boolean mo38366f() {
        return this.f4435c.isEmpty();
    }

    /* renamed from: g */
    public void m38856g() {
        int size = this.f4435c.size();
        for (int i = 0; i < size; i++) {
            FragmentTransaction.C0410Op op = this.f4435c.get(i);
            Fragment fragment = op.f4453b;
            if (fragment != null) {
                fragment.m38709k(false);
                fragment.m38746c(this.f4440h);
                fragment.m38763a(this.f4448p, this.f4449q);
            }
            switch (op.f4452a) {
                case 1:
                    fragment.m38784a(op.f4454c, op.f4455d, op.f4456e, op.f4457f);
                    this.f4120t.m38568a(fragment, false);
                    this.f4120t.m38574a(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + op.f4452a);
                case 3:
                    fragment.m38784a(op.f4454c, op.f4455d, op.f4456e, op.f4457f);
                    this.f4120t.m38490u(fragment);
                    break;
                case 4:
                    fragment.m38784a(op.f4454c, op.f4455d, op.f4456e, op.f4457f);
                    this.f4120t.m38504n(fragment);
                    break;
                case 5:
                    fragment.m38784a(op.f4454c, op.f4455d, op.f4456e, op.f4457f);
                    this.f4120t.m38568a(fragment, false);
                    this.f4120t.m38480z(fragment);
                    break;
                case 6:
                    fragment.m38784a(op.f4454c, op.f4455d, op.f4456e, op.f4457f);
                    this.f4120t.m38516h(fragment);
                    break;
                case 7:
                    fragment.m38784a(op.f4454c, op.f4455d, op.f4456e, op.f4457f);
                    this.f4120t.m38568a(fragment, false);
                    this.f4120t.m38534c(fragment);
                    break;
                case 8:
                    this.f4120t.m38484x(fragment);
                    break;
                case 9:
                    this.f4120t.m38484x(null);
                    break;
                case 10:
                    this.f4120t.m38569a(fragment, op.f4459h);
                    break;
            }
            if (!this.f4450r && op.f4452a != 1 && fragment != null && !FragmentManager.f4312b) {
                this.f4120t.m38494s(fragment);
            }
        }
        if (!(this.f4450r || FragmentManager.f4312b)) {
            FragmentManager fragmentManager = this.f4120t;
            fragmentManager.m38586a(fragmentManager.f4345s, true);
        }
    }

    @Nullable
    /* renamed from: h */
    public String m38855h() {
        return this.f4443k;
    }

    /* renamed from: i */
    public boolean m38854i() {
        for (int i = 0; i < this.f4435c.size(); i++) {
            if (m38860b(this.f4435c.get(i))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: j */
    public void m38853j() {
        if (this.f4451s != null) {
            for (int i = 0; i < this.f4451s.size(); i++) {
                this.f4451s.get(i).run();
            }
            this.f4451s = null;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f4122v >= 0) {
            sb.append(" #");
            sb.append(this.f4122v);
        }
        if (this.f4443k != null) {
            sb.append(" ");
            sb.append(this.f4443k);
        }
        sb.append("}");
        return sb.toString();
    }

    /* renamed from: a */
    public void m38864a(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f4443k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f4122v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f4121u);
            if (this.f4440h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f4440h));
            }
            if (!(this.f4436d == 0 && this.f4437e == 0)) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f4436d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f4437e));
            }
            if (!(this.f4438f == 0 && this.f4439g == 0)) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f4438f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f4439g));
            }
            if (!(this.f4444l == 0 && this.f4445m == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f4444l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f4445m);
            }
            if (!(this.f4446n == 0 && this.f4447o == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f4446n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f4447o);
            }
        }
        if (!this.f4435c.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = this.f4435c.size();
            for (int i = 0; i < size; i++) {
                FragmentTransaction.C0410Op op = this.f4435c.get(i);
                switch (op.f4452a) {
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
                        str2 = "cmd=" + op.f4452a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(op.f4453b);
                if (z) {
                    if (!(op.f4454c == 0 && op.f4455d == 0)) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(op.f4454c));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(op.f4455d));
                    }
                    if (op.f4456e != 0 || op.f4457f != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(op.f4456e));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(op.f4457f));
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* renamed from: b */
    public int mo38374b() {
        return m38858b(true);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* renamed from: c */
    public void mo38370c() {
        m38367e();
        this.f4120t.m38542b((FragmentManager.OpGenerator) this, false);
    }

    /* renamed from: b */
    public int m38858b(boolean z) {
        if (!this.f4121u) {
            if (FragmentManager.m38535c(2)) {
                Log.v("FragmentManager", "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new LogWriter("FragmentManager"));
                m38865a("  ", printWriter);
                printWriter.close();
            }
            this.f4121u = true;
            if (this.f4441i) {
                this.f4122v = this.f4120t.m38589a();
            } else {
                this.f4122v = -1;
            }
            this.f4120t.m38563a(this, z);
            return this.f4122v;
        }
        throw new IllegalStateException("commit already called");
    }

    /* renamed from: c */
    public void m38857c(boolean z) {
        for (int size = this.f4435c.size() - 1; size >= 0; size--) {
            FragmentTransaction.C0410Op op = this.f4435c.get(size);
            Fragment fragment = op.f4453b;
            if (fragment != null) {
                fragment.m38709k(true);
                fragment.m38746c(FragmentManager.m38523e(this.f4440h));
                fragment.m38763a(this.f4449q, this.f4448p);
            }
            switch (op.f4452a) {
                case 1:
                    fragment.m38784a(op.f4454c, op.f4455d, op.f4456e, op.f4457f);
                    this.f4120t.m38568a(fragment, true);
                    this.f4120t.m38490u(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + op.f4452a);
                case 3:
                    fragment.m38784a(op.f4454c, op.f4455d, op.f4456e, op.f4457f);
                    this.f4120t.m38574a(fragment);
                    break;
                case 4:
                    fragment.m38784a(op.f4454c, op.f4455d, op.f4456e, op.f4457f);
                    this.f4120t.m38480z(fragment);
                    break;
                case 5:
                    fragment.m38784a(op.f4454c, op.f4455d, op.f4456e, op.f4457f);
                    this.f4120t.m38568a(fragment, true);
                    this.f4120t.m38504n(fragment);
                    break;
                case 6:
                    fragment.m38784a(op.f4454c, op.f4455d, op.f4456e, op.f4457f);
                    this.f4120t.m38534c(fragment);
                    break;
                case 7:
                    fragment.m38784a(op.f4454c, op.f4455d, op.f4456e, op.f4457f);
                    this.f4120t.m38568a(fragment, true);
                    this.f4120t.m38516h(fragment);
                    break;
                case 8:
                    this.f4120t.m38484x(null);
                    break;
                case 9:
                    this.f4120t.m38484x(fragment);
                    break;
                case 10:
                    this.f4120t.m38569a(fragment, op.f4458g);
                    break;
            }
            if (!this.f4450r && op.f4452a != 3 && fragment != null && !FragmentManager.f4312b) {
                this.f4120t.m38494s(fragment);
            }
        }
        if (!(this.f4450r || !z || FragmentManager.f4312b)) {
            FragmentManager fragmentManager = this.f4120t;
            fragmentManager.m38586a(fragmentManager.f4345s, true);
        }
    }

    /* renamed from: b */
    public boolean m38861b(int i) {
        int size = this.f4435c.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment fragment = this.f4435c.get(i2).f4453b;
            int i3 = fragment != null ? fragment.f4237y : 0;
            if (i3 != 0 && i3 == i) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public Fragment m38859b(ArrayList<Fragment> arrayList, Fragment fragment) {
        for (int size = this.f4435c.size() - 1; size >= 0; size--) {
            FragmentTransaction.C0410Op op = this.f4435c.get(size);
            int i = op.f4452a;
            if (i != 1) {
                if (i != 3) {
                    switch (i) {
                        case 8:
                            fragment = null;
                            break;
                        case 9:
                            fragment = op.f4453b;
                            break;
                        case 10:
                            op.f4459h = op.f4458g;
                            break;
                    }
                }
                arrayList.add(op.f4453b);
            }
            arrayList.remove(op.f4453b);
        }
        return fragment;
    }

    /* renamed from: b */
    public static boolean m38860b(FragmentTransaction.C0410Op op) {
        Fragment fragment = op.f4453b;
        return fragment != null && fragment.f4225m && fragment.f4195I != null && !fragment.f4188B && !fragment.f4187A && fragment.m38741ca();
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* renamed from: a */
    public void mo38382a(int i, Fragment fragment, @Nullable String str, int i2) {
        super.mo38382a(i, fragment, str, i2);
        fragment.f4232t = this.f4120t;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    @NonNull
    /* renamed from: a */
    public FragmentTransaction mo38379a(@NonNull Fragment fragment, @NonNull Lifecycle.State state) {
        if (fragment.f4232t != this.f4120t) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + this.f4120t);
        } else if (state == Lifecycle.State.INITIALIZED && fragment.f4214b > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + state + " after the Fragment has been created");
        } else if (state != Lifecycle.State.DESTROYED) {
            super.mo38379a(fragment, state);
            return this;
        } else {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + state + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
        }
    }

    /* renamed from: a */
    public void m38867a(int i) {
        FragmentTransaction.C0410Op op;
        if (this.f4441i) {
            if (FragmentManager.m38535c(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            int size = this.f4435c.size();
            for (int i2 = 0; i2 < size; i2++) {
                Fragment fragment = this.f4435c.get(i2).f4453b;
                if (fragment != null) {
                    fragment.f4231s += i;
                    if (FragmentManager.m38535c(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + op.f4453b + " to " + op.f4453b.f4231s);
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* renamed from: a */
    public int mo38385a() {
        return m38858b(false);
    }

    @Override // androidx.fragment.app.FragmentManager.OpGenerator
    /* renamed from: a */
    public boolean mo38457a(@NonNull ArrayList<BackStackRecord> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        if (FragmentManager.m38535c(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(false);
        if (!this.f4441i) {
            return true;
        }
        this.f4120t.m38576a(this);
        return true;
    }

    /* renamed from: a */
    public boolean m38863a(ArrayList<BackStackRecord> arrayList, int i, int i2) {
        if (i2 == i) {
            return false;
        }
        int size = this.f4435c.size();
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            Fragment fragment = this.f4435c.get(i4).f4453b;
            int i5 = fragment != null ? fragment.f4237y : 0;
            if (!(i5 == 0 || i5 == i3)) {
                for (int i6 = i; i6 < i2; i6++) {
                    BackStackRecord backStackRecord = arrayList.get(i6);
                    int size2 = backStackRecord.f4435c.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        Fragment fragment2 = backStackRecord.f4435c.get(i7).f4453b;
                        if ((fragment2 != null ? fragment2.f4237y : 0) == i5) {
                            return true;
                        }
                    }
                }
                i3 = i5;
            }
        }
        return false;
    }

    /* renamed from: a */
    public Fragment m38862a(ArrayList<Fragment> arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i = 0;
        while (i < this.f4435c.size()) {
            FragmentTransaction.C0410Op op = this.f4435c.get(i);
            int i2 = op.f4452a;
            if (i2 != 1) {
                if (i2 == 2) {
                    Fragment fragment3 = op.f4453b;
                    int i3 = fragment3.f4237y;
                    Fragment fragment4 = fragment2;
                    int i4 = i;
                    boolean z = false;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        Fragment fragment5 = arrayList.get(size);
                        if (fragment5.f4237y == i3) {
                            if (fragment5 == fragment3) {
                                z = true;
                            } else {
                                if (fragment5 == fragment4) {
                                    this.f4435c.add(i4, new FragmentTransaction.C0410Op(9, fragment5));
                                    i4++;
                                    fragment4 = null;
                                }
                                FragmentTransaction.C0410Op op2 = new FragmentTransaction.C0410Op(3, fragment5);
                                op2.f4454c = op.f4454c;
                                op2.f4456e = op.f4456e;
                                op2.f4455d = op.f4455d;
                                op2.f4457f = op.f4457f;
                                this.f4435c.add(i4, op2);
                                arrayList.remove(fragment5);
                                i4++;
                            }
                        }
                    }
                    if (z) {
                        this.f4435c.remove(i4);
                        i4--;
                    } else {
                        op.f4452a = 1;
                        arrayList.add(fragment3);
                    }
                    i = i4;
                    fragment2 = fragment4;
                } else if (i2 == 3 || i2 == 6) {
                    arrayList.remove(op.f4453b);
                    Fragment fragment6 = op.f4453b;
                    if (fragment6 == fragment2) {
                        this.f4435c.add(i, new FragmentTransaction.C0410Op(9, fragment6));
                        i++;
                        fragment2 = null;
                    }
                } else if (i2 != 7) {
                    if (i2 == 8) {
                        this.f4435c.add(i, new FragmentTransaction.C0410Op(9, fragment2));
                        i++;
                        fragment2 = op.f4453b;
                    }
                }
                i++;
            }
            arrayList.add(op.f4453b);
            i++;
        }
        return fragment2;
    }

    /* renamed from: a */
    public void m38866a(Fragment.OnStartEnterTransitionListener onStartEnterTransitionListener) {
        for (int i = 0; i < this.f4435c.size(); i++) {
            FragmentTransaction.C0410Op op = this.f4435c.get(i);
            if (m38860b(op)) {
                op.f4453b.m38766a(onStartEnterTransitionListener);
            }
        }
    }
}
