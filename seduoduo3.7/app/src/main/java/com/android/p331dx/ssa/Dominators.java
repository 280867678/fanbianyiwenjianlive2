package com.android.p331dx.ssa;

import com.android.p331dx.ssa.DomFront;
import com.android.p331dx.ssa.SsaBasicBlock;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashSet;

/* renamed from: com.android.dx.ssa.Dominators */
/* loaded from: classes.dex */
public final class Dominators {

    /* renamed from: a */
    public final boolean f10946a;

    /* renamed from: b */
    public final SsaMethod f10947b;

    /* renamed from: c */
    public final ArrayList<SsaBasicBlock> f10948c;

    /* renamed from: d */
    public final DFSInfo[] f10949d;

    /* renamed from: e */
    public final ArrayList<SsaBasicBlock> f10950e = new ArrayList<>();

    /* renamed from: f */
    public final DomFront.DomInfo[] f10951f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.android.dx.ssa.Dominators$DFSInfo */
    /* loaded from: classes.dex */
    public static final class DFSInfo {

        /* renamed from: a */
        public int f10952a;

        /* renamed from: b */
        public SsaBasicBlock f10953b;

        /* renamed from: c */
        public SsaBasicBlock f10954c;

        /* renamed from: d */
        public SsaBasicBlock f10955d;

        /* renamed from: e */
        public ArrayList<SsaBasicBlock> f10956e = new ArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.android.dx.ssa.Dominators$DfsWalker */
    /* loaded from: classes.dex */
    public class DfsWalker implements SsaBasicBlock.Visitor {

        /* renamed from: a */
        public int f10957a;

        public DfsWalker() {
            this.f10957a = 0;
        }

        @Override // com.android.p331dx.ssa.SsaBasicBlock.Visitor
        /* renamed from: a */
        public void mo33378a(SsaBasicBlock ssaBasicBlock, SsaBasicBlock ssaBasicBlock2) {
            DFSInfo dFSInfo = new DFSInfo();
            int i = this.f10957a + 1;
            this.f10957a = i;
            dFSInfo.f10952a = i;
            dFSInfo.f10954c = ssaBasicBlock;
            dFSInfo.f10953b = ssaBasicBlock2;
            Dominators.this.f10950e.add(ssaBasicBlock);
            Dominators.this.f10949d[ssaBasicBlock.m33570c()] = dFSInfo;
        }
    }

    public Dominators(SsaMethod ssaMethod, DomFront.DomInfo[] domInfoArr, boolean z) {
        this.f10947b = ssaMethod;
        this.f10951f = domInfoArr;
        this.f10946a = z;
        this.f10948c = ssaMethod.m33492c();
        this.f10949d = new DFSInfo[this.f10948c.size() + 2];
    }

    /* renamed from: c */
    public final BitSet m33681c(SsaBasicBlock ssaBasicBlock) {
        if (this.f10946a) {
            return ssaBasicBlock.m33552q();
        }
        return ssaBasicBlock.m33560i();
    }

    /* renamed from: a */
    public static Dominators m33684a(SsaMethod ssaMethod, DomFront.DomInfo[] domInfoArr, boolean z) {
        Dominators dominators = new Dominators(ssaMethod, domInfoArr, z);
        dominators.m33687a();
        return dominators;
    }

    /* renamed from: b */
    public final SsaBasicBlock m33682b(SsaBasicBlock ssaBasicBlock) {
        DFSInfo dFSInfo = this.f10949d[ssaBasicBlock.m33570c()];
        if (dFSInfo.f10955d == null) {
            return ssaBasicBlock;
        }
        m33685a(ssaBasicBlock);
        return dFSInfo.f10954c;
    }

