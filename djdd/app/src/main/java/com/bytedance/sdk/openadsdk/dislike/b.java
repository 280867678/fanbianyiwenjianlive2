package com.bytedance.sdk.openadsdk.dislike;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.dislike.c;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.w;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: TTAdDislikeImpl.java */
/* loaded from: classes.dex */
public class b implements TTAdDislike {

    /* renamed from: a  reason: collision with root package name */
    private final Context f2922a;

    /* renamed from: b  reason: collision with root package name */
    private k f2923b;

    /* renamed from: c  reason: collision with root package name */
    private c f2924c;

    /* renamed from: d  reason: collision with root package name */
    private TTAdDislike.DislikeInteractionCallback f2925d;

    public b(Context context, k kVar) {
        w.a(context, m1938("\u009e앨쮳ﾓ³앪쮥\uffdf勇鳊飖ꀺ颡詾뻨ﾞ¹앵쮩ﾉ³앵쮹ￓ謭鈩쮔ﾫ\u009b앥쮍ﾞ´애쮧ﾚ¨씯쮣ﾍ¿애쮴ﾚ\u009b앥쮎ﾞ®앨쮶ﾚò애쮣ﾋ³앷쮩ﾋ£씨藭냟冿").intern());
        this.f2922a = context;
        this.f2923b = kVar;
        a();
    }

    /* renamed from: ًًًًََُُِِِّْٖٕٟٟٟٟٖٜ٘ٛٓٞٞٝٓ٘ٞٛٓٝٛٛٝٗٗٙٞ  reason: not valid java name and contains not printable characters */
    private static int m1937(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 590066676;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍٍٍٍٍٍٍٍٍََُُّْْْٟٟٕٕٕٜٚٙٚٞٚٗٙٝٗٓٝٗٓ  reason: not valid java name and contains not printable characters */
    private static String m1938(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 218));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 50433));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 52160));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdDislike
    public void setDislikeInteractionCallback(TTAdDislike.DislikeInteractionCallback dislikeInteractionCallback) {
        this.f2925d = dislikeInteractionCallback;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdDislike
    public void showDislikeDialog() {
        Context context = this.f2922a;
        if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
            this.f2924c.show();
        }
    }

    private void a() {
        this.f2924c = new c(this.f2922a, this.f2923b);
        this.f2924c.a(new c.a() { // from class: com.bytedance.sdk.openadsdk.dislike.b.1
            /* renamed from: ًًًٌٍٍَََُُُُْْٕٜٜٝٓٞٓٗٚٝ٘ٓٔٞٝٝ٘ٓٛٞٞٞٚٗٞ  reason: not valid java name and contains not printable characters */
            private static String m1939(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 56943));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 19380));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 25267));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٍٍََُّّْْْٖٖٖٟٕٖٟٕٔٓٛٛٝٙ٘ٔٛٛ٘ٗٛٗ٘ٓ٘٘ٗٗ  reason: not valid java name and contains not printable characters */
            private static int m1940(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1756208385;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.bytedance.sdk.openadsdk.dislike.c.a
            public void a() {
                s.b(m1939("\ude3b䯠拲ﾛ\ude2b䯝拀ﾓ\ude06䯟拖ﾶ\ude02䯄拟").intern(), m1939("\ude00䯚拷ﾖ\ude1c䯘拚ﾔ\ude0a䯧招ﾐ\ude18䮎抓").intern());
            }

            @Override // com.bytedance.sdk.openadsdk.dislike.c.a
            public void b() {
                s.e(m1939("\ude3b䯠拲ﾛ\ude2b䯝拀ﾓ\ude06䯟拖ﾶ\ude02䯄拟").intern(), m1939("\ude00䯚拷ﾖ\ude1c䯘拚ﾔ\ude0a䯰拚ﾌ\ude02䯝拀ﾌ\ude55䮔").intern());
            }

            @Override // com.bytedance.sdk.openadsdk.dislike.c.a
            public void c() {
                s.e(m1939("\ude3b䯠拲ﾛ\ude2b䯝拀ﾓ\ude06䯟拖ﾶ\ude02䯄拟").intern(), m1939("\ude00䯚拷ﾖ\ude1c䯘拚ﾔ\ude0a䯻拃ﾋ\ude06䯛拝ﾽ\ude0e䯗拘ￅ\ude4f").intern());
            }

            @Override // com.bytedance.sdk.openadsdk.dislike.c.a
            public void a(int i2, FilterWord filterWord) {
                String intern = m1939("\ude3b䯠拲ﾛ\ude2b䯝拀ﾓ\ude06䯟拖ﾶ\ude02䯄拟").intern();
                try {
                    if (!filterWord.hasSecondOptions() && b.this.f2925d != null) {
                        b.this.f2925d.onSelected(i2, filterWord.getName());
                    }
                    s.e(intern, m1939("\ude00䯚拷ﾖ\ude1c䯘拚ﾔ\ude0a䯧拖ﾓ\ude0a䯗拇ﾚ\ude0b䮎抓").intern() + i2 + m1939("\ude43䮔").intern() + String.valueOf(filterWord.getName()));
                } catch (Throwable th) {
                    s.c(intern, m1939("\ude0b䯝拀ﾓ\ude06䯟拖\uffdf\ude0c䯕拟ﾓ\ude0d䯕拐ﾔ\ude4f䯇拖ﾓ\ude0a䯗拇ﾚ\ude0b䮔拖ﾍ\ude1d䯛拁ￅ\ude4f").intern(), th);
                }
            }
        });
    }

    public void a(k kVar) {
        this.f2924c.a(kVar);
    }
}
