package com.duoduo.ui.widgets.nbrecycleView;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.duoduo.ui.widgets.nbrecycleView.c;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: RecyclerHeaderFooterAdapter.java */
/* loaded from: classes.dex */
public abstract class b<T> extends c<RecyclerView.d0, T> {

    /* renamed from: k  reason: collision with root package name */
    private View f4719k;
    private View l;

    public b(Context context) {
        super(context);
    }

    /* renamed from: ًٌٌٌٍَِِِِِّّْٖٖٟٜٟٜٕٓٔٞٚٝٞٞٔ٘ٛ٘ٛٝٗٙٝٛٓٝ  reason: not valid java name and contains not printable characters */
    private static String m3831(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20656));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 1548));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 53532));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍٍٍٍَُِْٖٟٜٕٜٕٕٜٟٕٟٝ٘٘٘ٚ٘ٓ٘ٔٝ٘ٙٓٔٛٞٛٓ  reason: not valid java name and contains not printable characters */
    private static int m3832(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-416981509);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.duoduo.ui.widgets.nbrecycleView.c
    public abstract RecyclerView.d0 a(LayoutInflater layoutInflater, ViewGroup viewGroup, int i2);

    public void a(View view) {
        this.l = view;
        e();
    }

    public void b(View view) {
        this.f4719k = view;
        f();
    }

    protected View i() {
        View view = this.l;
        return view == null ? new View(this.f4724c) : view;
    }

    protected View j() {
        View view = this.f4719k;
        return view == null ? new View(this.f4724c) : view;
    }

    public RecyclerView.d0 b(ViewGroup viewGroup, int i2) {
        LayoutInflater from = LayoutInflater.from(this.f4724c);
        if (i2 == 0) {
            return new c.a(j());
        }
        if (i2 == 1) {
            return new c.a(i());
        }
        return a(from, viewGroup, i2);
    }
}
