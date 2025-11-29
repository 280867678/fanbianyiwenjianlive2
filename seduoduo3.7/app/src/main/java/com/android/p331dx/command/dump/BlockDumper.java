package com.android.p331dx.command.dump;

import com.android.p331dx.p332cf.code.BasicBlocker;
import com.android.p331dx.p332cf.code.ByteBlock;
import com.android.p331dx.p332cf.code.ByteBlockList;
import com.android.p331dx.p332cf.code.ByteCatchList;
import com.android.p331dx.p332cf.code.BytecodeArray;
import com.android.p331dx.p332cf.code.ConcreteMethod;
import com.android.p331dx.p332cf.code.Ropper;
import com.android.p331dx.p332cf.direct.CodeObserver;
import com.android.p331dx.p332cf.direct.DirectClassFile;
import com.android.p331dx.p332cf.iface.Member;
import com.android.p331dx.p332cf.iface.Method;
import com.android.p331dx.rop.code.AccessFlags;
import com.android.p331dx.rop.code.BasicBlock;
import com.android.p331dx.rop.code.BasicBlockList;
import com.android.p331dx.rop.code.DexTranslationAdvice;
import com.android.p331dx.rop.code.InsnList;
import com.android.p331dx.rop.code.RopMethod;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.ssa.Optimizer;
import com.android.p331dx.util.ByteArray;
import com.android.p331dx.util.Hex;
import com.android.p331dx.util.IntList;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;

/* renamed from: com.android.dx.command.dump.BlockDumper */
/* loaded from: classes.dex */
public class BlockDumper extends BaseDumper {

    /* renamed from: k */
    public final boolean f9578k;

    /* renamed from: l */
    public DirectClassFile f9579l;

    /* renamed from: m */
    public boolean f9580m;

    /* renamed from: n */
    public boolean f9581n;

    /* renamed from: o */
    public final boolean f9582o;

    @Override // com.android.p331dx.command.dump.BaseDumper, com.android.p331dx.p332cf.iface.ParseObserver
    /* renamed from: a */
    public void mo34604a(int i) {
        if (!this.f9580m) {
            super.mo34604a(i);
        }
    }

    /* renamed from: b */
    public boolean m34605b(String str) {
        String str2 = this.f9576i.f9567k;
        return str2 == null || str2.equals(str);
    }

    /* renamed from: b */
    public final void m34606b(ConcreteMethod concreteMethod) {
        DexTranslationAdvice dexTranslationAdvice = DexTranslationAdvice.f10485a;
        ByteArray b = concreteMethod.m34958g().m34967b();
        RopMethod a = Ropper.m34859a(concreteMethod, dexTranslationAdvice, this.f9579l.m34700m(), this.f9577j);
        StringBuilder sb = new StringBuilder((int) GSYVideoView.CHANGE_DELAY_TIME);
        if (this.f9582o) {
            boolean h = AccessFlags.m34052h(concreteMethod.mo34645a());
            a = Optimizer.m33619e(a, BaseDumper.m34612a(concreteMethod, h), h, true, dexTranslationAdvice);
        }
        BasicBlockList b2 = a.m33909b();
        int[] r = b2.m33281r();
        sb.append("first " + Hex.m33308e(a.m33908c()) + "\n");
        for (int i : r) {
            BasicBlock basicBlock = b2.get(b2.m33284f(i));
            sb.append("block ");
            sb.append(Hex.m33308e(i));
            sb.append("\n");
            IntList a2 = a.m33910a(i);
            int size = a2.size();
            for (int i2 = 0; i2 < size; i2++) {
                sb.append("  pred ");
                sb.append(Hex.m33308e(a2.get(i2)));
                sb.append("\n");
            }
            InsnList d = basicBlock.m34047d();
            int size2 = d.size();
            for (int i3 = 0; i3 < size2; i3++) {
                d.get(i3);
                sb.append("  ");
                sb.append(d.get(i3).mo33264c());
                sb.append("\n");
            }
            IntList h2 = basicBlock.m34043h();
            int size3 = h2.size();
            if (size3 == 0) {
                sb.append("  returns\n");
            } else {
                int f = basicBlock.m34045f();
                for (int i4 = 0; i4 < size3; i4++) {
                    int i5 = h2.get(i4);
                    sb.append("  next ");
                    sb.append(Hex.m33308e(i5));
                    if (size3 != 1 && i5 == f) {
                        sb.append(" *");
                    }
                    sb.append("\n");
                }
            }
        }
        this.f9580m = false;
        mo34603a(b, 0, b.m33351c(), sb.toString());
        this.f9580m = true;
    }

