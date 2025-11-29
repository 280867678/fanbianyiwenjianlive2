package com.android.p331dx.ssa;

import com.android.p331dx.rop.code.LocalItem;
import com.android.p331dx.rop.code.PlainInsn;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.Rops;
import com.android.p331dx.rop.code.SourcePosition;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.ssa.PhiInsn;
import com.android.p331dx.ssa.SsaBasicBlock;
import com.android.p331dx.ssa.SsaInsn;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: com.android.dx.ssa.SsaRenamer */
/* loaded from: classes.dex */
public class SsaRenamer implements Runnable {

    /* renamed from: a */
    public final SsaMethod f11047a;

    /* renamed from: b */
    public int f11048b;

    /* renamed from: c */
    public final int f11049c;

    /* renamed from: d */
    public int f11050d;

    /* renamed from: e */
    public final RegisterSpec[][] f11051e;

    /* renamed from: f */
    public final ArrayList<LocalItem> f11052f;

    /* renamed from: com.android.dx.ssa.SsaRenamer$BlockRenamer */
    /* loaded from: classes.dex */
    private class BlockRenamer implements SsaInsn.Visitor {

        /* renamed from: a */
        public final SsaBasicBlock f11053a;

        /* renamed from: b */
        public final RegisterSpec[] f11054b;

        /* renamed from: c */
        public final HashSet<SsaInsn> f11055c = new HashSet<>();

        /* renamed from: d */
        public final HashMap<SsaInsn, SsaInsn> f11056d = new HashMap<>();

        /* renamed from: e */
        public final RenamingMapper f11057e = new RenamingMapper();

        /* renamed from: com.android.dx.ssa.SsaRenamer$BlockRenamer$RenamingMapper */
        /* loaded from: classes.dex */
        private class RenamingMapper extends RegisterMapper {
            public RenamingMapper() {
            }

            @Override // com.android.p331dx.ssa.RegisterMapper
            /* renamed from: a */
            public int mo33451a() {
                return SsaRenamer.this.f11048b;
            }

            @Override // com.android.p331dx.ssa.RegisterMapper
            /* renamed from: a */
            public RegisterSpec mo33450a(RegisterSpec registerSpec) {
                if (registerSpec == null) {
                    return null;
                }
                return registerSpec.m33967c(BlockRenamer.this.f11054b[registerSpec.m33959j()].m33959j());
            }
        }

        public BlockRenamer(SsaBasicBlock ssaBasicBlock) {
            this.f11053a = ssaBasicBlock;
            this.f11054b = SsaRenamer.this.f11051e[ssaBasicBlock.m33570c()];
            SsaRenamer.this.f11051e[ssaBasicBlock.m33570c()] = null;
        }

        /* renamed from: a */
        public void m33457a() {
            RegisterSpec[] registerSpecArr;
            this.f11053a.m33579a(this);
            m33453b();
            ArrayList<SsaInsn> d = this.f11053a.m33567d();
            boolean z = true;
            for (int size = d.size() - 1; size >= 0; size--) {
                SsaInsn ssaInsn = d.get(size);
                SsaInsn ssaInsn2 = this.f11056d.get(ssaInsn);
                if (ssaInsn2 != null) {
                    d.set(size, ssaInsn2);
                } else if (ssaInsn.mo33518p() && !this.f11055c.contains(ssaInsn)) {
                    d.remove(size);
                }
            }
            Iterator<SsaBasicBlock> it = this.f11053a.m33576b().iterator();
            while (it.hasNext()) {
                SsaBasicBlock next = it.next();
                if (next != this.f11053a) {
                    if (z) {
                        registerSpecArr = this.f11054b;
                    } else {
                        registerSpecArr = SsaRenamer.m33463b(this.f11054b);
                    }
                    SsaRenamer.this.f11051e[next.m33570c()] = registerSpecArr;
                    z = false;
                }
            }
        }

        @Override // com.android.p331dx.ssa.SsaInsn.Visitor
        /* renamed from: b */
        public void mo33410b(NormalSsaInsn normalSsaInsn) {
            normalSsaInsn.mo33527b(this.f11057e);
            m33455a((SsaInsn) normalSsaInsn);
        }

        /* renamed from: b */
        public final void m33453b() {
            PhiInsn.Visitor visitor = new PhiInsn.Visitor() { // from class: com.android.dx.ssa.SsaRenamer.BlockRenamer.1
                @Override // com.android.p331dx.ssa.PhiInsn.Visitor
                /* renamed from: a */
                public void mo33376a(PhiInsn phiInsn) {
                    int s = phiInsn.m33611s();
                    if (!SsaRenamer.this.m33467b(s)) {
                        RegisterSpec registerSpec = BlockRenamer.this.f11054b[s];
                        if (!SsaRenamer.this.m33462c(registerSpec.m33959j())) {
                            phiInsn.m33617a(registerSpec, BlockRenamer.this.f11053a);
                        }
                    }
                }
            };
            BitSet q = this.f11053a.m33552q();
            for (int nextSetBit = q.nextSetBit(0); nextSetBit >= 0; nextSetBit = q.nextSetBit(nextSetBit + 1)) {
                SsaRenamer.this.f11047a.m33492c().get(nextSetBit).m33581a(visitor);
            }
        }

