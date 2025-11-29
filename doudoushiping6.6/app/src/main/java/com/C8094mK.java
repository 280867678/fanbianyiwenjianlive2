package com;

import arm.r0;
import com.alipay.sdk.util.C2794j;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* compiled from: ۖۖۢۢۖۢۢۖۖۢۢۖۢۢۖۖۢۖۢۢۖۢۢۖۢۖۢۢۢۢ */
/* renamed from: com.mK */
/* loaded from: classes6.dex */
public final class C8094mK extends AbstractC4555eI implements AbstractC8093mJ {

    /* renamed from: a */
    public final LayoutInflater$Factory2C15815tp f26311a;

    /* renamed from: c */
    public int f26313c;

    /* renamed from: d */
    public int f26314d;

    /* renamed from: e */
    public int f26315e;

    /* renamed from: f */
    public int f26316f;

    /* renamed from: g */
    public int f26317g;

    /* renamed from: h */
    public int f26318h;

    /* renamed from: i */
    public boolean f26319i;

    /* renamed from: j */
    public String f26320j;

    /* renamed from: k */
    public boolean f26321k;

    /* renamed from: m */
    public int f26323m;

    /* renamed from: n */
    public CharSequence f26324n;

    /* renamed from: o */
    public int f26325o;

    /* renamed from: p */
    public CharSequence f26326p;

    /* renamed from: q */
    public ArrayList<String> f26327q;

    /* renamed from: r */
    public ArrayList<String> f26328r;

    /* renamed from: t */
    public ArrayList<Runnable> f26330t;

    /* renamed from: b */
    public ArrayList<r0.a> f26312b = new ArrayList<>();

    /* renamed from: l */
    public int f26322l = -1;

    /* renamed from: s */
    public boolean f26329s = false;

    public C8094mK(LayoutInflater$Factory2C15815tp tpVar) {
        this.f26311a = tpVar;
    }

    /* renamed from: a */
    public int m43456a(boolean z) {
        if (!this.f26321k) {
            if (LayoutInflater$Factory2C15815tp.f49039C) {
                String str = "Commit: " + this;
                PrintWriter printWriter = new PrintWriter(new C11436rP("FragmentManager"));
                m43459a(ConstantUtils.PLACEHOLDER_STR_TWO, printWriter, true);
                printWriter.close();
            }
            this.f26321k = true;
            this.f26322l = this.f26319i ? this.f26311a.m25229a(this) : -1;
            this.f26311a.m25230a(this, z);
            return this.f26322l;
        }
        throw new IllegalStateException("commit already called");
    }

