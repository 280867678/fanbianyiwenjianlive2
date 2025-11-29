package com.bytedance.embedapplog.c;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import com.bytedance.embedapplog.util.b;
import com.bytedance.embedapplog.util.h;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class s extends c {

    /* renamed from: e  reason: collision with root package name */
    private final Context f1410e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(Context context) {
        super(true, false);
        this.f1410e = context;
    }

    /* renamed from: ًًٌَُُُّّّْٕٕٟٖٕٟٟٕٕٞٙٝٔٛٗٔٗٓٔٝٔٓٗٛٚٗ٘ٗٗ  reason: not valid java name and contains not printable characters */
    private static String m657(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 46336));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 44105));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 60798));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٍَََُِّّّْْٟٕٟٟٟٖٕٕٙٝٗٞٙٚٓٗٗ٘ٔٝ٘ٙٛٛٛ  reason: not valid java name and contains not printable characters */
    private static int m658(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1306825392);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.embedapplog.c.c
    public boolean a(JSONObject jSONObject) {
        PackageInfo packageInfo;
        Signature[] signatureArr;
        Signature signature;
        String str = null;
        try {
            packageInfo = this.f1410e.getPackageManager().getPackageInfo(this.f1410e.getPackageName(), 64);
        } catch (Exception e2) {
            h.a(e2);
            packageInfo = null;
        }
        if (!(packageInfo == null || (signatureArr = packageInfo.signatures) == null || signatureArr.length <= 0 || (signature = signatureArr[0]) == null)) {
            str = b.b(signature.toByteArray());
        }
        if (str == null) {
            return true;
        }
        jSONObject.put(m657("땳갠\ued19ﾠ땨갨\ued0dﾗ").intern(), str);
        return true;
    }
}
