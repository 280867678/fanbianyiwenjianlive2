package com.android.p331dx.ssa;

import com.android.p331dx.rop.code.PlainCstInsn;
import com.android.p331dx.rop.code.PlainInsn;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.Rop;
import com.android.p331dx.rop.code.Rops;
import com.android.p331dx.rop.code.SourcePosition;
import com.android.p331dx.rop.code.ThrowingCstInsn;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.TypedConstant;
import com.android.p331dx.rop.type.StdTypeList;
import com.android.p331dx.rop.type.TypeBearer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.android.dx.ssa.ConstCollector */
/* loaded from: classes.dex */
public class ConstCollector {

    /* renamed from: a */
    public final SsaMethod f10932a;

    public ConstCollector(SsaMethod ssaMethod) {
        this.f10932a = ssaMethod;
    }

    /* renamed from: b */
    public final void m33698b() {
        ArrayList<TypedConstant> arrayList;
        int i;
        int i2 = this.f10932a.m33483i();
        ArrayList<TypedConstant> a = m33702a();
        int min = Math.min(a.size(), 5);
        SsaBasicBlock d = this.f10932a.m33490d();
        HashMap<TypedConstant, RegisterSpec> hashMap = new HashMap<>(min);
        int i3 = 0;
        while (i3 < min) {
            TypedConstant typedConstant = a.get(i3);
            RegisterSpec a2 = RegisterSpec.m33978a(this.f10932a.m33479m(), typedConstant);
            Rop e = Rops.m33889e(typedConstant);
            if (e.m33918b() == 1) {
                d.m33585a(new PlainCstInsn(Rops.m33889e(typedConstant), SourcePosition.f10762a, a2, RegisterSpecList.f10535c, typedConstant));
                arrayList = a;
                i = min;
            } else {
                SsaBasicBlock d2 = this.f10932a.m33490d();
                SsaBasicBlock j = d2.m33559j();
                SsaBasicBlock d3 = d2.m33565d(j);
                arrayList = a;
                i = min;
                d3.m33574b(new ThrowingCstInsn(e, SourcePosition.f10762a, RegisterSpecList.f10535c, StdTypeList.f10859c, typedConstant));
                d3.m33565d(j).m33585a(new PlainInsn(Rops.m33871m(a2.m33958k()), SourcePosition.f10762a, a2, RegisterSpecList.f10535c));
            }
            hashMap.put(typedConstant, a2);
            i3++;
            min = i;
            a = arrayList;
        }
        m33699a(hashMap, i2);
    }

    /* renamed from: a */
    public static void m33700a(SsaMethod ssaMethod) {
        new ConstCollector(ssaMethod).m33698b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final ArrayList<TypedConstant> m33702a() {
        int i = this.f10932a.m33483i();
        final HashMap hashMap = new HashMap();
        new HashSet();
        for (int i2 = 0; i2 < i; i2++) {
            SsaInsn c = this.f10932a.m33491c(i2);
            if (!(c == null || c.mo33524j() == null)) {
                RegisterSpec l = c.m33522l();
                TypeBearer k = l.m33958k();
                if (k.mo33706g()) {
                    TypedConstant typedConstant = (TypedConstant) k;
                    if (c.mo33524j().m33916d() == 56) {
                        ArrayList<SsaInsn> d = this.f10932a.m33492c().get(c.m33526h().m33560i().nextSetBit(0)).m33567d();
                        c = d.get(d.size() - 1);
                    }
                    if (c.mo33535a()) {
                        boolean z = typedConstant instanceof CstString;
                    } else if (!this.f10932a.m33512a(l)) {
                        Integer num = (Integer) hashMap.get(typedConstant);
                        if (num == null) {
                            hashMap.put(typedConstant, 1);
                        } else {
                            hashMap.put(typedConstant, Integer.valueOf(num.intValue() + 1));
                        }
                    }
                }
            }
        }
        ArrayList<TypedConstant> arrayList = new ArrayList<>();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (((Integer) entry.getValue()).intValue() > 1) {
                arrayList.add(entry.getKey());
            }
        }
        Collections.sort(arrayList, new Comparator<Constant>() { // from class: com.android.dx.ssa.ConstCollector.1
            /* renamed from: a */
            public int compare(Constant constant, Constant constant2) {
                int intValue = ((Integer) hashMap.get(constant2)).intValue() - ((Integer) hashMap.get(constant)).intValue();
                return intValue == 0 ? constant.compareTo(constant2) : intValue;
            }

            @Override // java.util.Comparator
            public boolean equals(Object obj) {
                return obj == this;
            }
        });
        return arrayList;
    }

    /* renamed from: a */
    public final void m33699a(HashMap<TypedConstant, RegisterSpec> hashMap, int i) {
        final RegisterSpec registerSpec;
        new HashSet();
        ArrayList<SsaInsn>[] j = this.f10932a.m33482j();
        for (int i2 = 0; i2 < i; i2++) {
            SsaInsn c = this.f10932a.m33491c(i2);
            if (c != null) {
                final RegisterSpec l = c.m33522l();
                TypeBearer k = c.m33522l().m33958k();
                if (k.mo33706g() && (registerSpec = hashMap.get((TypedConstant) k)) != null && !this.f10932a.m33512a(l)) {
                    RegisterMapper registerMapper = new RegisterMapper() { // from class: com.android.dx.ssa.ConstCollector.2
                        @Override // com.android.p331dx.ssa.RegisterMapper
                        /* renamed from: a */
                        public int mo33451a() {
                            return ConstCollector.this.f10932a.m33483i();
                        }

                        @Override // com.android.p331dx.ssa.RegisterMapper
                        /* renamed from: a */
                        public RegisterSpec mo33450a(RegisterSpec registerSpec2) {
                            return registerSpec2.m33959j() == l.m33959j() ? registerSpec.m33976a(registerSpec2.m33961h()) : registerSpec2;
                        }
                    };
                    Iterator<SsaInsn> it = j[l.m33959j()].iterator();
                    while (it.hasNext()) {
                        SsaInsn next = it.next();
                        if (!next.mo33535a() || next.m33526h().m33552q().cardinality() <= 1) {
                            next.mo33527b(registerMapper);
                        }
                    }
                }
            }
        }
    }
}
