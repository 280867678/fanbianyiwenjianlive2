package com.alipay.sdk.app;

import android.text.TextUtils;
import com.alipay.sdk.p113a.C1634a;
import com.alipay.sdk.p115b.C1658a;
import java.util.Collections;
import java.util.List;

/* renamed from: com.alipay.sdk.app.a */
/* loaded from: classes.dex */
public class C1647a {

    /* renamed from: b */
    private static String f11209b = "";

    /* renamed from: c */
    private static final C1658a.C1660a f11210c = new C1658a.C1660a("com.eg.android.AlipayGphone", 73, C1634a.f11103j);

    /* renamed from: d */
    private static final C1658a.C1660a f11211d = new C1658a.C1660a(PayResultActivity.f11177c, 40, "e6b1bdcb890370f2f2419fe06d0fdf7628ad0083d52da1ecfe991164711bbf9297e75353de96f1740695d07610567b1240549af9cbd87d06919ac31c859ad37ab6907c311b4756e1e208775989a4f691bff4bbbc58174d2a96b1d0d970a05114d7ee57dfc33b1bafaf6e0d820e838427018b6435f903df04ba7fd34d73f843df9434b164e0220baabb10c8978c3f4c6b7da79d8220a968356d15090dea07df9606f665cbec14d218dd3d691cce2866a58840971b6a57b76af88b1a65fdffd2c080281a6ab20be5879e0330eb7ff70871ce684e7174ada5dc3159c461375a0796b17ce7beca83cf34f65976d237aee993db48d34a4e344f4d8b7e99119168bdd7");

    /* renamed from: a */
    public static List<C1658a.C1660a> f11208a = Collections.singletonList(f11210c);

    /* renamed from: a */
    public static void m32791a(String str) {
        f11209b = str;
        if (((str.hashCode() == 3331 && str.equals("hk")) ? (char) 0 : (char) 65535) != 0) {
            f11208a = Collections.singletonList(f11210c);
        } else {
            f11208a = Collections.singletonList(f11211d);
        }
    }

    /* renamed from: a */
    public static String m32792a() {
        return f11209b;
    }

    /* renamed from: b */
    public static boolean m32790b() {
        return TextUtils.isEmpty(f11209b) || TextUtils.equals("cn", f11209b);
    }
}
