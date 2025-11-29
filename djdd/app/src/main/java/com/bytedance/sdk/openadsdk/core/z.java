package com.bytedance.sdk.openadsdk.core;

import a.b.a.d0;
import a.b.a.g0;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTInteractionAd;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.a.b;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.downloadnew.core.a;
import com.bytedance.sdk.openadsdk.g.e;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.b.a.b.d;
import d.c.b.a.e.p;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TTInteractionAdImpl.java */
/* loaded from: classes.dex */
public class z implements TTInteractionAd {

    /* renamed from: i  reason: collision with root package name */
    private static boolean f2891i;

    /* renamed from: a  reason: collision with root package name */
    private final Context f2892a;

    /* renamed from: b  reason: collision with root package name */
    private final k f2893b;

    /* renamed from: c  reason: collision with root package name */
    private Dialog f2894c;

    /* renamed from: d  reason: collision with root package name */
    private TTInteractionAd.AdInteractionListener f2895d;

    /* renamed from: e  reason: collision with root package name */
    private a f2896e;

    /* renamed from: f  reason: collision with root package name */
    private j f2897f;

    /* renamed from: g  reason: collision with root package name */
    private ImageView f2898g;

    /* renamed from: h  reason: collision with root package name */
    private ImageView f2899h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public z(Context context, k kVar) {
        this.f2892a = context;
        this.f2893b = kVar;
    }

