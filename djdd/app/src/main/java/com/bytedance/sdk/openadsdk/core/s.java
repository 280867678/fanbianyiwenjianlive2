package com.bytedance.sdk.openadsdk.core;

import a.b.a.g0;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.utils.e;
import com.bytedance.sdk.openadsdk.utils.j;
import com.pgl.sys.ces.out.ISdkLite;
import com.pgl.sys.ces.out.StcSDKLiteFactory;
import java.util.HashMap;

/* compiled from: SecSdkHelperInner.java */
/* loaded from: classes.dex */
public class s {

    /* renamed from: a  reason: collision with root package name */
    private static s f2407a;

    /* renamed from: d  reason: collision with root package name */
    private String f2410d;

    /* renamed from: c  reason: collision with root package name */
    private volatile boolean f2409c = false;

    /* renamed from: b  reason: collision with root package name */
    private ISdkLite f2408b = StcSDKLiteFactory.getSDK(n.a(), m1535("従펁\uf7c1\uffc8忎펄\uf79cﾝ忚폗\uf7cdﾞ忀폊\uf7ccￋ忏펄\uf7d5ﾝ徒펄\uf79dￒ忎폕\uf79cￊ忇폗\uf7cdﾞ忆폕\uf7cc\uffc8").intern(), 0);

    private s(String str) {
        this.f2410d = null;
        this.f2410d = str;
        if (!TextUtils.isEmpty(this.f2410d)) {
            this.f2408b.setParams(str, null);
        }
        if (h.b().d() != null) {
            HashMap<String, Object> hashMap = new HashMap<>();
            hashMap.put(m1535("徖펗\uf788ﾠ從펃").intern(), h.b().d());
            this.f2408b.setCustomInfo(hashMap);
        }
    }

    public static s b(String str) {
        if (f2407a == null) {
            synchronized (s.class) {
                if (f2407a == null) {
                    f2407a = new s(str);
                }
            }
        }
        return f2407a;
    }

    private boolean e(String str) {
        String[] split;
        if (TextUtils.isEmpty(str) || (split = str.split(m1535("忍").intern())) == null || split.length < 20) {
            return false;
        }
        for (String str2 : split) {
            if (!m1535("忇폗").intern().equals(str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ٌٍٍٍََُُِِّّّٕٜٜٕٜٟٝٔٛٞٚٔٗ٘٘ٛٔٛٚٗٓٓٞٙ٘ٙٞ  reason: not valid java name and contains not printable characters */
    private static String m1535(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24567));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 54247));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 63480));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌَََُُِّْْْٖٖٟٖٖٟٕٖٕٔٓٗٗٝٝٝٓٗٔٚٛٙٔٙٓ  reason: not valid java name and contains not printable characters */
    private static int m1536(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-461777162);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(this.f2410d)) {
                this.f2410d = str;
                this.f2408b.setParams(this.f2410d, null);
            }
            if (h.b().d() != null) {
                HashMap<String, Object> hashMap = new HashMap<>();
                hashMap.put(m1535("徖펗\uf788ﾠ從펃").intern(), h.b().d());
                this.f2408b.setCustomInfo(hashMap);
            }
        }
    }

    public void c(@g0 String str) {
        if (!this.f2409c) {
            this.f2408b.reportNow(str);
            this.f2409c = true;
        }
    }

    public String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String a2 = j.a(str);
        return TextUtils.isEmpty(a2) ? "" : this.f2408b.pullVer(a2);
    }

    public String a() {
        try {
            String pullSg = this.f2408b.pullSg();
            if (e(pullSg)) {
                return pullSg.toUpperCase();
            }
            String a2 = e.a(n.a());
            if (e(a2)) {
                return a2.toUpperCase();
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }
}
