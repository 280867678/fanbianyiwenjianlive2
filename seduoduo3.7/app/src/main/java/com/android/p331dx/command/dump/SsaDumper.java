package com.android.p331dx.command.dump;

import com.android.p331dx.p332cf.code.ConcreteMethod;
import com.android.p331dx.p332cf.code.Ropper;
import com.android.p331dx.p332cf.iface.Member;
import com.android.p331dx.p332cf.iface.Method;
import com.android.p331dx.rop.code.AccessFlags;
import com.android.p331dx.rop.code.DexTranslationAdvice;
import com.android.p331dx.rop.code.RopMethod;
import com.android.p331dx.ssa.Optimizer;
import com.android.p331dx.ssa.SsaBasicBlock;
import com.android.p331dx.ssa.SsaInsn;
import com.android.p331dx.ssa.SsaMethod;
import com.android.p331dx.util.ByteArray;
import com.android.p331dx.util.Hex;
import com.android.p331dx.util.IntList;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;

/* renamed from: com.android.dx.command.dump.SsaDumper */
/* loaded from: classes.dex */
public class SsaDumper extends BlockDumper {
    @Override // com.android.p331dx.command.dump.BlockDumper, com.android.p331dx.command.dump.BaseDumper, com.android.p331dx.p332cf.iface.ParseObserver
    /* renamed from: a */
    public void mo34600a(ByteArray byteArray, int i, String str, String str2, Member member) {
        if ((member instanceof Method) && m34605b(str) && (member.mo34645a() & 1280) == 0) {
            ConcreteMethod concreteMethod = new ConcreteMethod((Method) member, this.f9579l, true, true);
            DexTranslationAdvice dexTranslationAdvice = DexTranslationAdvice.f10485a;
            RopMethod a = Ropper.m34859a(concreteMethod, dexTranslationAdvice, this.f9579l.m34700m(), this.f9577j);
            SsaMethod ssaMethod = null;
            boolean h = AccessFlags.m34052h(concreteMethod.mo34645a());
            int a2 = BaseDumper.m34612a(concreteMethod, h);
            String str3 = this.f9576i.f9562f;
            if (str3 == null) {
                ssaMethod = Optimizer.m33626a(a, a2, h, true, dexTranslationAdvice, EnumSet.allOf(Optimizer.OptionalStep.class));
            } else if ("edge-split".equals(str3)) {
                ssaMethod = Optimizer.m33623b(a, a2, h, true, dexTranslationAdvice);
            } else if ("phi-placement".equals(this.f9576i.f9562f)) {
                ssaMethod = Optimizer.m33621c(a, a2, h, true, dexTranslationAdvice);
            } else if ("renaming".equals(this.f9576i.f9562f)) {
                ssaMethod = Optimizer.m33620d(a, a2, h, true, dexTranslationAdvice);
            } else if ("dead-code".equals(this.f9576i.f9562f)) {
                ssaMethod = Optimizer.m33627a(a, a2, h, true, dexTranslationAdvice);
            }
            StringBuilder sb = new StringBuilder((int) GSYVideoView.CHANGE_DELAY_TIME);
            sb.append("first ");
            sb.append(Hex.m33308e(ssaMethod.m33514a(ssaMethod.m33488e())));
            sb.append('\n');
            ArrayList arrayList = (ArrayList) ssaMethod.m33492c().clone();
            Collections.sort(arrayList, SsaBasicBlock.f11018a);
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    SsaBasicBlock ssaBasicBlock = (SsaBasicBlock) it.next();
                    sb.append("block ");
                    sb.append(Hex.m33308e(ssaBasicBlock.m33556m()));
                    sb.append('\n');
                    BitSet i2 = ssaBasicBlock.m33560i();
                    for (int nextSetBit = i2.nextSetBit(0); nextSetBit >= 0; nextSetBit = i2.nextSetBit(nextSetBit + 1)) {
                        sb.append("  pred ");
                        sb.append(Hex.m33308e(ssaMethod.m33514a(nextSetBit)));
                        sb.append('\n');
                    }
                    sb.append("  live in:" + ssaBasicBlock.m33564e());
                    sb.append("\n");
                    Iterator<SsaInsn> it2 = ssaBasicBlock.m33567d().iterator();
                    while (it2.hasNext()) {
                        sb.append("  ");
                        sb.append(it2.next().mo33264c());
                        sb.append('\n');
                    }
                    if (ssaBasicBlock.m33552q().cardinality() == 0) {
                        sb.append("  returns\n");
                    } else {
                        int l = ssaBasicBlock.m33557l();
                        IntList o = ssaBasicBlock.m33554o();
                        int size = o.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            sb.append("  next ");
                            sb.append(Hex.m33308e(o.get(i3)));
                            if (size != 1 && l == o.get(i3)) {
                                sb.append(" *");
                            }
                            sb.append('\n');
                        }
                    }
                    sb.append("  live out:" + ssaBasicBlock.m33563f());
                    sb.append("\n");
                } else {
                    this.f9580m = false;
                    mo34603a(byteArray, 0, byteArray.m33351c(), sb.toString());
                    this.f9580m = true;
                    return;
                }
            }
        }
    }
}
