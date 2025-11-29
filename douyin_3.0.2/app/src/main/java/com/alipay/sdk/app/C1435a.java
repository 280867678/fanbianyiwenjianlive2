package com.alipay.sdk.app;

import android.text.TextUtils;
import com.alipay.sdk.p106a.C1422a;
import com.alipay.sdk.p108b.C1446a;
import java.util.Collections;
import java.util.List;

/* renamed from: com.alipay.sdk.app.a */
/* loaded from: classes.dex */
public class C1435a {

    /* renamed from: b */
    private static String f9679b = "";

    /* renamed from: c */
    private static final C1446a.C1448a f9680c = new C1446a.C1448a("com.eg.android.AlipayGphone", 73, C1422a.f9573j);

    /* renamed from: d */
    private static final C1446a.C1448a f9681d = new C1446a.C1448a(PayResultActivity.f9647c, 40, "e6b1bdcb890370f2f2419fe06d0fdf7628ad0083d52da1ecfe991164711bbf9297e75353de96f1740695d07610567b1240549af9cbd87d06919ac31c859ad37ab6907c311b4756e1e208775989a4f691bff4bbbc58174d2a96b1d0d970a05114d7ee57dfc33b1bafaf6e0d820e838427018b6435f903df04ba7fd34d73f843df9434b164e0220baabb10c8978c3f4c6b7da79d8220a968356d15090dea07df9606f665cbec14d218dd3d691cce2866a58840971b6a57b76af88b1a65fdffd2c080281a6ab20be5879e0330eb7ff70871ce684e7174ada5dc3159c461375a0796b17ce7beca83cf34f65976d237aee993db48d34a4e344f4d8b7e99119168bdd7");

    /* renamed from: a */
    public static List<C1446a.C1448a> f9678a = Collections.singletonList(f9680c);

    /* renamed from: a */
    public static void m28947a(String str) {
        f9679b = str;
        if (((str.hashCode() == 3331 && str.equals("hk")) ? (char) 0 : (char) 65535) != 0) {
            f9678a = Collections.singletonList(f9680c);
        } else {
            f9678a = Collections.singletonList(f9681d);
        }
    }

    /* renamed from: a */
    public static String m28948a() {
        return f9679b;
    }

    /* renamed from: b */
    public static boolean m28946b() {
        return TextUtils.isEmpty(f9679b) || TextUtils.equals("cn", f9679b);
    }
}
