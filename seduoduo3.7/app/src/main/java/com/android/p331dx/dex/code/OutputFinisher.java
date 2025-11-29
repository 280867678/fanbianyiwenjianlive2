package com.android.p331dx.dex.code;

import com.android.dex.DexException;
import com.android.p331dx.dex.DexOptions;
import com.android.p331dx.dex.code.DalvCode;
import com.android.p331dx.rop.code.LocalItem;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.RegisterSpecSet;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstMemberRef;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.ssa.BasicRegisterMapper;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: com.android.dx.dex.code.OutputFinisher */
/* loaded from: classes.dex */
public final class OutputFinisher {

    /* renamed from: a */
    public final DexOptions f9898a;

    /* renamed from: b */
    public final int f9899b;

    /* renamed from: c */
    public ArrayList<DalvInsn> f9900c;

    /* renamed from: g */
    public int f9904g;

    /* renamed from: h */
    public final int f9905h;

    /* renamed from: f */
    public int f9903f = -1;

    /* renamed from: d */
    public boolean f9901d = false;

    /* renamed from: e */
    public boolean f9902e = false;

    public OutputFinisher(DexOptions dexOptions, int i, int i2, int i3) {
        this.f9898a = dexOptions;
        this.f9899b = i2;
        this.f9900c = new ArrayList<>(i);
        this.f9905h = i3;
    }

    /* renamed from: a */
    public static boolean m34429a(RegisterSpec registerSpec) {
        return (registerSpec == null || registerSpec.m33961h().m34000a() == null) ? false : true;
    }

    /* renamed from: c */
    public static boolean m34419c(DalvInsn dalvInsn) {
        if (dalvInsn instanceof LocalSnapshot) {
            RegisterSpecSet n = ((LocalSnapshot) dalvInsn).m34455n();
            int size = n.size();
            for (int i = 0; i < size; i++) {
                if (m34429a(n.get(i))) {
                    return true;
                }
            }
        } else if ((dalvInsn instanceof LocalStart) && m34429a(((LocalStart) dalvInsn).m34452n())) {
            return true;
        }
        return false;
    }

    /* renamed from: b */
    public final int m34422b(Dop[] dopArr) {
        int size = this.f9900c.size();
        int i = this.f9903f;
        for (int i2 = 0; i2 < size; i2++) {
            DalvInsn dalvInsn = this.f9900c.get(i2);
            Dop dop = dopArr[i2];
            Dop a = m34431a(dalvInsn, dop);
            if (a == null) {
                int d = dalvInsn.m34533d(m34423b(dalvInsn).m34515b().mo34356c(dalvInsn));
                if (d > i) {
                    i = d;
                }
            } else if (dop == a) {
            }
            dopArr[i2] = a;
        }
        return i;
    }

    /* renamed from: d */
    public final void m34415d(DalvInsn dalvInsn) {
        if (!this.f9901d && dalvInsn.m34528i().m33857a() >= 0) {
            this.f9901d = true;
        }
        if (!this.f9902e && m34419c(dalvInsn)) {
            this.f9902e = true;
        }
    }

    /* renamed from: e */
    public HashSet<Constant> m34413e() {
        HashSet<Constant> hashSet = new HashSet<>(20);
        Iterator<DalvInsn> it = this.f9900c.iterator();
        while (it.hasNext()) {
            m34428a(hashSet, it.next());
        }
        return hashSet;
    }

    /* renamed from: f */
    public boolean m34411f() {
        return this.f9902e;
    }

    /* renamed from: g */
    public boolean m34410g() {
        return this.f9901d;
    }

    /* renamed from: h */
    public final Dop[] m34409h() {
        int size = this.f9900c.size();
        Dop[] dopArr = new Dop[size];
        for (int i = 0; i < size; i++) {
            dopArr[i] = this.f9900c.get(i).m34529h();
        }
        return dopArr;
    }

