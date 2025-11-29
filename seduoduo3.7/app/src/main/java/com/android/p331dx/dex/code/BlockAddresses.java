package com.android.p331dx.dex.code;

import com.android.p331dx.rop.code.BasicBlock;
import com.android.p331dx.rop.code.BasicBlockList;
import com.android.p331dx.rop.code.RopMethod;
import com.android.p331dx.rop.code.SourcePosition;

/* renamed from: com.android.dx.dex.code.BlockAddresses */
/* loaded from: classes.dex */
public final class BlockAddresses {

    /* renamed from: a */
    public final CodeAddress[] f9616a;

    /* renamed from: b */
    public final CodeAddress[] f9617b;

    /* renamed from: c */
    public final CodeAddress[] f9618c;

    public BlockAddresses(RopMethod ropMethod) {
        int s = ropMethod.m33909b().m33280s();
        this.f9616a = new CodeAddress[s];
        this.f9617b = new CodeAddress[s];
        this.f9618c = new CodeAddress[s];
        m34572a(ropMethod);
    }

    /* renamed from: a */
    public CodeAddress m34574a(int i) {
        return this.f9616a[i];
    }

    /* renamed from: b */
    public CodeAddress m34571b(BasicBlock basicBlock) {
        return this.f9617b[basicBlock.mo33287a()];
    }

    /* renamed from: c */
    public CodeAddress m34570c(BasicBlock basicBlock) {
        return this.f9616a[basicBlock.mo33287a()];
    }

    /* renamed from: a */
    public CodeAddress m34573a(BasicBlock basicBlock) {
        return this.f9618c[basicBlock.mo33287a()];
    }

    /* renamed from: a */
    public final void m34572a(RopMethod ropMethod) {
        BasicBlockList b = ropMethod.m33909b();
        int size = b.size();
        for (int i = 0; i < size; i++) {
            BasicBlock basicBlock = b.get(i);
            int a = basicBlock.mo33287a();
            this.f9616a[a] = new CodeAddress(basicBlock.m34047d().get(0).m34019k());
            SourcePosition k = basicBlock.m34046e().m34019k();
            this.f9617b[a] = new CodeAddress(k);
            this.f9618c[a] = new CodeAddress(k);
        }
    }
}
