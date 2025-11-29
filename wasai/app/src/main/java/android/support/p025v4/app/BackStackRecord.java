package android.support.p025v4.app;

import android.support.p025v4.app.Fragment;
import android.support.p025v4.app.LayoutInflater$Factory2C0264k;
import android.support.p025v4.p033f.LogWriter;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v4.app.c */
/* loaded from: classes.dex */
public final class BackStackRecord extends FragmentTransaction implements LayoutInflater$Factory2C0264k.AbstractC0278h {

    /* renamed from: a */
    final LayoutInflater$Factory2C0264k f1598a;

    /* renamed from: c */
    int f1600c;

    /* renamed from: d */
    int f1601d;

    /* renamed from: e */
    int f1602e;

    /* renamed from: f */
    int f1603f;

    /* renamed from: g */
    int f1604g;

    /* renamed from: h */
    int f1605h;

    /* renamed from: i */
    boolean f1606i;

    /* renamed from: k */
    String f1608k;

    /* renamed from: l */
    boolean f1609l;

    /* renamed from: n */
    int f1611n;

    /* renamed from: o */
    CharSequence f1612o;

    /* renamed from: p */
    int f1613p;

    /* renamed from: q */
    CharSequence f1614q;

    /* renamed from: r */
    ArrayList<String> f1615r;

    /* renamed from: s */
    ArrayList<String> f1616s;

    /* renamed from: u */
    ArrayList<Runnable> f1618u;

    /* renamed from: b */
    ArrayList<C0250a> f1599b = new ArrayList<>();

    /* renamed from: j */
    boolean f1607j = true;

    /* renamed from: m */
    int f1610m = -1;

    /* renamed from: t */
    boolean f1617t = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BackStackRecord.java */
    /* renamed from: android.support.v4.app.c$a */
    /* loaded from: classes.dex */
    public static final class C0250a {

        /* renamed from: a */
        int f1619a;

        /* renamed from: b */
        Fragment f1620b;

        /* renamed from: c */
        int f1621c;

        /* renamed from: d */
        int f1622d;

        /* renamed from: e */
        int f1623e;

        /* renamed from: f */
        int f1624f;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0250a() {
        }

        C0250a(int i, Fragment fVar) {
            this.f1619a = i;
            this.f1620b = fVar;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f1610m >= 0) {
            sb.append(" #");
            sb.append(this.f1610m);
        }
        if (this.f1608k != null) {
            sb.append(" ");
            sb.append(this.f1608k);
        }
        sb.append("}");
        return sb.toString();
    }

