package com.alipay.sdk.app;

import android.text.TextUtils;
import com.alipay.sdk.cons.C1001a;
import com.alipay.sdk.data.C1004a;
import java.util.Collections;
import java.util.List;

/* renamed from: com.alipay.sdk.app.i */
/* loaded from: classes.dex */
public class C0991i {

    /* renamed from: b */
    private static String f307b = "";

    /* renamed from: c */
    private static final C1004a.C1005a f308c = new C1004a.C1005a("com.eg.android.AlipayGphone", 73, C1001a.f417j);

    /* renamed from: d */
    private static final C1004a.C1005a f309d = new C1004a.C1005a(PayResultActivity.f267c, 40, "e6b1bdcb890370f2f2419fe06d0fdf7628ad0083d52da1ecfe991164711bbf9297e75353de96f1740695d07610567b1240549af9cbd87d06919ac31c859ad37ab6907c311b4756e1e208775989a4f691bff4bbbc58174d2a96b1d0d970a05114d7ee57dfc33b1bafaf6e0d820e838427018b6435f903df04ba7fd34d73f843df9434b164e0220baabb10c8978c3f4c6b7da79d8220a968356d15090dea07df9606f665cbec14d218dd3d691cce2866a58840971b6a57b76af88b1a65fdffd2c080281a6ab20be5879e0330eb7ff70871ce684e7174ada5dc3159c461375a0796b17ce7beca83cf34f65976d237aee993db48d34a4e344f4d8b7e99119168bdd7");

    /* renamed from: a */
    public static List<C1004a.C1005a> f306a = Collections.singletonList(f308c);

    /* renamed from: a */
    public static void m2265a(String str) {
        f307b = str;
        if (((str.hashCode() == 3331 && str.equals("hk")) ? (char) 0 : (char) 65535) != 0) {
            f306a = Collections.singletonList(f308c);
        } else {
            f306a = Collections.singletonList(f309d);
        }
    }

    /* renamed from: a */
    public static String m2266a() {
        return f307b;
    }

    /* renamed from: b */
    public static boolean m2264b() {
        return TextUtils.isEmpty(f307b) || TextUtils.equals("cn", f307b);
    }
}
