package com.android.p331dx.rop.code;

import com.android.p331dx.util.Hex;
import com.android.p331dx.util.IntList;

/* renamed from: com.android.dx.rop.code.RopMethod */
/* loaded from: classes.dex */
public final class RopMethod {

    /* renamed from: a */
    public final BasicBlockList f10551a;

    /* renamed from: b */
    public final int f10552b;

    /* renamed from: c */
    public IntList[] f10553c;

    /* renamed from: d */
    public IntList f10554d;

    public RopMethod(BasicBlockList basicBlockList, int i) {
        if (basicBlockList == null) {
            throw new NullPointerException("blocks == null");
        } else if (i >= 0) {
            this.f10551a = basicBlockList;
            this.f10552b = i;
            this.f10553c = null;
            this.f10554d = null;
        } else {
            throw new IllegalArgumentException("firstLabel < 0");
        }
    }

    /* renamed from: a */
    public IntList m33910a(int i) {
        if (this.f10554d == null) {
            m33911a();
        }
        IntList intList = this.f10553c[i];
        if (intList != null) {
            return intList;
        }
        throw new RuntimeException("no such block: " + Hex.m33308e(i));
    }

    /* renamed from: b */
    public BasicBlockList m33909b() {
        return this.f10551a;
    }

    /* renamed from: c */
    public int m33908c() {
        return this.f10552b;
    }

    /* renamed from: a */
    public final void m33911a() {
        int s = this.f10551a.m33280s();
        IntList[] intListArr = new IntList[s];
        IntList intList = new IntList(10);
        int size = this.f10551a.size();
        for (int i = 0; i < size; i++) {
            BasicBlock basicBlock = this.f10551a.get(i);
            int a = basicBlock.mo33287a();
            IntList h = basicBlock.m34043h();
            int size2 = h.size();
            if (size2 == 0) {
                intList.m33300c(a);
            } else {
                for (int i2 = 0; i2 < size2; i2++) {
                    int i3 = h.get(i2);
                    IntList intList2 = intListArr[i3];
                    if (intList2 == null) {
                        intList2 = new IntList(10);
                        intListArr[i3] = intList2;
                    }
                    intList2.m33300c(a);
                }
            }
        }
        for (int i4 = 0; i4 < s; i4++) {
            IntList intList3 = intListArr[i4];
            if (intList3 != null) {
                intList3.m33289t();
                intList3.mo33273j();
            }
        }
        intList.m33289t();
        intList.mo33273j();
        int i5 = this.f10552b;
        if (intListArr[i5] == null) {
            intListArr[i5] = IntList.f11136b;
        }
        this.f10553c = intListArr;
        this.f10554d = intList;
    }
}
