package com.bytedance.embedapplog.c;

import android.annotation.SuppressLint;
import android.os.Build;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class d extends c {
    /* JADX INFO: Access modifiers changed from: package-private */
    public d() {
        super(true, false);
    }

    /* renamed from: ًًٌٍَََُِّّٜٖٕٖٖٟٜٖٚٔ٘ٔٓٚٝٙٝٙٔٙٓٛٙٛٔٙٚٗٚ  reason: not valid java name and contains not printable characters */
    private static int m627(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2119214702);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٍٍٍٍََُُِِِّّّّْْٖٕٖٟٕٕٜٖٟٝٝٚٙٛ٘٘ٔٓٔٛٓ  reason: not valid java name and contains not printable characters */
    private static String m628(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 43949));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 46249));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 16852));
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
    @SuppressLint({"MissingPermission"})
    public boolean a(JSONObject jSONObject) {
        jSONObject.put(m628("ꯂ듚").intern(), m628("꯬듇䆰ﾍꯂ듀䆰").intern());
        jSONObject.put(m628("ꯂ듚䆋ﾉꯈ듛䆧ﾖꯂ듇").intern(), Build.VERSION.RELEASE);
        jSONObject.put(m628("ꯂ듚䆋ﾞꯝ듀").intern(), Build.VERSION.SDK_INT);
        jSONObject.put(m628("ꯉ듌䆢ﾖꯎ듌䆋ﾒꯂ듍䆱ﾓ").intern(), Build.MODEL);
        jSONObject.put(m628("ꯉ듌䆢ﾖꯎ듌䆋ﾝꯟ듈䆺ﾛ").intern(), Build.BRAND);
        jSONObject.put(m628("ꯉ듌䆢ﾖꯎ듌䆋ﾒꯌ듇䆡ﾙꯌ듊䆠ﾊꯟ듌䆦").intern(), Build.MANUFACTURER);
        jSONObject.put(m628("ꯎ듙䆡ﾠꯌ듋䆽").intern(), Build.CPU_ABI);
        String str = Build.SERIAL;
        String intern = m628("ꯏ드䆽ﾓꯉ듶䆧ﾚꯟ듀䆵ﾓ").intern();
        jSONObject.put(intern, str);
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        jSONObject.put(intern, Build.getSerial());
        return true;
    }
}