    /* renamed from: ًًًٌٌٍٍٍٍٍَََُِِّّّّْٖٟٖٖٟٕٙ٘ٝٞٚٝٗٚٝٓٚٝٞ  reason: not valid java name and contains not printable characters */
    private static String m1905(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 46676));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 40388));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 32999));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍٍُِِِّّّْْْْْٕٕٜٟٕٜٟٟٖٜٟٓٛٞٗٛٔٓٛٞ٘ٗ  reason: not valid java name and contains not printable characters */
    private static int m1906(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1325380644);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.TTInteractionAd
    public int getInteractionType() {
        k kVar = this.f2893b;
        if (kVar == null) {
            return -1;
        }
        return kVar.v();
    }

    @Override // com.bytedance.sdk.openadsdk.TTInteractionAd
    public Map<String, Object> getMediaExtraInfo() {
        k kVar = this.f2893b;
        if (kVar != null) {
            return kVar.R();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.TTInteractionAd
    public void setAdInteractionListener(TTInteractionAd.AdInteractionListener adInteractionListener) {
        this.f2895d = adInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.TTInteractionAd
    public void setDownloadListener(TTAppDownloadListener tTAppDownloadListener) {
        a aVar = this.f2896e;
        if (aVar != null) {
            aVar.a(tTAppDownloadListener);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTInteractionAd
    @d0
    public void showInteractionAd(Activity activity) {
        if (!activity.isFinishing()) {
            if (Looper.getMainLooper() != Looper.myLooper()) {
                throw new IllegalStateException(m1905("\uf859ᴹퟏ꒯죫\ue7cf\u0ce4諗뙴鶐肳ﾶ똺鶰肂ﾍ똵鶧肓ﾖ똻鶪肦ﾛ뙺鶷肏ﾐ똣鶍肉ﾋ똱鶶肆ﾜ똠鶭肈ﾑ똕鶠").intern());
            } else if (!f2891i) {
                f2891i = true;
                this.f2894c.show();
            }
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void b() {
        com.bytedance.sdk.openadsdk.core.a.a aVar = new com.bytedance.sdk.openadsdk.core.a.a(this.f2892a, this.f2893b, m1905("똽鶪肓ﾚ똦鶥肄ﾋ똽鶫肉").intern(), 3);
        aVar.a(this.f2899h);
        aVar.b(this.f2898g);
        aVar.a(this.f2896e);
        aVar.a(new b.a() { // from class: com.bytedance.sdk.openadsdk.core.z.3
            /* renamed from: ًًٌٌٍٍَََََُِّّْٜٜٟٖ٘٘٘ٔٙٓٙٓ٘ٛٓٚٔٔٝٝٙ٘ٞٓ  reason: not valid java name and contains not printable characters */
            private static String m1911(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 64390));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 37827));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 53136));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٌٌٍٍٍٍُِِّٟٟٕٕٕٖٕٟٜٕٝٛٚٔٓٗٓٞ٘ٝٙٙٚٝٙٓ  reason: not valid java name and contains not printable characters */
            private static int m1912(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 528116001;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.bytedance.sdk.openadsdk.core.a.b.a
            public void a(View view, int i2) {
                if (z.this.f2895d != null) {
                    z.this.f2895d.onAdClicked();
                }
                if (i2 == 2 || i2 == 3 || i2 == 5) {
                    z.this.d();
                    if (z.this.f2895d != null) {
                        z.this.f2895d.onAdDismiss();
                    }
                }
            }
        });
        this.f2899h.setOnClickListener(aVar);
        this.f2899h.setOnTouchListener(aVar);
        this.f2898g.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.z.4
            /* renamed from: ًًٌٌٍٍَََُُُُُّْْٟٜٖٖٜٜٝٓٙٛٛٚ٘ٛٗٚٓٓٛٙٔٓٝ  reason: not valid java name and contains not printable characters */
            private static String m1913(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 3430));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 17315));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 15453));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٌٍَََُِّٕٟٜٕٜٜٔٗٓٞٝٛٙٔ٘ٙ٘ٞٙٝ٘٘ٙٔٞٙٙٔ  reason: not valid java name and contains not printable characters */
            private static int m1914(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1679119703);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                z.this.d();
                d.a(z.this.f2892a, z.this.f2893b, m1913("ഏ䏍㰩ﾚഔ䏂㰾ﾋഏ䏌㰳").intern());
                if (z.this.f2895d != null) {
                    z.this.f2895d.onAdDismiss();
                }
                s.b(m1913("ല䏷㰔ﾑഒ䏆㰯ﾞഅ䏗㰴ﾐഈ䏢㰹ﾶഋ䏓㰱").intern(), m1913("ം䏊㰮ﾓഏ䏈㰸녴䎐ၲ涧").intern());
            }
        });
    }

    private void c() {
        int b2 = this.f2893b.z().get(0).b();
        e.a(this.f2892a).g().a(this.f2893b.z().get(0).a(), new d.i() { // from class: com.bytedance.sdk.openadsdk.core.z.5
            /* renamed from: ًًٌٌٍٍٍٍٍٍُُْْْٕٜٟٟٕٓٚٙٗٝٚٙٞٞٛٛ٘ٝٝٙٝٛٛٓ٘  reason: not valid java name and contains not printable characters */
            private static String m1915(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 39857));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 21438));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 48281));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٍٍََُّّّّّٕٜٕٟٟٕٕٜٕٟٕٗٔٝ٘ٙٔٛٔٔٙٛٛٓٗٗٞٔ  reason: not valid java name and contains not printable characters */
            private static int m1916(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 2026253261;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // d.c.b.a.b.d.i
            public void a() {
            }

            @Override // d.c.b.a.b.d.i
            public void a(d.h hVar, boolean z) {
                if (hVar != null && hVar.a() != null) {
                    z.this.f2899h.setImageBitmap(hVar.a());
                    if (z.this.f2897f != null) {
                        z.this.f2897f.a();
                    }
                } else if (z.this.f2897f != null) {
                    z.this.f2897f.b();
                }
            }

            @Override // d.c.b.a.e.p.a
            public void a(p<Bitmap> pVar) {
            }

            @Override // d.c.b.a.b.d.i
            public void b() {
            }

            @Override // d.c.b.a.e.p.a
            public void b(p<Bitmap> pVar) {
                if (z.this.f2897f != null) {
                    z.this.f2897f.b();
                }
            }
        }, b2, b2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        f2891i = false;
        this.f2894c.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(@g0 j jVar) {
        this.f2897f = jVar;
        com.bytedance.sdk.openadsdk.c.d.a(this.f2893b);
        if (getInteractionType() == 4) {
            this.f2896e = com.bytedance.sdk.openadsdk.downloadnew.a.a(this.f2892a, this.f2893b, m1905("똽鶪肓ﾚ똦鶥肄ﾋ똽鶫肉").intern());
        }
        a();
    }

    private void a() {
        Context context = this.f2892a;
        this.f2894c = new l(context, com.bytedance.sdk.openadsdk.utils.z.g(context, m1905("똠鶰肸ﾈ똳鶛肎ﾑ똧鶡肕ﾋ똋鶠肎ﾞ똸鶫肀").intern()));
        this.f2894c.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.bytedance.sdk.openadsdk.core.z.1
            /* renamed from: ًٍٍٍٍََُُُُُِّْْٜٖٖٜٕٖٖٟٗٝٗٛٝٚ٘ٔٔٝٙٝٝٙٗٚ  reason: not valid java name and contains not printable characters */
            private static int m1907(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 296192160;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٌٌٍٍََِِِّّْْْٖٕٕٖٟٜٖٕٜٚٙٚٞٛٞٓٚٙٚٛٙٔٙ  reason: not valid java name and contains not printable characters */
            private static String m1908(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 32875));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 39318));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 19725));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                if (z.this.f2894c.isShowing()) {
                    com.bytedance.sdk.openadsdk.c.d.a(z.this.f2892a, z.this.f2893b, m1908("耂駸䵹ﾚ耙駷䵮ﾋ耂駹䵣").intern(), (Map<String, Object>) null);
                    if (z.this.f2895d != null) {
                        z.this.f2895d.onAdShow();
                    }
                    if (z.this.f2893b.O()) {
                        af.a(z.this.f2893b, z.this.f2899h);
                    }
                }
            }
        });
        this.f2894c.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.sdk.openadsdk.core.z.2
            /* renamed from: ًٌٍٍٍٍَََََُُُِِّّْٟٟٟٖٖٝٛٛٗٞٙ٘ٞٗٔٔٚٙٓٛٛ  reason: not valid java name and contains not printable characters */
            private static String m1909(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 15733));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 41194));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 19960));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًٍََّّْْْٖٖٕٟٕٕٜٖٜٕٖٔٗٞٙٔٙ٘ٞٝ٘ٝٙٗٝٞٞٞٛ  reason: not valid java name and contains not printable characters */
            private static int m1910(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1646414523;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (z.this.f2896e != null) {
                    z.this.f2896e.d();
                }
            }
        });
        this.f2894c.setContentView(com.bytedance.sdk.openadsdk.utils.z.f(this.f2892a, m1905("똠鶰肸ﾖ똺鶷肂ﾍ똠鶛肆ﾛ똋鶨肆ﾆ똻鶱肓").intern()));
        this.f2899h = (ImageView) this.f2894c.findViewById(com.bytedance.sdk.openadsdk.utils.z.e(this.f2892a, m1905("똠鶰肸ﾖ똺鶷肂ﾍ똠鶛肆ﾛ똋鶭肊ﾘ").intern()));
        int b2 = ag.b(this.f2892a);
        int i2 = b2 / 3;
        this.f2899h.setMaxWidth(b2);
        this.f2899h.setMinimumWidth(i2);
        this.f2899h.setMinimumHeight(i2);
        this.f2898g = (ImageView) this.f2894c.findViewById(com.bytedance.sdk.openadsdk.utils.z.e(this.f2892a, m1905("똠鶰肸ﾖ똺鶷肂ﾍ똠鶛肃ﾖ똧鶨肎ﾔ똱鶛肎ﾜ똻鶪肸ﾖ똹鶣").intern()));
        int a2 = (int) ag.a(this.f2892a, 15.0f);
        ag.a(this.f2898g, a2, a2, a2, a2);
        b();
        c();
    }
}
