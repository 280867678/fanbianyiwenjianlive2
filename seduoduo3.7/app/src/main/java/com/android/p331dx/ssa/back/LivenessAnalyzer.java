package com.android.p331dx.ssa.back;

import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.ssa.PhiInsn;
import com.android.p331dx.ssa.SsaBasicBlock;
import com.android.p331dx.ssa.SsaInsn;
import com.android.p331dx.ssa.SsaMethod;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.android.dx.ssa.back.LivenessAnalyzer */
/* loaded from: classes.dex */
public class LivenessAnalyzer {

    /* renamed from: a */
    public final BitSet f11079a;

    /* renamed from: b */
    public final BitSet f11080b;

    /* renamed from: c */
    public final int f11081c;

    /* renamed from: d */
    public final SsaMethod f11082d;

    /* renamed from: e */
    public final InterferenceGraph f11083e;

    /* renamed from: f */
    public SsaBasicBlock f11084f;

    /* renamed from: g */
    public int f11085g;

    /* renamed from: h */
    public NextFunction f11086h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.dx.ssa.back.LivenessAnalyzer$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C27921 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f11087a = new int[NextFunction.values().length];

        static {
            try {
                f11087a[NextFunction.LIVE_IN_AT_STATEMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11087a[NextFunction.LIVE_OUT_AT_STATEMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11087a[NextFunction.LIVE_OUT_AT_BLOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.android.dx.ssa.back.LivenessAnalyzer$NextFunction */
    /* loaded from: classes.dex */
    public enum NextFunction {
        LIVE_IN_AT_STATEMENT,
        LIVE_OUT_AT_STATEMENT,
        LIVE_OUT_AT_BLOCK,
        DONE
    }

    public LivenessAnalyzer(SsaMethod ssaMethod, int i, InterferenceGraph interferenceGraph) {
        int size = ssaMethod.m33492c().size();
        this.f11082d = ssaMethod;
        this.f11081c = i;
        this.f11079a = new BitSet(size);
        this.f11080b = new BitSet(size);
        this.f11083e = interferenceGraph;
    }

    /* renamed from: a */
    public static InterferenceGraph m33397a(SsaMethod ssaMethod) {
        int i = ssaMethod.m33483i();
        InterferenceGraph interferenceGraph = new InterferenceGraph(i);
        for (int i2 = 0; i2 < i; i2++) {
            new LivenessAnalyzer(ssaMethod, i2, interferenceGraph).m33391e();
        }
        m33396a(ssaMethod, interferenceGraph);
        return interferenceGraph;
    }

    /* renamed from: b */
    public final void m33394b() {
        int i = this.f11085g;
        if (i == 0) {
            this.f11084f.m33587a(this.f11081c);
            this.f11080b.or(this.f11084f.m33560i());
            return;
        }
        this.f11085g = i - 1;
        this.f11086h = NextFunction.LIVE_OUT_AT_STATEMENT;
    }

    /* renamed from: c */
    public final void m33393c() {
        if (!this.f11079a.get(this.f11084f.m33570c())) {
            this.f11079a.set(this.f11084f.m33570c());
            this.f11084f.m33575b(this.f11081c);
            this.f11085g = this.f11084f.m33567d().size() - 1;
            this.f11086h = NextFunction.LIVE_OUT_AT_STATEMENT;
        }
    }

    /* renamed from: d */
    public final void m33392d() {
        SsaInsn ssaInsn = this.f11084f.m33567d().get(this.f11085g);
        RegisterSpec l = ssaInsn.m33522l();
        if (!ssaInsn.m33528b(this.f11081c)) {
            if (l != null) {
                this.f11083e.m33400a(this.f11081c, l.m33959j());
            }
            this.f11086h = NextFunction.LIVE_IN_AT_STATEMENT;
        }
    }

    /* renamed from: e */
    public void m33391e() {
        for (SsaInsn ssaInsn : this.f11082d.m33489d(this.f11081c)) {
            this.f11086h = NextFunction.DONE;
            if (ssaInsn instanceof PhiInsn) {
                for (SsaBasicBlock ssaBasicBlock : ((PhiInsn) ssaInsn).m33618a(this.f11081c, this.f11082d)) {
                    this.f11084f = ssaBasicBlock;
                    this.f11086h = NextFunction.LIVE_OUT_AT_BLOCK;
                    m33398a();
                }
            } else {
                this.f11084f = ssaInsn.m33526h();
                this.f11085g = this.f11084f.m33567d().indexOf(ssaInsn);
                if (this.f11085g >= 0) {
                    this.f11086h = NextFunction.LIVE_IN_AT_STATEMENT;
                    m33398a();
                } else {
                    throw new RuntimeException("insn not found in it's own block");
                }
            }
        }
        while (true) {
            int nextSetBit = this.f11080b.nextSetBit(0);
            if (nextSetBit >= 0) {
                this.f11084f = this.f11082d.m33492c().get(nextSetBit);
                this.f11080b.clear(nextSetBit);
                this.f11086h = NextFunction.LIVE_OUT_AT_BLOCK;
                m33398a();
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public final void m33398a() {
        while (true) {
            NextFunction nextFunction = this.f11086h;
            if (nextFunction != NextFunction.DONE) {
                int i = C27921.f11087a[nextFunction.ordinal()];
                if (i == 1) {
                    this.f11086h = NextFunction.DONE;
                    m33394b();
                } else if (i == 2) {
                    this.f11086h = NextFunction.DONE;
                    m33392d();
                } else if (i == 3) {
                    this.f11086h = NextFunction.DONE;
                    m33393c();
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public static void m33396a(SsaMethod ssaMethod, InterferenceGraph interferenceGraph) {
        Iterator<SsaBasicBlock> it = ssaMethod.m33492c().iterator();
        while (it.hasNext()) {
            List<SsaInsn> h = it.next().m33561h();
            int size = h.size();
            for (int i = 0; i < size; i++) {
                for (int i2 = 0; i2 < size; i2++) {
                    if (i != i2) {
                        SsaInsn ssaInsn = h.get(i);
                        SsaInsn ssaInsn2 = h.get(i2);
                        m33395a(interferenceGraph, ssaInsn.m33522l(), ssaInsn2.mo33521m());
                        m33395a(interferenceGraph, ssaInsn2.m33522l(), ssaInsn.mo33521m());
                        interferenceGraph.m33400a(ssaInsn.m33522l().m33959j(), ssaInsn2.m33522l().m33959j());
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static void m33395a(InterferenceGraph interferenceGraph, RegisterSpec registerSpec, RegisterSpecList registerSpecList) {
        int j = registerSpec.m33959j();
        for (int i = 0; i < registerSpecList.size(); i++) {
            interferenceGraph.m33400a(j, registerSpecList.get(i).m33959j());
        }
    }
}
