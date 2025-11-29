package com.duoduo.ui.widgets;

import a.b.a.g0;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.k1.a;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: ItemDragHelperCallback.java */
/* loaded from: classes.dex */
public class i extends a.f {
    /* renamed from: ًًٌٌَََََُِِِّْٕٖٕٖٖٜٚٓٗٞٝٛٔٝٗ٘٘ٙٓ٘ٝٓٗٛٙ  reason: not valid java name and contains not printable characters */
    private static int m3761(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 844733774;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٍٍََُِِّّّْْٕٖٜٖٜ٘ٙٔٚٚٔٝٙٞ٘ٛٚٓ٘ٛٝٙٔ  reason: not valid java name and contains not printable characters */
    private static String m3762(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 18282));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 3726));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 60147));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void b(RecyclerView.d0 d0Var, int i2) {
    }

    public boolean b(@g0 RecyclerView recyclerView, RecyclerView.d0 d0Var, RecyclerView.d0 d0Var2) {
        if (d0Var.h() != d0Var2.h() || d0Var.f() <= 3 || d0Var2.f() <= 3 || d0Var.h() != 1) {
            return false;
        }
        recyclerView.getAdapter().e(d0Var.f(), d0Var2.f());
        return true;
    }

    public int c(@g0 RecyclerView recyclerView, RecyclerView.d0 d0Var) {
        if (d0Var.h() != 1 || d0Var.f() <= 3) {
            return a.f.d(0, 0);
        }
        return a.f.d(15, 0);
    }

    public boolean c() {
        return true;
    }
}