    /* renamed from: a */
    public void m43462a(int i) {
        if (this.f26319i) {
            if (LayoutInflater$Factory2C15815tp.f49039C) {
                String str = "Bump nesting in " + this + " by " + i;
            }
            int size = this.f26312b.size();
            for (int i2 = 0; i2 < size; i2++) {
                C8092mI mIVar = this.f26312b.get(i2);
                ComponentCallbacksC4668fJ fJVar = mIVar.f26306b;
                if (fJVar != null) {
                    fJVar.f13609q += i;
                    if (LayoutInflater$Factory2C15815tp.f49039C) {
                        StringBuilder a = C7565hQ.m44562a("Bump nesting of ");
                        a.append(mIVar.f26306b);
                        a.append(" to ");
                        a.append(mIVar.f26306b.f13609q);
                        a.toString();
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public final void m43461a(int i, ComponentCallbacksC4668fJ fJVar, String str, int i2) {
        Class<?> cls = fJVar.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            StringBuilder a = C7565hQ.m44562a("Fragment ");
            a.append(cls.getCanonicalName());
            a.append(" must be a public static class to be  properly recreated from");
            a.append(" instance state.");
            throw new IllegalStateException(a.toString());
        }
        fJVar.f13610r = this.f26311a;
        if (str != null) {
            String str2 = fJVar.f13618z;
            if (str2 == null || str.equals(str2)) {
                fJVar.f13618z = str;
            } else {
                throw new IllegalStateException("Can't change tag of fragment " + fJVar + ": was " + fJVar.f13618z + " now " + str);
            }
        }
        if (i != 0) {
            if (i != -1) {
                int i3 = fJVar.f13616x;
                if (i3 == 0 || i3 == i) {
                    fJVar.f13616x = i;
                    fJVar.f13617y = i;
                } else {
                    throw new IllegalStateException("Can't change container ID of fragment " + fJVar + ": was " + fJVar.f13616x + " now " + i);
                }
            } else {
                throw new IllegalArgumentException("Can't add fragment " + fJVar + " with tag " + str + " to container view with no id");
            }
        }
        m43460a(new C8092mI(i2, fJVar));
    }

    /* renamed from: a */
    public void m43460a(C8092mI mIVar) {
        this.f26312b.add(mIVar);
        mIVar.f26307c = this.f26313c;
        mIVar.f26308d = this.f26314d;
        mIVar.f26309e = this.f26315e;
        mIVar.f26310f = this.f26316f;
    }

    /* renamed from: a */
    public void m43459a(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f26320j);
            printWriter.print(" mIndex=");
            printWriter.print(this.f26322l);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f26321k);
            if (this.f26317g != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f26317g));
                printWriter.print(" mTransitionStyle=#");
                printWriter.println(Integer.toHexString(this.f26318h));
            }
            if (!(this.f26313c == 0 && this.f26314d == 0)) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f26313c));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f26314d));
            }
            if (!(this.f26315e == 0 && this.f26316f == 0)) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f26315e));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f26316f));
            }
            if (!(this.f26323m == 0 && this.f26324n == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f26323m));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f26324n);
            }
            if (!(this.f26325o == 0 && this.f26326p == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f26325o));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f26326p);
            }
        }
        if (!this.f26312b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = this.f26312b.size();
            for (int i = 0; i < size; i++) {
                C8092mI mIVar = this.f26312b.get(i);
                switch (mIVar.f26305a) {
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
                    default:
                        StringBuilder a = C7565hQ.m44562a("cmd=");
                        a.append(mIVar.f26305a);
                        str2 = a.toString();
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(ConstantUtils.PLACEHOLDER_STR_ONE);
                printWriter.println(mIVar.f26306b);
                if (z) {
                    if (!(mIVar.f26307c == 0 && mIVar.f26308d == 0)) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(mIVar.f26307c));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(mIVar.f26308d));
                    }
                    if (mIVar.f26309e != 0 || mIVar.f26310f != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(mIVar.f26309e));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(mIVar.f26310f));
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public boolean m43458a(ArrayList<r0> arrayList, int i, int i2) {
        if (i2 == i) {
            return false;
        }
        int size = this.f26312b.size();
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            ComponentCallbacksC4668fJ fJVar = this.f26312b.get(i4).f26306b;
            int i5 = fJVar != null ? fJVar.f13617y : 0;
            if (!(i5 == 0 || i5 == i3)) {
                for (int i6 = i; i6 < i2; i6++) {
                    C8094mK mKVar = arrayList.get(i6);
                    int size2 = mKVar.f26312b.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        ComponentCallbacksC4668fJ fJVar2 = mKVar.f26312b.get(i7).f26306b;
                        if ((fJVar2 != null ? fJVar2.f13617y : 0) == i5) {
                            return true;
                        }
                    }
                }
                i3 = i5;
            }
        }
        return false;
    }

    /* renamed from: b */
    public void m43453b(boolean z) {
        for (int size = this.f26312b.size() - 1; size >= 0; size--) {
            C8092mI mIVar = this.f26312b.get(size);
            ComponentCallbacksC4668fJ fJVar = mIVar.f26306b;
            if (fJVar != null) {
                int d = LayoutInflater$Factory2C15815tp.m25202d(this.f26317g);
                int i = this.f26318h;
                if (!(fJVar.f13583M == null && d == 0 && i == 0)) {
                    fJVar.m55152d();
                    C11232pc pcVar = fJVar.f13583M;
                    pcVar.f38411e = d;
                    pcVar.f38412f = i;
                }
            }
            switch (mIVar.f26305a) {
                case 1:
                    fJVar.m55167a(mIVar.f26310f);
                    this.f26311a.m25197e(fJVar);
                    break;
                case 2:
                default:
                    StringBuilder a = C7565hQ.m44562a("Unknown cmd: ");
                    a.append(mIVar.f26305a);
                    throw new IllegalArgumentException(a.toString());
                case 3:
                    fJVar.m55167a(mIVar.f26309e);
                    this.f26311a.m25232a(fJVar, false);
                    break;
                case 4:
                    fJVar.m55167a(mIVar.f26309e);
                    if (this.f26311a != null) {
                        if (fJVar.f13571A) {
                            fJVar.f13571A = false;
                            fJVar.f13585O = !fJVar.f13585O;
                            break;
                        }
                    } else {
                        throw null;
                    }
                    break;
                case 5:
                    fJVar.m55167a(mIVar.f26310f);
                    if (this.f26311a != null) {
                        if (!fJVar.f13571A) {
                            fJVar.f13571A = true;
                            fJVar.f13585O = !fJVar.f13585O;
                            break;
                        }
                    } else {
                        throw null;
                    }
                    break;
                case 6:
                    fJVar.m55167a(mIVar.f26309e);
                    this.f26311a.m25238a(fJVar);
                    break;
                case 7:
                    fJVar.m55167a(mIVar.f26310f);
                    this.f26311a.m25217b(fJVar);
                    break;
                case 8:
                    this.f26311a.m25191g(null);
                    break;
                case 9:
                    this.f26311a.m25191g(fJVar);
                    break;
            }
            if (!(this.f26329s || mIVar.f26305a == 3 || fJVar == null)) {
                this.f26311a.m25201d(fJVar);
            }
        }
        if (!this.f26329s && z) {
            LayoutInflater$Factory2C15815tp tpVar = this.f26311a;
            tpVar.m25249a(tpVar.f49055k, true);
        }
    }

    /* renamed from: b */
    public boolean m43455b(int i) {
        int size = this.f26312b.size();
        for (int i2 = 0; i2 < size; i2++) {
            ComponentCallbacksC4668fJ fJVar = this.f26312b.get(i2).f26306b;
            int i3 = fJVar != null ? fJVar.f13617y : 0;
            if (i3 != 0 && i3 == i) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f26322l >= 0) {
            sb.append(" #");
            sb.append(this.f26322l);
        }
        if (this.f26320j != null) {
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(this.f26320j);
        }
        sb.append(C2794j.f5766d);
        return sb.toString();
    }

    /* renamed from: a */
    public void m43463a() {
        int size = this.f26312b.size();
        for (int i = 0; i < size; i++) {
            C8092mI mIVar = this.f26312b.get(i);
            ComponentCallbacksC4668fJ fJVar = mIVar.f26306b;
            if (fJVar != null) {
                int i2 = this.f26317g;
                int i3 = this.f26318h;
                if (!(fJVar.f13583M == null && i2 == 0 && i3 == 0)) {
                    fJVar.m55152d();
                    C11232pc pcVar = fJVar.f13583M;
                    pcVar.f38411e = i2;
                    pcVar.f38412f = i3;
                }
            }
            switch (mIVar.f26305a) {
                case 1:
                    fJVar.m55167a(mIVar.f26307c);
                    this.f26311a.m25232a(fJVar, false);
                    break;
                case 2:
                default:
                    StringBuilder a = C7565hQ.m44562a("Unknown cmd: ");
                    a.append(mIVar.f26305a);
                    throw new IllegalArgumentException(a.toString());
                case 3:
                    fJVar.m55167a(mIVar.f26308d);
                    this.f26311a.m25197e(fJVar);
                    break;
                case 4:
                    fJVar.m55167a(mIVar.f26308d);
                    if (this.f26311a != null) {
                        if (!fJVar.f13571A) {
                            fJVar.f13571A = true;
                            fJVar.f13585O = !fJVar.f13585O;
                            break;
                        }
                    } else {
                        throw null;
                    }
                    break;
                case 5:
                    fJVar.m55167a(mIVar.f26307c);
                    if (this.f26311a != null) {
                        if (fJVar.f13571A) {
                            fJVar.f13571A = false;
                            fJVar.f13585O = !fJVar.f13585O;
                            break;
                        }
                    } else {
                        throw null;
                    }
                    break;
                case 6:
                    fJVar.m55167a(mIVar.f26308d);
                    this.f26311a.m25217b(fJVar);
                    break;
                case 7:
                    fJVar.m55167a(mIVar.f26307c);
                    this.f26311a.m25238a(fJVar);
                    break;
                case 8:
                    this.f26311a.m25191g(fJVar);
                    break;
                case 9:
                    this.f26311a.m25191g(null);
                    break;
            }
            if (!(this.f26329s || mIVar.f26305a == 1 || fJVar == null)) {
                this.f26311a.m25201d(fJVar);
            }
        }
        if (!this.f26329s) {
            LayoutInflater$Factory2C15815tp tpVar = this.f26311a;
            tpVar.m25249a(tpVar.f49055k, true);
        }
    }

    /* renamed from: b */
    public static boolean m43454b(C8092mI mIVar) {
        ComponentCallbacksC4668fJ fJVar = mIVar.f26306b;
        if (fJVar == null || !fJVar.f13603k || fJVar.f13579I == null || fJVar.f13572B || fJVar.f13571A) {
            return false;
        }
        C11232pc pcVar = fJVar.f13583M;
        return pcVar == null ? false : pcVar.f38423q;
    }

    @Override // com.AbstractC8093mJ
    /* renamed from: a */
    public boolean mo43457a(ArrayList<r0> arrayList, ArrayList<Boolean> arrayList2) {
        if (LayoutInflater$Factory2C15815tp.f49039C) {
            String str = "Run: " + this;
        }
        arrayList.add(this);
        arrayList2.add(false);
        if (!this.f26319i) {
            return true;
        }
        LayoutInflater$Factory2C15815tp tpVar = this.f26311a;
        if (tpVar.f49050f == null) {
            tpVar.f49050f = new ArrayList<>();
        }
        tpVar.f49050f.add(this);
        return true;
    }
}
