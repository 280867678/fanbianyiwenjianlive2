package com.duoduo.ui.widgets;

import a.b.a.h0;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.v4.app.k;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.duoduo.dj.App;
import com.duoduo.util.j;
import com.duoduo.util.k0;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;

/* compiled from: CommonDialog.java */
/* loaded from: classes.dex */
public class d extends k implements DialogInterface.OnKeyListener {
    protected String A0;
    protected String C0;
    protected boolean E0;
    protected boolean F0;
    protected TextView s0;
    protected TextView t0;
    protected LinearLayout u0;
    protected TextView v0;
    protected View w0;
    protected e x0;
    protected AbstractC0105d y0;
    protected String z0 = m3726("\uf6bd\ueec8\ue5e5ꛥ").intern();
    protected String B0 = m3726("躗딘").intern();
    protected int D0 = 0;

    /* compiled from: CommonDialog.java */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        /* renamed from: ًًٌٍٍَََُُُُِّّّّّْٕٟٟٕٟٜٙٓ٘ٙٓٞٔٗ٘ٝٝٔٚٔٚ  reason: not valid java name and contains not printable characters */
        private static int m3727(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1648591112;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٍََِِِّْْٕٜٟٕٟٖٟٟٜٝٞٚٗٝٚٛٝٔ٘ٝٞٓٔٗٓ٘  reason: not valid java name and contains not printable characters */
        private static String m3728(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 39924));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 49208));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 9282));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e eVar = d.this.x0;
            if (eVar != null) {
                eVar.onCancel();
            }
            d.this.D0();
        }
    }

    /* compiled from: CommonDialog.java */
    /* loaded from: classes.dex */
    class b implements View.OnClickListener {
        b() {
        }

        /* renamed from: ًًًٌٌٌٌٍٍََُُُِّْٟٕٜٖٟٚٗٓٛٓٔٛٝٝٔٔٞٗٞٞ٘ٚٛ  reason: not valid java name and contains not printable characters */
        private static String m3729(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 62672));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 46604));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 13169));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌَََََُِّّْْْٕٜٖٖٟٜٟٜٜٜٕٗٞٔٔٗٞٛٛٞٗٙٛٛ  reason: not valid java name and contains not printable characters */
        private static int m3730(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1650024609);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.this.E0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommonDialog.java */
    /* loaded from: classes.dex */
    public class c implements View.OnClickListener {
        c() {
        }

        /* renamed from: ًًًٌٌٌٌَََُُِّّّٖٜٖٜٕٟٕٟٓٝٙٝٗ٘ٛ٘٘ٚ٘ٝٛٚٞٓ  reason: not valid java name and contains not printable characters */
        private static int m3731(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1789087250);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٍٍٍََُُُُِّّْْٜٜٟٟٕٖٖٟٕٕٕٚ٘ٙٗٗٝٔٓٙٞٛٞ٘ٓٓ  reason: not valid java name and contains not printable characters */
        private static String m3732(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 38745));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 15078));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 64735));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e eVar = d.this.x0;
            if (eVar != null) {
                eVar.a();
            }
            d.this.D0();
        }
    }

    /* compiled from: CommonDialog.java */
    /* renamed from: com.duoduo.ui.widgets.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0105d {
        /* renamed from: ًٌٌٌٌٌََِِِّّّٜٖٜٜٕٟٟٟ٘ٓٝٔٝٞٓٞٙٔٗٚٚٞٛٝٙٞ  reason: not valid java name and contains not printable characters */
        private static String m3733(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 3599));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 39422));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 831));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٌَََُُِّْْٕٕٟٕٟٜٟٚٗٙٝٗٔٞٞٙ٘ٝٙٙٔٞٙٙٛ  reason: not valid java name and contains not printable characters */
        private static int m3734(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-668615803);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a();
    }

    /* compiled from: CommonDialog.java */
    /* loaded from: classes.dex */
    public interface e {
        /* renamed from: ًًٌٌٍََََُُِِِِّّّّْْْٕٖٕٕٟٜٖٟٖٗٗ٘ٝٗٗٛٚ٘  reason: not valid java name and contains not printable characters */
        private static int m3735(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-993376156);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍٍٍٍَُُُُّّْْٜٖٟٟٖٕٟٜٖٟٖٝٞٙٚٞٛٞٝٙٝٗٚٓ  reason: not valid java name and contains not printable characters */
        private static String m3736(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 61159));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 612));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 13022));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a();

        void onCancel();
    }

    /* renamed from: ًٌٍٍٍٍٍَُِّّّّْٖٟٜٕٖٖٓٝٚٗٚٛ٘ٗٞ٘ٔٔٔٞٗٝٛٓٝ  reason: not valid java name and contains not printable characters */
    private static int m3725(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1799005833;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٍَُِِِِّّْْْٜٖٜٜٗٗٝٗٓٞٝٚٙٛٝ٘ٝ٘ٚٓٙٚٔٗٓ  reason: not valid java name and contains not printable characters */
    private static String m3726(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 63225));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 61058));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 48383));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void D0() {
        E0();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Application, com.duoduo.dj.App] */
    public void E0() {
        InputMethodManager inputMethodManager;
        if (!(this.t0 == null || (inputMethodManager = (InputMethodManager) App.d().getSystemService(m3726("\uf690\ueeec벏ﾊ\uf68d\ueedd벒ﾚ\uf68d\ueeea벐ﾛ").intern())) == null)) {
            inputMethodManager.hideSoftInputFromWindow(this.t0.getWindowToken(), 0);
        }
        x0();
    }

    protected int F0() {
        return m3725(-159020615);
    }

    public void G0() {
        this.E0 = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void H0() {
        this.t0.setOnClickListener(new c());
    }

    public void a(e eVar) {
        this.x0 = eVar;
    }

    public void c(String str) {
        this.C0 = str;
    }

    public void d(String str) {
        this.A0 = str;
    }

    public void e(String str) {
        this.B0 = str;
    }

    public void f(String str) {
        this.z0 = str;
    }

    public void g(int i2) {
        this.D0 = i2;
    }

    public void g0() {
        d.super.g0();
        z0().setOnKeyListener(this);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
        AbstractC0105d dVar;
        if (i2 != 4 || (dVar = this.y0) == null) {
            return false;
        }
        dVar.a();
        return false;
    }

    public void p(boolean z) {
        this.F0 = z;
    }

    public void a(AbstractC0105d dVar) {
        this.y0 = dVar;
    }

    @h0
    public View a(LayoutInflater layoutInflater, @h0 ViewGroup viewGroup, @h0 Bundle bundle) {
        d.super.c(bundle);
        if (!(z0() == null || z0().getWindow() == null)) {
            z0().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        return layoutInflater.inflate(F0(), viewGroup, false);
    }

    public void a(View view, @h0 Bundle bundle) {
        d.super.a(view, bundle);
        this.s0 = (TextView) view.findViewById(R.id.commonDialog_cancel_tv);
        if (!k0.e(this.C0)) {
            this.s0.setText(this.C0);
        }
        this.s0.setOnClickListener(new a());
        this.t0 = (TextView) view.findViewById(R.id.commonDialog_ok_tv);
        int i2 = this.D0;
        if (i2 == 0) {
            this.t0.setTextColor(x().getColor(m3725(-158365385)));
        } else {
            this.t0.setTextColor(i2);
        }
        this.t0.setClickable(true);
        if (!k0.e(this.B0)) {
            this.t0.setText(this.B0);
        }
        H0();
        this.v0 = (TextView) view.findViewById(R.id.commonDialog_title);
        this.w0 = view.findViewById(R.id.commonDialog_line_tv);
        this.v0.setText(this.z0);
        if (this.E0) {
            this.s0.setVisibility(8);
            this.w0.setVisibility(8);
        }
        if (this.F0) {
            View findViewById = view.findViewById(R.id.commonDialog_close);
            findViewById.setVisibility(0);
            findViewById.setOnClickListener(new b());
        }
        this.u0 = (LinearLayout) view.findViewById(R.id.commonDialog_content_layout);
        this.u0.removeAllViews();
        View a2 = a(this.u0);
        if (a2 != null) {
            this.u0.addView(a2);
        }
    }

    protected View a(ViewGroup viewGroup) {
        TextView textView = new TextView(b());
        textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        int a2 = j.a(5.0f, b());
        textView.setPadding(a2, a2, a2, a2);
        textView.setText(this.A0);
        textView.setTextColor(x().getColor(m3725(-158365432)));
        return textView;
    }
}