    /* renamed from: a */
    public final void m33685a(SsaBasicBlock ssaBasicBlock) {
        if (this.f10949d[this.f10949d[ssaBasicBlock.m33570c()].f10955d.m33570c()].f10955d != null) {
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            arrayList.add(ssaBasicBlock);
            while (!arrayList.isEmpty()) {
                int size = arrayList.size() - 1;
                DFSInfo dFSInfo = this.f10949d[((SsaBasicBlock) arrayList.get(size)).m33570c()];
                SsaBasicBlock ssaBasicBlock2 = dFSInfo.f10955d;
                DFSInfo dFSInfo2 = this.f10949d[ssaBasicBlock2.m33570c()];
                if (!hashSet.add(ssaBasicBlock2) || dFSInfo2.f10955d == null) {
                    arrayList.remove(size);
                    if (dFSInfo2.f10955d != null) {
                        SsaBasicBlock ssaBasicBlock3 = dFSInfo2.f10954c;
                        if (this.f10949d[ssaBasicBlock3.m33570c()].f10952a < this.f10949d[dFSInfo.f10954c.m33570c()].f10952a) {
                            dFSInfo.f10954c = ssaBasicBlock3;
                        }
                        dFSInfo.f10955d = dFSInfo2.f10955d;
                    }
                } else {
                    arrayList.add(ssaBasicBlock2);
                }
            }
        }
    }

    /* renamed from: a */
    public final void m33687a() {
        int i;
        int i2;
        SsaBasicBlock f = this.f10946a ? this.f10947b.m33486f() : this.f10947b.m33490d();
        if (f != null) {
            this.f10950e.add(f);
            this.f10951f[f.m33570c()].f10945b = f.m33570c();
        }
        this.f10947b.m33499a(this.f10946a, new DfsWalker());
        int size = this.f10950e.size() - 1;
        int i3 = size;
        while (true) {
            if (i3 >= 2) {
                SsaBasicBlock ssaBasicBlock = this.f10950e.get(i3);
                DFSInfo dFSInfo = this.f10949d[ssaBasicBlock.m33570c()];
                BitSet c = m33681c(ssaBasicBlock);
                for (int nextSetBit = c.nextSetBit(0); nextSetBit >= 0; nextSetBit = c.nextSetBit(nextSetBit + 1)) {
                    SsaBasicBlock ssaBasicBlock2 = this.f10948c.get(nextSetBit);
                    if (this.f10949d[ssaBasicBlock2.m33570c()] != null && (i2 = this.f10949d[m33682b(ssaBasicBlock2).m33570c()].f10952a) < dFSInfo.f10952a) {
                        dFSInfo.f10952a = i2;
                    }
                }
                this.f10949d[this.f10950e.get(dFSInfo.f10952a).m33570c()].f10956e.add(ssaBasicBlock);
                SsaBasicBlock ssaBasicBlock3 = dFSInfo.f10953b;
                dFSInfo.f10955d = ssaBasicBlock3;
                ArrayList<SsaBasicBlock> arrayList = this.f10949d[ssaBasicBlock3.m33570c()].f10956e;
                while (!arrayList.isEmpty()) {
                    SsaBasicBlock remove = arrayList.remove(arrayList.size() - 1);
                    SsaBasicBlock b = m33682b(remove);
                    if (this.f10949d[b.m33570c()].f10952a < this.f10949d[remove.m33570c()].f10952a) {
                        this.f10951f[remove.m33570c()].f10945b = b.m33570c();
                    } else {
                        this.f10951f[remove.m33570c()].f10945b = dFSInfo.f10953b.m33570c();
                    }
                }
                i3--;
            }
        }
        for (i = 2; i <= size; i++) {
            SsaBasicBlock ssaBasicBlock4 = this.f10950e.get(i);
            if (this.f10951f[ssaBasicBlock4.m33570c()].f10945b != this.f10950e.get(this.f10949d[ssaBasicBlock4.m33570c()].f10952a).m33570c()) {
                DomFront.DomInfo domInfo = this.f10951f[ssaBasicBlock4.m33570c()];
                DomFront.DomInfo[] domInfoArr = this.f10951f;
                domInfo.f10945b = domInfoArr[domInfoArr[ssaBasicBlock4.m33570c()].f10945b].f10945b;
            }
        }
    }
}
