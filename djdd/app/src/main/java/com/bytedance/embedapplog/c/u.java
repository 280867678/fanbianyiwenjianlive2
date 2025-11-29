package com.bytedance.embedapplog.c;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.bytedance.embedapplog.util.e;
import com.bytedance.embedapplog.util.h;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class u extends c {

    /* renamed from: e  reason: collision with root package name */
    private final Context f1412e;

    /* renamed from: f  reason: collision with root package name */
    private final h f1413f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(Context context, h hVar) {
        super(true, false);
        this.f1412e = context;
        this.f1413f = hVar;
    }

    /* renamed from: ًًٌٌٍٍَُُِِِِِّٕٟٜٖٟٖٖٟ٘ٙٞ٘ٗٝ٘٘ٞٙٝٝٝٙٛ٘ٝ  reason: not valid java name and contains not printable characters */
    private static int m661(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2093568525);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍََُِِّّْٖٖٟٖٟٟٜٕٕ٘ٙٔٓٞٗٔٙٓٞٞٓٛٛٓٝٗٔٞ  reason: not valid java name and contains not printable characters */
    private static String m662(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 14923));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 31016));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 23696));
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
        TelephonyManager telephonyManager = (TelephonyManager) this.f1412e.getSystemService(m662("㨻祀峿ﾑ㨮").intern());
        if (telephonyManager != null) {
            try {
                i.a(jSONObject, m662("㨨祉峢ﾍ㨢祍峢").intern(), telephonyManager.getNetworkOperatorName());
                i.a(jSONObject, m662("㨦祋峳ﾠ㨦祆峳").intern(), telephonyManager.getNetworkOperator());
                i.a(jSONObject, m662("㨾祌峹ﾛ").intern(), this.f1413f.s() ? e.a(telephonyManager) : this.f1413f.q());
                return true;
            } catch (Exception e2) {
                h.a(e2);
            }
        }
        return false;
    }
}
