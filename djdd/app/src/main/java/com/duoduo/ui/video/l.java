package com.duoduo.ui.video;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.duoduo.data.model.q;
import com.duoduo.dj.RootActivity;
import com.duoduo.util.k0;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.a;
import d.e.d.h1.g;
import d.e.d.n0;
import d.e.d.o;

/* compiled from: SelectVideoFragment.java */
/* loaded from: classes.dex */
public class l extends g {
    public l() {
        String b2 = k0.b(m3368(2013791335));
        q.b bVar = q.b.SelLocalVideo;
        q.c cVar = q.c.Local;
        this.z0 = new n0[]{new n0(b2, new q(bVar, cVar, cVar, 2, m3367("猨們").intern()))};
        this.y0 = k0.b(m3368(2013791015));
        this.e0 = 0;
    }

    public static l F0() {
        return new l();
    }

    /* renamed from: ًٍََُُُِِِِْْٖٖٕٖٖٜٖٜٚٙٛٓٔٞٛ٘ٝٓٝٛٙٞٞ٘ٚٗٗ  reason: not valid java name and contains not printable characters */
    private static String m3367(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 5124));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 1825));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 58310));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍٍُُّّْْْٕٜٟٖٜٟٚٝٛٚٞٙٚٓ٘ٔٔٚٝٞٓٝٓٗ٘ٙٙ  reason: not valid java name and contains not printable characters */
    private static int m3368(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-641403385);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // d.e.d.h1.g
    protected void A0() {
        this.H0.setVisibility(0);
    }

    @Override // d.e.d.h1.g
    protected void B0() {
        this.I0.setVisibility(8);
        this.I0.setImageResource(m3368(2014249484));
    }

    @Override // d.e.d.h1.g
    protected void D0() {
        o.b(b());
    }

    @Override // d.e.d.h1.g
    protected void E0() {
        if (a.CurSelUploadVideo != null) {
            o.z(b());
        } else {
            com.duoduo.util.n0.a(c(m3368(2013791000)));
        }
    }

    @Override // d.e.d.h1.g
    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View a2 = super.a(layoutInflater, viewGroup, bundle);
        RootActivity.a(a2);
        com.duoduo.util.n0.a(String.format(c(m3368(2013791014)), Integer.valueOf(d.e.b.g.q.k().f8059c.f3727k)));
        return a2;
    }
}