    /* renamed from: a */
    public void m24816a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        m24815a(str, printWriter, true);
    }

    /* renamed from: a */
    public void m24815a(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f1608k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f1610m);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f1609l);
            if (this.f1604g != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f1604g));
                printWriter.print(" mTransitionStyle=#");
                printWriter.println(Integer.toHexString(this.f1605h));
            }
            if (!(this.f1600c == 0 && this.f1601d == 0)) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1600c));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1601d));
            }
            if (!(this.f1602e == 0 && this.f1603f == 0)) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1602e));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1603f));
            }
            if (!(this.f1611n == 0 && this.f1612o == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f1611n));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f1612o);
            }
            if (!(this.f1613p == 0 && this.f1614q == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f1613p));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f1614q);
            }
        }
        if (!this.f1599b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            String str3 = str + "    ";
            int size = this.f1599b.size();
            for (int i = 0; i < size; i++) {
                C0250a aVar = this.f1599b.get(i);
                switch (aVar.f1619a) {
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
                        str2 = "cmd=" + aVar.f1619a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(aVar.f1620b);
                if (z) {
                    if (!(aVar.f1621c == 0 && aVar.f1622d == 0)) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.f1621c));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.f1622d));
                    }
                    if (aVar.f1623e != 0 || aVar.f1624f != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.f1623e));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.f1624f));
                    }
                }
            }
        }
    }

    public BackStackRecord(LayoutInflater$Factory2C0264k kVar) {
        this.f1598a = kVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m24818a(C0250a aVar) {
        this.f1599b.add(aVar);
        aVar.f1621c = this.f1600c;
        aVar.f1622d = this.f1601d;
        aVar.f1623e = this.f1602e;
        aVar.f1624f = this.f1603f;
    }

    @Override // android.support.p025v4.app.FragmentTransaction
    /* renamed from: a */
    public FragmentTransaction mo24602a(Fragment fVar, String str) {
        m24819a(0, fVar, str, 1);
        return this;
    }

    @Override // android.support.p025v4.app.FragmentTransaction
    /* renamed from: a */
    public FragmentTransaction mo24605a(int i, Fragment fVar) {
        m24819a(i, fVar, (String) null, 1);
        return this;
    }

    @Override // android.support.p025v4.app.FragmentTransaction
    /* renamed from: a */
    public FragmentTransaction mo24604a(int i, Fragment fVar, String str) {
        m24819a(i, fVar, str, 1);
        return this;
    }

    /* renamed from: a */
    private void m24819a(int i, Fragment fVar, String str, int i2) {
        Class<?> cls = fVar.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        fVar.mFragmentManager = this.f1598a;
        if (str != null) {
            if (fVar.mTag == null || str.equals(fVar.mTag)) {
                fVar.mTag = str;
            } else {
                throw new IllegalStateException("Can't change tag of fragment " + fVar + ": was " + fVar.mTag + " now " + str);
            }
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fVar + " with tag " + str + " to container view with no id");
            } else if (fVar.mFragmentId == 0 || fVar.mFragmentId == i) {
                fVar.mFragmentId = i;
                fVar.mContainerId = i;
            } else {
                throw new IllegalStateException("Can't change container ID of fragment " + fVar + ": was " + fVar.mFragmentId + " now " + i);
            }
        }
        m24818a(new C0250a(i2, fVar));
    }

    @Override // android.support.p025v4.app.FragmentTransaction
    /* renamed from: b */
    public FragmentTransaction mo24601b(int i, Fragment fVar) {
        return mo24600b(i, fVar, null);
    }

    @Override // android.support.p025v4.app.FragmentTransaction
    /* renamed from: b */
    public FragmentTransaction mo24600b(int i, Fragment fVar, String str) {
        if (i != 0) {
            m24819a(i, fVar, str, 2);
            return this;
        }
        throw new IllegalArgumentException("Must use non-zero containerViewId");
    }

    @Override // android.support.p025v4.app.FragmentTransaction
    /* renamed from: a */
    public FragmentTransaction mo24603a(Fragment fVar) {
        m24818a(new C0250a(3, fVar));
        return this;
    }

    @Override // android.support.p025v4.app.FragmentTransaction
    /* renamed from: b */
    public FragmentTransaction mo24599b(Fragment fVar) {
        m24818a(new C0250a(6, fVar));
        return this;
    }

    @Override // android.support.p025v4.app.FragmentTransaction
    /* renamed from: c */
    public FragmentTransaction mo24597c(Fragment fVar) {
        m24818a(new C0250a(7, fVar));
        return this;
    }

    /* renamed from: a */
    public FragmentTransaction m24821a() {
        if (!this.f1606i) {
            this.f1607j = false;
            return this;
        }
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m24820a(int i) {
        if (this.f1606i) {
            if (LayoutInflater$Factory2C0264k.f1674a) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            int size = this.f1599b.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0250a aVar = this.f1599b.get(i2);
                if (aVar.f1620b != null) {
                    aVar.f1620b.mBackStackNesting += i;
                    if (LayoutInflater$Factory2C0264k.f1674a) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f1620b + " to " + aVar.f1620b.mBackStackNesting);
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public void m24811b() {
        ArrayList<Runnable> arrayList = this.f1618u;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f1618u.get(i).run();
            }
            this.f1618u = null;
        }
    }

    @Override // android.support.p025v4.app.FragmentTransaction
    /* renamed from: c */
    public int mo24598c() {
        return m24812a(false);
    }

    @Override // android.support.p025v4.app.FragmentTransaction
    /* renamed from: d */
    public int mo24596d() {
        return m24812a(true);
    }

    @Override // android.support.p025v4.app.FragmentTransaction
    /* renamed from: e */
    public void mo24595e() {
        m24821a();
        this.f1598a.m24680b((LayoutInflater$Factory2C0264k.AbstractC0278h) this, false);
    }

    @Override // android.support.p025v4.app.FragmentTransaction
    /* renamed from: f */
    public void mo24594f() {
        m24821a();
        this.f1598a.m24680b((LayoutInflater$Factory2C0264k.AbstractC0278h) this, true);
    }

    /* renamed from: a */
    int m24812a(boolean z) {
        if (!this.f1609l) {
            if (LayoutInflater$Factory2C0264k.f1674a) {
                Log.v("FragmentManager", "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new LogWriter("FragmentManager"));
                m24816a("  ", (FileDescriptor) null, printWriter, (String[]) null);
                printWriter.close();
            }
            this.f1609l = true;
            if (this.f1606i) {
                this.f1610m = this.f1598a.m24717a(this);
            } else {
                this.f1610m = -1;
            }
            this.f1598a.m24705a(this, z);
            return this.f1610m;
        }
        throw new IllegalStateException("commit already called");
    }

    @Override // android.support.p025v4.app.LayoutInflater$Factory2C0264k.AbstractC0278h
    /* renamed from: a */
    public boolean mo24619a(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
        if (LayoutInflater$Factory2C0264k.f1674a) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(false);
        if (!this.f1606i) {
            return true;
        }
        this.f1598a.m24685b(this);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m24810b(int i) {
        int size = this.f1599b.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0250a aVar = this.f1599b.get(i2);
            int i3 = aVar.f1620b != null ? aVar.f1620b.mContainerId : 0;
            if (i3 != 0 && i3 == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m24814a(ArrayList<BackStackRecord> arrayList, int i, int i2) {
        if (i2 == i) {
            return false;
        }
        int size = this.f1599b.size();
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            C0250a aVar = this.f1599b.get(i4);
            int i5 = aVar.f1620b != null ? aVar.f1620b.mContainerId : 0;
            if (!(i5 == 0 || i5 == i3)) {
                for (int i6 = i; i6 < i2; i6++) {
                    BackStackRecord cVar = arrayList.get(i6);
                    int size2 = cVar.f1599b.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        C0250a aVar2 = cVar.f1599b.get(i7);
                        if ((aVar2.f1620b != null ? aVar2.f1620b.mContainerId : 0) == i5) {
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
    /* renamed from: g */
    public void m24806g() {
        int size = this.f1599b.size();
        for (int i = 0; i < size; i++) {
            C0250a aVar = this.f1599b.get(i);
            Fragment fVar = aVar.f1620b;
            if (fVar != null) {
                fVar.setNextTransition(this.f1604g, this.f1605h);
            }
            int i2 = aVar.f1619a;
            if (i2 != 1) {
                switch (i2) {
                    case 3:
                        fVar.setNextAnim(aVar.f1622d);
                        this.f1598a.m24645i(fVar);
                        break;
                    case 4:
                        fVar.setNextAnim(aVar.f1622d);
                        this.f1598a.m24643j(fVar);
                        break;
                    case 5:
                        fVar.setNextAnim(aVar.f1621c);
                        this.f1598a.m24641k(fVar);
                        break;
                    case 6:
                        fVar.setNextAnim(aVar.f1622d);
                        this.f1598a.m24639l(fVar);
                        break;
                    case 7:
                        fVar.setNextAnim(aVar.f1621c);
                        this.f1598a.m24637m(fVar);
                        break;
                    case 8:
                        this.f1598a.m24631p(fVar);
                        break;
                    case 9:
                        this.f1598a.m24631p(null);
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown cmd: " + aVar.f1619a);
                }
            } else {
                fVar.setNextAnim(aVar.f1621c);
                this.f1598a.m24708a(fVar, false);
            }
            if (!(this.f1617t || aVar.f1619a == 1 || fVar == null)) {
                this.f1598a.m24654f(fVar);
            }
        }
        if (!this.f1617t) {
            LayoutInflater$Factory2C0264k kVar = this.f1598a;
            kVar.m24725a(kVar.f1692l, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m24807b(boolean z) {
        for (int size = this.f1599b.size() - 1; size >= 0; size--) {
            C0250a aVar = this.f1599b.get(size);
            Fragment fVar = aVar.f1620b;
            if (fVar != null) {
                fVar.setNextTransition(LayoutInflater$Factory2C0264k.m24663d(this.f1604g), this.f1605h);
            }
            int i = aVar.f1619a;
            if (i != 1) {
                switch (i) {
                    case 3:
                        fVar.setNextAnim(aVar.f1623e);
                        this.f1598a.m24708a(fVar, false);
                        break;
                    case 4:
                        fVar.setNextAnim(aVar.f1623e);
                        this.f1598a.m24641k(fVar);
                        break;
                    case 5:
                        fVar.setNextAnim(aVar.f1624f);
                        this.f1598a.m24643j(fVar);
                        break;
                    case 6:
                        fVar.setNextAnim(aVar.f1623e);
                        this.f1598a.m24637m(fVar);
                        break;
                    case 7:
                        fVar.setNextAnim(aVar.f1624f);
                        this.f1598a.m24639l(fVar);
                        break;
                    case 8:
                        this.f1598a.m24631p(null);
                        break;
                    case 9:
                        this.f1598a.m24631p(fVar);
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown cmd: " + aVar.f1619a);
                }
            } else {
                fVar.setNextAnim(aVar.f1624f);
                this.f1598a.m24645i(fVar);
            }
            if (!(this.f1617t || aVar.f1619a == 3 || fVar == null)) {
                this.f1598a.m24654f(fVar);
            }
        }
        if (!this.f1617t && z) {
            LayoutInflater$Factory2C0264k kVar = this.f1598a;
            kVar.m24725a(kVar.f1692l, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Fragment m24813a(ArrayList<Fragment> arrayList, Fragment fVar) {
        Fragment fVar2 = fVar;
        int i = 0;
        while (i < this.f1599b.size()) {
            C0250a aVar = this.f1599b.get(i);
            switch (aVar.f1619a) {
                case 1:
                case 7:
                    arrayList.add(aVar.f1620b);
                    break;
                case 2:
                    Fragment fVar3 = aVar.f1620b;
                    int i2 = fVar3.mContainerId;
                    Fragment fVar4 = fVar2;
                    int i3 = i;
                    boolean z = false;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        Fragment fVar5 = arrayList.get(size);
                        if (fVar5.mContainerId == i2) {
                            if (fVar5 == fVar3) {
                                z = true;
                            } else {
                                if (fVar5 == fVar4) {
                                    this.f1599b.add(i3, new C0250a(9, fVar5));
                                    i3++;
                                    fVar4 = null;
                                }
                                C0250a aVar2 = new C0250a(3, fVar5);
                                aVar2.f1621c = aVar.f1621c;
                                aVar2.f1623e = aVar.f1623e;
                                aVar2.f1622d = aVar.f1622d;
                                aVar2.f1624f = aVar.f1624f;
                                this.f1599b.add(i3, aVar2);
                                arrayList.remove(fVar5);
                                i3++;
                            }
                        }
                    }
                    if (z) {
                        this.f1599b.remove(i3);
                        i = i3 - 1;
                    } else {
                        aVar.f1619a = 1;
                        arrayList.add(fVar3);
                        i = i3;
                    }
                    fVar2 = fVar4;
                    break;
                case 3:
                case 6:
                    arrayList.remove(aVar.f1620b);
                    if (aVar.f1620b == fVar2) {
                        this.f1599b.add(i, new C0250a(9, aVar.f1620b));
                        i++;
                        fVar2 = null;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    this.f1599b.add(i, new C0250a(9, fVar2));
                    i++;
                    fVar2 = aVar.f1620b;
                    break;
            }
            i++;
        }
        return fVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Fragment m24808b(ArrayList<Fragment> arrayList, Fragment fVar) {
        for (int i = 0; i < this.f1599b.size(); i++) {
            C0250a aVar = this.f1599b.get(i);
            int i2 = aVar.f1619a;
            if (i2 != 1) {
                if (i2 != 3) {
                    switch (i2) {
                        case 8:
                            fVar = null;
                            break;
                        case 9:
                            fVar = aVar.f1620b;
                            break;
                    }
                }
                arrayList.add(aVar.f1620b);
            }
            arrayList.remove(aVar.f1620b);
        }
        return fVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public boolean m24805h() {
        for (int i = 0; i < this.f1599b.size(); i++) {
            if (m24809b(this.f1599b.get(i))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m24817a(Fragment.AbstractC0259c cVar) {
        for (int i = 0; i < this.f1599b.size(); i++) {
            C0250a aVar = this.f1599b.get(i);
            if (m24809b(aVar)) {
                aVar.f1620b.setOnStartEnterTransitionListener(cVar);
            }
        }
    }

    /* renamed from: b */
    private static boolean m24809b(C0250a aVar) {
        Fragment fVar = aVar.f1620b;
        return fVar != null && fVar.mAdded && fVar.mView != null && !fVar.mDetached && !fVar.mHidden && fVar.isPostponed();
    }

    /* renamed from: i */
    public String m24804i() {
        return this.f1608k;
    }
}
