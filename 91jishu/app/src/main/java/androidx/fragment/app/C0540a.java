package androidx.fragment.app;

import android.util.Log;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.AbstractC0579r;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AbstractC0618e;
import java.io.PrintWriter;
import java.util.ArrayList;
import p006b.p028g.p037k.C1075b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.fragment.app.a */
/* loaded from: classes.dex */
public final class C0540a extends AbstractC0579r implements AbstractC0557j.AbstractC0565h {

    /* renamed from: t */
    final AbstractC0557j f3046t;

    /* renamed from: u */
    boolean f3047u;

    /* renamed from: v */
    int f3048v;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0540a(AbstractC0557j abstractC0557j) {
        super(r0, r1 != null ? r1.m24260f().getClassLoader() : null);
        C0552f m24166g0 = abstractC0557j.m24166g0();
        AbstractC0553g<?> abstractC0553g = abstractC0557j.f3114p;
        this.f3048v = -1;
        this.f3046t = abstractC0557j;
    }

    /* renamed from: F */
    private static boolean m24308F(AbstractC0579r.C0580a c0580a) {
        Fragment fragment = c0580a.f3198b;
        return fragment != null && fragment.mAdded && fragment.mView != null && !fragment.mDetached && !fragment.mHidden && fragment.isPostponed();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: A */
    public void m24313A(boolean z) {
        for (int size = this.f3180c.size() - 1; size >= 0; size--) {
            AbstractC0579r.C0580a c0580a = this.f3180c.get(size);
            Fragment fragment = c0580a.f3198b;
            if (fragment != null) {
                fragment.setNextTransition(AbstractC0557j.m24199R0(this.f3185h));
            }
            switch (c0580a.f3197a) {
                case 1:
                    fragment.setNextAnim(c0580a.f3202f);
                    this.f3046t.m24191V0(fragment, true);
                    this.f3046t.m24209M0(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + c0580a.f3197a);
                case 3:
                    fragment.setNextAnim(c0580a.f3201e);
                    this.f3046t.m24173d(fragment);
                    break;
                case 4:
                    fragment.setNextAnim(c0580a.f3201e);
                    this.f3046t.m24183Z0(fragment);
                    break;
                case 5:
                    fragment.setNextAnim(c0580a.f3202f);
                    this.f3046t.m24191V0(fragment, true);
                    this.f3046t.m24148p0(fragment);
                    break;
                case 6:
                    fragment.setNextAnim(c0580a.f3201e);
                    this.f3046t.m24165h(fragment);
                    break;
                case 7:
                    fragment.setNextAnim(c0580a.f3202f);
                    this.f3046t.m24191V0(fragment, true);
                    this.f3046t.m24147q(fragment);
                    break;
                case 8:
                    this.f3046t.m24187X0(null);
                    break;
                case 9:
                    this.f3046t.m24187X0(fragment);
                    break;
                case 10:
                    this.f3046t.m24189W0(fragment, c0580a.f3203g);
                    break;
            }
            if (!this.f3195r && c0580a.f3197a != 3 && fragment != null) {
                this.f3046t.m24128z0(fragment);
            }
        }
        if (this.f3195r || !z) {
            return;
        }
        AbstractC0557j abstractC0557j = this.f3046t;
        abstractC0557j.m24233A0(abstractC0557j.f3113o, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: B */
    public Fragment m24312B(ArrayList<Fragment> arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i = 0;
        while (i < this.f3180c.size()) {
            AbstractC0579r.C0580a c0580a = this.f3180c.get(i);
            int i2 = c0580a.f3197a;
            if (i2 != 1) {
                if (i2 == 2) {
                    Fragment fragment3 = c0580a.f3198b;
                    int i3 = fragment3.mContainerId;
                    boolean z = false;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        Fragment fragment4 = arrayList.get(size);
                        if (fragment4.mContainerId == i3) {
                            if (fragment4 == fragment3) {
                                z = true;
                            } else {
                                if (fragment4 == fragment2) {
                                    this.f3180c.add(i, new AbstractC0579r.C0580a(9, fragment4));
                                    i++;
                                    fragment2 = null;
                                }
                                AbstractC0579r.C0580a c0580a2 = new AbstractC0579r.C0580a(3, fragment4);
                                c0580a2.f3199c = c0580a.f3199c;
                                c0580a2.f3201e = c0580a.f3201e;
                                c0580a2.f3200d = c0580a.f3200d;
                                c0580a2.f3202f = c0580a.f3202f;
                                this.f3180c.add(i, c0580a2);
                                arrayList.remove(fragment4);
                                i++;
                            }
                        }
                    }
                    if (z) {
                        this.f3180c.remove(i);
                        i--;
                    } else {
                        c0580a.f3197a = 1;
                        arrayList.add(fragment3);
                    }
                } else if (i2 == 3 || i2 == 6) {
                    arrayList.remove(c0580a.f3198b);
                    Fragment fragment5 = c0580a.f3198b;
                    if (fragment5 == fragment2) {
                        this.f3180c.add(i, new AbstractC0579r.C0580a(9, fragment5));
                        i++;
                        fragment2 = null;
                    }
                } else if (i2 != 7) {
                    if (i2 == 8) {
                        this.f3180c.add(i, new AbstractC0579r.C0580a(9, fragment2));
                        i++;
                        fragment2 = c0580a.f3198b;
                    }
                }
                i++;
            }
            arrayList.add(c0580a.f3198b);
            i++;
        }
        return fragment2;
    }

    /* renamed from: C */
    public String m24311C() {
        return this.f3188k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: D */
    public boolean m24310D(int i) {
        int size = this.f3180c.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment fragment = this.f3180c.get(i2).f3198b;
            int i3 = fragment != null ? fragment.mContainerId : 0;
            if (i3 != 0 && i3 == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: E */
    public boolean m24309E(ArrayList<C0540a> arrayList, int i, int i2) {
        if (i2 == i) {
            return false;
        }
        int size = this.f3180c.size();
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            Fragment fragment = this.f3180c.get(i4).f3198b;
            int i5 = fragment != null ? fragment.mContainerId : 0;
            if (i5 != 0 && i5 != i3) {
                for (int i6 = i; i6 < i2; i6++) {
                    C0540a c0540a = arrayList.get(i6);
                    int size2 = c0540a.f3180c.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        Fragment fragment2 = c0540a.f3180c.get(i7).f3198b;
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
    public boolean m24307G() {
        for (int i = 0; i < this.f3180c.size(); i++) {
            if (m24308F(this.f3180c.get(i))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: H */
    public void m24306H() {
        if (this.f3196s != null) {
            for (int i = 0; i < this.f3196s.size(); i++) {
                this.f3196s.get(i).run();
            }
            this.f3196s = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: I */
    public void m24305I(Fragment.AbstractC0531f abstractC0531f) {
        for (int i = 0; i < this.f3180c.size(); i++) {
            AbstractC0579r.C0580a c0580a = this.f3180c.get(i);
            if (m24308F(c0580a)) {
                c0580a.f3198b.m24346x490a11e0(abstractC0531f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: J */
    public Fragment m24304J(ArrayList<Fragment> arrayList, Fragment fragment) {
        for (int size = this.f3180c.size() - 1; size >= 0; size--) {
            AbstractC0579r.C0580a c0580a = this.f3180c.get(size);
            int i = c0580a.f3197a;
            if (i != 1) {
                if (i != 3) {
                    switch (i) {
                        case 8:
                            fragment = null;
                            break;
                        case 9:
                            fragment = c0580a.f3198b;
                            break;
                        case 10:
                            c0580a.f3204h = c0580a.f3203g;
                            break;
                    }
                }
                arrayList.add(c0580a.f3198b);
            }
            arrayList.remove(c0580a.f3198b);
        }
        return fragment;
    }

    @Override // androidx.fragment.app.AbstractC0557j.AbstractC0565h
    /* renamed from: a */
    public boolean mo24124a(ArrayList<C0540a> arrayList, ArrayList<Boolean> arrayList2) {
        if (AbstractC0557j.m24144r0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (this.f3186i) {
            this.f3046t.m24179b(this);
            return true;
        }
        return true;
    }

    @Override // androidx.fragment.app.AbstractC0579r
    /* renamed from: h */
    public int mo24058h() {
        return m24302w(false);
    }

    @Override // androidx.fragment.app.AbstractC0579r
    /* renamed from: i */
    public int mo24057i() {
        return m24302w(true);
    }

    @Override // androidx.fragment.app.AbstractC0579r
    /* renamed from: j */
    public void mo24056j() {
        m24053m();
        this.f3046t.m24200R(this, false);
    }

    @Override // androidx.fragment.app.AbstractC0579r
    /* renamed from: k */
    public void mo24055k() {
        m24053m();
        this.f3046t.m24200R(this, true);
    }

    @Override // androidx.fragment.app.AbstractC0579r
    /* renamed from: l */
    public AbstractC0579r mo24054l(Fragment fragment) {
        AbstractC0557j abstractC0557j = fragment.mFragmentManager;
        if (abstractC0557j == null || abstractC0557j == this.f3046t) {
            return super.mo24054l(fragment);
        }
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.fragment.app.AbstractC0579r
    /* renamed from: n */
    public void mo24052n(int i, Fragment fragment, String str, int i2) {
        super.mo24052n(i, fragment, str, i2);
        fragment.mFragmentManager = this.f3046t;
    }

    @Override // androidx.fragment.app.AbstractC0579r
    /* renamed from: o */
    public AbstractC0579r mo24051o(Fragment fragment) {
        AbstractC0557j abstractC0557j = fragment.mFragmentManager;
        if (abstractC0557j == null || abstractC0557j == this.f3046t) {
            return super.mo24051o(fragment);
        }
        throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.AbstractC0579r
    /* renamed from: p */
    public AbstractC0579r mo24050p(Fragment fragment) {
        AbstractC0557j abstractC0557j = fragment.mFragmentManager;
        if (abstractC0557j == null || abstractC0557j == this.f3046t) {
            return super.mo24050p(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.AbstractC0579r
    /* renamed from: s */
    public AbstractC0579r mo24047s(Fragment fragment, AbstractC0618e.EnumC0620b enumC0620b) {
        if (fragment.mFragmentManager != this.f3046t) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + this.f3046t);
        }
        AbstractC0618e.EnumC0620b enumC0620b2 = AbstractC0618e.EnumC0620b.CREATED;
        if (enumC0620b.isAtLeast(enumC0620b2)) {
            return super.mo24047s(fragment, enumC0620b);
        }
        throw new IllegalArgumentException("Cannot set maximum Lifecycle below " + enumC0620b2);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f3048v >= 0) {
            sb.append(" #");
            sb.append(this.f3048v);
        }
        if (this.f3188k != null) {
            sb.append(" ");
            sb.append(this.f3188k);
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // androidx.fragment.app.AbstractC0579r
    /* renamed from: u */
    public AbstractC0579r mo24045u(Fragment fragment) {
        AbstractC0557j abstractC0557j = fragment.mFragmentManager;
        if (abstractC0557j == null || abstractC0557j == this.f3046t) {
            return super.mo24045u(fragment);
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: v */
    public void m24303v(int i) {
        AbstractC0579r.C0580a c0580a;
        if (!this.f3186i) {
            return;
        }
        if (AbstractC0557j.m24144r0(2)) {
            Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
        }
        int size = this.f3180c.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment fragment = this.f3180c.get(i2).f3198b;
            if (fragment != null) {
                fragment.mBackStackNesting += i;
                if (AbstractC0557j.m24144r0(2)) {
                    Log.v("FragmentManager", "Bump nesting of " + c0580a.f3198b + " to " + c0580a.f3198b.mBackStackNesting);
                }
            }
        }
    }

    /* renamed from: w */
    int m24302w(boolean z) {
        if (!this.f3047u) {
            if (AbstractC0557j.m24144r0(2)) {
                Log.v("FragmentManager", "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new C1075b("FragmentManager"));
                m24301x("  ", printWriter);
                printWriter.close();
            }
            this.f3047u = true;
            this.f3048v = this.f3186i ? this.f3046t.m24169f() : -1;
            this.f3046t.m24206O(this, z);
            return this.f3048v;
        }
        throw new IllegalStateException("commit already called");
    }

    /* renamed from: x */
    public void m24301x(String str, PrintWriter printWriter) {
        m24300y(str, printWriter, true);
    }

    /* renamed from: y */
    public void m24300y(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f3188k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f3048v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f3047u);
            if (this.f3185h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f3185h));
            }
            if (this.f3181d != 0 || this.f3182e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f3181d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f3182e));
            }
            if (this.f3183f != 0 || this.f3184g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f3183f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f3184g));
            }
            if (this.f3189l != 0 || this.f3190m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f3189l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f3190m);
            }
            if (this.f3191n != 0 || this.f3192o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f3191n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f3192o);
            }
        }
        if (!this.f3180c.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = this.f3180c.size();
            for (int i = 0; i < size; i++) {
                AbstractC0579r.C0580a c0580a = this.f3180c.get(i);
                switch (c0580a.f3197a) {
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
                        str2 = "cmd=" + c0580a.f3197a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(c0580a.f3198b);
                if (z) {
                    if (c0580a.f3199c != 0 || c0580a.f3200d != 0) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(c0580a.f3199c));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(c0580a.f3200d));
                    }
                    if (c0580a.f3201e != 0 || c0580a.f3202f != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(c0580a.f3201e));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(c0580a.f3202f));
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: z */
    public void m24299z() {
        int size = this.f3180c.size();
        for (int i = 0; i < size; i++) {
            AbstractC0579r.C0580a c0580a = this.f3180c.get(i);
            Fragment fragment = c0580a.f3198b;
            if (fragment != null) {
                fragment.setNextTransition(this.f3185h);
            }
            switch (c0580a.f3197a) {
                case 1:
                    fragment.setNextAnim(c0580a.f3199c);
                    this.f3046t.m24191V0(fragment, false);
                    this.f3046t.m24173d(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + c0580a.f3197a);
                case 3:
                    fragment.setNextAnim(c0580a.f3200d);
                    this.f3046t.m24209M0(fragment);
                    break;
                case 4:
                    fragment.setNextAnim(c0580a.f3200d);
                    this.f3046t.m24148p0(fragment);
                    break;
                case 5:
                    fragment.setNextAnim(c0580a.f3199c);
                    this.f3046t.m24191V0(fragment, false);
                    this.f3046t.m24183Z0(fragment);
                    break;
                case 6:
                    fragment.setNextAnim(c0580a.f3200d);
                    this.f3046t.m24147q(fragment);
                    break;
                case 7:
                    fragment.setNextAnim(c0580a.f3199c);
                    this.f3046t.m24191V0(fragment, false);
                    this.f3046t.m24165h(fragment);
                    break;
                case 8:
                    this.f3046t.m24187X0(fragment);
                    break;
                case 9:
                    this.f3046t.m24187X0(null);
                    break;
                case 10:
                    this.f3046t.m24189W0(fragment, c0580a.f3204h);
                    break;
            }
            if (!this.f3195r && c0580a.f3197a != 1 && fragment != null) {
                this.f3046t.m24128z0(fragment);
            }
        }
        if (!this.f3195r) {
            AbstractC0557j abstractC0557j = this.f3046t;
            abstractC0557j.m24233A0(abstractC0557j.f3113o, true);
        }
    }
}
