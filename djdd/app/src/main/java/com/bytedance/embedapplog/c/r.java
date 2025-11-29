package com.bytedance.embedapplog.c;

import android.content.SharedPreferences;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class r extends c {

    /* renamed from: e  reason: collision with root package name */
    private final h f1409e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(h hVar) {
        super(true, false, false);
        this.f1409e = hVar;
    }

    /* renamed from: ًًًًٌٌٍٍٍُُُُّّّْٖٟٜٟٟٟٜٖٕٜٞٗٞٚ٘ٚٚٚ٘ٗٝ٘ٝ  reason: not valid java name and contains not printable characters */
    private static int m655(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1475646090;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌََُِِّْْٜٕٖٖٕٜٜٜٟٓٓ٘ٓٝٗ٘ٗٓٔٛٙٝٝ٘ٝٓٔ  reason: not valid java name and contains not printable characters */
    private static String m656(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 2973));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 6662));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 35311));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.embedapplog.c.c
    public boolean a(JSONObject jSONObject) {
        SharedPreferences x = this.f1409e.x();
        String intern = m656("௴ᩨ覜ﾋ\u0bfcᩪ覃ﾠ௴ᩢ").intern();
        String string = x.getString(intern, null);
        String intern2 = m656("௹ᩣ覙ﾖ\u0bfeᩣ覰ﾖ௹").intern();
        String string2 = x.getString(intern2, null);
        String intern3 = m656("௮᩵覆ﾛ").intern();
        String string3 = x.getString(intern3, null);
        i.a(jSONObject, intern, string);
        i.a(jSONObject, intern2, string2);
        i.a(jSONObject, intern3, string3);
        String intern4 = m656("௯ᩣ覈ﾖ௮ᩲ覊ﾍூᩲ覆ﾒ௸").intern();
        long j2 = 0;
        long j3 = x.getLong(intern4, 0L);
        if ((!i.f(string) || !i.f(string2)) && j3 != 0) {
            x.edit().putLong(intern4, 0L).apply();
        } else {
            j2 = j3;
        }
        jSONObject.put(intern4, j2);
        return true;
    }
}
