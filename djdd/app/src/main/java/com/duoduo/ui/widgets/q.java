package com.duoduo.ui.widgets;

import a.b.a.h0;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.duoduo.data.model.u;
import com.duoduo.dj.App;
import com.duoduo.util.f;
import com.duoduo.util.o0;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.m;
import d.e.d.o;
import d.j.a.d;
import java.util.List;
import org.json.JSONObject;

/* compiled from: USBTipsFragment.java */
/* loaded from: classes.dex */
public class q extends m {
    WrapperGridView S0;
    c T0;

    /* compiled from: USBTipsFragment.java */
    /* loaded from: classes.dex */
    class a implements d.j.a.c {
        a() {
        }

        /* renamed from: ًًًٌٌَُُُُِِِّْْْْٖٜٜٟ٘ٔٙٚٚٚٗٙٙٚٛٛٞٗٗ٘ٚٝ  reason: not valid java name and contains not printable characters */
        private static int m3853(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 861057689;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٍَََِِّْْٟٖٟٖٖٖٜٜٚٛٙٞٙٔٛٛٝ٘ٞٔٝٗٓٛٛٗ٘  reason: not valid java name and contains not printable characters */
        private static String m3854(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 11933));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 63864));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 40255));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // d.j.a.c
        public void onFailure(int i2, String str) {
            q.this.d(m3854("⻔烙鵖ﾋ⻛酪鵖ﾓ⻨金鵚").intern());
        }

        @Override // d.j.a.c
        public void onSuccess() {
            q.this.d(m3854("⻔烙鵖ﾋ⻎懶鵜ﾜ\u2ef8喇鵌").intern());
        }
    }

    /* compiled from: USBTipsFragment.java */
    /* loaded from: classes.dex */
    class b implements AdapterView.OnItemClickListener {

        /* compiled from: USBTipsFragment.java */
        /* loaded from: classes.dex */
        class a implements d.j.a.b {
            a() {
            }

            /* renamed from: ًًٌٍٍٍٍَََُِّْْْٜٖٜٕٜٖٕٟٟٖٜٗٗٞٙٗٗٗٞٓٓٓٓٛ  reason: not valid java name and contains not printable characters */
            private static int m3857(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-54464665);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٌٌٍُِِِِّْْْٕٖٕٟٖٟٜٖ٘ٛٗٗ٘ٔٔٙٗٗٝٝٙٙٚٝٛ  reason: not valid java name and contains not printable characters */
            private static String m3858(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 7675));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 1483));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 39107));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // d.j.a.b
            public void a() {
                q.this.d(m3858("ᶯֹ颢ﾛᶞ֘颶ﾜᶘ֮颰ﾌ").intern());
            }

            @Override // d.j.a.b
            public void onFailure(int i2, String str) {
                q.this.d(m3858("ᶯֹ颢ﾛᶞ\u058d颢ﾖᶗ־颱ﾚ").intern());
            }
        }

        b() {
        }

        /* renamed from: ًٌٌٌٌٌٌٍٍَُِِِِّّّٕٜٕٖٕٕٞٔٛٙٓٛٔ٘٘٘ٓٞٚٝٙٛ  reason: not valid java name and contains not printable characters */
        private static int m3855(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-739451661);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍَُّّْٖٜٜٕٜٜٜٜٛٓٔٓ٘ٚٚٝٛٚ٘٘ٙٗٔٛ٘ٝٝ٘ٗٔٔ  reason: not valid java name and contains not printable characters */
        private static String m3856(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 3508));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 56192));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 28373));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
            d.Ins.b(q.this.b(), q.this.T0.getItem(i2).f3713c, new a());
            if (f.c()) {
                q.this.d(m3856("\u0df7\udbec溼ﾜෟ\udbdf溁ﾽ\u0dfb\udbcb").intern());
            } else {
                q.this.d(m3856("\u0df7\udbec溼ﾜෟ\udbdf溛ﾰ\u0de0\udbc2").intern());
            }
        }
    }

    /* compiled from: USBTipsFragment.java */
    /* loaded from: classes.dex */
    private class c extends d.e.d.h1.b<u> {

        /* compiled from: USBTipsFragment.java */
        /* loaded from: classes.dex */
        class a {

            /* renamed from: a  reason: collision with root package name */
            TextView f4747a;

            /* renamed from: b  reason: collision with root package name */
            TextView f4748b;

            /* renamed from: c  reason: collision with root package name */
            ImageView f4749c;

            a() {
            }

            /* renamed from: ًًًٌٌٌٍَُِِِّْْٕٕٟٟٕٕٗٞٗ٘ٞٗٛ٘ٓٓٝٓٙٛٝٝ٘ٞٚ  reason: not valid java name and contains not printable characters */
            private static int m3861(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 2020618700;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٌٍٍََََُُِّّّٕٕٖٜٕٛٝٝٝٝٙٛٔ٘ٔٔٔٙٝٗٓٙ٘ٛ  reason: not valid java name and contains not printable characters */
            private static String m3862(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 24439));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 59170));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 18919));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }
        }

        public c(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        /* renamed from: ًٌٌٌٍٍََُُِِِّّّْْْٜٟٜٖٖٕ٘ٓٙٞٔٛٚٓٝ٘ٞٛٝٗٙ  reason: not valid java name and contains not printable characters */
        private static int m3859(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1758169272);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٍٍَُِِّْْٟٜٕٜٟٖٜٜٖٖٟٓٛٓٗٗٛٚٗٚٔٞٝٔٚ٘ٚٗٗٝ  reason: not valid java name and contains not printable characters */
        private static String m3860(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 60949));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 43286));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 25803));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // d.e.d.h1.b, android.widget.Adapter
        public View getView(int i2, View view, ViewGroup viewGroup) {
            a aVar;
            if (view == null) {
                view = LayoutInflater.from(this.f8639c).inflate(m3859(927221972), viewGroup, false);
                aVar = new a();
                aVar.f4749c = (ImageView) view.findViewById(R.id.iv_cover);
                aVar.f4747a = (TextView) view.findViewById(R.id.tv_title);
                aVar.f4748b = (TextView) view.findViewById(R.id.tv_price);
                view.setTag(aVar);
            } else {
                aVar = (a) view.getTag();
            }
            u item = getItem(i2);
            com.duoduo.util.u0.b.a(item.f3714d, aVar.f4749c);
            aVar.f4747a.setText(item.f3715e);
            TextView textView = aVar.f4748b;
            textView.setText(m3860("ᇰ").intern() + item.f3716f);
            return view;
        }
    }

    public q() {
        this.f0 = m3852("얜\ueca6浛褧").intern();
        this.I0 = true;
    }

    /* renamed from: ًٌٌٌٌٍٍَّّْْْٖٕٕٖٜٖٕٜٜٝٛٙٓٗٓٗٓ٘ٗٗٞ٘ٝٝٓٞٓ  reason: not valid java name and contains not printable characters */
    private static int m3851(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1594879633;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍٍٍََُُّّّٜٟٕٟٜٟٜٖٜٝٞٞ٘ٙٛٛٛٝٝٓٝٓٗٚٛ٘  reason: not valid java name and contains not printable characters */
    private static String m3852(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 42859));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 25019));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 27918));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // d.e.d.h1.m
    protected com.duoduo.util.w0.f A0() {
        return d.e.b.c.B();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void C0() {
        super.C0();
        this.E0.setVisibility(0);
    }

    @Override // d.e.d.h1.m
    protected boolean E0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void F0() {
        super.F0();
        o.b(b());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        List<u> a2;
        super.b(i2, jSONObject);
        if (!m.b(jSONObject) && (a2 = u.a(jSONObject)) != null) {
            this.z0 = true;
            this.T0.c(a2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.app.Application, com.duoduo.dj.App] */
    public void c(@h0 Bundle bundle) {
        q.super.c(bundle);
        d.Ins.a(App.d(), m3852("Ꝛ憎洿\uffc8ꝟ憋派ￏꝓ憋").intern(), m3852("꜆懖浑ￋꝞ憋洿ￊꝘ憈洷ﾠꝚ憎洿\uffc8ꝟ憋派ￏꝓ憋浑ￎꝚ憋洼ￌꝜ憎派ￏꝟ憉派").intern(), m3852("ꝙ憂洼ￋꝟ憈活\uffc9").intern(), new a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        ((TextView) view.findViewById(R.id.tv_title)).setText(Html.fromHtml(m3852("\uf838㏶ཅ飅ꝗ懝浡ﾑꜟ憛浭ﾐ꜇懔浼ￂꝌ憘浈ﾹꝛ憍洼ￆꝌ憅ਤ霿쨠㎋浛褧ꝗ憔浨ﾐ꜅懏洰鰭\uf60e麷\ue48f狒\ue91b懮ᯖꯨ塴").intern()));
        this.S0 = (WrapperGridView) this.v0;
        this.S0.setOnItemClickListener(new b());
        this.T0 = new c(b());
        this.S0.setAdapter((ListAdapter) this.T0);
        d(m3852("Ꜥ懋浫ﾑꜾ懲").intern());
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return m3851(-291663591);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(String str) {
        o0.d(m3852("ꜩ懎海ﾪꜸ懹").intern(), str);
    }
}
