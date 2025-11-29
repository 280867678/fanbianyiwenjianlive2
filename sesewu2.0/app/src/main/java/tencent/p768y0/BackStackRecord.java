package tencent.p768y0;

import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import com.umeng.analytics.pro.CoreProtocolImpl;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import tencent.p052b1.Lifecycle;
import tencent.p583s1.outline;
import tencent.p768y0.Fragment;
import tencent.p768y0.FragmentManager;
import tencent.p768y0.FragmentTransaction;

/* renamed from: tencent.y0.a */
/* loaded from: classes.dex */
public final class BackStackRecord extends FragmentTransaction implements FragmentManager.AbstractC6865m {

    /* renamed from: p */
    public final FragmentManager f25810p;

    /* renamed from: q */
    public boolean f25811q;

    /* renamed from: r */
    public int f25812r;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public BackStackRecord(tencent.p768y0.FragmentManager r3) {
        /*
            r2 = this;
            tencent.y0.x r0 = r3.m1080L()
            tencent.y0.y<?> r1 = r3.f25858q
            if (r1 == 0) goto Lf
            android.content.Context r1 = r1.f26165b
            java.lang.ClassLoader r1 = r1.getClassLoader()
            goto L10
        Lf:
            r1 = 0
        L10:
            r2.<init>(r0, r1)
            r0 = -1
            r2.f25812r = r0
            r2.f25810p = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p768y0.BackStackRecord.<init>(tencent.y0.b0):void");
    }

    @Override // tencent.p768y0.FragmentManager.AbstractC6865m
    /* renamed from: a */
    public boolean mo1021a(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
        if (FragmentManager.m1076P(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f25949g) {
            return true;
        }
        FragmentManager b0Var = this.f25810p;
        if (b0Var.f25845d == null) {
            b0Var.f25845d = new ArrayList<>();
        }
        b0Var.f25845d.add(this);
        return true;
    }

    @Override // tencent.p768y0.FragmentTransaction
    /* renamed from: c */
    public int mo977c() {
        return m1114f(false);
    }

    @Override // tencent.p768y0.FragmentTransaction
    /* renamed from: d */
    public void mo976d() {
        if (!this.f25949g) {
            this.f25810p.m1088D(this, false);
            return;
        }
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    /* renamed from: e */
    public void m1115e(int i) {
        if (this.f25949g) {
            if (FragmentManager.m1076P(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            int size = this.f25943a.size();
            for (int i2 = 0; i2 < size; i2++) {
                FragmentTransaction.C6884a aVar = this.f25943a.get(i2);
                Fragment mVar = aVar.f25959b;
                if (mVar != null) {
                    mVar.f26024q += i;
                    if (FragmentManager.m1076P(2)) {
                        StringBuilder T = outline.m3646T("Bump nesting of ");
                        T.append(aVar.f25959b);
                        T.append(" to ");
                        T.append(aVar.f25959b.f26024q);
                        Log.v("FragmentManager", T.toString());
                    }
                }
            }
        }
    }

    /* renamed from: f */
    public int m1114f(boolean z) {
        if (!this.f25811q) {
            if (FragmentManager.m1076P(2)) {
                Log.v("FragmentManager", "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new LogWriter("FragmentManager"));
                m1112h("  ", printWriter, true);
                printWriter.close();
            }
            this.f25811q = true;
            if (this.f25949g) {
                this.f25812r = this.f25810p.f25850i.getAndIncrement();
            } else {
                this.f25812r = -1;
            }
            this.f25810p.m1091A(this, z);
            return this.f25812r;
        }
        throw new IllegalStateException("commit already called");
    }

    /* renamed from: g */
    public void m1113g(int i, Fragment mVar, String str, int i2) {
        Class<?> cls = mVar.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            StringBuilder T = outline.m3646T("Fragment ");
            T.append(cls.getCanonicalName());
            T.append(" must be a public static class to be  properly recreated from instance state.");
            throw new IllegalStateException(T.toString());
        }
        if (str != null) {
            String str2 = mVar.f26031x;
            if (str2 == null || str.equals(str2)) {
                mVar.f26031x = str;
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("Can't change tag of fragment ");
                sb.append(mVar);
                sb.append(": was ");
                throw new IllegalStateException(outline.m3652N(sb, mVar.f26031x, " now ", str));
            }
        }
        if (i != 0) {
            if (i != -1) {
                int i3 = mVar.f26029v;
                if (i3 == 0 || i3 == i) {
                    mVar.f26029v = i;
                    mVar.f26030w = i;
                } else {
                    throw new IllegalStateException("Can't change container ID of fragment " + mVar + ": was " + mVar.f26029v + " now " + i);
                }
            } else {
                throw new IllegalArgumentException("Can't add fragment " + mVar + " with tag " + str + " to container view with no id");
            }
        }
        m978b(new FragmentTransaction.C6884a(i2, mVar));
        mVar.f26025r = this.f25810p;
    }

    /* renamed from: h */
    public void m1112h(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f25950h);
            printWriter.print(" mIndex=");
            printWriter.print(this.f25812r);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f25811q);
            if (this.f25948f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f25948f));
            }
            if (!(this.f25944b == 0 && this.f25945c == 0)) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f25944b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f25945c));
            }
            if (!(this.f25946d == 0 && this.f25947e == 0)) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f25946d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f25947e));
            }
            if (!(this.f25951i == 0 && this.f25952j == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f25951i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f25952j);
            }
            if (!(this.f25953k == 0 && this.f25954l == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f25953k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f25954l);
            }
        }
        if (!this.f25943a.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = this.f25943a.size();
            for (int i = 0; i < size; i++) {
                FragmentTransaction.C6884a aVar = this.f25943a.get(i);
                switch (aVar.f25958a) {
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
                        StringBuilder T = outline.m3646T("cmd=");
                        T.append(aVar.f25958a);
                        str2 = T.toString();
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(aVar.f25959b);
                if (z) {
                    if (!(aVar.f25960c == 0 && aVar.f25961d == 0)) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.f25960c));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.f25961d));
                    }
                    if (aVar.f25962e != 0 || aVar.f25963f != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.f25962e));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.f25963f));
                    }
                }
            }
        }
    }

    /* renamed from: i */
    public void m1111i() {
        int size = this.f25943a.size();
        for (int i = 0; i < size; i++) {
            FragmentTransaction.C6884a aVar = this.f25943a.get(i);
            Fragment mVar = aVar.f25959b;
            if (mVar != null) {
                mVar.m928V0(false);
                int i2 = this.f25948f;
                if (!(mVar.f25997S == null && i2 == 0)) {
                    mVar.m900x();
                    mVar.f25997S.f26041h = i2;
                }
                ArrayList<String> arrayList = this.f25955m;
                ArrayList<String> arrayList2 = this.f25956n;
                mVar.m900x();
                Fragment.C6893b bVar = mVar.f25997S;
                bVar.f26042i = arrayList;
                bVar.f26043j = arrayList2;
            }
            switch (aVar.f25958a) {
                case 1:
                    mVar.m940P0(aVar.f25960c, aVar.f25961d, aVar.f25962e, aVar.f25963f);
                    this.f25810p.m1056e0(mVar, false);
                    this.f25810p.m1065a(mVar);
                    break;
                case 2:
                default:
                    StringBuilder T = outline.m3646T("Unknown cmd: ");
                    T.append(aVar.f25958a);
                    throw new IllegalArgumentException(T.toString());
                case 3:
                    mVar.m940P0(aVar.f25960c, aVar.f25961d, aVar.f25962e, aVar.f25963f);
                    this.f25810p.m1066Z(mVar);
                    break;
                case 4:
                    mVar.m940P0(aVar.f25960c, aVar.f25961d, aVar.f25962e, aVar.f25963f);
                    this.f25810p.m1077O(mVar);
                    break;
                case 5:
                    mVar.m940P0(aVar.f25960c, aVar.f25961d, aVar.f25962e, aVar.f25963f);
                    this.f25810p.m1056e0(mVar, false);
                    this.f25810p.m1048i0(mVar);
                    break;
                case 6:
                    mVar.m940P0(aVar.f25960c, aVar.f25961d, aVar.f25962e, aVar.f25963f);
                    this.f25810p.m1047j(mVar);
                    break;
                case 7:
                    mVar.m940P0(aVar.f25960c, aVar.f25961d, aVar.f25962e, aVar.f25963f);
                    this.f25810p.m1056e0(mVar, false);
                    this.f25810p.m1061c(mVar);
                    break;
                case 8:
                    this.f25810p.m1052g0(mVar);
                    break;
                case 9:
                    this.f25810p.m1052g0(null);
                    break;
                case 10:
                    this.f25810p.m1054f0(mVar, aVar.f25965h);
                    break;
            }
        }
    }

    /* renamed from: j */
    public void m1110j(boolean z) {
        for (int size = this.f25943a.size() - 1; size >= 0; size--) {
            FragmentTransaction.C6884a aVar = this.f25943a.get(size);
            Fragment mVar = aVar.f25959b;
            if (mVar != null) {
                mVar.m928V0(true);
                int i = this.f25948f;
                int i2 = CoreProtocolImpl.C0635a.f3793o;
                if (i != 4097) {
                    i2 = i != 4099 ? i != 8194 ? 0 : 4097 : 4099;
                }
                if (!(mVar.f25997S == null && i2 == 0)) {
                    mVar.m900x();
                    mVar.f25997S.f26041h = i2;
                }
                ArrayList<String> arrayList = this.f25956n;
                ArrayList<String> arrayList2 = this.f25955m;
                mVar.m900x();
                Fragment.C6893b bVar = mVar.f25997S;
                bVar.f26042i = arrayList;
                bVar.f26043j = arrayList2;
            }
            switch (aVar.f25958a) {
                case 1:
                    mVar.m940P0(aVar.f25960c, aVar.f25961d, aVar.f25962e, aVar.f25963f);
                    this.f25810p.m1056e0(mVar, true);
                    this.f25810p.m1066Z(mVar);
                    break;
                case 2:
                default:
                    StringBuilder T = outline.m3646T("Unknown cmd: ");
                    T.append(aVar.f25958a);
                    throw new IllegalArgumentException(T.toString());
                case 3:
                    mVar.m940P0(aVar.f25960c, aVar.f25961d, aVar.f25962e, aVar.f25963f);
                    this.f25810p.m1065a(mVar);
                    break;
                case 4:
                    mVar.m940P0(aVar.f25960c, aVar.f25961d, aVar.f25962e, aVar.f25963f);
                    this.f25810p.m1048i0(mVar);
                    break;
                case 5:
                    mVar.m940P0(aVar.f25960c, aVar.f25961d, aVar.f25962e, aVar.f25963f);
                    this.f25810p.m1056e0(mVar, true);
                    this.f25810p.m1077O(mVar);
                    break;
                case 6:
                    mVar.m940P0(aVar.f25960c, aVar.f25961d, aVar.f25962e, aVar.f25963f);
                    this.f25810p.m1061c(mVar);
                    break;
                case 7:
                    mVar.m940P0(aVar.f25960c, aVar.f25961d, aVar.f25962e, aVar.f25963f);
                    this.f25810p.m1056e0(mVar, true);
                    this.f25810p.m1047j(mVar);
                    break;
                case 8:
                    this.f25810p.m1052g0(null);
                    break;
                case 9:
                    this.f25810p.m1052g0(mVar);
                    break;
                case 10:
                    this.f25810p.m1054f0(mVar, aVar.f25964g);
                    break;
            }
        }
    }

    /* renamed from: k */
    public boolean m1109k(int i) {
        int size = this.f25943a.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment mVar = this.f25943a.get(i2).f25959b;
            int i3 = mVar != null ? mVar.f26030w : 0;
            if (i3 != 0 && i3 == i) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: l */
    public boolean m1108l(ArrayList<BackStackRecord> arrayList, int i, int i2) {
        int i3;
        if (i2 == i) {
            return false;
        }
        int size = this.f25943a.size();
        int i4 = -1;
        for (int i5 = 0; i5 < size; i5++) {
            Fragment mVar = this.f25943a.get(i5).f25959b;
            int i6 = mVar != null ? mVar.f26030w : 0;
            if (!(i6 == 0 || i6 == i4)) {
                for (int i7 = i; i7 < i2; i7++) {
                    BackStackRecord aVar = arrayList.get(i7);
                    int size2 = aVar.f25943a.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        Fragment mVar2 = aVar.f25943a.get(i8).f25959b;
                        if (mVar2 != null) {
                            i3 = mVar2.f26030w;
                        } else {
                            i3 = 0;
                        }
                        if (i3 == i6) {
                            return true;
                        }
                    }
                }
                i4 = i6;
            }
        }
        return false;
    }

    /* renamed from: m */
    public FragmentTransaction m1107m(Fragment mVar) {
        FragmentManager b0Var = mVar.f26025r;
        if (b0Var == null || b0Var == this.f25810p) {
            m978b(new FragmentTransaction.C6884a(3, mVar));
            return this;
        }
        StringBuilder T = outline.m3646T("Cannot remove Fragment attached to a different FragmentManager. Fragment ");
        T.append(mVar.toString());
        T.append(" is already attached to a FragmentManager.");
        throw new IllegalStateException(T.toString());
    }

    /* renamed from: n */
    public FragmentTransaction m1106n(Fragment mVar, Lifecycle.EnumC0984b bVar) {
        if (mVar.f26025r != this.f25810p) {
            StringBuilder T = outline.m3646T("Cannot setMaxLifecycle for Fragment not attached to FragmentManager ");
            T.append(this.f25810p);
            throw new IllegalArgumentException(T.toString());
        } else if (bVar == Lifecycle.EnumC0984b.INITIALIZED && mVar.f26005a > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + bVar + " after the Fragment has been created");
        } else if (bVar != Lifecycle.EnumC0984b.DESTROYED) {
            m978b(new FragmentTransaction.C6884a(10, mVar, bVar));
            return this;
        } else {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + bVar + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((int) RecyclerView.AbstractC0155d0.FLAG_IGNORE);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f25812r >= 0) {
            sb.append(" #");
            sb.append(this.f25812r);
        }
        if (this.f25950h != null) {
            sb.append(" ");
            sb.append(this.f25950h);
        }
        sb.append("}");
        return sb.toString();
    }
}
