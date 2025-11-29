package com.bytedance.sdk.openadsdk.core;

import a.b.a.h0;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.e.f;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.downloadnew.core.a;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.b;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.u;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: WebHelper.java */
/* loaded from: classes.dex */
public class ab {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f1926a;

    public static void a(boolean z) {
        f1926a = z;
    }

    /* renamed from: ًًٌٌٍٍَُُِِّّْْْٜٖٟٟٚٓٗٛٓٗٛٚٔٞٔ٘ٛٚٛٔ٘ٓٗٚ  reason: not valid java name and contains not printable characters */
    private static String m1253(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 43327));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 13514));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 60744));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٍٍََُُُُِِّّٟٜٖٟٟٖٜٟٗ٘ٗٗٞٓٝٚٓ٘٘٘ٞٛٗٔٞ٘ٓ  reason: not valid java name and contains not printable characters */
    private static int m1254(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1216814887;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static boolean a(final Context context, final k kVar, final int i2, @h0 TTNativeAd tTNativeAd, @h0 TTNativeExpressAd tTNativeExpressAd, final String str, @h0 a aVar, final boolean z) {
        String str2;
        if (context == null || kVar == null || i2 == -1) {
            return false;
        }
        f I = kVar.I();
        String intern = m1253("\ua95e㒤\ued2cﾍꥐ㒣\ued2c\uffd1\ua956㒤\ued3cﾚꥑ㒾\ued66ﾞ\ua95c㒾\ued21ﾐꥑ㓤\ued1eﾶꥺ㒝").intern();
        boolean z2 = true;
        if (I != null) {
            str2 = I.a();
            if (!TextUtils.isEmpty(str2)) {
                Uri parse = Uri.parse(I.a());
                Intent intent = new Intent(intern);
                intent.setData(parse);
                if (af.a(context, intent)) {
                    if (!(context instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    b.a(context, intent, new b.a() { // from class: com.bytedance.sdk.openadsdk.core.ab.1
                        /* renamed from: ًًٌٌٍَََِِِّّّّْْٖٖٖٟٖٖٟٙٛٔٞٓٗٞٗٓٗٙٙٙٝٔ٘  reason: not valid java name and contains not printable characters */
                        private static String m1255(String str3) {
                            StringBuilder sb = new StringBuilder();
                            char[] charArray = str3.toCharArray();
                            for (int i3 = 0; i3 < charArray.length; i3++) {
                                switch (i3 % 4) {
                                    case 0:
                                        sb.append((char) (charArray[i3] ^ 64097));
                                        break;
                                    case 1:
                                        sb.append((char) (charArray[i3] ^ 34951));
                                        break;
                                    case 2:
                                        sb.append((char) (charArray[i3] ^ 30326));
                                        break;
                                    default:
                                        sb.append((char) (charArray[i3] ^ 65535));
                                        break;
                                }
                            }
                            return sb.toString();
                        }

                        /* renamed from: ًًٌَُُِِِّْٖٜٕٜٖٕٚٗٙٙٛٞٛ٘ٙ٘ٚٔٞٗٚٞٛٚٗٔٗٚ٘  reason: not valid java name and contains not printable characters */
                        private static int m1256(int i3) {
                            int[] iArr = new int[4];
                            iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                            iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                            iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                            iArr[0] = i3 & ISdkLite.REGION_UNSET;
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                iArr[i4] = iArr[i4] ^ 76713485;
                            }
                            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                        }

                        @Override // com.bytedance.sdk.openadsdk.utils.b.a
                        public void a() {
                        }

                        @Override // com.bytedance.sdk.openadsdk.utils.b.a
                        public void a(Throwable th) {
                            ab.a(context, kVar.y(), kVar, i2, str, z);
                            s.c(m1255("喝裢瘔ﾷ宅裫瘆ﾚ﨓").intern(), m1255("﨎裷瘓ﾑ逸裢瘂ﾞ行裫瘦ﾞ暴裢癞ￖ敏袪癈\uffdf拓裨瘘ﾋ宅裿瘂\uffd1晴裳瘗ﾍ凞裆瘕ﾋ行裱瘟ﾋ礼袯瘟ﾑ凞裢瘘ﾋ煮袧瘐ﾞ行裫癖ￅ").intern(), th);
                        }
                    });
                    d.p(context, kVar, str, m1253("ꥐ㒺\ued2dﾑꥠ㒿\ued3aﾓꥠ㒫\ued38ﾏ").intern(), null);
                    com.bytedance.sdk.openadsdk.c.k.a().a(kVar, str);
                    return true;
                }
            }
            int c2 = I.c();
            String intern2 = m1253("ꥐ㒺\ued2dﾑꥠ㒬\ued29ﾓ꥓㒨\ued29ﾜ\ua954㒕\ued3dﾍ꥓").intern();
            if (c2 != 2 || kVar.K() == 5 || kVar.K() == 15) {
                if (I.c() == 1) {
                    str2 = I.b();
                } else {
                    str2 = kVar.y();
                }
            } else if (aVar != null) {
                boolean k2 = aVar.k();
                if (!k2 && aVar.i() && aVar.a(z)) {
                    k2 = true;
                }
                if (!k2 && aVar.b(z)) {
                    k2 = true;
                }
                if (k2 || !aVar.j()) {
                    z2 = k2;
                }
                d.p(context, kVar, str, intern2, null);
                return z2;
            }
            d.p(context, kVar, str, intern2, null);
        } else {
            str2 = kVar.y();
        }
        if (TextUtils.isEmpty(str2) && !kVar.l()) {
            return false;
        }
        if (kVar.v() != 2) {
            b.a(context, a(context, str2, kVar, i2, tTNativeAd, tTNativeExpressAd, str, z), null);
            f1926a = false;
        } else if (!u.a(str2)) {
            return false;
        } else {
            Intent intent2 = new Intent(intern);
            try {
                intent2.setData(Uri.parse(str2));
                if (!(context instanceof Activity)) {
                    intent2.addFlags(268435456);
                }
                b.a(context, intent2, null);
            } catch (Exception unused) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(Context context, String str, k kVar, int i2, String str2, boolean z) {
        try {
            context.startActivity(a(context, str, kVar, i2, (TTNativeAd) null, (TTNativeExpressAd) null, str2, z));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static Intent a(Context context, String str, k kVar, int i2, @h0 TTNativeAd tTNativeAd, TTNativeExpressAd tTNativeExpressAd, String str2, boolean z) {
        Intent intent;
        if (!kVar.l() || (tTNativeAd == null && tTNativeExpressAd == null)) {
            intent = tTNativeAd instanceof TTDrawFeedAd ? new Intent(context, TTLandingPageActivity.class) : (kVar.K() != 5 || f1926a) ? new Intent(context, TTLandingPageActivity.class) : new Intent(context, TTVideoLandingPageActivity.class);
        } else {
            intent = new Intent(context, TTPlayableLandingPageActivity.class);
            intent.putExtra(m1253("\ua95e㒮\ued17ﾏ\ua95a㒤\ued2cﾖꥑ㒭\ued17ﾛꥐ㒽\ued26ﾓꥐ㒫\ued2c").intern(), a(kVar, z));
            if (kVar.t() != null && !TextUtils.isEmpty(kVar.t().h())) {
                String h2 = kVar.t().h();
                if (h2.contains(m1253("꤀").intern())) {
                    str = h2 + m1253("ꤙ㒥\ued3aﾖ\ua95a㒤\ued3cﾞꥋ㒣\ued27ﾑ꤂㒺\ued27ﾍꥋ㒸\ued29ﾖꥋ").intern();
                } else {
                    str = h2 + m1253("꤀㒥\ued3aﾖ\ua95a㒤\ued3cﾞꥋ㒣\ued27ﾑ꤂㒺\ued27ﾍꥋ㒸\ued29ﾖꥋ").intern();
                }
            }
        }
        intent.putExtra(m1253("ꥊ㒸\ued24").intern(), str);
        intent.putExtra(m1253("ꥈ㒯\ued2aﾠꥋ㒣\ued3cﾓ\ua95a").intern(), kVar.D());
        intent.putExtra(m1253("ꥌ㒮\ued23ﾠꥉ㒯\ued3aﾌ\ua956㒥\ued26").intern(), 2754);
        intent.putExtra(m1253("\ua95e㒮\ued21ﾛ").intern(), kVar.G());
        intent.putExtra(m1253("꥓㒥\ued2fﾠ\ua95a㒲\ued3cﾍ\ua95e").intern(), kVar.J());
        com.bytedance.sdk.openadsdk.multipro.b.a aVar = null;
        intent.putExtra(m1253("\ua956㒩\ued27ﾑꥠ㒿\ued3aﾓ").intern(), kVar.w() == null ? null : kVar.w().a());
        intent.putExtra(m1253("\ua95a㒼\ued2dﾑꥋ㒕\ued3cﾞ\ua958").intern(), str2);
        intent.putExtra(m1253("ꥌ㒥\ued3dﾍ\ua95c㒯").intern(), i2);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            intent.putExtra(m1253("ꥒ㒿\ued24ﾋ\ua956㒕\ued38ﾍꥐ㒩\ued2dﾌꥌ㒕\ued25ﾞꥋ㒯\ued3aﾖ\ua95e㒦\ued25ﾚꥋ㒫").intern(), kVar.X().toString());
        } else {
            t.a().g();
            t.a().a(kVar);
        }
        if (kVar.K() == 5) {
            String intern = m1253("ꥒ㒿\ued24ﾋ\ua956㒕\ued38ﾍꥐ㒩\ued2dﾌꥌ㒕\ued2cﾞꥋ㒫").intern();
            if (tTNativeAd != null) {
                if (tTNativeAd instanceof y) {
                    aVar = ((y) tTNativeAd).a();
                }
                if (aVar != null) {
                    intent.putExtra(intern, aVar.a().toString());
                }
            }
            if (!(tTNativeExpressAd == null || (aVar = tTNativeExpressAd.getVideoModel()) == null)) {
                intent.putExtra(intern, aVar.a().toString());
            }
            if (aVar != null) {
                intent.putExtra(m1253("ꥉ㒣\ued2cﾚꥐ㒕\ued21ﾌꥠ㒫\ued3dﾋꥐ㒕\ued38ﾓ\ua95e㒳").intern(), aVar.f3444d);
                s.c(m1253("ꥉ㒣\ued2cﾚꥐ㒎\ued29ﾋ\ua95e㒇\ued27ﾛ\ua95a㒦").intern(), m1253("ꥉ㒣\ued2cﾚꥐ㒎\ued29ﾋ\ua95e㒇\ued27ﾛ\ua95a㒦\ued75").intern() + aVar.a().toString());
            }
        }
        return intent;
    }

    private static boolean a(k kVar, boolean z) {
        return z && kVar != null && kVar.v() == 4 && kVar.l();
    }
}
