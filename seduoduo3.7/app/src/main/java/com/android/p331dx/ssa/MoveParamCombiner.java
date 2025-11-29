package com.android.p331dx.ssa;

import com.android.p331dx.rop.code.CstInsn;
import com.android.p331dx.rop.code.LocalItem;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.cst.CstInteger;
import com.android.p331dx.ssa.SsaInsn;
import java.util.HashSet;
import java.util.List;

/* renamed from: com.android.dx.ssa.MoveParamCombiner */
/* loaded from: classes.dex */
public class MoveParamCombiner {

    /* renamed from: a */
    public final SsaMethod f10986a;

    public MoveParamCombiner(SsaMethod ssaMethod) {
        this.f10986a = ssaMethod;
    }

    /* renamed from: a */
    public static void m33633a(SsaMethod ssaMethod) {
        new MoveParamCombiner(ssaMethod).m33637a();
    }

    /* renamed from: a */
    public final void m33637a() {
        final RegisterSpec[] registerSpecArr = new RegisterSpec[this.f10986a.m33484h()];
        final HashSet hashSet = new HashSet();
        this.f10986a.m33506a(new SsaInsn.Visitor() { // from class: com.android.dx.ssa.MoveParamCombiner.1
            @Override // com.android.p331dx.ssa.SsaInsn.Visitor
            /* renamed from: a */
            public void mo33413a(NormalSsaInsn normalSsaInsn) {
            }

            @Override // com.android.p331dx.ssa.SsaInsn.Visitor
            /* renamed from: a */
            public void mo33412a(PhiInsn phiInsn) {
            }

            @Override // com.android.p331dx.ssa.SsaInsn.Visitor
            /* renamed from: b */
            public void mo33410b(NormalSsaInsn normalSsaInsn) {
                if (normalSsaInsn.mo33524j().m33916d() == 3) {
                    int a = MoveParamCombiner.this.m33634a(normalSsaInsn);
                    RegisterSpec[] registerSpecArr2 = registerSpecArr;
                    if (registerSpecArr2[a] == null) {
                        registerSpecArr2[a] = normalSsaInsn.m33522l();
                        return;
                    }
                    final RegisterSpec registerSpec = registerSpecArr2[a];
                    final RegisterSpec l = normalSsaInsn.m33522l();
                    LocalItem h = registerSpec.m33961h();
                    LocalItem h2 = l.m33961h();
                    if (h == null) {
                        h = h2;
                    } else if (h2 != null && !h.equals(h2)) {
                        return;
                    }
                    MoveParamCombiner.this.f10986a.m33491c(registerSpec.m33959j()).m33532a(h);
                    RegisterMapper registerMapper = new RegisterMapper() { // from class: com.android.dx.ssa.MoveParamCombiner.1.1
                        @Override // com.android.p331dx.ssa.RegisterMapper
                        /* renamed from: a */
                        public int mo33451a() {
                            return MoveParamCombiner.this.f10986a.m33483i();
                        }

                        @Override // com.android.p331dx.ssa.RegisterMapper
                        /* renamed from: a */
                        public RegisterSpec mo33450a(RegisterSpec registerSpec2) {
                            return registerSpec2.m33959j() == l.m33959j() ? registerSpec : registerSpec2;
                        }
                    };
                    List<SsaInsn> d = MoveParamCombiner.this.f10986a.m33489d(l.m33959j());
                    for (int size = d.size() - 1; size >= 0; size--) {
                        d.get(size).mo33527b(registerMapper);
                    }
                    hashSet.add(normalSsaInsn);
                }
            }
        });
        this.f10986a.m33500a(hashSet);
    }

    /* renamed from: a */
    public final int m33634a(NormalSsaInsn normalSsaInsn) {
        return ((CstInteger) ((CstInsn) normalSsaInsn.mo33523k()).m34029o()).m33816r();
    }
}
