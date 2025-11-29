package com.bytedance.embedapplog.c;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.embedapplog.util.c;
import com.bytedance.embedapplog.util.h;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class g extends c {

    /* renamed from: e  reason: collision with root package name */
    private final Context f1381e;

    /* renamed from: f  reason: collision with root package name */
    private final h f1382f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(Context context, h hVar) {
        super(false, false);
        this.f1381e = context;
        this.f1382f = hVar;
    }

    /* renamed from: ًًٌٌٌٌٌٍٍٍََِّّّْٖٖٖٕٖٜٖٖٜٙٝٛٝ٘ٔٗٛٙٗٞٝٚٙ  reason: not valid java name and contains not printable characters */
    private static String m633(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 31742));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 8470));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 38537));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍُُُُِِِِّْٕٖٜٟٖٜٜٖٜٔٔٞ٘ٙٞٙٗٛٙٞٓٓٛٔٝٗ  reason: not valid java name and contains not printable characters */
    private static int m634(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1472907060;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.embedapplog.c.c
    public boolean a(JSONObject jSONObject) {
        jSONObject.put(m633("箍ⅲ離ﾠ箈ⅳ電ﾌ算ⅹ雧").intern(), 336);
        jSONObject.put(m633("箍ⅲ離ﾠ箈ⅳ電ﾌ算ⅹ雧ﾠ箐ⅷ雤ﾚ").intern(), m633("篍ℸ隺\uffd1篆℻電ﾜ篐℧隸ￒ箛ⅻ雫ﾚ箚").intern());
        jSONObject.put(m633("箝ⅾ雨ﾑ箐ⅳ雥").intern(), this.f1382f.H());
        i.a(jSONObject, m633("箟ⅿ雭").intern(), this.f1382f.G());
        i.a(jSONObject, m633("箌ⅳ雥ﾚ箟Ⅵ雬ﾠ箜Ⅳ雠ﾓ箚").intern(), this.f1382f.d());
        i.a(jSONObject, m633("箟Ⅶ雹ﾠ箌ⅳ雮ﾖ箑ⅸ").intern(), this.f1382f.K());
        i.a(jSONObject, m633("箟Ⅶ雹ﾠ箒ⅷ雧ﾘ箋ⅷ雮ﾚ").intern(), this.f1382f.J());
        i.a(jSONObject, m633("箋Ⅵ雬ﾍ管ⅷ雮ﾚ箐Ⅲ").intern(), this.f1382f.e());
        i.a(jSONObject, m633("箟ⅴ雖ﾌ箚ⅽ雖ﾉ箛Ⅴ雺ﾖ箑ⅸ").intern(), this.f1382f.M());
        i.a(jSONObject, m633("箟ⅴ雖ﾉ箛Ⅴ雺ﾖ箑ⅸ").intern(), this.f1382f.Q());
        i.a(jSONObject, m633("箟ⅺ雠ﾆ箋ⅸ雖ﾊ箋ⅿ雭").intern(), this.f1382f.u());
        String I = this.f1382f.I();
        if (TextUtils.isEmpty(I)) {
            I = c.a(this.f1381e, this.f1382f);
        }
        if (!TextUtils.isEmpty(I)) {
            i.a(jSONObject, m633("箙ⅹ雦ﾘ箒ⅳ雖ﾞ算ⅲ").intern(), I);
        }
        String c2 = this.f1382f.c();
        if (!TextUtils.isEmpty(c2)) {
            try {
                jSONObject.put(m633("箟Ⅶ雹ﾠ箊Ⅴ雨ﾜ箕").intern(), new JSONObject(c2));
            } catch (Throwable th) {
                h.a(th);
            }
        }
        String L = this.f1382f.L();
        if (L != null && L.length() > 0) {
            jSONObject.put(m633("箝Ⅳ雺ﾋ箑ⅻ").intern(), new JSONObject(L));
        }
        i.a(jSONObject, m633("箋Ⅵ雬ﾍ管Ⅳ雧ﾖ箏Ⅳ雬ﾠ算ⅲ").intern(), this.f1382f.N());
        return true;
    }
}
