package com.bytedance.embedapplog.c;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.embedapplog.util.h;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class a extends c {

    /* renamed from: e  reason: collision with root package name */
    private final Context f1371e;

    /* renamed from: f  reason: collision with root package name */
    private final h f1372f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Context context, h hVar) {
        super(true, false);
        this.f1371e = context;
        this.f1372f = hVar;
    }

    /* renamed from: ٌٍٍََُِِِِّّّّّْْٕٖٕٕٕٖٟٜٜٜٚٛٓٛٙٙٛٔٗٛٔٙٚ  reason: not valid java name and contains not printable characters */
    private static String m621(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 40884));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 51319));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 65310));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٍٍٍٍَََُُِِِِّّّْْْٖٖٜٜٜٙٗٔٔٔٞٙٛٓٚٓٛ  reason: not valid java name and contains not printable characters */
    private static int m622(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1249241143;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.embedapplog.c.c
    public boolean a(JSONObject jSONObject) {
        if (!TextUtils.isEmpty(this.f1372f.m())) {
            jSONObject.put(m621("\u9fd5정ａﾜ\u9fd8젞ｻﾑ鿀").intern(), this.f1372f.m());
        }
        if (!TextUtils.isEmpty(this.f1372f.Q())) {
            if (h.f1489b) {
                h.a(m621("\u9fdd젙ｷﾋ龔젔ｱﾑ\u9fd2젞ｹ\uffdf\u9fdc젖ｭ\uffdf\u9fd5정ｨﾚ鿆전ｷﾐ\u9fda졍").intern() + this.f1372f.Q(), null);
            }
            jSONObject.put(m621("\u9fd5정ａﾉ\u9fd1젅ｭﾖ\u9fdb젙").intern(), this.f1372f.Q());
        }
        if (!TextUtils.isEmpty(this.f1372f.n())) {
            jSONObject.put(m621("\u9fd5정ａﾘ鿆젘ｫﾏ").intern(), this.f1372f.n());
        }
        if (TextUtils.isEmpty(this.f1372f.o())) {
            return true;
        }
        jSONObject.put(m621("\u9fd5정ａﾙ\u9fd1젖ｪﾊ鿆젒").intern(), this.f1372f.o());
        return true;
    }
}
