package a.l.a;

import a.l.a.k;
import a.l.a.s;
import a.n.d;
import android.view.animation.Interpolator;
import androidx.fragment.app.Fragment;
import com.junge.algorithmAide.db.DaoMaster;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a extends s implements k.h {
    public final k r;
    public boolean s;
    public int t = -1;

    public a(k kVar) {
        this.r = kVar;
    }

    public static boolean m(s.a aVar) {
        Fragment fragment = aVar.f1084b;
        if (fragment == null || !fragment.l || fragment.F == null || fragment.A || fragment.z) {
            return false;
        }
        Fragment.a aVar2 = fragment.J;
        return false;
    }

    @Override // a.l.a.k.h
    public boolean a(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        Interpolator interpolator = k.H;
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.h) {
            return true;
        }
        k kVar = this.r;
        if (kVar.i == null) {
            kVar.i = new ArrayList<>();
        }
        kVar.i.add(this);
        return true;
    }

    @Override // a.l.a.s
    public int c() {
        return g(false);
    }

    @Override // a.l.a.s
    public void d(int i, Fragment fragment, String str, int i2) {
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            StringBuilder i3 = b.a.a.a.a.i("Fragment ");
            i3.append(cls.getCanonicalName());
            i3.append(" must be a public static class to be  properly recreated from instance state.");
            throw new IllegalStateException(i3.toString());
        }
        if (str != null) {
            String str2 = fragment.y;
            if (str2 == null || str.equals(str2)) {
                fragment.y = str;
            } else {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.y + " now " + str);
            }
        }
        if (i != 0) {
            if (i != -1) {
                int i4 = fragment.w;
                if (i4 == 0 || i4 == i) {
                    fragment.w = i;
                    fragment.x = i;
                } else {
                    throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.w + " now " + i);
                }
            } else {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
        }
        b(new s.a(i2, fragment));
        fragment.s = this.r;
    }

    @Override // a.l.a.s
    public s e(Fragment fragment, d.b bVar) {
        if (fragment.s == this.r) {
            d.b bVar2 = d.b.CREATED;
            if (bVar.compareTo(bVar2) >= 0) {
                b(new s.a(10, fragment, bVar));
                return this;
            }
            throw new IllegalArgumentException("Cannot set maximum Lifecycle below " + bVar2);
        }
        StringBuilder i = b.a.a.a.a.i("Cannot setMaxLifecycle for Fragment not attached to FragmentManager ");
        i.append(this.r);
        throw new IllegalArgumentException(i.toString());
    }

    public void f(int i) {
        if (this.h) {
            Interpolator interpolator = k.H;
            int size = this.f1076a.size();
            for (int i2 = 0; i2 < size; i2++) {
                Fragment fragment = this.f1076a.get(i2).f1084b;
                if (fragment != null) {
                    fragment.r += i;
                    Interpolator interpolator2 = k.H;
                }
            }
        }
    }

    public int g(boolean z) {
        if (!this.s) {
            Interpolator interpolator = k.H;
            this.s = true;
            int i = -1;
            if (this.h) {
                k kVar = this.r;
                synchronized (kVar) {
                    ArrayList<Integer> arrayList = kVar.n;
                    if (arrayList != null && arrayList.size() > 0) {
                        ArrayList<Integer> arrayList2 = kVar.n;
                        i = arrayList2.remove(arrayList2.size() - 1).intValue();
                        kVar.m.set(i, this);
                    }
                    if (kVar.m == null) {
                        kVar.m = new ArrayList<>();
                    }
                    i = kVar.m.size();
                    kVar.m.add(this);
                }
            }
            this.t = i;
            this.r.Q(this, z);
            return this.t;
        }
        throw new IllegalStateException("commit already called");
    }

    public void h(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.j);
            printWriter.print(" mIndex=");
            printWriter.print(this.t);
            printWriter.print(" mCommitted=");
            printWriter.println(this.s);
            if (this.f1081f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f1081f));
                printWriter.print(" mTransitionStyle=#");
                printWriter.println(Integer.toHexString(this.f1082g));
            }
            if (!(this.f1077b == 0 && this.f1078c == 0)) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1077b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1078c));
            }
            if (!(this.f1079d == 0 && this.f1080e == 0)) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1079d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1080e));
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
        if (!this.f1076a.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = this.f1076a.size();
            for (int i = 0; i < size; i++) {
                s.a aVar = this.f1076a.get(i);
                switch (aVar.f1083a) {
                    case 0:
                        str2 = "NULL";
                        break;
                    case DaoMaster.SCHEMA_VERSION /* 1 */:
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
                        StringBuilder i2 = b.a.a.a.a.i("cmd=");
                        i2.append(aVar.f1083a);
                        str2 = i2.toString();
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(aVar.f1084b);
                if (z) {
                    if (!(aVar.f1085c == 0 && aVar.f1086d == 0)) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.f1085c));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.f1086d));
                    }
                    if (aVar.f1087e != 0 || aVar.f1088f != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.f1087e));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.f1088f));
                    }
                }
            }
        }
    }

    public void i() {
        int size = this.f1076a.size();
        for (int i = 0; i < size; i++) {
            s.a aVar = this.f1076a.get(i);
            Fragment fragment = aVar.f1084b;
            if (fragment != null) {
                int i2 = this.f1081f;
                int i3 = this.f1082g;
                if (!(fragment.J == null && i2 == 0 && i3 == 0)) {
                    fragment.b();
                    Fragment.a aVar2 = fragment.J;
                    aVar2.f1764e = i2;
                    aVar2.f1765f = i3;
                }
            }
            switch (aVar.f1083a) {
                case DaoMaster.SCHEMA_VERSION /* 1 */:
                    fragment.Y(aVar.f1085c);
                    this.r.f(fragment, false);
                    break;
                case 2:
                default:
                    StringBuilder i4 = b.a.a.a.a.i("Unknown cmd: ");
                    i4.append(aVar.f1083a);
                    throw new IllegalArgumentException(i4.toString());
                case 3:
                    fragment.Y(aVar.f1086d);
                    this.r.i0(fragment);
                    break;
                case 4:
                    fragment.Y(aVar.f1086d);
                    this.r.getClass();
                    if (!fragment.z) {
                        fragment.z = true;
                        fragment.L = !fragment.L;
                        break;
                    }
                    break;
                case 5:
                    fragment.Y(aVar.f1085c);
                    this.r.getClass();
                    if (fragment.z) {
                        fragment.z = false;
                        fragment.L = !fragment.L;
                        break;
                    }
                    break;
                case 6:
                    fragment.Y(aVar.f1086d);
                    this.r.m(fragment);
                    break;
                case 7:
                    fragment.Y(aVar.f1085c);
                    this.r.h(fragment);
                    break;
                case 8:
                    this.r.p0(fragment);
                    break;
                case 9:
                    this.r.p0(null);
                    break;
                case 10:
                    this.r.o0(fragment, aVar.h);
                    break;
            }
            if (!(this.q || aVar.f1083a == 1 || fragment == null)) {
                this.r.c0(fragment);
            }
        }
        if (!this.q) {
            k kVar = this.r;
            kVar.d0(kVar.p, true);
        }
    }

    public void j(boolean z) {
        for (int size = this.f1076a.size() - 1; size >= 0; size--) {
            s.a aVar = this.f1076a.get(size);
            Fragment fragment = aVar.f1084b;
            if (fragment != null) {
                int i = this.f1081f;
                Interpolator interpolator = k.H;
                int i2 = 8194;
                if (i != 4097) {
                    i2 = i != 4099 ? i != 8194 ? 0 : 4097 : 4099;
                }
                int i3 = this.f1082g;
                if (!(fragment.J == null && i2 == 0 && i3 == 0)) {
                    fragment.b();
                    Fragment.a aVar2 = fragment.J;
                    aVar2.f1764e = i2;
                    aVar2.f1765f = i3;
                }
            }
            switch (aVar.f1083a) {
                case DaoMaster.SCHEMA_VERSION /* 1 */:
                    fragment.Y(aVar.f1088f);
                    this.r.i0(fragment);
                    break;
                case 2:
                default:
                    StringBuilder i4 = b.a.a.a.a.i("Unknown cmd: ");
                    i4.append(aVar.f1083a);
                    throw new IllegalArgumentException(i4.toString());
                case 3:
                    fragment.Y(aVar.f1087e);
                    this.r.f(fragment, false);
                    break;
                case 4:
                    fragment.Y(aVar.f1087e);
                    this.r.getClass();
                    if (fragment.z) {
                        fragment.z = false;
                        fragment.L = !fragment.L;
                        break;
                    }
                    break;
                case 5:
                    fragment.Y(aVar.f1088f);
                    this.r.getClass();
                    if (!fragment.z) {
                        fragment.z = true;
                        fragment.L = !fragment.L;
                        break;
                    }
                    break;
                case 6:
                    fragment.Y(aVar.f1087e);
                    this.r.h(fragment);
                    break;
                case 7:
                    fragment.Y(aVar.f1088f);
                    this.r.m(fragment);
                    break;
                case 8:
                    this.r.p0(null);
                    break;
                case 9:
                    this.r.p0(fragment);
                    break;
                case 10:
                    this.r.o0(fragment, aVar.f1089g);
                    break;
            }
            if (!(this.q || aVar.f1083a == 3 || fragment == null)) {
                this.r.c0(fragment);
            }
        }
        if (!this.q && z) {
            k kVar = this.r;
            kVar.d0(kVar.p, true);
        }
    }

    public boolean k(int i) {
        int size = this.f1076a.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment fragment = this.f1076a.get(i2).f1084b;
            int i3 = fragment != null ? fragment.x : 0;
            if (i3 != 0 && i3 == i) {
                return true;
            }
        }
        return false;
    }

    public boolean l(ArrayList<a> arrayList, int i, int i2) {
        if (i2 == i) {
            return false;
        }
        int size = this.f1076a.size();
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            Fragment fragment = this.f1076a.get(i4).f1084b;
            int i5 = fragment != null ? fragment.x : 0;
            if (!(i5 == 0 || i5 == i3)) {
                for (int i6 = i; i6 < i2; i6++) {
                    a aVar = arrayList.get(i6);
                    int size2 = aVar.f1076a.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        Fragment fragment2 = aVar.f1076a.get(i7).f1084b;
                        if ((fragment2 != null ? fragment2.x : 0) == i5) {
                            return true;
                        }
                    }
                }
                i3 = i5;
            }
        }
        return false;
    }

    public s n(Fragment fragment) {
        k kVar = fragment.s;
        if (kVar == null || kVar == this.r) {
            b(new s.a(8, fragment));
            return this;
        }
        StringBuilder i = b.a.a.a.a.i("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment ");
        i.append(fragment.toString());
        i.append(" is already attached to a FragmentManager.");
        throw new IllegalStateException(i.toString());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.t >= 0) {
            sb.append(" #");
            sb.append(this.t);
        }
        if (this.j != null) {
            sb.append(" ");
            sb.append(this.j);
        }
        sb.append("}");
        return sb.toString();
    }
}
