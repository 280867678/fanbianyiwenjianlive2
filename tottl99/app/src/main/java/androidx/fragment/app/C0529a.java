package androidx.fragment.app;

import android.util.Log;
import androidx.fragment.app.AbstractC0546j;
import androidx.fragment.app.AbstractC0568r;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AbstractC0605e;
import java.io.PrintWriter;
import java.util.ArrayList;
import p006b.p028g.p037k.C1057b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.fragment.app.a */
/* loaded from: classes.dex */
public final class C0529a extends AbstractC0568r implements AbstractC0546j.AbstractC0554h {

    /* renamed from: t */
    final AbstractC0546j f3045t;

    /* renamed from: u */
    boolean f3046u;

    /* renamed from: v */
    int f3047v;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0529a(AbstractC0546j abstractC0546j) {
        super(r0, r1 != null ? r1.mo3292f().getClassLoader() : null);
        C0541f mo3356g0 = abstractC0546j.mo3356g0();
        AbstractC0542g<?> abstractC0542g = abstractC0546j.f3113p;
        this.f3047v = -1;
        this.f3045t = abstractC0546j;
    }

    /* renamed from: F */
    private static boolean m2841F(AbstractC0568r.C0569a c0569a) {
        Fragment fragment = c0569a.f3197b;
        return fragment != null && fragment.mAdded && fragment.mView != null && !fragment.mDetached && !fragment.mHidden && fragment.isPostponed();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: A */
    public void mo3223A(boolean z) {
        for (int size = this.f3179c.size() - 1; size >= 0; size--) {
            AbstractC0568r.C0569a c0569a = this.f3179c.get(size);
            Fragment fragment = c0569a.f3197b;
            if (fragment != null) {
                fragment.setNextTransition(AbstractC0546j.m2943R0(this.f3184h));
            }
            switch (c0569a.f3196a) {
                case 1:
                    fragment.setNextAnim(c0569a.f3201f);
                    this.f3045t.mo3340V0(fragment, true);
                    this.f3045t.mo3330M0(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + c0569a.f3196a);
                case 3:
                    fragment.setNextAnim(c0569a.f3200e);
                    this.f3045t.mo3351d(fragment);
                    break;
                case 4:
                    fragment.setNextAnim(c0569a.f3200e);
                    this.f3045t.mo3347Z0(fragment);
                    break;
                case 5:
                    fragment.setNextAnim(c0569a.f3201f);
                    this.f3045t.mo3340V0(fragment, true);
                    this.f3045t.mo3368p0(fragment);
                    break;
                case 6:
                    fragment.setNextAnim(c0569a.f3200e);
                    this.f3045t.mo3357h(fragment);
                    break;
                case 7:
                    fragment.setNextAnim(c0569a.f3201f);
                    this.f3045t.mo3340V0(fragment, true);
                    this.f3045t.mo3369q(fragment);
                    break;
                case 8:
                    this.f3045t.mo3344X0(null);
                    break;
                case 9:
                    this.f3045t.mo3344X0(fragment);
                    break;
                case 10:
                    this.f3045t.mo3342W0(fragment, c0569a.f3202g);
                    break;
            }
            if (!this.f3194r && c0569a.f3196a != 3 && fragment != null) {
                this.f3045t.mo3385z0(fragment);
            }
        }
        if (this.f3194r || !z) {
            return;
        }
        AbstractC0546j abstractC0546j = this.f3045t;
        abstractC0546j.mo3311A0(abstractC0546j.f3112o, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: B */
    public Fragment mo3224B(ArrayList<Fragment> arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i = 0;
        while (i < this.f3179c.size()) {
            AbstractC0568r.C0569a c0569a = this.f3179c.get(i);
            int i2 = c0569a.f3196a;
            if (i2 != 1) {
                if (i2 == 2) {
                    Fragment fragment3 = c0569a.f3197b;
                    int i3 = fragment3.mContainerId;
                    boolean z = false;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        Fragment fragment4 = arrayList.get(size);
                        if (fragment4.mContainerId == i3) {
                            if (fragment4 == fragment3) {
                                z = true;
                            } else {
                                if (fragment4 == fragment2) {
                                    this.f3179c.add(i, new AbstractC0568r.C0569a(9, fragment4));
                                    i++;
                                    fragment2 = null;
                                }
                                AbstractC0568r.C0569a c0569a2 = new AbstractC0568r.C0569a(3, fragment4);
                                c0569a2.f3198c = c0569a.f3198c;
                                c0569a2.f3200e = c0569a.f3200e;
                                c0569a2.f3199d = c0569a.f3199d;
                                c0569a2.f3201f = c0569a.f3201f;
                                this.f3179c.add(i, c0569a2);
                                arrayList.remove(fragment4);
                                i++;
                            }
                        }
                    }
                    if (z) {
                        this.f3179c.remove(i);
                        i--;
                    } else {
                        c0569a.f3196a = 1;
                        arrayList.add(fragment3);
                    }
                } else if (i2 == 3 || i2 == 6) {
                    arrayList.remove(c0569a.f3197b);
                    Fragment fragment5 = c0569a.f3197b;
                    if (fragment5 == fragment2) {
                        this.f3179c.add(i, new AbstractC0568r.C0569a(9, fragment5));
                        i++;
                        fragment2 = null;
                    }
                } else if (i2 != 7) {
                    if (i2 == 8) {
                        this.f3179c.add(i, new AbstractC0568r.C0569a(9, fragment2));
                        i++;
                        fragment2 = c0569a.f3197b;
                    }
                }
                i++;
            }
            arrayList.add(c0569a.f3197b);
            i++;
        }
        return fragment2;
    }

    /* renamed from: C */
    public String mo3225C() {
        return this.f3187k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: D */
    public boolean mo3226D(int i) {
        int size = this.f3179c.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment fragment = this.f3179c.get(i2).f3197b;
            int i3 = fragment != null ? fragment.mContainerId : 0;
            if (i3 != 0 && i3 == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: E */
    public boolean mo3227E(ArrayList<C0529a> arrayList, int i, int i2) {
        if (i2 == i) {
            return false;
        }
        int size = this.f3179c.size();
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            Fragment fragment = this.f3179c.get(i4).f3197b;
            int i5 = fragment != null ? fragment.mContainerId : 0;
            if (i5 != 0 && i5 != i3) {
                for (int i6 = i; i6 < i2; i6++) {
                    C0529a c0529a = arrayList.get(i6);
                    int size2 = c0529a.f3179c.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        Fragment fragment2 = c0529a.f3179c.get(i7).f3197b;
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
    /* renamed from: G */
    public boolean mo3228G() {
        for (int i = 0; i < this.f3179c.size(); i++) {
            if (m2841F(this.f3179c.get(i))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: H */
    public void mo3229H() {
        if (this.f3195s != null) {
            for (int i = 0; i < this.f3195s.size(); i++) {
                this.f3195s.get(i).run();
            }
            this.f3195s = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: I */
    public void mo3230I(Fragment.AbstractC0520f abstractC0520f) {
        for (int i = 0; i < this.f3179c.size(); i++) {
            AbstractC0568r.C0569a c0569a = this.f3179c.get(i);
            if (m2841F(c0569a)) {
                c0569a.f3197b.m33001x490a11e0(abstractC0520f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: J */
    public Fragment mo3231J(ArrayList<Fragment> arrayList, Fragment fragment) {
        for (int size = this.f3179c.size() - 1; size >= 0; size--) {
            AbstractC0568r.C0569a c0569a = this.f3179c.get(size);
            int i = c0569a.f3196a;
            if (i != 1) {
                if (i != 3) {
                    switch (i) {
                        case 8:
                            fragment = null;
                            break;
                        case 9:
                            fragment = c0569a.f3197b;
                            break;
                        case 10:
                            c0569a.f3203h = c0569a.f3202g;
                            break;
                    }
                }
                arrayList.add(c0569a.f3197b);
            }
            arrayList.remove(c0569a.f3197b);
        }
        return fragment;
    }

    @Override // androidx.fragment.app.AbstractC0546j.AbstractC0554h
    /* renamed from: a */
    public boolean mo3232a(ArrayList<C0529a> arrayList, ArrayList<Boolean> arrayList2) {
        if (AbstractC0546j.m2962r0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (this.f3185i) {
            this.f3045t.mo3348b(this);
            return true;
        }
        return true;
    }

    @Override // androidx.fragment.app.AbstractC0568r
    /* renamed from: h */
    public int mo3233h() {
        return mo3245w(false);
    }

    @Override // androidx.fragment.app.AbstractC0568r
    /* renamed from: i */
    public int mo3234i() {
        return mo3245w(true);
    }

    @Override // androidx.fragment.app.AbstractC0568r
    /* renamed from: j */
    public void mo3235j() {
        mo3475m();
        this.f3045t.mo3335R(this, false);
    }

    @Override // androidx.fragment.app.AbstractC0568r
    /* renamed from: k */
    public void mo3236k() {
        mo3475m();
        this.f3045t.mo3335R(this, true);
    }

    @Override // androidx.fragment.app.AbstractC0568r
    /* renamed from: l */
    public AbstractC0568r mo3237l(Fragment fragment) {
        AbstractC0546j abstractC0546j = fragment.mFragmentManager;
        if (abstractC0546j == null || abstractC0546j == this.f3045t) {
            return super.mo3237l(fragment);
        }
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.fragment.app.AbstractC0568r
    /* renamed from: n */
    public void mo3238n(int i, Fragment fragment, String str, int i2) {
        super.mo3238n(i, fragment, str, i2);
        fragment.mFragmentManager = this.f3045t;
    }

    @Override // androidx.fragment.app.AbstractC0568r
    /* renamed from: o */
    public AbstractC0568r mo3239o(Fragment fragment) {
        AbstractC0546j abstractC0546j = fragment.mFragmentManager;
        if (abstractC0546j == null || abstractC0546j == this.f3045t) {
            return super.mo3239o(fragment);
        }
        throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.AbstractC0568r
    /* renamed from: p */
    public AbstractC0568r mo3240p(Fragment fragment) {
        AbstractC0546j abstractC0546j = fragment.mFragmentManager;
        if (abstractC0546j == null || abstractC0546j == this.f3045t) {
            return super.mo3240p(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.AbstractC0568r
    /* renamed from: s */
    public AbstractC0568r mo3241s(Fragment fragment, AbstractC0605e.EnumC0607b enumC0607b) {
        if (fragment.mFragmentManager != this.f3045t) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + this.f3045t);
        }
        AbstractC0605e.EnumC0607b enumC0607b2 = AbstractC0605e.EnumC0607b.CREATED;
        if (enumC0607b.isAtLeast(enumC0607b2)) {
            return super.mo3241s(fragment, enumC0607b);
        }
        throw new IllegalArgumentException("Cannot set maximum Lifecycle below " + enumC0607b2);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f3047v >= 0) {
            sb.append(" #");
            sb.append(this.f3047v);
        }
        if (this.f3187k != null) {
            sb.append(" ");
            sb.append(this.f3187k);
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // androidx.fragment.app.AbstractC0568r
    /* renamed from: u */
    public AbstractC0568r mo3243u(Fragment fragment) {
        AbstractC0546j abstractC0546j = fragment.mFragmentManager;
        if (abstractC0546j == null || abstractC0546j == this.f3045t) {
            return super.mo3243u(fragment);
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: v */
    public void mo3244v(int i) {
        AbstractC0568r.C0569a c0569a;
        if (!this.f3185i) {
            return;
        }
        if (AbstractC0546j.m2962r0(2)) {
            Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
        }
        int size = this.f3179c.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment fragment = this.f3179c.get(i2).f3197b;
            if (fragment != null) {
                fragment.mBackStackNesting += i;
                if (AbstractC0546j.m2962r0(2)) {
                    Log.v("FragmentManager", "Bump nesting of " + c0569a.f3197b + " to " + c0569a.f3197b.mBackStackNesting);
                }
            }
        }
    }

    /* renamed from: w */
    int mo3245w(boolean z) {
        if (!this.f3046u) {
            if (AbstractC0546j.m2962r0(2)) {
                Log.v("FragmentManager", "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new C1057b("FragmentManager"));
                mo3246x("  ", printWriter);
                printWriter.close();
            }
            this.f3046u = true;
            this.f3047v = this.f3185i ? this.f3045t.mo3354f() : -1;
            this.f3045t.mo3331O(this, z);
            return this.f3047v;
        }
        throw new IllegalStateException("commit already called");
    }

    /* renamed from: x */
    public void mo3246x(String str, PrintWriter printWriter) {
        mo3247y(str, printWriter, true);
    }

    /* renamed from: y */
    public void mo3247y(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f3187k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f3047v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f3046u);
            if (this.f3184h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f3184h));
            }
            if (this.f3180d != 0 || this.f3181e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f3180d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f3181e));
            }
            if (this.f3182f != 0 || this.f3183g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f3182f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f3183g));
            }
            if (this.f3188l != 0 || this.f3189m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f3188l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f3189m);
            }
            if (this.f3190n != 0 || this.f3191o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f3190n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f3191o);
            }
        }
        if (!this.f3179c.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = this.f3179c.size();
            for (int i = 0; i < size; i++) {
                AbstractC0568r.C0569a c0569a = this.f3179c.get(i);
                switch (c0569a.f3196a) {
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
                        str2 = "cmd=" + c0569a.f3196a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(c0569a.f3197b);
                if (z) {
                    if (c0569a.f3198c != 0 || c0569a.f3199d != 0) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(c0569a.f3198c));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(c0569a.f3199d));
                    }
                    if (c0569a.f3200e != 0 || c0569a.f3201f != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(c0569a.f3200e));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(c0569a.f3201f));
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: z */
    public void mo3248z() {
        int size = this.f3179c.size();
        for (int i = 0; i < size; i++) {
            AbstractC0568r.C0569a c0569a = this.f3179c.get(i);
            Fragment fragment = c0569a.f3197b;
            if (fragment != null) {
                fragment.setNextTransition(this.f3184h);
            }
            switch (c0569a.f3196a) {
                case 1:
                    fragment.setNextAnim(c0569a.f3198c);
                    this.f3045t.mo3340V0(fragment, false);
                    this.f3045t.mo3351d(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + c0569a.f3196a);
                case 3:
                    fragment.setNextAnim(c0569a.f3199d);
                    this.f3045t.mo3330M0(fragment);
                    break;
                case 4:
                    fragment.setNextAnim(c0569a.f3199d);
                    this.f3045t.mo3368p0(fragment);
                    break;
                case 5:
                    fragment.setNextAnim(c0569a.f3198c);
                    this.f3045t.mo3340V0(fragment, false);
                    this.f3045t.mo3347Z0(fragment);
                    break;
                case 6:
                    fragment.setNextAnim(c0569a.f3199d);
                    this.f3045t.mo3369q(fragment);
                    break;
                case 7:
                    fragment.setNextAnim(c0569a.f3198c);
                    this.f3045t.mo3340V0(fragment, false);
                    this.f3045t.mo3357h(fragment);
                    break;
                case 8:
                    this.f3045t.mo3344X0(fragment);
                    break;
                case 9:
                    this.f3045t.mo3344X0(null);
                    break;
                case 10:
                    this.f3045t.mo3342W0(fragment, c0569a.f3203h);
                    break;
            }
            if (!this.f3194r && c0569a.f3196a != 1 && fragment != null) {
                this.f3045t.mo3385z0(fragment);
            }
        }
        if (!this.f3194r) {
            AbstractC0546j abstractC0546j = this.f3045t;
            abstractC0546j.mo3311A0(abstractC0546j.f3112o, true);
        }
    }
}
