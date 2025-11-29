package com.android.p331dx.ssa.back;

import com.android.p331dx.rop.code.BasicBlock;
import com.android.p331dx.rop.code.BasicBlockList;
import com.android.p331dx.rop.code.RopMethod;
import com.android.p331dx.util.IntList;
import java.util.BitSet;

/* renamed from: com.android.dx.ssa.back.IdenticalBlockCombiner */
/* loaded from: classes.dex */
public class IdenticalBlockCombiner {

    /* renamed from: a */
    public final RopMethod f11075a;

    /* renamed from: b */
    public final BasicBlockList f11076b;

    /* renamed from: c */
    public final BasicBlockList f11077c;

    public IdenticalBlockCombiner(RopMethod ropMethod) {
        this.f11075a = ropMethod;
        this.f11076b = this.f11075a.m33909b();
        this.f11077c = this.f11076b.m34034w();
    }

    /* renamed from: a */
    public RopMethod m33405a() {
        int size = this.f11076b.size();
        BitSet bitSet = new BitSet(this.f11076b.m33280s());
        for (int i = 0; i < size; i++) {
            BasicBlock basicBlock = this.f11076b.get(i);
            if (!bitSet.get(basicBlock.mo33287a())) {
                IntList a = this.f11075a.m33910a(basicBlock.mo33287a());
                int size2 = a.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    int i3 = a.get(i2);
                    BasicBlock h = this.f11076b.m34037h(i3);
                    if (!bitSet.get(i3) && h.m34043h().size() <= 1 && h.m34048c().m34020j().m33916d() != 55) {
                        IntList intList = new IntList();
                        for (int i4 = i2 + 1; i4 < size2; i4++) {
                            int i5 = a.get(i4);
                            BasicBlock h2 = this.f11076b.m34037h(i5);
                            if (h2.m34043h().size() == 1 && m33402a(h, h2)) {
                                intList.m33300c(i5);
                                bitSet.set(i5);
                            }
                        }
                        m33404a(i3, intList);
                    }
                }
            }
        }
        for (int i6 = size - 1; i6 >= 0; i6--) {
            if (bitSet.get(this.f11077c.get(i6).mo33287a())) {
                this.f11077c.m34040a(i6, (BasicBlock) null);
            }
        }
        this.f11077c.mo33282q();
        this.f11077c.mo33273j();
        return new RopMethod(this.f11077c, this.f11075a.m33908c());
    }

    /* renamed from: a */
    public static boolean m33402a(BasicBlock basicBlock, BasicBlock basicBlock2) {
        return basicBlock.m34047d().m34007a(basicBlock2.m34047d());
    }

    /* renamed from: a */
    public final void m33404a(int i, IntList intList) {
        int size = intList.size();
        for (int i2 = 0; i2 < size; i2++) {
            int i3 = intList.get(i2);
            IntList a = this.f11075a.m33910a(this.f11076b.m34037h(i3).mo33287a());
            int size2 = a.size();
            for (int i4 = 0; i4 < size2; i4++) {
                m33403a(this.f11077c.m34037h(a.get(i4)), i3, i);
            }
        }
    }

    /* renamed from: a */
    public final void m33403a(BasicBlock basicBlock, int i, int i2) {
        IntList r = basicBlock.m34043h().m33291r();
        r.m33299c(r.m33296f(i), i2);
        int f = basicBlock.m34045f();
        if (f != i) {
            i2 = f;
        }
        r.mo33273j();
        BasicBlock basicBlock2 = new BasicBlock(basicBlock.mo33287a(), basicBlock.m34047d(), r, i2);
        BasicBlockList basicBlockList = this.f11077c;
        basicBlockList.m34040a(basicBlockList.m33284f(basicBlock.mo33287a()), basicBlock2);
    }
}
