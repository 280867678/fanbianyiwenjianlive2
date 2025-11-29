package com.android.p331dx.command.dump;

import com.android.p331dx.dex.DexOptions;
import com.android.p331dx.p332cf.code.ConcreteMethod;
import com.android.p331dx.p332cf.code.Ropper;
import com.android.p331dx.p332cf.direct.DirectClassFile;
import com.android.p331dx.p332cf.iface.Member;
import com.android.p331dx.p332cf.iface.Method;
import com.android.p331dx.p332cf.iface.ParseObserver;
import com.android.p331dx.rop.code.AccessFlags;
import com.android.p331dx.rop.code.BasicBlock;
import com.android.p331dx.rop.code.BasicBlockList;
import com.android.p331dx.rop.code.DexTranslationAdvice;
import com.android.p331dx.rop.code.RopMethod;
import com.android.p331dx.ssa.Optimizer;
import com.android.p331dx.util.ByteArray;
import com.android.p331dx.util.Hex;
import com.android.p331dx.util.IntList;
import java.io.PrintStream;

/* renamed from: com.android.dx.command.dump.DotDumper */
/* loaded from: classes.dex */
public class DotDumper implements ParseObserver {

    /* renamed from: a */
    public DirectClassFile f9583a;

    /* renamed from: b */
    public final boolean f9584b;

    /* renamed from: c */
    public final Args f9585c;

    /* renamed from: d */
    public final DexOptions f9586d;

    @Override // com.android.p331dx.p332cf.iface.ParseObserver
    /* renamed from: a */
    public void mo34604a(int i) {
    }

    @Override // com.android.p331dx.p332cf.iface.ParseObserver
    /* renamed from: a */
    public void mo34603a(ByteArray byteArray, int i, int i2, String str) {
    }

    @Override // com.android.p331dx.p332cf.iface.ParseObserver
    /* renamed from: a */
    public void mo34602a(ByteArray byteArray, int i, String str, String str2) {
    }

    /* renamed from: a */
    public boolean m34601a(String str) {
        String str2 = this.f9585c.f9567k;
        return str2 == null || str2.equals(str);
    }

    @Override // com.android.p331dx.p332cf.iface.ParseObserver
    /* renamed from: a */
    public void mo34600a(ByteArray byteArray, int i, String str, String str2, Member member) {
        if ((member instanceof Method) && m34601a(str)) {
            ConcreteMethod concreteMethod = new ConcreteMethod((Method) member, this.f9583a, true, true);
            DexTranslationAdvice dexTranslationAdvice = DexTranslationAdvice.f10485a;
            RopMethod a = Ropper.m34859a(concreteMethod, dexTranslationAdvice, this.f9583a.m34700m(), this.f9586d);
            if (this.f9584b) {
                boolean h = AccessFlags.m34052h(concreteMethod.mo34645a());
                a = Optimizer.m33619e(a, BaseDumper.m34612a(concreteMethod, h), h, true, dexTranslationAdvice);
            }
            PrintStream printStream = System.out;
            printStream.println("digraph " + str + "{");
            PrintStream printStream2 = System.out;
            printStream2.println("\tfirst -> n" + Hex.m33308e(a.m33908c()) + ";");
            BasicBlockList b = a.m33909b();
            int size = b.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                BasicBlock basicBlock = b.get(i3);
                int a2 = basicBlock.mo33287a();
                IntList h2 = basicBlock.m34043h();
                if (h2.size() == 0) {
                    PrintStream printStream3 = System.out;
                    printStream3.println("\tn" + Hex.m33308e(a2) + " -> returns;");
                } else if (h2.size() == 1) {
                    PrintStream printStream4 = System.out;
                    printStream4.println("\tn" + Hex.m33308e(a2) + " -> n" + Hex.m33308e(h2.get(i2)) + ";");
                } else {
                    PrintStream printStream5 = System.out;
                    printStream5.print("\tn" + Hex.m33308e(a2) + " -> {");
                    for (int i4 = 0; i4 < h2.size(); i4++) {
                        int i5 = h2.get(i4);
                        if (i5 != basicBlock.m34045f()) {
                            PrintStream printStream6 = System.out;
                            printStream6.print(" n" + Hex.m33308e(i5) + " ");
                        }
                    }
                    System.out.println("};");
                    PrintStream printStream7 = System.out;
                    printStream7.println("\tn" + Hex.m33308e(a2) + " -> n" + Hex.m33308e(basicBlock.m34045f()) + " [label=\"primary\"];");
                }
                i3++;
                i2 = 0;
            }
            System.out.println("}");
        }
    }
}
