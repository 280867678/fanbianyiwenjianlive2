package com.bytedance.embedapplog.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import com.bytedance.embedapplog.util.h;
import com.pgl.sys.ces.out.ISdkLite;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class o extends c {

    /* renamed from: e  reason: collision with root package name */
    private final Context f1406e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(Context context) {
        super(false, false);
        this.f1406e = context;
    }

    /* renamed from: ًًٌٌٍََُِِِّّّّْٜٖٟٜٖٕٜٖٔٚ٘ٞٔٙٙٓٙٛٚ٘٘٘ٞٛ  reason: not valid java name and contains not printable characters */
    private static String m649(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20495));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 65264));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 61346));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًَََُِِّّّّْٜٖٜٜٖٖٛٝٞٚٔٝٚٝٚٔٔٓٛٓٓٓ٘٘ٗٙٗ  reason: not valid java name and contains not printable characters */
    private static int m650(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2079344414;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.embedapplog.c.c
    public boolean a(JSONObject jSONObject) {
        String str;
        String str2;
        try {
            str = Settings.Secure.getString(this.f1406e.getContentResolver(), m649("偮ﺞ\uefc6ﾍ偠ﺙ\uefc6ﾠ偦ﺔ").intern());
        } catch (Exception e2) {
            h.c("", e2);
            str = null;
        }
        boolean e3 = i.e(str);
        String intern = m649("偠ﺀ\uefc7ﾑ偺ﺔ\uefcbﾛ").intern();
        if (!e3 || m649("倶ﻇ\uef95ￋ偫ﻅ\uef94ﾛ倹ﻈ\uef90ﾚ债ﻄ\uef9bﾜ").intern().equals(str)) {
            SharedPreferences sharedPreferences = this.f1406e.getSharedPreferences(m649("偼ﺞ\uefd1ﾌ偫ﺛ\ueffdﾐ偿ﺕ\uefccﾊ偫ﺙ\uefc6").intern(), 0);
            str2 = sharedPreferences.getString(intern, null);
            if (!i.e(str2)) {
                String bigInteger = new BigInteger(64, new SecureRandom()).toString(16);
                if (bigInteger.charAt(0) == '-') {
                    bigInteger = bigInteger.substring(1);
                }
                int length = 13 - bigInteger.length();
                if (length > 0) {
                    StringBuilder sb = new StringBuilder();
                    while (length > 0) {
                        sb.append('F');
                        length--;
                    }
                    sb.append(bigInteger);
                    bigInteger = sb.toString();
                }
                str2 = a(m649("偠ﺀ\uefc7ﾑ偺ﺔ\uefcbﾛ倡ﺔ\uefc3ﾋ").intern(), bigInteger);
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putString(intern, str2);
                edit.apply();
            }
        } else {
            str2 = str;
        }
        jSONObject.put(intern, str2);
        return true;
    }
}
