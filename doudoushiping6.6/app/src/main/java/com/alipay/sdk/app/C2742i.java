package com.alipay.sdk.app;

import android.text.TextUtils;
import com.alipay.sdk.p078a.C2719a;
import com.alipay.sdk.p080b.C2746a;
import com.alipay.share.sdk.Constant;
import java.util.Collections;
import java.util.List;

/* renamed from: com.alipay.sdk.app.i */
/* loaded from: classes2.dex */
public class C2742i {

    /* renamed from: b */
    private static String f5543b = "";

    /* renamed from: c */
    private static final C2746a.C2747a f5544c = new C2746a.C2747a(Constant.ZFB_PACKAGE_NAME, 73, C2719a.f5345j);

    /* renamed from: d */
    private static final C2746a.C2747a f5545d = new C2746a.C2747a(PayResultActivity.f5417c, 40, "e6b1bdcb890370f2f2419fe06d0fdf7628ad0083d52da1ecfe991164711bbf9297e75353de96f1740695d07610567b1240549af9cbd87d06919ac31c859ad37ab6907c311b4756e1e208775989a4f691bff4bbbc58174d2a96b1d0d970a05114d7ee57dfc33b1bafaf6e0d820e838427018b6435f903df04ba7fd34d73f843df9434b164e0220baabb10c8978c3f4c6b7da79d8220a968356d15090dea07df9606f665cbec14d218dd3d691cce2866a58840971b6a57b76af88b1a65fdffd2c080281a6ab20be5879e0330eb7ff70871ce684e7174ada5dc3159c461375a0796b17ce7beca83cf34f65976d237aee993db48d34a4e344f4d8b7e99119168bdd7");

    /* renamed from: a */
    public static List<C2746a.C2747a> f5542a = Collections.singletonList(f5544c);

    /* renamed from: a */
    public static void m66794a(String str) {
        f5543b = str;
        if (((str.hashCode() == 3331 && str.equals("hk")) ? (char) 0 : (char) 65535) != 0) {
            f5542a = Collections.singletonList(f5544c);
        } else {
            f5542a = Collections.singletonList(f5545d);
        }
    }

    /* renamed from: a */
    public static String m66795a() {
        return f5543b;
    }

    /* renamed from: b */
    public static boolean m66793b() {
        return TextUtils.isEmpty(f5543b) || TextUtils.equals("cn", f5543b);
    }
}