    /* renamed from: a */
    public static void m34428a(HashSet<Constant> hashSet, DalvInsn dalvInsn) {
        if (dalvInsn instanceof CstInsn) {
            hashSet.add(((CstInsn) dalvInsn).m34553n());
            return;
        }
        int i = 0;
        if (dalvInsn instanceof MultiCstInsn) {
            MultiCstInsn multiCstInsn = (MultiCstInsn) dalvInsn;
            while (i < multiCstInsn.m34444n()) {
                hashSet.add(multiCstInsn.m34449c(i));
                i++;
            }
        } else if (dalvInsn instanceof LocalSnapshot) {
            RegisterSpecSet n = ((LocalSnapshot) dalvInsn).m34455n();
            int size = n.size();
            while (i < size) {
                m34427a(hashSet, n.get(i));
                i++;
            }
        } else if (dalvInsn instanceof LocalStart) {
            m34427a(hashSet, ((LocalStart) dalvInsn).m34452n());
        }
    }

    /* renamed from: e */
    public final boolean m34412e(Dop[] dopArr) {
        int i = this.f9903f;
        if (i < 0) {
            i = 0;
        }
        boolean z = false;
        while (true) {
            int b = m34422b(dopArr);
            if (i >= b) {
                this.f9903f = i;
                return z;
            }
            int i2 = b - i;
            int size = this.f9900c.size();
            for (int i3 = 0; i3 < size; i3++) {
                DalvInsn dalvInsn = this.f9900c.get(i3);
                if (!(dalvInsn instanceof CodeAddress)) {
                    this.f9900c.set(i3, dalvInsn.mo34362b(i2));
                }
            }
            z = true;
            i = b;
        }
    }

    /* renamed from: c */
    public DalvInsnList m34421c() {
        if (this.f9903f < 0) {
            Dop[] h = m34409h();
            m34412e(h);
            if (this.f9898a.f9588a) {
                m34426a(h);
            }
            m34418c(h);
            m34425b();
            return DalvInsnList.m34520a(this.f9900c, this.f9903f + this.f9899b + this.f9904g);
        }
        throw new UnsupportedOperationException("already processed");
    }