    @Override // com.android.p331dx.command.dump.BaseDumper, com.android.p331dx.p332cf.iface.ParseObserver
    /* renamed from: a */
    public void mo34603a(ByteArray byteArray, int i, int i2, String str) {
        if (!this.f9580m) {
            super.mo34603a(byteArray, i, i2, str);
        }
    }

    @Override // com.android.p331dx.command.dump.BaseDumper, com.android.p331dx.p332cf.iface.ParseObserver
    /* renamed from: a */
    public void mo34602a(ByteArray byteArray, int i, String str, String str2) {
        if (str2.indexOf(40) >= 0 && m34605b(str)) {
            this.f9580m = false;
            if (this.f9581n) {
                this.f9581n = false;
            } else {
                mo34603a(byteArray, i, 0, "\n");
            }
            mo34603a(byteArray, i, 0, "method " + str + " " + str2);
            this.f9580m = true;
        }
    }

    @Override // com.android.p331dx.command.dump.BaseDumper, com.android.p331dx.p332cf.iface.ParseObserver
    /* renamed from: a */
    public void mo34600a(ByteArray byteArray, int i, String str, String str2, Member member) {
        if ((member instanceof Method) && m34605b(str) && (member.mo34645a() & 1280) == 0) {
            ConcreteMethod concreteMethod = new ConcreteMethod((Method) member, this.f9579l, true, true);
            if (this.f9578k) {
                m34606b(concreteMethod);
            } else {
                m34607a(concreteMethod);
            }
        }
    }

    /* renamed from: a */
    public final void m34607a(ConcreteMethod concreteMethod) {
        BytecodeArray g = concreteMethod.m34958g();
        ByteArray b = g.m34967b();
        ByteBlockList a = BasicBlocker.m35000a(concreteMethod);
        int size = a.size();
        CodeObserver codeObserver = new CodeObserver(b, this);
        this.f9580m = false;
        int i = 0;
        int i2 = 0;
        while (i < size) {
            ByteBlock byteBlock = a.get(i);
            int d = byteBlock.m34989d();
            int c = byteBlock.m34990c();
            if (i2 < d) {
                mo34603a(b, i2, d - i2, "dead code " + Hex.m33308e(i2) + ".." + Hex.m33308e(d));
            }
            mo34603a(b, d, 0, "block " + Hex.m33308e(byteBlock.mo33287a()) + ": " + Hex.m33308e(d) + ".." + Hex.m33308e(c));
            mo34604a(1);
            while (d < c) {
                int a2 = g.m34970a(d, codeObserver);
                codeObserver.mo34728a(d);
                d += a2;
            }
            IntList e = byteBlock.m34988e();
            int size2 = e.size();
            if (size2 == 0) {
                mo34603a(b, c, 0, "returns");
            } else {
                for (int i3 = 0; i3 < size2; i3++) {
                    int i4 = e.get(i3);
                    mo34603a(b, c, 0, "next " + Hex.m33308e(i4));
                }
            }
            ByteCatchList b2 = byteBlock.m34991b();
            int size3 = b2.size();
            for (int i5 = 0; i5 < size3; i5++) {
                ByteCatchList.Item item = b2.get(i5);
                CstType b3 = item.m34976b();
                StringBuilder sb = new StringBuilder();
                sb.append("catch ");
                sb.append(b3 == CstType.f10819b ? "<any>" : b3.mo33264c());
                sb.append(" -> ");
                sb.append(Hex.m33308e(item.m34975c()));
                mo34603a(b, c, 0, sb.toString());
            }
            mo34604a(-1);
            i++;
            i2 = c;
        }
        int c2 = b.m33351c();
        if (i2 < c2) {
            mo34603a(b, i2, c2 - i2, "dead code " + Hex.m33308e(i2) + ".." + Hex.m33308e(c2));
        }
        this.f9580m = true;
    }
}
