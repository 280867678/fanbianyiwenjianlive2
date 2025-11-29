package androidx.fragment.app;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.p032h.LogWriter;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentManagerImpl;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import com.alipay.sdk.util.C1705g;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.fragment.app.a */
/* loaded from: classes.dex */
public final class BackStackRecord extends FragmentTransaction implements FragmentManager.AbstractC0711a, FragmentManagerImpl.AbstractC0725e {

    /* renamed from: a */
    static final String f6456a = "FragmentManager";

    /* renamed from: b */
    final FragmentManagerImpl f6457b;

    /* renamed from: c */
    boolean f6458c;

    /* renamed from: d */
    int f6459d = -1;

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f6459d >= 0) {
            sb.append(" #");
            sb.append(this.f6459d);
        }
        if (this.f6614y != null) {
            sb.append(" ");
            sb.append(this.f6614y);
        }
        sb.append(C1705g.f11538d);
        return sb.toString();
    }

    /* renamed from: a */
    public void m37777a(String str, PrintWriter printWriter) {
        m37776a(str, printWriter, true);
    }

    /* renamed from: a */
    public void m37776a(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f6614y);
            printWriter.print(" mIndex=");
            printWriter.print(this.f6459d);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f6458c);
            if (this.f6610u != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f6610u));
                printWriter.print(" mTransitionStyle=#");
                printWriter.println(Integer.toHexString(this.f6611v));
            }
            if (!(this.f6606q == 0 && this.f6607r == 0)) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f6606q));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f6607r));
            }
            if (!(this.f6608s == 0 && this.f6609t == 0)) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f6608s));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f6609t));
            }
            if (!(this.f6615z == 0 && this.f6598A == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f6615z));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f6598A);
            }
            if (!(this.f6599B == 0 && this.f6600C == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f6599B));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f6600C);
            }
        }
        if (!this.f6605p.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = this.f6605p.size();
            for (int i = 0; i < size; i++) {
                FragmentTransaction.C0729a aVar = this.f6605p.get(i);
                switch (aVar.f6616a) {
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
                        str2 = "cmd=" + aVar.f6616a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(aVar.f6617b);
                if (z) {
                    if (!(aVar.f6618c == 0 && aVar.f6619d == 0)) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.f6618c));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.f6619d));
                    }
                    if (aVar.f6620e != 0 || aVar.f6621f != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.f6620e));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.f6621f));
                    }
                }
            }
        }
    }

    public BackStackRecord(FragmentManagerImpl hVar) {
        this.f6457b = hVar;
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC0711a
    /* renamed from: a */
    public int mo37698a() {
        return this.f6459d;
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC0711a
    /* renamed from: b */
    public int mo37697b() {
        return this.f6615z;
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC0711a
    /* renamed from: c */
    public int mo37696c() {
        return this.f6599B;
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC0711a
    @Nullable
    /* renamed from: d */
    public CharSequence mo37695d() {
        if (this.f6615z != 0) {
            return this.f6457b.f6510t.m37703i().getText(this.f6615z);
        }
        return this.f6598A;
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC0711a
    @Nullable
    /* renamed from: e */
    public CharSequence mo37694e() {
        if (this.f6599B != 0) {
            return this.f6457b.f6510t.m37703i().getText(this.f6599B);
        }
        return this.f6600C;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.fragment.app.FragmentTransaction
    /* renamed from: a */
    public void mo37527a(int i, Fragment fragment, @Nullable String str, int i2) {
        super.mo37527a(i, fragment, str, i2);
        fragment.mFragmentManager = this.f6457b;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    @NonNull
    /* renamed from: a */
    public FragmentTransaction mo37525a(@NonNull Fragment fragment) {
        if (fragment.mFragmentManager == null || fragment.mFragmentManager == this.f6457b) {
            return super.mo37525a(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.FragmentTransaction
    @NonNull
    /* renamed from: b */
    public FragmentTransaction mo37516b(@NonNull Fragment fragment) {
        if (fragment.mFragmentManager == null || fragment.mFragmentManager == this.f6457b) {
            return super.mo37516b(fragment);
        }
        throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.FragmentTransaction
    @NonNull
    /* renamed from: c */
    public FragmentTransaction mo37513c(@NonNull Fragment fragment) {
        if (fragment.mFragmentManager == null || fragment.mFragmentManager == this.f6457b) {
            return super.mo37513c(fragment);
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.FragmentTransaction
    @NonNull
    /* renamed from: d */
    public FragmentTransaction mo37510d(@NonNull Fragment fragment) {
        if (fragment.mFragmentManager == null || fragment.mFragmentManager == this.f6457b) {
            return super.mo37510d(fragment);
        }
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.FragmentTransaction
    @NonNull
    /* renamed from: e */
    public FragmentTransaction mo37507e(@Nullable Fragment fragment) {
        if (fragment == null || fragment.mFragmentManager == null || fragment.mFragmentManager == this.f6457b) {
            return super.mo37507e(fragment);
        }
        throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.FragmentTransaction
    @NonNull
    /* renamed from: a */
    public FragmentTransaction mo37524a(@NonNull Fragment fragment, @NonNull Lifecycle.State state) {
        if (fragment.mFragmentManager != this.f6457b) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + this.f6457b);
        } else if (state.isAtLeast(Lifecycle.State.CREATED)) {
            return super.mo37524a(fragment, state);
        } else {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle below " + Lifecycle.State.CREATED);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37779a(int i) {
        if (this.f6612w) {
            if (FragmentManagerImpl.f6480c) {
                Log.v(f6456a, "Bump nesting in " + this + " by " + i);
            }
            int size = this.f6605p.size();
            for (int i2 = 0; i2 < size; i2++) {
                FragmentTransaction.C0729a aVar = this.f6605p.get(i2);
                if (aVar.f6617b != null) {
                    aVar.f6617b.mBackStackNesting += i;
                    if (FragmentManagerImpl.f6480c) {
                        Log.v(f6456a, "Bump nesting of " + aVar.f6617b + " to " + aVar.f6617b.mBackStackNesting);
                    }
                }
            }
        }
    }

    /* renamed from: f */
    public void m37768f() {
        if (this.f6604G != null) {
            for (int i = 0; i < this.f6604G.size(); i++) {
                this.f6604G.get(i).run();
            }
            this.f6604G = null;
        }
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* renamed from: g */
    public int mo37504g() {
        return m37773a(false);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* renamed from: h */
    public int mo37503h() {
        return m37773a(true);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* renamed from: i */
    public void mo37502i() {
        m37498p();
        this.f6457b.m37624b((FragmentManagerImpl.AbstractC0725e) this, false);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* renamed from: j */
    public void mo37501j() {
        m37498p();
        this.f6457b.m37624b((FragmentManagerImpl.AbstractC0725e) this, true);
    }

    /* renamed from: a */
    int m37773a(boolean z) {
        if (!this.f6458c) {
            if (FragmentManagerImpl.f6480c) {
                Log.v(f6456a, "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new LogWriter(f6456a));
                m37777a("  ", printWriter);
                printWriter.close();
            }
            this.f6458c = true;
            if (this.f6612w) {
                this.f6459d = this.f6457b.m37652a(this);
            } else {
                this.f6459d = -1;
            }
            this.f6457b.m37646a(this, z);
            return this.f6459d;
        }
        throw new IllegalStateException("commit already called");
    }

    @Override // androidx.fragment.app.FragmentManagerImpl.AbstractC0725e
    /* renamed from: a */
    public boolean mo37555a(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
        if (FragmentManagerImpl.f6480c) {
            Log.v(f6456a, "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(false);
        if (!this.f6612w) {
            return true;
        }
        this.f6457b.m37626b(this);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m37772b(int i) {
        int size = this.f6605p.size();
        for (int i2 = 0; i2 < size; i2++) {
            FragmentTransaction.C0729a aVar = this.f6605p.get(i2);
            int i3 = aVar.f6617b != null ? aVar.f6617b.mContainerId : 0;
            if (i3 != 0 && i3 == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m37775a(ArrayList<BackStackRecord> arrayList, int i, int i2) {
        if (i2 == i) {
            return false;
        }
        int size = this.f6605p.size();
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            FragmentTransaction.C0729a aVar = this.f6605p.get(i4);
            int i5 = aVar.f6617b != null ? aVar.f6617b.mContainerId : 0;
            if (!(i5 == 0 || i5 == i3)) {
                for (int i6 = i; i6 < i2; i6++) {
                    BackStackRecord aVar2 = arrayList.get(i6);
                    int size2 = aVar2.f6605p.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        FragmentTransaction.C0729a aVar3 = aVar2.f6605p.get(i7);
                        if ((aVar3.f6617b != null ? aVar3.f6617b.mContainerId : 0) == i5) {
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
    /* renamed from: k */
    public void m37767k() {
        int size = this.f6605p.size();
        for (int i = 0; i < size; i++) {
            FragmentTransaction.C0729a aVar = this.f6605p.get(i);
            Fragment fragment = aVar.f6617b;
            if (fragment != null) {
                fragment.setNextTransition(this.f6610u, this.f6611v);
            }
            int i2 = aVar.f6616a;
            if (i2 != 1) {
                switch (i2) {
                    case 3:
                        fragment.setNextAnim(aVar.f6619d);
                        this.f6457b.m37580n(fragment);
                        break;
                    case 4:
                        fragment.setNextAnim(aVar.f6619d);
                        this.f6457b.m37578o(fragment);
                        break;
                    case 5:
                        fragment.setNextAnim(aVar.f6618c);
                        this.f6457b.m37576p(fragment);
                        break;
                    case 6:
                        fragment.setNextAnim(aVar.f6619d);
                        this.f6457b.m37574q(fragment);
                        break;
                    case 7:
                        fragment.setNextAnim(aVar.f6618c);
                        this.f6457b.m37572r(fragment);
                        break;
                    case 8:
                        this.f6457b.m37566u(fragment);
                        break;
                    case 9:
                        this.f6457b.m37566u(null);
                        break;
                    case 10:
                        this.f6457b.m37654a(fragment, aVar.f6623h);
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown cmd: " + aVar.f6616a);
                }
            } else {
                fragment.setNextAnim(aVar.f6618c);
                this.f6457b.m37653a(fragment, false);
            }
            if (!(this.f6603F || aVar.f6616a == 1 || fragment == null)) {
                this.f6457b.m37586k(fragment);
            }
        }
        if (!this.f6603F) {
            FragmentManagerImpl hVar = this.f6457b;
            hVar.m37671a(hVar.f6509s, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m37769b(boolean z) {
        for (int size = this.f6605p.size() - 1; size >= 0; size--) {
            FragmentTransaction.C0729a aVar = this.f6605p.get(size);
            Fragment fragment = aVar.f6617b;
            if (fragment != null) {
                fragment.setNextTransition(FragmentManagerImpl.m37604e(this.f6610u), this.f6611v);
            }
            int i = aVar.f6616a;
            if (i != 1) {
                switch (i) {
                    case 3:
                        fragment.setNextAnim(aVar.f6620e);
                        this.f6457b.m37653a(fragment, false);
                        break;
                    case 4:
                        fragment.setNextAnim(aVar.f6620e);
                        this.f6457b.m37576p(fragment);
                        break;
                    case 5:
                        fragment.setNextAnim(aVar.f6621f);
                        this.f6457b.m37578o(fragment);
                        break;
                    case 6:
                        fragment.setNextAnim(aVar.f6620e);
                        this.f6457b.m37572r(fragment);
                        break;
                    case 7:
                        fragment.setNextAnim(aVar.f6621f);
                        this.f6457b.m37574q(fragment);
                        break;
                    case 8:
                        this.f6457b.m37566u(null);
                        break;
                    case 9:
                        this.f6457b.m37566u(fragment);
                        break;
                    case 10:
                        this.f6457b.m37654a(fragment, aVar.f6622g);
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown cmd: " + aVar.f6616a);
                }
            } else {
                fragment.setNextAnim(aVar.f6621f);
                this.f6457b.m37580n(fragment);
            }
            if (!(this.f6603F || aVar.f6616a == 3 || fragment == null)) {
                this.f6457b.m37586k(fragment);
            }
        }
        if (!this.f6603F && z) {
            FragmentManagerImpl hVar = this.f6457b;
            hVar.m37671a(hVar.f6509s, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Fragment m37774a(ArrayList<Fragment> arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i = 0;
        while (i < this.f6605p.size()) {
            FragmentTransaction.C0729a aVar = this.f6605p.get(i);
            switch (aVar.f6616a) {
                case 1:
                case 7:
                    arrayList.add(aVar.f6617b);
                    break;
                case 2:
                    Fragment fragment3 = aVar.f6617b;
                    int i2 = fragment3.mContainerId;
                    Fragment fragment4 = fragment2;
                    int i3 = i;
                    boolean z = false;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        Fragment fragment5 = arrayList.get(size);
                        if (fragment5.mContainerId == i2) {
                            if (fragment5 == fragment3) {
                                z = true;
                            } else {
                                if (fragment5 == fragment4) {
                                    this.f6605p.add(i3, new FragmentTransaction.C0729a(9, fragment5));
                                    i3++;
                                    fragment4 = null;
                                }
                                FragmentTransaction.C0729a aVar2 = new FragmentTransaction.C0729a(3, fragment5);
                                aVar2.f6618c = aVar.f6618c;
                                aVar2.f6620e = aVar.f6620e;
                                aVar2.f6619d = aVar.f6619d;
                                aVar2.f6621f = aVar.f6621f;
                                this.f6605p.add(i3, aVar2);
                                arrayList.remove(fragment5);
                                i3++;
                            }
                        }
                    }
                    if (z) {
                        this.f6605p.remove(i3);
                        i = i3 - 1;
                    } else {
                        aVar.f6616a = 1;
                        arrayList.add(fragment3);
                        i = i3;
                    }
                    fragment2 = fragment4;
                    break;
                case 3:
                case 6:
                    arrayList.remove(aVar.f6617b);
                    if (aVar.f6617b == fragment2) {
                        this.f6605p.add(i, new FragmentTransaction.C0729a(9, aVar.f6617b));
                        i++;
                        fragment2 = null;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    this.f6605p.add(i, new FragmentTransaction.C0729a(9, fragment2));
                    i++;
                    fragment2 = aVar.f6617b;
                    break;
            }
            i++;
        }
        return fragment2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Fragment m37770b(ArrayList<Fragment> arrayList, Fragment fragment) {
        for (int size = this.f6605p.size() - 1; size >= 0; size--) {
            FragmentTransaction.C0729a aVar = this.f6605p.get(size);
            int i = aVar.f6616a;
            if (i != 1) {
                if (i != 3) {
                    switch (i) {
                        case 8:
                            fragment = null;
                            break;
                        case 9:
                            fragment = aVar.f6617b;
                            break;
                        case 10:
                            aVar.f6623h = aVar.f6622g;
                            break;
                    }
                }
                arrayList.add(aVar.f6617b);
            }
            arrayList.remove(aVar.f6617b);
        }
        return fragment;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public boolean m37766l() {
        for (int i = 0; i < this.f6605p.size(); i++) {
            if (m37771b(this.f6605p.get(i))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37778a(Fragment.AbstractC0703b bVar) {
        for (int i = 0; i < this.f6605p.size(); i++) {
            FragmentTransaction.C0729a aVar = this.f6605p.get(i);
            if (m37771b(aVar)) {
                aVar.f6617b.setOnStartEnterTransitionListener(bVar);
            }
        }
    }

    /* renamed from: b */
    private static boolean m37771b(FragmentTransaction.C0729a aVar) {
        Fragment fragment = aVar.f6617b;
        return fragment != null && fragment.mAdded && fragment.mView != null && !fragment.mDetached && !fragment.mHidden && fragment.isPostponed();
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC0711a
    @Nullable
    /* renamed from: m */
    public String mo37693m() {
        return this.f6614y;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* renamed from: n */
    public boolean mo37500n() {
        return this.f6605p.isEmpty();
    }
}