    /* renamed from: d */
    public final ArrayList<DalvInsn> m34414d(Dop[] dopArr) {
        DalvInsn dalvInsn;
        int size = this.f9900c.size();
        ArrayList<DalvInsn> arrayList = new ArrayList<>(size * 2);
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < size; i++) {
            DalvInsn dalvInsn2 = this.f9900c.get(i);
            Dop h = dalvInsn2.m34529h();
            Dop dop = dopArr[i];
            DalvInsn dalvInsn3 = null;
            if (dop != null) {
                dalvInsn = null;
            } else {
                dop = m34423b(dalvInsn2);
                BitSet c = dop.m34515b().mo34356c(dalvInsn2);
                DalvInsn a = dalvInsn2.m34536a(c);
                dalvInsn = dalvInsn2.m34535b(c);
                dalvInsn2 = dalvInsn2.m34534c(c);
                dalvInsn3 = a;
            }
            if (dalvInsn2 instanceof CodeAddress) {
                CodeAddress codeAddress = (CodeAddress) dalvInsn2;
                if (codeAddress.m34556n()) {
                    arrayList2.add(codeAddress);
                }
            }
            if (dalvInsn3 != null) {
                arrayList.add(dalvInsn3);
            }
            if (!(dalvInsn2 instanceof ZeroSizeInsn) && arrayList2.size() > 0) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList.add((CodeAddress) it.next());
                }
                arrayList2.clear();
            }
            if (dop != h) {
                dalvInsn2 = dalvInsn2.mo34365a(dop);
            }
            arrayList.add(dalvInsn2);
            if (dalvInsn != null) {
                arrayList.add(dalvInsn);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public final Dop m34423b(DalvInsn dalvInsn) {
        Dop a = m34431a(dalvInsn.m34531f(), dalvInsn.m34529h());
        if (a != null) {
            return a;
        }
        throw new DexException("No expanded opcode for " + dalvInsn);
    }

    /* renamed from: b */
    public final void m34425b() {
        do {
            m34437a();
        } while (m34417d());
    }

    /* renamed from: b */
    public final void m34424b(int i) {
        m34420c(i);
        this.f9903f += i;
    }

    /* renamed from: a */
    public static void m34427a(HashSet<Constant> hashSet, RegisterSpec registerSpec) {
        if (registerSpec != null) {
            LocalItem h = registerSpec.m33961h();
            CstString a = h.m34000a();
            CstString c = h.m33996c();
            Type type = registerSpec.getType();
            if (type != Type.f10907k) {
                hashSet.add(CstType.m33764b(type));
            } else {
                hashSet.add(CstType.m33764b(Type.f10915s));
            }
            if (a != null) {
                hashSet.add(a);
            }
            if (c != null) {
                hashSet.add(c);
            }
        }
    }

    /* renamed from: c */
    public final void m34418c(Dop[] dopArr) {
        if (this.f9903f == 0) {
            int size = this.f9900c.size();
            for (int i = 0; i < size; i++) {
                DalvInsn dalvInsn = this.f9900c.get(i);
                Dop h = dalvInsn.m34529h();
                Dop dop = dopArr[i];
                if (h != dop) {
                    this.f9900c.set(i, dalvInsn.mo34365a(dop));
                }
            }
            return;
        }
        this.f9900c = m34414d(dopArr);
    }

    /* renamed from: c */
    public final void m34420c(int i) {
        int size = this.f9900c.size();
        for (int i2 = 0; i2 < size; i2++) {
            DalvInsn dalvInsn = this.f9900c.get(i2);
            if (!(dalvInsn instanceof CodeAddress)) {
                this.f9900c.set(i2, dalvInsn.mo34362b(i));
            }
        }
    }

    /* renamed from: a */
    public void m34432a(DalvInsn dalvInsn) {
        this.f9900c.add(dalvInsn);
        m34415d(dalvInsn);
    }

    /* renamed from: a */
    public void m34435a(int i, CodeAddress codeAddress) {
        int size = (this.f9900c.size() - i) - 1;
        try {
            this.f9900c.set(size, ((TargetInsn) this.f9900c.get(size)).m34371a(codeAddress));
        } catch (ClassCastException unused) {
            throw new IllegalArgumentException("non-reversible instruction");
        } catch (IndexOutOfBoundsException unused2) {
            throw new IllegalArgumentException("too few instructions");
        }
    }

    /* renamed from: d */
    public final boolean m34417d() {
        int size = this.f9900c.size();
        int i = 0;
        boolean z = false;
        while (i < size) {
            DalvInsn dalvInsn = this.f9900c.get(i);
            if (dalvInsn instanceof TargetInsn) {
                Dop h = dalvInsn.m34529h();
                TargetInsn targetInsn = (TargetInsn) dalvInsn;
                if (!h.m34515b().mo34361a(targetInsn)) {
                    if (h.m34516a() == 40) {
                        Dop a = m34431a(dalvInsn, h);
                        if (a != null) {
                            this.f9900c.set(i, dalvInsn.mo34365a(a));
                        } else {
                            throw new UnsupportedOperationException("method too long");
                        }
                    } else {
                        try {
                            int i2 = i + 1;
                            CodeAddress codeAddress = (CodeAddress) this.f9900c.get(i2);
                            this.f9900c.set(i, new TargetInsn(Dops.f9711Q, targetInsn.m34528i(), RegisterSpecList.f10535c, targetInsn.m34369n()));
                            this.f9900c.add(i, targetInsn.m34371a(codeAddress));
                            size++;
                            i = i2;
                        } catch (ClassCastException unused) {
                            throw new IllegalStateException("unpaired TargetInsn");
                        } catch (IndexOutOfBoundsException unused2) {
                            throw new IllegalStateException("unpaired TargetInsn (dangling)");
                        }
                    }
                    z = true;
                } else {
                    continue;
                }
            }
            i++;
        }
        return z;
    }

    /* renamed from: a */
    public void m34433a(DalvCode.AssignIndicesCallback assignIndicesCallback) {
        Iterator<DalvInsn> it = this.f9900c.iterator();
        while (it.hasNext()) {
            DalvInsn next = it.next();
            if (next instanceof CstInsn) {
                m34434a((CstInsn) next, assignIndicesCallback);
            } else if (next instanceof MultiCstInsn) {
                m34430a((MultiCstInsn) next, assignIndicesCallback);
            }
        }
    }

    /* renamed from: a */
    public static void m34434a(CstInsn cstInsn, DalvCode.AssignIndicesCallback assignIndicesCallback) {
        int a;
        Constant n = cstInsn.m34553n();
        int a2 = assignIndicesCallback.mo34278a(n);
        if (a2 >= 0) {
            cstInsn.m34554d(a2);
        }
        if ((n instanceof CstMemberRef) && (a = assignIndicesCallback.mo34278a(((CstMemberRef) n).m33796i())) >= 0) {
            cstInsn.m34555c(a);
        }
    }

    /* renamed from: a */
    public static void m34430a(MultiCstInsn multiCstInsn, DalvCode.AssignIndicesCallback assignIndicesCallback) {
        for (int i = 0; i < multiCstInsn.m34444n(); i++) {
            Constant c = multiCstInsn.m34449c(i);
            multiCstInsn.m34451a(i, assignIndicesCallback.mo34278a(c));
            if (c instanceof CstMemberRef) {
                multiCstInsn.m34445f(assignIndicesCallback.mo34278a(((CstMemberRef) c).m33796i()));
            }
        }
    }

    /* renamed from: d */
    public final void m34416d(int i) {
        int size = this.f9900c.size();
        int i2 = this.f9899b + this.f9903f + this.f9904g;
        int i3 = i2 - this.f9905h;
        BasicRegisterMapper basicRegisterMapper = new BasicRegisterMapper(i2);
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 >= i3) {
                basicRegisterMapper.mo33658a(i4, i4 + i, 1);
            } else {
                basicRegisterMapper.mo33658a(i4, i4, 1);
            }
        }
        for (int i5 = 0; i5 < size; i5++) {
            DalvInsn dalvInsn = this.f9900c.get(i5);
            if (!(dalvInsn instanceof CodeAddress)) {
                this.f9900c.set(i5, dalvInsn.mo34453a(basicRegisterMapper));
            }
        }
    }

    /* renamed from: a */
    public final Dop m34431a(DalvInsn dalvInsn, Dop dop) {
        while (dop != null && (!dop.m34515b().mo34351e(dalvInsn) || (this.f9898a.f9590c && dop.m34512e() == 26))) {
            dop = Dops.m34507a(dop, this.f9898a);
        }
        return dop;
    }

    /* renamed from: a */
    public final void m34437a() {
        int size = this.f9900c.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            DalvInsn dalvInsn = this.f9900c.get(i2);
            dalvInsn.m34539a(i);
            i += dalvInsn.mo34363b();
        }
    }

    /* renamed from: a */
    public final void m34426a(Dop[] dopArr) {
        do {
            int i = ((this.f9899b + this.f9903f) + this.f9904g) - this.f9905h;
            Iterator<DalvInsn> it = this.f9900c.iterator();
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (it.hasNext()) {
                RegisterSpecList j = it.next().m34527j();
                int i6 = i3;
                int i7 = i2;
                for (int i8 = 0; i8 < j.size(); i8++) {
                    RegisterSpec registerSpec = j.get(i8);
                    if (registerSpec.m33957p()) {
                        boolean z = registerSpec.m33959j() >= i;
                        if (registerSpec.m33956q()) {
                            if (z) {
                                i6++;
                            } else {
                                i5++;
                            }
                        } else if (z) {
                            i7++;
                        } else {
                            i4++;
                        }
                    }
                }
                i2 = i7;
                i3 = i6;
            }
            if (i2 > i3 && i4 > i5) {
                m34424b(1);
            } else if (i2 > i3) {
                m34436a(1);
            } else if (i4 > i5) {
                m34424b(1);
                if (this.f9905h != 0 && i3 > i2) {
                    m34436a(1);
                }
            } else {
                return;
            }
        } while (m34412e(dopArr));
    }

    /* renamed from: a */
    public final void m34436a(int i) {
        m34416d(i);
        this.f9904g += i;
    }
}
