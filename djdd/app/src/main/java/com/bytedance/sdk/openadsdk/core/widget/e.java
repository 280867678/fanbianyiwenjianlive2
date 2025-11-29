package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.e.r;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.d;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;

/* compiled from: VideoTrafficTipLayout.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private View f2807a;

    /* renamed from: b  reason: collision with root package name */
    private TextView f2808b;

    /* renamed from: c  reason: collision with root package name */
    private Context f2809c;

    /* renamed from: d  reason: collision with root package name */
    private d f2810d;

    /* renamed from: e  reason: collision with root package name */
    private b f2811e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f2812f = false;

    /* renamed from: g  reason: collision with root package name */
    private r f2813g;

    /* renamed from: h  reason: collision with root package name */
    private ViewStub f2814h;

    /* renamed from: i  reason: collision with root package name */
    private View f2815i;

    /* compiled from: VideoTrafficTipLayout.java */
    /* loaded from: classes.dex */
    public enum a {
        f2817a,
        f2818b,
        f2819c;

        /* renamed from: ًًًًٌٍٍٍُُُّْْْْْٟٟٜٜٖٖٚٗٓٝٙٝٙٞ٘ٙٚٝٞٗٚٛٛ  reason: not valid java name and contains not printable characters */
        private static int m1861(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-328794177);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍََُُُُِِّّّْٕٖٟٕٚٗٗٙٗٝٓٗٓٗ٘ٓٗٙٝٞٙٔٙٛ٘  reason: not valid java name and contains not printable characters */
        private static String m1862(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 7825));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 2599));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 4360));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* compiled from: VideoTrafficTipLayout.java */
    /* loaded from: classes.dex */
    public interface b {
        /* renamed from: ًًٌٌٍََُُُُُُِِّْْٜٖٜٖٜٕٟٙٝٔٝٞٝٝٞٛٞٓٙٙٔٚ  reason: not valid java name and contains not printable characters */
        private static String m1863(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 21561));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 571));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 9272));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٍٍَُِِّّْْٜٟٕٟٜٟٟٛٓ٘ٚٓٗ٘ٔٗٝٗٞ٘ٞٓٔ٘ٝ٘ٗٞ  reason: not valid java name and contains not printable characters */
        private static int m1864(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1131958298;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        boolean h();

        void j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (this.f2809c != null) {
            d();
        }
    }

    private void d() {
        View view = this.f2807a;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* renamed from: ًٌٌٍََُُُِِّْْٟٜٟٖٟٜٟٕٖٟٜٖٗٔٚٝٓٞٗٓٓ٘ٗٛٔٗ  reason: not valid java name and contains not printable characters */
    private static int m1857(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 894537950;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍٍَُِِِّْٕٜٕٜٟٟٜٖٟٟٞٗٚٛٞٚٔٓٗٚ٘ٞٔٛٞٛٝ  reason: not valid java name and contains not printable characters */
    private static String m1858(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 50236));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 31236));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 5094));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    private void b(Context context, View view) {
        ViewStub viewStub;
        if (context != null && view != null && (viewStub = this.f2814h) != null && viewStub.getParent() != null && this.f2807a == null) {
            this.f2814h.inflate();
            this.f2807a = view.findViewById(z.e(context, m1858("쑈穰Ꮉﾉ쑕穠ᎃﾐ쑣穰᎔ﾞ쑚穢ᎏﾜ쑣穰ᎏﾏ쑣穨ᎇﾆ쑓穱᎒").intern()));
            this.f2808b = (TextView) view.findViewById(z.e(context, m1858("쑈穰Ꮉﾉ쑕穠ᎃﾐ쑣穰᎔ﾞ쑚穢ᎏﾜ쑣穰ᎏﾏ쑣穰᎐").intern()));
            view.findViewById(z.e(context, m1858("쑈穰Ꮉﾉ쑕穠ᎃﾐ쑣穰᎔ﾞ쑚穢ᎏﾜ쑣穧ᎉﾑ쑈穭ᎈﾊ쑙穛᎖ﾓ쑝穽Ꮉﾝ쑈穪").intern())).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.e.1
                /* renamed from: ٌٍٍَََََُِِِِّّّّْٟٖٜٕٖٜٕٜٓ٘ٙ٘ٛ٘ٗٗٙٞٚٛٞٙ  reason: not valid java name and contains not printable characters */
                private static String m1859(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 64820));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 60137));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 14540));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًًًٌٍٍُِِّّّْْْْْٟٕٖٚٔ٘ٙٗٚٓٝٛٗٛٛٙٛٞ٘ٙٝٞ  reason: not valid java name and contains not printable characters */
                private static int m1860(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-91617632);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    e.this.c();
                    if (e.this.f2810d != null) {
                        e.this.f2810d.a(a.f2819c, (String) null);
                    }
                }
            });
        }
    }

    public void a(Context context, View view) {
        if (context != null && (view instanceof ViewGroup)) {
            this.f2815i = view;
            this.f2809c = StubApp.getOrigApplicationContext(n.a().getApplicationContext());
            this.f2814h = (ViewStub) LayoutInflater.from(context).inflate(z.f(context, m1858("쑈穰Ꮉﾉ쑕穠ᎃﾐ쑣穰᎔ﾞ쑚穢ᎏﾜ쑣穰ᎏﾏ").intern()), (ViewGroup) view, true).findViewById(z.e(context, m1858("쑈穰Ꮉﾉ쑕穠ᎃﾐ쑣穰᎔ﾞ쑚穢ᎏﾜ쑣穰ᎏﾏ쑣穨ᎇﾆ쑓穱᎒ﾠ쑊穭ᎃﾈ쑯穰᎓ﾝ").intern()));
        }
    }

    public void a(d dVar, b bVar) {
        this.f2811e = bVar;
        this.f2810d = dVar;
    }

    private void b() {
        this.f2813g = null;
    }

    public boolean a(int i2, r rVar) {
        Context context = this.f2809c;
        if (context == null || rVar == null) {
            return true;
        }
        b(context, this.f2815i);
        this.f2813g = rVar;
        if (i2 == 1 || i2 == 2) {
            return a(i2);
        }
        return true;
    }

    private boolean a(int i2) {
        b bVar;
        if (a() || this.f2812f) {
            return true;
        }
        if (!(this.f2810d == null || (bVar = this.f2811e) == null)) {
            if (bVar.h()) {
                this.f2810d.e(null, null);
            }
            this.f2810d.a(a.f2817a, (String) null);
        }
        a(this.f2813g, true);
        return false;
    }

    public void a(boolean z) {
        if (z) {
            b();
        }
        d();
    }

    public boolean a() {
        View view = this.f2807a;
        return view != null && view.getVisibility() == 0;
    }

    private void a(r rVar, boolean z) {
        View view;
        String str;
        View view2;
        if (rVar != null && (view = this.f2807a) != null && this.f2809c != null && view.getVisibility() != 0) {
            b bVar = this.f2811e;
            if (bVar != null) {
                bVar.j();
            }
            double c2 = rVar.c();
            Double.isNaN(c2);
            int ceil = (int) Math.ceil((c2 * 1.0d) / 1048576.0d);
            String intern = m1858("쑈穰Ꮉﾉ쑕穠ᎃﾐ쑣穦\u139fﾋ쑙穷ᎏﾅ쑙").intern();
            String intern2 = m1858("쑈穰Ꮉﾉ쑕穠ᎃﾐ쑣穳ᎏﾋ쑔穫᎓ﾋ쑣穳ᎏﾙ쑕穛᎒ﾖ쑌穷").intern();
            if (z) {
                str = z.a(this.f2809c, intern2) + ceil + z.a(this.f2809c, m1858("쑈穰Ꮉﾉ쑕穠ᎃﾐ쑣穦\u139fﾋ쑙穷ᎏﾅ쑙穛Ꭻﾽ").intern()) + z.a(this.f2809c, intern);
            } else {
                str = z.a(this.f2809c, intern2) + z.a(this.f2809c, intern);
            }
            ag.a(this.f2807a, 0);
            ag.a(this.f2808b, str);
            if (ag.c(this.f2807a) && (view2 = this.f2807a) != null) {
                view2.bringToFront();
            }
        }
    }
}
