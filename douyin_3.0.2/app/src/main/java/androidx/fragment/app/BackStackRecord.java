package androidx.fragment.app;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.p029h.LogWriter;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentManagerImpl;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import com.alipay.sdk.util.C1493g;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.fragment.app.a */
/* loaded from: classes.dex */
public final class BackStackRecord extends FragmentTransaction implements FragmentManager.AbstractC0576a, FragmentManagerImpl.AbstractC0590e {

    /* renamed from: a */
    static final String f5009a = "FragmentManager";

    /* renamed from: b */
    final FragmentManagerImpl f5010b;

    /* renamed from: c */
    boolean f5011c;

    /* renamed from: d */
    int f5012d = -1;

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f5012d >= 0) {
            sb.append(" #");
            sb.append(this.f5012d);
        }
        if (this.f5167y != null) {
            sb.append(" ");
            sb.append(this.f5167y);
        }
        sb.append(C1493g.f10008d);
        return sb.toString();
    }

    /* renamed from: a */
    public void m34099a(String str, PrintWriter printWriter) {
        m34098a(str, printWriter, true);
    }

    /* renamed from: a */
    public void m34098a(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f5167y);
            printWriter.print(" mIndex=");
            printWriter.print(this.f5012d);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f5011c);
            if (this.f5163u != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f5163u));
                printWriter.print(" mTransitionStyle=#");
                printWriter.println(Integer.toHexString(this.f5164v));
            }
            if (!(this.f5159q == 0 && this.f5160r == 0)) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f5159q));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f5160r));
            }
            if (!(this.f5161s == 0 && this.f5162t == 0)) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f5161s));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f5162t));
            }
            if (!(this.f5168z == 0 && this.f5151A == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f5168z));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f5151A);
            }
            if (!(this.f5152B == 0 && this.f5153C == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f5152B));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f5153C);
            }
        }
        if (!this.f5158p.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = this.f5158p.size();
            for (int i = 0; i < size; i++) {
                FragmentTransaction.C0594a aVar = this.f5158p.get(i);
                switch (aVar.f5169a) {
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
                        str2 = "cmd=" + aVar.f5169a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(aVar.f5170b);
                if (z) {
                    if (!(aVar.f5171c == 0 && aVar.f5172d == 0)) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.f5171c));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.f5172d));
                    }
                    if (aVar.f5173e != 0 || aVar.f5174f != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.f5173e));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.f5174f));
                    }
                }
            }
        }
    }

    public BackStackRecord(FragmentManagerImpl hVar) {
        this.f5010b = hVar;
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC0576a
    /* renamed from: a */
    public int mo34020a() {
        return this.f5012d;
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC0576a
    /* renamed from: b */
    public int mo34019b() {
        return this.f5168z;
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC0576a
    /* renamed from: c */
    public int mo34018c() {
        return this.f5152B;
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC0576a
    @Nullable
    /* renamed from: d */
    public CharSequence mo34017d() {
        if (this.f5168z != 0) {
            return this.f5010b.f5063t.m34025i().getText(this.f5168z);
        }
        return this.f5151A;
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC0576a
    @Nullable
    /* renamed from: e */
    public CharSequence mo34016e() {
        if (this.f5152B != 0) {
            return this.f5010b.f5063t.m34025i().getText(this.f5152B);
        }
        return this.f5153C;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.fragment.app.FragmentTransaction
    /* renamed from: a */
    public void mo33849a(int i, Fragment fragment, @Nullable String str, int i2) {
        super.mo33849a(i, fragment, str, i2);
        fragment.mFragmentManager = this.f5010b;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    @NonNull
    /* renamed from: a */
    public FragmentTransaction mo33847a(@NonNull Fragment fragment) {
        if (fragment.mFragmentManager == null || fragment.mFragmentManager == this.f5010b) {
            return super.mo33847a(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.FragmentTransaction
    @NonNull
    /* renamed from: b */
    public FragmentTransaction mo33838b(@NonNull Fragment fragment) {
        if (fragment.mFragmentManager == null || fragment.mFragmentManager == this.f5010b) {
            return super.mo33838b(fragment);
        }
        throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.FragmentTransaction
    @NonNull
    /* renamed from: c */
    public FragmentTransaction mo33835c(@NonNull Fragment fragment) {
        if (fragment.mFragmentManager == null || fragment.mFragmentManager == this.f5010b) {
            return super.mo33835c(fragment);
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.FragmentTransaction
    @NonNull
    /* renamed from: d */
    public FragmentTransaction mo33832d(@NonNull Fragment fragment) {
        if (fragment.mFragmentManager == null || fragment.mFragmentManager == this.f5010b) {
            return super.mo33832d(fragment);
        }
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.FragmentTransaction
    @NonNull
    /* renamed from: e */
    public FragmentTransaction mo33829e(@Nullable Fragment fragment) {
        if (fragment == null || fragment.mFragmentManager == null || fragment.mFragmentManager == this.f5010b) {
            return super.mo33829e(fragment);
        }
        throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.FragmentTransaction
    @NonNull
    /* renamed from: a */
    public FragmentTransaction mo33846a(@NonNull Fragment fragment, @NonNull Lifecycle.State state) {
        if (fragment.mFragmentManager != this.f5010b) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + this.f5010b);
        } else if (state.isAtLeast(Lifecycle.State.CREATED)) {
            return super.mo33846a(fragment, state);
        } else {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle below " + Lifecycle.State.CREATED);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m34101a(int i) {
        if (this.f5165w) {
            if (FragmentManagerImpl.f5033c) {
                Log.v(f5009a, "Bump nesting in " + this + " by " + i);
            }
            int size = this.f5158p.size();
            for (int i2 = 0; i2 < size; i2++) {
                FragmentTransaction.C0594a aVar = this.f5158p.get(i2);
                if (aVar.f5170b != null) {
                    aVar.f5170b.mBackStackNesting += i;
                    if (FragmentManagerImpl.f5033c) {
                        Log.v(f5009a, "Bump nesting of " + aVar.f5170b + " to " + aVar.f5170b.mBackStackNesting);
                    }
                }
            }
        }
    }

    /* renamed from: f */
    public void m34090f() {
        if (this.f5157G != null) {
            for (int i = 0; i < this.f5157G.size(); i++) {
                this.f5157G.get(i).run();
            }
            this.f5157G = null;
        }
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* renamed from: g */
    public int mo33826g() {
        return m34095a(false);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* renamed from: h */
    public int mo33825h() {
        return m34095a(true);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* renamed from: i */
    public void mo33824i() {
        m33820p();
        this.f5010b.m33946b((FragmentManagerImpl.AbstractC0590e) this, false);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* renamed from: j */
    public void mo33823j() {
        m33820p();
        this.f5010b.m33946b((FragmentManagerImpl.AbstractC0590e) this, true);
    }

    /* renamed from: a */
    int m34095a(boolean z) {
        if (!this.f5011c) {
            if (FragmentManagerImpl.f5033c) {
                Log.v(f5009a, "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new LogWriter(f5009a));
                m34099a("  ", printWriter);
                printWriter.close();
            }
            this.f5011c = true;
            if (this.f5165w) {
                this.f5012d = this.f5010b.m33974a(this);
            } else {
                this.f5012d = -1;
            }
            this.f5010b.m33968a(this, z);
            return this.f5012d;
        }
        throw new IllegalStateException("commit already called");
    }

    @Override // androidx.fragment.app.FragmentManagerImpl.AbstractC0590e
    /* renamed from: a */
    public boolean mo33877a(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
        if (FragmentManagerImpl.f5033c) {
            Log.v(f5009a, "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(false);
        if (!this.f5165w) {
            return true;
        }
        this.f5010b.m33948b(this);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m34094b(int i) {
        int size = this.f5158p.size();
        for (int i2 = 0; i2 < size; i2++) {
            FragmentTransaction.C0594a aVar = this.f5158p.get(i2);
            int i3 = aVar.f5170b != null ? aVar.f5170b.mContainerId : 0;
            if (i3 != 0 && i3 == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m34097a(ArrayList<BackStackRecord> arrayList, int i, int i2) {
        if (i2 == i) {
            return false;
        }
        int size = this.f5158p.size();
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            FragmentTransaction.C0594a aVar = this.f5158p.get(i4);
            int i5 = aVar.f5170b != null ? aVar.f5170b.mContainerId : 0;
            if (!(i5 == 0 || i5 == i3)) {
                for (int i6 = i; i6 < i2; i6++) {
                    BackStackRecord aVar2 = arrayList.get(i6);
                    int size2 = aVar2.f5158p.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        FragmentTransaction.C0594a aVar3 = aVar2.f5158p.get(i7);
                        if ((aVar3.f5170b != null ? aVar3.f5170b.mContainerId : 0) == i5) {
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
    public void m34089k() {
        int size = this.f5158p.size();
        for (int i = 0; i < size; i++) {
            FragmentTransaction.C0594a aVar = this.f5158p.get(i);
            Fragment fragment = aVar.f5170b;
            if (fragment != null) {
                fragment.setNextTransition(this.f5163u, this.f5164v);
            }
            int i2 = aVar.f5169a;
            if (i2 != 1) {
                switch (i2) {
                    case 3:
                        fragment.setNextAnim(aVar.f5172d);
                        this.f5010b.m33902n(fragment);
                        break;
                    case 4:
                        fragment.setNextAnim(aVar.f5172d);
                        this.f5010b.m33900o(fragment);
                        break;
                    case 5:
                        fragment.setNextAnim(aVar.f5171c);
                        this.f5010b.m33898p(fragment);
                        break;
                    case 6:
                        fragment.setNextAnim(aVar.f5172d);
                        this.f5010b.m33896q(fragment);
                        break;
                    case 7:
                        fragment.setNextAnim(aVar.f5171c);
                        this.f5010b.m33894r(fragment);
                        break;
                    case 8:
                        this.f5010b.m33888u(fragment);
                        break;
                    case 9:
                        this.f5010b.m33888u(null);
                        break;
                    case 10:
                        this.f5010b.m33976a(fragment, aVar.f5176h);
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown cmd: " + aVar.f5169a);
                }
            } else {
                fragment.setNextAnim(aVar.f5171c);
                this.f5010b.m33975a(fragment, false);
            }
            if (!(this.f5156F || aVar.f5169a == 1 || fragment == null)) {
                this.f5010b.m33908k(fragment);
            }
        }
        if (!this.f5156F) {
            FragmentManagerImpl hVar = this.f5010b;
            hVar.m33993a(hVar.f5062s, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m34091b(boolean z) {
        for (int size = this.f5158p.size() - 1; size >= 0; size--) {
            FragmentTransaction.C0594a aVar = this.f5158p.get(size);
            Fragment fragment = aVar.f5170b;
            if (fragment != null) {
                fragment.setNextTransition(FragmentManagerImpl.m33926e(this.f5163u), this.f5164v);
            }
            int i = aVar.f5169a;
            if (i != 1) {
                switch (i) {
                    case 3:
                        fragment.setNextAnim(aVar.f5173e);
                        this.f5010b.m33975a(fragment, false);
                        break;
                    case 4:
                        fragment.setNextAnim(aVar.f5173e);
                        this.f5010b.m33898p(fragment);
                        break;
                    case 5:
                        fragment.setNextAnim(aVar.f5174f);
                        this.f5010b.m33900o(fragment);
                        break;
                    case 6:
                        fragment.setNextAnim(aVar.f5173e);
                        this.f5010b.m33894r(fragment);
                        break;
                    case 7:
                        fragment.setNextAnim(aVar.f5174f);
                        this.f5010b.m33896q(fragment);
                        break;
                    case 8:
                        this.f5010b.m33888u(null);
                        break;
                    case 9:
                        this.f5010b.m33888u(fragment);
                        break;
                    case 10:
                        this.f5010b.m33976a(fragment, aVar.f5175g);
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown cmd: " + aVar.f5169a);
                }
            } else {
                fragment.setNextAnim(aVar.f5174f);
                this.f5010b.m33902n(fragment);
            }
            if (!(this.f5156F || aVar.f5169a == 3 || fragment == null)) {
                this.f5010b.m33908k(fragment);
            }
        }
        if (!this.f5156F && z) {
            FragmentManagerImpl hVar = this.f5010b;
            hVar.m33993a(hVar.f5062s, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Fragment m34096a(ArrayList<Fragment> arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i = 0;
        while (i < this.f5158p.size()) {
            FragmentTransaction.C0594a aVar = this.f5158p.get(i);
            switch (aVar.f5169a) {
                case 1:
                case 7:
                    arrayList.add(aVar.f5170b);
                    break;
                case 2:
                    Fragment fragment3 = aVar.f5170b;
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
                                    this.f5158p.add(i3, new FragmentTransaction.C0594a(9, fragment5));
                                    i3++;
                                    fragment4 = null;
                                }
                                FragmentTransaction.C0594a aVar2 = new FragmentTransaction.C0594a(3, fragment5);
                                aVar2.f5171c = aVar.f5171c;
                                aVar2.f5173e = aVar.f5173e;
                                aVar2.f5172d = aVar.f5172d;
                                aVar2.f5174f = aVar.f5174f;
                                this.f5158p.add(i3, aVar2);
                                arrayList.remove(fragment5);
                                i3++;
                            }
                        }
                    }
                    if (z) {
                        this.f5158p.remove(i3);
                        i = i3 - 1;
                    } else {
                        aVar.f5169a = 1;
                        arrayList.add(fragment3);
                        i = i3;
                    }
                    fragment2 = fragment4;
                    break;
                case 3:
                case 6:
                    arrayList.remove(aVar.f5170b);
                    if (aVar.f5170b == fragment2) {
                        this.f5158p.add(i, new FragmentTransaction.C0594a(9, aVar.f5170b));
                        i++;
                        fragment2 = null;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    this.f5158p.add(i, new FragmentTransaction.C0594a(9, fragment2));
                    i++;
                    fragment2 = aVar.f5170b;
                    break;
            }
            i++;
        }
        return fragment2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Fragment m34092b(ArrayList<Fragment> arrayList, Fragment fragment) {
        for (int size = this.f5158p.size() - 1; size >= 0; size--) {
            FragmentTransaction.C0594a aVar = this.f5158p.get(size);
            int i = aVar.f5169a;
            if (i != 1) {
                if (i != 3) {
                    switch (i) {
                        case 8:
                            fragment = null;
                            break;
                        case 9:
                            fragment = aVar.f5170b;
                            break;
                        case 10:
                            aVar.f5176h = aVar.f5175g;
                            break;
                    }
                }
                arrayList.add(aVar.f5170b);
            }
            arrayList.remove(aVar.f5170b);
        }
        return fragment;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public boolean m34088l() {
        for (int i = 0; i < this.f5158p.size(); i++) {
            if (m34093b(this.f5158p.get(i))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m34100a(Fragment.AbstractC0568b bVar) {
        for (int i = 0; i < this.f5158p.size(); i++) {
            FragmentTransaction.C0594a aVar = this.f5158p.get(i);
            if (m34093b(aVar)) {
                aVar.f5170b.setOnStartEnterTransitionListener(bVar);
            }
        }
    }

    /* renamed from: b */
    private static boolean m34093b(FragmentTransaction.C0594a aVar) {
        Fragment fragment = aVar.f5170b;
        return fragment != null && fragment.mAdded && fragment.mView != null && !fragment.mDetached && !fragment.mHidden && fragment.isPostponed();
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC0576a
    @Nullable
    /* renamed from: m */
    public String mo34015m() {
        return this.f5167y;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* renamed from: n */
    public boolean mo33822n() {
        return this.f5158p.isEmpty();
    }
}
