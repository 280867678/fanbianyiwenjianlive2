package com.android.p331dx.ssa;

import com.android.p331dx.util.IntSet;
import java.util.ArrayList;
import java.util.BitSet;

/* renamed from: com.android.dx.ssa.DomFront */
/* loaded from: classes.dex */
public class DomFront {

    /* renamed from: a */
    public final SsaMethod f10941a;

    /* renamed from: b */
    public final ArrayList<SsaBasicBlock> f10942b;

    /* renamed from: c */
    public final DomInfo[] f10943c;

    /* renamed from: com.android.dx.ssa.DomFront$DomInfo */
    /* loaded from: classes.dex */
    public static class DomInfo {

        /* renamed from: a */
        public IntSet f10944a;

        /* renamed from: b */
        public int f10945b = -1;
    }

    public DomFront(SsaMethod ssaMethod) {
        this.f10941a = ssaMethod;
        this.f10942b = ssaMethod.m33492c();
        int size = this.f10942b.size();
        this.f10943c = new DomInfo[size];
        for (int i = 0; i < size; i++) {
            this.f10943c[i] = new DomInfo();
        }
    }

    /* renamed from: a */
    public final void m33690a() {
        int size = this.f10942b.size();
        for (int i = 0; i < size; i++) {
            int i2 = this.f10943c[i].f10945b;
            if (i2 != -1) {
                this.f10942b.get(i2).m33572b(this.f10942b.get(i));
            }
        }
    }

    /* renamed from: b */
    public final void m33689b() {
        int size = this.f10942b.size();
        for (int i = 0; i < size; i++) {
            DomInfo domInfo = this.f10943c[i];
            BitSet i2 = this.f10942b.get(i).m33560i();
            if (i2.cardinality() > 1) {
                for (int nextSetBit = i2.nextSetBit(0); nextSetBit >= 0; nextSetBit = i2.nextSetBit(nextSetBit + 1)) {
                    int i3 = nextSetBit;
                    while (i3 != domInfo.f10945b && i3 != -1) {
                        DomInfo domInfo2 = this.f10943c[i3];
                        if (domInfo2.f10944a.mo33277a(i)) {
                            break;
                        }
                        domInfo2.f10944a.add(i);
                        i3 = domInfo2.f10945b;
                    }
                }
            }
        }
    }

    /* renamed from: c */
    public DomInfo[] m33688c() {
        int size = this.f10942b.size();
        Dominators.m33684a(this.f10941a, this.f10943c, false);
        m33690a();
        for (int i = 0; i < size; i++) {
            this.f10943c[i].f10944a = SetFactory.m33591a(size);
        }
        m33689b();
        return this.f10943c;
    }
}