        /* renamed from: a */
        public final void m33456a(int i, RegisterSpec registerSpec) {
            int j = registerSpec.m33959j();
            LocalItem h = registerSpec.m33961h();
            RegisterSpec[] registerSpecArr = this.f11054b;
            registerSpecArr[i] = registerSpec;
            for (int length = registerSpecArr.length - 1; length >= 0; length--) {
                if (j == this.f11054b[length].m33959j()) {
                    this.f11054b[length] = registerSpec;
                }
            }
            if (h != null) {
                SsaRenamer.this.m33473a(registerSpec);
                for (int length2 = this.f11054b.length - 1; length2 >= 0; length2--) {
                    RegisterSpec registerSpec2 = this.f11054b[length2];
                    if (j != registerSpec2.m33959j() && h.equals(registerSpec2.m33961h())) {
                        this.f11054b[length2] = registerSpec2.m33976a((LocalItem) null);
                    }
                }
            }
        }

        @Override // com.android.p331dx.ssa.SsaInsn.Visitor
        /* renamed from: a */
        public void mo33412a(PhiInsn phiInsn) {
            m33455a((SsaInsn) phiInsn);
        }

        @Override // com.android.p331dx.ssa.SsaInsn.Visitor
        /* renamed from: a */
        public void mo33413a(NormalSsaInsn normalSsaInsn) {
            RegisterSpec l = normalSsaInsn.m33522l();
            int j = l.m33959j();
            boolean z = false;
            int j2 = normalSsaInsn.mo33521m().get(0).m33959j();
            normalSsaInsn.mo33527b(this.f11057e);
            int j3 = normalSsaInsn.mo33521m().get(0).m33959j();
            LocalItem h = this.f11054b[j2].m33961h();
            LocalItem h2 = l.m33961h();
            if (h2 == null) {
                h2 = h;
            }
            LocalItem a = SsaRenamer.this.m33474a(j3);
            if (a == null || h2 == null || h2.equals(a)) {
                z = true;
            }
            RegisterSpec f = RegisterSpec.m33962f(j3, l.getType(), h2);
            if (!Optimizer.m33624b() || (z && SsaRenamer.m33464b(h2, h) && SsaRenamer.this.f11050d == 0)) {
                m33456a(j, f);
            } else if (z && h == null && SsaRenamer.this.f11050d == 0) {
                this.f11056d.put(normalSsaInsn, SsaInsn.m33533a(new PlainInsn(Rops.m33881h(f), SourcePosition.f10762a, (RegisterSpec) null, RegisterSpecList.m33946a(RegisterSpec.m33963e(f.m33959j(), f.getType(), h2))), this.f11053a));
                m33456a(j, f);
            } else {
                m33455a((SsaInsn) normalSsaInsn);
                this.f11055c.add(normalSsaInsn);
            }
        }

        /* renamed from: a */
        public void m33455a(SsaInsn ssaInsn) {
            RegisterSpec l = ssaInsn.m33522l();
            if (l != null) {
                int j = l.m33959j();
                if (!SsaRenamer.this.m33467b(j)) {
                    ssaInsn.m33534a(SsaRenamer.this.f11048b);
                    m33456a(j, ssaInsn.m33522l());
                    SsaRenamer.m33461c(SsaRenamer.this);
                }
            }
        }
    }

    public SsaRenamer(SsaMethod ssaMethod) {
        this.f11049c = ssaMethod.m33483i();
        this.f11047a = ssaMethod;
        this.f11048b = this.f11049c;
        this.f11050d = 0;
        this.f11051e = new RegisterSpec[ssaMethod.m33492c().size()];
        this.f11052f = new ArrayList<>();
        RegisterSpec[] registerSpecArr = new RegisterSpec[this.f11049c];
        for (int i = 0; i < this.f11049c; i++) {
            registerSpecArr[i] = RegisterSpec.m33978a(i, Type.f10906j);
        }
        this.f11051e[ssaMethod.m33488e()] = registerSpecArr;
    }

    /* renamed from: c */
    public static /* synthetic */ int m33461c(SsaRenamer ssaRenamer) {
        int i = ssaRenamer.f11048b;
        ssaRenamer.f11048b = i + 1;
        return i;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f11047a.m33508a(new SsaBasicBlock.Visitor() { // from class: com.android.dx.ssa.SsaRenamer.1
            @Override // com.android.p331dx.ssa.SsaBasicBlock.Visitor
            /* renamed from: a */
            public void mo33378a(SsaBasicBlock ssaBasicBlock, SsaBasicBlock ssaBasicBlock2) {
                new BlockRenamer(ssaBasicBlock).m33457a();
            }
        });
        this.f11047a.m33487e(this.f11048b);
        this.f11047a.m33478n();
    }

    /* renamed from: b */
    public static RegisterSpec[] m33463b(RegisterSpec[] registerSpecArr) {
        RegisterSpec[] registerSpecArr2 = new RegisterSpec[registerSpecArr.length];
        System.arraycopy(registerSpecArr, 0, registerSpecArr2, 0, registerSpecArr.length);
        return registerSpecArr2;
    }

    /* renamed from: c */
    public final boolean m33462c(int i) {
        return i < this.f11049c;
    }

    /* renamed from: b */
    public final boolean m33467b(int i) {
        return i < this.f11050d;
    }

    /* renamed from: b */
    public static boolean m33464b(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: a */
    public final LocalItem m33474a(int i) {
        if (i < this.f11052f.size()) {
            return this.f11052f.get(i);
        }
        return null;
    }

    /* renamed from: a */
    public final void m33473a(RegisterSpec registerSpec) {
        int j = registerSpec.m33959j();
        LocalItem h = registerSpec.m33961h();
        this.f11052f.ensureCapacity(j + 1);
        while (this.f11052f.size() <= j) {
            this.f11052f.add(null);
        }
        this.f11052f.set(j, h);
    }

    public SsaRenamer(SsaMethod ssaMethod, int i) {
        this(ssaMethod);
        this.f11050d = i;
    }
}
