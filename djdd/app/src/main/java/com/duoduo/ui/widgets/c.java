package com.duoduo.ui.widgets;

import a.b.a.h0;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.duoduo.ui.widgets.d;
import com.duoduo.util.k0;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;

/* compiled from: BuyVipOrWatchAdDialog.java */
/* loaded from: classes.dex */
public class c extends d {
    private TextView G0;
    private int H0;
    private AbstractC0104c I0;

    /* compiled from: BuyVipOrWatchAdDialog.java */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        /* renamed from: ًًٌٌٍَََُُِِّّّْْْٕٖٖٕٖٜٟٓٔٛٗ٘ٞٔٝٗٓٗٙ٘٘ٛ  reason: not valid java name and contains not printable characters */
        private static String m3719(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 61783));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 26646));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 38363));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍٍٍٍُُُُُّْْْٕٕٜٜٖٕٕٛٗٚ٘ٓٚٞٓٝٚٛ٘ٔٛٓٛٞ  reason: not valid java name and contains not printable characters */
        private static int m3720(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 119560638;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.e eVar = c.this.x0;
            if (eVar != null) {
                eVar.onCancel();
            }
            c.this.D0();
        }
    }

    /* compiled from: BuyVipOrWatchAdDialog.java */
    /* loaded from: classes.dex */
    class b implements View.OnClickListener {
        b() {
        }

        /* renamed from: ٌٌٌٌٍٍَُّّّّْْْٕٜٟٖٜٟٟٖٟٕٓٓٓ٘ٔٝٓٙٞٗٙٗٛٗٓ  reason: not valid java name and contains not printable characters */
        private static String m3721(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 57110));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 21206));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 17480));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٍٍَُُِِّّّّْْْٖٜٟٕٜٜٖٟٕٙٚٙٔٝٓٓٞٚٔٓٝٔ  reason: not valid java name and contains not printable characters */
        private static int m3722(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1549588229;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (c.this.I0 != null) {
                c.this.I0.a();
            }
            c.this.E0();
        }
    }

    /* compiled from: BuyVipOrWatchAdDialog.java */
    /* renamed from: com.duoduo.ui.widgets.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0104c {
        /* renamed from: ًًًًٌٍَُُُُُّْْْْْٗٓٚٓ٘ٛ٘٘ٛٗٝٛٞٓٞٙٚٞٝٛٞٛ  reason: not valid java name and contains not printable characters */
        private static String m3723(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 35729));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 5389));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 53914));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٍٍٍَُّّّّْْْْٜٕٖٟٖٓٝٝٛٗٙٚٞٛٚٗٚ٘ٝٞٛٛٓ  reason: not valid java name and contains not printable characters */
        private static int m3724(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1872256709;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a();
    }

    /* renamed from: ًًًٌٌٍٍَََُّّّّٜٜٕٕٕٓٚٗٛٙٗٔٚٗٔ٘ٔٔٚٝٙٗٗٞٓ  reason: not valid java name and contains not printable characters */
    private static int m3717(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1758437295);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍََََِّّّّْْٖٟٕٟٖٟٞٙٝٔٚٔ٘ٓٔٔٓٔ٘ٞٗٛٙٝ  reason: not valid java name and contains not printable characters */
    private static String m3718(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 51956));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 33802));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 32515));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.duoduo.ui.widgets.d
    protected int F0() {
        int i2 = this.H0;
        return i2 != 0 ? i2 : m3717(777867641);
    }

    public void h(int i2) {
        this.H0 = i2;
    }

    @Override // com.duoduo.ui.widgets.d
    public void a(View view, @h0 Bundle bundle) {
        this.s0 = (TextView) view.findViewById(R.id.tv_watchad);
        this.s0.setOnClickListener(new a());
        if (!k0.e(this.C0)) {
            this.s0.setText(this.C0);
        }
        this.t0 = (TextView) view.findViewById(R.id.tv_buyvip);
        this.t0.setClickable(true);
        if (!k0.e(this.B0)) {
            this.t0.setText(this.B0);
        }
        H0();
        this.v0 = (TextView) view.findViewById(R.id.tv_title);
        this.v0.setText(this.z0);
        this.G0 = (TextView) view.findViewById(R.id.tv_content);
        this.G0.setText(this.A0);
        if (this.E0) {
            view.findViewById(R.id.layout_watchad).setVisibility(8);
        }
        view.findViewById(R.id.iv_close).setOnClickListener(new b());
    }

    public void a(AbstractC0104c cVar) {
        this.I0 = cVar;
    }
}
